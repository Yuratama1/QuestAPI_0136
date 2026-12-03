package com.example.pertemuan11.ui.navigasi

object DestinasiEdit : DestinasiNavigasi {

    override val route = "item_edit"

    override val titleRes = com.example.pertemuan11.R.string.edit_siswa

    const val itemIdArg = "idSiswa"

    val routeWithArgs = "$route/{$itemIdArg}"
}