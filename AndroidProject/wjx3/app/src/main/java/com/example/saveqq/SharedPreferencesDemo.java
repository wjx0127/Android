package com.example.saveqq;

import androidx.appcompat.app.AppCompatActivity;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Toast;

public class SharedPreferencesDemo extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_shared_preferences_demo);
        SharedPreferences sp = getSharedPreferences("data", MODE_PRIVATE);
        SharedPreferences.Editor editor = sp.edit();
        editor.putString("name", "张三");
        editor.putInt("age", 8);
        editor.commit();
//        SharedPreferences sp = getSharedPreferences("data", MODE_PRIVATE);
////        String data=sp.getString("name","");
////        Toast.makeText(SharedPreferencesDemo.this,data,Toast.LENGTH_LONG).show();
//        SharedPreferences.Editor editor= sp.edit();
//        editor.remove("name");
//        editor.commit();
//        editor.clear();
    }
}

