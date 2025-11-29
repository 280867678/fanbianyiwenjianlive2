package com.google.android.material.transformation;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.annotation.CallSuper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.ViewCompat;
import com.google.android.material.expandable.ExpandableWidget;
import java.util.List;

@Deprecated
/* loaded from: classes.dex */
public abstract class ExpandableBehavior extends CoordinatorLayout.Behavior<View> {

    /* renamed from: a */
    public int f24005a = 0;

    public ExpandableBehavior() {
    }

    /* renamed from: a */
    public abstract boolean mo19365a(View view, View view2, boolean z, boolean z2);

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    @CallSuper
    /* renamed from: b */
    public boolean mo19395b(CoordinatorLayout coordinatorLayout, View view, View view2) {
        ExpandableWidget expandableWidget = (ExpandableWidget) view2;
        if (!m19396a(expandableWidget.mo20794a())) {
            return false;
        }
        this.f24005a = expandableWidget.mo20794a() ? 1 : 2;
        return mo19365a((View) expandableWidget, view, expandableWidget.mo20794a(), true);
    }

    @Nullable
    /* renamed from: e */
    public ExpandableWidget m19394e(@NonNull CoordinatorLayout coordinatorLayout, @NonNull View view) {
        List<View> b = coordinatorLayout.m40420b(view);
        int size = b.size();
        for (int i = 0; i < size; i++) {
            View view2 = b.get(i);
            if (mo19369a(coordinatorLayout, (CoordinatorLayout) view, view2)) {
                return (ExpandableWidget) view2;
            }
        }
        return null;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    @CallSuper
    /* renamed from: a */
    public boolean mo19398a(@NonNull CoordinatorLayout coordinatorLayout, @NonNull final View view, int i) {
        final ExpandableWidget e;
        if (ViewCompat.m39666K(view) || (e = m19394e(coordinatorLayout, view)) == null || !m19396a(e.mo20794a())) {
            return false;
        }
        this.f24005a = e.mo20794a() ? 1 : 2;
        final int i2 = this.f24005a;
        view.getViewTreeObserver().addOnPreDrawListener(new ViewTreeObserver.OnPreDrawListener() { // from class: com.google.android.material.transformation.ExpandableBehavior.1
            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public boolean onPreDraw() {
                view.getViewTreeObserver().removeOnPreDrawListener(this);
                if (ExpandableBehavior.this.f24005a == i2) {
                    ExpandableBehavior expandableBehavior = ExpandableBehavior.this;
                    ExpandableWidget expandableWidget = e;
                    expandableBehavior.mo19365a((View) expandableWidget, view, expandableWidget.mo20794a(), false);
                }
                return false;
            }
        });
        return false;
    }

    public ExpandableBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    /* renamed from: a */
    public final boolean m19396a(boolean z) {
        if (!z) {
            return this.f24005a == 1;
        }
        int i = this.f24005a;
        return i == 0 || i == 2;
    }
}
