package com.p349ms.banner;

import android.content.Context;
import android.widget.Scroller;

/* renamed from: com.ms.banner.a */
/* loaded from: classes.dex */
public class C6121a extends Scroller {

    /* renamed from: a */
    private int f22530a = 800;

    public C6121a(Context context) {
        super(context);
    }

    /* renamed from: a */
    public void mo22317a(int i) {
        this.f22530a = i;
    }

    @Override // android.widget.Scroller
    public void startScroll(int i, int i2, int i3, int i4) {
        super.startScroll(i, i2, i3, i4, this.f22530a);
    }

    @Override // android.widget.Scroller
    public void startScroll(int i, int i2, int i3, int i4, int i5) {
        super.startScroll(i, i2, i3, i4, this.f22530a);
    }
}
