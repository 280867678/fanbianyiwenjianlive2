package com.wasai.apk.p426a;

import android.content.Context;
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

/* renamed from: com.wasai.apk.a.bg */
/* loaded from: classes2.dex */
public class YearPickerRecyclerAdapter extends RecyclerView.AbstractC0647a<RecyclerView.AbstractC0681x> {

    /* renamed from: a */
    private Context f19783a;

    /* renamed from: b */
    private List<String> f19784b = new ArrayList();

    public YearPickerRecyclerAdapter(Context context) {
        this.f19783a = context;
    }

    /* renamed from: a */
    public void m4899a(List<String> list) {
        this.f19784b = list;
        notifyDataSetChanged();
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
    public RecyclerView.AbstractC0681x onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new C4715a(LayoutInflater.from(this.f19783a).inflate(R.layout.item_year_picker_recycler_layout, viewGroup, false));
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
    public void onBindViewHolder(RecyclerView.AbstractC0681x xVar, int i) {
        String str = this.f19784b.get(i);
        C4715a aVar = (C4715a) xVar;
        if (aVar != null) {
            aVar.f19786b.setText(str);
        }
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
    public int getItemCount() {
        List<String> list = this.f19784b;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    /* compiled from: YearPickerRecyclerAdapter.java */
    /* renamed from: com.wasai.apk.a.bg$a */
    /* loaded from: classes2.dex */
    class C4715a extends RecyclerView.AbstractC0681x {

        /* renamed from: a */
        LinearLayout f19785a;

        /* renamed from: b */
        TextView f19786b;

        C4715a(View view) {
            super(view);
            this.f19785a = (LinearLayout) view.findViewById(R.id.content_ll);
            this.f19785a.setLayoutParams(new LinearLayout.LayoutParams(DevicesUtil.m3874a(YearPickerRecyclerAdapter.this.f19783a) / 2, -2));
            this.f19786b = (TextView) view.findViewById(R.id.content_tv);
        }
    }
}
