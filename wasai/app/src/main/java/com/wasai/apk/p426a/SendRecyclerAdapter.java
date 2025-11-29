package com.wasai.apk.p426a;

import android.app.Activity;
import android.support.p036v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.wasai.apk.R;
import com.wasai.apk.bean.SendBean;
import com.wasai.apk.p429d.ImageLoadHelper;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.wasai.apk.a.ar */
/* loaded from: classes2.dex */
public class SendRecyclerAdapter extends RecyclerView.AbstractC0647a<RecyclerView.AbstractC0681x> {

    /* renamed from: a */
    private Activity f19550a;

    /* renamed from: b */
    private List<SendBean> f19551b = new ArrayList();

    /* renamed from: c */
    private AbstractC4663b f19552c;

    /* compiled from: SendRecyclerAdapter.java */
    /* renamed from: com.wasai.apk.a.ar$b */
    /* loaded from: classes2.dex */
    public interface AbstractC4663b {
        /* renamed from: a */
        void mo4094a(SendBean sendBean);
    }

    public SendRecyclerAdapter(Activity activity) {
        this.f19550a = activity;
    }

    /* renamed from: a */
    public void m4961a(List<SendBean> list) {
        this.f19551b = list;
        notifyDataSetChanged();
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
    public RecyclerView.AbstractC0681x onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new C4662a(LayoutInflater.from(this.f19550a).inflate(R.layout.item_send_recycler_layout, viewGroup, false));
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
    public void onBindViewHolder(RecyclerView.AbstractC0681x xVar, int i) {
        final SendBean sendBean = this.f19551b.get(i);
        C4662a aVar = (C4662a) xVar;
        if (sendBean != null) {
            aVar.f19555a.setText(String.valueOf(i + 1));
            if (i == 0 || i == 1 || i == 2) {
                aVar.f19555a.setTextColor(this.f19550a.getResources().getColor(R.color.red_fe2947));
                aVar.f19561g.setTextColor(this.f19550a.getResources().getColor(R.color.red_fe2947));
            } else {
                aVar.f19555a.setTextColor(this.f19550a.getResources().getColor(R.color.black_333333));
                aVar.f19561g.setTextColor(this.f19550a.getResources().getColor(R.color.black_333333));
            }
            aVar.f19557c.setText(sendBean.t_nickName);
            String str = sendBean.t_handImg;
            if (!TextUtils.isEmpty(str)) {
                ImageLoadHelper.m4390c(this.f19550a, str, aVar.f19556b);
            } else {
                aVar.f19556b.setImageResource(R.drawable.default_head_img);
            }
            if (sendBean.t_is_vip == 0) {
                aVar.f19559e.setVisibility(0);
            } else {
                aVar.f19559e.setVisibility(8);
            }
            int i2 = sendBean.goldfiles;
            if (i2 == 1) {
                aVar.f19558d.setText(this.f19550a.getString(R.string.level_one));
            } else if (i2 == 2) {
                aVar.f19558d.setText(this.f19550a.getString(R.string.level_two));
            } else if (i2 == 3) {
                aVar.f19558d.setText(this.f19550a.getString(R.string.level_three));
            } else if (i2 == 4) {
                aVar.f19558d.setText(this.f19550a.getString(R.string.level_four));
            } else if (i2 == 5) {
                aVar.f19558d.setText(this.f19550a.getString(R.string.level_five));
            }
            int i3 = sendBean.grade;
            if (i3 == 1) {
                aVar.f19560f.setBackgroundResource(R.drawable.grade_star);
            } else if (i3 == 2) {
                aVar.f19560f.setBackgroundResource(R.drawable.grade_moon);
            } else if (i3 == 3) {
                aVar.f19560f.setBackgroundResource(R.drawable.grade_sun);
            }
            aVar.f19561g.setText(sendBean.total + this.f19550a.getString(R.string.total_send));
            aVar.f19562h.setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.a.ar.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (SendRecyclerAdapter.this.f19552c != null) {
                        SendRecyclerAdapter.this.f19552c.mo4094a(sendBean);
                    }
                }
            });
        }
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
    public int getItemCount() {
        List<SendBean> list = this.f19551b;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    /* compiled from: SendRecyclerAdapter.java */
    /* renamed from: com.wasai.apk.a.ar$a */
    /* loaded from: classes2.dex */
    class C4662a extends RecyclerView.AbstractC0681x {

        /* renamed from: a */
        TextView f19555a;

        /* renamed from: b */
        ImageView f19556b;

        /* renamed from: c */
        TextView f19557c;

        /* renamed from: d */
        TextView f19558d;

        /* renamed from: e */
        ImageView f19559e;

        /* renamed from: f */
        ImageView f19560f;

        /* renamed from: g */
        TextView f19561g;

        /* renamed from: h */
        RelativeLayout f19562h;

        C4662a(View view) {
            super(view);
            this.f19555a = (TextView) view.findViewById(R.id.position_tv);
            this.f19556b = (ImageView) view.findViewById(R.id.head_iv);
            this.f19557c = (TextView) view.findViewById(R.id.nick_tv);
            this.f19558d = (TextView) view.findViewById(R.id.level_tv);
            this.f19559e = (ImageView) view.findViewById(R.id.vip_iv);
            this.f19560f = (ImageView) view.findViewById(R.id.star_iv);
            this.f19561g = (TextView) view.findViewById(R.id.total_tv);
            this.f19562h = (RelativeLayout) view.findViewById(R.id.content_rl);
        }
    }

    /* renamed from: a */
    public void m4963a(AbstractC4663b bVar) {
        this.f19552c = bVar;
    }
}
