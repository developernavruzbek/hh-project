package org.example.hhproject

import VacancyResponseDto
import feign.FeignException
import org.springframework.data.domain.Page
import org.springframework.data.domain.PageRequest
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional

@Service
class VacancySyncService(
    private val hhClient: HhClient,
    private val vacancyRepository: VacancyRepository,
    private val employerRepository: EmployerRepository,
    private val vacancyMapper: VacancyMapper,
    private val employerMapper: EmployerMapper
) {

    @Transactional
    fun syncInTransaction() {
        sync()
    }

    fun sync() {
        var page = 0
        while (true) {
            val response = hhClient.getVacancies(page = page, perPage = 50)
            if (response.items.isEmpty()) break

            response.items.forEach { item ->
                val employerEntity = item.employer?.let { dto ->
                    val existing = employerRepository.findByExternalId(dto.id!!)
                    if (existing != null) {
                        employerMapper.updateEntity(existing, dto)
                        employerRepository.save(existing)
                    } else {
                        employerMapper.toEntity(dto)?.let { employerRepository.save(it) }
                    }
                }

                val detail = try {
                    hhClient.getVacancyDetail(item.id)
                } catch (ex: FeignException.Forbidden) {
                    println("Skipping vacancy ${item.id} due to Captcha/403")
                    return@forEach
                }

                val vacancyEntity = vacancyRepository.findByExternalId(item.id)
                    ?: vacancyMapper.toEntity(detail, employerEntity)

                vacancyMapper.updateEntity(vacancyEntity, detail, employerEntity)
                vacancyRepository.save(vacancyEntity)

                Thread.sleep(500) // API rate limiting
            }

            page++
            if (page > 39) break
        }
    }
}


@Service
class VacancySearchService(private val vacancyRepository: VacancyRepository) {
    fun search(keyword: String, page: Int, size: Int): Page<VacancyResponseDto> {
        val spec = VacancySpecifications.keywordSearch(keyword)
        val pageable = PageRequest.of(page, size)
        return vacancyRepository.findAll(spec, pageable).map { entity ->
            VacancyResponseDto(
                id = entity.externalId,
                name = entity.name,
                description = entity.description,
                area = entity.areaName,
                employerName = entity.employer?.name,
                salaryFrom = entity.salaryFrom,
                salaryTo = entity.salaryTo,
                currency = entity.currency,
                employment = entity.employment,
                experience = entity.experience
            )
        }
    }
}


