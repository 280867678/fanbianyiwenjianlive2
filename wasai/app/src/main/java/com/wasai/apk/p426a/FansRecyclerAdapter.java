package com.wasai.apk.p426a;

import android.support.p025v4.app.FragmentActivity;
import android.support.p036v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.bumptech.glide.Glide;
import com.bumptech.glide.load.p252d.p253a.CenterCrop;
import com.wasai.apk.R;
import com.wasai.apk.activity.ActorUserInfoActivity;
import com.wasai.apk.base.BaseActivity;
import com.wasai.apk.bean.FansBean;
import com.wasai.apk.p428c.GlideRoundTransform;
import com.wasai.apk.p436j.DevicesUtil;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.wasai.apk.a.o */
/* loaded from: classes2.dex */
public class FansRecyclerAdapter extends RecyclerView.AbstractC0647a<RecyclerView.AbstractC0681x> {

    /* renamed from: a */
    private BaseActivity f19947a;

    /* renamed from: b */
    private List<FansBean> f19948b = new ArrayList();

    /* renamed from: c */
    private String[] f19949c = {"在线", "忙碌", "离线"};

    /* renamed from: d */
    private String[] f19950d = {"在线", "离线", "离线"};

    public FansRecyclerAdapter(BaseActivity baseActivity) {
        this.f19947a = baseActivity;
    }

    /* renamed from: a */
    public void m4842a(List<FansBean> list) {
        this.f19948b = list;
        notifyDataSetChanged();
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
    public RecyclerView.AbstractC0681x onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new C4754a(LayoutInflater.from(this.f19947a).inflate(R.layout.item_fans_recycler_layout_2, viewGroup, false));
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
    public void onBindViewHolder(RecyclerView.AbstractC0681x xVar, int i) {
        final FansBean fansBean = this.f19948b.get(i);
        C4754a aVar = (C4754a) xVar;
        if (fansBean != null) {
            Glide.m11477a((FragmentActivity) this.f19947a).m11132a(fansBean.t_handImg).m11389b(DevicesUtil.m3873a(this.f19947a, 62.0f)).m11406a(R.drawable.default_head).m11391a(new CenterCrop(), new GlideRoundTransform(5)).m11167a(aVar.f19953a);
            aVar.f19954b.setText(fansBean.t_nickName);
            aVar.f19954b.setCompoundDrawablesRelativeWithIntrinsicBounds(0, 0, 0, 0);
            if (fansBean.t_is_svip == 0) {
                aVar.f19954b.setCompoundDrawablesRelativeWithIntrinsicBounds(0, 0, R.drawable.svip_icon, 0);
            } else if (fansBean.t_is_vip == 0) {
                aVar.f19954b.setCompoundDrawablesRelativeWithIntrinsicBounds(0, 0, R.drawable.vip_icon, 0);
            }
            if (fansBean.t_sex == 1) {
                aVar.f19955c.setText(this.f19950d[fansBean.t_onLine]);
            } else {
                aVar.f19955c.setText(this.f19949c[fansBean.t_onLine]);
            }
            aVar.f19960h.setText(fansBean.t_city);
            aVar.f19960h.append(String.format("  %s岁", Integer.valueOf(fansBean.t_age)));
            aVar.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.a.o.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    ActorUserInfoActivity.start(FansRecyclerAdapter.this.f19947a, fansBean.t_id);
                }
            });
        }
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
    public int getItemCount() {
        List<FansBean> list = this.f19948b;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    /* compiled from: FansRecyclerAdapter.java */
    /* renamed from: com.wasai.apk.a.o$a */
    /* loaded from: classes2.dex */
    static class C4754a extends RecyclerView.AbstractC0681x {

        /* renamed from: a */
        private ImageView f19953a;

        /* renamed from: b */
        private TextView f19954b;

        /* renamed from: c */
        private TextView f19955c;

        /* renamed from: d */
        private TextView f19956d;

        /* renamed from: e */
        private TextView f19957e;

        /* renamed from: f */
        private View f19958f;

        /* renamed from: g */
        private View f19959g;

        /* renamed from: h */
        private TextView f19960h;

        C4754a(View view) {
            super(view);
            this.f19953a = (ImageView) view.findViewById(R.id.head_iv);
            this.f19954b = (TextView) view.findViewById(R.id.nick_tv);
            this.f19955c = (TextView) view.findViewById(R.id.online_tv);
            this.f19956d = (TextView) view.findViewById(R.id.age_tv);
            this.f19957e = (TextView) view.findViewById(R.id.sign_tv);
            this.f19958f = view.findViewById(R.id.chat_text_btn);
            this.f19959g = view.findViewById(R.id.chat_video_btn);
            this.f19960h = (TextView) view.findViewById(R.id.tv_age);
        }
    }
}
