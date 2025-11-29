package com.google.android.material.expandable;

import android.os.Bundle;
import android.view.View;
import android.view.ViewParent;
import androidx.annotation.IdRes;
import androidx.annotation.NonNull;
import androidx.coordinatorlayout.widget.CoordinatorLayout;

/* loaded from: classes.dex */
public final class ExpandableWidgetHelper {
    @NonNull

    /* renamed from: a */
    public final View f22801a;

    /* renamed from: b */
    public boolean f22802b = false;
    @IdRes

    /* renamed from: c */
    public int f22803c = 0;

    public ExpandableWidgetHelper(ExpandableWidget expandableWidget) {
        this.f22801a = (View) expandableWidget;
    }

    /* renamed from: a */
    public void m20857a(@NonNull Bundle bundle) {
        this.f22802b = bundle.getBoolean("expanded", false);
        this.f22803c = bundle.getInt("expandedComponentIdHint", 0);
        if (this.f22802b) {
            m20859a();
        }
    }

    @IdRes
    /* renamed from: b */
    public int m20856b() {
        return this.f22803c;
    }

    /* renamed from: c */
    public boolean m20855c() {
        return this.f22802b;
    }

    @NonNull
    /* renamed from: d */
    public Bundle m20854d() {
        Bundle bundle = new Bundle();
        bundle.putBoolean("expanded", this.f22802b);
        bundle.putInt("expandedComponentIdHint", this.f22803c);
        return bundle;
    }

    /* renamed from: a */
    public void m20858a(@IdRes int i) {
        this.f22803c = i;
    }

    /* renamed from: a */
    public final void m20859a() {
        ViewParent parent = this.f22801a.getParent();
        if (parent instanceof CoordinatorLayout) {
            ((CoordinatorLayout) parent).m40434a(this.f22801a);
        }
    }
}
