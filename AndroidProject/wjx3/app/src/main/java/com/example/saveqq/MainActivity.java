package com.example.saveqq;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import java.util.Map;

public class MainActivity extends AppCompatActivity {
    private EditText username,password;
    private Button login;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        username=findViewById(R.id.username);
        password=findViewById(R.id.password);
        login=findViewById(R.id.login);
//        Map<String ,String>user=FileUtil.getUserInfo(MainActivity.this);
        Map<String ,String>user=SPUtil.getUserInfo(MainActivity.this);
        if(user!=null){
            username.setText(user.get("username"));
            password.setText(user.get("password"));
        }
        login.setOnClickListener(new View.OnClickListener(){
        @Override
        public void onClick (View view){
            String useranmetxt = username.getText().toString();
            String passwordtxt = password.getText().toString();
            if(TextUtils.isEmpty(useranmetxt) ||TextUtils.isEmpty(passwordtxt)){
                Toast.makeText(MainActivity.this,"用户名或者密码不能为空",Toast.LENGTH_LONG).show();
                return;
            }else if(SPUtil.saveUser(MainActivity.this, useranmetxt, passwordtxt)){
                Toast.makeText(MainActivity.this,"数据写入成功!",Toast.LENGTH_LONG).show();
            }else {
                Toast.makeText(MainActivity.this,"数据写入失败!",Toast.LENGTH_LONG).show();
            }

        }
    });
}
}