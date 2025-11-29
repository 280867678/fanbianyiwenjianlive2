package com.one.cucumber.p292ui.promotion;

import android.content.Context;
import android.support.p022v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.one.cucumber.C8607R;
import com.one.cucumber.entity.PutPromoBean;
import com.success.wtsecret.base.C11999d;
import java.util.ArrayList;

/* renamed from: com.one.cucumber.ui.promotion.PutPromoAdapter */
/* loaded from: classes4.dex */
public class PutPromoAdapter extends RecyclerView.Adapter<MyViewHolder> {

    /* renamed from: a */
    ArrayList<PutPromoBean> f33881a;

    /* renamed from: b */
    Context f33882b;

    public PutPromoAdapter(ArrayList<PutPromoBean> arrayList, Context context) {
        this.f33881a = arrayList;
        this.f33882b = context;
    }

    /* renamed from: a */
    public MyViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new MyViewHolder(LayoutInflater.from(this.f33882b).inflate(C8607R.C8611layout.card_put_promo, viewGroup, false));
    }

    /* renamed from: a */
    public void onBindViewHolder(MyViewHolder myViewHolder, int i) {
        if (!C11999d.m31839a(this.f33881a.get(i).getAliasName())) {
            myViewHolder.f33883a.setText(this.f33881a.get(i).getAliasName());
        } else if (this.f33881a.get(i).getPhone() != null && !this.f33881a.get(i).getPhone().equals("")) {
            myViewHolder.f33883a.setText(this.f33881a.get(i).getPhone());
        }
        String regisTime = this.f33881a.get(i).getRegisTime();
        if (regisTime != null && !C11999d.m31839a(regisTime)) {
            myViewHolder.f33884b.setText(regisTime);
        }
        TextView textView = myViewHolder.f33885c;
        textView.setText((i + 1) + ". 邀请码：" + this.f33881a.get(i).getMyInviteCode());
    }

    @Override // android.support.p022v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f33881a.size();
    }

    /* renamed from: com.one.cucumber.ui.promotion.PutPromoAdapter$MyViewHolder */
    /* loaded from: classes4.dex */
    public static class MyViewHolder extends RecyclerView.ViewHolder {

        /* renamed from: a */
        TextView f33883a;

        /* renamed from: b */
        TextView f33884b;

        /* renamed from: c */
        TextView f33885c;

        public MyViewHolder(View view) {
            super(view);
            this.f33883a = (TextView) view.findViewById(C8607R.C8610id.tv_name);
            this.f33884b = (TextView) view.findViewById(C8607R.C8610id.tv_date);
            this.f33885c = (TextView) view.findViewById(C8607R.C8610id.tv_invite_code);
        }
    }
}
