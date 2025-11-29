package com.google.android.material.appbar;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;

/* renamed from: com.google.android.material.appbar.c */
/* loaded from: classes.dex */
class C4673c<V extends View> extends CoordinatorLayout.AbstractC0422c<V> {

    /* renamed from: a */
    private C4674d f18053a;

    /* renamed from: b */
    private int f18054b = 0;

    /* renamed from: c */
    private int f18055c = 0;

    public C4673c() {
    }

    public C4673c(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    /* renamed from: E */
    public int mo10420E() {
        C4674d c4674d = this.f18053a;
        if (c4674d != null) {
            return c4674d.m10415c();
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: F */
    public void mo10419F(CoordinatorLayout coordinatorLayout, V v, int i) {
        coordinatorLayout.m24816M(v, i);
    }

    /* renamed from: G */
    public boolean mo10418G(int i) {
        C4674d c4674d = this.f18053a;
        if (c4674d != null) {
            return c4674d.m10412f(i);
        }
        this.f18054b = i;
        return false;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0422c
    /* renamed from: l */
    public boolean mo8514l(CoordinatorLayout coordinatorLayout, V v, int i) {
        mo10419F(coordinatorLayout, v, i);
        if (this.f18053a == null) {
            this.f18053a = new C4674d(v);
        }
        this.f18053a.m10414d();
        this.f18053a.m10417a();
        int i2 = this.f18054b;
        if (i2 != 0) {
            this.f18053a.m10412f(i2);
            this.f18054b = 0;
        }
        int i3 = this.f18055c;
        if (i3 != 0) {
            this.f18053a.m10413e(i3);
            this.f18055c = 0;
            return true;
        }
        return true;
    }
}
