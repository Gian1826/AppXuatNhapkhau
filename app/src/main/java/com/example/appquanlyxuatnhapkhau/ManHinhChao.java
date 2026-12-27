package com.example.appquanlyxuatnhapkhau;

import static java.util.stream.Collectors.mapping;

import android.app.Dialog;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.widget.Button;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import java.time.Instant;

public class ManHinhChao extends AppCompatActivity {
    Button btnBatDau;
    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.manhinhchao);
        mapping();
    }
    private void mapping() {
        btnBatDau = findViewById(R.id.btnBatDau);
        btnBatDau.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(ManHinhChao.this, DangNhap.class);
                startActivity(intent);
                finish();
            }
        });
    }
}
