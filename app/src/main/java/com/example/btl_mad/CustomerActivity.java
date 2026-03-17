package com.example.btl_mad;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

public class CustomerActivity extends AppCompatActivity {

    private EditText edtName, edtCMND, edtPhone;
    private Button btnAdd, btnBack;
    private DatabaseHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_customer);

        // Ánh xạ các view
        edtName = findViewById(R.id.edtName);
        edtCMND = findViewById(R.id.edtCMND);
        edtPhone = findViewById(R.id.edtPhone);
        btnAdd = findViewById(R.id.btnAdd);
        btnBack = findViewById(R.id.btnBack);

        dbHelper = new DatabaseHelper(this);

        // Xử lý nút Thêm
        btnAdd.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String name = edtName.getText().toString().trim();
                String cmnd = edtCMND.getText().toString().trim();
                String phone = edtPhone.getText().toString().trim();

                if (name.isEmpty() || cmnd.isEmpty()) {
                    Toast.makeText(CustomerActivity.this, "Vui lòng nhập Tên và CMND", Toast.LENGTH_SHORT).show();
                } else {
                    long id = dbHelper.addCustomer(name, cmnd, phone);
                    if (id > 0) {
                        Toast.makeText(CustomerActivity.this, "Thêm khách hàng thành công!", Toast.LENGTH_SHORT).show();
                        finish(); // Đóng màn hình sau khi thêm xong
                    }
                }
            }
        });

        // Nút quay lại
        btnBack.setOnClickListener(v -> finish());
    }
}