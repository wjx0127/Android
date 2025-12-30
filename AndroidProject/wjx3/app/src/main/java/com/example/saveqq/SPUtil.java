package com.example.saveqq;

import static android.content.Context.MODE_PRIVATE;

import android.content.Context;
import android.content.SharedPreferences;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

public class SPUtil {
    private static String content;

    public static boolean saveUser(Context context, String username, String password){

        SharedPreferences sp = context.getSharedPreferences("data", MODE_PRIVATE);
        SharedPreferences.Editor editor = sp.edit();
        editor.putString("username", username);
        editor.putString("password", password);
        editor.commit();

        return true;
    }
    public static Map<String,String> getUserInfo(Context context){
        SharedPreferences sp = context.getSharedPreferences("data", MODE_PRIVATE);
        String username=sp.getString("username", "");
        String password=sp.getString("password", "");
        Map<String ,String>userMap=new HashMap<>();
        userMap.put("username",username);
        userMap.put("password",password);
        return userMap;


    }
}


