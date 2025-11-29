package com.limit.cache.p342ui.fragment.home.p344c;

import android.view.View;
import android.widget.LinearLayout;
import com.basics.frame.widget.MyAdMarqueeView;
import com.limit.cache.p342ui.fragment.home.p343b.EnumC5650b;
import com.p481cw.p482x173d658.R;
import p421f.p435x.p437c.C7261l;

/* renamed from: com.limit.cache.ui.fragment.home.c.h */
/* loaded from: classes.dex */
public final class C5665h extends AbstractC5658a {

    /* renamed from: c */
    private final MyAdMarqueeView f23550c;

    /* renamed from: d */
    private final LinearLayout f23551d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5665h(View view, EnumC5650b enumC5650b) {
        super(view, enumC5650b);
        C7261l.m1863e(view, "itemView");
        View findViewById = view.findViewById(R.id.marqueeView_view_8);
        C7261l.m1864d(findViewById, "itemView.findViewById(R.id.marqueeView_view_8)");
        this.f23550c = (MyAdMarqueeView) findViewById;
        View findViewById2 = view.findViewById(R.id.lly_view_win_8);
        C7261l.m1864d(findViewById2, "itemView.findViewById(R.id.lly_view_win_8)");
        this.f23551d = (LinearLayout) findViewById2;
    }

    /* renamed from: b */
    public final LinearLayout m6512b() {
        return this.f23551d;
    }

    /* renamed from: c */
    public final MyAdMarqueeView m6511c() {
        return this.f23550c;
    }
}
