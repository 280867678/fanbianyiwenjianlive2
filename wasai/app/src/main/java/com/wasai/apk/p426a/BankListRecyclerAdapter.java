package com.wasai.apk.p426a;

import android.app.Activity;
import android.support.p036v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.wasai.apk.R;
import com.wasai.apk.bean.BankBean;
import com.wasai.apk.p436j.DevicesUtil;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.wasai.apk.a.f */
/* loaded from: classes2.dex */
public class BankListRecyclerAdapter extends RecyclerView.AbstractC0647a<RecyclerView.AbstractC0681x> {

    /* renamed from: a */
    private Activity f19874a;

    /* renamed from: b */
    private List<BankBean> f19875b = new ArrayList();

    public BankListRecyclerAdapter(Activity activity) {
        this.f19874a = activity;
    }

    /* renamed from: a */
    public void m4877a(List<BankBean> list) {
        this.f19875b = list;
        notifyDataSetChanged();
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
    public RecyclerView.AbstractC0681x onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new C4737a(LayoutInflater.from(this.f19874a).inflate(R.layout.item_set_charge_recycler_layout, viewGroup, false));
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
    public void onBindViewHolder(RecyclerView.AbstractC0681x xVar, int i) {
        BankBean bankBean = this.f19875b.get(i);
        C4737a aVar = (C4737a) xVar;
        if (bankBean != null) {
            aVar.f19877b.setText(bankBean.bankName);
        }
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
    public int getItemCount() {
        List<BankBean> list = this.f19875b;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    /* compiled from: BankListRecyclerAdapter.java */
    /* renamed from: com.wasai.apk.a.f$a */
    /* loaded from: classes2.dex */
    class C4737a extends RecyclerView.AbstractC0681x {

        /* renamed from: a */
        LinearLayout f19876a;

        /* renamed from: b */
        TextView f19877b;

        C4737a(View view) {
            super(view);
            this.f19876a = (LinearLayout) view.findViewById(R.id.content_ll);
            this.f19876a.setLayoutParams(new LinearLayout.LayoutParams(DevicesUtil.m3874a(BankListRecyclerAdapter.this.f19874a), -2));
            this.f19877b = (TextView) view.findViewById(R.id.content_tv);
        }
    }
}
