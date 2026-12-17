package com.example.firebasedb.view.route

import com.example.firebasedb.R
import com.example.firebasedb.view.route.DestinasiNavigasi


object DestinasiDetail: DestinasiNavigasi {
    override val route = "detail_siswa"
    override val titleRes = R.string.detail_siswa
    const val itemIdArg = "idSiswa"
    val routeWithArgs = "$route/{$itemIdArg}"
}