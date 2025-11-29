package com.google.android.material.behavior;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.annotation.NonNull;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.ViewCompat;
import androidx.customview.p037a.ViewDragHelper;

/* loaded from: classes.dex */
public class SwipeDismissBehavior<V extends View> extends CoordinatorLayout.Behavior<V> {

    /* renamed from: a */
    private static final float f23837a = 0.5f;

    /* renamed from: b */
    public static final int f23838b = 0;

    /* renamed from: c */
    public static final int f23839c = 1;

    /* renamed from: d */
    public static final int f23840d = 2;

    /* renamed from: e */
    public static final int f23841e = 0;

    /* renamed from: f */
    public static final int f23842f = 1;

    /* renamed from: g */
    public static final int f23843g = 2;

    /* renamed from: n */
    private static final float f23844n = 0.0f;

    /* renamed from: o */
    private static final float f23845o = 0.5f;

    /* renamed from: h */
    ViewDragHelper f23846h;

    /* renamed from: i */
    AbstractC4227a f23847i;

    /* renamed from: p */
    private boolean f23852p;

    /* renamed from: r */
    private boolean f23854r;

    /* renamed from: q */
    private float f23853q = 0.0f;

    /* renamed from: j */
    int f23848j = 2;

    /* renamed from: k */
    float f23849k = 0.5f;

    /* renamed from: l */
    float f23850l = 0.0f;

    /* renamed from: m */
    float f23851m = 0.5f;

