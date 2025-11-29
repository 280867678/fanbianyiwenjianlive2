package com.limit.cache.p348ui.fragment.home.p350c;

import android.view.View;
import android.widget.TextView;
import com.limit.cache.p348ui.fragment.home.p349b.EnumC5850b;
import com.p490wr.p491xf0493707.R;
import com.stx.xhb.xbanner.XBanner;
import p426f.p440x.p442c.C7603l;

/* renamed from: com.limit.cache.ui.fragment.home.c.d */
/* loaded from: classes.dex */
public final class C5862d extends AbstractC5859a {

    /* renamed from: c */
    public XBanner f24007c;

    /* renamed from: d */
    public TextView f24008d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5862d(View view, EnumC5850b enumC5850b) {
        super(view, enumC5850b);
        C7603l.m1980e(view, "itemView");
        C7603l.m1982c(enumC5850b);
        View findViewById = view.findViewById(R.id.banner);
        C7603l.m1981d(findViewById, "itemView.findViewById(R.id.banner)");
        this.f24007c = (XBanner) findViewById;
        View findViewById2 = view.findViewById(R.id.banner_tv);
        C7603l.m1981d(findViewById2, "itemView.findViewById(R.id.banner_tv)");
        this.f24008d = (TextView) findViewById2;
    }
}
