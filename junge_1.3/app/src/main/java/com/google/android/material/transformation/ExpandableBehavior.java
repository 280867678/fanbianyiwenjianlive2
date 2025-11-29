package com.google.android.material.transformation;

import a.h.j.m;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import java.util.List;

@Deprecated
/* loaded from: classes.dex */
public abstract class ExpandableBehavior extends CoordinatorLayout.c<View> {

    /* renamed from: a  reason: collision with root package name */
    public int f2842a = 0;

    /* loaded from: classes.dex */
    public class a implements ViewTreeObserver.OnPreDrawListener {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ View f2843b;

        /* renamed from: c  reason: collision with root package name */
        public final /* synthetic */ int f2844c;

        /* renamed from: d  reason: collision with root package name */
        public final /* synthetic */ b.b.a.a.p.a f2845d;

        public a(View view, int i, b.b.a.a.p.a aVar) {
            this.f2843b = view;
            this.f2844c = i;
            this.f2845d = aVar;
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            this.f2843b.getViewTreeObserver().removeOnPreDrawListener(this);
            ExpandableBehavior expandableBehavior = ExpandableBehavior.this;
            if (expandableBehavior.f2842a == this.f2844c) {
                b.b.a.a.p.a aVar = this.f2845d;
                expandableBehavior.C((View) aVar, this.f2843b, aVar.a(), false);
            }
            return false;
        }
    }

    public ExpandableBehavior() {
    }

    public ExpandableBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public final boolean B(boolean z) {
        if (!z) {
            return this.f2842a == 1;
        }
        int i = this.f2842a;
        return i == 0 || i == 2;
    }

    public abstract boolean C(View view, View view2, boolean z, boolean z2);

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean g(CoordinatorLayout coordinatorLayout, View view, View view2) {
        b.b.a.a.p.a aVar = (b.b.a.a.p.a) view2;
        if (!B(aVar.a())) {
            return false;
        }
        this.f2842a = aVar.a() ? 1 : 2;
        return C((View) aVar, view, aVar.a(), true);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean k(CoordinatorLayout coordinatorLayout, View view, int i) {
        b.b.a.a.p.a aVar;
        if (!m.m(view)) {
            List<View> d2 = coordinatorLayout.d(view);
            int size = d2.size();
            int i2 = 0;
            while (true) {
                if (i2 >= size) {
                    aVar = null;
                    break;
                }
                View view2 = d2.get(i2);
                if (d(coordinatorLayout, view, view2)) {
                    aVar = (b.b.a.a.p.a) view2;
                    break;
                }
                i2++;
            }
            if (aVar != null && B(aVar.a())) {
                int i3 = aVar.a() ? 1 : 2;
                this.f2842a = i3;
                view.getViewTreeObserver().addOnPreDrawListener(new a(view, i3, aVar));
            }
        }
        return false;
    }
}
