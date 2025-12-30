package com.example.mydata;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.widget.Toast;


import java.io.FileInputStream;
import java.io.IOException;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
//        写入数据到文件
//        String fileName ="data.txt";
//        String content ="hello world";
//        FileOutputStream fos=null;
//        try{
//            fos=openFileOutput(fileName,MODE_PRIVATE);
//            fos.write(content.getBytes());
//        }catch(Exception e){
//            e.printStackTrace();
//        }
//        读取文件中的数据
        String content ="";
        FileInputStream fis=null;
        try{
            fis=openFileInput("data.txt");
            byte[] buffer=new byte[fis.available()];
            fis.read(buffer);
            content=new String(buffer);
            Toast.makeText(MainActivity.this,content,Toast.LENGTH_LONG).show();
        }catch(Exception e){
            e.printStackTrace();
        }
    }
}