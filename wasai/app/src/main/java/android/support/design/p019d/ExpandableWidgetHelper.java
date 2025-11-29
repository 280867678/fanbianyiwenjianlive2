package android.support.design.p019d;

import android.os.Bundle;
import android.support.design.widget.CoordinatorLayout;
import android.view.View;
import android.view.ViewParent;

/* renamed from: android.support.design.d.c */
/* loaded from: classes.dex */
public final class ExpandableWidgetHelper {

    /* renamed from: a */
    private final View f925a;

    /* renamed from: b */
    private boolean f926b;

    /* renamed from: c */
    private int f927c;

    /* renamed from: a */
    public boolean m25520a() {
        return this.f926b;
    }

    /* renamed from: b */
    public Bundle m25517b() {
        Bundle bundle = new Bundle();
        bundle.putBoolean("expanded", this.f926b);
        bundle.putInt("expandedComponentIdHint", this.f927c);
        return bundle;
    }

    /* renamed from: a */
    public void m25518a(Bundle bundle) {
        this.f926b = bundle.getBoolean("expanded", false);
        this.f927c = bundle.getInt("expandedComponentIdHint", 0);
        if (this.f926b) {
            m25515d();
        }
    }

    /* renamed from: a */
    public void m25519a(int i) {
        this.f927c = i;
    }

    /* renamed from: c */
    public int m25516c() {
        return this.f927c;
    }

    /* renamed from: d */
    private void m25515d() {
        ViewParent parent = this.f925a.getParent();
        if (parent instanceof CoordinatorLayout) {
            ((CoordinatorLayout) parent).m25292b(this.f925a);
        }
    }
}
