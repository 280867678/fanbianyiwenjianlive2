package com.wasai.apk.p426a;

import android.app.Activity;
import android.support.p036v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.wasai.apk.R;
import com.wasai.apk.p436j.DevicesUtil;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.wasai.apk.a.j */
/* loaded from: classes2.dex */
public class CityPickerRecyclerAdapter extends RecyclerView.AbstractC0647a<RecyclerView.AbstractC0681x> {

    /* renamed from: a */
    private Activity f19903a;

    /* renamed from: b */
    private List<String> f19904b = new ArrayList();

    public CityPickerRecyclerAdapter(Activity activity) {
        this.f19903a = activity;
    }

    /* renamed from: a */
    public void m4866a(List<String> list) {
        this.f19904b = list;
        notifyDataSetChanged();
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
    public RecyclerView.AbstractC0681x onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new C4743a(LayoutInflater.from(this.f19903a).inflate(R.layout.item_city_picker_recycler_layout, viewGroup, false));
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
    public void onBindViewHolder(RecyclerView.AbstractC0681x xVar, int i) {
        String str = this.f19904b.get(i);
        C4743a aVar = (C4743a) xVar;
        if (aVar != null) {
            aVar.f19906b.setText(str);
        }
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
    public int getItemCount() {
        List<String> list = this.f19904b;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    /* compiled from: CityPickerRecyclerAdapter.java */
    /* renamed from: com.wasai.apk.a.j$a */
    /* loaded from: classes2.dex */
    class C4743a extends RecyclerView.AbstractC0681x {

        /* renamed from: a */
        LinearLayout f19905a;

        /* renamed from: b */
        TextView f19906b;

        C4743a(View view) {
            super(view);
            this.f19905a = (LinearLayout) view.findViewById(R.id.content_ll);
            this.f19905a.setLayoutParams(new LinearLayout.LayoutParams(DevicesUtil.m3874a(CityPickerRecyclerAdapter.this.f19903a) / 2, -2));
            this.f19906b = (TextView) view.findViewById(R.id.content_tv);
        }
    }
}
