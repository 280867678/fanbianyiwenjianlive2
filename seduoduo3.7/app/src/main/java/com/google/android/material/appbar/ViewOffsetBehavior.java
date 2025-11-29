package com.google.android.material.appbar;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.coordinatorlayout.widget.CoordinatorLayout;

/* loaded from: classes.dex */
public class ViewOffsetBehavior<V extends View> extends CoordinatorLayout.Behavior<V> {

    /* renamed from: a */
    public ViewOffsetHelper f22244a;

    /* renamed from: b */
    public int f22245b = 0;

    /* renamed from: c */
    public int f22246c = 0;

    public ViewOffsetBehavior() {
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    /* renamed from: a */
    public boolean mo19398a(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v, int i) {
        mo21688b(coordinatorLayout, (CoordinatorLayout) v, i);
        if (this.f22244a == null) {
            this.f22244a = new ViewOffsetHelper(v);
        }
        this.f22244a.m21682d();
        this.f22244a.m21687a();
        int i2 = this.f22245b;
        if (i2 != 0) {
            this.f22244a.m21684b(i2);
            this.f22245b = 0;
        }
        int i3 = this.f22246c;
        if (i3 == 0) {
            return true;
        }
        this.f22244a.m21686a(i3);
        this.f22246c = 0;
        return true;
    }

    /* renamed from: b */
    public void mo21688b(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v, int i) {
        coordinatorLayout.m40408d(v, i);
    }

    /* renamed from: b */
    public int m21689b() {
        ViewOffsetHelper viewOffsetHelper = this.f22244a;
        if (viewOffsetHelper != null) {
            return viewOffsetHelper.m21683c();
        }
        return 0;
    }

    public ViewOffsetBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    /* renamed from: a */
    public boolean m21690a(int i) {
        ViewOffsetHelper viewOffsetHelper = this.f22244a;
        if (viewOffsetHelper != null) {
            return viewOffsetHelper.m21684b(i);
        }
        this.f22245b = i;
        return false;
    }
}
