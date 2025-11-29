package com.google.android.material.behavior;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.p381uc.crashsdk.export.LogType;
import p006b.p028g.p038l.C1132w;
import p006b.p028g.p038l.p039f0.AbstractC1107f;
import p006b.p028g.p038l.p039f0.C1098c;
import p006b.p042i.p044b.C1164c;

/* loaded from: classes.dex */
public class SwipeDismissBehavior<V extends View> extends CoordinatorLayout.AbstractC0411c<V> {

    /* renamed from: a */
    C1164c f18056a;

    /* renamed from: b */
    AbstractC4657c f18057b;

    /* renamed from: c */
    private boolean f18058c;

    /* renamed from: e */
    private boolean f18060e;

    /* renamed from: d */
    private float f18059d = 0.0f;

    /* renamed from: f */
    int f18061f = 2;

    /* renamed from: g */
    float f18062g = 0.5f;

    /* renamed from: h */
    float f18063h = 0.0f;

    /* renamed from: i */
    float f18064i = 0.5f;

    /* renamed from: j */
    private final C1164c.AbstractC1167c f18065j = new C4655a();

    /* renamed from: com.google.android.material.behavior.SwipeDismissBehavior$a */
    /* loaded from: classes.dex */
    class C4655a extends C1164c.AbstractC1167c {

        /* renamed from: a */
        private int f18066a;

        /* renamed from: b */
        private int f18067b = -1;

        C4655a() {
        }

