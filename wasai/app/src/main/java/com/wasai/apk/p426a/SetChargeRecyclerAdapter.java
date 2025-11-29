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

/* renamed from: com.wasai.apk.a.at */
/* loaded from: classes2.dex */
public class SetChargeRecyclerAdapter extends RecyclerView.AbstractC0647a<RecyclerView.AbstractC0681x> {

    /* renamed from: a */
    private Context f19572a;

    /* renamed from: b */
    private List<String> f19573b = new ArrayList();

    public SetChargeRecyclerAdapter(Context context) {
        this.f19572a = context;
    }

    /* renamed from: a */
    public void m4957a(List<String> list) {
        this.f19573b = list;
        notifyDataSetChanged();
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
    public RecyclerView.AbstractC0681x onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new C4666a(LayoutInflater.from(this.f19572a).inflate(R.layout.item_set_charge_recycler_layout, viewGroup, false));
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
    public void onBindViewHolder(RecyclerView.AbstractC0681x xVar, int i) {
        ((C4666a) xVar).f19575b.setText(this.f19573b.get(i));
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
    public int getItemCount() {
        List<String> list = this.f19573b;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    /* compiled from: SetChargeRecyclerAdapter.java */
    /* renamed from: com.wasai.apk.a.at$a */
    /* loaded from: classes2.dex */
    class C4666a extends RecyclerView.AbstractC0681x {

        /* renamed from: a */
        LinearLayout f19574a;

        /* renamed from: b */
        TextView f19575b;

        C4666a(View view) {
            super(view);
            this.f19574a = (LinearLayout) view.findViewById(R.id.content_ll);
            this.f19574a.setLayoutParams(new LinearLayout.LayoutParams(DevicesUtil.m3874a(SetChargeRecyclerAdapter.this.f19572a), -2));
            this.f19575b = (TextView) view.findViewById(R.id.content_tv);
        }
    }
}
