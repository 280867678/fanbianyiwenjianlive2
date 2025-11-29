package androidx.customview.a;

import android.content.Context;
import android.util.Log;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.widget.OverScroller;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.Px;
import androidx.core.view.ViewCompat;
import java.util.Arrays;

/* compiled from: ViewDragHelper.java */
/* loaded from: classes.dex */
public class c {
    public static final int A = 2;
    public static final int B = 1;
    public static final int C = 2;
    public static final int D = 4;
    public static final int E = 8;
    public static final int F = 15;
    public static final int G = 1;
    public static final int H = 2;
    public static final int I = 3;
    private static final int J = 20;
    private static final int K = 256;
    private static final int L = 600;
    private static final Interpolator M = new a();
    private static final String w = "ViewDragHelper";
    public static final int x = -1;
    public static final int y = 0;
    public static final int z = 1;

    /* renamed from: a  reason: collision with root package name */
    private int f1236a;

    /* renamed from: b  reason: collision with root package name */
    private int f1237b;

    /* renamed from: d  reason: collision with root package name */
    private float[] f1239d;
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
    private OverScroller q;
    private final AbstractC0039c r;
    private View s;
    private boolean t;
    private final ViewGroup u;

    /* renamed from: c  reason: collision with root package name */
    private int f1238c = -1;
    private final Runnable v = new b();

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
            c.this.d(0);
        }
    }

    /* compiled from: ViewDragHelper.java */
    /* renamed from: androidx.customview.a.c$c  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static abstract class AbstractC0039c {
        public int a(int i) {
            return i;
        }

        public int a(@NonNull View view) {
            return 0;
        }

        public int a(@NonNull View view, int i, int i2) {
            return 0;
        }

        public void a(int i, int i2) {
        }

        public void a(@NonNull View view, float f, float f2) {
        }

        public void a(@NonNull View view, int i) {
        }

        public void a(@NonNull View view, int i, int i2, @Px int i3, @Px int i4) {
        }

        public int b(@NonNull View view) {
            return 0;
        }

        public int b(@NonNull View view, int i, int i2) {
            return 0;
        }

        public void b(int i, int i2) {
        }

        public boolean b(int i) {
            return false;
        }

        public abstract boolean b(@NonNull View view, int i);

        public void c(int i) {
        }
    }

    private c(@NonNull Context context, @NonNull ViewGroup viewGroup, @NonNull AbstractC0039c cVar) {
        if (viewGroup == null) {
            throw new IllegalArgumentException("Parent view may not be null");
        } else if (cVar != null) {
            this.u = viewGroup;
            this.r = cVar;
            ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
            this.o = (int) ((context.getResources().getDisplayMetrics().density * 20.0f) + 0.5f);
            this.f1237b = viewConfiguration.getScaledTouchSlop();
            this.m = viewConfiguration.getScaledMaximumFlingVelocity();
            this.n = viewConfiguration.getScaledMinimumFlingVelocity();
            this.q = new OverScroller(context, M);
        } else {
            throw new IllegalArgumentException("Callback may not be null");
        }
    }

    public static c a(@NonNull ViewGroup viewGroup, @NonNull AbstractC0039c cVar) {
        return new c(viewGroup.getContext(), viewGroup, cVar);
    }

    private void i() {
        float[] fArr = this.f1239d;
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

    private void j() {
        this.l.computeCurrentVelocity(1000, this.m);
        a(a(this.l.getXVelocity(this.f1238c), this.n, this.m), a(this.l.getYVelocity(this.f1238c), this.n, this.m));
    }

    public void b() {
        this.f1238c = -1;
        i();
        VelocityTracker velocityTracker = this.l;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.l = null;
        }
    }

    public int c() {
        return this.f1238c;
    }

    @Nullable
    public View d() {
        return this.s;
    }

    public void e(int i) {
        this.p = i;
    }

    public float f() {
        return this.n;
    }

    @Px
    public int g() {
        return this.f1237b;
    }

    public int h() {
        return this.f1236a;
    }

    public static c a(@NonNull ViewGroup viewGroup, float f, @NonNull AbstractC0039c cVar) {
        c a2 = a(viewGroup, cVar);
        a2.f1237b = (int) (a2.f1237b * (1.0f / f));
        return a2;
    }

    private boolean c(int i, int i2, int i3, int i4) {
        int left = this.s.getLeft();
        int top2 = this.s.getTop();
        int i5 = i - left;
        int i6 = i2 - top2;
        if (i5 == 0 && i6 == 0) {
            this.q.abortAnimation();
            d(0);
            return false;
        }
        this.q.startScroll(left, top2, i5, i6, a(this.s, i5, i6, i3, i4));
        d(2);
        return true;
    }

    private void f(int i) {
        if (this.f1239d != null && c(i)) {
            this.f1239d[i] = 0.0f;
            this.e[i] = 0.0f;
            this.f[i] = 0.0f;
            this.g[i] = 0.0f;
            this.h[i] = 0;
            this.i[i] = 0;
            this.j[i] = 0;
            this.k = (~(1 << i)) & this.k;
        }
    }

    private void g(int i) {
        float[] fArr = this.f1239d;
        if (fArr == null || fArr.length <= i) {
            int i2 = i + 1;
            float[] fArr2 = new float[i2];
            float[] fArr3 = new float[i2];
            float[] fArr4 = new float[i2];
            float[] fArr5 = new float[i2];
            int[] iArr = new int[i2];
            int[] iArr2 = new int[i2];
            int[] iArr3 = new int[i2];
            float[] fArr6 = this.f1239d;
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
            this.f1239d = fArr2;
            this.e = fArr3;
            this.f = fArr4;
            this.g = fArr5;
            this.h = iArr;
            this.i = iArr2;
            this.j = iArr3;
        }
    }

    private boolean h(int i) {
        if (c(i)) {
            return true;
        }
        Log.e(w, "Ignoring pointerId=" + i + " because ACTION_DOWN was not received for this pointer before ACTION_MOVE. It likely happened because  ViewDragHelper did not receive all the events in the event stream.");
        return false;
    }

    void d(int i) {
        this.u.removeCallbacks(this.v);
        if (this.f1236a != i) {
            this.f1236a = i;
            this.r.c(i);
            if (this.f1236a == 0) {
                this.s = null;
            }
        }
    }

    @Px
    public int e() {
        return this.o;
    }

    public boolean e(int i, int i2) {
        if (this.t) {
            return c(i, i2, (int) this.l.getXVelocity(this.f1238c), (int) this.l.getYVelocity(this.f1238c));
        }
        throw new IllegalStateException("Cannot settleCapturedViewAt outside of a call to Callback#onViewReleased");
    }

    public void a(float f) {
        this.n = f;
    }

    public void a(@NonNull View view, int i) {
        if (view.getParent() == this.u) {
            this.s = view;
            this.f1238c = i;
            this.r.a(view, i);
            d(1);
            return;
        }
        throw new IllegalArgumentException("captureChildView: parameter must be a descendant of the ViewDragHelper's tracked parent view (" + this.u + ")");
    }

    public boolean b(@NonNull View view, int i, int i2) {
        this.s = view;
        this.f1238c = -1;
        boolean c2 = c(i, i2, 0, 0);
        if (!c2 && this.f1236a == 0 && this.s != null) {
            this.s = null;
        }
        return c2;
    }

    public boolean d(int i, int i2) {
        return c(i2) && (i & this.h[i2]) != 0;
    }

    private void c(MotionEvent motionEvent) {
        int pointerCount = motionEvent.getPointerCount();
        for (int i = 0; i < pointerCount; i++) {
            int pointerId = motionEvent.getPointerId(i);
            if (h(pointerId)) {
                float x2 = motionEvent.getX(i);
                float y2 = motionEvent.getY(i);
                this.f[pointerId] = x2;
                this.g[pointerId] = y2;
            }
        }
    }

    private int b(int i, int i2, int i3) {
        int i4;
        if (i == 0) {
            return 0;
        }
        int width = this.u.getWidth();
        float f = width / 2;
        float b2 = f + (b(Math.min(1.0f, Math.abs(i) / width)) * f);
        int abs = Math.abs(i2);
        if (abs > 0) {
            i4 = Math.round(Math.abs(b2 / abs) * 1000.0f) * 4;
        } else {
            i4 = (int) (((Math.abs(i) / i3) + 1.0f) * 256.0f);
        }
        return Math.min(i4, 600);
    }

    private int f(int i, int i2) {
        int i3 = i < this.u.getLeft() + this.o ? 1 : 0;
        if (i2 < this.u.getTop() + this.o) {
            i3 |= 4;
        }
        if (i > this.u.getRight() - this.o) {
            i3 |= 2;
        }
        return i2 > this.u.getBottom() - this.o ? i3 | 8 : i3;
    }

    public void a() {
        b();
        if (this.f1236a == 2) {
            int currX = this.q.getCurrX();
            int currY = this.q.getCurrY();
            this.q.abortAnimation();
            int currX2 = this.q.getCurrX();
            int currY2 = this.q.getCurrY();
            this.r.a(this.s, currX2, currY2, currX2 - currX, currY2 - currY);
        }
        d(0);
    }

    public boolean c(int i) {
        return ((1 << i) & this.k) != 0;
    }

    public boolean c(int i, int i2) {
        return a(this.s, i, i2);
    }

    private float b(float f) {
        return (float) Math.sin((f - 0.5f) * 0.47123894f);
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
        return (int) ((b(i, a2, this.r.a(view)) * f5) + (b(i2, a3, this.r.b(view)) * (f4 / f3)));
    }

    private void b(float f, float f2, int i) {
        g(i);
        float[] fArr = this.f1239d;
        this.f[i] = f;
        fArr[i] = f;
        float[] fArr2 = this.e;
        this.g[i] = f2;
        fArr2[i] = f2;
        this.h[i] = f((int) f, (int) f2);
        this.k |= 1 << i;
    }

    boolean b(View view, int i) {
        if (view == this.s && this.f1238c == i) {
            return true;
        }
        if (view == null || !this.r.b(view, i)) {
            return false;
        }
        this.f1238c = i;
        a(view, i);
        return true;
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

    /* JADX WARN: Code restructure failed: missing block: B:47:0x00dd, code lost:
        if (r12 != r11) goto L_0x00e6;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean b(@androidx.annotation.NonNull android.view.MotionEvent r17) {
        /*
            Method dump skipped, instructions count: 315
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.customview.a.c.b(android.view.MotionEvent):boolean");
    }

    public void a(int i, int i2, int i3, int i4) {
        if (this.t) {
            this.q.fling(this.s.getLeft(), this.s.getTop(), (int) this.l.getXVelocity(this.f1238c), (int) this.l.getYVelocity(this.f1238c), i, i3, i2, i4);
            d(2);
            return;
        }
        throw new IllegalStateException("Cannot flingCapturedView outside of a call to Callback#onViewReleased");
    }

    public boolean a(boolean z2) {
        if (this.f1236a == 2) {
            boolean computeScrollOffset = this.q.computeScrollOffset();
            int currX = this.q.getCurrX();
            int currY = this.q.getCurrY();
            int left = currX - this.s.getLeft();
            int top2 = currY - this.s.getTop();
            if (left != 0) {
                ViewCompat.g(this.s, left);
            }
            if (top2 != 0) {
                ViewCompat.h(this.s, top2);
            }
            if (!(left == 0 && top2 == 0)) {
                this.r.a(this.s, currX, currY, left, top2);
            }
            if (computeScrollOffset && currX == this.q.getFinalX() && currY == this.q.getFinalY()) {
                this.q.abortAnimation();
                computeScrollOffset = false;
            }
            if (!computeScrollOffset) {
                if (z2) {
                    this.u.post(this.v);
                } else {
                    d(0);
                }
            }
        }
        return this.f1236a == 2;
    }

    private void a(float f, float f2) {
        this.t = true;
        this.r.a(this.s, f, f2);
        this.t = false;
        if (this.f1236a == 1) {
            d(0);
        }
    }

    protected boolean a(@NonNull View view, boolean z2, int i, int i2, int i3, int i4) {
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

    public void a(@NonNull MotionEvent motionEvent) {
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
            int i4 = this.p;
            if ((i3 & i4) != 0) {
                this.r.b(i3 & i4, pointerId);
            }
        } else if (actionMasked == 1) {
            if (this.f1236a == 1) {
                j();
            }
            b();
        } else if (actionMasked != 2) {
            if (actionMasked == 3) {
                if (this.f1236a == 1) {
                    a(0.0f, 0.0f);
                }
                b();
            } else if (actionMasked == 5) {
                int pointerId2 = motionEvent.getPointerId(actionIndex);
                float x3 = motionEvent.getX(actionIndex);
                float y3 = motionEvent.getY(actionIndex);
                b(x3, y3, pointerId2);
                if (this.f1236a == 0) {
                    b(b((int) x3, (int) y3), pointerId2);
                    int i5 = this.h[pointerId2];
                    int i6 = this.p;
                    if ((i5 & i6) != 0) {
                        this.r.b(i5 & i6, pointerId2);
                    }
                } else if (c((int) x3, (int) y3)) {
                    b(this.s, pointerId2);
                }
            } else if (actionMasked == 6) {
                int pointerId3 = motionEvent.getPointerId(actionIndex);
                if (this.f1236a == 1 && pointerId3 == this.f1238c) {
                    int pointerCount = motionEvent.getPointerCount();
                    while (true) {
                        if (i2 >= pointerCount) {
                            i = -1;
                            break;
                        }
                        int pointerId4 = motionEvent.getPointerId(i2);
                        if (pointerId4 != this.f1238c) {
                            View b3 = b((int) motionEvent.getX(i2), (int) motionEvent.getY(i2));
                            View view = this.s;
                            if (b3 == view && b(view, pointerId4)) {
                                i = this.f1238c;
                                break;
                            }
                        }
                        i2++;
                    }
                    if (i == -1) {
                        j();
                    }
                }
                f(pointerId3);
            }
        } else if (this.f1236a != 1) {
            int pointerCount2 = motionEvent.getPointerCount();
            while (i2 < pointerCount2) {
                int pointerId5 = motionEvent.getPointerId(i2);
                if (h(pointerId5)) {
                    float x4 = motionEvent.getX(i2);
                    float y4 = motionEvent.getY(i2);
                    float f = x4 - this.f1239d[pointerId5];
                    float f2 = y4 - this.e[pointerId5];
                    a(f, f2, pointerId5);
                    if (this.f1236a != 1) {
                        View b4 = b((int) x4, (int) y4);
                        if (a(b4, f, f2) && b(b4, pointerId5)) {
                            break;
                        }
                    } else {
                        break;
                    }
                }
                i2++;
            }
            c(motionEvent);
        } else if (h(this.f1238c)) {
            int findPointerIndex = motionEvent.findPointerIndex(this.f1238c);
            float x5 = motionEvent.getX(findPointerIndex);
            float y5 = motionEvent.getY(findPointerIndex);
            float[] fArr = this.f;
            int i7 = this.f1238c;
            int i8 = (int) (x5 - fArr[i7]);
            int i9 = (int) (y5 - this.g[i7]);
            b(this.s.getLeft() + i8, this.s.getTop() + i9, i8, i9);
            c(motionEvent);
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
        int left = this.s.getLeft();
        int top2 = this.s.getTop();
        if (i3 != 0) {
            i = this.r.a(this.s, i, i3);
            ViewCompat.g(this.s, i - left);
        }
        if (i4 != 0) {
            i2 = this.r.b(this.s, i2, i4);
            ViewCompat.h(this.s, i2 - top2);
        }
        if (i3 != 0 || i4 != 0) {
            this.r.a(this.s, i, i2, i - left, i2 - top2);
        }
    }

    @Nullable
    public View b(int i, int i2) {
        for (int childCount = this.u.getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = this.u.getChildAt(this.r.a(childCount));
            if (i >= childAt.getLeft() && i < childAt.getRight() && i2 >= childAt.getTop() && i2 < childAt.getBottom()) {
                return childAt;
            }
        }
        return null;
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
            this.r.a(i2, i);
        }
    }

    private boolean a(float f, float f2, int i, int i2) {
        float abs = Math.abs(f);
        float abs2 = Math.abs(f2);
        if ((this.h[i] & i2) != i2 || (this.p & i2) == 0 || (this.j[i] & i2) == i2 || (this.i[i] & i2) == i2) {
            return false;
        }
        int i3 = this.f1237b;
        if (abs <= i3 && abs2 <= i3) {
            return false;
        }
        if (abs >= abs2 * 0.5f || !this.r.b(i2)) {
            return (this.i[i] & i2) == 0 && abs > ((float) this.f1237b);
        }
        int[] iArr = this.j;
        iArr[i] = iArr[i] | i2;
        return false;
    }

    private boolean a(View view, float f, float f2) {
        if (view == null) {
            return false;
        }
        boolean z2 = this.r.a(view) > 0;
        boolean z3 = this.r.b(view) > 0;
        if (!z2 || !z3) {
            return z2 ? Math.abs(f) > ((float) this.f1237b) : z3 && Math.abs(f2) > ((float) this.f1237b);
        }
        int i = this.f1237b;
        return (f * f) + (f2 * f2) > ((float) (i * i));
    }

    public boolean a(int i) {
        int length = this.f1239d.length;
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
        float f = this.f[i2] - this.f1239d[i2];
        float f2 = this.g[i2] - this.e[i2];
        if (!z2 || !z3) {
            return z2 ? Math.abs(f) > ((float) this.f1237b) : z3 && Math.abs(f2) > ((float) this.f1237b);
        }
        int i3 = this.f1237b;
        return (f * f) + (f2 * f2) > ((float) (i3 * i3));
    }

    public boolean a(@Nullable View view, int i, int i2) {
        return view != null && i >= view.getLeft() && i < view.getRight() && i2 >= view.getTop() && i2 < view.getBottom();
    }
}
