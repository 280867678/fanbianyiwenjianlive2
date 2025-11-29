package com.wasai.apk.p426a;

import android.content.Context;
import android.support.p036v7.widget.GridLayoutManager;
import android.support.p036v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.wasai.apk.R;
import com.wasai.apk.bean.GiftBean;
import com.wasai.apk.p426a.GiftGridRecyclerAdapter;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.wasai.apk.a.s */
/* loaded from: classes2.dex */
public class GiftViewPagerRecyclerAdapter extends RecyclerView.AbstractC0647a<RecyclerView.AbstractC0681x> {

    /* renamed from: a */
    private Context f19992a;

    /* renamed from: b */
    private List<List<GiftBean>> f19993b = new ArrayList();

    public GiftViewPagerRecyclerAdapter(Context context) {
        this.f19992a = context;
    }

    /* renamed from: a */
    public void m4825a(List<List<GiftBean>> list) {
        this.f19993b = list;
        notifyDataSetChanged();
    }

    /* renamed from: a */
    public GiftBean m4827a() {
        for (int i = 0; i < this.f19993b.size(); i++) {
            for (int i2 = 0; i2 < this.f19993b.get(i).size(); i2++) {
                if (this.f19993b.get(i).get(i2).isSelected) {
                    return this.f19993b.get(i).get(i2);
                }
            }
        }
        return null;
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
    public RecyclerView.AbstractC0681x onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new C4762a(LayoutInflater.from(this.f19992a).inflate(R.layout.item_gift_view_pager_recycler_layout, viewGroup, false));
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
    public void onBindViewHolder(RecyclerView.AbstractC0681x xVar, int i) {
        List<GiftBean> list = this.f19993b.get(i);
        C4762a aVar = (C4762a) xVar;
        if (list != null) {
            aVar.f19995a.setLayoutManager(new GridLayoutManager(this.f19992a, 4));
            GiftGridRecyclerAdapter qVar = new GiftGridRecyclerAdapter(this.f19992a, i);
            aVar.f19995a.setAdapter(qVar);
            if (list.size() > 0) {
                qVar.m4833a(list);
                qVar.m4835a(new GiftGridRecyclerAdapter.AbstractC4759b() { // from class: com.wasai.apk.a.s.1
                    @Override // com.wasai.apk.p426a.GiftGridRecyclerAdapter.AbstractC4759b
                    /* renamed from: a */
                    public void mo4824a(int i2, int i3) {
                        int i4 = 0;
                        while (i4 < GiftViewPagerRecyclerAdapter.this.f19993b.size()) {
                            int i5 = 0;
                            while (i5 < ((List) GiftViewPagerRecyclerAdapter.this.f19993b.get(i4)).size()) {
                                ((GiftBean) ((List) GiftViewPagerRecyclerAdapter.this.f19993b.get(i4)).get(i5)).isSelected = i4 == i3 && i5 == i2;
                                i5++;
                            }
                            i4++;
                        }
                        GiftViewPagerRecyclerAdapter.this.notifyDataSetChanged();
                    }
                });
            }
        }
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
    public int getItemCount() {
        List<List<GiftBean>> list = this.f19993b;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    /* compiled from: GiftViewPagerRecyclerAdapter.java */
    /* renamed from: com.wasai.apk.a.s$a */
    /* loaded from: classes2.dex */
    class C4762a extends RecyclerView.AbstractC0681x {

        /* renamed from: a */
        RecyclerView f19995a;

        C4762a(View view) {
            super(view);
            this.f19995a = (RecyclerView) view.findViewById(R.id.content_rv);
        }
    }
}
