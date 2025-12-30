package com.example.notepad;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.ListView;

import com.example.notepad.adapter.NotepadAdapter;
import com.example.notepad.bean.Note;
import com.example.notepad.database.MyHelper;

import java.util.List;

public class MainActivity extends AppCompatActivity {
    private SQLiteDatabase sqLiteDatabase;
    private MyHelper myHelper;
    private ListView listView;
    private List<Note>list;
    private NotepadAdapter adapter;
    private ImageView add;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
//        生成数据库文件和数据表，初始化两条数据
        myHelper=new MyHelper(MainActivity.this);
        add=findViewById(R.id.add);
        add.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
//                从当前页面跳转到发布页面
                Intent intent=new Intent(MainActivity.this,RecordActivity.class);
                startActivityForResult(intent,1);
            }
        });
//        找到列表控件
        listView=findViewById(R.id.listview);
//        绑定数据到列表中
        bindData();
    }
//绑定数据要多次发生（增删改查），所以封装为独立的方法
    private void bindData() {
        if(list!=null){
//            增删改之后，保证所有数据都是最新的，要把原来的列表的数据清空
            list.clear();
        }
//        获取表格数据
        list=myHelper.getAllUser();
        adapter=new NotepadAdapter(MainActivity.this,list);
        listView.setAdapter(adapter);
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if(requestCode==1&&resultCode==2){
//            刷新列表数据
            bindData();
        }
    }
}