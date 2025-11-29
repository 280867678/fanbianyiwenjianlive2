package com.google.android.material.behavior;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.annotation.NonNull;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.ViewCompat;
import androidx.customview.a.c;

/* loaded from: classes.dex */
public class SwipeDismissBehavior<V extends View> extends CoordinatorLayout.Behavior<V> {
    public static final int k = 0;
    public static final int l = 1;
    public static final int m = 2;
    public static final int n = 0;
    public static final int o = 1;
    public static final int p = 2;
    private static final float q = 0.5f;
    private static final float r = 0.0f;
    private static final float s = 0.5f;

    /* renamed from: a  reason: collision with root package name */
    androidx.customview.a.c f6802a;

    /* renamed from: b  reason: collision with root package name */
    b f6803b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f6804c;
    private boolean e;

    /* renamed from: d  reason: collision with root package name */
    private float f6805d = 0.0f;
    int f = 2;
    float g = 0.5f;
    float h = 0.0f;
    float i = 0.5f;
    private final c.AbstractC0039c j = new a();

    /* loaded from: classes.dex */
    class a extends c.AbstractC0039c {

        /* renamed from: d  reason: collision with root package name */
        private static final int f6806d = -1;

        /* renamed from: a  reason: collision with root package name */
        private int f6807a;

        /* renamed from: b  reason: collision with root package name */
        private int f6808b = -1;

        a() {
        }

        @Override // androidx.customview.a.c.AbstractC0039c
        public void a(View view, int i) {
            this.f6808b = i;
            this.f6807a = view.getLeft();
            ViewParent parent = view.getParent();
            if (parent != null) {
                parent.requestDisallowInterceptTouchEvent(true);
            }
        }

        @Override // androidx.customview.a.c.AbstractC0039c
        public boolean b(View view, int i) {
            return this.f6808b == -1 && SwipeDismissBehavior.this.b(view);
        }

        @Override // androidx.customview.a.c.AbstractC0039c
        public void c(int i) {
            b bVar = SwipeDismissBehavior.this.f6803b;
            if (bVar != null) {
                bVar.a(i);
            }
        }

        @Override // androidx.customview.a.c.AbstractC0039c
        public int b(View view, int i, int i2) {
            return view.getTop();
        }

        @Override // androidx.customview.a.c.AbstractC0039c
        public void a(View view, float f, float f2) {
            boolean z;
            int i;
            b bVar;
            this.f6808b = -1;
            int width = view.getWidth();
            if (a(view, f)) {
                int left = view.getLeft();
                int i2 = this.f6807a;
                i = left < i2 ? i2 - width : i2 + width;
                z = true;
            } else {
                i = this.f6807a;
                z = false;
            }
            if (SwipeDismissBehavior.this.f6802a.e(i, view.getTop())) {
                ViewCompat.a(view, new c(view, z));
            } else if (z && (bVar = SwipeDismissBehavior.this.f6803b) != null) {
                bVar.a(view);
            }
        }

        private boolean a(View view, float f) {
            int i = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
            if (i != 0) {
                boolean z = ViewCompat.y(view) == 1;
                int i2 = SwipeDismissBehavior.this.f;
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
            } else {
                return Math.abs(view.getLeft() - this.f6807a) >= Math.round(((float) view.getWidth()) * SwipeDismissBehavior.this.g);
            }
        }

        @Override // androidx.customview.a.c.AbstractC0039c
        public int a(View view) {
            return view.getWidth();
        }

        @Override // androidx.customview.a.c.AbstractC0039c
        public int a(View view, int i, int i2) {
            int i3;
            int i4;
            int width;
            boolean z = ViewCompat.y(view) == 1;
            int i5 = SwipeDismissBehavior.this.f;
            if (i5 == 0) {
                if (z) {
                    i3 = this.f6807a - view.getWidth();
                    i4 = this.f6807a;
                } else {
                    i3 = this.f6807a;
                    width = view.getWidth();
                    i4 = width + i3;
                }
            } else if (i5 != 1) {
                i3 = this.f6807a - view.getWidth();
                i4 = view.getWidth() + this.f6807a;
            } else if (z) {
                i3 = this.f6807a;
                width = view.getWidth();
                i4 = width + i3;
            } else {
                i3 = this.f6807a - view.getWidth();
                i4 = this.f6807a;
            }
            return SwipeDismissBehavior.a(i3, i, i4);
        }

