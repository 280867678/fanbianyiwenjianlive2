package com.limit.cache.adapter;

import android.content.Context;
import com.basics.frame.bean.Movies;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.limit.cache.adapter.C5417w;
import com.p490wr.p491xf0493707.R;
import p426f.p440x.p442c.C7603l;

/* loaded from: classes.dex */
public final class MovieAdapterVertical extends BaseQuickAdapter<Movies, BaseViewHolder> {
    public MovieAdapterVertical() {
        super((int) R.layout.item_mv_land_portrait);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    /* renamed from: a */
    public void convert(BaseViewHolder baseViewHolder, Movies movies) {
        C7603l.m1980e(baseViewHolder, "helper");
        C7603l.m1980e(movies, "item");
        C5417w.C5418a c5418a = C5417w.f23026a;
        Context context = this.mContext;
        C7603l.m1981d(context, "mContext");
        c5418a.m8525a(context, baseViewHolder, movies, true);
    }
}
