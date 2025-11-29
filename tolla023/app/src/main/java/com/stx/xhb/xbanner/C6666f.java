package com.stx.xhb.xbanner;

import android.content.Context;
import android.widget.Scroller;

/* renamed from: com.stx.xhb.xbanner.f */
/* loaded from: classes.dex */
public class C6666f extends Scroller {

    /* renamed from: a */
    private int f26249a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C6666f(Context context, int i) {
        super(context);
        this.f26249a = 800;
        this.f26249a = i;
    }

    @Override // android.widget.Scroller
    public void startScroll(int i, int i2, int i3, int i4) {
        super.startScroll(i, i2, i3, i4, this.f26249a);
    }

    @Override // android.widget.Scroller
    public void startScroll(int i, int i2, int i3, int i4, int i5) {
        super.startScroll(i, i2, i3, i4, this.f26249a);
    }
}
