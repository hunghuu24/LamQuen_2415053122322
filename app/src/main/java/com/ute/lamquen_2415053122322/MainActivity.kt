package com.ute.lamquen_2415053122322

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

data class LuotNhan(
    val maLuot_2322: String,
    val hoTen_2322: String,
    val soLuong_2322: Int
)

fun String.chuanHoaTen_2322(): String = trim()

object QuyTacPhieu_2322 {
    fun taoMaPhieu_2322(soThuTu: Int): String = "L$soThuTu"
}

class MainActivity : AppCompatActivity() {

    var luotCuoi_2322: LuotNhan? = null

    private var soThuTu_2322: Int = 0

    private lateinit var txtSinhVien: TextView
    private lateinit var edtTen: EditText
    private lateinit var edtSoLuong: EditText
    private lateinit var btnKiemTra: Button
    private lateinit var btnXoa: Button
    private lateinit var txtKetQua: TextView
    private lateinit var txtMaLuot: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        txtSinhVien = findViewById(R.id.txtSinhVien)
        edtTen = findViewById(R.id.edtTen)
        edtSoLuong = findViewById(R.id.edtSoLuong)
        btnKiemTra = findViewById(R.id.btnKiemTra)
        btnXoa = findViewById(R.id.btnXoa)
        txtKetQua = findViewById(R.id.txtKetQua)
        txtMaLuot = findViewById(R.id.txtMaLuot)

        btnKiemTra.setOnClickListener {
            kiemTra_2322()
        }

        btnXoa.setOnClickListener {
            xoa_2322()
        }
    }

    fun kiemTra_2322() {
        edtTen.error = null
        edtSoLuong.error = null

        val tenChuanHoa = edtTen.text?.toString().orEmpty().chuanHoaTen_2322()
        val soLuongText = edtSoLuong.text?.toString().orEmpty().trim()
        val soLuong = soLuongText.toIntOrNull()

        val tenHopLe = tenChuanHoa.length in 2..40
        val soLuongHopLe = soLuong != null && soLuong in 1..9

        if (!tenHopLe) {
            edtTen.error = "Họ tên phải từ 2 đến 40 ký tự"
        }
        if (!soLuongHopLe) {
            edtSoLuong.error = "Số lượng phải là số nguyên từ 1 đến 9"
        }

        if (!tenHopLe || !soLuongHopLe) {
            luotCuoi_2322 = null
            txtKetQua.text = ""
            txtMaLuot.text = ""
            return
        }

        soThuTu_2322 += 1
        val maPhieu = QuyTacPhieu_2322.taoMaPhieu_2322(soThuTu_2322)
        luotCuoi_2322 = LuotNhan(
            maLuot_2322 = maPhieu,
            hoTen_2322 = tenChuanHoa,
            soLuong_2322 = soLuong!!
        )

        val luotHienTai = luotCuoi_2322 ?: return
        txtMaLuot.text = luotHienTai.maLuot_2322
        txtKetQua.text = "Xin chào ${luotHienTai.hoTen_2322}, số lượng: ${luotHienTai.soLuong_2322}"
    }

    fun xoa_2322() {
        edtTen.text?.clear()
        edtSoLuong.text?.clear()
        edtTen.error = null
        edtSoLuong.error = null
        txtKetQua.text = ""
        txtMaLuot.text = ""
        luotCuoi_2322 = null
    }
}
