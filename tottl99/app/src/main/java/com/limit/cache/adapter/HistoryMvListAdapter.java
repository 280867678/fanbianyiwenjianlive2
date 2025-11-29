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
import com.limit.cache.p337d.C5358m;
import com.p486fq.p000x2d5a7ca1.R;
import p063c.p089d.p090a.p091j.C1427c;
import p063c.p089d.p090a.p093l.C1444i;
import p423f.p437x.p439c.C7234l;

/* loaded from: classes.dex */
public final class HistoryMvListAdapter extends BaseQuickAdapter<CacheMovie, BaseViewHolder> {

    /* renamed from: a */
    private boolean f20544a;

    public HistoryMvListAdapter(int i) {
        super(i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    @SuppressLint({"SetTextI18n"})
    /* renamed from: a */
    public void convert(BaseViewHolder baseViewHolder, CacheMovie cacheMovie) {
        C7234l.m30617e(baseViewHolder, "helper");
        C7234l.m30617e(cacheMovie, "item");
        C1444i.m7378k(cacheMovie.getTitle(), (TextView) baseViewHolder.getView(R.id.title));
        ImageView imageView = (ImageView) baseViewHolder.getView(R.id.iv_check);
        TextView textView = (TextView) baseViewHolder.getView(R.id.tv_time);
        RecyclerView recyclerView = (RecyclerView) baseViewHolder.getView(R.id.tags);
        ImageView imageView2 = (ImageView) baseViewHolder.getView(R.id.iv_cover);
        imageView.setVisibility(this.f20544a ? 0 : 8);
        imageView.setImageResource(cacheMovie.isSelected() ? R.drawable.icon_checked : R.drawable.icon_uncheck);
        recyclerView.setLayoutManager(new FlexboxLayoutManager(this.mContext));
        if (cacheMovie.getTags() != null) {
            recyclerView.setAdapter(new DownloadAdapter.C5272a(cacheMovie.getTags().size() <= 4 ? cacheMovie.getTags() : cacheMovie.getTags().subList(0, 4)));
        }
        textView.setText(C7234l.m30623k(cacheMovie.getCreate_time(), "观看"));
        C1427c.f6839a.mo6742f(imageView2, cacheMovie.getCover());
        Context context = this.mContext;
        C7234l.m30616d(context, "mContext");
        String price = cacheMovie.getPrice();
        C7234l.m30616d(price, "item.price");
        C5358m.m23905m(baseViewHolder, context, price, cacheMovie.getType(), cacheMovie.getIs_buy());
    }

    /* renamed from: b */
    public final void mo19247b() {
        this.f20544a = false;
        notifyDataSetChanged();
    }

    /* renamed from: c */
    public final boolean mo19248c() {
        for (CacheMovie cacheMovie : getData()) {
            C7234l.m30615c(cacheMovie);
            if (!cacheMovie.isSelected()) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: d */
    public final boolean mo19249d() {
        for (CacheMovie cacheMovie : getData()) {
            C7234l.m30615c(cacheMovie);
            if (cacheMovie.isSelected()) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: e */
    public final boolean mo19250e() {
        return this.f20544a;
    }

    /* renamed from: f */
    public final void mo19251f() {
        this.f20544a = true;
        notifyDataSetChanged();
    }
}
