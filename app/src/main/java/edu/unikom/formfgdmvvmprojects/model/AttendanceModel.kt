package edu.unikom.formfgdmvvmprojects.model

data class AttendanceModel(
    val nama: String = "",
    val telefon: String = "",
    val email: String = "",
    val gender: String = "",
    val skillset: List<String> = emptyList(),
    val kategori: String = ""
)