        /* renamed from: n */
        private boolean m20496n(View view, float f) {
            int i = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
            if (i == 0) {
                return Math.abs(view.getLeft() - this.f18066a) >= Math.round(((float) view.getWidth()) * SwipeDismissBehavior.this.f18062g);
            }
            boolean z = C1132w.m6249B(view) == 1;
            int i2 = SwipeDismissBehavior.this.f18061f;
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
            r5 = r2.f18066a;
            r3 = r3.getWidth() + r5;
         */
        /* JADX WARN: Code restructure failed: missing block: B:13:0x0026, code lost:
            if (r5 != false) goto L11;
         */
        /* JADX WARN: Code restructure failed: missing block: B:6:0x0010, code lost:
            if (r5 != false) goto L7;
         */
        /* JADX WARN: Code restructure failed: missing block: B:7:0x0012, code lost:
            r5 = r2.f18066a - r3.getWidth();
            r3 = r2.f18066a;
         */
        @Override // p006b.p042i.p044b.C1164c.AbstractC1167c
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public int mo2940a(View view, int i, int i2) {
            int width;
            int width2;
            boolean z = C1132w.m6249B(view) == 1;
            int i3 = SwipeDismissBehavior.this.f18061f;
            if (i3 != 0) {
                if (i3 != 1) {
                    width = this.f18066a - view.getWidth();
                    width2 = view.getWidth() + this.f18066a;
                }
            }
            return SwipeDismissBehavior.m20484G(width, i, width2);
        }

        @Override // p006b.p042i.p044b.C1164c.AbstractC1167c
        /* renamed from: b */
        public int mo2941b(View view, int i, int i2) {
            return view.getTop();
        }

        @Override // p006b.p042i.p044b.C1164c.AbstractC1167c
        /* renamed from: d */
        public int mo2942d(View view) {
            return view.getWidth();
        }

        @Override // p006b.p042i.p044b.C1164c.AbstractC1167c
        /* renamed from: i */
        public void mo2946i(View view, int i) {
            this.f18067b = i;
            this.f18066a = view.getLeft();
            ViewParent parent = view.getParent();
            if (parent != null) {
                parent.requestDisallowInterceptTouchEvent(true);
            }
        }

        @Override // p006b.p042i.p044b.C1164c.AbstractC1167c
        /* renamed from: j */
        public void mo2947j(int i) {
            AbstractC4657c abstractC4657c = SwipeDismissBehavior.this.f18057b;
            if (abstractC4657c != null) {
                abstractC4657c.mo16296b(i);
            }
        }

        @Override // p006b.p042i.p044b.C1164c.AbstractC1167c
        /* renamed from: k */
        public void mo2948k(View view, int i, int i2, int i3, int i4) {
            float width = this.f18066a + (view.getWidth() * SwipeDismissBehavior.this.f18063h);
            float width2 = this.f18066a + (view.getWidth() * SwipeDismissBehavior.this.f18064i);
            float f = i;
            if (f <= width) {
                view.setAlpha(1.0f);
            } else if (f >= width2) {
                view.setAlpha(0.0f);
            } else {
                view.setAlpha(SwipeDismissBehavior.m20483F(0.0f, 1.0f - SwipeDismissBehavior.m20486I(width, width2, f), 1.0f));
            }
        }

        @Override // p006b.p042i.p044b.C1164c.AbstractC1167c
        /* renamed from: l */
        public void mo2949l(View view, float f, float f2) {
            int i;
            boolean z;
            AbstractC4657c abstractC4657c;
            this.f18067b = -1;
            int width = view.getWidth();
            if (m20496n(view, f)) {
                int left = view.getLeft();
                int i2 = this.f18066a;
                i = left < i2 ? i2 - width : i2 + width;
                z = true;
            } else {
                i = this.f18066a;
                z = false;
            }
            if (SwipeDismissBehavior.this.f18056a.mo6180N(i, view.getTop())) {
                C1132w.m6303f0(view, new RunnableC4658d(view, z));
            } else if (!z || (abstractC4657c = SwipeDismissBehavior.this.f18057b) == null) {
            } else {
                abstractC4657c.mo16295a(view);
            }
        }

        @Override // p006b.p042i.p044b.C1164c.AbstractC1167c
        /* renamed from: m */
        public boolean mo2950m(View view, int i) {
            int i2 = this.f18067b;
            return (i2 == -1 || i2 == i) && SwipeDismissBehavior.this.mo16290E(view);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.material.behavior.SwipeDismissBehavior$b */
    /* loaded from: classes.dex */
    public class C4656b implements AbstractC1107f {
        C4656b() {
        }

        @Override // p006b.p028g.p038l.p039f0.AbstractC1107f
        /* renamed from: a */
        public boolean mo5000a(View view, AbstractC1107f.AbstractC1108a abstractC1108a) {
            boolean z = false;
            if (SwipeDismissBehavior.this.mo16290E(view)) {
                boolean z2 = C1132w.m6249B(view) == 1;
                int i = SwipeDismissBehavior.this.f18061f;
                if ((i == 0 && z2) || (i == 1 && !z2)) {
                    z = true;
                }
                int width = view.getWidth();
                if (z) {
                    width = -width;
                }
                C1132w.m6289X(view, width);
                view.setAlpha(0.0f);
                AbstractC4657c abstractC4657c = SwipeDismissBehavior.this.f18057b;
                if (abstractC4657c != null) {
                    abstractC4657c.mo16295a(view);
                }
                return true;
            }
            return false;
        }
    }

    /* renamed from: com.google.android.material.behavior.SwipeDismissBehavior$c */
    /* loaded from: classes.dex */
    public interface AbstractC4657c {
        /* renamed from: a */
        void mo16295a(View view);

        /* renamed from: b */
        void mo16296b(int i);
    }

    /* renamed from: com.google.android.material.behavior.SwipeDismissBehavior$d */
    /* loaded from: classes.dex */
    private class RunnableC4658d implements Runnable {

        /* renamed from: a */
        private final View f18070a;

        /* renamed from: b */
        private final boolean f18071b;

        RunnableC4658d(View view, boolean z) {
            this.f18070a = view;
            this.f18071b = z;
        }

        @Override // java.lang.Runnable
        public void run() {
            AbstractC4657c abstractC4657c;
            C1164c c1164c = SwipeDismissBehavior.this.f18056a;
            if (c1164c != null && c1164c.mo6189n(true)) {
                C1132w.m6303f0(this.f18070a, this);
            } else if (!this.f18071b || (abstractC4657c = SwipeDismissBehavior.this.f18057b) == null) {
            } else {
                abstractC4657c.mo16295a(this.f18070a);
            }
        }
    }

    /* renamed from: F */
    static float m20483F(float f, float f2, float f3) {
        return Math.min(Math.max(f, f2), f3);
    }

    /* renamed from: G */
    static int m20484G(int i, int i2, int i3) {
        return Math.min(Math.max(i, i2), i3);
    }

    /* renamed from: H */
    private void m20485H(ViewGroup viewGroup) {
        if (this.f18056a == null) {
            this.f18056a = this.f18060e ? C1164c.m6496o(viewGroup, this.f18059d, this.f18065j) : C1164c.m6497p(viewGroup, this.f18065j);
        }
    }

    /* renamed from: I */
    static float m20486I(float f, float f2, float f3) {
        return (f3 - f) / (f2 - f);
    }

    /* renamed from: N */
    private void m20487N(View view) {
        C1132w.m6307h0(view, LogType.ANR);
        if (mo16290E(view)) {
            C1132w.m6311j0(view, C1098c.C1099a.f5747u, null, new C4656b());
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0411c
    /* renamed from: D */
    public boolean mo2546D(CoordinatorLayout coordinatorLayout, V v, MotionEvent motionEvent) {
        C1164c c1164c = this.f18056a;
        if (c1164c != null) {
            c1164c.mo6176F(motionEvent);
            return true;
        }
        return false;
    }

    /* renamed from: E */
    public boolean mo16290E(View view) {
        return true;
    }

    /* renamed from: J */
    public void mo16291J(float f) {
        this.f18064i = m20483F(0.0f, f, 1.0f);
    }

    /* renamed from: K */
    public void mo16292K(AbstractC4657c abstractC4657c) {
        this.f18057b = abstractC4657c;
    }

    /* renamed from: L */
    public void mo16293L(float f) {
        this.f18063h = m20483F(0.0f, f, 1.0f);
    }

    /* renamed from: M */
    public void mo16294M(int i) {
        this.f18061f = i;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0411c
    /* renamed from: k */
    public boolean mo2557k(CoordinatorLayout coordinatorLayout, V v, MotionEvent motionEvent) {
        boolean z = this.f18058c;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            z = coordinatorLayout.mo2493F(v, (int) motionEvent.getX(), (int) motionEvent.getY());
            this.f18058c = z;
        } else if (actionMasked == 1 || actionMasked == 3) {
            this.f18058c = false;
        }
        if (z) {
            m20485H(coordinatorLayout);
            return this.f18056a.mo6181O(motionEvent);
        }
        return false;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0411c
    /* renamed from: l */
    public boolean mo2558l(CoordinatorLayout coordinatorLayout, V v, int i) {
        boolean mo2558l = super.mo2558l(coordinatorLayout, v, i);
        if (C1132w.m6342z(v) == 0) {
            C1132w.m6341y0(v, 1);
            m20487N(v);
        }
        return mo2558l;
    }
}
