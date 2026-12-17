package com.example.firebasedb.view.route

import com.example.firebasedb.R
import com.example.firebasedb.view.route.DestinasiNavigasi


object DestinasiEdit: DestinasiNavigasi {
    override val route = "item_edit"
    override val titleRes = R.string.edit_siswa
    const val itemIdArg = "idSiswa"
    val routeWithArgs = "$route/{$itemIdArg}"
}