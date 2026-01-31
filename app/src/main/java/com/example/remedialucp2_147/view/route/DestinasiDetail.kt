package com.example.remedialucp2_147.view.route

object DestinasiDetail : DestinasiNavigasi {
    override val route = "item_details"
    override val titleRes = "Detail Perpustakaan"
    const val itemIdArg = "itemId"
    val routeWithArgs = "$route/{$itemIdArg}"
}