package com.google.android.material.p205d;

import android.os.Bundle;
import android.view.View;
import android.view.ViewParent;
import androidx.annotation.IdRes;
import androidx.coordinatorlayout.widget.CoordinatorLayout;

/* renamed from: com.google.android.material.d.c */
/* loaded from: classes.dex */
public final class ExpandableWidgetHelper {

    /* renamed from: a */
    private final View f22148a;

    /* renamed from: b */
    private boolean f22149b = false;
    @IdRes

    /* renamed from: c */
    private int f22150c = 0;

    public ExpandableWidgetHelper(ExpandableWidget bVar) {
        this.f22148a = (View) bVar;
    }

    /* renamed from: a */
    public boolean m14982a(boolean z) {
        if (this.f22149b == z) {
            return false;
        }
        this.f22149b = z;
        m14979d();
        return true;
    }

    /* renamed from: a */
    public boolean m14985a() {
        return this.f22149b;
    }

    /* renamed from: b */
    public Bundle m14981b() {
        Bundle bundle = new Bundle();
        bundle.putBoolean("expanded", this.f22149b);
        bundle.putInt("expandedComponentIdHint", this.f22150c);
        return bundle;
    }

    /* renamed from: a */
    public void m14983a(Bundle bundle) {
        this.f22149b = bundle.getBoolean("expanded", false);
        this.f22150c = bundle.getInt("expandedComponentIdHint", 0);
        if (this.f22149b) {
            m14979d();
        }
    }

    /* renamed from: a */
    public void m14984a(@IdRes int i) {
        this.f22150c = i;
    }

    @IdRes
    /* renamed from: c */
    public int m14980c() {
        return this.f22150c;
    }

    /* renamed from: d */
    private void m14979d() {
        ViewParent parent = this.f22148a.getParent();
        if (parent instanceof CoordinatorLayout) {
            ((CoordinatorLayout) parent).m36581b(this.f22148a);
        }
    }
}
