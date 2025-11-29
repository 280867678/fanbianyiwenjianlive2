package com.limit.cache.adapter;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.limit.cache.R$id;
import com.limit.cache.bean.TopMovie;
import com.limit.cache.p341d.C5484n;
import com.p490wr.p491xf0493707.R;
import p063c.p089d.p090a.p091j.C1457d;
import p426f.p440x.p442c.C7603l;

/* loaded from: classes.dex */
public final class StarTopMovieAdapter extends BaseQuickAdapter<TopMovie, BaseViewHolder> {
    public StarTopMovieAdapter() {
        super((int) R.layout.item_star_top_movie);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    /* renamed from: a */
    public void convert(BaseViewHolder baseViewHolder, TopMovie topMovie) {
        C7603l.m1980e(baseViewHolder, "helper");
        C7603l.m1980e(topMovie, "item");
        View view = baseViewHolder.itemView;
        C1457d.f6844a.m21745f((ImageView) view.findViewById(R$id.image), topMovie.getCover_vertical());
        ((TextView) view.findViewById(R$id.title)).setText(topMovie.getTitle());
        Context context = this.mContext;
        C7603l.m1981d(context, "mContext");
        String price = topMovie.getPrice();
        if (price == null) {
            price = "";
        }
        C5484n.m8222m(baseViewHolder, context, price, topMovie.getType(), topMovie.is_buy());
    }
}
