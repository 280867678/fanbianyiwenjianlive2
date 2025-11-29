package com.limit.cache.p343ui.fragment.home.p345c;

import android.view.View;
import android.widget.TextView;
import com.limit.cache.p343ui.fragment.home.p344b.EnumC5624b;
import com.p486fq.p000x2d5a7ca1.R;
import com.stx.xhb.xbanner.XBanner;
import p423f.p437x.p439c.C7234l;

/* renamed from: com.limit.cache.ui.fragment.home.c.d */
/* loaded from: classes.dex */
public final class C5635d extends AbstractC5632a {

    /* renamed from: c */
    public XBanner f21384c;

    /* renamed from: d */
    public TextView f21385d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5635d(View view, EnumC5624b enumC5624b) {
        super(view, enumC5624b);
        C7234l.m30617e(view, "itemView");
        C7234l.m30615c(enumC5624b);
        View findViewById = view.findViewById(R.id.banner);
        C7234l.m30616d(findViewById, "itemView.findViewById(R.id.banner)");
        this.f21384c = (XBanner) findViewById;
        View findViewById2 = view.findViewById(R.id.banner_tv);
        C7234l.m30616d(findViewById2, "itemView.findViewById(R.id.banner_tv)");
        this.f21385d = (TextView) findViewById2;
    }
}
