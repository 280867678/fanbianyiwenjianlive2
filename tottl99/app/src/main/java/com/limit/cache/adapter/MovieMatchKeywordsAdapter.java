package com.limit.cache.adapter;

import android.content.Context;
import com.basics.frame.bean.Movies;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.limit.cache.adapter.C5300s;
import com.p486fq.p000x2d5a7ca1.R;
import p423f.p437x.p439c.C7234l;

/* loaded from: classes.dex */
public final class MovieMatchKeywordsAdapter extends BaseQuickAdapter<Movies, BaseViewHolder> {

    /* renamed from: a */
    private final String f20563a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MovieMatchKeywordsAdapter(String str) {
        super((int) R.layout.item_mv_land);
        C7234l.m30617e(str, "keywords");
        this.f20563a = str;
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
        c5301a.mo19341b(context, baseViewHolder, movies, false, this.f20563a);
    }
}
