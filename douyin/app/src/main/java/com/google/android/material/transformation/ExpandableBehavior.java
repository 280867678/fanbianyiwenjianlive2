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
import com.google.android.material.d.b;
import java.util.List;

/* loaded from: classes.dex */
public abstract class ExpandableBehavior extends CoordinatorLayout.Behavior<View> {

    /* renamed from: b  reason: collision with root package name */
    private static final int f6970b = 0;

    /* renamed from: c  reason: collision with root package name */
    private static final int f6971c = 1;

    /* renamed from: d  reason: collision with root package name */
    private static final int f6972d = 2;

    /* renamed from: a  reason: collision with root package name */
    private int f6973a = 0;

    /* loaded from: classes.dex */
    class a implements ViewTreeObserver.OnPreDrawListener {
        final /* synthetic */ View o0;
        final /* synthetic */ int p0;
        final /* synthetic */ b q0;

        a(View view, int i, b bVar) {
            this.o0 = view;
            this.p0 = i;
            this.q0 = bVar;
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            this.o0.getViewTreeObserver().removeOnPreDrawListener(this);
            if (ExpandableBehavior.this.f6973a == this.p0) {
                ExpandableBehavior expandableBehavior = ExpandableBehavior.this;
                b bVar = this.q0;
                expandableBehavior.a((View) bVar, this.o0, bVar.a(), false);
            }
            return false;
        }
    }

    public ExpandableBehavior() {
    }

    protected abstract boolean a(View view, View view2, boolean z, boolean z2);

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public abstract boolean a(CoordinatorLayout coordinatorLayout, View view, View view2);

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    @CallSuper
    public boolean b(CoordinatorLayout coordinatorLayout, View view, View view2) {
        b bVar = (b) view2;
        if (!a(bVar.a())) {
            return false;
        }
        this.f6973a = bVar.a() ? 1 : 2;
        return a((View) bVar, view, bVar.a(), true);
    }

    @Nullable
    protected b e(CoordinatorLayout coordinatorLayout, View view) {
        List<View> b2 = coordinatorLayout.b(view);
        int size = b2.size();
        for (int i = 0; i < size; i++) {
            View view2 = b2.get(i);
            if (a(coordinatorLayout, view, view2)) {
                return (b) view2;
            }
        }
        return null;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    @CallSuper
    public boolean a(CoordinatorLayout coordinatorLayout, View view, int i) {
        b e;
        if (ViewCompat.q0(view) || (e = e(coordinatorLayout, view)) == null || !a(e.a())) {
            return false;
        }
        this.f6973a = e.a() ? 1 : 2;
        view.getViewTreeObserver().addOnPreDrawListener(new a(view, this.f6973a, e));
        return false;
    }

    public ExpandableBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    private boolean a(boolean z) {
        if (!z) {
            return this.f6973a == 1;
        }
        int i = this.f6973a;
        return i == 0 || i == 2;
    }

    public static <T extends ExpandableBehavior> T a(View view, Class<T> cls) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams instanceof CoordinatorLayout.d) {
            CoordinatorLayout.Behavior d2 = ((CoordinatorLayout.d) layoutParams).d();
            if (d2 instanceof ExpandableBehavior) {
                return cls.cast(d2);
            }
            throw new IllegalArgumentException("The view is not associated with ExpandableBehavior");
        }
        throw new IllegalArgumentException("The view is not a child of CoordinatorLayout");
    }
}
