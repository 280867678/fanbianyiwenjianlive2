package com.wasai.apk.p426a;

import android.support.p036v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.wasai.apk.R;
import com.wasai.apk.base.BaseActivity;
import com.wasai.apk.bean.ActiveCommentBean;
import com.wasai.apk.p429d.ImageLoadHelper;
import com.wasai.apk.p436j.DevicesUtil;
import com.wasai.apk.p436j.TimeUtil;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.wasai.apk.a.b */
/* loaded from: classes2.dex */
public class ActiveCommentRecyclerAdapter extends RecyclerView.AbstractC0647a<RecyclerView.AbstractC0681x> {

    /* renamed from: a */
    private BaseActivity f19695a;

    /* renamed from: b */
    private List<ActiveCommentBean> f19696b = new ArrayList();

    /* renamed from: c */
    private AbstractC4697b f19697c;

    /* compiled from: ActiveCommentRecyclerAdapter.java */
    /* renamed from: com.wasai.apk.a.b$b */
    /* loaded from: classes2.dex */
    public interface AbstractC4697b {
        /* renamed from: a */
        void mo4792a(String str);
    }

    public ActiveCommentRecyclerAdapter(BaseActivity baseActivity) {
        this.f19695a = baseActivity;
    }

    /* renamed from: a */
    public void m4933a(List<ActiveCommentBean> list) {
        this.f19696b = list;
        notifyDataSetChanged();
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
    public RecyclerView.AbstractC0681x onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new C4696a(LayoutInflater.from(this.f19695a).inflate(R.layout.item_active_comment_recycler_layout, viewGroup, false));
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
    public void onBindViewHolder(RecyclerView.AbstractC0681x xVar, int i) {
        final ActiveCommentBean activeCommentBean = this.f19696b.get(i);
        C4696a aVar = (C4696a) xVar;
        if (activeCommentBean != null) {
            String str = activeCommentBean.t_handImg;
            if (!TextUtils.isEmpty(str)) {
                ImageLoadHelper.m4391b(this.f19695a, str, aVar.f19700a, DevicesUtil.m3873a(this.f19695a, 40.0f), DevicesUtil.m3873a(this.f19695a, 40.0f));
            } else {
                aVar.f19700a.setImageResource(R.drawable.default_head_img);
            }
            String str2 = activeCommentBean.t_nickName;
            if (!TextUtils.isEmpty(str2)) {
                aVar.f19701b.setText(str2);
            }
            if (activeCommentBean.t_sex == 0) {
                aVar.f19702c.setImageResource(R.drawable.active_sex_women);
            } else if (activeCommentBean.t_sex == 1) {
                aVar.f19702c.setImageResource(R.drawable.active_sex_man);
            }
            String str3 = activeCommentBean.t_comment;
            if (!TextUtils.isEmpty(str3)) {
                aVar.f19703d.setText(str3);
            }
            long j = activeCommentBean.t_create_time;
            if (j > 0) {
                aVar.f19704e.setText(TimeUtil.m3826a(j));
                aVar.f19704e.setVisibility(0);
            } else {
                aVar.f19704e.setVisibility(8);
            }
            if (activeCommentBean.comType == 1) {
                aVar.f19705f.setVisibility(0);
            } else {
                aVar.f19705f.setVisibility(8);
            }
            aVar.f19705f.setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.a.b.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (ActiveCommentRecyclerAdapter.this.f19697c != null && activeCommentBean.comId > 0) {
                        ActiveCommentRecyclerAdapter.this.f19697c.mo4792a(String.valueOf(activeCommentBean.comId));
                    }
                }
            });
        }
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
    public int getItemCount() {
        List<ActiveCommentBean> list = this.f19696b;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    /* compiled from: ActiveCommentRecyclerAdapter.java */
    /* renamed from: com.wasai.apk.a.b$a */
    /* loaded from: classes2.dex */
    class C4696a extends RecyclerView.AbstractC0681x {

        /* renamed from: a */
        ImageView f19700a;

        /* renamed from: b */
        TextView f19701b;

        /* renamed from: c */
        ImageView f19702c;

        /* renamed from: d */
        TextView f19703d;

        /* renamed from: e */
        TextView f19704e;

        /* renamed from: f */
        TextView f19705f;

        C4696a(View view) {
            super(view);
            this.f19700a = (ImageView) view.findViewById(R.id.head_iv);
            this.f19701b = (TextView) view.findViewById(R.id.nick_tv);
            this.f19702c = (ImageView) view.findViewById(R.id.sex_iv);
            this.f19703d = (TextView) view.findViewById(R.id.content_tv);
            this.f19704e = (TextView) view.findViewById(R.id.time_tv);
            this.f19705f = (TextView) view.findViewById(R.id.delete_tv);
        }
    }

    /* renamed from: a */
    public void m4935a(AbstractC4697b bVar) {
        this.f19697c = bVar;
    }
}
