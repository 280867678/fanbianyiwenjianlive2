package com.google.android.material.behavior;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.p385uc.crashsdk.export.LogType;
import p006b.p028g.p038l.C1158w;
import p006b.p028g.p038l.p039f0.AbstractC1133f;
import p006b.p028g.p038l.p039f0.C1124c;
import p006b.p042i.p044b.C1190c;

/* loaded from: classes.dex */
public class SwipeDismissBehavior<V extends View> extends CoordinatorLayout.AbstractC0422c<V> {

    /* renamed from: a */
    C1190c f18242a;

    /* renamed from: b */
    AbstractC4752c f18243b;

    /* renamed from: c */
    private boolean f18244c;

    /* renamed from: e */
    private boolean f18246e;

    /* renamed from: d */
    private float f18245d = 0.0f;

    /* renamed from: f */
    int f18247f = 2;

    /* renamed from: g */
    float f18248g = 0.5f;

    /* renamed from: h */
    float f18249h = 0.0f;

    /* renamed from: i */
    float f18250i = 0.5f;

    /* renamed from: j */
    private final C1190c.AbstractC1193c f18251j = new C4750a();

    /* renamed from: com.google.android.material.behavior.SwipeDismissBehavior$a */
    /* loaded from: classes.dex */
    class C4750a extends C1190c.AbstractC1193c {

        /* renamed from: a */
        private int f18252a;

        /* renamed from: b */
        private int f18253b = -1;

        C4750a() {
        }

