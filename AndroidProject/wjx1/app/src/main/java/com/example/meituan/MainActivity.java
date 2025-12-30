package com.example.meituan;

import androidx.appcompat.app.AppCompatActivity;


import android.app.Fragment;
import android.app.FragmentManager;
import android.app.FragmentTransaction;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

public class MainActivity extends AppCompatActivity {
    private FragmentManager fragmentManager;
    private FragmentTransaction fragmentTransaction;
    private Fragment leftFM;
    private TextView tv_recommend, tv_must_buy;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        fragmentManager = getFragmentManager();
        leftFM = fragmentManager.findFragmentById(R.id.left);
        tv_recommend = leftFM.getView().findViewById(R.id.tv_recommend);
        tv_must_buy = leftFM.getView().findViewById(R.id.tv_must_buy);
        tv_recommend.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                RightFragment rightFM = new RightFragment();
                rightFM.setItem(1);
                fragmentTransaction = getFragmentManager().beginTransaction();
                fragmentTransaction.replace(R.id.right, rightFM);
                fragmentTransaction.commit();
            }
        });
        tv_must_buy.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                RightFragment rightFM = new RightFragment();
                rightFM.setItem(2);
                fragmentTransaction = getFragmentManager().beginTransaction();
                fragmentTransaction.remove(rightFM);
                fragmentTransaction.replace(R.id.right, rightFM);
                fragmentTransaction.commit();
            }
        });
    }
}