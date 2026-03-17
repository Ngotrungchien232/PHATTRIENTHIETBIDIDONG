package com.example.btl_mad;

import androidx.appcompat.app.AppCompatActivity;
import android.database.Cursor;
import android.os.Bundle;
import android.widget.*;
import java.util.ArrayList;

public class SavingsActivity extends AppCompatActivity {
    Spinner spnCustomer;
    EditText edtAmount, edtRate, edtTerm;
    Button btnSave;
    DatabaseHelper dbHelper;
    ArrayList<Integer> customerIds = new ArrayList<>(); // Lưu ID để dùng khi lưu sổ

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_savings);

        dbHelper = new DatabaseHelper(this);
        spnCustomer = findViewById(R.id.spnCustomer);
        edtAmount = findViewById(R.id.edtAmount);
        edtRate = findViewById(R.id.edtRate);
        edtTerm = findViewById(R.id.edtTerm);
        btnSave = findViewById(R.id.btnSaveSavings);

        loadCustomerSpinner();

        btnSave.setOnClickListener(v -> {
            int selectedPos = spnCustomer.getSelectedItemPosition();
            if (selectedPos != AdapterView.INVALID_POSITION) {
                int cusId = customerIds.get(selectedPos);
                double amount = Double.parseDouble(edtAmount.getText().toString());
                double rate = Double.parseDouble(edtRate.getText().toString());
                int term = Integer.parseInt(edtTerm.getText().toString());

                dbHelper.addSavings(cusId, amount, rate, term, "09/02/2026");
                Toast.makeText(this, "Lập sổ thành công!", Toast.LENGTH_SHORT).show();
                finish();
            }
        });
    }

    private void loadCustomerSpinner() {
        Cursor cursor = dbHelper.getAllCustomers();
        ArrayList<String> names = new ArrayList<>();
        while (cursor.moveToNext()) {
            customerIds.add(cursor.getInt(0)); // Lấy ID
            names.add(cursor.getString(1));    // Lấy Tên
        }
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, names);
        spnCustomer.setAdapter(adapter);
    }
}