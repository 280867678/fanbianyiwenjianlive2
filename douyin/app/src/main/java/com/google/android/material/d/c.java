package com.google.android.material.d;

import android.os.Bundle;
import android.view.View;
import android.view.ViewParent;
import androidx.annotation.IdRes;
import androidx.coordinatorlayout.widget.CoordinatorLayout;

/* compiled from: ExpandableWidgetHelper.java */
/* loaded from: classes.dex */
public final class c {

    /* renamed from: a  reason: collision with root package name */
    private final View f6845a;

    /* renamed from: b  reason: collision with root package name */
    private boolean f6846b = false;
    @IdRes

    /* renamed from: c  reason: collision with root package name */
    private int f6847c = 0;

    public c(b bVar) {
        this.f6845a = (View) bVar;
    }

    private void d() {
        ViewParent parent = this.f6845a.getParent();
        if (parent instanceof CoordinatorLayout) {
            ((CoordinatorLayout) parent).a(this.f6845a);
        }
    }

    public boolean a(boolean z) {
        if (this.f6846b == z) {
            return false;
        }
        this.f6846b = z;
        d();
        return true;
    }

    public boolean b() {
        return this.f6846b;
    }

    public Bundle c() {
        Bundle bundle = new Bundle();
        bundle.putBoolean("expanded", this.f6846b);
        bundle.putInt("expandedComponentIdHint", this.f6847c);
        return bundle;
    }

    public void a(Bundle bundle) {
        this.f6846b = bundle.getBoolean("expanded", false);
        this.f6847c = bundle.getInt("expandedComponentIdHint", 0);
        if (this.f6846b) {
            d();
        }
    }

    public void a(@IdRes int i) {
        this.f6847c = i;
    }

    @IdRes
    public int a() {
        return this.f6847c;
    }
}