        @Override // androidx.customview.a.c.AbstractC0039c
        public void a(View view, int i, int i2, int i3, int i4) {
            float width = this.f6807a + (view.getWidth() * SwipeDismissBehavior.this.h);
            float width2 = this.f6807a + (view.getWidth() * SwipeDismissBehavior.this.i);
            float f = i;
            if (f <= width) {
                view.setAlpha(1.0f);
            } else if (f >= width2) {
                view.setAlpha(0.0f);
            } else {
                view.setAlpha(SwipeDismissBehavior.a(0.0f, 1.0f - SwipeDismissBehavior.b(width, width2, f), 1.0f));
            }
        }
    }

    /* loaded from: classes.dex */
    public interface b {
        void a(int i);

        void a(View view);
    }

    /* loaded from: classes.dex */
    private class c implements Runnable {
        private final View o0;
        private final boolean p0;

        c(View view, boolean z) {
            this.o0 = view;
            this.p0 = z;
        }

        @Override // java.lang.Runnable
        public void run() {
            b bVar;
            androidx.customview.a.c cVar = SwipeDismissBehavior.this.f6802a;
            if (cVar != null && cVar.a(true)) {
                ViewCompat.a(this.o0, this);
            } else if (this.p0 && (bVar = SwipeDismissBehavior.this.f6803b) != null) {
                bVar.a(this.o0);
            }
        }
    }

    static float b(float f, float f2, float f3) {
        return (f3 - f) / (f2 - f);
    }

    public void a(b bVar) {
        this.f6803b = bVar;
    }

    public void b(float f) {
        this.i = a(0.0f, f, 1.0f);
    }

    public boolean b(@NonNull View view) {
        return true;
    }

    public void c(float f) {
        this.f6805d = f;
        this.e = true;
    }

    public void d(float f) {
        this.h = a(0.0f, f, 1.0f);
    }

    public void a(int i) {
        this.f = i;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean b(CoordinatorLayout coordinatorLayout, V v, MotionEvent motionEvent) {
        androidx.customview.a.c cVar = this.f6802a;
        if (cVar == null) {
            return false;
        }
        cVar.a(motionEvent);
        return true;
    }

    public void a(float f) {
        this.g = a(0.0f, f, 1.0f);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean a(CoordinatorLayout coordinatorLayout, V v, MotionEvent motionEvent) {
        boolean z = this.f6804c;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f6804c = coordinatorLayout.a(v, (int) motionEvent.getX(), (int) motionEvent.getY());
            z = this.f6804c;
        } else if (actionMasked == 1 || actionMasked == 3) {
            this.f6804c = false;
        }
        if (!z) {
            return false;
        }
        a((ViewGroup) coordinatorLayout);
        return this.f6802a.b(motionEvent);
    }

    public int b() {
        androidx.customview.a.c cVar = this.f6802a;
        if (cVar != null) {
            return cVar.h();
        }
        return 0;
    }

    private void a(ViewGroup viewGroup) {
        androidx.customview.a.c cVar;
        if (this.f6802a == null) {
            if (this.e) {
                cVar = androidx.customview.a.c.a(viewGroup, this.f6805d, this.j);
            } else {
                cVar = androidx.customview.a.c.a(viewGroup, this.j);
            }
            this.f6802a = cVar;
        }
    }

    static float a(float f, float f2, float f3) {
        return Math.min(Math.max(f, f2), f3);
    }

    static int a(int i, int i2, int i3) {
        return Math.min(Math.max(i, i2), i3);
    }
}
