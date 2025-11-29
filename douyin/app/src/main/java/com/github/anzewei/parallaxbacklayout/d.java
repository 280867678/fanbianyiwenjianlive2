package com.github.anzewei.parallaxbacklayout;

import android.content.Context;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.widget.Scroller;
import java.util.Arrays;

/* compiled from: ViewDragHelper.java */
/* loaded from: classes.dex */
public class d {
    public static final int A = 1;
    public static final int B = 2;
    public static final int C = 1;
    public static final int D = 2;
    public static final int E = 4;
    public static final int F = 8;
    public static final int G = 15;
    public static final int H = 1;
    public static final int I = 2;
    public static final int J = 3;
    public static final int K = 20;
    private static final int L = 256;
    private static final int M = 600;
    private static final Interpolator N = new a();
    private static final String x = "ViewDragHelper";
    public static final int y = -1;
    public static final int z = 0;

    /* renamed from: a  reason: collision with root package name */
    private int f4415a;

    /* renamed from: b  reason: collision with root package name */
    private int f4416b;

    /* renamed from: d  reason: collision with root package name */
    private float[] f4418d;
    private float[] e;
    private float[] f;
    private float[] g;
    private int[] h;
    private int[] i;
    private int[] j;
    private int k;
    private VelocityTracker l;
    private float m;
    private float n;
    private int o;
    private int p;
    private int q;
    private Scroller r;
    private final c s;
    private View t;
    private boolean u;
    private final ViewGroup v;

    /* renamed from: c  reason: collision with root package name */
    private int f4417c = -1;
    private final Runnable w = new b();

    /* compiled from: ViewDragHelper.java */
    /* loaded from: classes.dex */
    static class a implements Interpolator {
        a() {
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f) {
            float f2 = f - 1.0f;
            return (f2 * f2 * f2 * f2 * f2) + 1.0f;
        }
    }

