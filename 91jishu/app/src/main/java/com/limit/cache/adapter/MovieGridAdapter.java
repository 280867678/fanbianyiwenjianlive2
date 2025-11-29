package com.limit.cache.adapter;

import android.text.TextUtils;
import android.widget.ImageView;
import android.widget.TextView;
import com.basics.frame.bean.Movies;
import com.bumptech.glide.ComponentCallbacks2C3436c;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.limit.cache.ApplicationC5344b;
import com.p481cw.p482x173d658.R;
import p063c.p089d.p090a.p093l.C1462i;

/* loaded from: classes.dex */
public class MovieGridAdapter extends BaseQuickAdapter<Movies, BaseViewHolder> {
    public MovieGridAdapter(int i) {
        super(i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    /* renamed from: a */
    public void convert(BaseViewHolder baseViewHolder, Movies movies) {
        C1462i.m20662k(movies.getTitle(), (TextView) baseViewHolder.getView(R.id.tv_mv_title));
        ImageView imageView = (ImageView) baseViewHolder.getView(R.id.iv_cover);
        if (TextUtils.isEmpty(movies.getCover())) {
            imageView.setImageResource(R.drawable.bg_defaults);
        } else {
            ComponentCallbacks2C3436c.m14172u(ApplicationC5344b.f22811h).mo7548x(movies.getCover()).mo7583g().mo7596a0(R.drawable.bg_defaults).m14006z0(imageView);
        }
        C1462i.m20662k(movies.getScore() + "", (TextView) baseViewHolder.getView(R.id.tvNum));
    }
}
