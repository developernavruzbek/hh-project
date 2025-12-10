package org.example.hhproject

import HhVacancyItemDto
import HhVacancyListResponse
import org.springframework.cloud.openfeign.FeignClient
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.RequestParam

@FeignClient(name = "hhClient", url = "https://api.hh.ru", configuration = [FeignConfig::class])
interface HhClient {

    @GetMapping("/vacancies")
    fun getVacancies(
        @RequestParam("text") text: String? = null,
        @RequestParam("page") page: Int = 0,
        @RequestParam("per_page") perPage: Int = 100
    ): HhVacancyListResponse

    @GetMapping("/vacancies/{id}")
    fun getVacancyDetail(@PathVariable id: String): HhVacancyItemDto
}
