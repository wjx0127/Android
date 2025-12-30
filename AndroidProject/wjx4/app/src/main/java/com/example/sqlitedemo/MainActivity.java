package com.example.sqlitedemo;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
//        创建数据库
        MyHepler myHepler=new MyHepler(MainActivity.this);
//        测试插入一条数据方法
//        myHepler.insert("pear","12");
//        myHepler.delete(4);
//        myHepler.update("apple","80");
//测试读取所有数据方法
//        Toast.makeText(MainActivity.this,myHepler.find(2),Toast.LENGTH_LONG).show();
        Toast.makeText(MainActivity.this,myHepler.getAll(),Toast.LENGTH_LONG).show();
    }
}