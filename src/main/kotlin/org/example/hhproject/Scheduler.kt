package org.example.hhproject

import org.springframework.scheduling.annotation.Scheduled
import org.springframework.stereotype.Component

@Component
class VacancyScheduler(private val vacancySyncService: VacancySyncService) {
    @Scheduled(cron = "0 0 * * * *")
    fun syncEveryHour() {
        vacancySyncService.sync()
    }
}
