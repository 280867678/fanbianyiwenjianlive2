package com.limit.cache.adapter;

import android.content.Context;
import android.text.SpannableString;
import android.text.TextUtils;
import android.widget.ImageView;
import android.widget.TextView;
import com.basics.frame.bean.Movies;
import com.chad.library.adapter.base.BaseViewHolder;
import com.limit.cache.p341d.C5484n;
import com.limit.cache.p346h.C5677p;
import com.p490wr.p491xf0493707.R;
import com.umeng.analytics.pro.C6889d;
import p063c.p089d.p090a.p091j.C1457d;
import p063c.p089d.p090a.p093l.C1478j;
import p426f.p440x.p442c.C7598g;
import p426f.p440x.p442c.C7603l;

/* renamed from: com.limit.cache.adapter.w */
/* loaded from: classes.dex */
public final class C5417w {

    /* renamed from: a */
    public static final C5418a f23026a = new C5418a(null);

    /* renamed from: com.limit.cache.adapter.w$a */
    /* loaded from: classes.dex */
    public static final class C5418a {
        private C5418a() {
        }

        public /* synthetic */ C5418a(C7598g c7598g) {
            this();
        }

        /* renamed from: c */
        private final void m8523c(Context context, BaseViewHolder baseViewHolder, Movies movies, boolean z) {
            ImageView imageView = (ImageView) baseViewHolder.getView(R.id.iv_cover);
            if (!TextUtils.isEmpty(movies.getDuration())) {
                baseViewHolder.setGone(R.id.tvNum, true);
                baseViewHolder.setText(R.id.tvNum, movies.getDuration());
            } else {
                baseViewHolder.setGone(R.id.tvNum, false);
            }
            baseViewHolder.setTag(R.id.iv_cover, movies.getId());
            imageView.setVisibility(0);
            C1457d.f6844a.m21745f(imageView, z ? movies.getCover_vertical() : movies.getCover());
            String price = movies.getPrice();
            C7603l.m1981d(price, "item.price");
            C5484n.m8222m(baseViewHolder, context, price, movies.getType(), movies.getIs_buy());
        }

        /* renamed from: a */
        public final void m8525a(Context context, BaseViewHolder baseViewHolder, Movies movies, boolean z) {
            C7603l.m1980e(context, C6889d.f27219R);
            C7603l.m1980e(baseViewHolder, "helper");
            C7603l.m1980e(movies, "item");
            C1478j.m21679o(movies.getTitle(), (TextView) baseViewHolder.getView(R.id.tv_mv_title));
            m8523c(context, baseViewHolder, movies, z);
        }

        /* renamed from: b */
        public final void m8524b(Context context, BaseViewHolder baseViewHolder, Movies movies, boolean z, String str) {
            C7603l.m1980e(context, C6889d.f27219R);
            C7603l.m1980e(baseViewHolder, "helper");
            C7603l.m1980e(movies, "item");
            C7603l.m1980e(str, "keywords");
            SpannableString m21680n = C1478j.m21680n(C5677p.m7640f(context, R.color.colorPrimary), movies.getTitle(), str);
            C7603l.m1981d(m21680n, "matcherSearchText(getColor(context, R.color.colorPrimary),\n                    item.title, keywords)");
            ((TextView) baseViewHolder.getView(R.id.tv_mv_title)).setText(m21680n);
            m8523c(context, baseViewHolder, movies, z);
        }
    }
}
