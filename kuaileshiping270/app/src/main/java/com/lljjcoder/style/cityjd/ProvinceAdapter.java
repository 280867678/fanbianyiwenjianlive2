package com.lljjcoder.style.cityjd;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import com.lljjcoder.bean.ProvinceBean;
import com.lljjcoder.style.citypickerview.C2495R;
import java.util.List;

/* loaded from: classes6.dex */
public class ProvinceAdapter extends BaseAdapter {
    public Context context;
    public List<ProvinceBean> mProList;
    public int provinceIndex = -1;

    /* loaded from: classes6.dex */
    public class Holder {
        public TextView name;
        public ImageView selectImg;

        public Holder() {
        }
    }

    public ProvinceAdapter(Context context, List<ProvinceBean> list) {
        this.context = context;
        this.mProList = list;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.mProList.size();
    }

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return Long.parseLong(this.mProList.get(i).getId());
    }

    public int getSelectedPosition() {
        return this.provinceIndex;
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
        ProvinceBean item = getItem(i);
        holder.name.setText(item.getName());
        int i3 = this.provinceIndex;
        boolean z = i3 != -1 && this.mProList.get(i3).getName().equals(item.getName());
        holder.name.setEnabled(!z);
        ImageView imageView = holder.selectImg;
        if (!z) {
            i2 = 8;
        }
        imageView.setVisibility(i2);
        return view;
    }

    public void updateSelectedPosition(int i) {
        this.provinceIndex = i;
    }

    @Override // android.widget.Adapter
    public ProvinceBean getItem(int i) {
        return this.mProList.get(i);
    }
}
