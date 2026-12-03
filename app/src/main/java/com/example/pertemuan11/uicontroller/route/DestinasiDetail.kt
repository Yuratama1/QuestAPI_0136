package com.example.pertemuan11.uicontroller.route

import com.example.pertemuan11.ui.navigasi.DestinasiNavigasi

object DestinasiDetail: DestinasiNavigasi {
    override val route = "detail_siswa"
    override val titleRes = "Detail Siswa"
    const val itemIdArg = "idSiswa"
    val routeWithArgs = "$route/{$itemIdArg}"
}