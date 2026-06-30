package com.example.taxigruz;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DatabaseHelper extends SQLiteOpenHelper {

    private static final String DB_NAME = "taxigruz.db";
    private static final int DB_VERSION = 1;
    private static final String TABLE = "users";

    public DatabaseHelper(Context context) {
        super(context, DB_NAME, null, DB_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE " + TABLE +
                " (id INTEGER PRIMARY KEY AUTOINCREMENT, login TEXT, password TEXT)");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE);
        onCreate(db);
    }

    public void saveUser(String login, String password) {
        SQLiteDatabase db = getWritableDatabase();
        db.execSQL("DELETE FROM " + TABLE);
        ContentValues cv = new ContentValues();
        cv.put("login", login);
        cv.put("password", password);
        db.insert(TABLE, null, cv);
    }

    public String getLogin() {
        SQLiteDatabase db = getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT login FROM " + TABLE + " LIMIT 1", null);
        if (cursor.moveToFirst()) {
            String login = cursor.getString(0);
            cursor.close();
            return login;
        }
        cursor.close();
        return "Username";
    }
}
