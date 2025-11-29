package com.limit.cache.adapter;

import android.content.Context;
import android.text.TextUtils;
import android.widget.ImageView;
import android.widget.TextView;
import com.basics.frame.bean.Movies;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.limit.cache.p337d.C5358m;
import com.p486fq.p000x2d5a7ca1.R;
import p063c.p089d.p090a.p091j.C1427c;
import p063c.p089d.p090a.p093l.C1444i;
import p423f.p437x.p439c.C7234l;

/* loaded from: classes.dex */
public final class HomeMovieAdapter extends BaseQuickAdapter<Movies, BaseViewHolder> {
    public HomeMovieAdapter() {
        super((int) R.layout.item_mv_land);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    /* renamed from: a */
    public void convert(BaseViewHolder baseViewHolder, Movies movies) {
        C7234l.m30617e(baseViewHolder, "helper");
        C7234l.m30617e(movies, "item");
        C1444i.m7378k(movies.getTitle(), (TextView) baseViewHolder.getView(R.id.tv_mv_title));
        ImageView imageView = (ImageView) baseViewHolder.getView(R.id.iv_cover);
        ImageView imageView2 = (ImageView) baseViewHolder.getView(R.id.iv_cover2);
        if (!TextUtils.isEmpty(movies.getDuration())) {
            baseViewHolder.setGone(R.id.tvNum, true);
            baseViewHolder.setText(R.id.tvNum, movies.getDuration());
        } else {
            baseViewHolder.setGone(R.id.tvNum, false);
        }
        Context context = this.mContext;
        C7234l.m30616d(context, "mContext");
        String price = movies.getPrice();
        C7234l.m30616d(price, "item.price");
        C5358m.m23905m(baseViewHolder, context, price, movies.getType(), movies.getIs_buy());
        imageView.setVisibility(0);
        imageView2.setVisibility(0);
        C1427c.f6839a.mo6742f(imageView, movies.getCover());
    }
}
