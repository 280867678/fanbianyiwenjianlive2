package com.google.android.material.appbar;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;

/* renamed from: com.google.android.material.appbar.c */
/* loaded from: classes.dex */
class C4651c<V extends View> extends CoordinatorLayout.AbstractC0411c<V> {

    /* renamed from: a */
    private C4652d f18040a;

    /* renamed from: b */
    private int f18041b = 0;

    /* renamed from: c */
    private int f18042c = 0;

    public C4651c() {
    }

    public C4651c(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    /* renamed from: E */
    public int mo16192E() {
        C4652d c4652d = this.f18040a;
        if (c4652d != null) {
            return c4652d.mo16282c();
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: F */
    public void mo16274F(CoordinatorLayout coordinatorLayout, V v, int i) {
        coordinatorLayout.mo2496M(v, i);
    }

    /* renamed from: G */
    public boolean mo16193G(int i) {
        C4652d c4652d = this.f18040a;
        if (c4652d != null) {
            return c4652d.mo16285f(i);
        }
        this.f18041b = i;
        return false;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0411c
    /* renamed from: l */
    public boolean mo2558l(CoordinatorLayout coordinatorLayout, V v, int i) {
        mo16274F(coordinatorLayout, v, i);
        if (this.f18040a == null) {
            this.f18040a = new C4652d(v);
        }
        this.f18040a.mo16283d();
        this.f18040a.mo16280a();
        int i2 = this.f18041b;
        if (i2 != 0) {
            this.f18040a.mo16285f(i2);
            this.f18041b = 0;
        }
        int i3 = this.f18042c;
        if (i3 != 0) {
            this.f18040a.mo16284e(i3);
            this.f18042c = 0;
            return true;
        }
        return true;
    }
}
