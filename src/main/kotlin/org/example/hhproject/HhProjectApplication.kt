package org.example.hhproject

import org.springframework.boot.CommandLineRunner
import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication
import org.springframework.cloud.openfeign.EnableFeignClients
import org.springframework.data.jpa.repository.config.EnableJpaAuditing
import org.springframework.scheduling.annotation.EnableScheduling

@SpringBootApplication
@EnableFeignClients
@EnableScheduling
@EnableJpaAuditing
class HhProjectApplication(private val vacancySyncService: VacancySyncService) : CommandLineRunner {

    override fun run(vararg args: String?) {
        println("Initial sync started")
        vacancySyncService.syncInTransaction()
        println("Initial sync completed")
    }
}

fun main(args: Array<String>) {
    runApplication<HhProjectApplication>(*args)
}