    /* compiled from: ViewDragHelper.java */
    /* loaded from: classes.dex */
    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            d.this.d(0);
        }
    }

    /* compiled from: ViewDragHelper.java */
    /* loaded from: classes.dex */
    public static abstract class c {
        public int a(int i) {
            return i;
        }

        public int a(View view) {
            return 0;
        }

        public int a(View view, int i, int i2) {
            return 0;
        }

        public void a(int i, int i2) {
        }

        public void a(View view, float f, float f2) {
        }

        public void a(View view, int i) {
        }

        public void a(View view, int i, int i2, int i3, int i4) {
        }

        public int b(View view) {
            return 0;
        }

        public int b(View view, int i, int i2) {
            return 0;
        }

        public void b(int i, int i2) {
        }

        public boolean b(int i) {
            return false;
        }

        public abstract boolean b(View view, int i);

        public void c(int i) {
        }
    }

    private d(Context context, ViewGroup viewGroup, c cVar) {
        if (viewGroup == null) {
            throw new IllegalArgumentException("Parent view may not be null");
        } else if (cVar != null) {
            this.v = viewGroup;
            this.s = cVar;
            ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
            this.o = (int) ((context.getResources().getDisplayMetrics().density * 20.0f) + 0.5f);
            this.p = this.o;
            this.f4416b = viewConfiguration.getScaledTouchSlop();
            this.m = viewConfiguration.getScaledMaximumFlingVelocity();
            this.n = viewConfiguration.getScaledMinimumFlingVelocity();
            this.r = new Scroller(context, N);
        } else {
            throw new IllegalArgumentException("Callback may not be null");
        }
    }

    public static d a(ViewGroup viewGroup, c cVar) {
        return new d(viewGroup.getContext(), viewGroup, cVar);
    }

    private void j() {
        float[] fArr = this.f4418d;
        if (fArr != null) {
            Arrays.fill(fArr, 0.0f);
            Arrays.fill(this.e, 0.0f);
            Arrays.fill(this.f, 0.0f);
            Arrays.fill(this.g, 0.0f);
            Arrays.fill(this.h, 0);
            Arrays.fill(this.i, 0);
            Arrays.fill(this.j, 0);
            this.k = 0;
        }
    }

    private void k() {
        this.l.computeCurrentVelocity(1000, this.m);
        a(a(this.l.getXVelocity(this.f4417c), this.n, this.m), a(this.l.getYVelocity(this.f4417c), this.n, this.m));
    }

    public void b(float f) {
        this.n = f;
    }

    public int c() {
        return this.f4417c;
    }

    public View d() {
        return this.t;
    }

    public int e() {
        return this.o;
    }

    public int f() {
        return this.p;
    }

    public float g() {
        return this.n;
    }

    public int h() {
        return this.f4416b;
    }

    public int i() {
        return this.f4415a;
    }

    public static d a(ViewGroup viewGroup, float f, c cVar) {
        d a2 = a(viewGroup, cVar);
        a2.f4416b = (int) (a2.f4416b * (1.0f / f));
        return a2;
    }

    private float c(float f) {
        return (float) Math.sin((float) ((f - 0.5f) * 0.4712389167638204d));
    }

    private void g(int i) {
        float[] fArr = this.f4418d;
        if (fArr != null) {
            fArr[i] = 0.0f;
            this.e[i] = 0.0f;
            this.f[i] = 0.0f;
            this.g[i] = 0.0f;
            this.h[i] = 0;
            this.i[i] = 0;
            this.j[i] = 0;
            this.k = (~(1 << i)) & this.k;
        }
    }

    private void h(int i) {
        float[] fArr = this.f4418d;
        if (fArr == null || fArr.length <= i) {
            int i2 = i + 1;
            float[] fArr2 = new float[i2];
            float[] fArr3 = new float[i2];
            float[] fArr4 = new float[i2];
            float[] fArr5 = new float[i2];
            int[] iArr = new int[i2];
            int[] iArr2 = new int[i2];
            int[] iArr3 = new int[i2];
            float[] fArr6 = this.f4418d;
            if (fArr6 != null) {
                System.arraycopy(fArr6, 0, fArr2, 0, fArr6.length);
                float[] fArr7 = this.e;
                System.arraycopy(fArr7, 0, fArr3, 0, fArr7.length);
                float[] fArr8 = this.f;
                System.arraycopy(fArr8, 0, fArr4, 0, fArr8.length);
                float[] fArr9 = this.g;
                System.arraycopy(fArr9, 0, fArr5, 0, fArr9.length);
                int[] iArr4 = this.h;
                System.arraycopy(iArr4, 0, iArr, 0, iArr4.length);
                int[] iArr5 = this.i;
                System.arraycopy(iArr5, 0, iArr2, 0, iArr5.length);
                int[] iArr6 = this.j;
                System.arraycopy(iArr6, 0, iArr3, 0, iArr6.length);
            }
            this.f4418d = fArr2;
            this.e = fArr3;
            this.f = fArr4;
            this.g = fArr5;
            this.h = iArr;
            this.i = iArr2;
            this.j = iArr3;
        }
    }

    public void b() {
        this.f4417c = -1;
        j();
        VelocityTracker velocityTracker = this.l;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.l = null;
        }
    }

    void d(int i) {
        if (this.f4415a != i) {
            this.f4415a = i;
            this.s.c(i);
            if (i == 0) {
                this.t = null;
            }
        }
    }

    public void e(int i) {
        this.o = i;
    }

    public void f(int i) {
        this.q = i;
    }

    private void c(MotionEvent motionEvent) {
        int pointerCount = motionEvent.getPointerCount();
        for (int i = 0; i < pointerCount; i++) {
            int pointerId = motionEvent.getPointerId(i);
            float x2 = motionEvent.getX(i);
            float y2 = motionEvent.getY(i);
            this.f[pointerId] = x2;
            this.g[pointerId] = y2;
        }
    }

    private int f(int i, int i2) {
        int i3 = i < this.v.getLeft() + this.o ? 1 : 0;
        if (i2 < this.v.getTop() + this.o) {
            i3 |= 4;
        }
        if (i > this.v.getRight() - this.o) {
            i3 |= 2;
        }
        return i2 > this.v.getBottom() - this.o ? i3 | 8 : i3;
    }

    public boolean e(int i, int i2) {
        if (this.u) {
            return a(i, i2, (int) this.l.getXVelocity(this.f4417c), (int) this.l.getYVelocity(this.f4417c), 0);
        }
        throw new IllegalStateException("Cannot settleCapturedViewAt outside of a call to Callback#onViewReleased");
    }

    public void a(Context context, float f) {
        this.f4416b = (int) (ViewConfiguration.get(context).getScaledTouchSlop() * (1.0f / Math.max(0.0f, Math.min(1.0f, f))));
    }

    public boolean d(int i, int i2) {
        return c(i2) && (i & this.h[i2]) != 0;
    }

    private int b(int i, int i2, int i3) {
        int i4;
        if (i == 0) {
            return 0;
        }
        int width = this.v.getWidth();
        float f = width / 2;
        float c2 = f + (c(Math.min(1.0f, Math.abs(i) / width)) * f);
        int abs = Math.abs(i2);
        if (abs > 0) {
            i4 = Math.round(Math.abs(c2 / abs) * 1000.0f) * 4;
        } else {
            i4 = (int) (((Math.abs(i) / i3) + 1.0f) * 256.0f);
        }
        return Math.min(i4, 600);
    }

    public void a(float f) {
        this.m = f;
    }

    public void a(View view, int i) {
        if (view.getParent() == this.v) {
            this.t = view;
            this.f4417c = i;
            this.s.a(view, i);
            d(1);
            return;
        }
        throw new IllegalArgumentException("captureChildView: parameter must be a descendant of the ViewDragHelper's tracked parent view (" + this.v + ")");
    }

    public boolean c(int i) {
        return ((1 << i) & this.k) != 0;
    }

    public boolean c(int i, int i2) {
        return a(this.t, i, i2);
    }

    public void a() {
        b();
        if (this.f4415a == 2) {
            int currX = this.r.getCurrX();
            int currY = this.r.getCurrY();
            this.r.abortAnimation();
            int currX2 = this.r.getCurrX();
            int currY2 = this.r.getCurrY();
            this.s.a(this.t, currX2, currY2, currX2 - currX, currY2 - currY);
        }
        d(0);
    }

    private void b(float f, float f2, int i) {
        h(i);
        float[] fArr = this.f4418d;
        this.f[i] = f;
        fArr[i] = f;
        float[] fArr2 = this.e;
        this.g[i] = f2;
        fArr2[i] = f2;
        this.h[i] = f((int) f, (int) f2);
        this.k |= 1 << i;
    }

    boolean b(View view, int i) {
        if (view == this.t && this.f4417c == i) {
            return true;
        }
        if (view == null || !this.s.b(view, i)) {
            return false;
        }
        this.f4417c = i;
        a(view, i);
        return true;
    }

    public boolean a(View view, int i, int i2, int i3) {
        this.t = view;
        this.f4417c = -1;
        return a(i, i2, 0, 0, i3);
    }

    public boolean b(MotionEvent motionEvent) {
        View b2;
        View b3;
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            b();
        }
        if (this.l == null) {
            this.l = VelocityTracker.obtain();
        }
        this.l.addMovement(motionEvent);
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked == 2) {
                    int pointerCount = motionEvent.getPointerCount();
                    for (int i = 0; i < pointerCount; i++) {
                        int pointerId = motionEvent.getPointerId(i);
                        float x2 = motionEvent.getX(i);
                        float y2 = motionEvent.getY(i);
                        float f = x2 - this.f4418d[pointerId];
                        float f2 = y2 - this.e[pointerId];
                        a(f, f2, pointerId);
                        if (this.f4415a == 1 || ((b2 = b((int) x2, (int) y2)) != null && a(b2, f, f2) && b(b2, pointerId))) {
                            break;
                        }
                    }
                    c(motionEvent);
                } else if (actionMasked != 3) {
                    if (actionMasked == 5) {
                        int pointerId2 = motionEvent.getPointerId(actionIndex);
                        float x3 = motionEvent.getX(actionIndex);
                        float y3 = motionEvent.getY(actionIndex);
                        b(x3, y3, pointerId2);
                        int i2 = this.f4415a;
                        if (i2 == 0) {
                            int i3 = this.h[pointerId2];
                            int i4 = this.q;
                            if ((i3 & i4) != 0) {
                                this.s.b(i3 & i4, pointerId2);
                            }
                        } else if (i2 == 2 && (b3 = b((int) x3, (int) y3)) == this.t) {
                            b(b3, pointerId2);
                        }
                    } else if (actionMasked == 6) {
                        g(motionEvent.getPointerId(actionIndex));
                    }
                }
            }
            b();
        } else {
            float x4 = motionEvent.getX();
            float y4 = motionEvent.getY();
            int pointerId3 = motionEvent.getPointerId(0);
            b(x4, y4, pointerId3);
            View b4 = b((int) x4, (int) y4);
            if (b4 == this.t && this.f4415a == 2) {
                b(b4, pointerId3);
            }
            int i5 = this.h[pointerId3];
            int i6 = this.q;
            if ((i5 & i6) != 0) {
                this.s.b(i5 & i6, pointerId3);
            }
        }
        return this.f4415a == 1;
    }

    private boolean a(int i, int i2, int i3, int i4, int i5) {
        int left = this.t.getLeft();
        int top2 = this.t.getTop();
        int i6 = i - left;
        int i7 = i2 - top2;
        if (i6 == 0 && i7 == 0) {
            this.r.abortAnimation();
            d(0);
            return false;
        }
        if (i5 == 0) {
            i5 = a(this.t, i6, i7, i3, i4);
        }
        this.r.startScroll(left, top2, i6, i7, i5);
        d(2);
        return true;
    }

    private int a(View view, int i, int i2, int i3, int i4) {
        float f;
        float f2;
        float f3;
        float f4;
        int a2 = a(i3, (int) this.n, (int) this.m);
        int a3 = a(i4, (int) this.n, (int) this.m);
        int abs = Math.abs(i);
        int abs2 = Math.abs(i2);
        int abs3 = Math.abs(a2);
        int abs4 = Math.abs(a3);
        int i5 = abs3 + abs4;
        int i6 = abs + abs2;
        if (a2 != 0) {
            f2 = abs3;
            f = i5;
        } else {
            f2 = abs;
            f = i6;
        }
        float f5 = f2 / f;
        if (a3 != 0) {
            f4 = abs4;
            f3 = i5;
        } else {
            f4 = abs2;
            f3 = i6;
        }
        return (int) ((b(i, a2, this.s.a(view)) * f5) + (b(i2, a3, this.s.b(view)) * (f4 / f3)));
    }

    private int a(int i, int i2, int i3) {
        int abs = Math.abs(i);
        if (abs < i2) {
            return 0;
        }
        return abs > i3 ? i > 0 ? i3 : -i3 : i;
    }

    private float a(float f, float f2, float f3) {
        float abs = Math.abs(f);
        if (abs < f2) {
            return 0.0f;
        }
        return abs > f3 ? f > 0.0f ? f3 : -f3 : f;
    }

    public void a(int i, int i2, int i3, int i4) {
        if (this.u) {
            this.r.fling(this.t.getLeft(), this.t.getTop(), (int) this.l.getXVelocity(this.f4417c), (int) this.l.getYVelocity(this.f4417c), i, i3, i2, i4);
            d(2);
            return;
        }
        throw new IllegalStateException("Cannot flingCapturedView outside of a call to Callback#onViewReleased");
    }

    public boolean a(boolean z2) {
        if (this.f4415a == 2) {
            boolean computeScrollOffset = this.r.computeScrollOffset();
            int currX = this.r.getCurrX();
            int currY = this.r.getCurrY();
            int left = currX - this.t.getLeft();
            int top2 = currY - this.t.getTop();
            if (left != 0) {
                this.t.offsetLeftAndRight(left);
            }
            if (top2 != 0) {
                this.t.offsetTopAndBottom(top2);
            }
            if (!(left == 0 && top2 == 0)) {
                this.s.a(this.t, currX, currY, left, top2);
            }
            if (computeScrollOffset && currX == this.r.getFinalX() && currY == this.r.getFinalY()) {
                this.r.abortAnimation();
                computeScrollOffset = this.r.isFinished();
            }
            if (!computeScrollOffset) {
                if (z2) {
                    this.v.post(this.w);
                } else {
                    d(0);
                }
            }
        }
        return this.f4415a == 2;
    }

    private void a(float f, float f2) {
        this.u = true;
        this.s.a(this.t, f, f2);
        this.u = false;
        if (this.f4415a == 1) {
            d(0);
        }
    }

    public boolean b(int i) {
        int length = this.h.length;
        for (int i2 = 0; i2 < length; i2++) {
            if (d(i, i2)) {
                return true;
            }
        }
        return false;
    }

    private void b(int i, int i2, int i3, int i4) {
        int left = this.t.getLeft();
        int top2 = this.t.getTop();
        if (i3 != 0) {
            i = this.s.a(this.t, i, i3);
            this.t.offsetLeftAndRight(i - left);
        }
        if (i4 != 0) {
            i2 = this.s.b(this.t, i2, i4);
            this.t.offsetTopAndBottom(i2 - top2);
        }
        if (i3 != 0 || i4 != 0) {
            this.s.a(this.t, i, i2, i - left, i2 - top2);
        }
    }

    protected boolean a(View view, boolean z2, int i, int i2, int i3, int i4) {
        int i5;
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int scrollX = view.getScrollX();
            int scrollY = view.getScrollY();
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = viewGroup.getChildAt(childCount);
                int i6 = i3 + scrollX;
                if (i6 >= childAt.getLeft() && i6 < childAt.getRight() && (i5 = i4 + scrollY) >= childAt.getTop() && i5 < childAt.getBottom() && a(childAt, true, i, i2, i6 - childAt.getLeft(), i5 - childAt.getTop())) {
                    return true;
                }
            }
        }
        return z2 && (view.canScrollHorizontally(-i) || view.canScrollVertically(-i2));
    }

    public View b(int i, int i2) {
        for (int childCount = this.v.getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = this.v.getChildAt(this.s.a(childCount));
            if (i >= childAt.getLeft() && i < childAt.getRight() && i2 >= childAt.getTop() && i2 < childAt.getBottom()) {
                return childAt;
            }
        }
        return null;
    }

    public void a(MotionEvent motionEvent) {
        int i;
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            b();
        }
        if (this.l == null) {
            this.l = VelocityTracker.obtain();
        }
        this.l.addMovement(motionEvent);
        int i2 = 0;
        if (actionMasked == 0) {
            float x2 = motionEvent.getX();
            float y2 = motionEvent.getY();
            int pointerId = motionEvent.getPointerId(0);
            View b2 = b((int) x2, (int) y2);
            b(x2, y2, pointerId);
            b(b2, pointerId);
            int i3 = this.h[pointerId];
            int i4 = this.q;
            if ((i3 & i4) != 0) {
                this.s.b(i3 & i4, pointerId);
            }
        } else if (actionMasked == 1) {
            if (this.f4415a == 1) {
                k();
            }
            b();
        } else if (actionMasked != 2) {
            if (actionMasked == 3) {
                if (this.f4415a == 1) {
                    a(0.0f, 0.0f);
                }
                b();
            } else if (actionMasked == 5) {
                int pointerId2 = motionEvent.getPointerId(actionIndex);
                float x3 = motionEvent.getX(actionIndex);
                float y3 = motionEvent.getY(actionIndex);
                b(x3, y3, pointerId2);
                if (this.f4415a == 0) {
                    b(b((int) x3, (int) y3), pointerId2);
                    int i5 = this.h[pointerId2];
                    int i6 = this.q;
                    if ((i5 & i6) != 0) {
                        this.s.b(i5 & i6, pointerId2);
                    }
                } else if (c((int) x3, (int) y3)) {
                    b(this.t, pointerId2);
                }
            } else if (actionMasked == 6) {
                int pointerId3 = motionEvent.getPointerId(actionIndex);
                if (this.f4415a == 1 && pointerId3 == this.f4417c) {
                    int pointerCount = motionEvent.getPointerCount();
                    while (true) {
                        if (i2 >= pointerCount) {
                            i = -1;
                            break;
                        }
                        int pointerId4 = motionEvent.getPointerId(i2);
                        if (pointerId4 != this.f4417c) {
                            View b3 = b((int) motionEvent.getX(i2), (int) motionEvent.getY(i2));
                            View view = this.t;
                            if (b3 == view && b(view, pointerId4)) {
                                i = this.f4417c;
                                break;
                            }
                        }
                        i2++;
                    }
                    if (i == -1) {
                        k();
                    }
                }
                g(pointerId3);
            }
        } else if (this.f4415a == 1) {
            int findPointerIndex = motionEvent.findPointerIndex(this.f4417c);
            float x4 = motionEvent.getX(findPointerIndex);
            float y4 = motionEvent.getY(findPointerIndex);
            float[] fArr = this.f;
            int i7 = this.f4417c;
            int i8 = (int) (x4 - fArr[i7]);
            int i9 = (int) (y4 - this.g[i7]);
            b(this.t.getLeft() + i8, this.t.getTop() + i9, i8, i9);
            c(motionEvent);
        } else {
            int pointerCount2 = motionEvent.getPointerCount();
            while (i2 < pointerCount2) {
                int pointerId5 = motionEvent.getPointerId(i2);
                float x5 = motionEvent.getX(i2);
                float y5 = motionEvent.getY(i2);
                float f = x5 - this.f4418d[pointerId5];
                float f2 = y5 - this.e[pointerId5];
                a(f, f2, pointerId5);
                if (this.f4415a != 1) {
                    View b4 = b((int) x5, (int) y5);
                    if (a(b4, f, f2) && b(b4, pointerId5)) {
                        break;
                    }
                    i2++;
                } else {
                    break;
                }
            }
            c(motionEvent);
        }
    }

    private void a(float f, float f2, int i) {
        int i2 = 1;
        if (!a(f, f2, i, 1)) {
            i2 = 0;
        }
        if (a(f2, f, i, 4)) {
            i2 |= 4;
        }
        if (a(f, f2, i, 2)) {
            i2 |= 2;
        }
        if (a(f2, f, i, 8)) {
            i2 |= 8;
        }
        if (i2 != 0) {
            int[] iArr = this.i;
            iArr[i] = iArr[i] | i2;
            this.s.a(i2, i);
        }
    }

    private boolean a(float f, float f2, int i, int i2) {
        float abs = Math.abs(f);
        float abs2 = Math.abs(f2);
        if ((this.h[i] & i2) != i2 || (this.q & i2) == 0 || (this.j[i] & i2) == i2 || (this.i[i] & i2) == i2) {
            return false;
        }
        int i3 = this.f4416b;
        if (abs <= i3 && abs2 <= i3) {
            return false;
        }
        if (abs >= abs2 * 0.5f || !this.s.b(i2)) {
            return (this.i[i] & i2) == 0 && abs > ((float) this.f4416b);
        }
        int[] iArr = this.j;
        iArr[i] = iArr[i] | i2;
        return false;
    }

    private boolean a(View view, float f, float f2) {
        if (view == null) {
            return false;
        }
        boolean z2 = this.s.a(view) > 0;
        boolean z3 = this.s.b(view) > 0;
        if (!z2 || !z3) {
            return z2 ? Math.abs(f) > ((float) this.f4416b) : z3 && Math.abs(f2) > ((float) this.f4416b);
        }
        int i = this.f4416b;
        return (f * f) + (f2 * f2) > ((float) (i * i));
    }

    public boolean a(int i) {
        int length = this.f4418d.length;
        for (int i2 = 0; i2 < length; i2++) {
            if (a(i, i2)) {
                return true;
            }
        }
        return false;
    }

    public boolean a(int i, int i2) {
        if (!c(i2)) {
            return false;
        }
        boolean z2 = (i & 1) == 1;
        boolean z3 = (i & 2) == 2;
        float f = this.f[i2] - this.f4418d[i2];
        float f2 = this.g[i2] - this.e[i2];
        if (!z2 || !z3) {
            return z2 ? Math.abs(f) > ((float) this.f4416b) : z3 && Math.abs(f2) > ((float) this.f4416b);
        }
        int i3 = this.f4416b;
        return (f * f) + (f2 * f2) > ((float) (i3 * i3));
    }

    public boolean a(View view, int i, int i2) {
        return view != null && i >= view.getLeft() && i < view.getRight() && i2 >= view.getTop() && i2 < view.getBottom();
    }
}
