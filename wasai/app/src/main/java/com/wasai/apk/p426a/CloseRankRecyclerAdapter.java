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
import com.wasai.apk.bean.CloseBean;
import com.wasai.apk.p429d.ImageLoadHelper;
import com.wasai.apk.p436j.DevicesUtil;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.wasai.apk.a.l */
/* loaded from: classes2.dex */
public class CloseRankRecyclerAdapter extends RecyclerView.AbstractC0647a<RecyclerView.AbstractC0681x> {

    /* renamed from: a */
    private Activity f19915a;

    /* renamed from: b */
    private List<CloseBean> f19916b = new ArrayList();

    public CloseRankRecyclerAdapter(Activity activity) {
        this.f19915a = activity;
    }

    /* renamed from: a */
    public void m4861a(List<CloseBean> list) {
        this.f19916b = list;
        notifyDataSetChanged();
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
    public RecyclerView.AbstractC0681x onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new C4747a(LayoutInflater.from(this.f19915a).inflate(R.layout.item_close_rank_recycler_layout, viewGroup, false));
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
    public void onBindViewHolder(RecyclerView.AbstractC0681x xVar, int i) {
        CloseBean closeBean = this.f19916b.get(i);
        C4747a aVar = (C4747a) xVar;
        if (closeBean != null) {
            if (i == 0) {
                aVar.f19918b.setVisibility(0);
                aVar.f19919c.setVisibility(8);
                aVar.f19918b.setBackgroundResource(R.drawable.close_rank_first);
            } else if (i == 1) {
                aVar.f19918b.setVisibility(0);
                aVar.f19919c.setVisibility(8);
                aVar.f19918b.setBackgroundResource(R.drawable.close_rank_second);
            } else if (i == 2) {
                aVar.f19918b.setVisibility(0);
                aVar.f19919c.setVisibility(8);
                aVar.f19918b.setBackgroundResource(R.drawable.close_rank_third);
            } else {
                aVar.f19918b.setVisibility(8);
                aVar.f19919c.setVisibility(0);
                aVar.f19919c.setText(String.valueOf(i + 1));
            }
            if (!TextUtils.isEmpty(closeBean.t_handImg)) {
                ImageLoadHelper.m4391b(this.f19915a, closeBean.t_handImg, aVar.f19920d, DevicesUtil.m3873a(this.f19915a, 40.0f), DevicesUtil.m3873a(this.f19915a, 40.0f));
            } else {
                aVar.f19920d.setImageResource(R.drawable.default_head_img);
            }
            if (!TextUtils.isEmpty(closeBean.t_nickName)) {
                aVar.f19921e.setText(closeBean.t_nickName);
            }
            int i2 = closeBean.grade;
            if (i2 == 1) {
                aVar.f19922f.setBackgroundResource(R.drawable.gold_one);
            } else if (i2 == 2) {
                aVar.f19922f.setBackgroundResource(R.drawable.gold_two);
            } else if (i2 == 3) {
                aVar.f19922f.setBackgroundResource(R.drawable.gold_three);
            } else if (i2 == 4) {
                aVar.f19922f.setBackgroundResource(R.drawable.gold_four);
            } else if (i2 == 5) {
                aVar.f19922f.setBackgroundResource(R.drawable.gold_five);
            }
            if (closeBean.totalGold > 0) {
                aVar.f19923g.setText(this.f19915a.getResources().getString(R.string.close_des) + closeBean.totalGold);
            }
        }
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
    public int getItemCount() {
        List<CloseBean> list = this.f19916b;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    /* compiled from: CloseRankRecyclerAdapter.java */
    /* renamed from: com.wasai.apk.a.l$a */
    /* loaded from: classes2.dex */
    class C4747a extends RecyclerView.AbstractC0681x {

        /* renamed from: b */
        private ImageView f19918b;

        /* renamed from: c */
        private TextView f19919c;

        /* renamed from: d */
        private ImageView f19920d;

        /* renamed from: e */
        private TextView f19921e;

        /* renamed from: f */
        private ImageView f19922f;

        /* renamed from: g */
        private TextView f19923g;

        C4747a(View view) {
            super(view);
            this.f19918b = (ImageView) view.findViewById(R.id.rank_iv);
            this.f19919c = (TextView) view.findViewById(R.id.rank_tv);
            this.f19920d = (ImageView) view.findViewById(R.id.head_iv);
            this.f19921e = (TextView) view.findViewById(R.id.nick_tv);
            this.f19922f = (ImageView) view.findViewById(R.id.level_iv);
            this.f19923g = (TextView) view.findViewById(R.id.close_tv);
        }
    }
}
