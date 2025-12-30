package com.example.notepad.database;

import android.annotation.SuppressLint;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import androidx.annotation.Nullable;

import com.example.notepad.bean.Note;

import java.util.ArrayList;
import java.util.List;

public class MyHelper extends SQLiteOpenHelper {

    private SQLiteDatabase sqLiteDatabase;

    public MyHelper(@Nullable Context context) {
        super(context, "mynotepad.db", null, 1);
        sqLiteDatabase=this.getWritableDatabase();
    }

    @Override
    public void onCreate(SQLiteDatabase sqLiteDatabase) {
        sqLiteDatabase.execSQL("create table information(id INTEGER PRIMARY KEY AUTOINCREMENT,content text ,notetime VARCHAR(20))");
        sqLiteDatabase.execSQL("insert into information (content,notetime) values ('测试数据111','2025-05-19')");
        sqLiteDatabase.execSQL("insert into information (content,notetime) values ('测试数据222','2025-05-19')");

    }

    @Override
    public void onUpgrade(SQLiteDatabase sqLiteDatabase, int i, int i1) {

    }

//    读取所有笔记
    public List<Note>getAllUser(){
        List<Note> list=new ArrayList<>();
        Cursor cursor=sqLiteDatabase.query("information",null,null,null,null,null,null);
        while (cursor.moveToNext()){
//            把读取到的数据封装到日记note对象中
            Note note=new Note();
            note.setId(cursor.getString(0));
//            内容
            note.setContent(cursor.getString(1));
//            事件
            note.setNotetime(cursor.getString(2));
//            把日记对象压入列表list中
            list.add(note);
        }
        return list;
    }
//    写入一条数据
    public void insert(String name, String phone){
        ContentValues values=new ContentValues();
        values.put("content",name);
        values.put("notetime",phone);
        long id= sqLiteDatabase.insert("information",null,values);
//        sqLiteDatabase.close();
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
        sqLiteDatabase.close();
        return number;
    }
    public String find(int id){
        Cursor cursor=sqLiteDatabase.query("information",null,"_id=?",new String[]{id+""},null,null,null);
        String data="";
        if(cursor.getCount()!=0){
            while(cursor.moveToNext()){
                @SuppressLint("Range") String _id=cursor.getString(cursor.getColumnIndex("id"));
                @SuppressLint("Range")String name=cursor.getString(cursor.getColumnIndex("name"));
                @SuppressLint("Range")String phone=cursor.getString(cursor.getColumnIndex("phone"));
                data+=_id+name+phone+"\n";
            }
        }
        return data;
    }
//读取本表所有数据
    public String getall(){
        Cursor cursor=sqLiteDatabase.query("information",null,null,null,null,null,null);
//        读取到的数据
        String data="";
        if(cursor.getCount()!=0){
            while(cursor.moveToNext()){
                @SuppressLint("Range") String _id=cursor.getString(cursor.getColumnIndex("id"));
                @SuppressLint("Range")String name=cursor.getString(cursor.getColumnIndex("name"));
                @SuppressLint("Range")String phone=cursor.getString(cursor.getColumnIndex("phone"));
                data+=_id+name+phone+"\n";
            }
        }
        return data;
    }


}
