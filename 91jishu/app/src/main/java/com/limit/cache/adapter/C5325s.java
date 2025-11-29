package com.limit.cache.adapter;

import android.content.Context;
import android.text.SpannableString;
import android.widget.ImageView;
import android.widget.TextView;
import com.basics.frame.bean.Movies;
import com.chad.library.adapter.base.BaseViewHolder;
import com.limit.cache.p336d.C5383m;
import com.limit.cache.p340h.C5534k;
import com.p481cw.p482x173d658.R;
import com.umeng.analytics.pro.C6547d;
import p063c.p089d.p090a.p091j.C1445c;
import p063c.p089d.p090a.p093l.C1462i;
import p421f.p435x.p437c.C7256g;
import p421f.p435x.p437c.C7261l;

/* renamed from: com.limit.cache.adapter.s */
/* loaded from: classes.dex */
public final class C5325s {

    /* renamed from: a */
    public static final C5326a f22779a = new C5326a(null);

    /* renamed from: com.limit.cache.adapter.s$a */
    /* loaded from: classes.dex */
    public static final class C5326a {
        private C5326a() {
        }

        public /* synthetic */ C5326a(C7256g c7256g) {
            this();
        }

        /* renamed from: c */
        private final void m7708c(Context context, BaseViewHolder baseViewHolder, Movies movies, boolean z) {
            ImageView imageView = (ImageView) baseViewHolder.getView(R.id.iv_cover);
            baseViewHolder.setGone(R.id.tvNum, false);
            baseViewHolder.setTag(R.id.iv_cover, movies.getId());
            imageView.setVisibility(0);
            C1445c.f6845a.m20702f(imageView, z ? movies.getCover_vertical() : movies.getCover());
            String price = movies.getPrice();
            C7261l.m1864d(price, "item.price");
            C5383m.m7430m(baseViewHolder, context, price, movies.getType(), movies.getIs_buy());
        }

        /* renamed from: a */
        public final void m7710a(Context context, BaseViewHolder baseViewHolder, Movies movies, boolean z) {
            C7261l.m1863e(context, C6547d.f26461R);
            C7261l.m1863e(baseViewHolder, "helper");
            C7261l.m1863e(movies, "item");
            C1462i.m20662k(movies.getTitle(), (TextView) baseViewHolder.getView(R.id.tv_mv_title));
            m7708c(context, baseViewHolder, movies, z);
        }

        /* renamed from: b */
        public final void m7709b(Context context, BaseViewHolder baseViewHolder, Movies movies, boolean z, String str) {
            C7261l.m1863e(context, C6547d.f26461R);
            C7261l.m1863e(baseViewHolder, "helper");
            C7261l.m1863e(movies, "item");
            C7261l.m1863e(str, "keywords");
            SpannableString m20663j = C1462i.m20663j(C5534k.m6985f(context, R.color.colorPrimary), movies.getTitle(), str);
            C7261l.m1864d(m20663j, "matcherSearchText(getColor(context, R.color.colorPrimary),\n                    item.title, keywords)");
            ((TextView) baseViewHolder.getView(R.id.tv_mv_title)).setText(m20663j);
            m7708c(context, baseViewHolder, movies, z);
        }
    }
}
