package com.google.android.material.behavior;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.p380uc.crashsdk.export.LogType;
import p006b.p028g.p038l.C1150w;
import p006b.p028g.p038l.p039f0.AbstractC1125f;
import p006b.p028g.p038l.p039f0.C1116c;
import p006b.p042i.p044b.C1182c;

/* loaded from: classes.dex */
public class SwipeDismissBehavior<V extends View> extends CoordinatorLayout.AbstractC0422c<V> {

    /* renamed from: a */
    C1182c f18069a;

    /* renamed from: b */
    AbstractC4679c f18070b;

    /* renamed from: c */
    private boolean f18071c;

    /* renamed from: e */
    private boolean f18073e;

    /* renamed from: d */
    private float f18072d = 0.0f;

    /* renamed from: f */
    int f18074f = 2;

    /* renamed from: g */
    float f18075g = 0.5f;

    /* renamed from: h */
    float f18076h = 0.0f;

    /* renamed from: i */
    float f18077i = 0.5f;

    /* renamed from: j */
    private final C1182c.AbstractC1185c f18078j = new C4677a();

    /* renamed from: com.google.android.material.behavior.SwipeDismissBehavior$a */
    /* loaded from: classes.dex */
    class C4677a extends C1182c.AbstractC1185c {

        /* renamed from: a */
        private int f18079a;

        /* renamed from: b */
        private int f18080b = -1;

        C4677a() {
        }

