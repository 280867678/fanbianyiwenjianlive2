package com.wasai.apk.p426a;

import android.content.Context;
import android.support.p036v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.wasai.apk.R;
import com.wasai.apk.bean.ChargeListBean;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.wasai.apk.a.u */
/* loaded from: classes2.dex */
public class GoldItemRecyclerAdapter extends RecyclerView.AbstractC0647a<RecyclerView.AbstractC0681x> {

    /* renamed from: a */
    private Context f20007a;

    /* renamed from: b */
    private List<ChargeListBean> f20008b = new ArrayList();

    /* renamed from: c */
    private ChargeListBean f20009c;

    public GoldItemRecyclerAdapter(Context context) {
        this.f20007a = context;
    }

    /* renamed from: a */
    public void m4818a(List<ChargeListBean> list) {
        this.f20008b = list;
        notifyDataSetChanged();
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
    public RecyclerView.AbstractC0681x onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new C4766a(LayoutInflater.from(this.f20007a).inflate(R.layout.item_gold_not_enough_layout, viewGroup, false));
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
    public void onBindViewHolder(RecyclerView.AbstractC0681x xVar, final int i) {
        ChargeListBean chargeListBean = this.f20008b.get(i);
        C4766a aVar = (C4766a) xVar;
        if (chargeListBean != null) {
            aVar.f20013b.setText(chargeListBean.t_gold + this.f20007a.getResources().getString(R.string.gold));
            aVar.f20014c.setText(chargeListBean.t_money + this.f20007a.getResources().getString(R.string.rmb));
            String str = chargeListBean.t_describe;
            if (!TextUtils.isEmpty(str)) {
                aVar.f20015d.setText(str);
                aVar.f20015d.setVisibility(0);
            } else {
                aVar.f20015d.setVisibility(8);
            }
            if (chargeListBean.isSelected) {
                aVar.f20012a.setSelected(true);
                aVar.f20014c.setSelected(true);
                aVar.f20013b.setSelected(true);
                this.f20009c = chargeListBean;
            } else {
                aVar.f20012a.setSelected(false);
                aVar.f20014c.setSelected(false);
                aVar.f20013b.setSelected(false);
            }
            aVar.f20012a.setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.a.u.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    for (int i2 = 0; i2 < GoldItemRecyclerAdapter.this.f20008b.size(); i2++) {
                        if (i2 == i) {
                            ((ChargeListBean) GoldItemRecyclerAdapter.this.f20008b.get(i2)).isSelected = true;
                        } else {
                            ((ChargeListBean) GoldItemRecyclerAdapter.this.f20008b.get(i2)).isSelected = false;
                        }
                    }
                    GoldItemRecyclerAdapter.this.notifyDataSetChanged();
                }
            });
        }
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
    public int getItemCount() {
        List<ChargeListBean> list = this.f20008b;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    /* compiled from: GoldItemRecyclerAdapter.java */
    /* renamed from: com.wasai.apk.a.u$a */
    /* loaded from: classes2.dex */
    class C4766a extends RecyclerView.AbstractC0681x {

        /* renamed from: a */
        View f20012a;

        /* renamed from: b */
        TextView f20013b;

        /* renamed from: c */
        TextView f20014c;

        /* renamed from: d */
        TextView f20015d;

        C4766a(View view) {
            super(view);
            this.f20012a = view.findViewById(R.id.content_ll);
            this.f20013b = (TextView) view.findViewById(R.id.gold_tv);
            this.f20014c = (TextView) view.findViewById(R.id.money_tv);
            this.f20015d = (TextView) view.findViewById(R.id.des_tv);
        }
    }

    /* renamed from: a */
    public ChargeListBean m4820a() {
        return this.f20009c;
    }
}
