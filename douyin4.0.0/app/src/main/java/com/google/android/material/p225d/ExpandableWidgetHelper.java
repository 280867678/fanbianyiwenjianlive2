package com.google.android.material.p225d;

import android.os.Bundle;
import android.view.View;
import android.view.ViewParent;
import androidx.annotation.IdRes;
import androidx.coordinatorlayout.widget.CoordinatorLayout;

/* renamed from: com.google.android.material.d.c */
/* loaded from: classes.dex */
public final class ExpandableWidgetHelper {

    /* renamed from: a */
    private final View f24174a;

    /* renamed from: b */
    private boolean f24175b = false;
    @IdRes

    /* renamed from: c */
    private int f24176c = 0;

    public ExpandableWidgetHelper(ExpandableWidget bVar) {
        this.f24174a = (View) bVar;
    }

    /* renamed from: a */
    public boolean m17567a(boolean z) {
        if (this.f24175b == z) {
            return false;
        }
        this.f24175b = z;
        m17564d();
        return true;
    }

    /* renamed from: a */
    public boolean m17570a() {
        return this.f24175b;
    }

    /* renamed from: b */
    public Bundle m17566b() {
        Bundle bundle = new Bundle();
        bundle.putBoolean("expanded", this.f24175b);
        bundle.putInt("expandedComponentIdHint", this.f24176c);
        return bundle;
    }

    /* renamed from: a */
    public void m17568a(Bundle bundle) {
        this.f24175b = bundle.getBoolean("expanded", false);
        this.f24176c = bundle.getInt("expandedComponentIdHint", 0);
        if (this.f24175b) {
            m17564d();
        }
    }

    /* renamed from: a */
    public void m17569a(@IdRes int i) {
        this.f24176c = i;
    }

    @IdRes
    /* renamed from: c */
    public int m17565c() {
        return this.f24176c;
    }

    /* renamed from: d */
    private void m17564d() {
        ViewParent parent = this.f24174a.getParent();
        if (parent instanceof CoordinatorLayout) {
            ((CoordinatorLayout) parent).m40416b(this.f24174a);
        }
    }
}
