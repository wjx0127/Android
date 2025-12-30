package com.example.directory;

import android.annotation.SuppressLint;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import androidx.annotation.Nullable;

public class MyHelper extends SQLiteOpenHelper {

    private SQLiteDatabase sqLiteDatabase;

    public MyHelper(@Nullable Context context) {
        super(context, "directory.db", null, 1);
        sqLiteDatabase=this.getWritableDatabase();
    }

    @Override
    public void onCreate(SQLiteDatabase sqLiteDatabase) {
        sqLiteDatabase.execSQL("create table information(id INTEGER PRIMARY KEY AUTOINCREMENT,name VARCHAR(20),phone VARCHAR(20))");
        sqLiteDatabase.execSQL("insert into information (name,phone) values ('apple','1371245')");
        sqLiteDatabase.execSQL("insert into information (name,phone) values ('cake','1234567')");

    }

    @Override
    public void onUpgrade(SQLiteDatabase sqLiteDatabase, int i, int i1) {

    }

    public ContentValues insert(String name, String phone){
        ContentValues values=new ContentValues();
        values.put("name",name);
        values.put("phone",phone);
        long id= sqLiteDatabase.insert("information",null,values);
//        sqLiteDatabase.close();
        return values;
    }

    public int delete(String name, String phone) {
        // Delete based on both name and phone
        int number = sqLiteDatabase.delete("information", "name=? AND phone=?", new String[]{name, phone});
        return number;
    }

    public int update(String name,String phone){
        ContentValues values=new ContentValues();
        values.put("phone",phone);
        int number=sqLiteDatabase.update("information",values,"name=?",new String[]{name});
//        sqLiteDatabase.close();
        return number;
    }

    public String getall(){
        Cursor cursor=sqLiteDatabase.query("information",null,null,null,null,null,null);
        String data="";
        if(cursor.getCount()!=0){
            while(cursor.moveToNext()){
                @SuppressLint("Range") String _id=cursor.getString(cursor.getColumnIndex("id"));
                @SuppressLint("Range")String name=cursor.getString(cursor.getColumnIndex("name"));
                @SuppressLint("Range")String price=cursor.getString(cursor.getColumnIndex("phone"));
                data+=_id+name+price+"\n";
            }
        }
        return data;
    }


}
