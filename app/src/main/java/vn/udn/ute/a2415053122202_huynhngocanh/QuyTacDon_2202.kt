package vn.udn.ute.a2415053122202_huynhngocanh

object QuyTacDon_2202 {
    fun taoMaDon_2202(soThuTu : Int): String {
        return "D$soThuTu"
    }
    fun phanLoai_2202(soLuong: Int): String{
        return when (soLuong){
            in 1..3 -> "Don nho"
            in 4..6 -> "Don vua"
            in 7..9 -> "Don lon"
            else -> "Khong hop le"
        }
    }
}