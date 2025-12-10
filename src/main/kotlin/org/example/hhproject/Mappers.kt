package org.example.hhproject


import HhEmployerDto
import HhVacancyItemDto
import org.springframework.stereotype.Component
@Component
class EmployerMapper {
    fun toEntity(dto: HhEmployerDto?): EmployerEntity? {
        if (dto == null || dto.id == null) return null
        return EmployerEntity(
            externalId = dto.id,
            name = dto.name ?: "",
            url = dto.url,
            trusted = dto.trusted
        )
    }

    fun updateEntity(entity: EmployerEntity, dto: HhEmployerDto) {
        entity.name = dto.name ?: entity.name
        entity.url = dto.url ?: entity.url
        entity.trusted = dto.trusted ?: entity.trusted
    }
}


@Component
class VacancyMapper {
    fun toEntity(dto: HhVacancyItemDto, employer: EmployerEntity?): VacancyEntity {
        return VacancyEntity(
            externalId = dto.id,
            name = dto.name,
            description = dto.description,
            publishedAt = dto.published_at,
            archived = dto.archived,
            areaName = dto.area?.name,
            salaryFrom = dto.salary?.from,
            salaryTo = dto.salary?.to,
            currency = dto.salary?.currency,
            employment = dto.employment?.name,
            experience = dto.experience?.name,
            employer = employer
        )
    }

    fun updateEntity(entity: VacancyEntity, dto: HhVacancyItemDto, employer: EmployerEntity?) {
        entity.name = dto.name
        entity.description = dto.description
        entity.publishedAt = dto.published_at
        entity.archived = dto.archived
        entity.areaName = dto.area?.name
        entity.salaryFrom = dto.salary?.from
        entity.salaryTo = dto.salary?.to
        entity.currency = dto.salary?.currency
        entity.employment = dto.employment?.name
        entity.experience = dto.experience?.name
        entity.employer = employer
    }
}

