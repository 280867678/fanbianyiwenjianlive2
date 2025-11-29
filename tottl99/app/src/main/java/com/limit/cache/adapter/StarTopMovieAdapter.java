package com.limit.cache.adapter;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.limit.cache.R$id;
import com.limit.cache.bean.TopMovie;
import com.limit.cache.p337d.C5358m;
import com.p486fq.p000x2d5a7ca1.R;
import p063c.p089d.p090a.p091j.C1427c;
import p423f.p437x.p439c.C7234l;

/* loaded from: classes.dex */
public final class StarTopMovieAdapter extends BaseQuickAdapter<TopMovie, BaseViewHolder> {
    public StarTopMovieAdapter() {
        super((int) R.layout.item_star_top_movie);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    /* renamed from: a */
    public void convert(BaseViewHolder baseViewHolder, TopMovie topMovie) {
        C7234l.m30617e(baseViewHolder, "helper");
        C7234l.m30617e(topMovie, "item");
        View view = baseViewHolder.itemView;
        C1427c.f6839a.mo6742f((ImageView) view.findViewById(R$id.image), topMovie.getCover_vertical());
        ((TextView) view.findViewById(R$id.title)).setText(topMovie.getTitle());
        Context context = this.mContext;
        C7234l.m30616d(context, "mContext");
        String price = topMovie.getPrice();
        if (price == null) {
            price = "";
        }
        C5358m.m23905m(baseViewHolder, context, price, topMovie.getType(), topMovie.is_buy());
    }
}
