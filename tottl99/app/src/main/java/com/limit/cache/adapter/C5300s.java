package com.limit.cache.adapter;

import android.content.Context;
import android.text.SpannableString;
import android.widget.ImageView;
import android.widget.TextView;
import com.basics.frame.bean.Movies;
import com.chad.library.adapter.base.BaseViewHolder;
import com.limit.cache.p337d.C5358m;
import com.limit.cache.p341h.C5508k;
import com.p486fq.p000x2d5a7ca1.R;
import com.umeng.analytics.pro.C6520d;
import p063c.p089d.p090a.p091j.C1427c;
import p063c.p089d.p090a.p093l.C1444i;
import p423f.p437x.p439c.C7229g;
import p423f.p437x.p439c.C7234l;

/* renamed from: com.limit.cache.adapter.s */
/* loaded from: classes.dex */
public final class C5300s {

    /* renamed from: a */
    public static final C5301a f20626a = new C5301a(null);

    /* renamed from: com.limit.cache.adapter.s$a */
    /* loaded from: classes.dex */
    public static final class C5301a {
        private C5301a() {
        }

        public /* synthetic */ C5301a(C7229g c7229g) {
            this();
        }

        /* renamed from: c */
        private final void m23546c(Context context, BaseViewHolder baseViewHolder, Movies movies, boolean z) {
            ImageView imageView = (ImageView) baseViewHolder.getView(R.id.iv_cover);
            baseViewHolder.setGone(R.id.tvNum, false);
            baseViewHolder.setTag(R.id.iv_cover, movies.getId());
            imageView.setVisibility(0);
            C1427c.f6839a.mo6742f(imageView, z ? movies.getCover_vertical() : movies.getCover());
            String price = movies.getPrice();
            C7234l.m30616d(price, "item.price");
            C5358m.m23905m(baseViewHolder, context, price, movies.getType(), movies.getIs_buy());
        }

        /* renamed from: a */
        public final void mo19340a(Context context, BaseViewHolder baseViewHolder, Movies movies, boolean z) {
            C7234l.m30617e(context, C6520d.f24300R);
            C7234l.m30617e(baseViewHolder, "helper");
            C7234l.m30617e(movies, "item");
            C1444i.m7378k(movies.getTitle(), (TextView) baseViewHolder.getView(R.id.tv_mv_title));
            m23546c(context, baseViewHolder, movies, z);
        }

        /* renamed from: b */
        public final void mo19341b(Context context, BaseViewHolder baseViewHolder, Movies movies, boolean z, String str) {
            C7234l.m30617e(context, C6520d.f24300R);
            C7234l.m30617e(baseViewHolder, "helper");
            C7234l.m30617e(movies, "item");
            C7234l.m30617e(str, "keywords");
            SpannableString m7377j = C1444i.m7377j(C5508k.m24456f(context, R.color.colorPrimary), movies.getTitle(), str);
            C7234l.m30616d(m7377j, "matcherSearchText(getColor(context, R.color.colorPrimary),\n                    item.title, keywords)");
            ((TextView) baseViewHolder.getView(R.id.tv_mv_title)).setText(m7377j);
            m23546c(context, baseViewHolder, movies, z);
        }
    }
}
