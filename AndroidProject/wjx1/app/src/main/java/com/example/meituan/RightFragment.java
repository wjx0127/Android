package com.example.meituan;

import android.app.Fragment;
import android.os.Bundle;



import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.ListView;
import android.widget.TextView;


public class RightFragment extends Fragment {

    private String[] names1 ={"爆款*肥牛鱼豆腐骨肉相连三荤五素一份米饭","豪华双人套餐",
            "【热销】双人套餐(含两份米饭）"};
    private String[] sales1 ={"月售520 好评80%","月售184 好评60%","月售184 好评60%"};
    private String[] prices1 ={"￥23","￥41","￥32"};
    private int[] imgs1 ={R.drawable.recom_one,R.drawable.recom_two,R.drawable.recom_three};
    private String[] names2 ={"’蔬菜主义‘1人餐","2人经典套餐",
            "3人经典套餐"};
    private String[] sales2 ={"月售520 好评80%","月售184 好评60%","月售184 好评60%"};
    private String[] prices2 ={"￥23","￥41","￥32"};
    private int[] imgs2 ={R.drawable.must_buy_one,R.drawable.must_buy_two,R.drawable.must_buy_three};

    private int item =1;
    private ListView mListView;
    private View view;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        view=inflater.inflate(R.layout.fragment_right,container,false);
        if(item==2){
            names1=names2;
            sales1=sales2;
            prices1=prices2;
            imgs1=imgs2;
        }
        if(view !=null){
            initView();
        }
        return view;
    }

    private void initView() {
        mListView=(ListView) view.findViewById(R.id.lv_list);
        if(names1!=null){
            MyAdpater adpater=new MyAdpater();
            adpater.notifyDataSetChanged();
            mListView.setAdapter(adpater);
        }
    }

    class MyAdpater extends BaseAdapter {

        @Override
        public int getCount() {
            return names1.length;
        }

        @Override
        public Object getItem(int position) {
            return names1[position];
        }

        @Override
        public long getItemId(int position) {
            return position;
        }

        @Override
        public View getView(int position, View convertView, ViewGroup parent) {
            convertView=View.inflate(getActivity(),R.layout.item_list,null);
            ImageView mNameTV=(ImageView) convertView.findViewById(R.id.iv_img);
            mNameTV.setBackgroundResource(imgs1[position]);
            TextView mFoodName=(TextView) convertView.findViewById(R.id.tv_name);
            mFoodName.setText(names1[position]);
            TextView mSale= (TextView) convertView.findViewById(R.id.tv_sale);
            mSale.setText(sales1[position]);
            TextView mPrice=(TextView) convertView.findViewById(R.id.tv_price);
            mPrice.setText(sales1[position]);
            return convertView;
        }
    }
    public void setItem(int item){this.item=item;}
}