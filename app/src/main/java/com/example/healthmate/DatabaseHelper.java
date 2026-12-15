
package com.example.healthmate;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.util.ArrayList;

public class DatabaseHelper extends SQLiteOpenHelper {

    public DatabaseHelper(Context context) {
        super(context, "HealthMate.db", null, 1);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {

        String query = "CREATE TABLE health_records (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "heart_rate TEXT, " +
                "blood_pressure TEXT, " +
                "weight TEXT, " +
                "record_date TEXT)";

        db.execSQL(query);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db,
                          int oldVersion, int newVersion) {

        db.execSQL("DROP TABLE IF EXISTS health_records");
        onCreate(db);
    }

    // Insert health record
    public boolean insertHealthRecord(String heartRate,
                                      String bloodPressure,
                                      String weight,
                                      String date) {

        SQLiteDatabase db = this.getWritableDatabase();

        ContentValues values = new ContentValues();

        values.put("heart_rate", heartRate);
        values.put("blood_pressure", bloodPressure);
        values.put("weight", weight);
        values.put("record_date", date);

        long result = db.insert(
                "health_records", null, values);

        return result != -1;
    }

    // Get all health records
    public ArrayList<HealthRecord> getAllHealthRecords() {

        ArrayList<HealthRecord> healthList = new ArrayList<>();

        SQLiteDatabase db = this.getReadableDatabase();

        Cursor cursor = db.rawQuery(
                "SELECT * FROM health_records ORDER BY id DESC",
                null
        );

        if (cursor.moveToFirst()) {

            do {
                int id = cursor.getInt(
                        cursor.getColumnIndexOrThrow("id"));

                String heartRate = cursor.getString(
                        cursor.getColumnIndexOrThrow("heart_rate"));

                String bloodPressure = cursor.getString(
                        cursor.getColumnIndexOrThrow("blood_pressure"));

                String weight = cursor.getString(
                        cursor.getColumnIndexOrThrow("weight"));

                String date = cursor.getString(
                        cursor.getColumnIndexOrThrow("record_date"));

                HealthRecord record = new HealthRecord(
                        id, heartRate, bloodPressure, weight, date
                );

                healthList.add(record);

            } while (cursor.moveToNext());
        }

        cursor.close();

        return healthList;
    }
}
