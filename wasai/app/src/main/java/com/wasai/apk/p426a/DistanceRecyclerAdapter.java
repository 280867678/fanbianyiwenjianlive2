package com.wasai.apk.p426a;

import android.support.p025v4.app.FragmentActivity;
import android.support.p036v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.bumptech.glide.Glide;
import com.bumptech.glide.load.p252d.p253a.CenterCrop;
import com.wasai.apk.R;
import com.wasai.apk.activity.ActorUserInfoActivity;
import com.wasai.apk.base.BaseActivity;
import com.wasai.apk.bean.NearBean;
import com.wasai.apk.p428c.GlideRoundTransform;
import com.wasai.apk.p436j.DevicesUtil;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.wasai.apk.a.n */
/* loaded from: classes2.dex */
public class DistanceRecyclerAdapter extends RecyclerView.AbstractC0647a<RecyclerView.AbstractC0681x> {

    /* renamed from: a */
    private BaseActivity f19934a;

    /* renamed from: b */
    private List<NearBean> f19935b = new ArrayList();

    /* renamed from: c */
    private String[] f19936c = {"在线", "忙碌", "离线"};

    /* renamed from: d */
    private String[] f19937d = {"在线", "离线", "离线"};

    public DistanceRecyclerAdapter(BaseActivity baseActivity) {
        this.f19934a = baseActivity;
    }

    /* renamed from: a */
    public void m4849a(List<NearBean> list) {
        this.f19935b = list;
        notifyDataSetChanged();
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
    public RecyclerView.AbstractC0681x onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new C4752a(LayoutInflater.from(this.f19934a).inflate(R.layout.item_fans_recycler_layout_2, viewGroup, false));
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
    public void onBindViewHolder(RecyclerView.AbstractC0681x xVar, int i) {
        final NearBean nearBean = this.f19935b.get(i);
        C4752a aVar = (C4752a) xVar;
        if (nearBean != null) {
            Glide.m11477a((FragmentActivity) this.f19934a).m11132a(nearBean.t_handImg).m11389b(DevicesUtil.m3873a(this.f19934a, 62.0f)).m11406a(R.drawable.default_head).m11391a(new CenterCrop(), new GlideRoundTransform(5)).m11167a(aVar.f19940a);
            aVar.f19942c.setText(nearBean.t_nickName);
            aVar.f19942c.setCompoundDrawablesRelativeWithIntrinsicBounds(0, 0, 0, 0);
            if (nearBean.t_is_svip == 0) {
                aVar.f19942c.setCompoundDrawablesRelativeWithIntrinsicBounds(0, 0, R.drawable.svip_icon, 0);
            } else if (nearBean.t_is_vip == 0) {
                aVar.f19942c.setCompoundDrawablesRelativeWithIntrinsicBounds(0, 0, R.drawable.vip_icon, 0);
            }
            TextView textView = aVar.f19941b;
            Object[] objArr = new Object[1];
            double d = 1.0d;
            if (nearBean.distance >= 1.0d) {
                d = nearBean.distance;
            }
            objArr[0] = Double.valueOf(d);
            textView.setText(String.format("%skm . ", objArr));
            aVar.f19941b.setVisibility(0);
            if (nearBean.t_sex == 1) {
                aVar.f19943d.setText(this.f19937d[nearBean.t_onLine]);
            } else {
                aVar.f19943d.setText(this.f19936c[nearBean.t_onLine]);
            }
            aVar.f19944e.setText(nearBean.t_city);
            aVar.f19944e.append(String.format("  %s岁", Integer.valueOf(nearBean.t_age)));
            aVar.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.a.n.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    ActorUserInfoActivity.start(DistanceRecyclerAdapter.this.f19934a, nearBean.t_id);
                }
            });
        }
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
    public int getItemCount() {
        List<NearBean> list = this.f19935b;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    /* compiled from: DistanceRecyclerAdapter.java */
    /* renamed from: com.wasai.apk.a.n$a */
    /* loaded from: classes2.dex */
    static class C4752a extends RecyclerView.AbstractC0681x {

        /* renamed from: a */
        private ImageView f19940a;

        /* renamed from: b */
        private TextView f19941b;

        /* renamed from: c */
        private TextView f19942c;

        /* renamed from: d */
        private TextView f19943d;

        /* renamed from: e */
        private TextView f19944e;

        /* renamed from: f */
        private TextView f19945f;

        /* renamed from: g */
        private LinearLayout f19946g;

        C4752a(View view) {
            super(view);
            this.f19946g = (LinearLayout) view.findViewById(R.id.follow_iv);
            this.f19940a = (ImageView) view.findViewById(R.id.head_iv);
            this.f19941b = (TextView) view.findViewById(R.id.distance_tv);
            this.f19942c = (TextView) view.findViewById(R.id.nick_tv);
            this.f19943d = (TextView) view.findViewById(R.id.online_tv);
            this.f19944e = (TextView) view.findViewById(R.id.tv_age);
            this.f19945f = (TextView) view.findViewById(R.id.sign_tv);
        }
    }
}
