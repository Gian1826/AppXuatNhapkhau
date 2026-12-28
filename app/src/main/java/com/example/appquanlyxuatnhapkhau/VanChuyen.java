package com.example.appquanlyxuatnhapkhau;
import android.graphics.Color;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
public class VanChuyen extends AppCompatActivity {

    TextView tvMaDonHang, tvMaVanDon;
    TextView tvDonVi, tvNoiGui, tvNoiNhan, tvCapNhat;

    TextView[] cacMoc;

    Button btnQuayLai;

    String maDon;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_van_chuyen);

        maDon = getIntent().getStringExtra("maDon");

        mapping();

        hienVanChuyen();
    }
    private void mapping() {

        tvMaDonHang = findViewById(R.id.tvMaDonHang);
        tvMaVanDon = findViewById(R.id.tvMaVanDon);
        tvDonVi = findViewById(R.id.tvDonVi);
        tvNoiGui = findViewById(R.id.tvNoiGui);
        tvNoiNhan = findViewById(R.id.tvNoiNhan);
        tvCapNhat = findViewById(R.id.tvCapNhat);

        cacMoc = new TextView[] {
                findViewById(R.id.tvDaGuiHang),
                findViewById(R.id.tvDangVanChuyen),
                findViewById(R.id.tvDaDenNoi),
                findViewById(R.id.tvGiaoThanhCong)
        };

        btnQuayLai = findViewById(R.id.btnQuayLai);

        btnQuayLai.setOnClickListener(v -> finish());
    }
    private void hienTrangThai(int buoc) {

        String[] ten = {
                "Đã gửi hàng",
                "Đang vận chuyển",
                "Đã đến nơi",
                "Giao hàng thành công"
        };

        for (int i = 0; i < cacMoc.length; i++) {

            String dau = "○";
            String mau = "#666666";

            if (i < buoc || buoc == 3) {
                dau = "✓";
                mau = "#16803C";

            } else if (i == buoc) {
                dau = "●";
                mau = "#1558C9";
            }

            cacMoc[i].setText(dau + "   " + ten[i]);
            cacMoc[i].setTextColor(Color.parseColor(mau));
        }
    }
    private String layChu(String key) {
        String s = getIntent().getStringExtra(key);

        return s == null || s.trim().isEmpty()
                ? "—" : s.trim();
    }
    private void hienVanChuyen() {

        tvMaDonHang.setText("Đơn hàng #" + maDon);

        tvMaVanDon.setText("Mã vận đơn: "
                + layChu("maVanDon"));

        tvDonVi.setText("Đơn vị: "
                + layChu("donVi"));

        tvNoiGui.setText("Nơi gửi: "
                + layChu("noiGui"));

        tvNoiNhan.setText("Nơi nhận: "
                + layChu("noiNhan"));

        tvCapNhat.setText("Cập nhật: "
                + layChu("capNhat"));

        int buoc = -1;

        switch (layChu("trangThai")) {

            case "Đã gửi":
            case "Đã gửi hàng":
                buoc = 0;
                break;

            case "Đang vận chuyển":
                buoc = 1;
                break;

            case "Đến nơi":
            case "Đã đến nơi":
                buoc = 2;
                break;

            case "Đã giao":
            case "Giao hàng thành công":
                buoc = 3;
                break;
        }

        hienTrangThai(buoc);
    }

}