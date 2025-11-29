package com.wasai.apk.p426a;

import android.content.Context;
import android.support.p036v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.wasai.apk.R;
import com.wasai.apk.bean.WithDrawDetailBean;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.wasai.apk.a.be */
/* loaded from: classes2.dex */
public class WithDrawDetailRecyclerAdapter extends RecyclerView.AbstractC0647a<RecyclerView.AbstractC0681x> {

    /* renamed from: a */
    private Context f19765a;

    /* renamed from: b */
    private List<WithDrawDetailBean> f19766b = new ArrayList();

    public WithDrawDetailRecyclerAdapter(Context context) {
        this.f19765a = context;
    }

    /* renamed from: a */
    public void m4906a(List<WithDrawDetailBean> list) {
        this.f19766b = list;
        notifyDataSetChanged();
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
    public RecyclerView.AbstractC0681x onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new C4711a(LayoutInflater.from(this.f19765a).inflate(R.layout.item_withdraw_detail_recycler_layout, viewGroup, false));
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
    public void onBindViewHolder(RecyclerView.AbstractC0681x xVar, int i) {
        WithDrawDetailBean withDrawDetailBean = this.f19766b.get(i);
        C4711a aVar = (C4711a) xVar;
        if (withDrawDetailBean != null) {
            if (!TextUtils.isEmpty(withDrawDetailBean.tTime)) {
                aVar.f19767a.setText(withDrawDetailBean.tTime);
            }
            aVar.f19768b.setText(this.f19765a.getResources().getString(R.string.month_every_one) + withDrawDetailBean.t_money);
            if (withDrawDetailBean.t_type == 0) {
                aVar.f19771e.setBackgroundResource(R.drawable.alipay_round);
                aVar.f19770d.setText(this.f19765a.getResources().getString(R.string.ali_pay_des));
            } else {
                aVar.f19771e.setBackgroundResource(R.drawable.we_chat_round);
                aVar.f19770d.setText(this.f19765a.getResources().getString(R.string.we_chat_des));
            }
            int i2 = withDrawDetailBean.t_order_state;
            if (i2 == 0 || i2 == 1) {
                aVar.f19769c.setText(this.f19765a.getResources().getString(R.string.withdraw_ing));
                aVar.f19769c.setBackgroundResource(R.drawable.shape_with_draw_state_ing);
                aVar.f19768b.setTextColor(this.f19765a.getResources().getColor(R.color.black_3f3b48));
            } else if (i2 == 2) {
                aVar.f19769c.setText(this.f19765a.getResources().getString(R.string.withdraw_successful));
                aVar.f19769c.setBackgroundResource(R.drawable.shape_with_draw_state_success);
                aVar.f19768b.setTextColor(this.f19765a.getResources().getColor(R.color.red_fe2947));
            } else if (i2 == 3) {
                aVar.f19769c.setText(this.f19765a.getResources().getString(R.string.withdraw_fail));
                aVar.f19769c.setBackgroundResource(R.drawable.shape_with_draw_state_fail);
                aVar.f19768b.setTextColor(this.f19765a.getResources().getColor(R.color.black_3f3b48));
            }
        }
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
    public int getItemCount() {
        List<WithDrawDetailBean> list = this.f19766b;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    /* compiled from: WithDrawDetailRecyclerAdapter.java */
    /* renamed from: com.wasai.apk.a.be$a */
    /* loaded from: classes2.dex */
    class C4711a extends RecyclerView.AbstractC0681x {

        /* renamed from: a */
        TextView f19767a;

        /* renamed from: b */
        TextView f19768b;

        /* renamed from: c */
        TextView f19769c;

        /* renamed from: d */
        TextView f19770d;

        /* renamed from: e */
        ImageView f19771e;

        C4711a(View view) {
            super(view);
            this.f19767a = (TextView) view.findViewById(R.id.time_tv);
            this.f19768b = (TextView) view.findViewById(R.id.money_tv);
            this.f19769c = (TextView) view.findViewById(R.id.state_tv);
            this.f19770d = (TextView) view.findViewById(R.id.type_tv);
            this.f19771e = (ImageView) view.findViewById(R.id.type_iv);
        }
    }
}
