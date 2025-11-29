package com.limit.cache.adapter;

import android.text.TextUtils;
import android.widget.ImageView;
import android.widget.TextView;
import com.basics.frame.bean.Movies;
import com.bumptech.glide.ComponentCallbacks2C3418c;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.limit.cache.ApplicationC5319b;
import com.p486fq.p000x2d5a7ca1.R;
import p063c.p089d.p090a.p093l.C1444i;

/* loaded from: classes.dex */
public class MovieGridAdapter extends BaseQuickAdapter<Movies, BaseViewHolder> {
    public MovieGridAdapter(int i) {
        super(i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    /* renamed from: a */
    public void convert(BaseViewHolder baseViewHolder, Movies movies) {
        C1444i.m7378k(movies.getTitle(), (TextView) baseViewHolder.getView(R.id.tv_mv_title));
        ImageView imageView = (ImageView) baseViewHolder.getView(R.id.iv_cover);
        if (TextUtils.isEmpty(movies.getCover())) {
            imageView.setImageResource(R.drawable.bg_defaults);
        } else {
            ComponentCallbacks2C3418c.m15647u(ApplicationC5319b.f20658h).mo12933x(movies.getCover()).mo13626g().mo13617a0(R.drawable.bg_defaults).mo12907z0(imageView);
        }
        C1444i.m7378k(movies.getScore() + "", (TextView) baseViewHolder.getView(R.id.tvNum));
    }
}
