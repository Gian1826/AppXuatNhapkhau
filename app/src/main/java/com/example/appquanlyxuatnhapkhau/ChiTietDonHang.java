package com.example.appquanlyxuatnhapkhau;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
public class ChiTietDonHang extends AppCompatActivity {
    TextView tvMaDon, tvLoaiDon, tvNgayTao, tvKhachHang;
    TextView tvSanPham, tvSoLuong, tvTongGiaTri;

    Button btnTheoDoi, btnQuayLai;

    String maDon;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_chi_tiet_don_hang);

        maDon = getIntent().getStringExtra("maDon");

        mapping();

        Intent i = getIntent();

        tvMaDon.setText("#" + maDon + " · "
                + i.getStringExtra("trangThai"));

        tvLoaiDon.setText("Loại đơn: "
                + i.getStringExtra("loaiDon"));

        tvNgayTao.setText("Ngày tạo: "
                + i.getStringExtra("ngayTao"));
    }
    private void mapping() {

        tvMaDon = findViewById(R.id.tvMaDon);
        tvLoaiDon = findViewById(R.id.tvLoaiDon);
        tvNgayTao = findViewById(R.id.tvNgayTao);
        tvKhachHang = findViewById(R.id.tvKhachHang);
        tvSanPham = findViewById(R.id.tvSanPham);
        tvSoLuong = findViewById(R.id.tvSoLuong);
        tvTongGiaTri = findViewById(R.id.tvTongGiaTri);

        btnTheoDoi = findViewById(R.id.btnTheoDoi);
        btnQuayLai = findViewById(R.id.btnQuayLai);
        btnTheoDoi.setOnClickListener(v -> {

            Intent i = new Intent(ChiTietDonHang.this,
                    VanChuyen.class);

            i.putExtras(getIntent());

            startActivity(i);
        });

        btnQuayLai.setOnClickListener(v -> finish());
    }
}
