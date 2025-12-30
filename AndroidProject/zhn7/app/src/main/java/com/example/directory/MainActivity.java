package com.example.directory;

import androidx.appcompat.app.AppCompatActivity;

import android.content.ContentValues;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity implements View.OnClickListener {
    MyHelper myHelper;
    private EditText name,phone;
    private Button add,query,update,delete;
    private TextView show;
    private SQLiteDatabase sqLiteDatabase;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        myHelper=new MyHelper(MainActivity.this);

        name=findViewById(R.id.et_name);
        phone=findViewById(R.id.et_phone);
        add=findViewById(R.id.btn_add);
        query=findViewById(R.id.btn_query);
        update=findViewById(R.id.btn_update);
        delete=findViewById(R.id.btn_delete);
        show=findViewById(R.id.tv_show);

        add.setOnClickListener(this);
        query.setOnClickListener(this);
        update.setOnClickListener(this);
        delete.setOnClickListener(this);

    }

    @Override
    public void onClick(View view) {

//        Toast.makeText(MainActivity.this, "你点击了按钮", Toast.LENGTH_SHORT).show();
        switch (view.getId()){
            case R.id.btn_add:
                String nameStr = name.getText().toString();
                String phoneStr = phone.getText().toString();
                ContentValues values = myHelper.insert(nameStr, phoneStr);
                Toast.makeText(MainActivity.this, "添加成功！", Toast.LENGTH_SHORT).show();
                break;
            case R.id.btn_query:
                String data=myHelper.getall();
                show.setText(data);
                Toast.makeText(MainActivity.this, "你点击了查询按钮", Toast.LENGTH_SHORT).show();
                break;
            case R.id.btn_update:
                String n = name.getText().toString();
                String p = phone.getText().toString();
                int updatedRows = myHelper.update(n, p);
                Toast.makeText(MainActivity.this, "修改成功！", Toast.LENGTH_SHORT).show();
                break;
            case R.id.btn_delete:
                String names = name.getText().toString();
                String phones = phone.getText().toString();
                int deletedRows  = myHelper.delete(names,phones);
                Toast.makeText(MainActivity.this, "删除成功！", Toast.LENGTH_SHORT).show();

                break;
        }
    }
}