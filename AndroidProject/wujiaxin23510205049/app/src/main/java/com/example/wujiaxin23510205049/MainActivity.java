package com.example.wujiaxin23510205049;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // 获取根布局并设置点击事件
        findViewById(android.R.id.content).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // 点击整个页面时跳转到 MainActivity
                Intent intent = new Intent(MainActivity.this, MainActivity2.class);
                startActivity(intent);

                // 可选：关闭当前 Activity，禁止返回
                // finish();
            }
        });
    }
}
