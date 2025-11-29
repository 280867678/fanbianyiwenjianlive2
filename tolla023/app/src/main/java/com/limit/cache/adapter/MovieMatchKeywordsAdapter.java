package com.limit.cache.adapter;

import android.content.Context;
import com.basics.frame.bean.Movies;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.limit.cache.adapter.C5417w;
import com.p490wr.p491xf0493707.R;
import p426f.p440x.p442c.C7603l;

/* loaded from: classes.dex */
public final class MovieMatchKeywordsAdapter extends BaseQuickAdapter<Movies, BaseViewHolder> {

    /* renamed from: a */
    private final String f22919a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MovieMatchKeywordsAdapter(String str) {
        super((int) R.layout.item_mv_land);
        C7603l.m1980e(str, "keywords");
        this.f22919a = str;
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
        c5418a.m8524b(context, baseViewHolder, movies, false, this.f22919a);
    }
}
