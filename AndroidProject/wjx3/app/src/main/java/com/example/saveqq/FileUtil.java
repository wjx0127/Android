package com.example.saveqq;

import android.content.Context;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

public class FileUtil {
    private static String content;

    public static boolean saveUser(Context context, String username, String password){
        String fileName="data.txt";
//        String content="99999988888hello world";
        FileOutputStream fos=null;
        try{
            fos=context.openFileOutput(fileName,context.MODE_PRIVATE);
            fos.write((username+":"+password).getBytes());
            return true;
        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }
    public static Map<String,String> getUserInfo(Context context){
        String fileName="";
        FileInputStream fis=null;
        try{
            fis=context.openFileInput("data.txt");
            byte[]buffer=new byte[fis.available()];
            fis.read(buffer);
            content=new String(buffer);
            Map<String,String>userMap=new HashMap<>();
            String[]infos=content.split(":");
            userMap.put("username",infos[0]);
            userMap.put("password",infos[1]);
            return userMap;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }finally {
            try{
                if(fis !=null){
                    fis.close();
                }
            }catch(IOException e){
                e.printStackTrace();
            }


    }
}
}

