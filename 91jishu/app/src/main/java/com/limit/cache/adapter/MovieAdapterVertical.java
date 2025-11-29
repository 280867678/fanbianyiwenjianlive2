package com.limit.cache.adapter;

import android.content.Context;
import com.basics.frame.bean.Movies;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.limit.cache.adapter.C5325s;
import com.p481cw.p482x173d658.R;
import p421f.p435x.p437c.C7261l;

/* loaded from: classes.dex */
public final class MovieAdapterVertical extends BaseQuickAdapter<Movies, BaseViewHolder> {
    public MovieAdapterVertical() {
        super((int) R.layout.item_mv_land_portrait);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    /* renamed from: a */
    public void convert(BaseViewHolder baseViewHolder, Movies movies) {
        C7261l.m1863e(baseViewHolder, "helper");
        C7261l.m1863e(movies, "item");
        C5325s.C5326a c5326a = C5325s.f22779a;
        Context context = this.mContext;
        C7261l.m1864d(context, "mContext");
        c5326a.m7710a(context, baseViewHolder, movies, true);
    }
}
