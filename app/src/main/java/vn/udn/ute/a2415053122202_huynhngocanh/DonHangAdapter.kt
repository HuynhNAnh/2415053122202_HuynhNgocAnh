package vn.udn.ute.a2415053122202_huynhngocanh

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import java.text.NumberFormat
import java.util.Locale
import vn.udn.ute.a2415053122202_huynhngocanh.databinding.ItemDonHangBinding
class DonHangAdapter(
    private val danhSach: MutableList<DonHang>,
    private val onClick: (String)-> Unit
) : RecyclerView.Adapter<DonHangAdapter.ViewHolder>(){
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ViewHolder {
        val binding = ItemDonHangBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(
        holder: ViewHolder,
        position: Int
    ) {
        val don = danhSach[position]
        holder.binding.txtMaTen.text =
            "${don.maDon_2202}-${don.tenKhach_2202}"
        holder.binding.txtSoLuong.text = "So ly: ${don.soLuong_2202}"
        holder.binding.txtTienGoc.text = "Tien goc: ${don.soLuong_2202 * 10000}VND"
        holder.binding.txtVietTat.text = don.tenVietTat_2202
        holder.binding.txtPhanLoai.text = don.nhomPhanLoai_2202
        holder.binding.root.setOnClickListener {
            onClick(don.maDon_2202)
        }
    }

    override fun getItemCount(): Int {
        return danhSach.size
    }

    class ViewHolder(
        val binding: ItemDonHangBinding
    ) : RecyclerView.ViewHolder(binding.root)
}