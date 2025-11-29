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
import com.google.android.material.p205d.ExpandableWidget;
import java.util.List;

/* loaded from: classes.dex */
public abstract class ExpandableBehavior extends CoordinatorLayout.Behavior<View> {

    /* renamed from: a */
    private static final int f22803a = 0;

    /* renamed from: b */
    private static final int f22804b = 1;

    /* renamed from: c */
    private static final int f22805c = 2;

    /* renamed from: d */
    private int f22806d = 0;

    /* renamed from: a */
    protected abstract boolean mo14309a(View view, View view2, boolean z, boolean z2);

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    /* renamed from: a */
    public abstract boolean mo6158a(CoordinatorLayout coordinatorLayout, View view, View view2);

    public ExpandableBehavior() {
    }

    public ExpandableBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    @CallSuper
    /* renamed from: a */
    public boolean mo6159a(CoordinatorLayout coordinatorLayout, final View view, int i) {
        final ExpandableWidget e;
        if (ViewCompat.m35274ae(view) || (e = m14334e(coordinatorLayout, view)) == null || !m14335a(e.mo14956a())) {
            return false;
        }
        this.f22806d = e.mo14956a() ? 1 : 2;
        final int i2 = this.f22806d;
        view.getViewTreeObserver().addOnPreDrawListener(new ViewTreeObserver.OnPreDrawListener() { // from class: com.google.android.material.transformation.ExpandableBehavior.1
            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public boolean onPreDraw() {
                view.getViewTreeObserver().removeOnPreDrawListener(this);
                if (ExpandableBehavior.this.f22806d == i2) {
                    ExpandableBehavior expandableBehavior = ExpandableBehavior.this;
                    ExpandableWidget bVar = e;
                    expandableBehavior.mo14309a((View) bVar, view, bVar.mo14956a(), false);
                }
                return false;
            }
        });
        return false;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    @CallSuper
    /* renamed from: b */
    public boolean mo6150b(CoordinatorLayout coordinatorLayout, View view, View view2) {
        ExpandableWidget bVar = (ExpandableWidget) view2;
        if (!m14335a(bVar.mo14956a())) {
            return false;
        }
        this.f22806d = bVar.mo14956a() ? 1 : 2;
        return mo14309a((View) bVar, view, bVar.mo14956a(), true);
    }

    @Nullable
    /* renamed from: e */
    protected ExpandableWidget m14334e(CoordinatorLayout coordinatorLayout, View view) {
        List<View> c = coordinatorLayout.m36575c(view);
        int size = c.size();
        for (int i = 0; i < size; i++) {
            View view2 = c.get(i);
            if (mo6158a(coordinatorLayout, view, view2)) {
                return (ExpandableWidget) view2;
            }
        }
        return null;
    }

    /* renamed from: a */
    private boolean m14335a(boolean z) {
        if (!z) {
            return this.f22806d == 1;
        }
        int i = this.f22806d;
        return i == 0 || i == 2;
    }

    /* renamed from: a */
    public static <T extends ExpandableBehavior> T m14337a(View view, Class<T> cls) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams instanceof CoordinatorLayout.C0324c) {
            CoordinatorLayout.Behavior b = ((CoordinatorLayout.C0324c) layoutParams).m36538b();
            if (b instanceof ExpandableBehavior) {
                return cls.cast(b);
            }
            throw new IllegalArgumentException("The view is not associated with ExpandableBehavior");
        }
        throw new IllegalArgumentException("The view is not a child of CoordinatorLayout");
    }
}
