package org.example.hhproject

import VacancyResponseDto
import org.springframework.data.domain.Page
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.bind.annotation.RestController


@RestController
@RequestMapping("/api/vacancies")
class VacancyController(private val vacancySearchService: VacancySearchService) {

    @GetMapping("/search")
    fun search(
        @RequestParam keyword: String,
        @RequestParam(defaultValue = "0") page: Int,
        @RequestParam(defaultValue = "20") size: Int
    ): Page<VacancyResponseDto> = vacancySearchService.search(keyword, page, size)
}


@RestController
@RequestMapping("/sync")
class SyncController(private val vacancySyncService: VacancySyncService) {
    @GetMapping
    fun sync(): String {
        vacancySyncService.sync()
        return "Synced"
    }
}

