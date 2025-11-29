package com.wasai.apk.p426a;

import android.app.Activity;
import android.support.p036v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.wasai.apk.R;
import com.wasai.apk.bean.PoiBean;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.wasai.apk.a.ak */
/* loaded from: classes2.dex */
public class PositionRecyclerAdapter extends RecyclerView.AbstractC0647a<RecyclerView.AbstractC0681x> {

    /* renamed from: a */
    private Activity f19470a;

    /* renamed from: b */
    private List<PoiBean> f19471b = new ArrayList();

    public PositionRecyclerAdapter(Activity activity) {
        this.f19470a = activity;
    }

    /* renamed from: a */
    public void m4989a(List<PoiBean> list) {
        this.f19471b = list;
        notifyDataSetChanged();
    }

    /* renamed from: a */
    public String m4991a() {
        for (PoiBean poiBean : this.f19471b) {
            if (poiBean.isSelected) {
                if (TextUtils.isEmpty(poiBean.title)) {
                    return "";
                }
                if (TextUtils.isEmpty(poiBean.addCity)) {
                    return poiBean.title;
                }
                return poiBean.addCity + this.f19470a.getResources().getString(R.string.middle_point) + poiBean.title;
            }
        }
        return "";
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
    public RecyclerView.AbstractC0681x onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new C4642a(LayoutInflater.from(this.f19470a).inflate(R.layout.item_position_recycler_layout, viewGroup, false));
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
    public void onBindViewHolder(RecyclerView.AbstractC0681x xVar, final int i) {
        final PoiBean poiBean = this.f19471b.get(i);
        C4642a aVar = (C4642a) xVar;
        if (poiBean != null) {
            aVar.f19476b.setText(poiBean.title);
            if (!TextUtils.isEmpty(poiBean.detail)) {
                aVar.f19477c.setText(poiBean.detail);
                aVar.f19477c.setVisibility(0);
            } else {
                aVar.f19477c.setVisibility(8);
            }
            if (poiBean.isSelected) {
                aVar.f19476b.setTextColor(this.f19470a.getResources().getColor(R.color.blue_4d00fb));
                aVar.f19477c.setTextColor(this.f19470a.getResources().getColor(R.color.blue_4d00fb));
                aVar.f19478d.setVisibility(0);
            } else {
                aVar.f19476b.setTextColor(this.f19470a.getResources().getColor(R.color.black_333333));
                aVar.f19477c.setTextColor(this.f19470a.getResources().getColor(R.color.gray_868686));
                aVar.f19478d.setVisibility(8);
            }
            aVar.f19475a.setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.a.ak.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (!poiBean.isSelected) {
                        int i2 = 0;
                        while (i2 < PositionRecyclerAdapter.this.f19471b.size()) {
                            ((PoiBean) PositionRecyclerAdapter.this.f19471b.get(i2)).isSelected = i2 == i;
                            i2++;
                        }
                        PositionRecyclerAdapter.this.notifyDataSetChanged();
                    }
                }
            });
        }
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
    public int getItemCount() {
        List<PoiBean> list = this.f19471b;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    /* compiled from: PositionRecyclerAdapter.java */
    /* renamed from: com.wasai.apk.a.ak$a */
    /* loaded from: classes2.dex */
    class C4642a extends RecyclerView.AbstractC0681x {

        /* renamed from: a */
        LinearLayout f19475a;

        /* renamed from: b */
        TextView f19476b;

        /* renamed from: c */
        TextView f19477c;

        /* renamed from: d */
        ImageView f19478d;

        C4642a(View view) {
            super(view);
            this.f19475a = (LinearLayout) view.findViewById(R.id.content_ll);
            this.f19476b = (TextView) view.findViewById(R.id.black_tv);
            this.f19477c = (TextView) view.findViewById(R.id.gray_tv);
            this.f19478d = (ImageView) view.findViewById(R.id.gou_iv);
        }
    }
}
