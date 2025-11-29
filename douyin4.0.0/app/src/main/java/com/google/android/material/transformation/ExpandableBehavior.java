package com.google.android.material.transformation;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import androidx.annotation.CallSuper;
import androidx.annotation.Nullable;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.ViewCompat;
import com.google.android.material.p225d.ExpandableWidget;
import java.util.List;

/* loaded from: classes2.dex */
public abstract class ExpandableBehavior extends CoordinatorLayout.Behavior<View> {

    /* renamed from: a */
    private static final int f24829a = 0;

    /* renamed from: b */
    private static final int f24830b = 1;

    /* renamed from: c */
    private static final int f24831c = 2;

    /* renamed from: d */
    private int f24832d = 0;

    /* renamed from: a */
    protected abstract boolean mo16894a(View view, View view2, boolean z, boolean z2);

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    /* renamed from: a */
    public abstract boolean mo6087a(CoordinatorLayout coordinatorLayout, View view, View view2);

    public ExpandableBehavior() {
    }

    public ExpandableBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    @CallSuper
    /* renamed from: a */
    public boolean mo6088a(CoordinatorLayout coordinatorLayout, final View view, int i) {
        final ExpandableWidget e;
        if (ViewCompat.m39035ag(view) || (e = m16919e(coordinatorLayout, view)) == null || !m16920a(e.mo17541a())) {
            return false;
        }
        this.f24832d = e.mo17541a() ? 1 : 2;
        final int i2 = this.f24832d;
        view.getViewTreeObserver().addOnPreDrawListener(new ViewTreeObserver.OnPreDrawListener() { // from class: com.google.android.material.transformation.ExpandableBehavior.1
            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public boolean onPreDraw() {
                view.getViewTreeObserver().removeOnPreDrawListener(this);
                if (ExpandableBehavior.this.f24832d == i2) {
                    ExpandableBehavior expandableBehavior = ExpandableBehavior.this;
                    ExpandableWidget bVar = e;
                    expandableBehavior.mo16894a((View) bVar, view, bVar.mo17541a(), false);
                }
                return false;
            }
        });
        return false;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    @CallSuper
    /* renamed from: b */
    public boolean mo6079b(CoordinatorLayout coordinatorLayout, View view, View view2) {
        ExpandableWidget bVar = (ExpandableWidget) view2;
        if (!m16920a(bVar.mo17541a())) {
            return false;
        }
        this.f24832d = bVar.mo17541a() ? 1 : 2;
        return mo16894a((View) bVar, view, bVar.mo17541a(), true);
    }

    @Nullable
    /* renamed from: e */
    protected ExpandableWidget m16919e(CoordinatorLayout coordinatorLayout, View view) {
        List<View> c = coordinatorLayout.m40410c(view);
        int size = c.size();
        for (int i = 0; i < size; i++) {
            View view2 = c.get(i);
            if (mo6087a(coordinatorLayout, view, view2)) {
                return (ExpandableWidget) view2;
            }
        }
        return null;
    }

    /* renamed from: a */
    private boolean m16920a(boolean z) {
        if (!z) {
            return this.f24832d == 1;
        }
        int i = this.f24832d;
        return i == 0 || i == 2;
    }

    /* renamed from: a */
    public static <T extends ExpandableBehavior> T m16922a(View view, Class<T> cls) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams instanceof CoordinatorLayout.C0437c) {
            CoordinatorLayout.Behavior b = ((CoordinatorLayout.C0437c) layoutParams).m40373b();
            if (b instanceof ExpandableBehavior) {
                return cls.cast(b);
            }
            throw new IllegalArgumentException("The view is not associated with ExpandableBehavior");
        }
        throw new IllegalArgumentException("The view is not a child of CoordinatorLayout");
    }
}
