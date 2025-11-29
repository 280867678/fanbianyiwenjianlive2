package com.wasai.apk.p426a;

import android.app.Activity;
import android.support.p036v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.wasai.apk.R;
import com.wasai.apk.bean.AccountBalanceBean;
import com.wasai.apk.p429d.ImageLoadHelper;
import com.wasai.apk.p436j.DevicesUtil;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.wasai.apk.a.a */
/* loaded from: classes2.dex */
public class AccountBalanceRecyclerAdapter extends RecyclerView.AbstractC0647a<RecyclerView.AbstractC0681x> {

    /* renamed from: a */
    private Activity f19331a;

    /* renamed from: b */
    private List<AccountBalanceBean> f19332b = new ArrayList();

    public AccountBalanceRecyclerAdapter(Activity activity) {
        this.f19331a = activity;
    }

    /* renamed from: a */
    public void m5032a(List<AccountBalanceBean> list) {
        this.f19332b = list;
        notifyDataSetChanged();
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
    public RecyclerView.AbstractC0681x onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new C4607a(LayoutInflater.from(this.f19331a).inflate(R.layout.item_account_balance_recycler_layout, viewGroup, false));
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
    public void onBindViewHolder(RecyclerView.AbstractC0681x xVar, int i) {
        AccountBalanceBean accountBalanceBean = this.f19332b.get(i);
        C4607a aVar = (C4607a) xVar;
        if (accountBalanceBean != null) {
            if (!TextUtils.isEmpty(accountBalanceBean.detail)) {
                aVar.f19335c.setText(accountBalanceBean.detail);
            }
            if (!TextUtils.isEmpty(accountBalanceBean.tTime)) {
                aVar.f19336d.setText(accountBalanceBean.tTime);
            }
            int i2 = accountBalanceBean.profitAndPay;
            int i3 = accountBalanceBean.t_value;
            int i4 = accountBalanceBean.t_change_category;
            if (i4 == 8) {
                aVar.f19334b.setText(this.f19331a.getResources().getString(R.string.sub) + i3 + this.f19331a.getResources().getString(R.string.rmb_des));
                aVar.f19334b.setTextColor(this.f19331a.getResources().getColor(R.color.black_3f3b48));
            } else if (i2 == 1) {
                aVar.f19334b.setText(this.f19331a.getResources().getString(R.string.add) + i3);
                aVar.f19334b.setTextColor(this.f19331a.getResources().getColor(R.color.red_fe2947));
            } else {
                aVar.f19334b.setText(this.f19331a.getResources().getString(R.string.sub) + i3);
                aVar.f19334b.setTextColor(this.f19331a.getResources().getColor(R.color.black_3f3b48));
            }
            String str = accountBalanceBean.t_handImg;
            if (i4 == 0 || i4 == 8 || i4 == 13) {
                if (i4 == 8) {
                    aVar.f19333a.setImageResource(R.drawable.vip_account);
                } else {
                    aVar.f19333a.setImageResource(R.drawable.system_account);
                }
            } else if (!TextUtils.isEmpty(str)) {
                ImageLoadHelper.m4391b(this.f19331a, str, aVar.f19333a, DevicesUtil.m3873a(this.f19331a, 34.0f), DevicesUtil.m3873a(this.f19331a, 34.0f));
            } else {
                aVar.f19333a.setImageResource(R.drawable.default_head_img);
            }
        }
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
    public int getItemCount() {
        List<AccountBalanceBean> list = this.f19332b;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    /* compiled from: AccountBalanceRecyclerAdapter.java */
    /* renamed from: com.wasai.apk.a.a$a */
    /* loaded from: classes2.dex */
    class C4607a extends RecyclerView.AbstractC0681x {

        /* renamed from: a */
        ImageView f19333a;

        /* renamed from: b */
        TextView f19334b;

        /* renamed from: c */
        TextView f19335c;

        /* renamed from: d */
        TextView f19336d;

        C4607a(View view) {
            super(view);
            this.f19333a = (ImageView) view.findViewById(R.id.head_iv);
            this.f19334b = (TextView) view.findViewById(R.id.gold_tv);
            this.f19335c = (TextView) view.findViewById(R.id.title_tv);
            this.f19336d = (TextView) view.findViewById(R.id.time_tv);
        }
    }
}
