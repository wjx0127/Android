package com.example.fragmentdemo;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentTransitionImpl;

import android.app.FragmentTransaction;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

public class MainActivity extends AppCompatActivity {
    private FragmentTransaction beginTransaction;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        Fa a=new Fa();
        beginTransaction=getFragmentManager().beginTransaction();
        beginTransaction.replace(R.id.content,a);
        beginTransaction.commit();
        //    找到电视按钮
        Button btn2=findViewById(R.id.btn2);
        btn2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Fb b=new Fb();
                beginTransaction=getFragmentManager().beginTransaction();
                beginTransaction.replace(R.id.content,b);
                beginTransaction.commit();
            }
        });

        Button btn1=findViewById(R.id.btn1);
        btn1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Fa b=new Fa();
                beginTransaction=getFragmentManager().beginTransaction();
                beginTransaction.replace(R.id.content,a);
                beginTransaction.commit();
            }
        });
    }

}