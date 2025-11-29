package android.support.p025v4.view;

import android.view.View;
import android.view.ViewGroup;

/* renamed from: android.support.v4.view.o */
/* loaded from: classes.dex */
public class NestedScrollingParentHelper {

    /* renamed from: a */
    private final ViewGroup f2444a;

    /* renamed from: b */
    private int f2445b;

    public NestedScrollingParentHelper(ViewGroup viewGroup) {
        this.f2444a = viewGroup;
    }

    /* renamed from: a */
    public void m23711a(View view, View view2, int i) {
        m23710a(view, view2, i, 0);
    }

    /* renamed from: a */
    public void m23710a(View view, View view2, int i, int i2) {
        this.f2445b = i;
    }

    /* renamed from: a */
    public int m23714a() {
        return this.f2445b;
    }

    /* renamed from: a */
    public void m23713a(View view) {
        m23712a(view, 0);
    }

    /* renamed from: a */
    public void m23712a(View view, int i) {
        this.f2445b = 0;
    }
}