    /* renamed from: s */
    private final ViewDragHelper.AbstractC0664a f23855s = new ViewDragHelper.AbstractC0664a() { // from class: com.google.android.material.behavior.SwipeDismissBehavior.1

        /* renamed from: b */
        private static final int f23856b = -1;

        /* renamed from: c */
        private int f23858c;

        /* renamed from: d */
        private int f23859d = -1;

        @Override // androidx.customview.p037a.ViewDragHelper.AbstractC0664a
        /* renamed from: b */
        public boolean mo12814b(View view, int i) {
            return this.f23859d == -1 && SwipeDismissBehavior.this.mo17169b(view);
        }

        @Override // androidx.customview.p037a.ViewDragHelper.AbstractC0664a
        /* renamed from: a */
        public void mo17951a(View view, int i) {
            this.f23859d = i;
            this.f23858c = view.getLeft();
            ViewParent parent = view.getParent();
            if (parent != null) {
                parent.requestDisallowInterceptTouchEvent(true);
            }
        }

        @Override // androidx.customview.p037a.ViewDragHelper.AbstractC0664a
        /* renamed from: a */
        public void mo17841a(int i) {
            if (SwipeDismissBehavior.this.f23847i != null) {
                SwipeDismissBehavior.this.f23847i.mo17174a(i);
            }
        }

        @Override // androidx.customview.p037a.ViewDragHelper.AbstractC0664a
        /* renamed from: a */
        public void mo12817a(View view, float f, float f2) {
            boolean z;
            int i;
            this.f23859d = -1;
            int width = view.getWidth();
            if (m17952a(view, f)) {
                int left = view.getLeft();
                int i2 = this.f23858c;
                i = left < i2 ? i2 - width : i2 + width;
                z = true;
            } else {
                i = this.f23858c;
                z = false;
            }
            if (SwipeDismissBehavior.this.f23846h.m38079a(i, view.getTop())) {
                ViewCompat.m39051a(view, new RunnableC4228b(view, z));
            } else if (z && SwipeDismissBehavior.this.f23847i != null) {
                SwipeDismissBehavior.this.f23847i.mo17173a(view);
            }
        }

        /* renamed from: a */
        private boolean m17952a(View view, float f) {
            int i = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
            if (i != 0) {
                boolean z = ViewCompat.m38953p(view) == 1;
                if (SwipeDismissBehavior.this.f23848j == 2) {
                    return true;
                }
                if (SwipeDismissBehavior.this.f23848j == 0) {
                    if (z) {
                        if (f >= 0.0f) {
                            return false;
                        }
                    } else if (i <= 0) {
                        return false;
                    }
                    return true;
                } else if (SwipeDismissBehavior.this.f23848j != 1) {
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
                return Math.abs(view.getLeft() - this.f23858c) >= Math.round(((float) view.getWidth()) * SwipeDismissBehavior.this.f23849k);
            }
        }

        @Override // androidx.customview.p037a.ViewDragHelper.AbstractC0664a
        /* renamed from: a */
        public int mo12818a(View view) {
            return view.getWidth();
        }

        @Override // androidx.customview.p037a.ViewDragHelper.AbstractC0664a
        /* renamed from: a */
        public int mo12816a(View view, int i, int i2) {
            int i3;
            int i4;
            boolean z = ViewCompat.m38953p(view) == 1;
            if (SwipeDismissBehavior.this.f23848j == 0) {
                if (z) {
                    i3 = this.f23858c - view.getWidth();
                    i4 = this.f23858c;
                } else {
                    i3 = this.f23858c;
                    i4 = view.getWidth() + i3;
                }
            } else if (SwipeDismissBehavior.this.f23848j != 1) {
                i3 = this.f23858c - view.getWidth();
                i4 = view.getWidth() + this.f23858c;
            } else if (z) {
                i3 = this.f23858c;
                i4 = view.getWidth() + i3;
            } else {
                i3 = this.f23858c - view.getWidth();
                i4 = this.f23858c;
            }
            return SwipeDismissBehavior.m17960a(i3, i, i4);
        }

        @Override // androidx.customview.p037a.ViewDragHelper.AbstractC0664a
        /* renamed from: b */
        public int mo12826b(View view, int i, int i2) {
            return view.getTop();
        }

        @Override // androidx.customview.p037a.ViewDragHelper.AbstractC0664a
        /* renamed from: a */
        public void mo12815a(View view, int i, int i2, int i3, int i4) {
            float width = this.f23858c + (view.getWidth() * SwipeDismissBehavior.this.f23850l);
            float width2 = this.f23858c + (view.getWidth() * SwipeDismissBehavior.this.f23851m);
            float f = i;
            if (f <= width) {
                view.setAlpha(1.0f);
            } else if (f >= width2) {
                view.setAlpha(0.0f);
            } else {
                view.setAlpha(SwipeDismissBehavior.m17962a(0.0f, 1.0f - SwipeDismissBehavior.m17955b(width, width2, f), 1.0f));
            }
        }
    };

    /* renamed from: com.google.android.material.behavior.SwipeDismissBehavior$a */
    /* loaded from: classes.dex */
    public interface AbstractC4227a {
        /* renamed from: a */
        void mo17174a(int i);

        /* renamed from: a */
        void mo17173a(View view);
    }

    /* renamed from: b */
    static float m17955b(float f, float f2, float f3) {
        return (f3 - f) / (f2 - f);
    }

    /* renamed from: b */
    public boolean mo17169b(@NonNull View view) {
        return true;
    }

    /* renamed from: a */
    public void m17958a(AbstractC4227a aVar) {
        this.f23847i = aVar;
    }

    /* renamed from: a */
    public void m17961a(int i) {
        this.f23848j = i;
    }

    /* renamed from: a */
    public void m17963a(float f) {
        this.f23849k = m17962a(0.0f, f, 1.0f);
    }

    /* renamed from: b */
    public void m17956b(float f) {
        this.f23850l = m17962a(0.0f, f, 1.0f);
    }

    /* renamed from: c */
    public void m17954c(float f) {
        this.f23851m = m17962a(0.0f, f, 1.0f);
    }

    /* renamed from: d */
    public void m17953d(float f) {
        this.f23853q = f;
        this.f23854r = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x002f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean mo17172a(androidx.coordinatorlayout.widget.CoordinatorLayout r5, V r6, android.view.MotionEvent r7) {
        /*
            r4 = this;
            boolean r0 = r4.f23852p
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
            boolean r6 = r5.m40432a(r6, r0, r1)
            r4.f23852p = r6
            boolean r0 = r4.f23852p
            goto L_0x0023
        L_0x0021:
            r4.f23852p = r3
        L_0x0023:
            if (r0 == 0) goto L_0x002f
            r4.m17959a(r5)
            androidx.customview.a.c r5 = r4.f23846h
            boolean r5 = r5.m38076a(r7)
            return r5
        L_0x002f:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.behavior.SwipeDismissBehavior.mo17172a(androidx.coordinatorlayout.widget.CoordinatorLayout, android.view.View, android.view.MotionEvent):boolean");
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    /* renamed from: b */
    public boolean mo16896b(CoordinatorLayout coordinatorLayout, V v, MotionEvent motionEvent) {
        ViewDragHelper cVar = this.f23846h;
        if (cVar == null) {
            return false;
        }
        cVar.m38060b(motionEvent);
        return true;
    }

    /* renamed from: a */
    private void m17959a(ViewGroup viewGroup) {
        ViewDragHelper cVar;
        if (this.f23846h == null) {
            if (this.f23854r) {
                cVar = ViewDragHelper.m38070a(viewGroup, this.f23853q, this.f23855s);
            } else {
                cVar = ViewDragHelper.m38069a(viewGroup, this.f23855s);
            }
            this.f23846h = cVar;
        }
    }

    /* renamed from: com.google.android.material.behavior.SwipeDismissBehavior$b */
    /* loaded from: classes.dex */
    private class RunnableC4228b implements Runnable {

        /* renamed from: b */
        private final View f23861b;

        /* renamed from: c */
        private final boolean f23862c;

        RunnableC4228b(View view, boolean z) {
            this.f23861b = view;
            this.f23862c = z;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (SwipeDismissBehavior.this.f23846h != null && SwipeDismissBehavior.this.f23846h.m38068a(true)) {
                ViewCompat.m39051a(this.f23861b, this);
            } else if (this.f23862c && SwipeDismissBehavior.this.f23847i != null) {
                SwipeDismissBehavior.this.f23847i.mo17173a(this.f23861b);
            }
        }
    }

    /* renamed from: a */
    static float m17962a(float f, float f2, float f3) {
        return Math.min(Math.max(f, f2), f3);
    }

    /* renamed from: a */
    static int m17960a(int i, int i2, int i3) {
        return Math.min(Math.max(i, i2), i3);
    }

    /* renamed from: b */
    public int m17957b() {
        ViewDragHelper cVar = this.f23846h;
        if (cVar != null) {
            return cVar.m38067b();
        }
        return 0;
    }
}
