package com.limit.cache.adapter;

import android.text.TextUtils;
import android.widget.ImageView;
import android.widget.TextView;
import com.bumptech.glide.ComponentCallbacks2C3509c;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.limit.cache.ApplicationC5437b;
import com.limit.cache.bean.CacheMovie;
import com.p490wr.p491xf0493707.R;
import p063c.p089d.p090a.p093l.C1478j;

/* loaded from: classes.dex */
public class LikedMvListAdapter extends BaseQuickAdapter<CacheMovie, BaseViewHolder> {

    /* renamed from: a */
    private boolean f22917a;

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    /* renamed from: a */
    public void convert(BaseViewHolder baseViewHolder, CacheMovie cacheMovie) {
        C1478j.m21679o(cacheMovie.getTitle(), (TextView) baseViewHolder.getView(R.id.title));
        ImageView imageView = (ImageView) baseViewHolder.getView(R.id.iv_cover);
        ImageView imageView2 = (ImageView) baseViewHolder.getView(R.id.iv_check);
        C1478j.m21679o(cacheMovie.getDuration(), (TextView) baseViewHolder.getView(R.id.tv_time));
        if (!TextUtils.isEmpty(cacheMovie.getCover())) {
            ComponentCallbacks2C3509c.m15083u(ApplicationC5437b.f23061h).mo8357x(cacheMovie.getCover()).mo8397h().m14929B0(imageView);
        }
        imageView2.setVisibility(this.f22917a ? 0 : 8);
        imageView2.setImageResource(cacheMovie.isSelected() ? R.drawable.icon_checked : R.drawable.icon_uncheck);
    }
}
