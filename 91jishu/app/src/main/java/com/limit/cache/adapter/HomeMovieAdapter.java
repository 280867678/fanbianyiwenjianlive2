package com.limit.cache.adapter;

import android.content.Context;
import android.text.TextUtils;
import android.widget.ImageView;
import android.widget.TextView;
import com.basics.frame.bean.Movies;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.limit.cache.p336d.C5383m;
import com.p481cw.p482x173d658.R;
import p063c.p089d.p090a.p091j.C1445c;
import p063c.p089d.p090a.p093l.C1462i;
import p421f.p435x.p437c.C7261l;

/* loaded from: classes.dex */
public final class HomeMovieAdapter extends BaseQuickAdapter<Movies, BaseViewHolder> {
    public HomeMovieAdapter() {
        super((int) R.layout.item_mv_land);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    /* renamed from: a */
    public void convert(BaseViewHolder baseViewHolder, Movies movies) {
        C7261l.m1863e(baseViewHolder, "helper");
        C7261l.m1863e(movies, "item");
        C1462i.m20662k(movies.getTitle(), (TextView) baseViewHolder.getView(R.id.tv_mv_title));
        ImageView imageView = (ImageView) baseViewHolder.getView(R.id.iv_cover);
        ImageView imageView2 = (ImageView) baseViewHolder.getView(R.id.iv_cover2);
        if (!TextUtils.isEmpty(movies.getDuration())) {
            baseViewHolder.setGone(R.id.tvNum, true);
            baseViewHolder.setText(R.id.tvNum, movies.getDuration());
        } else {
            baseViewHolder.setGone(R.id.tvNum, false);
        }
        Context context = this.mContext;
        C7261l.m1864d(context, "mContext");
        String price = movies.getPrice();
        C7261l.m1864d(price, "item.price");
        C5383m.m7430m(baseViewHolder, context, price, movies.getType(), movies.getIs_buy());
        imageView.setVisibility(0);
        imageView2.setVisibility(0);
        C1445c.f6845a.m20702f(imageView, movies.getCover());
    }
}
