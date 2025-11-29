package com.p353ms.banner;

import android.content.Context;
import android.widget.Scroller;

/* renamed from: com.ms.banner.a */
/* loaded from: classes.dex */
public class C6490a extends Scroller {

    /* renamed from: a */
    private int f25440a = 800;

    public C6490a(Context context) {
        super(context);
    }

    /* renamed from: a */
    public void m5290a(int i) {
        this.f25440a = i;
    }

    @Override // android.widget.Scroller
    public void startScroll(int i, int i2, int i3, int i4) {
        super.startScroll(i, i2, i3, i4, this.f25440a);
    }

    @Override // android.widget.Scroller
    public void startScroll(int i, int i2, int i3, int i4, int i5) {
        super.startScroll(i, i2, i3, i4, this.f25440a);
    }
}
