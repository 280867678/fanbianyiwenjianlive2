package com.google.android.material.transformation;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import tencent.p280i8.ExpandableWidget;
import tencent.p458o0.ViewCompat;

@Deprecated
/* loaded from: classes.dex */
public abstract class ExpandableBehavior extends CoordinatorLayout.AbstractC0108c<View> {

    /* renamed from: a */
    public int f2597a = 0;

    /* renamed from: com.google.android.material.transformation.ExpandableBehavior$a */
    /* loaded from: classes.dex */
    public class ViewTreeObserver$OnPreDrawListenerC0450a implements ViewTreeObserver.OnPreDrawListener {

        /* renamed from: a */
        public final /* synthetic */ View f2598a;

        /* renamed from: b */
        public final /* synthetic */ int f2599b;

        /* renamed from: c */
        public final /* synthetic */ ExpandableWidget f2600c;

        public ViewTreeObserver$OnPreDrawListenerC0450a(View view, int i, ExpandableWidget aVar) {
            this.f2598a = view;
            this.f2599b = i;
            this.f2600c = aVar;
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            this.f2598a.getViewTreeObserver().removeOnPreDrawListener(this);
            ExpandableBehavior expandableBehavior = ExpandableBehavior.this;
            if (expandableBehavior.f2597a == this.f2599b) {
                ExpandableWidget aVar = this.f2600c;
                expandableBehavior.mo11636C((View) aVar, this.f2598a, aVar.mo8128a(), false);
            }
            return false;
        }
    }

    public ExpandableBehavior() {
    }

    /* renamed from: B */
    public final boolean m11652B(boolean z) {
        if (!z) {
            return this.f2597a == 1;
        }
        int i = this.f2597a;
        return i == 0 || i == 2;
    }

    /* renamed from: C */
    public abstract boolean mo11636C(View view, View view2, boolean z, boolean z2);

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0108c
    /* renamed from: g */
    public boolean mo11651g(CoordinatorLayout coordinatorLayout, View view, View view2) {
        ExpandableWidget aVar = (ExpandableWidget) view2;
        if (!m11652B(aVar.mo8128a())) {
            return false;
        }
        this.f2597a = aVar.mo8128a() ? 1 : 2;
        return mo11636C((View) aVar, view, aVar.mo8128a(), true);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0108c
    /* renamed from: k */
    public boolean mo1832k(CoordinatorLayout coordinatorLayout, View view, int i) {
        ExpandableWidget aVar;
        AtomicInteger atomicInteger = ViewCompat.f15283a;
        if (!view.isLaidOut()) {
            List<View> l = coordinatorLayout.m12351l(view);
            int size = l.size();
            int i2 = 0;
            while (true) {
                if (i2 >= size) {
                    aVar = null;
                    break;
                }
                View view2 = l.get(i2);
                if (mo11637d(coordinatorLayout, view, view2)) {
                    aVar = (ExpandableWidget) view2;
                    break;
                }
                i2++;
            }
            if (aVar != null && m11652B(aVar.mo8128a())) {
                int i3 = aVar.mo8128a() ? 1 : 2;
                this.f2597a = i3;
                view.getViewTreeObserver().addOnPreDrawListener(new ViewTreeObserver$OnPreDrawListenerC0450a(view, i3, aVar));
            }
        }
        return false;
    }

    public ExpandableBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
