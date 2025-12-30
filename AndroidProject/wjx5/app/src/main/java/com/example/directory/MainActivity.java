package com.example.directory;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity implements View.OnClickListener {
    MyHepler myHepler;
    private EditText name,phone;
    private Button add,query,update,delete;
    private TextView show;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        MyHepler myHepler=new MyHepler(MainActivity.this);
//        找到控件
        name=findViewById(R.id.et_name);
        phone=findViewById(R.id.et_phone);
        add=findViewById(R.id.btn_add);
        query=findViewById(R.id.btn_query);
        update=findViewById(R.id.btn_update);
        delete=findViewById(R.id.btn_delete);
        show=findViewById(R.id.tv_show);
//        给四个按钮添加同一个动作
        add.setOnClickListener(this);
        query.setOnClickListener(this);
        update.setOnClickListener(this);
        delete.setOnClickListener(this);
    }
//四个按钮共同低级处理方法
    @Override
    public void onClick(View view) {
        String n=name.getText().toString();
        String p=phone.getText().toString();

        switch (view.getId()){
//            点击了解按钮
            case R.id.btn_add:

                myHepler.insert(n,p);
                Toast.makeText(MainActivity.this,"数据添加成功！",Toast.LENGTH_SHORT).show();
                break;
            case R.id.btn_query:
                String data=myHepler.getAll();
                show.setText(data);
                break;
            case R.id.btn_update:
            if(myHepler.update(n,p)>0){
                Toast.makeText(MainActivity.this,"数据更新成功！",Toast.LENGTH_SHORT).show();
            }
                break;
            case R.id.btn_delete:
                if(myHepler.delete(n)>0){
                    Toast.makeText(MainActivity.this,"数据删除成功！",Toast.LENGTH_SHORT).show();
                }
                break;
        }
    }
}