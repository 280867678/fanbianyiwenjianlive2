package com.google.android.material.behavior;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import tencent.p458o0.ViewCompat;
import tencent.p489p0.AccessibilityNodeInfoCompat;
import tencent.p644u0.C5549e;

/* loaded from: classes.dex */
public class SwipeDismissBehavior<V extends View> extends CoordinatorLayout.AbstractC0108c<V> {

    /* renamed from: a */
    public C5549e f2003a;

    /* renamed from: b */
    public boolean f2004b;

    /* renamed from: c */
    public int f2005c = 2;

    /* renamed from: d */
    public float f2006d = 0.5f;

    /* renamed from: e */
    public float f2007e = 0.0f;

    /* renamed from: f */
    public float f2008f = 0.5f;

    /* renamed from: g */
    public final C5549e.AbstractC5552c f2009g = new C0348a();

    /* renamed from: com.google.android.material.behavior.SwipeDismissBehavior$a */
    /* loaded from: classes.dex */
    public class C0348a extends C5549e.AbstractC5552c {

        /* renamed from: a */
        public int f2010a;

        /* renamed from: b */
        public int f2011b = -1;

        public C0348a() {
        }

        @Override // tencent.p644u0.C5549e.AbstractC5552c
        /* renamed from: a */
        public int mo3167a(View view, int i, int i2) {
            int i3;
            int i4;
            int width;
            AtomicInteger atomicInteger = ViewCompat.f15283a;
            boolean z = view.getLayoutDirection() == 1;
            int i5 = SwipeDismissBehavior.this.f2005c;
            if (i5 == 0) {
                if (z) {
                    i3 = this.f2010a - view.getWidth();
                    i4 = this.f2010a;
                } else {
                    i3 = this.f2010a;
                    width = view.getWidth();
                    i4 = width + i3;
                }
            } else if (i5 != 1) {
                i3 = this.f2010a - view.getWidth();
                i4 = view.getWidth() + this.f2010a;
            } else if (z) {
                i3 = this.f2010a;
                width = view.getWidth();
                i4 = width + i3;
            } else {
                i3 = this.f2010a - view.getWidth();
                i4 = this.f2010a;
            }
            return Math.min(Math.max(i3, i), i4);
        }

        @Override // tencent.p644u0.C5549e.AbstractC5552c
        /* renamed from: b */
        public int mo3166b(View view, int i, int i2) {
            return view.getTop();
        }

        @Override // tencent.p644u0.C5549e.AbstractC5552c
        /* renamed from: c */
        public int mo3165c(View view) {
            return view.getWidth();
        }

        @Override // tencent.p644u0.C5549e.AbstractC5552c
        /* renamed from: h */
        public void mo3160h(View view, int i) {
            this.f2011b = i;
            this.f2010a = view.getLeft();
            ViewParent parent = view.getParent();
            if (parent != null) {
                parent.requestDisallowInterceptTouchEvent(true);
            }
        }

        @Override // tencent.p644u0.C5549e.AbstractC5552c
        /* renamed from: i */
        public void mo3159i(int i) {
            Objects.requireNonNull(SwipeDismissBehavior.this);
        }

