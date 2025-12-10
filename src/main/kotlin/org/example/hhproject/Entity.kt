package org.example.hhproject

import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.EntityListeners
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import jakarta.persistence.JoinColumn
import jakarta.persistence.ManyToOne
import jakarta.persistence.MappedSuperclass
import jakarta.persistence.Table
import jakarta.persistence.Temporal
import jakarta.persistence.TemporalType
import org.hibernate.annotations.ColumnDefault
import org.springframework.data.annotation.CreatedBy
import org.springframework.data.annotation.CreatedDate
import org.springframework.data.annotation.LastModifiedBy
import org.springframework.data.annotation.LastModifiedDate
import org.springframework.data.jpa.domain.support.AuditingEntityListener
import java.time.LocalDate
import java.util.Date

@MappedSuperclass
@EntityListeners(AuditingEntityListener::class)
open class BaseEntity(
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    var id: Long? = null,

    @CreatedDate
    @Temporal(TemporalType.TIMESTAMP)
    var createdDate: Date? = null,

    @LastModifiedDate
    @Temporal(TemporalType.TIMESTAMP)
    var modifiedDate: Date? = null,

    @CreatedBy
    var createdBy: String? = null,

    @LastModifiedBy
    var lastModifiedBy: String? = null,

    @Column(nullable = false)
    @ColumnDefault("false")
    var deleted: Boolean = false
)

@Entity
@Table(name = "employers")
data class EmployerEntity(
    var externalId: String,
    var name: String,
    var url: String? = null,
    var trusted: Boolean? = null
) : BaseEntity()

@Entity
@Table(name = "vacancies")
data class VacancyEntity(
    var externalId: String,
    var name: String,

    @Column(columnDefinition = "TEXT")
    var description: String? = null,

    var publishedAt: String? = null,
    var archived: Boolean? = null,

    var areaName: String? = null,

    var salaryFrom: Int? = null,
    var salaryTo: Int? = null,
    var currency: String? = null,

    var employment: String? = null,
    var experience: String? = null,

    @ManyToOne
    @JoinColumn(name = "employer_id")
    var employer: EmployerEntity? = null
) : BaseEntity()

