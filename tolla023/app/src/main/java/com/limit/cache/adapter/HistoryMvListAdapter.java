package com.limit.cache.adapter;

import android.annotation.SuppressLint;
import android.content.Context;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.google.android.flexbox.FlexboxLayoutManager;
import com.limit.cache.adapter.DownloadAdapter;
import com.limit.cache.bean.CacheMovie;
import com.limit.cache.p341d.C5484n;
import com.p490wr.p491xf0493707.R;
import p063c.p089d.p090a.p091j.C1457d;
import p063c.p089d.p090a.p093l.C1478j;
import p426f.p440x.p442c.C7603l;

/* loaded from: classes.dex */
public final class HistoryMvListAdapter extends BaseQuickAdapter<CacheMovie, BaseViewHolder> {

    /* renamed from: a */
    private boolean f22897a;

    public HistoryMvListAdapter(int i) {
        super(i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    @SuppressLint({"SetTextI18n"})
    /* renamed from: a */
    public void convert(BaseViewHolder baseViewHolder, CacheMovie cacheMovie) {
        C7603l.m1980e(baseViewHolder, "helper");
        C7603l.m1980e(cacheMovie, "item");
        C1478j.m21679o(cacheMovie.getTitle(), (TextView) baseViewHolder.getView(R.id.title));
        ImageView imageView = (ImageView) baseViewHolder.getView(R.id.iv_check);
        TextView textView = (TextView) baseViewHolder.getView(R.id.tv_time);
        RecyclerView recyclerView = (RecyclerView) baseViewHolder.getView(R.id.tags);
        ImageView imageView2 = (ImageView) baseViewHolder.getView(R.id.iv_cover);
        imageView.setVisibility(this.f22897a ? 0 : 8);
        imageView.setImageResource(cacheMovie.isSelected() ? R.drawable.icon_checked : R.drawable.icon_uncheck);
        recyclerView.setLayoutManager(new FlexboxLayoutManager(this.mContext));
        if (cacheMovie.getTags() != null) {
            recyclerView.setAdapter(new DownloadAdapter.C5371a(cacheMovie.getTags().size() <= 4 ? cacheMovie.getTags() : cacheMovie.getTags().subList(0, 4)));
        }
        textView.setText(C7603l.m1974k(cacheMovie.getCreate_time(), "观看"));
        C1457d.f6844a.m21745f(imageView2, cacheMovie.getCover());
        Context context = this.mContext;
        C7603l.m1981d(context, "mContext");
        String price = cacheMovie.getPrice();
        C7603l.m1981d(price, "item.price");
        C5484n.m8222m(baseViewHolder, context, price, cacheMovie.getType(), cacheMovie.getIs_buy());
    }

    /* renamed from: b */
    public final void m8718b() {
        this.f22897a = false;
        notifyDataSetChanged();
    }

    /* renamed from: c */
    public final boolean m8717c() {
        for (CacheMovie cacheMovie : getData()) {
            C7603l.m1982c(cacheMovie);
            if (!cacheMovie.isSelected()) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: d */
    public final boolean m8716d() {
        for (CacheMovie cacheMovie : getData()) {
            C7603l.m1982c(cacheMovie);
            if (cacheMovie.isSelected()) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: e */
    public final boolean m8715e() {
        return this.f22897a;
    }

    /* renamed from: f */
    public final void m8714f() {
        this.f22897a = true;
        notifyDataSetChanged();
    }
}
