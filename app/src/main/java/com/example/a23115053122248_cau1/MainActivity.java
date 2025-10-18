package com.example.a23115053122248_cau1;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText edtNumber1, edtNumber2;
    Button btnSend;
    TextView txtResult;

    // Chuẩn bị để nhận kết quả trả về từ Màn hình 2
    private final ActivityResultLauncher<Intent> launcher = registerForActivityResult(
            new ActivityResultContracts.StartActivityForResult(),
            result -> {
                if (result.getResultCode() == RESULT_OK && result.getData() != null) {
                    String message = result.getData().getStringExtra("ketqua");
                    txtResult.setText("Kết quả từ màn hình 2: " + message);
                }
            }
    );

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        edtNumber1 = findViewById(R.id.edtNumber1);
        edtNumber2 = findViewById(R.id.edtNumber2);
        btnSend = findViewById(R.id.btnSend);
        txtResult = findViewById(R.id.txtResult);

        btnSend.setOnClickListener(v -> {
            int a = Integer.parseInt(edtNumber1.getText().toString());
            int b = Integer.parseInt(edtNumber2.getText().toString());

            Intent intent = new Intent(MainActivity.this, MainActivity2.class);
            intent.putExtra("so1", a);
            intent.putExtra("so2", b);
            launcher.launch(intent); // Mở màn hình 2 và chờ kết quả trả về
        });
    }
}
