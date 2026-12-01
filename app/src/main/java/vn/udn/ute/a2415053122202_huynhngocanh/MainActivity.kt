package vn.udn.ute.a2415053122202_huynhngocanh

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.appcompat.app.AlertDialog
import androidx.recyclerview.widget.LinearLayoutManager
import vn.udn.ute.a2415053122202_huynhngocanh.databinding.ActivityMainBinding
import java.text.NumberFormat
import java.util.Locale

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private lateinit var adapter: DonHangAdapter
    private val danhSach = mutableListOf<DonHang>()
    private var soThuTu = 1
    private var maDangChon: String? = null
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        val edtMaQuay = binding.edtMaQuay
        adapter = DonHangAdapter(danhSach){
            maDon -> chonDon_2202(maDon)
        }
        binding.rvDon.layoutManager = LinearLayoutManager(this)
        binding.rvDon.adapter = adapter
        binding.btnThem.setOnClickListener { themDon_2202() }
    }
    private fun themDon_2202(){
        val ten = binding.edtTenKhach.text.toString().chuanHoaTen_2202()
        val soLuong = binding.edtSoLuong.text.toString().trim().toIntOrNull()
        binding.edtTenKhach.error = null
        binding.edtSoLuong.error = null
        if(ten.length !in 2..40){
            binding.edtTenKhach.error = "ten phai tu 2 ten 40 ky tu"
            binding.edtTenKhach.requestFocus()
            return
        }
        if(soLuong == null || soLuong !in 1..9){
            binding.edtSoLuong.error = "so luong khong duoc de trong va phai co tu 1 toi 9"
            binding.edtSoLuong.requestFocus()
            return
        }
        val maDon = QuyTacDon_2202.taoMaDon_2202(soThuTu)
        val vietTat = ten.vietTatTen_2202()
        val phanLoai = QuyTacDon_2202.phanLoai_2202(soLuong)
        val don = DonHang(
            maDon,
            ten,
            soLuong,
            vietTat,
            phanLoai
        )
        danhSach.add(don)
        soThuTu++
        adapter.notifyItemInserted(danhSach.lastIndex)
        binding.edtTenKhach.text.clear()
        binding.edtSoLuong.text.clear()

        binding.edtTenKhach.error = null
        binding.edtSoLuong.error = null
        binding.edtTenKhach.requestFocus()
    }
    private fun chonDon_2202(maDon: String){
        val don = danhSach.find { it.maDon_2202 == maDon }?: return
        maDangChon = don.maDon_2202
        binding
    }
    private fun hienThiDon_2202(){

    }
}