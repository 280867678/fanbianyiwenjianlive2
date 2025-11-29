package com.wasai.apk.p426a;

import android.app.Activity;
import android.support.p036v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.wasai.apk.R;
import com.wasai.apk.bean.ChargeListBean;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.wasai.apk.a.i */
/* loaded from: classes2.dex */
public class ChargeRecyclerAdapter extends RecyclerView.AbstractC0647a<RecyclerView.AbstractC0681x> {

    /* renamed from: a */
    private Activity f19893a;

    /* renamed from: b */
    private List<ChargeListBean> f19894b = new ArrayList();

    /* renamed from: c */
    private ChargeListBean f19895c;

    public ChargeRecyclerAdapter(Activity activity) {
        this.f19893a = activity;
    }

    /* renamed from: a */
    public void m4870a(List<ChargeListBean> list) {
        this.f19894b = list;
        notifyDataSetChanged();
    }

    /* renamed from: a */
    public final void m4872a() {
        List<ChargeListBean> list = this.f19894b;
        if (list != null) {
            list.clear();
            notifyDataSetChanged();
        }
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
    public RecyclerView.AbstractC0681x onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new C4742a(LayoutInflater.from(this.f19893a).inflate(R.layout.item_charge_recycler_layout, viewGroup, false));
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
    public void onBindViewHolder(RecyclerView.AbstractC0681x xVar, final int i) {
        ChargeListBean chargeListBean = this.f19894b.get(i);
        C4742a aVar = (C4742a) xVar;
        if (chargeListBean != null) {
            aVar.f19899b.setText(chargeListBean.t_gold + this.f19893a.getResources().getString(R.string.gold));
            aVar.f19900c.setText(chargeListBean.t_money + this.f19893a.getResources().getString(R.string.rmb));
            String str = chargeListBean.t_describe;
            if (!TextUtils.isEmpty(str)) {
                aVar.f19901d.setText(str);
                aVar.f19901d.setVisibility(0);
                aVar.f19898a.setGravity(1);
            } else {
                aVar.f19901d.setVisibility(8);
                aVar.f19898a.setGravity(17);
            }
            if (chargeListBean.isSelected) {
                aVar.f19898a.setSelected(true);
                aVar.f19900c.setSelected(true);
                aVar.f19899b.setSelected(true);
                this.f19895c = chargeListBean;
            } else {
                aVar.f19898a.setSelected(false);
                aVar.f19900c.setSelected(false);
                aVar.f19899b.setSelected(false);
            }
            aVar.f19898a.setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.a.i.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    for (int i2 = 0; i2 < ChargeRecyclerAdapter.this.f19894b.size(); i2++) {
                        if (i2 == i) {
                            ((ChargeListBean) ChargeRecyclerAdapter.this.f19894b.get(i2)).isSelected = true;
                        } else {
                            ((ChargeListBean) ChargeRecyclerAdapter.this.f19894b.get(i2)).isSelected = false;
                        }
                    }
                    ChargeRecyclerAdapter.this.notifyDataSetChanged();
                }
            });
        }
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
    public int getItemCount() {
        List<ChargeListBean> list = this.f19894b;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    /* compiled from: ChargeRecyclerAdapter.java */
    /* renamed from: com.wasai.apk.a.i$a */
    /* loaded from: classes2.dex */
    class C4742a extends RecyclerView.AbstractC0681x {

        /* renamed from: a */
        LinearLayout f19898a;

        /* renamed from: b */
        TextView f19899b;

        /* renamed from: c */
        TextView f19900c;

        /* renamed from: d */
        TextView f19901d;

        C4742a(View view) {
            super(view);
            this.f19898a = (LinearLayout) view.findViewById(R.id.content_ll);
            this.f19899b = (TextView) view.findViewById(R.id.gold_tv);
            this.f19900c = (TextView) view.findViewById(R.id.money_tv);
            this.f19901d = (TextView) view.findViewById(R.id.des_tv);
        }
    }

    /* renamed from: b */
    public ChargeListBean m4869b() {
        return this.f19895c;
    }

    /* renamed from: c */
    public void m4868c() {
        this.f19895c = null;
    }
}