        /* renamed from: n */
        private boolean m10392n(View view, float f) {
            int i = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
            if (i == 0) {
                return Math.abs(view.getLeft() - this.f18079a) >= Math.round(((float) view.getWidth()) * SwipeDismissBehavior.this.f18075g);
            }
            boolean z = C1150w.m21599B(view) == 1;
            int i2 = SwipeDismissBehavior.this.f18074f;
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
            r5 = r2.f18079a;
            r3 = r3.getWidth() + r5;
         */
        /* JADX WARN: Code restructure failed: missing block: B:13:0x0026, code lost:
            if (r5 != false) goto L11;
         */
        /* JADX WARN: Code restructure failed: missing block: B:6:0x0010, code lost:
            if (r5 != false) goto L7;
         */
        /* JADX WARN: Code restructure failed: missing block: B:7:0x0012, code lost:
            r5 = r2.f18079a - r3.getWidth();
            r3 = r2.f18079a;
         */
        @Override // p006b.p042i.p044b.C1182c.AbstractC1185c
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public int mo10208a(View view, int i, int i2) {
            int width;
            int width2;
            boolean z = C1150w.m21599B(view) == 1;
            int i3 = SwipeDismissBehavior.this.f18074f;
            if (i3 != 0) {
                if (i3 != 1) {
                    width = this.f18079a - view.getWidth();
                    width2 = view.getWidth() + this.f18079a;
                }
            }
            return SwipeDismissBehavior.m10402G(width, i, width2);
        }

        @Override // p006b.p042i.p044b.C1182c.AbstractC1185c
        /* renamed from: b */
        public int mo10207b(View view, int i, int i2) {
            return view.getTop();
        }

        @Override // p006b.p042i.p044b.C1182c.AbstractC1185c
        /* renamed from: d */
        public int mo10394d(View view) {
            return view.getWidth();
        }

        @Override // p006b.p042i.p044b.C1182c.AbstractC1185c
        /* renamed from: i */
        public void mo10393i(View view, int i) {
            this.f18080b = i;
            this.f18079a = view.getLeft();
            ViewParent parent = view.getParent();
            if (parent != null) {
                parent.requestDisallowInterceptTouchEvent(true);
            }
        }

        @Override // p006b.p042i.p044b.C1182c.AbstractC1185c
        /* renamed from: j */
        public void mo10205j(int i) {
            AbstractC4679c abstractC4679c = SwipeDismissBehavior.this.f18070b;
            if (abstractC4679c != null) {
                abstractC4679c.mo8990b(i);
            }
        }

        @Override // p006b.p042i.p044b.C1182c.AbstractC1185c
        /* renamed from: k */
        public void mo10204k(View view, int i, int i2, int i3, int i4) {
            float width = this.f18079a + (view.getWidth() * SwipeDismissBehavior.this.f18076h);
            float width2 = this.f18079a + (view.getWidth() * SwipeDismissBehavior.this.f18077i);
            float f = i;
            if (f <= width) {
                view.setAlpha(1.0f);
            } else if (f >= width2) {
                view.setAlpha(0.0f);
            } else {
                view.setAlpha(SwipeDismissBehavior.m10403F(0.0f, 1.0f - SwipeDismissBehavior.m10400I(width, width2, f), 1.0f));
            }
        }

        @Override // p006b.p042i.p044b.C1182c.AbstractC1185c
        /* renamed from: l */
        public void mo10203l(View view, float f, float f2) {
            int i;
            boolean z;
            AbstractC4679c abstractC4679c;
            this.f18080b = -1;
            int width = view.getWidth();
            if (m10392n(view, f)) {
                int left = view.getLeft();
                int i2 = this.f18079a;
                i = left < i2 ? i2 - width : i2 + width;
                z = true;
            } else {
                i = this.f18079a;
                z = false;
            }
            if (SwipeDismissBehavior.this.f18069a.m21377N(i, view.getTop())) {
                C1150w.m21545f0(view, new RunnableC4680d(view, z));
            } else if (!z || (abstractC4679c = SwipeDismissBehavior.this.f18070b) == null) {
            } else {
                abstractC4679c.mo8991a(view);
            }
        }

        @Override // p006b.p042i.p044b.C1182c.AbstractC1185c
        /* renamed from: m */
        public boolean mo10202m(View view, int i) {
            int i2 = this.f18080b;
            return (i2 == -1 || i2 == i) && SwipeDismissBehavior.this.mo8998E(view);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.material.behavior.SwipeDismissBehavior$b */
    /* loaded from: classes.dex */
    public class C4678b implements AbstractC1125f {
        C4678b() {
        }

        @Override // p006b.p028g.p038l.p039f0.AbstractC1125f
        /* renamed from: a */
        public boolean mo10200a(View view, AbstractC1125f.AbstractC1126a abstractC1126a) {
            boolean z = false;
            if (SwipeDismissBehavior.this.mo8998E(view)) {
                boolean z2 = C1150w.m21599B(view) == 1;
                int i = SwipeDismissBehavior.this.f18074f;
                if ((i == 0 && z2) || (i == 1 && !z2)) {
                    z = true;
                }
                int width = view.getWidth();
                if (z) {
                    width = -width;
                }
                C1150w.m21559X(view, width);
                view.setAlpha(0.0f);
                AbstractC4679c abstractC4679c = SwipeDismissBehavior.this.f18070b;
                if (abstractC4679c != null) {
                    abstractC4679c.mo8991a(view);
                }
                return true;
            }
            return false;
        }
    }

    /* renamed from: com.google.android.material.behavior.SwipeDismissBehavior$c */
    /* loaded from: classes.dex */
    public interface AbstractC4679c {
        /* renamed from: a */
        void mo8991a(View view);

        /* renamed from: b */
        void mo8990b(int i);
    }

    /* renamed from: com.google.android.material.behavior.SwipeDismissBehavior$d */
    /* loaded from: classes.dex */
    private class RunnableC4680d implements Runnable {

        /* renamed from: a */
        private final View f18083a;

        /* renamed from: b */
        private final boolean f18084b;

        RunnableC4680d(View view, boolean z) {
            this.f18083a = view;
            this.f18084b = z;
        }

        @Override // java.lang.Runnable
        public void run() {
            AbstractC4679c abstractC4679c;
            C1182c c1182c = SwipeDismissBehavior.this.f18069a;
            if (c1182c != null && c1182c.m21360n(true)) {
                C1150w.m21545f0(this.f18083a, this);
            } else if (!this.f18084b || (abstractC4679c = SwipeDismissBehavior.this.f18070b) == null) {
            } else {
                abstractC4679c.mo8991a(this.f18083a);
            }
        }
    }

    /* renamed from: F */
    static float m10403F(float f, float f2, float f3) {
        return Math.min(Math.max(f, f2), f3);
    }

    /* renamed from: G */
    static int m10402G(int i, int i2, int i3) {
        return Math.min(Math.max(i, i2), i3);
    }

    /* renamed from: H */
    private void m10401H(ViewGroup viewGroup) {
        if (this.f18069a == null) {
            this.f18069a = this.f18073e ? C1182c.m21359o(viewGroup, this.f18072d, this.f18078j) : C1182c.m21358p(viewGroup, this.f18078j);
        }
    }

    /* renamed from: I */
    static float m10400I(float f, float f2, float f3) {
        return (f3 - f) / (f2 - f);
    }

    /* renamed from: N */
    private void m10395N(View view) {
        C1150w.m21541h0(view, LogType.ANR);
        if (mo8998E(view)) {
            C1150w.m21537j0(view, C1116c.C1117a.f5753u, null, new C4678b());
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0422c
    /* renamed from: D */
    public boolean mo8490D(CoordinatorLayout coordinatorLayout, V v, MotionEvent motionEvent) {
        C1182c c1182c = this.f18069a;
        if (c1182c != null) {
            c1182c.m21385F(motionEvent);
            return true;
        }
        return false;
    }

    /* renamed from: E */
    public boolean mo8998E(View view) {
        return true;
    }

    /* renamed from: J */
    public void m10399J(float f) {
        this.f18077i = m10403F(0.0f, f, 1.0f);
    }

    /* renamed from: K */
    public void m10398K(AbstractC4679c abstractC4679c) {
        this.f18070b = abstractC4679c;
    }

    /* renamed from: L */
    public void m10397L(float f) {
        this.f18076h = m10403F(0.0f, f, 1.0f);
    }

    /* renamed from: M */
    public void m10396M(int i) {
        this.f18074f = i;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0422c
    /* renamed from: k */
    public boolean mo8995k(CoordinatorLayout coordinatorLayout, V v, MotionEvent motionEvent) {
        boolean z = this.f18071c;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            z = coordinatorLayout.m24823F(v, (int) motionEvent.getX(), (int) motionEvent.getY());
            this.f18071c = z;
        } else if (actionMasked == 1 || actionMasked == 3) {
            this.f18071c = false;
        }
        if (z) {
            m10401H(coordinatorLayout);
            return this.f18069a.m21376O(motionEvent);
        }
        return false;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0422c
    /* renamed from: l */
    public boolean mo8514l(CoordinatorLayout coordinatorLayout, V v, int i) {
        boolean mo8514l = super.mo8514l(coordinatorLayout, v, i);
        if (C1150w.m21506z(v) == 0) {
            C1150w.m21507y0(v, 1);
            m10395N(v);
        }
        return mo8514l;
    }
}
