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
/* renamed from: com.github.anzewei.parallaxbacklayout.d */
/* loaded from: classes.dex */
public class C2407d {

    /* renamed from: M */
    private static final Interpolator f14962M = new Interpolator() { // from class: com.github.anzewei.parallaxbacklayout.d.1
        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f) {
            float f2 = f - 1.0f;
            return (f2 * f2 * f2 * f2 * f2) + 1.0f;
        }
    };

    /* renamed from: a */
    public static final int f14963a = -1;

    /* renamed from: b */
    public static final int f14964b = 0;

    /* renamed from: c */
    public static final int f14965c = 1;

    /* renamed from: d */
    public static final int f14966d = 2;

    /* renamed from: e */
    public static final int f14967e = 1;

    /* renamed from: f */
    public static final int f14968f = 2;

    /* renamed from: g */
    public static final int f14969g = 4;

    /* renamed from: h */
    public static final int f14970h = 8;

    /* renamed from: i */
    public static final int f14971i = 15;

    /* renamed from: j */
    public static final int f14972j = 1;

    /* renamed from: k */
    public static final int f14973k = 2;

    /* renamed from: l */
    public static final int f14974l = 3;

    /* renamed from: m */
    public static final int f14975m = 20;

    /* renamed from: n */
    private static final String f14976n = "ViewDragHelper";

    /* renamed from: o */
    private static final int f14977o = 256;

    /* renamed from: p */
    private static final int f14978p = 600;

    /* renamed from: A */
    private int f14979A;

    /* renamed from: B */
    private VelocityTracker f14980B;

    /* renamed from: C */
    private float f14981C;

    /* renamed from: D */
    private float f14982D;

    /* renamed from: E */
    private int f14983E;

    /* renamed from: F */
    private int f14984F;

    /* renamed from: G */
    private int f14985G;

    /* renamed from: H */
    private Scroller f14986H;

    /* renamed from: I */
    private final AbstractC2410a f14987I;

    /* renamed from: J */
    private View f14988J;

    /* renamed from: K */
    private boolean f14989K;

    /* renamed from: L */
    private final ViewGroup f14990L;

    /* renamed from: q */
    private int f14992q;

    /* renamed from: r */
    private int f14993r;

    /* renamed from: t */
    private float[] f14995t;

    /* renamed from: u */
    private float[] f14996u;

    /* renamed from: v */
    private float[] f14997v;

    /* renamed from: w */
    private float[] f14998w;

    /* renamed from: x */
    private int[] f14999x;

    /* renamed from: y */
    private int[] f15000y;

    /* renamed from: z */
    private int[] f15001z;

    /* renamed from: s */
    private int f14994s = -1;

    /* renamed from: N */
    private final Runnable f14991N = new Runnable() { // from class: com.github.anzewei.parallaxbacklayout.d.2
        @Override // java.lang.Runnable
        public void run() {
            C2407d.this.m26463d(0);
        }
    };

    /* compiled from: ViewDragHelper.java */
    /* renamed from: com.github.anzewei.parallaxbacklayout.d$a */
    /* loaded from: classes.dex */
    public static abstract class AbstractC2410a {
        /* renamed from: a */
        public int mo26423a(View view) {
            return 0;
        }

        /* renamed from: a */
        public int mo26421a(View view, int i, int i2) {
            return 0;
        }

        /* renamed from: a */
        public void mo26424a(int i) {
        }

        /* renamed from: a */
        public void m26448a(int i, int i2) {
        }

        /* renamed from: a */
        public void mo26422a(View view, float f, float f2) {
        }

        /* renamed from: a */
        public void m26447a(View view, int i) {
        }

        /* renamed from: a */
        public void mo26420a(View view, int i, int i2, int i3, int i4) {
        }

        /* renamed from: b */
        public int mo26419b(View view) {
            return 0;
        }

        /* renamed from: b */
        public int mo26417b(View view, int i, int i2) {
            return 0;
        }

        /* renamed from: b */
        public void m26445b(int i, int i2) {
        }

        /* renamed from: b */
        public boolean m26446b(int i) {
            return false;
        }

        /* renamed from: b */
        public abstract boolean mo26418b(View view, int i);

        /* renamed from: c */
        public int m26444c(int i) {
            return i;
        }
    }

    /* renamed from: a */
    public int m26500a() {
        return this.f14984F;
    }

    /* renamed from: a */
    public static C2407d m26480a(ViewGroup viewGroup, AbstractC2410a aVar) {
        return new C2407d(viewGroup.getContext(), viewGroup, aVar);
    }

    /* renamed from: a */
    public static C2407d m26481a(ViewGroup viewGroup, float f, AbstractC2410a aVar) {
        C2407d a = m26480a(viewGroup, aVar);
        a.f14993r = (int) (a.f14993r * (1.0f / f));
        return a;
    }

    private C2407d(Context context, ViewGroup viewGroup, AbstractC2410a aVar) {
        if (viewGroup == null) {
            throw new IllegalArgumentException("Parent view may not be null");
        } else if (aVar != null) {
            this.f14990L = viewGroup;
            this.f14987I = aVar;
            ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
            this.f14983E = (int) ((context.getResources().getDisplayMetrics().density * 20.0f) + 0.5f);
            this.f14984F = this.f14983E;
            this.f14993r = viewConfiguration.getScaledTouchSlop();
            this.f14981C = viewConfiguration.getScaledMaximumFlingVelocity();
            this.f14982D = viewConfiguration.getScaledMinimumFlingVelocity();
            this.f14986H = new Scroller(context, f14962M);
        } else {
            throw new IllegalArgumentException("Callback may not be null");
        }
    }

    /* renamed from: a */
    public void m26489a(Context context, float f) {
        this.f14993r = (int) (ViewConfiguration.get(context).getScaledTouchSlop() * (1.0f / Math.max(0.0f, Math.min(1.0f, f))));
    }

    /* renamed from: a */
    public void m26499a(float f) {
        this.f14982D = f;
    }

    /* renamed from: b */
    public void m26477b(float f) {
        this.f14981C = f;
    }

    /* renamed from: b */
    public float m26478b() {
        return this.f14982D;
    }

    /* renamed from: c */
    public int m26469c() {
        return this.f14992q;
    }

    /* renamed from: a */
    public void m26494a(int i) {
        this.f14985G = i;
    }

    /* renamed from: d */
    public int m26464d() {
        return this.f14983E;
    }

    /* renamed from: b */
    public void m26475b(int i) {
        this.f14983E = i;
    }

    /* renamed from: a */
    public void m26486a(View view, int i) {
        if (view.getParent() == this.f14990L) {
            this.f14988J = view;
            this.f14994s = i;
            this.f14987I.m26447a(view, i);
            m26463d(1);
            return;
        }
        throw new IllegalArgumentException("captureChildView: parameter must be a descendant of the ViewDragHelper's tracked parent view (" + this.f14990L + ")");
    }

    /* renamed from: e */
    public View m26461e() {
        return this.f14988J;
    }

    /* renamed from: f */
    public int m26458f() {
        return this.f14994s;
    }

    /* renamed from: g */
    public int m26455g() {
        return this.f14993r;
    }

    /* renamed from: h */
    public void m26453h() {
        this.f14994s = -1;
        m26450j();
        VelocityTracker velocityTracker = this.f14980B;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f14980B = null;
        }
    }

    /* renamed from: i */
    public void m26451i() {
        m26453h();
        if (this.f14992q == 2) {
            int currX = this.f14986H.getCurrX();
            int currY = this.f14986H.getCurrY();
            this.f14986H.abortAnimation();
            int currX2 = this.f14986H.getCurrX();
            int currY2 = this.f14986H.getCurrY();
            this.f14987I.mo26420a(this.f14988J, currX2, currY2, currX2 - currX, currY2 - currY);
        }
        m26463d(0);
    }

    /* renamed from: a */
    public boolean m26484a(View view, int i, int i2, int i3) {
        this.f14988J = view;
        this.f14994s = -1;
        return m26490a(i, i2, 0, 0, i3);
    }

    /* renamed from: a */
    public boolean m26493a(int i, int i2) {
        if (this.f14989K) {
            return m26490a(i, i2, (int) this.f14980B.getXVelocity(this.f14994s), (int) this.f14980B.getYVelocity(this.f14994s), 0);
        }
        throw new IllegalStateException("Cannot settleCapturedViewAt outside of a call to Callback#onViewReleased");
    }

    /* renamed from: a */
    private boolean m26490a(int i, int i2, int i3, int i4, int i5) {
        int left = this.f14988J.getLeft();
        int top2 = this.f14988J.getTop();
        int i6 = i - left;
        int i7 = i2 - top2;
        if (i6 == 0 && i7 == 0) {
            this.f14986H.abortAnimation();
            m26463d(0);
            return false;
        }
        this.f14986H.startScroll(left, top2, i6, i7, i5 == 0 ? m26483a(this.f14988J, i6, i7, i3, i4) : i5);
        m26463d(2);
        return true;
    }

    /* renamed from: a */
    private int m26483a(View view, int i, int i2, int i3, int i4) {
        float f;
        float f2;
        float f3;
        float f4;
        int b = m26473b(i3, (int) this.f14982D, (int) this.f14981C);
        int b2 = m26473b(i4, (int) this.f14982D, (int) this.f14981C);
        int abs = Math.abs(i);
        int abs2 = Math.abs(i2);
        int abs3 = Math.abs(b);
        int abs4 = Math.abs(b2);
        int i5 = abs3 + abs4;
        int i6 = abs + abs2;
        if (b != 0) {
            f2 = abs3;
            f = i5;
        } else {
            f2 = abs;
            f = i6;
        }
        float f5 = f2 / f;
        if (b2 != 0) {
            f4 = abs4;
            f3 = i5;
        } else {
            f4 = abs2;
            f3 = i6;
        }
        return (int) ((m26492a(i, b, this.f14987I.mo26423a(view)) * f5) + (m26492a(i2, b2, this.f14987I.mo26419b(view)) * (f4 / f3)));
    }

    /* renamed from: a */
    private int m26492a(int i, int i2, int i3) {
        int i4;
        if (i == 0) {
            return 0;
        }
        int width = this.f14990L.getWidth();
        float f = width / 2;
        float c = f + (m26468c(Math.min(1.0f, Math.abs(i) / width)) * f);
        int abs = Math.abs(i2);
        if (abs > 0) {
            i4 = Math.round(Math.abs(c / abs) * 1000.0f) * 4;
        } else {
            i4 = (int) (((Math.abs(i) / i3) + 1.0f) * 256.0f);
        }
        return Math.min(i4, 600);
    }

    /* renamed from: b */
    private int m26473b(int i, int i2, int i3) {
        int abs = Math.abs(i);
        if (abs < i2) {
            return 0;
        }
        return abs > i3 ? i > 0 ? i3 : -i3 : i;
    }

    /* renamed from: a */
    private float m26497a(float f, float f2, float f3) {
        float abs = Math.abs(f);
        if (abs < f2) {
            return 0.0f;
        }
        return abs > f3 ? f > 0.0f ? f3 : -f3 : f;
    }

    /* renamed from: c */
    private float m26468c(float f) {
        return (float) Math.sin((float) ((f - 0.5f) * 0.4712389167638204d));
    }

    /* renamed from: a */
    public void m26491a(int i, int i2, int i3, int i4) {
        if (this.f14989K) {
            this.f14986H.fling(this.f14988J.getLeft(), this.f14988J.getTop(), (int) this.f14980B.getXVelocity(this.f14994s), (int) this.f14980B.getYVelocity(this.f14994s), i, i3, i2, i4);
            m26463d(2);
            return;
        }
        throw new IllegalStateException("Cannot flingCapturedView outside of a call to Callback#onViewReleased");
    }

    /* renamed from: a */
    public boolean m26479a(boolean z) {
        if (this.f14992q == 2) {
            boolean computeScrollOffset = this.f14986H.computeScrollOffset();
            int currX = this.f14986H.getCurrX();
            int currY = this.f14986H.getCurrY();
            int left = currX - this.f14988J.getLeft();
            int top2 = currY - this.f14988J.getTop();
            if (left != 0) {
                this.f14988J.offsetLeftAndRight(left);
            }
            if (top2 != 0) {
                this.f14988J.offsetTopAndBottom(top2);
            }
            if (!(left == 0 && top2 == 0)) {
                this.f14987I.mo26420a(this.f14988J, currX, currY, left, top2);
            }
            if (computeScrollOffset && currX == this.f14986H.getFinalX() && currY == this.f14986H.getFinalY()) {
                this.f14986H.abortAnimation();
                computeScrollOffset = this.f14986H.isFinished();
            }
            if (!computeScrollOffset) {
                if (z) {
                    this.f14990L.post(this.f14991N);
                } else {
                    m26463d(0);
                }
            }
        }
        return this.f14992q == 2;
    }

    /* renamed from: a */
    private void m26498a(float f, float f2) {
        this.f14989K = true;
        this.f14987I.mo26422a(this.f14988J, f, f2);
        this.f14989K = false;
        if (this.f14992q == 1) {
            m26463d(0);
        }
    }

    /* renamed from: j */
    private void m26450j() {
        float[] fArr = this.f14995t;
        if (fArr != null) {
            Arrays.fill(fArr, 0.0f);
            Arrays.fill(this.f14996u, 0.0f);
            Arrays.fill(this.f14997v, 0.0f);
            Arrays.fill(this.f14998w, 0.0f);
            Arrays.fill(this.f14999x, 0);
            Arrays.fill(this.f15000y, 0);
            Arrays.fill(this.f15001z, 0);
            this.f14979A = 0;
        }
    }

    /* renamed from: g */
    private void m26454g(int i) {
        float[] fArr = this.f14995t;
        if (fArr != null) {
            fArr[i] = 0.0f;
            this.f14996u[i] = 0.0f;
            this.f14997v[i] = 0.0f;
            this.f14998w[i] = 0.0f;
            this.f14999x[i] = 0;
            this.f15000y[i] = 0;
            this.f15001z[i] = 0;
            this.f14979A = (~(1 << i)) & this.f14979A;
        }
    }

    /* renamed from: h */
    private void m26452h(int i) {
        float[] fArr = this.f14995t;
        if (fArr == null || fArr.length <= i) {
            int i2 = i + 1;
            float[] fArr2 = new float[i2];
            float[] fArr3 = new float[i2];
            float[] fArr4 = new float[i2];
            float[] fArr5 = new float[i2];
            int[] iArr = new int[i2];
            int[] iArr2 = new int[i2];
            int[] iArr3 = new int[i2];
            float[] fArr6 = this.f14995t;
            if (fArr6 != null) {
                System.arraycopy(fArr6, 0, fArr2, 0, fArr6.length);
                float[] fArr7 = this.f14996u;
                System.arraycopy(fArr7, 0, fArr3, 0, fArr7.length);
                float[] fArr8 = this.f14997v;
                System.arraycopy(fArr8, 0, fArr4, 0, fArr8.length);
                float[] fArr9 = this.f14998w;
                System.arraycopy(fArr9, 0, fArr5, 0, fArr9.length);
                int[] iArr4 = this.f14999x;
                System.arraycopy(iArr4, 0, iArr, 0, iArr4.length);
                int[] iArr5 = this.f15000y;
                System.arraycopy(iArr5, 0, iArr2, 0, iArr5.length);
                int[] iArr6 = this.f15001z;
                System.arraycopy(iArr6, 0, iArr3, 0, iArr6.length);
            }
            this.f14995t = fArr2;
            this.f14996u = fArr3;
            this.f14997v = fArr4;
            this.f14998w = fArr5;
            this.f14999x = iArr;
            this.f15000y = iArr2;
            this.f15001z = iArr3;
        }
    }

    /* renamed from: a */
    private void m26496a(float f, float f2, int i) {
        m26452h(i);
        float[] fArr = this.f14995t;
        this.f14997v[i] = f;
        fArr[i] = f;
        float[] fArr2 = this.f14996u;
        this.f14998w[i] = f2;
        fArr2[i] = f2;
        this.f14999x[i] = m26456f((int) f, (int) f2);
        this.f14979A |= 1 << i;
    }

    /* renamed from: c */
    private void m26465c(MotionEvent motionEvent) {
        int pointerCount = motionEvent.getPointerCount();
        for (int i = 0; i < pointerCount; i++) {
            int pointerId = motionEvent.getPointerId(i);
            float x = motionEvent.getX(i);
            float y = motionEvent.getY(i);
            this.f14997v[pointerId] = x;
            this.f14998w[pointerId] = y;
        }
    }

    /* renamed from: c */
    public boolean m26467c(int i) {
        return ((1 << i) & this.f14979A) != 0;
    }

    /* renamed from: d */
    void m26463d(int i) {
        if (this.f14992q != i) {
            this.f14992q = i;
            this.f14987I.mo26424a(i);
            if (i == 0) {
                this.f14988J = null;
            }
        }
    }

    /* renamed from: b */
    boolean m26470b(View view, int i) {
        if (view == this.f14988J && this.f14994s == i) {
            return true;
        }
        if (view == null || !this.f14987I.mo26418b(view, i)) {
            return false;
        }
        this.f14994s = i;
        m26486a(view, i);
        return true;
    }

    /* renamed from: a */
    protected boolean m26482a(View view, boolean z, int i, int i2, int i3, int i4) {
        int i5;
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int scrollX = view.getScrollX();
            int scrollY = view.getScrollY();
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = viewGroup.getChildAt(childCount);
                int i6 = i3 + scrollX;
                if (i6 >= childAt.getLeft() && i6 < childAt.getRight() && (i5 = i4 + scrollY) >= childAt.getTop() && i5 < childAt.getBottom() && m26482a(childAt, true, i, i2, i6 - childAt.getLeft(), i5 - childAt.getTop())) {
                    return true;
                }
            }
        }
        return z && (view.canScrollHorizontally(-i) || view.canScrollVertically(-i2));
    }

    /* renamed from: a */
    public boolean m26488a(MotionEvent motionEvent) {
        View e;
        View e2;
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            m26453h();
        }
        if (this.f14980B == null) {
            this.f14980B = VelocityTracker.obtain();
        }
        this.f14980B.addMovement(motionEvent);
        switch (actionMasked) {
            case 0:
                float x = motionEvent.getX();
                float y = motionEvent.getY();
                int pointerId = motionEvent.getPointerId(0);
                m26496a(x, y, pointerId);
                View e3 = m26459e((int) x, (int) y);
                if (e3 == this.f14988J && this.f14992q == 2) {
                    m26470b(e3, pointerId);
                }
                int i = this.f14999x[pointerId];
                int i2 = this.f14985G;
                if ((i & i2) != 0) {
                    this.f14987I.m26448a(i & i2, pointerId);
                    break;
                }
                break;
            case 1:
            case 3:
                m26453h();
                break;
            case 2:
                int pointerCount = motionEvent.getPointerCount();
                for (int i3 = 0; i3 < pointerCount; i3++) {
                    int pointerId2 = motionEvent.getPointerId(i3);
                    float x2 = motionEvent.getX(i3);
                    float y2 = motionEvent.getY(i3);
                    float f = x2 - this.f14995t[pointerId2];
                    float f2 = y2 - this.f14996u[pointerId2];
                    m26476b(f, f2, pointerId2);
                    if (this.f14992q != 1 && ((e = m26459e((int) x2, (int) y2)) == null || !m26487a(e, f, f2) || !m26470b(e, pointerId2))) {
                    }
                    m26465c(motionEvent);
                    break;
                }
                m26465c(motionEvent);
                break;
            case 5:
                int pointerId3 = motionEvent.getPointerId(actionIndex);
                float x3 = motionEvent.getX(actionIndex);
                float y3 = motionEvent.getY(actionIndex);
                m26496a(x3, y3, pointerId3);
                int i4 = this.f14992q;
                if (i4 != 0) {
                    if (i4 == 2 && (e2 = m26459e((int) x3, (int) y3)) == this.f14988J) {
                        m26470b(e2, pointerId3);
                        break;
                    }
                } else {
                    int i5 = this.f14999x[pointerId3];
                    int i6 = this.f14985G;
                    if ((i5 & i6) != 0) {
                        this.f14987I.m26448a(i5 & i6, pointerId3);
                        break;
                    }
                }
                break;
            case 6:
                m26454g(motionEvent.getPointerId(actionIndex));
                break;
        }
        return this.f14992q == 1;
    }

    /* renamed from: b */
    public void m26471b(MotionEvent motionEvent) {
        int i;
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            m26453h();
        }
        if (this.f14980B == null) {
            this.f14980B = VelocityTracker.obtain();
        }
        this.f14980B.addMovement(motionEvent);
        int i2 = 0;
        switch (actionMasked) {
            case 0:
                float x = motionEvent.getX();
                float y = motionEvent.getY();
                int pointerId = motionEvent.getPointerId(0);
                View e = m26459e((int) x, (int) y);
                m26496a(x, y, pointerId);
                m26470b(e, pointerId);
                int i3 = this.f14999x[pointerId];
                int i4 = this.f14985G;
                if ((i3 & i4) != 0) {
                    this.f14987I.m26448a(i3 & i4, pointerId);
                    return;
                }
                return;
            case 1:
                if (this.f14992q == 1) {
                    m26449k();
                }
                m26453h();
                return;
            case 2:
                if (this.f14992q == 1) {
                    int findPointerIndex = motionEvent.findPointerIndex(this.f14994s);
                    float x2 = motionEvent.getX(findPointerIndex);
                    float y2 = motionEvent.getY(findPointerIndex);
                    float[] fArr = this.f14997v;
                    int i5 = this.f14994s;
                    int i6 = (int) (x2 - fArr[i5]);
                    int i7 = (int) (y2 - this.f14998w[i5]);
                    m26472b(this.f14988J.getLeft() + i6, this.f14988J.getTop() + i7, i6, i7);
                    m26465c(motionEvent);
                    return;
                }
                int pointerCount = motionEvent.getPointerCount();
                while (i2 < pointerCount) {
                    int pointerId2 = motionEvent.getPointerId(i2);
                    float x3 = motionEvent.getX(i2);
                    float y3 = motionEvent.getY(i2);
                    float f = x3 - this.f14995t[pointerId2];
                    float f2 = y3 - this.f14996u[pointerId2];
                    m26476b(f, f2, pointerId2);
                    if (this.f14992q != 1) {
                        View e2 = m26459e((int) x3, (int) y3);
                        if (!m26487a(e2, f, f2) || !m26470b(e2, pointerId2)) {
                            i2++;
                        }
                    }
                    m26465c(motionEvent);
                    return;
                }
                m26465c(motionEvent);
                return;
            case 3:
                if (this.f14992q == 1) {
                    m26498a(0.0f, 0.0f);
                }
                m26453h();
                return;
            case 4:
            default:
                return;
            case 5:
                int pointerId3 = motionEvent.getPointerId(actionIndex);
                float x4 = motionEvent.getX(actionIndex);
                float y4 = motionEvent.getY(actionIndex);
                m26496a(x4, y4, pointerId3);
                if (this.f14992q == 0) {
                    m26470b(m26459e((int) x4, (int) y4), pointerId3);
                    int i8 = this.f14999x[pointerId3];
                    int i9 = this.f14985G;
                    if ((i8 & i9) != 0) {
                        this.f14987I.m26448a(i8 & i9, pointerId3);
                        return;
                    }
                    return;
                } else if (m26462d((int) x4, (int) y4)) {
                    m26470b(this.f14988J, pointerId3);
                    return;
                } else {
                    return;
                }
            case 6:
                int pointerId4 = motionEvent.getPointerId(actionIndex);
                if (this.f14992q == 1 && pointerId4 == this.f14994s) {
                    int pointerCount2 = motionEvent.getPointerCount();
                    while (true) {
                        if (i2 < pointerCount2) {
                            int pointerId5 = motionEvent.getPointerId(i2);
                            if (pointerId5 != this.f14994s) {
                                View e3 = m26459e((int) motionEvent.getX(i2), (int) motionEvent.getY(i2));
                                View view = this.f14988J;
                                if (e3 == view && m26470b(view, pointerId5)) {
                                    i = this.f14994s;
                                }
                            }
                            i2++;
                        } else {
                            i = -1;
                        }
                    }
                    if (i == -1) {
                        m26449k();
                    }
                }
                m26454g(pointerId4);
                return;
        }
    }

    /* renamed from: b */
    private void m26476b(float f, float f2, int i) {
        int i2 = 1;
        if (!m26495a(f, f2, i, 1)) {
            i2 = 0;
        }
        if (m26495a(f2, f, i, 4)) {
            i2 |= 4;
        }
        if (m26495a(f, f2, i, 2)) {
            i2 |= 2;
        }
        if (m26495a(f2, f, i, 8)) {
            i2 |= 8;
        }
        if (i2 != 0) {
            int[] iArr = this.f15000y;
            iArr[i] = iArr[i] | i2;
            this.f14987I.m26445b(i2, i);
        }
    }

    /* renamed from: a */
    private boolean m26495a(float f, float f2, int i, int i2) {
        float abs = Math.abs(f);
        float abs2 = Math.abs(f2);
        if (!((this.f14999x[i] & i2) != i2 || (this.f14985G & i2) == 0 || (this.f15001z[i] & i2) == i2 || (this.f15000y[i] & i2) == i2)) {
            int i3 = this.f14993r;
            if (abs > i3 || abs2 > i3) {
                if (abs >= abs2 * 0.5f || !this.f14987I.m26446b(i2)) {
                    return (this.f15000y[i] & i2) == 0 && abs > ((float) this.f14993r);
                }
                int[] iArr = this.f15001z;
                iArr[i] = iArr[i] | i2;
                return false;
            }
        }
        return false;
    }

    /* renamed from: a */
    private boolean m26487a(View view, float f, float f2) {
        if (view == null) {
            return false;
        }
        boolean z = this.f14987I.mo26423a(view) > 0;
        boolean z2 = this.f14987I.mo26419b(view) > 0;
        if (!z || !z2) {
            return z ? Math.abs(f) > ((float) this.f14993r) : z2 && Math.abs(f2) > ((float) this.f14993r);
        }
        int i = this.f14993r;
        return (f * f) + (f2 * f2) > ((float) (i * i));
    }

    /* renamed from: e */
    public boolean m26460e(int i) {
        int length = this.f14995t.length;
        for (int i2 = 0; i2 < length; i2++) {
            if (m26474b(i, i2)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: b */
    public boolean m26474b(int i, int i2) {
        if (!m26467c(i2)) {
            return false;
        }
        boolean z = (i & 1) == 1;
        boolean z2 = (i & 2) == 2;
        float f = this.f14997v[i2] - this.f14995t[i2];
        float f2 = this.f14998w[i2] - this.f14996u[i2];
        if (!z || !z2) {
            return z ? Math.abs(f) > ((float) this.f14993r) : z2 && Math.abs(f2) > ((float) this.f14993r);
        }
        int i3 = this.f14993r;
        return (f * f) + (f2 * f2) > ((float) (i3 * i3));
    }

    /* renamed from: f */
    public boolean m26457f(int i) {
        int length = this.f14999x.length;
        for (int i2 = 0; i2 < length; i2++) {
            if (m26466c(i, i2)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: c */
    public boolean m26466c(int i, int i2) {
        return m26467c(i2) && (i & this.f14999x[i2]) != 0;
    }

    /* renamed from: k */
    private void m26449k() {
        this.f14980B.computeCurrentVelocity(1000, this.f14981C);
        m26498a(m26497a(this.f14980B.getXVelocity(this.f14994s), this.f14982D, this.f14981C), m26497a(this.f14980B.getYVelocity(this.f14994s), this.f14982D, this.f14981C));
    }

    /* renamed from: b */
    private void m26472b(int i, int i2, int i3, int i4) {
        int i5;
        int i6;
        int left = this.f14988J.getLeft();
        int top2 = this.f14988J.getTop();
        if (i3 != 0) {
            int a = this.f14987I.mo26421a(this.f14988J, i, i3);
            this.f14988J.offsetLeftAndRight(a - left);
            i5 = a;
        } else {
            i5 = i;
        }
        if (i4 != 0) {
            int b = this.f14987I.mo26417b(this.f14988J, i2, i4);
            this.f14988J.offsetTopAndBottom(b - top2);
            i6 = b;
        } else {
            i6 = i2;
        }
        if (i3 != 0 || i4 != 0) {
            this.f14987I.mo26420a(this.f14988J, i5, i6, i5 - left, i6 - top2);
        }
    }

    /* renamed from: d */
    public boolean m26462d(int i, int i2) {
        return m26485a(this.f14988J, i, i2);
    }

    /* renamed from: a */
    public boolean m26485a(View view, int i, int i2) {
        return view != null && i >= view.getLeft() && i < view.getRight() && i2 >= view.getTop() && i2 < view.getBottom();
    }

    /* renamed from: e */
    public View m26459e(int i, int i2) {
        for (int childCount = this.f14990L.getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = this.f14990L.getChildAt(this.f14987I.m26444c(childCount));
            if (i >= childAt.getLeft() && i < childAt.getRight() && i2 >= childAt.getTop() && i2 < childAt.getBottom()) {
                return childAt;
            }
        }
        return null;
    }

    /* renamed from: f */
    private int m26456f(int i, int i2) {
        int i3 = i < this.f14990L.getLeft() + this.f14983E ? 1 : 0;
        if (i2 < this.f14990L.getTop() + this.f14983E) {
            i3 |= 4;
        }
        if (i > this.f14990L.getRight() - this.f14983E) {
            i3 |= 2;
        }
        return i2 > this.f14990L.getBottom() - this.f14983E ? i3 | 8 : i3;
    }
}
