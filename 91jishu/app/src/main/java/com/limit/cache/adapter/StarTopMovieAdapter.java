package com.limit.cache.adapter;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.limit.cache.R$id;
import com.limit.cache.bean.TopMovie;
import com.limit.cache.p336d.C5383m;
import com.p481cw.p482x173d658.R;
import p063c.p089d.p090a.p091j.C1445c;
import p421f.p435x.p437c.C7261l;

/* loaded from: classes.dex */
public final class StarTopMovieAdapter extends BaseQuickAdapter<TopMovie, BaseViewHolder> {
    public StarTopMovieAdapter() {
        super((int) R.layout.item_star_top_movie);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    /* renamed from: a */
    public void convert(BaseViewHolder baseViewHolder, TopMovie topMovie) {
        C7261l.m1863e(baseViewHolder, "helper");
        C7261l.m1863e(topMovie, "item");
        View view = baseViewHolder.itemView;
        C1445c.f6845a.m20702f((ImageView) view.findViewById(R$id.image), topMovie.getCover_vertical());
        ((TextView) view.findViewById(R$id.title)).setText(topMovie.getTitle());
        Context context = this.mContext;
        C7261l.m1864d(context, "mContext");
        String price = topMovie.getPrice();
        if (price == null) {
            price = "";
        }
        C5383m.m7430m(baseViewHolder, context, price, topMovie.getType(), topMovie.is_buy());
    }
}
