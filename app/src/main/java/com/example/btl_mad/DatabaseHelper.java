package com.example.btl_mad;

import android.content.ContentValues;
import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DatabaseHelper extends SQLiteOpenHelper {

    // Tên cơ sở dữ liệu và phiên bản
    public static final String DATABASE_NAME = "BankManagement.db";
    public static final int DATABASE_VERSION = 1;

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        // Tạo bảng Khách hàng
        db.execSQL("CREATE TABLE Customer (id INTEGER PRIMARY KEY AUTOINCREMENT, name TEXT, cmnd TEXT, phone TEXT)");

        // Tạo bảng Sổ tiết kiệm (có liên kết với id khách hàng)
        db.execSQL("CREATE TABLE Savings (id INTEGER PRIMARY KEY AUTOINCREMENT, customer_id INTEGER, amount REAL, interest_rate REAL, term INTEGER, date TEXT)");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS Customer");
        db.execSQL("DROP TABLE IF EXISTS Savings");
        onCreate(db);
    }

    // Hàm Thêm Khách hàng
    public long addCustomer(String name, String cmnd, String phone) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("name", name);
        values.put("cmnd", cmnd);
        values.put("phone", phone);
        return db.insert("Customer", null, values);
    }
    // 1. Lấy toàn bộ danh sách khách hàng để chọn khi lập sổ
    public android.database.Cursor getAllCustomers() {
        SQLiteDatabase db = this.getReadableDatabase();
        return db.rawQuery("SELECT * FROM Customer", null);
    }

    // 2. Hàm thêm Sổ tiết kiệm mới
    public long addSavings(int customerId, double amount, double rate, int term, String date) {
        SQLiteDatabase db = this.getWritableDatabase();
        android.content.ContentValues values = new android.content.ContentValues();
        values.put("customer_id", customerId);
        values.put("amount", amount);
        values.put("interest_rate", rate);
        values.put("term", term);
        values.put("date", date);
        return db.insert("Savings", null, values);
    }

    // 3. Hàm lấy danh sách sổ có lãi suất > 6% (Dùng cho báo cáo)
    public android.database.Cursor getHighInterestSavings() {
        SQLiteDatabase db = this.getReadableDatabase();
        // Câu lệnh SQL Join để lấy tên khách hàng từ bảng Customer
        return db.rawQuery("SELECT Savings.*, Customer.name FROM Savings " +
                "INNER JOIN Customer ON Savings.customer_id = Customer.id " +
                "WHERE Savings.interest_rate > 6", null);
    }
}
