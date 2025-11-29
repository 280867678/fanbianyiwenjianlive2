package com.google.android.material.behavior;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.annotation.NonNull;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.ViewCompat;
import androidx.customview.p034a.ViewDragHelper;

/* loaded from: classes.dex */
public class SwipeDismissBehavior<V extends View> extends CoordinatorLayout.Behavior<V> {

    /* renamed from: a */
    private static final float f21811a = 0.5f;

    /* renamed from: b */
    public static final int f21812b = 0;

    /* renamed from: c */
    public static final int f21813c = 1;

    /* renamed from: d */
    public static final int f21814d = 2;

    /* renamed from: e */
    public static final int f21815e = 0;

    /* renamed from: f */
    public static final int f21816f = 1;

    /* renamed from: g */
    public static final int f21817g = 2;

    /* renamed from: n */
    private static final float f21818n = 0.0f;

    /* renamed from: o */
    private static final float f21819o = 0.5f;

    /* renamed from: h */
    ViewDragHelper f21820h;

    /* renamed from: i */
    AbstractC3864a f21821i;

    /* renamed from: p */
    private boolean f21826p;

    /* renamed from: r */
    private boolean f21828r;

    /* renamed from: q */
    private float f21827q = 0.0f;

    /* renamed from: j */
    int f21822j = 2;

    /* renamed from: k */
    float f21823k = 0.5f;

    /* renamed from: l */
    float f21824l = 0.0f;

    /* renamed from: m */
    float f21825m = 0.5f;

