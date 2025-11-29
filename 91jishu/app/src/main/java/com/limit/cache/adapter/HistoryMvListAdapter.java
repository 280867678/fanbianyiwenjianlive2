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
import com.limit.cache.p336d.C5383m;
import com.p481cw.p482x173d658.R;
import p063c.p089d.p090a.p091j.C1445c;
import p063c.p089d.p090a.p093l.C1462i;
import p421f.p435x.p437c.C7261l;

/* loaded from: classes.dex */
public final class HistoryMvListAdapter extends BaseQuickAdapter<CacheMovie, BaseViewHolder> {

    /* renamed from: a */
    private boolean f22697a;

    public HistoryMvListAdapter(int i) {
        super(i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    @SuppressLint({"SetTextI18n"})
    /* renamed from: a */
    public void convert(BaseViewHolder baseViewHolder, CacheMovie cacheMovie) {
        C7261l.m1863e(baseViewHolder, "helper");
        C7261l.m1863e(cacheMovie, "item");
        C1462i.m20662k(cacheMovie.getTitle(), (TextView) baseViewHolder.getView(R.id.title));
        ImageView imageView = (ImageView) baseViewHolder.getView(R.id.iv_check);
        TextView textView = (TextView) baseViewHolder.getView(R.id.tv_time);
        RecyclerView recyclerView = (RecyclerView) baseViewHolder.getView(R.id.tags);
        ImageView imageView2 = (ImageView) baseViewHolder.getView(R.id.iv_cover);
        imageView.setVisibility(this.f22697a ? 0 : 8);
        imageView.setImageResource(cacheMovie.isSelected() ? R.drawable.icon_checked : R.drawable.icon_uncheck);
        recyclerView.setLayoutManager(new FlexboxLayoutManager(this.mContext));
        if (cacheMovie.getTags() != null) {
            recyclerView.setAdapter(new DownloadAdapter.C5297a(cacheMovie.getTags().size() <= 4 ? cacheMovie.getTags() : cacheMovie.getTags().subList(0, 4)));
        }
        textView.setText(C7261l.m1857k(cacheMovie.getCreate_time(), "观看"));
        C1445c.f6845a.m20702f(imageView2, cacheMovie.getCover());
        Context context = this.mContext;
        C7261l.m1864d(context, "mContext");
        String price = cacheMovie.getPrice();
        C7261l.m1864d(price, "item.price");
        C5383m.m7430m(baseViewHolder, context, price, cacheMovie.getType(), cacheMovie.getIs_buy());
    }

    /* renamed from: b */
    public final void m7824b() {
        this.f22697a = false;
        notifyDataSetChanged();
    }

    /* renamed from: c */
    public final boolean m7823c() {
        for (CacheMovie cacheMovie : getData()) {
            C7261l.m1865c(cacheMovie);
            if (!cacheMovie.isSelected()) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: d */
    public final boolean m7822d() {
        for (CacheMovie cacheMovie : getData()) {
            C7261l.m1865c(cacheMovie);
            if (cacheMovie.isSelected()) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: e */
    public final boolean m7821e() {
        return this.f22697a;
    }

    /* renamed from: f */
    public final void m7820f() {
        this.f22697a = true;
        notifyDataSetChanged();
    }
}
