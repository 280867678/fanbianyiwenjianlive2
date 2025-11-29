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

/* renamed from: com.wasai.apk.a.ai */
/* loaded from: classes2.dex */
public class OnLineRecyclerAdapter extends RecyclerView.AbstractC0647a<RecyclerView.AbstractC0681x> {

    /* renamed from: a */
    private Activity f19447a;

    /* renamed from: b */
    private List<SendBean> f19448b = new ArrayList();

    /* renamed from: c */
    private AbstractC4637b f19449c;

    /* compiled from: OnLineRecyclerAdapter.java */
    /* renamed from: com.wasai.apk.a.ai$b */
    /* loaded from: classes2.dex */
    public interface AbstractC4637b {
        /* renamed from: a */
        void mo4125a(SendBean sendBean);
    }

    public OnLineRecyclerAdapter(Activity activity) {
        this.f19447a = activity;
    }

    /* renamed from: a */
    public void m4995a(List<SendBean> list) {
        this.f19448b = list;
        notifyDataSetChanged();
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
    public RecyclerView.AbstractC0681x onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new C4636a(LayoutInflater.from(this.f19447a).inflate(R.layout.item_online_recycler_layout, viewGroup, false));
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
    public void onBindViewHolder(RecyclerView.AbstractC0681x xVar, int i) {
        final SendBean sendBean = this.f19448b.get(i);
        C4636a aVar = (C4636a) xVar;
        if (sendBean != null) {
            aVar.f19453b.setText(sendBean.t_nickName);
            String str = sendBean.t_handImg;
            if (!TextUtils.isEmpty(str)) {
                ImageLoadHelper.m4390c(this.f19447a, str, aVar.f19452a);
            } else {
                aVar.f19452a.setImageResource(R.drawable.default_head_img);
            }
            if (sendBean.isVipOrSVip()) {
                aVar.f19455d.setVisibility(0);
            } else {
                aVar.f19455d.setVisibility(8);
            }
            int i2 = sendBean.goldfiles;
            if (i2 == 1) {
                aVar.f19454c.setText(this.f19447a.getString(R.string.level_one));
            } else if (i2 == 2) {
                aVar.f19454c.setText(this.f19447a.getString(R.string.level_two));
            } else if (i2 == 3) {
                aVar.f19454c.setText(this.f19447a.getString(R.string.level_three));
            } else if (i2 == 4) {
                aVar.f19454c.setText(this.f19447a.getString(R.string.level_four));
            } else if (i2 == 5) {
                aVar.f19454c.setText(this.f19447a.getString(R.string.level_five));
            }
            int i3 = sendBean.grade;
            if (i3 == 1) {
                aVar.f19456e.setBackgroundResource(R.drawable.grade_star);
            } else if (i3 == 2) {
                aVar.f19456e.setBackgroundResource(R.drawable.grade_moon);
            } else if (i3 == 3) {
                aVar.f19456e.setBackgroundResource(R.drawable.grade_sun);
            }
            aVar.f19457f.setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.a.ai.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (OnLineRecyclerAdapter.this.f19449c != null) {
                        OnLineRecyclerAdapter.this.f19449c.mo4125a(sendBean);
                    }
                }
            });
        }
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
    public int getItemCount() {
        List<SendBean> list = this.f19448b;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    /* compiled from: OnLineRecyclerAdapter.java */
    /* renamed from: com.wasai.apk.a.ai$a */
    /* loaded from: classes2.dex */
    class C4636a extends RecyclerView.AbstractC0681x {

        /* renamed from: a */
        ImageView f19452a;

        /* renamed from: b */
        TextView f19453b;

        /* renamed from: c */
        TextView f19454c;

        /* renamed from: d */
        ImageView f19455d;

        /* renamed from: e */
        ImageView f19456e;

        /* renamed from: f */
        RelativeLayout f19457f;

        C4636a(View view) {
            super(view);
            this.f19452a = (ImageView) view.findViewById(R.id.head_iv);
            this.f19453b = (TextView) view.findViewById(R.id.nick_tv);
            this.f19454c = (TextView) view.findViewById(R.id.level_tv);
            this.f19455d = (ImageView) view.findViewById(R.id.vip_iv);
            this.f19456e = (ImageView) view.findViewById(R.id.star_iv);
            this.f19457f = (RelativeLayout) view.findViewById(R.id.content_rl);
        }
    }

    /* renamed from: a */
    public void m4997a(AbstractC4637b bVar) {
        this.f19449c = bVar;
    }
}
