package com.example.notepad;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.text.Editable;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;

import com.example.notepad.database.MyHelper;

public class RecordActivity extends AppCompatActivity {
    private EditText content;
    private ImageView save;
    private MyHelper myHelper;
    public RecordActivity(){

    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        myHelper=new MyHelper(RecordActivity.this);
        setContentView(R.layout.activity_record);
        content=findViewById(R.id.note_content);
        save=findViewById(R.id.note_save);
        save.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String c= content.getText().toString();
                myHelper.insert(c,"2025-5-26");
                Toast.makeText(RecordActivity.this,"发布成功",Toast.LENGTH_LONG).show();
                setResult(2);
                finish();


            }
        });
    }
}