package com.lljjcoder.style.citythreelist;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.lljjcoder.style.citylist.bean.CityInfoBean;
import com.lljjcoder.style.citypickerview.C2495R;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes6.dex */
public class CityAdapter extends RecyclerView.Adapter<MyViewHolder> {
    public List<CityInfoBean> cityList;
    public Context context;
    public OnItemSelectedListener mOnItemClickListener;

    /* loaded from: classes6.dex */
    public class MyViewHolder extends RecyclerView.ViewHolder {

        /* renamed from: tv */
        public TextView f1256tv;

        public MyViewHolder(View view) {
            super(view);
            this.f1256tv = (TextView) view.findViewById(C2495R.C2498id.default_item_city_name_tv);
        }
    }

    /* loaded from: classes6.dex */
    public interface OnItemSelectedListener {
        void onItemSelected(View view, int i);
    }

    public CityAdapter(Context context, List<CityInfoBean> list) {
        this.cityList = new ArrayList();
        this.cityList = list;
        this.context = context;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.cityList.size();
    }

    public void setOnItemClickListener(OnItemSelectedListener onItemSelectedListener) {
        this.mOnItemClickListener = onItemSelectedListener;
    }

    public void onBindViewHolder(MyViewHolder myViewHolder, final int i) {
        myViewHolder.f1256tv.setText(this.cityList.get(i).getName());
        myViewHolder.f1256tv.setOnClickListener(new View.OnClickListener() { // from class: com.lljjcoder.style.citythreelist.CityAdapter.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (CityAdapter.this.mOnItemClickListener != null && i < CityAdapter.this.cityList.size()) {
                    CityAdapter.this.mOnItemClickListener.onItemSelected(view, i);
                }
            }
        });
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public MyViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new MyViewHolder(LayoutInflater.from(this.context).inflate(C2495R.C2500layout.item_citylist, viewGroup, false));
    }
}
