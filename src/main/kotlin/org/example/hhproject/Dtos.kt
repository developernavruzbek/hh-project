data class HhVacancyListResponse(val items: List<HhVacancyItemDto>)
data class HhVacancyItemDto(
    val id: String,
    val name: String,
    val area: HhAreaDto?,
    val employer: HhEmployerDto?,
    val salary: HhSalaryDto?,
    val published_at: String?,
    val archived: Boolean?,
    val employment: HhSimpleValueDto?,
    val experience: HhSimpleValueDto?,
    val description: String?
)
data class HhAreaDto(val id: String?, val name: String?)
data class HhSalaryDto(val from: Int?, val to: Int?, val currency: String?)
data class HhSimpleValueDto(val id: String?, val name: String?)
data class HhEmployerDto(val id: String?, val name: String?, val url: String?, val trusted: Boolean?)


data class VacancyResponseDto(
    val id: String,
    val name: String,
    val description: String?,
    val area: String?,
    val employerName: String?,
    val salaryFrom: Int?,
    val salaryTo: Int?,
    val currency: String?,
    val employment: String?,
    val experience: String?
)
