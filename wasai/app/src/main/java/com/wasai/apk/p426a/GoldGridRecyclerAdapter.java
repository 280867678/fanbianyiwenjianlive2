package com.wasai.apk.p426a;

import android.app.Activity;
import android.support.p036v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.wasai.apk.R;
import com.wasai.apk.bean.GoldBean;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.wasai.apk.a.t */
/* loaded from: classes2.dex */
public class GoldGridRecyclerAdapter extends RecyclerView.AbstractC0647a<RecyclerView.AbstractC0681x> {

    /* renamed from: a */
    private Activity f19997a;

    /* renamed from: b */
    private List<GoldBean> f19998b = new ArrayList();

    /* renamed from: c */
    private GoldBean f19999c;

    public GoldGridRecyclerAdapter(Activity activity) {
        this.f19997a = activity;
    }

    /* renamed from: a */
    public void m4821a(List<GoldBean> list) {
        this.f19998b = list;
        notifyDataSetChanged();
    }

    /* renamed from: a */
    public GoldBean m4823a() {
        return this.f19999c;
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
    public RecyclerView.AbstractC0681x onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new C4764a(LayoutInflater.from(this.f19997a).inflate(R.layout.item_gold_grid_recycler_layout, viewGroup, false));
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
    public void onBindViewHolder(RecyclerView.AbstractC0681x xVar, final int i) {
        final GoldBean goldBean = this.f19998b.get(i);
        C4764a aVar = (C4764a) xVar;
        if (goldBean != null) {
            int i2 = goldBean.resourceId;
            if (i2 > 0) {
                aVar.f20004b.setImageResource(i2);
            }
            if (goldBean.isSelected) {
                aVar.f20005c.setVisibility(0);
                this.f19999c = goldBean;
            } else {
                aVar.f20005c.setVisibility(8);
            }
            aVar.f20003a.setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.a.t.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (!goldBean.isSelected) {
                        int i3 = 0;
                        while (i3 < GoldGridRecyclerAdapter.this.f19998b.size()) {
                            ((GoldBean) GoldGridRecyclerAdapter.this.f19998b.get(i3)).isSelected = i3 == i;
                            i3++;
                        }
                        GoldGridRecyclerAdapter.this.notifyDataSetChanged();
                    }
                }
            });
        }
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
    public int getItemCount() {
        List<GoldBean> list = this.f19998b;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    /* compiled from: GoldGridRecyclerAdapter.java */
    /* renamed from: com.wasai.apk.a.t$a */
    /* loaded from: classes2.dex */
    class C4764a extends RecyclerView.AbstractC0681x {

        /* renamed from: a */
        View f20003a;

        /* renamed from: b */
        ImageView f20004b;

        /* renamed from: c */
        View f20005c;

        C4764a(View view) {
            super(view);
            this.f20003a = view.findViewById(R.id.content_rl);
            this.f20004b = (ImageView) view.findViewById(R.id.gold_iv);
            this.f20005c = view.findViewById(R.id.rect_v);
        }
    }
}
