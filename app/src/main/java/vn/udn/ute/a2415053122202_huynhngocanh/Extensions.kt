package vn.udn.ute.a2415053122202_huynhngocanh

fun String.chuanHoaTen_2202(): String {
    return this.trim()
}
fun String.vietTatTen_2202(): String {
    val ten = this.trim()
    if(ten.isEmpty()){
        return ""
    }
    return ten.split(Regex("\\s+")).joinToString(""){
        it.first().uppercase()
    }
}