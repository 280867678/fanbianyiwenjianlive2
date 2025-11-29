package com.wasai.apk.p426a;

import android.content.Intent;
import android.support.p036v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.wasai.apk.R;
import com.wasai.apk.activity.ActorEarnDetailActivity;
import com.wasai.apk.base.BaseActivity;
import com.wasai.apk.bean.CompanyBean;
import com.wasai.apk.p429d.ImageLoadHelper;
import com.wasai.apk.p436j.DevicesUtil;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.wasai.apk.a.ah */
/* loaded from: classes2.dex */
public class MyActorRecyclerAdapter extends RecyclerView.AbstractC0647a<RecyclerView.AbstractC0681x> {

    /* renamed from: a */
    private BaseActivity f19438a;

    /* renamed from: b */
    private List<CompanyBean> f19439b = new ArrayList();

    public MyActorRecyclerAdapter(BaseActivity baseActivity) {
        this.f19438a = baseActivity;
    }

    /* renamed from: a */
    public void m4998a(List<CompanyBean> list) {
        this.f19439b = list;
        notifyDataSetChanged();
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
    public RecyclerView.AbstractC0681x onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new C4634a(LayoutInflater.from(this.f19438a).inflate(R.layout.item_my_actor_recycler_layout, viewGroup, false));
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
    public void onBindViewHolder(RecyclerView.AbstractC0681x xVar, int i) {
        final CompanyBean companyBean = this.f19439b.get(i);
        C4634a aVar = (C4634a) xVar;
        if (companyBean != null) {
            String str = companyBean.t_handImg;
            if (!TextUtils.isEmpty(str)) {
                ImageLoadHelper.m4391b(this.f19438a, str, aVar.f19443b, DevicesUtil.m3873a(this.f19438a, 51.0f), DevicesUtil.m3873a(this.f19438a, 51.0f));
            } else {
                aVar.f19443b.setImageResource(R.drawable.default_head_img);
            }
            String str2 = companyBean.t_nickName;
            if (!TextUtils.isEmpty(str2)) {
                aVar.f19444c.setText(str2);
            }
            aVar.f19445d.setText(this.f19438a.getResources().getString(R.string.earn_gold_des) + companyBean.totalGold);
            aVar.f19442a.setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.a.ah.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    Intent intent = new Intent(MyActorRecyclerAdapter.this.f19438a, ActorEarnDetailActivity.class);
                    intent.putExtra("actor_id", companyBean.t_anchor_id);
                    MyActorRecyclerAdapter.this.f19438a.startActivity(intent);
                }
            });
        }
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
    public int getItemCount() {
        List<CompanyBean> list = this.f19439b;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    /* compiled from: MyActorRecyclerAdapter.java */
    /* renamed from: com.wasai.apk.a.ah$a */
    /* loaded from: classes2.dex */
    class C4634a extends RecyclerView.AbstractC0681x {

        /* renamed from: a */
        View f19442a;

        /* renamed from: b */
        ImageView f19443b;

        /* renamed from: c */
        TextView f19444c;

        /* renamed from: d */
        TextView f19445d;

        C4634a(View view) {
            super(view);
            this.f19442a = view.findViewById(R.id.content_ll);
            this.f19443b = (ImageView) view.findViewById(R.id.header_iv);
            this.f19444c = (TextView) view.findViewById(R.id.nick_tv);
            this.f19445d = (TextView) view.findViewById(R.id.gold_tv);
        }
    }
}
