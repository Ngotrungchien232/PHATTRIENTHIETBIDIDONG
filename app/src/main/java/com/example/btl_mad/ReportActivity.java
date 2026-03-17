package com.example.btl_mad;

import androidx.appcompat.app.AppCompatActivity;
import android.database.Cursor;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import java.util.ArrayList;

public class ReportActivity extends AppCompatActivity {

    private ListView lvReport;
    private DatabaseHelper dbHelper;
    private ArrayList<String> reportData;
    private ArrayAdapter<String> adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_report);

        lvReport = findViewById(R.id.lvReport);
        dbHelper = new DatabaseHelper(this);
        reportData = new ArrayList<>();

        // Gọi hàm lấy dữ liệu từ Database
        showHighInterestSavings();
    }

    private void showHighInterestSavings() {
        Cursor cursor = dbHelper.getHighInterestSavings();

        if (cursor != null && cursor.getCount() > 0) {
            while (cursor.moveToNext()) {
                // cursor.getString(6) lấy tên Khách hàng từ câu lệnh JOIN trong DatabaseHelper
                String name = cursor.getString(6);
                double amount = cursor.getDouble(2); // Cột amount
                double rate = cursor.getDouble(3);   // Cột interest_rate

                String item = "Khách hàng: " + name +
                        "\nSố tiền: " + amount + " VNĐ" +
                        "\nLãi suất: " + rate + "%";
                reportData.add(item);
            }
            cursor.close();
        } else {
            reportData.add("Không có sổ tiết kiệm nào lãi suất > 6%");
        }

        // Đổ dữ liệu vào ListView
        adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, reportData);
        lvReport.setAdapter(adapter);
    }
}