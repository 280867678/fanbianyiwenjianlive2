package com.wasai.apk.p426a;

import android.app.Activity;
import android.graphics.Color;
import android.support.p036v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.wasai.apk.R;
import com.wasai.apk.bean.ManBean;
import com.wasai.apk.p429d.ImageLoadHelper;
import com.wasai.apk.p436j.DevicesUtil;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.wasai.apk.a.ab */
/* loaded from: classes2.dex */
public class InviteManRecyclerAdapter extends RecyclerView.AbstractC0647a<RecyclerView.AbstractC0681x> {

    /* renamed from: a */
    private Activity f19352a;

    /* renamed from: b */
    private List<ManBean> f19353b = new ArrayList();

    public InviteManRecyclerAdapter(Activity activity) {
        this.f19352a = activity;
    }

    /* renamed from: a */
    public void m5027a(List<ManBean> list) {
        this.f19353b = list;
        notifyDataSetChanged();
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
    public RecyclerView.AbstractC0681x onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new C4611a(LayoutInflater.from(this.f19352a).inflate(R.layout.item_invite_man_recycler_layout, viewGroup, false));
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
    public void onBindViewHolder(RecyclerView.AbstractC0681x xVar, int i) {
        String str;
        ManBean manBean = this.f19353b.get(i);
        C4611a aVar = (C4611a) xVar;
        if (manBean != null) {
            TextView textView = aVar.f19354a;
            textView.setText(String.valueOf(i + 1) + ".");
            switch (i) {
                case 0:
                    str = "#FF9C07";
                    break;
                case 1:
                    str = "#B85D38";
                    break;
                case 2:
                    str = "#7C7C7C";
                    break;
                default:
                    str = "#999999";
                    break;
            }
            aVar.f19354a.setTextColor(Color.parseColor(str));
            String str2 = manBean.t_handImg;
            if (!TextUtils.isEmpty(str2)) {
                ImageLoadHelper.m4391b(this.f19352a, str2, aVar.f19355b, DevicesUtil.m3873a(this.f19352a, 50.0f), DevicesUtil.m3873a(this.f19352a, 50.0f));
            } else {
                aVar.f19355b.setImageResource(R.drawable.default_head_img);
            }
            String str3 = manBean.t_nickName;
            if (!TextUtils.isEmpty(str3)) {
                aVar.f19356c.setText(str3);
            }
            aVar.f19357d.setText(String.valueOf(manBean.totalCount));
        }
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
    public int getItemCount() {
        List<ManBean> list = this.f19353b;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    /* compiled from: InviteManRecyclerAdapter.java */
    /* renamed from: com.wasai.apk.a.ab$a */
    /* loaded from: classes2.dex */
    class C4611a extends RecyclerView.AbstractC0681x {

        /* renamed from: a */
        TextView f19354a;

        /* renamed from: b */
        ImageView f19355b;

        /* renamed from: c */
        TextView f19356c;

        /* renamed from: d */
        TextView f19357d;

        /* renamed from: e */
        View f19358e;

        C4611a(View view) {
            super(view);
            this.f19354a = (TextView) view.findViewById(R.id.number_tv);
            this.f19355b = (ImageView) view.findViewById(R.id.head_iv);
            this.f19356c = (TextView) view.findViewById(R.id.name_tv);
            this.f19357d = (TextView) view.findViewById(R.id.gold_tv);
            this.f19358e = view.findViewById(R.id.content_rl);
        }
    }
}
