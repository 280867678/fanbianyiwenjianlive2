package com.wasai.apk.p426a;

import android.app.Activity;
import android.graphics.Bitmap;
import android.support.p036v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.bumptech.glide.Glide;
import com.bumptech.glide.load.Transformation;
import com.wasai.apk.R;
import com.wasai.apk.bean.RankBean;
import com.wasai.apk.p428c.GlideCircleTransform;
import com.wasai.apk.p436j.DevicesUtil;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.wasai.apk.a.am */
/* loaded from: classes2.dex */
public class RankRecyclerAdapter extends RecyclerView.AbstractC0647a<RecyclerView.AbstractC0681x> {

    /* renamed from: a */
    private Activity f19495a;

    /* renamed from: c */
    private boolean f19497c;

    /* renamed from: f */
    private int f19500f;

    /* renamed from: g */
    private AbstractC4652c f19501g;

    /* renamed from: h */
    private AbstractC4651b f19502h;

    /* renamed from: b */
    private List<RankBean> f19496b = new ArrayList();

    /* renamed from: d */
    private DecimalFormat f19498d = new DecimalFormat("00");

    /* renamed from: e */
    private final int[] f19499e = {R.drawable.rank_hot, R.drawable.rank_cost, R.drawable.rank_hot};

    /* compiled from: RankRecyclerAdapter.java */
    /* renamed from: com.wasai.apk.a.am$b */
    /* loaded from: classes2.dex */
    public interface AbstractC4651b {
        /* renamed from: a */
        void mo4100a(RankBean rankBean);
    }

    /* compiled from: RankRecyclerAdapter.java */
    /* renamed from: com.wasai.apk.a.am$c */
    /* loaded from: classes2.dex */
    public interface AbstractC4652c {
        /* renamed from: a */
        void mo4101a(RankBean rankBean);
    }

    public RankRecyclerAdapter(Activity activity, boolean z) {
        this.f19495a = activity;
        this.f19497c = z;
    }

    /* renamed from: a */
    public void m4981a(List<RankBean> list) {
        this.f19496b = list;
        notifyDataSetChanged();
    }

    /* renamed from: a */
    public void m4985a(int i) {
        this.f19500f = i;
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
    public RecyclerView.AbstractC0681x onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new C4650a(LayoutInflater.from(this.f19495a).inflate(R.layout.item_beauty_rank_recycler_content_layout, viewGroup, false));
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
    public void onBindViewHolder(RecyclerView.AbstractC0681x xVar, int i) {
        final RankBean rankBean = this.f19496b.get(i);
        C4650a aVar = (C4650a) xVar;
        if (rankBean != null) {
            aVar.f19507a.setText(this.f19498d.format(i + 4));
            Glide.m11480a(this.f19495a).m11132a(rankBean.t_handImg).m11406a((int) R.drawable.default_head_img).m11389b(DevicesUtil.m3873a(this.f19495a, 42.0f)).m11396a((Transformation<Bitmap>) new GlideCircleTransform(this.f19495a)).m11167a(aVar.f19508b);
            aVar.f19509c.setText(rankBean.t_nickName);
            aVar.f19510d.setText(String.valueOf(this.f19500f - rankBean.gold));
            this.f19500f = rankBean.gold;
            aVar.f19512f.setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.a.am.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (RankRecyclerAdapter.this.f19501g != null) {
                        RankRecyclerAdapter.this.f19501g.mo4101a(rankBean);
                    }
                }
            });
            aVar.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.a.am.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (RankRecyclerAdapter.this.f19502h != null) {
                        RankRecyclerAdapter.this.f19502h.mo4100a(rankBean);
                    }
                }
            });
        }
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
    public int getItemCount() {
        List<RankBean> list = this.f19496b;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    /* renamed from: a */
    public void m4983a(AbstractC4652c cVar) {
        this.f19501g = cVar;
    }

    /* renamed from: a */
    public void m4984a(AbstractC4651b bVar) {
        this.f19502h = bVar;
    }

    /* compiled from: RankRecyclerAdapter.java */
    /* renamed from: com.wasai.apk.a.am$a */
    /* loaded from: classes2.dex */
    static class C4650a extends RecyclerView.AbstractC0681x {

        /* renamed from: a */
        TextView f19507a;

        /* renamed from: b */
        ImageView f19508b;

        /* renamed from: c */
        TextView f19509c;

        /* renamed from: d */
        TextView f19510d;

        /* renamed from: e */
        TextView f19511e;

        /* renamed from: f */
        ImageView f19512f;

        C4650a(View view) {
            super(view);
            this.f19510d = (TextView) view.findViewById(R.id.gold_tv);
            this.f19507a = (TextView) view.findViewById(R.id.number_tv);
            this.f19508b = (ImageView) view.findViewById(R.id.head_iv);
            this.f19509c = (TextView) view.findViewById(R.id.nick_tv);
            this.f19511e = (TextView) view.findViewById(R.id.earn_tv);
            this.f19512f = (ImageView) view.findViewById(R.id.point_iv);
        }
    }
}