    /* renamed from: s */
    private final ViewDragHelper.AbstractC0530a f21829s = new ViewDragHelper.AbstractC0530a() { // from class: com.google.android.material.behavior.SwipeDismissBehavior.1

        /* renamed from: b */
        private static final int f21830b = -1;

        /* renamed from: c */
        private int f21832c;

        /* renamed from: d */
        private int f21833d = -1;

        @Override // androidx.customview.p034a.ViewDragHelper.AbstractC0530a
        /* renamed from: b */
        public boolean mo10401b(View view, int i) {
            return this.f21833d == -1 && SwipeDismissBehavior.this.mo14584b(view);
        }

        @Override // androidx.customview.p034a.ViewDragHelper.AbstractC0530a
        /* renamed from: a */
        public void mo15366a(View view, int i) {
            this.f21833d = i;
            this.f21832c = view.getLeft();
            ViewParent parent = view.getParent();
            if (parent != null) {
                parent.requestDisallowInterceptTouchEvent(true);
            }
        }

        @Override // androidx.customview.p034a.ViewDragHelper.AbstractC0530a
        /* renamed from: a */
        public void mo15256a(int i) {
            if (SwipeDismissBehavior.this.f21821i != null) {
                SwipeDismissBehavior.this.f21821i.mo14589a(i);
            }
        }

        @Override // androidx.customview.p034a.ViewDragHelper.AbstractC0530a
        /* renamed from: a */
        public void mo10404a(View view, float f, float f2) {
            boolean z;
            int i;
            this.f21833d = -1;
            int width = view.getWidth();
            if (m15367a(view, f)) {
                int left = view.getLeft();
                int i2 = this.f21832c;
                i = left < i2 ? i2 - width : i2 + width;
                z = true;
            } else {
                i = this.f21832c;
                z = false;
            }
            if (SwipeDismissBehavior.this.f21820h.m34375a(i, view.getTop())) {
                ViewCompat.m35285a(view, new RunnableC3865b(view, z));
            } else if (z && SwipeDismissBehavior.this.f21821i != null) {
                SwipeDismissBehavior.this.f21821i.mo14588a(view);
            }
        }

        /* renamed from: a */
        private boolean m15367a(View view, float f) {
            int i = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
            if (i != 0) {
                boolean z = ViewCompat.m35191p(view) == 1;
                if (SwipeDismissBehavior.this.f21822j == 2) {
                    return true;
                }
                if (SwipeDismissBehavior.this.f21822j == 0) {
                    if (z) {
                        if (f >= 0.0f) {
                            return false;
                        }
                    } else if (i <= 0) {
                        return false;
                    }
                    return true;
                } else if (SwipeDismissBehavior.this.f21822j != 1) {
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
            } else {
                return Math.abs(view.getLeft() - this.f21832c) >= Math.round(((float) view.getWidth()) * SwipeDismissBehavior.this.f21823k);
            }
        }

        @Override // androidx.customview.p034a.ViewDragHelper.AbstractC0530a
        /* renamed from: a */
        public int mo10405a(View view) {
            return view.getWidth();
        }

        @Override // androidx.customview.p034a.ViewDragHelper.AbstractC0530a
        /* renamed from: a */
        public int mo10403a(View view, int i, int i2) {
            int i3;
            int i4;
            boolean z = ViewCompat.m35191p(view) == 1;
            if (SwipeDismissBehavior.this.f21822j == 0) {
                if (z) {
                    i3 = this.f21832c - view.getWidth();
                    i4 = this.f21832c;
                } else {
                    i3 = this.f21832c;
                    i4 = view.getWidth() + i3;
                }
            } else if (SwipeDismissBehavior.this.f21822j != 1) {
                i3 = this.f21832c - view.getWidth();
                i4 = view.getWidth() + this.f21832c;
            } else if (z) {
                i3 = this.f21832c;
                i4 = view.getWidth() + i3;
            } else {
                i3 = this.f21832c - view.getWidth();
                i4 = this.f21832c;
            }
            return SwipeDismissBehavior.m15375a(i3, i, i4);
        }

        @Override // androidx.customview.p034a.ViewDragHelper.AbstractC0530a
        /* renamed from: b */
        public int mo10413b(View view, int i, int i2) {
            return view.getTop();
        }

        @Override // androidx.customview.p034a.ViewDragHelper.AbstractC0530a
        /* renamed from: a */
        public void mo10402a(View view, int i, int i2, int i3, int i4) {
            float width = this.f21832c + (view.getWidth() * SwipeDismissBehavior.this.f21824l);
            float width2 = this.f21832c + (view.getWidth() * SwipeDismissBehavior.this.f21825m);
            float f = i;
            if (f <= width) {
                view.setAlpha(1.0f);
            } else if (f >= width2) {
                view.setAlpha(0.0f);
            } else {
                view.setAlpha(SwipeDismissBehavior.m15377a(0.0f, 1.0f - SwipeDismissBehavior.m15370b(width, width2, f), 1.0f));
            }
        }
    };

    /* renamed from: com.google.android.material.behavior.SwipeDismissBehavior$a */
    /* loaded from: classes.dex */
    public interface AbstractC3864a {
        /* renamed from: a */
        void mo14589a(int i);

        /* renamed from: a */
        void mo14588a(View view);
    }

    /* renamed from: b */
    static float m15370b(float f, float f2, float f3) {
        return (f3 - f) / (f2 - f);
    }

    /* renamed from: b */
    public boolean mo14584b(@NonNull View view) {
        return true;
    }

    /* renamed from: a */
    public void m15373a(AbstractC3864a aVar) {
        this.f21821i = aVar;
    }

    /* renamed from: a */
    public void m15376a(int i) {
        this.f21822j = i;
    }

    /* renamed from: a */
    public void m15378a(float f) {
        this.f21823k = m15377a(0.0f, f, 1.0f);
    }

    /* renamed from: b */
    public void m15371b(float f) {
        this.f21824l = m15377a(0.0f, f, 1.0f);
    }

    /* renamed from: c */
    public void m15369c(float f) {
        this.f21825m = m15377a(0.0f, f, 1.0f);
    }

    /* renamed from: d */
    public void m15368d(float f) {
        this.f21827q = f;
        this.f21828r = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x002f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean mo14587a(androidx.coordinatorlayout.widget.CoordinatorLayout r5, V r6, android.view.MotionEvent r7) {
        /*
            r4 = this;
            boolean r0 = r4.f21826p
            int r1 = r7.getActionMasked()
            r2 = 3
            r3 = 0
            if (r1 == r2) goto L_0x0021
            switch(r1) {
                case 0: goto L_0x000e;
                case 1: goto L_0x0021;
                default: goto L_0x000d;
            }
        L_0x000d:
            goto L_0x0023
        L_0x000e:
            float r0 = r7.getX()
            int r0 = (int) r0
            float r1 = r7.getY()
            int r1 = (int) r1
            boolean r6 = r5.m36597a(r6, r0, r1)
            r4.f21826p = r6
            boolean r0 = r4.f21826p
            goto L_0x0023
        L_0x0021:
            r4.f21826p = r3
        L_0x0023:
            if (r0 == 0) goto L_0x002f
            r4.m15374a(r5)
            androidx.customview.a.c r5 = r4.f21820h
            boolean r5 = r5.m34372a(r7)
            return r5
        L_0x002f:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.behavior.SwipeDismissBehavior.mo14587a(androidx.coordinatorlayout.widget.CoordinatorLayout, android.view.View, android.view.MotionEvent):boolean");
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    /* renamed from: b */
    public boolean mo14311b(CoordinatorLayout coordinatorLayout, V v, MotionEvent motionEvent) {
        ViewDragHelper cVar = this.f21820h;
        if (cVar == null) {
            return false;
        }
        cVar.m34356b(motionEvent);
        return true;
    }

    /* renamed from: a */
    private void m15374a(ViewGroup viewGroup) {
        ViewDragHelper cVar;
        if (this.f21820h == null) {
            if (this.f21828r) {
                cVar = ViewDragHelper.m34366a(viewGroup, this.f21827q, this.f21829s);
            } else {
                cVar = ViewDragHelper.m34365a(viewGroup, this.f21829s);
            }
            this.f21820h = cVar;
        }
    }

    /* renamed from: com.google.android.material.behavior.SwipeDismissBehavior$b */
    /* loaded from: classes.dex */
    private class RunnableC3865b implements Runnable {

        /* renamed from: b */
        private final View f21835b;

        /* renamed from: c */
        private final boolean f21836c;

        RunnableC3865b(View view, boolean z) {
            this.f21835b = view;
            this.f21836c = z;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (SwipeDismissBehavior.this.f21820h != null && SwipeDismissBehavior.this.f21820h.m34364a(true)) {
                ViewCompat.m35285a(this.f21835b, this);
            } else if (this.f21836c && SwipeDismissBehavior.this.f21821i != null) {
                SwipeDismissBehavior.this.f21821i.mo14588a(this.f21835b);
            }
        }
    }

    /* renamed from: a */
    static float m15377a(float f, float f2, float f3) {
        return Math.min(Math.max(f, f2), f3);
    }

    /* renamed from: a */
    static int m15375a(int i, int i2, int i3) {
        return Math.min(Math.max(i, i2), i3);
    }

    /* renamed from: b */
    public int m15372b() {
        ViewDragHelper cVar = this.f21820h;
        if (cVar != null) {
            return cVar.m34363b();
        }
        return 0;
    }
}
