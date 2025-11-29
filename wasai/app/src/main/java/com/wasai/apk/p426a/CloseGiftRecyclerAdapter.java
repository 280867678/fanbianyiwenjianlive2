package com.wasai.apk.p426a;

import android.app.Activity;
import android.support.p036v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.wasai.apk.R;
import com.wasai.apk.bean.IntimateDetailBean;
import com.wasai.apk.p429d.ImageLoadHelper;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.wasai.apk.a.k */
/* loaded from: classes2.dex */
public class CloseGiftRecyclerAdapter extends RecyclerView.AbstractC0647a<RecyclerView.AbstractC0681x> {

    /* renamed from: a */
    private Activity f19908a;

    /* renamed from: b */
    private List<IntimateDetailBean> f19909b = new ArrayList();

    /* renamed from: c */
    private int f19910c;

    /* renamed from: d */
    private AbstractC4746b f19911d;

    /* compiled from: CloseGiftRecyclerAdapter.java */
    /* renamed from: com.wasai.apk.a.k$b */
    /* loaded from: classes2.dex */
    public interface AbstractC4746b {
        /* renamed from: a */
        void mo4119a(int i);
    }

    public CloseGiftRecyclerAdapter(Activity activity, int i) {
        this.f19908a = activity;
        this.f19910c = i;
    }

    /* renamed from: a */
    public void m4863a(List<IntimateDetailBean> list) {
        this.f19909b = list;
        notifyDataSetChanged();
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
    public RecyclerView.AbstractC0681x onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new C4745a(LayoutInflater.from(this.f19908a).inflate(R.layout.item_close_gift_recycler_layout, viewGroup, false));
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
    public void onBindViewHolder(RecyclerView.AbstractC0681x xVar, int i) {
        String str;
        IntimateDetailBean intimateDetailBean = this.f19909b.get(i);
        C4745a aVar = (C4745a) xVar;
        if (intimateDetailBean != null) {
            if (this.f19910c == 0) {
                str = intimateDetailBean.t_handImg;
            } else {
                str = intimateDetailBean.t_gift_still_url;
            }
            if (!TextUtils.isEmpty(str)) {
                ImageLoadHelper.m4390c(this.f19908a, str, aVar.f19913a);
            } else {
                aVar.f19913a.setImageResource(R.drawable.default_head_img);
            }
            aVar.f19913a.setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.a.k.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (CloseGiftRecyclerAdapter.this.f19911d != null) {
                        CloseGiftRecyclerAdapter.this.f19911d.mo4119a(CloseGiftRecyclerAdapter.this.f19910c);
                    }
                }
            });
        }
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
    public int getItemCount() {
        List<IntimateDetailBean> list = this.f19909b;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    /* compiled from: CloseGiftRecyclerAdapter.java */
    /* renamed from: com.wasai.apk.a.k$a */
    /* loaded from: classes2.dex */
    class C4745a extends RecyclerView.AbstractC0681x {

        /* renamed from: a */
        ImageView f19913a;

        C4745a(View view) {
            super(view);
            this.f19913a = (ImageView) view.findViewById(R.id.content_iv);
        }
    }

    /* renamed from: a */
    public void m4865a(AbstractC4746b bVar) {
        this.f19911d = bVar;
    }
}
