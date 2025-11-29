package com.limit.cache.adapter;

import android.content.Context;
import android.text.TextUtils;
import android.widget.ImageView;
import android.widget.TextView;
import com.basics.frame.bean.Movies;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.limit.cache.p341d.C5484n;
import com.p490wr.p491xf0493707.R;
import p063c.p089d.p090a.p091j.C1457d;
import p063c.p089d.p090a.p093l.C1478j;
import p426f.p440x.p442c.C7603l;

/* loaded from: classes.dex */
public final class HomeMovieAdapter extends BaseQuickAdapter<Movies, BaseViewHolder> {
    public HomeMovieAdapter() {
        super((int) R.layout.item_mv_land);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    /* renamed from: a */
    public void convert(BaseViewHolder baseViewHolder, Movies movies) {
        C7603l.m1980e(baseViewHolder, "helper");
        C7603l.m1980e(movies, "item");
        C1478j.m21679o(movies.getTitle(), (TextView) baseViewHolder.getView(R.id.tv_mv_title));
        ImageView imageView = (ImageView) baseViewHolder.getView(R.id.iv_cover);
        ImageView imageView2 = (ImageView) baseViewHolder.getView(R.id.iv_cover2);
        if (!TextUtils.isEmpty(movies.getDuration())) {
            baseViewHolder.setGone(R.id.tvNum, true);
            baseViewHolder.setText(R.id.tvNum, movies.getDuration());
        } else {
            baseViewHolder.setGone(R.id.tvNum, false);
        }
        Context context = this.mContext;
        C7603l.m1981d(context, "mContext");
        String price = movies.getPrice();
        C7603l.m1981d(price, "item.price");
        C5484n.m8222m(baseViewHolder, context, price, movies.getType(), movies.getIs_buy());
        imageView.setVisibility(0);
        imageView2.setVisibility(0);
        C1457d.f6844a.m21745f(imageView, movies.getCover());
    }
}
