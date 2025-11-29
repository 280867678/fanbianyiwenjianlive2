package com.lljjcoder.style.cityjd;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import com.lljjcoder.bean.CityBean;
import com.lljjcoder.style.citypickerview.C2495R;
import java.util.List;

/* loaded from: classes6.dex */
public class CityAdapter extends BaseAdapter {
    public int cityIndex = -1;
    public Context context;
    public List<CityBean> mCityList;

    /* loaded from: classes6.dex */
    public class Holder {
        public TextView name;
        public ImageView selectImg;

        public Holder() {
        }
    }

    public CityAdapter(Context context, List<CityBean> list) {
        this.context = context;
        this.mCityList = list;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.mCityList.size();
    }

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return Long.parseLong(this.mCityList.get(i).getId());
    }

    public int getSelectedPosition() {
        return this.cityIndex;
    }

    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        Holder holder;
        int i2 = 0;
        if (view == null) {
            view = LayoutInflater.from(viewGroup.getContext()).inflate(C2495R.C2500layout.pop_jdcitypicker_item, viewGroup, false);
            holder = new Holder();
            holder.name = (TextView) view.findViewById(C2495R.C2498id.name);
            holder.selectImg = (ImageView) view.findViewById(C2495R.C2498id.selectImg);
            view.setTag(holder);
        } else {
            holder = (Holder) view.getTag();
        }
        CityBean item = getItem(i);
        holder.name.setText(item.getName());
        int i3 = this.cityIndex;
        boolean z = i3 != -1 && this.mCityList.get(i3).getName().equals(item.getName());
        holder.name.setEnabled(!z);
        ImageView imageView = holder.selectImg;
        if (!z) {
            i2 = 8;
        }
        imageView.setVisibility(i2);
        return view;
    }

    public void updateSelectedPosition(int i) {
        this.cityIndex = i;
    }

    @Override // android.widget.Adapter
    public CityBean getItem(int i) {
        return this.mCityList.get(i);
    }
}
