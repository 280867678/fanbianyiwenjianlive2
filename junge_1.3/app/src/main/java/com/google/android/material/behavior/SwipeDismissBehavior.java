package com.google.android.material.behavior;

import a.h.j.m;
import a.h.j.w.b;
import a.j.b.e;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public class SwipeDismissBehavior<V extends View> extends CoordinatorLayout.c<V> {

    /* renamed from: a  reason: collision with root package name */
    public e f2705a;

    /* renamed from: b  reason: collision with root package name */
    public boolean f2706b;

    /* renamed from: c  reason: collision with root package name */
    public int f2707c = 2;

    /* renamed from: d  reason: collision with root package name */
    public float f2708d = 0.5f;

    /* renamed from: e  reason: collision with root package name */
    public float f2709e = 0.0f;

    /* renamed from: f  reason: collision with root package name */
    public float f2710f = 0.5f;

    /* renamed from: g  reason: collision with root package name */
    public final e.c f2711g = new a();

    /* loaded from: classes.dex */
    public class a extends e.c {

        /* renamed from: a  reason: collision with root package name */
        public int f2712a;

        /* renamed from: b  reason: collision with root package name */
        public int f2713b = -1;

        public a() {
        }

        /* JADX WARN: Code restructure failed: missing block: B:10:0x001e, code lost:
            r5 = r2.f2712a;
            r3 = r3.getWidth() + r5;
         */
        /* JADX WARN: Code restructure failed: missing block: B:12:0x0028, code lost:
            if (r5 != false) goto L_0x001e;
         */
        /* JADX WARN: Code restructure failed: missing block: B:8:0x0012, code lost:
            if (r5 != false) goto L_0x0014;
         */
        /* JADX WARN: Code restructure failed: missing block: B:9:0x0014, code lost:
            r5 = r2.f2712a - r3.getWidth();
            r3 = r2.f2712a;
         */
        @Override // a.j.b.e.c
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public int a(android.view.View r3, int r4, int r5) {
            /*
                r2 = this;
                java.util.WeakHashMap<android.view.View, java.lang.String> r5 = a.h.j.m.f910a
                int r5 = r3.getLayoutDirection()
                r0 = 1
                if (r5 != r0) goto L_0x000b
                r5 = 1
                goto L_0x000c
            L_0x000b:
                r5 = 0
            L_0x000c:
                com.google.android.material.behavior.SwipeDismissBehavior r1 = com.google.android.material.behavior.SwipeDismissBehavior.this
                int r1 = r1.f2707c
                if (r1 != 0) goto L_0x0026
                if (r5 == 0) goto L_0x001e
            L_0x0014:
                int r5 = r2.f2712a
                int r3 = r3.getWidth()
                int r5 = r5 - r3
                int r3 = r2.f2712a
                goto L_0x0039
            L_0x001e:
                int r5 = r2.f2712a
                int r3 = r3.getWidth()
                int r3 = r3 + r5
                goto L_0x0039
            L_0x0026:
                if (r1 != r0) goto L_0x002b
                if (r5 == 0) goto L_0x0014
                goto L_0x001e
            L_0x002b:
                int r5 = r2.f2712a
                int r0 = r3.getWidth()
                int r5 = r5 - r0
                int r0 = r2.f2712a
                int r3 = r3.getWidth()
                int r3 = r3 + r0
            L_0x0039:
                int r4 = java.lang.Math.max(r5, r4)
                int r3 = java.lang.Math.min(r4, r3)
                return r3
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.behavior.SwipeDismissBehavior.a.a(android.view.View, int, int):int");
        }

        @Override // a.j.b.e.c
        public int b(View view, int i, int i2) {
            return view.getTop();
        }

        @Override // a.j.b.e.c
        public int c(View view) {
            return view.getWidth();
        }

        @Override // a.j.b.e.c
        public void h(View view, int i) {
            this.f2713b = i;
            this.f2712a = view.getLeft();
            ViewParent parent = view.getParent();
            if (parent != null) {
                parent.requestDisallowInterceptTouchEvent(true);
            }
        }

        @Override // a.j.b.e.c
        public void i(int i) {
            SwipeDismissBehavior.this.getClass();
        }

        @Override // a.j.b.e.c
        public void j(View view, int i, int i2, int i3, int i4) {
            float width = (view.getWidth() * SwipeDismissBehavior.this.f2709e) + this.f2712a;
            float width2 = (view.getWidth() * SwipeDismissBehavior.this.f2710f) + this.f2712a;
            float f2 = i;
            if (f2 <= width) {
                view.setAlpha(1.0f);
            } else if (f2 >= width2) {
                view.setAlpha(0.0f);
            } else {
                view.setAlpha(SwipeDismissBehavior.C(0.0f, 1.0f - ((f2 - width) / (width2 - width)), 1.0f));
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:25:0x005a, code lost:
            if (java.lang.Math.abs(r7.getLeft() - r6.f2712a) >= java.lang.Math.round(r7.getWidth() * r6.f2714c.f2708d)) goto L_0x002e;
         */
        @Override // a.j.b.e.c
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void k(android.view.View r7, float r8, float r9) {
            /*
                r6 = this;
                r9 = -1
                r6.f2713b = r9
                int r9 = r7.getWidth()
                r0 = 0
                r1 = 0
                r2 = 1
                int r3 = (r8 > r0 ? 1 : (r8 == r0 ? 0 : -1))
                if (r3 == 0) goto L_0x0040
                java.util.WeakHashMap<android.view.View, java.lang.String> r3 = a.h.j.m.f910a
                int r3 = r7.getLayoutDirection()
                if (r3 != r2) goto L_0x0018
                r3 = 1
                goto L_0x0019
            L_0x0018:
                r3 = 0
            L_0x0019:
                com.google.android.material.behavior.SwipeDismissBehavior r4 = com.google.android.material.behavior.SwipeDismissBehavior.this
                int r4 = r4.f2707c
                r5 = 2
                if (r4 != r5) goto L_0x0021
                goto L_0x002e
            L_0x0021:
                if (r4 != 0) goto L_0x0032
                if (r3 == 0) goto L_0x002a
                int r8 = (r8 > r0 ? 1 : (r8 == r0 ? 0 : -1))
                if (r8 >= 0) goto L_0x0030
                goto L_0x002e
            L_0x002a:
                int r8 = (r8 > r0 ? 1 : (r8 == r0 ? 0 : -1))
                if (r8 <= 0) goto L_0x0030
            L_0x002e:
                r8 = 1
                goto L_0x005d
            L_0x0030:
                r8 = 0
                goto L_0x005d
            L_0x0032:
                if (r4 != r2) goto L_0x0030
                if (r3 == 0) goto L_0x003b
                int r8 = (r8 > r0 ? 1 : (r8 == r0 ? 0 : -1))
                if (r8 <= 0) goto L_0x0030
                goto L_0x003f
            L_0x003b:
                int r8 = (r8 > r0 ? 1 : (r8 == r0 ? 0 : -1))
                if (r8 >= 0) goto L_0x0030
            L_0x003f:
                goto L_0x002e
            L_0x0040:
                int r8 = r7.getLeft()
                int r0 = r6.f2712a
                int r8 = r8 - r0
                int r0 = r7.getWidth()
                float r0 = (float) r0
                com.google.android.material.behavior.SwipeDismissBehavior r3 = com.google.android.material.behavior.SwipeDismissBehavior.this
                float r3 = r3.f2708d
                float r0 = r0 * r3
                int r0 = java.lang.Math.round(r0)
                int r8 = java.lang.Math.abs(r8)
                if (r8 < r0) goto L_0x0030
                goto L_0x002e
            L_0x005d:
                if (r8 == 0) goto L_0x006c
                int r8 = r7.getLeft()
                int r0 = r6.f2712a
                if (r8 >= r0) goto L_0x0069
                int r0 = r0 - r9
                goto L_0x006a
            L_0x0069:
                int r0 = r0 + r9
            L_0x006a:
                r1 = 1
                goto L_0x006e
            L_0x006c:
                int r0 = r6.f2712a
            L_0x006e:
                com.google.android.material.behavior.SwipeDismissBehavior r8 = com.google.android.material.behavior.SwipeDismissBehavior.this
                a.j.b.e r8 = r8.f2705a
                int r9 = r7.getTop()
                boolean r8 = r8.v(r0, r9)
                if (r8 == 0) goto L_0x0089
                com.google.android.material.behavior.SwipeDismissBehavior$b r8 = new com.google.android.material.behavior.SwipeDismissBehavior$b
                com.google.android.material.behavior.SwipeDismissBehavior r9 = com.google.android.material.behavior.SwipeDismissBehavior.this
                r8.<init>(r7, r1)
                java.util.WeakHashMap<android.view.View, java.lang.String> r9 = a.h.j.m.f910a
                r7.postOnAnimation(r8)
                goto L_0x0090
            L_0x0089:
                if (r1 == 0) goto L_0x0090
                com.google.android.material.behavior.SwipeDismissBehavior r7 = com.google.android.material.behavior.SwipeDismissBehavior.this
                r7.getClass()
            L_0x0090:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.behavior.SwipeDismissBehavior.a.k(android.view.View, float, float):void");
        }

        @Override // a.j.b.e.c
        public boolean l(View view, int i) {
            int i2 = this.f2713b;
            return (i2 == -1 || i2 == i) && SwipeDismissBehavior.this.B(view);
        }
    }

    /* loaded from: classes.dex */
    public class b implements Runnable {

        /* renamed from: b  reason: collision with root package name */
        public final View f2715b;

        /* renamed from: c  reason: collision with root package name */
        public final boolean f2716c;

        public b(View view, boolean z) {
            this.f2715b = view;
            this.f2716c = z;
        }

        @Override // java.lang.Runnable
        public void run() {
            e eVar = SwipeDismissBehavior.this.f2705a;
            if (eVar != null && eVar.i(true)) {
                View view = this.f2715b;
                WeakHashMap<View, String> weakHashMap = m.f910a;
                view.postOnAnimation(this);
            } else if (this.f2716c) {
                SwipeDismissBehavior.this.getClass();
            }
        }
    }

    public static float C(float f2, float f3, float f4) {
        return Math.min(Math.max(f2, f3), f4);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean A(CoordinatorLayout coordinatorLayout, V v, MotionEvent motionEvent) {
        e eVar = this.f2705a;
        if (eVar == null) {
            return false;
        }
        eVar.p(motionEvent);
        return true;
    }

    public boolean B(View view) {
        return true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean j(CoordinatorLayout coordinatorLayout, V v, MotionEvent motionEvent) {
        boolean z = this.f2706b;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            z = coordinatorLayout.p(v, (int) motionEvent.getX(), (int) motionEvent.getY());
            this.f2706b = z;
        } else if (actionMasked == 1 || actionMasked == 3) {
            this.f2706b = false;
        }
        if (!z) {
            return false;
        }
        if (this.f2705a == null) {
            this.f2705a = new e(coordinatorLayout.getContext(), coordinatorLayout, this.f2711g);
        }
        return this.f2705a.w(motionEvent);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean k(CoordinatorLayout coordinatorLayout, V v, int i) {
        WeakHashMap<View, String> weakHashMap = m.f910a;
        if (v.getImportantForAccessibility() != 0) {
            return false;
        }
        m.z(v, 1);
        m.r(v, 1048576);
        if (!B(v)) {
            return false;
        }
        m.t(v, b.a.l, null, new b.b.a.a.f.a(this));
        return false;
    }
}
