package com.wasai.apk.p426a;

import android.app.Activity;
import android.support.p036v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.wasai.apk.R;
import com.wasai.apk.bean.CoverUrlBean;
import com.wasai.apk.p429d.ImageLoadHelper;
import com.wasai.apk.p436j.DevicesUtil;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.wasai.apk.a.m */
/* loaded from: classes2.dex */
public class CoverRecyclerAdapter extends RecyclerView.AbstractC0647a<RecyclerView.AbstractC0681x> {

    /* renamed from: a */
    private Activity f19924a;

    /* renamed from: b */
    private List<CoverUrlBean> f19925b = new ArrayList();

    /* renamed from: c */
    private AbstractC4750b f19926c;

    /* compiled from: CoverRecyclerAdapter.java */
    /* renamed from: com.wasai.apk.a.m$b */
    /* loaded from: classes2.dex */
    public interface AbstractC4750b {
        /* renamed from: a */
        void mo4709a(int i, CoverUrlBean coverUrlBean);
    }

    public CoverRecyclerAdapter(Activity activity) {
        this.f19924a = activity;
    }

    /* renamed from: a */
    public void m4852a(List<CoverUrlBean> list) {
        this.f19925b = list;
        notifyDataSetChanged();
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
    public RecyclerView.AbstractC0681x onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new C4749a(LayoutInflater.from(this.f19924a).inflate(R.layout.item_edit_info_cover_recycler_layout, viewGroup, false));
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
    public void onBindViewHolder(RecyclerView.AbstractC0681x xVar, final int i) {
        C4749a aVar = (C4749a) xVar;
        final CoverUrlBean coverUrlBean = this.f19925b.get(i);
        if (coverUrlBean != null) {
            int a = (DevicesUtil.m3874a(this.f19924a) - DevicesUtil.m3873a(this.f19924a, 40.0f)) / 4;
            if (!TextUtils.isEmpty(coverUrlBean.t_img_url)) {
                try {
                    ImageLoadHelper.m4395a(this.f19924a, coverUrlBean.t_img_url, aVar.f19931b, a, a);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
            if (coverUrlBean.t_first == 0) {
                aVar.f19932c.setVisibility(0);
            } else {
                aVar.f19932c.setVisibility(8);
            }
            aVar.f19930a.setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.a.m.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (CoverRecyclerAdapter.this.f19926c != null) {
                        CoverRecyclerAdapter.this.f19926c.mo4709a(i, coverUrlBean);
                    }
                }
            });
        }
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
    public int getItemCount() {
        List<CoverUrlBean> list = this.f19925b;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    /* compiled from: CoverRecyclerAdapter.java */
    /* renamed from: com.wasai.apk.a.m$a */
    /* loaded from: classes2.dex */
    class C4749a extends RecyclerView.AbstractC0681x {

        /* renamed from: a */
        View f19930a;

        /* renamed from: b */
        ImageView f19931b;

        /* renamed from: c */
        TextView f19932c;

        C4749a(View view) {
            super(view);
            this.f19930a = view.findViewById(R.id.content_fl);
            this.f19931b = (ImageView) view.findViewById(R.id.cover_iv);
            this.f19932c = (TextView) view.findViewById(R.id.set_tv);
            int a = (DevicesUtil.m3874a(CoverRecyclerAdapter.this.f19924a) - DevicesUtil.m3873a(CoverRecyclerAdapter.this.f19924a, 40.0f)) / 4;
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(a, a);
            layoutParams.leftMargin = DevicesUtil.m3873a(CoverRecyclerAdapter.this.f19924a, 5.0f);
            layoutParams.rightMargin = DevicesUtil.m3873a(CoverRecyclerAdapter.this.f19924a, 5.0f);
            this.f19931b.setLayoutParams(layoutParams);
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(a, -2);
            layoutParams2.leftMargin = DevicesUtil.m3873a(CoverRecyclerAdapter.this.f19924a, 5.0f);
            layoutParams2.rightMargin = DevicesUtil.m3873a(CoverRecyclerAdapter.this.f19924a, 5.0f);
            layoutParams2.gravity = 80;
            this.f19932c.setLayoutParams(layoutParams2);
        }
    }

    /* renamed from: a */
    public void m4854a(AbstractC4750b bVar) {
        this.f19926c = bVar;
    }
}
