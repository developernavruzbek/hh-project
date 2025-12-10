package org.example.hhproject

import jakarta.persistence.criteria.JoinType
import org.springframework.data.jpa.domain.Specification

object VacancySpecifications {
    fun keywordSearch(keyword: String): Specification<VacancyEntity> {
        val like = "%${keyword.lowercase()}%"
        return Specification { root, _, cb ->
            val employerJoin = root.join<Any, Any>("employer", JoinType.LEFT)
            cb.or(
                cb.like(cb.lower(root.get("name")), like),
                cb.like(cb.lower(root.get("description")), like),
                cb.like(cb.lower(root.get("areaName")), like),
                cb.like(cb.lower(employerJoin.get("name")), like),
                cb.like(cb.lower(root.get("employment")), like),
                cb.like(cb.lower(root.get("experience")), like)
            )
        }
    }
}
