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
import com.wasai.apk.activity.ActorUserInfoActivity;
import com.wasai.apk.bean.FocusBean;
import com.wasai.apk.p429d.ImageLoadHelper;
import com.wasai.apk.p436j.DevicesUtil;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.wasai.apk.a.p */
/* loaded from: classes2.dex */
public class FocusRecyclerAdapter extends RecyclerView.AbstractC0647a<RecyclerView.AbstractC0681x> {

    /* renamed from: a */
    private Activity f19961a;

    /* renamed from: b */
    private List<FocusBean> f19962b = new ArrayList();

    public FocusRecyclerAdapter(Activity activity) {
        this.f19961a = activity;
    }

    /* renamed from: a */
    public void m4836a(List<FocusBean> list) {
        this.f19962b = list;
        notifyDataSetChanged();
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
    public RecyclerView.AbstractC0681x onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new C4756a(LayoutInflater.from(this.f19961a).inflate(R.layout.item_focus_recycler_layout, viewGroup, false));
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
    public void onBindViewHolder(RecyclerView.AbstractC0681x xVar, int i) {
        final FocusBean focusBean = this.f19962b.get(i);
        C4756a aVar = (C4756a) xVar;
        if (focusBean != null) {
            if (!TextUtils.isEmpty(focusBean.t_nickName)) {
                aVar.f19967c.setText(focusBean.t_nickName);
            }
            int a = DevicesUtil.m3873a(this.f19961a, 61.0f);
            int a2 = DevicesUtil.m3873a(this.f19961a, 61.0f);
            if (!TextUtils.isEmpty(focusBean.t_handImg)) {
                ImageLoadHelper.m4391b(this.f19961a, focusBean.t_handImg, aVar.f19966b, a, a2);
            } else {
                aVar.f19966b.setImageResource(R.drawable.default_head_img);
            }
            if (!TextUtils.isEmpty(focusBean.t_autograph)) {
                aVar.f19968d.setText(focusBean.t_autograph);
            } else {
                aVar.f19968d.setText(this.f19961a.getResources().getString(R.string.lazy));
            }
            int i2 = focusBean.t_state;
            if (i2 == 0) {
                aVar.f19970f.setVisibility(0);
                aVar.f19969e.setVisibility(8);
                aVar.f19971g.setVisibility(8);
            } else if (i2 == 1) {
                aVar.f19971g.setVisibility(0);
                aVar.f19970f.setVisibility(8);
                aVar.f19969e.setVisibility(8);
            } else if (i2 == 2) {
                aVar.f19969e.setVisibility(0);
                aVar.f19971g.setVisibility(8);
                aVar.f19970f.setVisibility(8);
            } else {
                aVar.f19969e.setVisibility(8);
                aVar.f19971g.setVisibility(8);
                aVar.f19970f.setVisibility(8);
            }
            aVar.f19965a.setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.a.p.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    ActorUserInfoActivity.start(FocusRecyclerAdapter.this.f19961a, focusBean.t_id);
                }
            });
        }
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
    public int getItemCount() {
        List<FocusBean> list = this.f19962b;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    /* compiled from: FocusRecyclerAdapter.java */
    /* renamed from: com.wasai.apk.a.p$a */
    /* loaded from: classes2.dex */
    class C4756a extends RecyclerView.AbstractC0681x {

        /* renamed from: a */
        View f19965a;

        /* renamed from: b */
        ImageView f19966b;

        /* renamed from: c */
        TextView f19967c;

        /* renamed from: d */
        TextView f19968d;

        /* renamed from: e */
        TextView f19969e;

        /* renamed from: f */
        TextView f19970f;

        /* renamed from: g */
        TextView f19971g;

        C4756a(View view) {
            super(view);
            this.f19965a = view.findViewById(R.id.content_rl);
            this.f19966b = (ImageView) view.findViewById(R.id.head_iv);
            this.f19967c = (TextView) view.findViewById(R.id.name_tv);
            this.f19968d = (TextView) view.findViewById(R.id.sign_tv);
            this.f19969e = (TextView) view.findViewById(R.id.offline_tv);
            this.f19970f = (TextView) view.findViewById(R.id.online_tv);
            this.f19971g = (TextView) view.findViewById(R.id.busy_tv);
        }
    }
}
