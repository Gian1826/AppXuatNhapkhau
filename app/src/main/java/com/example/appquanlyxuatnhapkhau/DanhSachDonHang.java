package com.example.appquanlyxuatnhapkhau;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.ArrayAdapter;
import java.util.ArrayList;
import java.util.Locale;
import java.util.List;
import android.content.Intent;
import androidx.appcompat.app.AppCompatActivity;

public class DanhSachDonHang extends AppCompatActivity {
    EditText edtTim;
    RadioGroup rgLoai;
    RadioButton rbTatCa, rbNhap, rbXuat;
    ListView lvDonHang;
    Button btnVeTrangChu;
    ArrayList<String> danhSachHienThi = new ArrayList<>();
    ArrayAdapter<String> adapter;
    private final List<String[]> donDaLoc = new ArrayList<>();

    private List<String[]> danhSachDonHang = new ArrayList<>();    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_danh_sach_don_hang);
        mapping();
    }

    private void mapping() {
        edtTim = findViewById(R.id.edtTim);
        rgLoai = findViewById(R.id.rgLoai);
        rbTatCa = findViewById(R.id.rbTatCa);
        rbNhap = findViewById(R.id.rbNhap);
        rbXuat = findViewById(R.id.rbXuat);
        lvDonHang = findViewById(R.id.lvDonHang);
        btnVeTrangChu = findViewById(R.id.btnVeTrangChu);
        adapter = new ArrayAdapter<>(this,
                android.R.layout.simple_list_item_1,
                danhSachHienThi);

        lvDonHang.setAdapter(adapter);
        lvDonHang.setOnItemClickListener((parent, view, viTri, id) -> {

            String[] don = donDaLoc.get(viTri);

            Intent i = new Intent(DanhSachDonHang.this,
                    ChiTietDonHang.class);

            i.putExtra("maDon", don[0]);
            i.putExtra("trangThai", don[1]);
            i.putExtra("loaiDon", don[2]);
            i.putExtra("ngayTao", don[3]);
            if (don.length > 4)
                i.putExtra("maVanDon", don[4]);

            if (don.length > 5)
                i.putExtra("donVi", don[5]);

            if (don.length > 6)
                i.putExtra("noiGui", don[6]);

            if (don.length > 7)
                i.putExtra("noiNhan", don[7]);

            if (don.length > 8)
                i.putExtra("capNhat", don[8]);

            startActivity(i);
        });

        locDonHang();
        rgLoai.setOnCheckedChangeListener((group, checkedId) -> {
            locDonHang();
        });
        edtTim.addTextChangedListener(new TextWatcher() {

            @Override
            public void beforeTextChanged(CharSequence s,
                                          int start, int count, int after) {

            }

            @Override
            public void onTextChanged(CharSequence s,
                                      int start, int before, int count) {
                locDonHang();
            }

            @Override
            public void afterTextChanged(Editable s) {

            }
        });

        btnVeTrangChu.setOnClickListener(v -> finish());
    }
    private void locDonHang() {

        String tuKhoa = edtTim.getText().toString()
                .trim().replace("#", "").toUpperCase(Locale.ROOT);

        danhSachHienThi.clear();
        donDaLoc.clear();

        for (String[] don : danhSachDonHang) {

            String maDon = don[0];
            String trangThai = don[1];
            String loaiDon = don[2];
            String ngayTao = don[3];

            boolean dungLoai = rbTatCa.isChecked()
                    || (rbNhap.isChecked() && loaiDon.equals("Nhập khẩu"))
                    || (rbXuat.isChecked() && loaiDon.equals("Xuất khẩu"));

            if (maDon.contains(tuKhoa) && dungLoai) {

                String noiDung = "#" + maDon + " · " + trangThai
                        + "\n" + loaiDon + " · " + ngayTao;

                danhSachHienThi.add(noiDung);
                donDaLoc.add(don);
            }
        }

        adapter.notifyDataSetChanged();
    }
}
