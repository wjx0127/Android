package com.example.notepad.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import com.example.notepad.R;
import com.example.notepad.bean.Note;

import java.util.List;

public class NotepadAdapter extends BaseAdapter {
    private LayoutInflater layoutInfalter;
    private List<Note> list;

    public NotepadAdapter(Context context, List<Note>list){
        this.list=list;
        this.layoutInfalter= LayoutInflater.from(context);
    }
//数据总条数
    @Override
    public int getCount() {
        return list.size();
    }
//当前数据行
    @Override
    public Object getItem(int i) {
        return list.get(i);
    }
//当前数据行位置
    @Override
    public long getItemId(int i) {
        return i;
    }
//找到数据绑定模版，并绑定到模板控件上
    @Override
    public View getView(int i, View view, ViewGroup viewGroup) {
        view=layoutInfalter.inflate(R.layout.itemlayout,null);
        TextView itemcontent=view.findViewById(R.id.itemcontent);
        TextView itemtime=view.findViewById(R.id.itemtime);
        itemcontent.setText(list.get(i).getContent());
        itemtime.setText(list.get(i).getNotetime());


        return view;
    }
}