        @Override // tencent.p644u0.C5549e.AbstractC5552c
        /* renamed from: j */
        public void mo3158j(View view, int i, int i2, int i3, int i4) {
            float width = (view.getWidth() * SwipeDismissBehavior.this.f2007e) + this.f2010a;
            float width2 = (view.getWidth() * SwipeDismissBehavior.this.f2008f) + this.f2010a;
            float f = i;
            if (f <= width) {
                view.setAlpha(1.0f);
            } else if (f >= width2) {
                view.setAlpha(0.0f);
            } else {
                view.setAlpha(SwipeDismissBehavior.m11867C(0.0f, 1.0f - ((f - width) / (width2 - width)), 1.0f));
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:23:0x0055, code lost:
            if (java.lang.Math.abs(r8.getLeft() - r7.f2010a) >= java.lang.Math.round(r8.getWidth() * r7.this$0.f2006d)) goto L15;
         */
        @Override // tencent.p644u0.C5549e.AbstractC5552c
        /* renamed from: k */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void mo3157k(android.view.View r8, float r9, float r10) {
            /*
                r7 = this;
                r10 = -1
                r7.f2011b = r10
                int r10 = r8.getWidth()
                r0 = 0
                int r1 = (r9 > r0 ? 1 : (r9 == r0 ? 0 : -1))
                r2 = 1
                r3 = 0
                if (r1 == 0) goto L3c
                java.util.concurrent.atomic.AtomicInteger r4 = tencent.p458o0.ViewCompat.f15283a
                int r4 = r8.getLayoutDirection()
                if (r4 != r2) goto L18
                r4 = r2
                goto L19
            L18:
                r4 = r3
            L19:
                com.google.android.material.behavior.SwipeDismissBehavior r5 = com.google.android.material.behavior.SwipeDismissBehavior.this
                int r5 = r5.f2005c
                r6 = 2
                if (r5 != r6) goto L21
                goto L2c
            L21:
                if (r5 != 0) goto L30
                if (r4 == 0) goto L2a
                int r9 = (r9 > r0 ? 1 : (r9 == r0 ? 0 : -1))
                if (r9 >= 0) goto L2e
                goto L2c
            L2a:
                if (r1 <= 0) goto L2e
            L2c:
                r9 = r2
                goto L58
            L2e:
                r9 = r3
                goto L58
            L30:
                if (r5 != r2) goto L2e
                if (r4 == 0) goto L37
                if (r1 <= 0) goto L2e
                goto L3b
            L37:
                int r9 = (r9 > r0 ? 1 : (r9 == r0 ? 0 : -1))
                if (r9 >= 0) goto L2e
            L3b:
                goto L2c
            L3c:
                int r9 = r8.getLeft()
                int r0 = r7.f2010a
                int r9 = r9 - r0
                int r0 = r8.getWidth()
                float r0 = (float) r0
                com.google.android.material.behavior.SwipeDismissBehavior r1 = com.google.android.material.behavior.SwipeDismissBehavior.this
                float r1 = r1.f2006d
                float r0 = r0 * r1
                int r0 = java.lang.Math.round(r0)
                int r9 = java.lang.Math.abs(r9)
                if (r9 < r0) goto L2e
                goto L2c
            L58:
                if (r9 == 0) goto L66
                int r9 = r8.getLeft()
                int r0 = r7.f2010a
                if (r9 >= r0) goto L64
                int r0 = r0 - r10
                goto L69
            L64:
                int r0 = r0 + r10
                goto L69
            L66:
                int r0 = r7.f2010a
                r2 = r3
            L69:
                com.google.android.material.behavior.SwipeDismissBehavior r9 = com.google.android.material.behavior.SwipeDismissBehavior.this
                tencent.u0.e r9 = r9.f2003a
                int r10 = r8.getTop()
                boolean r9 = r9.m3170x(r0, r10)
                if (r9 == 0) goto L84
                com.google.android.material.behavior.SwipeDismissBehavior$b r9 = new com.google.android.material.behavior.SwipeDismissBehavior$b
                com.google.android.material.behavior.SwipeDismissBehavior r10 = com.google.android.material.behavior.SwipeDismissBehavior.this
                r9.<init>(r8, r2)
                java.util.concurrent.atomic.AtomicInteger r10 = tencent.p458o0.ViewCompat.f15283a
                r8.postOnAnimation(r9)
                goto L8b
            L84:
                if (r2 == 0) goto L8b
                com.google.android.material.behavior.SwipeDismissBehavior r8 = com.google.android.material.behavior.SwipeDismissBehavior.this
                java.util.Objects.requireNonNull(r8)
            L8b:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.behavior.SwipeDismissBehavior.C0348a.mo3157k(android.view.View, float, float):void");
        }

        @Override // tencent.p644u0.C5549e.AbstractC5552c
        /* renamed from: l */
        public boolean mo3156l(View view, int i) {
            int i2 = this.f2011b;
            return (i2 == -1 || i2 == i) && SwipeDismissBehavior.this.mo11732B(view);
        }
    }

    /* renamed from: com.google.android.material.behavior.SwipeDismissBehavior$b */
    /* loaded from: classes.dex */
    public class RunnableC0349b implements Runnable {

        /* renamed from: a */
        public final View f2012a;

        /* renamed from: b */
        public final boolean f2013b;

        public RunnableC0349b(View view, boolean z) {
            this.f2012a = view;
            this.f2013b = z;
        }

        @Override // java.lang.Runnable
        public void run() {
            C5549e eVar = SwipeDismissBehavior.this.f2003a;
            if (eVar != null && eVar.m3184j(true)) {
                View view = this.f2012a;
                AtomicInteger atomicInteger = ViewCompat.f15283a;
                view.postOnAnimation(this);
            } else if (this.f2013b) {
                Objects.requireNonNull(SwipeDismissBehavior.this);
            }
        }
    }

    /* renamed from: C */
    public static float m11867C(float f, float f2, float f3) {
        return Math.min(Math.max(f, f2), f3);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0108c
    /* renamed from: A */
    public boolean mo1842A(CoordinatorLayout coordinatorLayout, V v, MotionEvent motionEvent) {
        C5549e eVar = this.f2003a;
        if (eVar == null) {
            return false;
        }
        eVar.m3176r(motionEvent);
        return true;
    }

    /* renamed from: B */
    public boolean mo11732B(View view) {
        return true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0108c
    /* renamed from: j */
    public boolean mo1837j(CoordinatorLayout coordinatorLayout, V v, MotionEvent motionEvent) {
        boolean z = this.f2004b;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            z = coordinatorLayout.m12345u(v, (int) motionEvent.getX(), (int) motionEvent.getY());
            this.f2004b = z;
        } else if (actionMasked == 1 || actionMasked == 3) {
            this.f2004b = false;
        }
        if (!z) {
            return false;
        }
        if (this.f2003a == null) {
            this.f2003a = new C5549e(coordinatorLayout.getContext(), coordinatorLayout, this.f2009g);
        }
        return this.f2003a.m3169y(motionEvent);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0108c
    /* renamed from: k */
    public boolean mo1832k(CoordinatorLayout coordinatorLayout, V v, int i) {
        AtomicInteger atomicInteger = ViewCompat.f15283a;
        if (v.getImportantForAccessibility() == 0) {
            v.setImportantForAccessibility(1);
            ViewCompat.m6525n(1048576, v);
            ViewCompat.m6529j(v, 0);
            if (mo11732B(v)) {
                ViewCompat.m6524o(v, AccessibilityNodeInfoCompat.C4257a.f16864l, null, new tencent.p775y7.SwipeDismissBehavior(this));
            }
        }
        return false;
    }
}
