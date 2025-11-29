package com.limit.cache.p343ui.fragment.home.p345c;

import android.view.View;
import android.widget.LinearLayout;
import com.basics.frame.widget.MyAdMarqueeView;
import com.limit.cache.p343ui.fragment.home.p344b.EnumC5624b;
import com.p486fq.p000x2d5a7ca1.R;
import p423f.p437x.p439c.C7234l;

/* renamed from: com.limit.cache.ui.fragment.home.c.h */
/* loaded from: classes.dex */
public final class C5639h extends AbstractC5632a {

    /* renamed from: c */
    private final MyAdMarqueeView f21398c;

    /* renamed from: d */
    private final LinearLayout f21399d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5639h(View view, EnumC5624b enumC5624b) {
        super(view, enumC5624b);
        C7234l.m30617e(view, "itemView");
        View findViewById = view.findViewById(R.id.marqueeView_view_8);
        C7234l.m30616d(findViewById, "itemView.findViewById(R.id.marqueeView_view_8)");
        this.f21398c = (MyAdMarqueeView) findViewById;
        View findViewById2 = view.findViewById(R.id.lly_view_win_8);
        C7234l.m30616d(findViewById2, "itemView.findViewById(R.id.lly_view_win_8)");
        this.f21399d = (LinearLayout) findViewById2;
    }

    /* renamed from: b */
    public final LinearLayout mo21342b() {
        return this.f21399d;
    }

    /* renamed from: c */
    public final MyAdMarqueeView mo21343c() {
        return this.f21398c;
    }
}
