package com.example.pertemuan11.ui.navigasi

object DestinasiDetail : DestinasiNavigasi {

    override val route = "detail_siswa"

    override val titleRes = com.example.pertemuan11.R.string.detail_siswa

    const val itemIdArg = "idSiswa"

    val routeWithArgs = "$route/{$itemIdArg}"
}