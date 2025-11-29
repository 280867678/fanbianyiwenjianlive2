package com.limit.cache.adapter;

import android.text.TextUtils;
import android.widget.ImageView;
import android.widget.TextView;
import com.bumptech.glide.ComponentCallbacks2C3509c;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.limit.cache.bean.MoviesGuessLike;
import com.p490wr.p491xf0493707.R;
import p063c.p089d.p090a.p091j.C1457d;
import p063c.p089d.p090a.p093l.C1478j;

/* loaded from: classes.dex */
public class MoviesGuessLikeAdapter extends BaseQuickAdapter<MoviesGuessLike, BaseViewHolder> {
    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    /* renamed from: a */
    public void convert(BaseViewHolder baseViewHolder, MoviesGuessLike moviesGuessLike) {
        ImageView imageView = (ImageView) baseViewHolder.getView(R.id.iv_cover);
        TextView textView = (TextView) baseViewHolder.getView(R.id.tv_mv_title);
        if (!TextUtils.isEmpty(moviesGuessLike.getCover())) {
            C1457d.m21751c(imageView, moviesGuessLike.getCover());
        } else {
            ComponentCallbacks2C3509c.m15083u(this.mContext).mo8359v(Integer.valueOf((int) R.drawable.image_placeholder)).m14929B0(imageView);
        }
        baseViewHolder.setGone(R.id.tvNum, false);
        C1478j.m21679o(moviesGuessLike.getTitle(), textView);
    }
}
