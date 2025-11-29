package com.wasai.apk.p426a;

import android.app.Activity;
import android.support.p036v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.wasai.apk.R;
import com.wasai.apk.bean.ShareLayoutBean;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.wasai.apk.a.au */
/* loaded from: classes2.dex */
public class ShareRecyclerAdapter extends RecyclerView.AbstractC0647a<RecyclerView.AbstractC0681x> {

    /* renamed from: a */
    private Activity f19577a;

    /* renamed from: b */
    private List<ShareLayoutBean> f19578b = new ArrayList();

    /* renamed from: c */
    private AbstractC4669b f19579c;

    /* compiled from: ShareRecyclerAdapter.java */
    /* renamed from: com.wasai.apk.a.au$b */
    /* loaded from: classes2.dex */
    public interface AbstractC4669b {
        /* renamed from: a */
        void mo4625a(int i);
    }

    public ShareRecyclerAdapter(Activity activity) {
        this.f19577a = activity;
    }

    /* renamed from: a */
    public void m4954a(List<ShareLayoutBean> list) {
        this.f19578b = list;
        notifyDataSetChanged();
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
    public RecyclerView.AbstractC0681x onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new C4668a(LayoutInflater.from(this.f19577a).inflate(R.layout.item_share_layout, viewGroup, false));
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
    public void onBindViewHolder(RecyclerView.AbstractC0681x xVar, final int i) {
        ShareLayoutBean shareLayoutBean = this.f19578b.get(i);
        C4668a aVar = (C4668a) xVar;
        if (shareLayoutBean != null) {
            aVar.f19584c.setText(shareLayoutBean.name);
            aVar.f19583b.setBackgroundResource(shareLayoutBean.resId);
            aVar.f19582a.setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.a.au.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (ShareRecyclerAdapter.this.f19579c != null) {
                        ShareRecyclerAdapter.this.f19579c.mo4625a(i);
                    }
                }
            });
        }
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
    public int getItemCount() {
        List<ShareLayoutBean> list = this.f19578b;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    /* compiled from: ShareRecyclerAdapter.java */
    /* renamed from: com.wasai.apk.a.au$a */
    /* loaded from: classes2.dex */
    class C4668a extends RecyclerView.AbstractC0681x {

        /* renamed from: a */
        View f19582a;

        /* renamed from: b */
        ImageView f19583b;

        /* renamed from: c */
        TextView f19584c;

        C4668a(View view) {
            super(view);
            this.f19582a = view.findViewById(R.id.content_ll);
            this.f19583b = (ImageView) view.findViewById(R.id.content_iv);
            this.f19584c = (TextView) view.findViewById(R.id.content_tv);
        }
    }

    /* renamed from: a */
    public void m4956a(AbstractC4669b bVar) {
        this.f19579c = bVar;
    }
}
