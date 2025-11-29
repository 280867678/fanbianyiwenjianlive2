package com.limit.cache.p342ui.fragment.home.p344c;

import android.view.View;
import android.widget.TextView;
import com.limit.cache.p342ui.fragment.home.p343b.EnumC5650b;
import com.p481cw.p482x173d658.R;
import com.stx.xhb.xbanner.XBanner;
import p421f.p435x.p437c.C7261l;

/* renamed from: com.limit.cache.ui.fragment.home.c.d */
/* loaded from: classes.dex */
public final class C5661d extends AbstractC5658a {

    /* renamed from: c */
    public XBanner f23536c;

    /* renamed from: d */
    public TextView f23537d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5661d(View view, EnumC5650b enumC5650b) {
        super(view, enumC5650b);
        C7261l.m1863e(view, "itemView");
        C7261l.m1865c(enumC5650b);
        View findViewById = view.findViewById(R.id.banner);
        C7261l.m1864d(findViewById, "itemView.findViewById(R.id.banner)");
        this.f23536c = (XBanner) findViewById;
        View findViewById2 = view.findViewById(R.id.banner_tv);
        C7261l.m1864d(findViewById2, "itemView.findViewById(R.id.banner_tv)");
        this.f23537d = (TextView) findViewById2;
    }
}
