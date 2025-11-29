package com.limit.cache.adapter;

import android.text.TextUtils;
import android.widget.ImageView;
import android.widget.TextView;
import com.basics.frame.bean.Movies;
import com.bumptech.glide.ComponentCallbacks2C3509c;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.limit.cache.ApplicationC5437b;
import com.p490wr.p491xf0493707.R;
import p063c.p089d.p090a.p093l.C1478j;

/* loaded from: classes.dex */
public class MovieGridAdapter extends BaseQuickAdapter<Movies, BaseViewHolder> {
    public MovieGridAdapter(int i) {
        super(i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    /* renamed from: a */
    public void convert(BaseViewHolder baseViewHolder, Movies movies) {
        C1478j.m21679o(movies.getTitle(), (TextView) baseViewHolder.getView(R.id.tv_mv_title));
        ImageView imageView = (ImageView) baseViewHolder.getView(R.id.iv_cover);
        if (TextUtils.isEmpty(movies.getCover())) {
            imageView.setImageResource(R.drawable.bg_defaults);
        } else {
            ComponentCallbacks2C3509c.m15083u(ApplicationC5437b.f23061h).mo8357x(movies.getCover()).mo8397h().mo8408c0(R.drawable.bg_defaults).m14929B0(imageView);
        }
        C1478j.m21679o(movies.getScore() + "", (TextView) baseViewHolder.getView(R.id.tvNum));
    }
}