        /* renamed from: n */
        private boolean m11302n(View view, float f) {
            int i = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
            if (i == 0) {
                return Math.abs(view.getLeft() - this.f18252a) >= Math.round(((float) view.getWidth()) * SwipeDismissBehavior.this.f18248g);
            }
            boolean z = C1158w.m22644B(view) == 1;
            int i2 = SwipeDismissBehavior.this.f18247f;
            if (i2 == 2) {
                return true;
            }
            if (i2 == 0) {
                if (z) {
                    if (f >= 0.0f) {
                        return false;
                    }
                } else if (i <= 0) {
                    return false;
                }
                return true;
            } else if (i2 != 1) {
                return false;
            } else {
                if (z) {
                    if (i <= 0) {
                        return false;
                    }
                } else if (f >= 0.0f) {
                    return false;
                }
                return true;
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:11:0x001c, code lost:
            r5 = r2.f18252a;
            r3 = r3.getWidth() + r5;
         */
        /* JADX WARN: Code restructure failed: missing block: B:13:0x0026, code lost:
            if (r5 != false) goto L11;
         */
        /* JADX WARN: Code restructure failed: missing block: B:6:0x0010, code lost:
            if (r5 != false) goto L7;
         */
        /* JADX WARN: Code restructure failed: missing block: B:7:0x0012, code lost:
            r5 = r2.f18252a - r3.getWidth();
            r3 = r2.f18252a;
         */
        @Override // p006b.p042i.p044b.C1190c.AbstractC1193c
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public int mo11118a(View view, int i, int i2) {
            int width;
            int width2;
            boolean z = C1158w.m22644B(view) == 1;
            int i3 = SwipeDismissBehavior.this.f18247f;
            if (i3 != 0) {
                if (i3 != 1) {
                    width = this.f18252a - view.getWidth();
                    width2 = view.getWidth() + this.f18252a;
                }
            }
            return SwipeDismissBehavior.m11312G(width, i, width2);
        }

        @Override // p006b.p042i.p044b.C1190c.AbstractC1193c
        /* renamed from: b */
        public int mo11117b(View view, int i, int i2) {
            return view.getTop();
        }

        @Override // p006b.p042i.p044b.C1190c.AbstractC1193c
        /* renamed from: d */
        public int mo11304d(View view) {
            return view.getWidth();
        }

        @Override // p006b.p042i.p044b.C1190c.AbstractC1193c
        /* renamed from: i */
        public void mo11303i(View view, int i) {
            this.f18253b = i;
            this.f18252a = view.getLeft();
            ViewParent parent = view.getParent();
            if (parent != null) {
                parent.requestDisallowInterceptTouchEvent(true);
            }
        }

        @Override // p006b.p042i.p044b.C1190c.AbstractC1193c
        /* renamed from: j */
        public void mo11115j(int i) {
            AbstractC4752c abstractC4752c = SwipeDismissBehavior.this.f18243b;
            if (abstractC4752c != null) {
                abstractC4752c.mo9900b(i);
            }
        }

        @Override // p006b.p042i.p044b.C1190c.AbstractC1193c
        /* renamed from: k */
        public void mo11114k(View view, int i, int i2, int i3, int i4) {
            float width = this.f18252a + (view.getWidth() * SwipeDismissBehavior.this.f18249h);
            float width2 = this.f18252a + (view.getWidth() * SwipeDismissBehavior.this.f18250i);
            float f = i;
            if (f <= width) {
                view.setAlpha(1.0f);
            } else if (f >= width2) {
                view.setAlpha(0.0f);
            } else {
                view.setAlpha(SwipeDismissBehavior.m11313F(0.0f, 1.0f - SwipeDismissBehavior.m11310I(width, width2, f), 1.0f));
            }
        }

        @Override // p006b.p042i.p044b.C1190c.AbstractC1193c
        /* renamed from: l */
        public void mo11113l(View view, float f, float f2) {
            int i;
            boolean z;
            AbstractC4752c abstractC4752c;
            this.f18253b = -1;
            int width = view.getWidth();
            if (m11302n(view, f)) {
                int left = view.getLeft();
                int i2 = this.f18252a;
                i = left < i2 ? i2 - width : i2 + width;
                z = true;
            } else {
                i = this.f18252a;
                z = false;
            }
            if (SwipeDismissBehavior.this.f18242a.m22422N(i, view.getTop())) {
                C1158w.m22590f0(view, new RunnableC4753d(view, z));
            } else if (!z || (abstractC4752c = SwipeDismissBehavior.this.f18243b) == null) {
            } else {
                abstractC4752c.mo9901a(view);
            }
        }

        @Override // p006b.p042i.p044b.C1190c.AbstractC1193c
        /* renamed from: m */
        public boolean mo11112m(View view, int i) {
            int i2 = this.f18253b;
            return (i2 == -1 || i2 == i) && SwipeDismissBehavior.this.mo9908E(view);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.material.behavior.SwipeDismissBehavior$b */
    /* loaded from: classes.dex */
    public class C4751b implements AbstractC1133f {
        C4751b() {
        }

        @Override // p006b.p028g.p038l.p039f0.AbstractC1133f
        /* renamed from: a */
        public boolean mo11110a(View view, AbstractC1133f.AbstractC1134a abstractC1134a) {
            boolean z = false;
            if (SwipeDismissBehavior.this.mo9908E(view)) {
                boolean z2 = C1158w.m22644B(view) == 1;
                int i = SwipeDismissBehavior.this.f18247f;
                if ((i == 0 && z2) || (i == 1 && !z2)) {
                    z = true;
                }
                int width = view.getWidth();
                if (z) {
                    width = -width;
                }
                C1158w.m22604X(view, width);
                view.setAlpha(0.0f);
                AbstractC4752c abstractC4752c = SwipeDismissBehavior.this.f18243b;
                if (abstractC4752c != null) {
                    abstractC4752c.mo9901a(view);
                }
                return true;
            }
            return false;
        }
    }

    /* renamed from: com.google.android.material.behavior.SwipeDismissBehavior$c */
    /* loaded from: classes.dex */
    public interface AbstractC4752c {
        /* renamed from: a */
        void mo9901a(View view);

        /* renamed from: b */
        void mo9900b(int i);
    }

    /* renamed from: com.google.android.material.behavior.SwipeDismissBehavior$d */
    /* loaded from: classes.dex */
    private class RunnableC4753d implements Runnable {

        /* renamed from: a */
        private final View f18256a;

        /* renamed from: b */
        private final boolean f18257b;

        RunnableC4753d(View view, boolean z) {
            this.f18256a = view;
            this.f18257b = z;
        }

        @Override // java.lang.Runnable
        public void run() {
            AbstractC4752c abstractC4752c;
            C1190c c1190c = SwipeDismissBehavior.this.f18242a;
            if (c1190c != null && c1190c.m22405n(true)) {
                C1158w.m22590f0(this.f18256a, this);
            } else if (!this.f18257b || (abstractC4752c = SwipeDismissBehavior.this.f18243b) == null) {
            } else {
                abstractC4752c.mo9901a(this.f18256a);
            }
        }
    }

    /* renamed from: F */
    static float m11313F(float f, float f2, float f3) {
        return Math.min(Math.max(f, f2), f3);
    }

    /* renamed from: G */
    static int m11312G(int i, int i2, int i3) {
        return Math.min(Math.max(i, i2), i3);
    }

    /* renamed from: H */
    private void m11311H(ViewGroup viewGroup) {
        if (this.f18242a == null) {
            this.f18242a = this.f18246e ? C1190c.m22404o(viewGroup, this.f18245d, this.f18251j) : C1190c.m22403p(viewGroup, this.f18251j);
        }
    }

    /* renamed from: I */
    static float m11310I(float f, float f2, float f3) {
        return (f3 - f) / (f2 - f);
    }

    /* renamed from: N */
    private void m11305N(View view) {
        C1158w.m22586h0(view, LogType.ANR);
        if (mo9908E(view)) {
            C1158w.m22582j0(view, C1124c.C1125a.f5738u, null, new C4751b());
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0422c
    /* renamed from: D */
    public boolean mo9400D(CoordinatorLayout coordinatorLayout, V v, MotionEvent motionEvent) {
        C1190c c1190c = this.f18242a;
        if (c1190c != null) {
            c1190c.m22430F(motionEvent);
            return true;
        }
        return false;
    }

    /* renamed from: E */
    public boolean mo9908E(View view) {
        return true;
    }

    /* renamed from: J */
    public void m11309J(float f) {
        this.f18250i = m11313F(0.0f, f, 1.0f);
    }

    /* renamed from: K */
    public void m11308K(AbstractC4752c abstractC4752c) {
        this.f18243b = abstractC4752c;
    }

    /* renamed from: L */
    public void m11307L(float f) {
        this.f18249h = m11313F(0.0f, f, 1.0f);
    }

    /* renamed from: M */
    public void m11306M(int i) {
        this.f18247f = i;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0422c
    /* renamed from: k */
    public boolean mo9905k(CoordinatorLayout coordinatorLayout, V v, MotionEvent motionEvent) {
        boolean z = this.f18244c;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            z = coordinatorLayout.m25858F(v, (int) motionEvent.getX(), (int) motionEvent.getY());
            this.f18244c = z;
        } else if (actionMasked == 1 || actionMasked == 3) {
            this.f18244c = false;
        }
        if (z) {
            m11311H(coordinatorLayout);
            return this.f18242a.m22421O(motionEvent);
        }
        return false;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0422c
    /* renamed from: l */
    public boolean mo9424l(CoordinatorLayout coordinatorLayout, V v, int i) {
        boolean mo9424l = super.mo9424l(coordinatorLayout, v, i);
        if (C1158w.m22551z(v) == 0) {
            C1158w.m22552y0(v, 1);
            m11305N(v);
        }
        return mo9424l;
    }
}
