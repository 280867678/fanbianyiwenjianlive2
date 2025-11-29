package com.limit.cache.adapter;

import android.content.Context;
import com.basics.frame.bean.Movies;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.limit.cache.adapter.C5300s;
import com.p486fq.p000x2d5a7ca1.R;
import p423f.p437x.p439c.C7234l;

/* loaded from: classes.dex */
public final class MovieAdapterVertical extends BaseQuickAdapter<Movies, BaseViewHolder> {
    public MovieAdapterVertical() {
        super((int) R.layout.item_mv_land_portrait);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    /* renamed from: a */
    public void convert(BaseViewHolder baseViewHolder, Movies movies) {
        C7234l.m30617e(baseViewHolder, "helper");
        C7234l.m30617e(movies, "item");
        C5300s.C5301a c5301a = C5300s.f20626a;
        Context context = this.mContext;
        C7234l.m30616d(context, "mContext");
        c5301a.mo19340a(context, baseViewHolder, movies, true);
    }
}
