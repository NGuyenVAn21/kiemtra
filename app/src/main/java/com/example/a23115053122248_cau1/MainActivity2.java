package com.example.a23115053122248_cau1;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity2 extends AppCompatActivity {

    TextView txtReceive;
    Button btnBack;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main2);

        txtReceive = findViewById(R.id.txtReceive);
        btnBack = findViewById(R.id.btnBack);

        // Nhận dữ liệu từ màn hình 1
        Intent intent = getIntent();
        int a = intent.getIntExtra("so1", 0);
        int b = intent.getIntExtra("so2", 0);
        int tong = a + b;

        txtReceive.setText("Tổng của " + a + " + " + b + " = " + tong);

        // Gửi kết quả ngược về Màn hình 1
        btnBack.setOnClickListener(v -> {
            Intent backIntent = new Intent();
            backIntent.putExtra("ketqua", "Tổng là: " + tong);
            setResult(RESULT_OK, backIntent);
            finish(); // Đóng Màn hình 2, quay về Màn hình 1
        });
    }
}
