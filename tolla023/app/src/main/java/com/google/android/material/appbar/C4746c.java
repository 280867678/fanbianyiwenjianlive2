package com.google.android.material.appbar;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;

/* renamed from: com.google.android.material.appbar.c */
/* loaded from: classes.dex */
class C4746c<V extends View> extends CoordinatorLayout.AbstractC0422c<V> {

    /* renamed from: a */
    private C4747d f18226a;

    /* renamed from: b */
    private int f18227b = 0;

    /* renamed from: c */
    private int f18228c = 0;

    public C4746c() {
    }

    public C4746c(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    /* renamed from: E */
    public int mo11330E() {
        C4747d c4747d = this.f18226a;
        if (c4747d != null) {
            return c4747d.m11325c();
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: F */
    public void mo11329F(CoordinatorLayout coordinatorLayout, V v, int i) {
        coordinatorLayout.m25851M(v, i);
    }

    /* renamed from: G */
    public boolean mo11328G(int i) {
        C4747d c4747d = this.f18226a;
        if (c4747d != null) {
            return c4747d.m11322f(i);
        }
        this.f18227b = i;
        return false;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0422c
    /* renamed from: l */
    public boolean mo9424l(CoordinatorLayout coordinatorLayout, V v, int i) {
        mo11329F(coordinatorLayout, v, i);
        if (this.f18226a == null) {
            this.f18226a = new C4747d(v);
        }
        this.f18226a.m11324d();
        this.f18226a.m11327a();
        int i2 = this.f18227b;
        if (i2 != 0) {
            this.f18226a.m11322f(i2);
            this.f18227b = 0;
        }
        int i3 = this.f18228c;
        if (i3 != 0) {
            this.f18226a.m11323e(i3);
            this.f18228c = 0;
            return true;
        }
        return true;
    }
}
