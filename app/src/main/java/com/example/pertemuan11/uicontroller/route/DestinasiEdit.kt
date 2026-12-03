package com.example.pertemuan11.uicontroller.route

import com.example.pertemuan11.ui.navigasi.DestinasiNavigasi

object DestinasiEdit: DestinasiNavigasi {
    override val route = "item_edit"
    override val titleRes = "Edit Siswa"
    const val itemIdArg = "idSiswa"
    val routeWithArgs = "$route/{$itemIdArg}"
}