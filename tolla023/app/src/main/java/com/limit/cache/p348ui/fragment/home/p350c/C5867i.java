package com.limit.cache.p348ui.fragment.home.p350c;

import android.view.View;
import android.widget.LinearLayout;
import com.basics.frame.widget.MyAdMarqueeView;
import com.limit.cache.p348ui.fragment.home.p349b.EnumC5850b;
import com.p490wr.p491xf0493707.R;
import p426f.p440x.p442c.C7603l;

/* renamed from: com.limit.cache.ui.fragment.home.c.i */
/* loaded from: classes.dex */
public final class C5867i extends AbstractC5859a {

    /* renamed from: c */
    private final MyAdMarqueeView f24022c;

    /* renamed from: d */
    private final LinearLayout f24023d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5867i(View view, EnumC5850b enumC5850b) {
        super(view, enumC5850b);
        C7603l.m1980e(view, "itemView");
        View findViewById = view.findViewById(R.id.marqueeView_view_8);
        C7603l.m1981d(findViewById, "itemView.findViewById(R.id.marqueeView_view_8)");
        this.f24022c = (MyAdMarqueeView) findViewById;
        View findViewById2 = view.findViewById(R.id.lly_view_win_8);
        C7603l.m1981d(findViewById2, "itemView.findViewById(R.id.lly_view_win_8)");
        this.f24023d = (LinearLayout) findViewById2;
    }

    /* renamed from: b */
    public final LinearLayout m6999b() {
        return this.f24023d;
    }

    /* renamed from: c */
    public final MyAdMarqueeView m6998c() {
        return this.f24022c;
    }
}
