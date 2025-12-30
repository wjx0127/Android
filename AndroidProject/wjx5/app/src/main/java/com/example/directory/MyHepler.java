package com.example.directory;

import android.annotation.SuppressLint;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import androidx.annotation.Nullable;

public class MyHepler extends SQLiteOpenHelper {
    private SQLiteDatabase sqLiteDatabase;

    public MyHepler(@Nullable Context context) {
//1.创建数据库文件
        super(context, "directory.db", null, 1);
        sqLiteDatabase = this.getWritableDatabase();
    }

    @Override
    public void onCreate(SQLiteDatabase sqLiteDatabase) {

//        2.创建数据表
        sqLiteDatabase.execSQL("create table information(id integer primary key Autoincrement,name varchar(20),phone varchar(20))");

//        3.写入数据表
        sqLiteDatabase.execSQL("insert into information(name,phone)values('小明','138566555')");
        sqLiteDatabase.execSQL("insert into information(name,phone)values('张三','128252036')");

    }

    @Override
    public void onUpgrade(SQLiteDatabase sqLiteDatabase, int i, int i1) {


    }

    public void insert(String name, String phone) {
        ContentValues values = new ContentValues();
        values.put("name", name);
        values.put("phone", phone);
        long id = sqLiteDatabase.insert("information", null, values);
//        sqLiteDatabase.close();
    }

    //        删除一条数据
    public int delete(String name) {
        int number = sqLiteDatabase.delete("information", "name=?", new String[]{name + ""});
//        sqLiteDatabase.close();
        return number;
    }

    public int update(String name, String phone) {
        ContentValues values = new ContentValues();
        values.put("phone", phone);
        int number = sqLiteDatabase.update("information", values, "name=?", new String[]{name});
//        sqLiteDatabase.close();
        return number;
    }

    //读取表所有数据
    public String find(int id) {
        Cursor cursor = sqLiteDatabase.query("information", null, "_id=?", new String[]{id + ""}, null, null, null);
        String data = "";
        if (cursor.getCount() != 0) {
            while (cursor.moveToNext()) {
                @SuppressLint("Range") String _id = cursor.getString(cursor.getColumnIndex("_id"));
                @SuppressLint("Range") String name = cursor.getString(cursor.getColumnIndex("name"));
                @SuppressLint("Range") String phone = cursor.getString(cursor.getColumnIndex("phone"));
                data += _id + name + phone + "\n";
            }
        }
        return data;
    }

    public String getAll() {
        Cursor cursor = sqLiteDatabase.query("information",null,null,null,null,null,null);
        String data = "";
        if (cursor.getCount() != 0) {
            while (cursor.moveToNext()) {
                @SuppressLint("Range") String _id = cursor.getString(cursor.getColumnIndex("id"));
                @SuppressLint("Range") String name = cursor.getString(cursor.getColumnIndex("name"));
                @SuppressLint("Range") String phone = cursor.getString(cursor.getColumnIndex("phone"));
                data += _id + name + phone + "\n";
            }
        }
        return data;
    }

}
