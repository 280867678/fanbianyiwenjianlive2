package androidx.customview.p037a;

import android.content.Context;
import android.util.Log;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.widget.OverScroller;
import androidx.annotation.AbstractC0059Px;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.ViewCompat;
import java.util.Arrays;

/* renamed from: androidx.customview.a.c */
/* loaded from: classes.dex */
public class ViewDragHelper {

    /* renamed from: L */
    private static final Interpolator f5745L = new Interpolator() { // from class: androidx.customview.a.c.1
        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f) {
            float f2 = f - 1.0f;
            return (f2 * f2 * f2 * f2 * f2) + 1.0f;
        }
    };

    /* renamed from: a */
    public static final int f5746a = -1;

    /* renamed from: b */
    public static final int f5747b = 0;

    /* renamed from: c */
    public static final int f5748c = 1;

    /* renamed from: d */
    public static final int f5749d = 2;

    /* renamed from: e */
    public static final int f5750e = 1;

    /* renamed from: f */
    public static final int f5751f = 2;

    /* renamed from: g */
    public static final int f5752g = 4;

    /* renamed from: h */
    public static final int f5753h = 8;

    /* renamed from: i */
    public static final int f5754i = 15;

    /* renamed from: j */
    public static final int f5755j = 1;

    /* renamed from: k */
    public static final int f5756k = 2;

    /* renamed from: l */
    public static final int f5757l = 3;

    /* renamed from: m */
    private static final String f5758m = "ViewDragHelper";

    /* renamed from: n */
    private static final int f5759n = 20;

    /* renamed from: o */
    private static final int f5760o = 256;

    /* renamed from: p */
    private static final int f5761p = 600;

    /* renamed from: A */
    private int f5762A;

    /* renamed from: B */
    private VelocityTracker f5763B;

    /* renamed from: C */
    private float f5764C;

    /* renamed from: D */
    private float f5765D;

    /* renamed from: E */
    private int f5766E;

    /* renamed from: F */
    private int f5767F;

    /* renamed from: G */
    private OverScroller f5768G;

    /* renamed from: H */
    private final AbstractC0664a f5769H;

    /* renamed from: I */
    private View f5770I;

    /* renamed from: J */
    private boolean f5771J;

    /* renamed from: K */
    private final ViewGroup f5772K;

    /* renamed from: q */
    private int f5774q;

    /* renamed from: r */
    private int f5775r;

    /* renamed from: t */
    private float[] f5777t;

    /* renamed from: u */
    private float[] f5778u;

    /* renamed from: v */
    private float[] f5779v;

    /* renamed from: w */
    private float[] f5780w;

    /* renamed from: x */
    private int[] f5781x;

    /* renamed from: y */
    private int[] f5782y;

    /* renamed from: z */
    private int[] f5783z;

    /* renamed from: s */
    private int f5776s = -1;

    /* renamed from: M */
    private final Runnable f5773M = new Runnable() { // from class: androidx.customview.a.c.2
        @Override // java.lang.Runnable
        public void run() {
            ViewDragHelper.this.m38056c(0);
        }
    };

    /* compiled from: ViewDragHelper.java */
    /* renamed from: androidx.customview.a.c$a */
    /* loaded from: classes.dex */
    public static abstract class AbstractC0664a {
        /* renamed from: a */
        public int mo12818a(@NonNull View view) {
            return 0;
        }

        /* renamed from: a */
        public int mo12816a(@NonNull View view, int i, int i2) {
            return 0;
        }

        /* renamed from: a */
        public void mo17841a(int i) {
        }

        /* renamed from: a */
        public void mo37932a(int i, int i2) {
        }

        /* renamed from: a */
        public void mo12817a(@NonNull View view, float f, float f2) {
        }

        /* renamed from: a */
        public void mo17951a(@NonNull View view, int i) {
        }

        /* renamed from: a */
        public void mo12815a(@NonNull View view, int i, int i2, @AbstractC0059Px int i3, @AbstractC0059Px int i4) {
        }

        /* renamed from: b */
        public int mo12827b(@NonNull View view) {
            return 0;
        }

        /* renamed from: b */
        public int mo12826b(@NonNull View view, int i, int i2) {
            return 0;
        }

        /* renamed from: b */
        public void mo35813b(int i, int i2) {
        }

        /* renamed from: b */
        public boolean mo37929b(int i) {
            return false;
        }

        /* renamed from: b */
        public abstract boolean mo12814b(@NonNull View view, int i);

        /* renamed from: c */
        public int m38037c(int i) {
            return i;
        }
    }

    /* renamed from: a */
    public static ViewDragHelper m38069a(@NonNull ViewGroup viewGroup, @NonNull AbstractC0664a aVar) {
        return new ViewDragHelper(viewGroup.getContext(), viewGroup, aVar);
    }

    /* renamed from: a */
    public static ViewDragHelper m38070a(@NonNull ViewGroup viewGroup, float f, @NonNull AbstractC0664a aVar) {
        ViewDragHelper a = m38069a(viewGroup, aVar);
        a.f5775r = (int) (a.f5775r * (1.0f / f));
        return a;
    }

    private ViewDragHelper(@NonNull Context context, @NonNull ViewGroup viewGroup, @NonNull AbstractC0664a aVar) {
        if (viewGroup == null) {
            throw new IllegalArgumentException("Parent view may not be null");
        } else if (aVar != null) {
            this.f5772K = viewGroup;
            this.f5769H = aVar;
            ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
            this.f5766E = (int) ((context.getResources().getDisplayMetrics().density * 20.0f) + 0.5f);
            this.f5775r = viewConfiguration.getScaledTouchSlop();
            this.f5764C = viewConfiguration.getScaledMaximumFlingVelocity();
            this.f5765D = viewConfiguration.getScaledMinimumFlingVelocity();
            this.f5768G = new OverScroller(context, f5745L);
        } else {
            throw new IllegalArgumentException("Callback may not be null");
        }
    }

    /* renamed from: a */
    public void m38085a(float f) {
        this.f5765D = f;
    }

    /* renamed from: a */
    public float m38086a() {
        return this.f5765D;
    }

    /* renamed from: b */
    public int m38067b() {
        return this.f5774q;
    }

    /* renamed from: a */
    public void m38080a(int i) {
        this.f5767F = i;
    }

    @AbstractC0059Px
    /* renamed from: c */
    public int m38057c() {
        return this.f5766E;
    }

    /* renamed from: a */
    public void m38074a(@NonNull View view, int i) {
        if (view.getParent() == this.f5772K) {
            this.f5770I = view;
            this.f5776s = i;
            this.f5769H.mo17951a(view, i);
            m38056c(1);
            return;
        }
        throw new IllegalArgumentException("captureChildView: parameter must be a descendant of the ViewDragHelper's tracked parent view (" + this.f5772K + ")");
    }

    @Nullable
    /* renamed from: d */
    public View m38052d() {
        return this.f5770I;
    }

    /* renamed from: e */
    public int m38049e() {
        return this.f5776s;
    }

    @AbstractC0059Px
    /* renamed from: f */
    public int m38046f() {
        return this.f5775r;
    }

    /* renamed from: g */
    public void m38043g() {
        this.f5776s = -1;
        m38039i();
        VelocityTracker velocityTracker = this.f5763B;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f5763B = null;
        }
    }

    /* renamed from: h */
    public void m38041h() {
        m38043g();
        if (this.f5774q == 2) {
            int currX = this.f5768G.getCurrX();
            int currY = this.f5768G.getCurrY();
            this.f5768G.abortAnimation();
            int currX2 = this.f5768G.getCurrX();
            int currY2 = this.f5768G.getCurrY();
            this.f5769H.mo12815a(this.f5770I, currX2, currY2, currX2 - currX, currY2 - currY);
        }
        m38056c(0);
    }

    /* renamed from: a */
    public boolean m38073a(@NonNull View view, int i, int i2) {
        this.f5770I = view;
        this.f5776s = -1;
        boolean b = m38061b(i, i2, 0, 0);
        if (!b && this.f5774q == 0 && this.f5770I != null) {
            this.f5770I = null;
        }
        return b;
    }

    /* renamed from: a */
    public boolean m38079a(int i, int i2) {
        if (this.f5771J) {
            return m38061b(i, i2, (int) this.f5763B.getXVelocity(this.f5776s), (int) this.f5763B.getYVelocity(this.f5776s));
        }
        throw new IllegalStateException("Cannot settleCapturedViewAt outside of a call to Callback#onViewReleased");
    }

    /* renamed from: b */
    private boolean m38061b(int i, int i2, int i3, int i4) {
        int left = this.f5770I.getLeft();
        int top2 = this.f5770I.getTop();
        int i5 = i - left;
        int i6 = i2 - top2;
        if (i5 == 0 && i6 == 0) {
            this.f5768G.abortAnimation();
            m38056c(0);
            return false;
        }
        this.f5768G.startScroll(left, top2, i5, i6, m38072a(this.f5770I, i5, i6, i3, i4));
        m38056c(2);
        return true;
    }

    /* renamed from: a */
    private int m38072a(View view, int i, int i2, int i3, int i4) {
        float f;
        float f2;
        float f3;
        float f4;
        int b = m38062b(i3, (int) this.f5765D, (int) this.f5764C);
        int b2 = m38062b(i4, (int) this.f5765D, (int) this.f5764C);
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
        return (int) ((m38078a(i, b, this.f5769H.mo12818a(view)) * f5) + (m38078a(i2, b2, this.f5769H.mo12827b(view)) * (f4 / f3)));
    }

    /* renamed from: a */
    private int m38078a(int i, int i2, int i3) {
        int i4;
        if (i == 0) {
            return 0;
        }
        int width = this.f5772K.getWidth();
        float f = width / 2;
        float b = f + (m38066b(Math.min(1.0f, Math.abs(i) / width)) * f);
        int abs = Math.abs(i2);
        if (abs > 0) {
            i4 = Math.round(Math.abs(b / abs) * 1000.0f) * 4;
        } else {
            i4 = (int) (((Math.abs(i) / i3) + 1.0f) * 256.0f);
        }
        return Math.min(i4, 600);
    }

    /* renamed from: b */
    private int m38062b(int i, int i2, int i3) {
        int abs = Math.abs(i);
        if (abs < i2) {
            return 0;
        }
        return abs > i3 ? i > 0 ? i3 : -i3 : i;
    }

    /* renamed from: a */
    private float m38083a(float f, float f2, float f3) {
        float abs = Math.abs(f);
        if (abs < f2) {
            return 0.0f;
        }
        return abs > f3 ? f > 0.0f ? f3 : -f3 : f;
    }

    /* renamed from: b */
    private float m38066b(float f) {
        return (float) Math.sin((f - 0.5f) * 0.47123894f);
    }

    /* renamed from: a */
    public void m38077a(int i, int i2, int i3, int i4) {
        if (this.f5771J) {
            this.f5768G.fling(this.f5770I.getLeft(), this.f5770I.getTop(), (int) this.f5763B.getXVelocity(this.f5776s), (int) this.f5763B.getYVelocity(this.f5776s), i, i3, i2, i4);
            m38056c(2);
            return;
        }
        throw new IllegalStateException("Cannot flingCapturedView outside of a call to Callback#onViewReleased");
    }

    /* renamed from: a */
    public boolean m38068a(boolean z) {
        if (this.f5774q == 2) {
            boolean computeScrollOffset = this.f5768G.computeScrollOffset();
            int currX = this.f5768G.getCurrX();
            int currY = this.f5768G.getCurrY();
            int left = currX - this.f5770I.getLeft();
            int top2 = currY - this.f5770I.getTop();
            if (left != 0) {
                ViewCompat.m38954o(this.f5770I, left);
            }
            if (top2 != 0) {
                ViewCompat.m38957n(this.f5770I, top2);
            }
            if (!(left == 0 && top2 == 0)) {
                this.f5769H.mo12815a(this.f5770I, currX, currY, left, top2);
            }
            if (computeScrollOffset && currX == this.f5768G.getFinalX() && currY == this.f5768G.getFinalY()) {
                this.f5768G.abortAnimation();
                computeScrollOffset = false;
            }
            if (!computeScrollOffset) {
                if (z) {
                    this.f5772K.post(this.f5773M);
                } else {
                    m38056c(0);
                }
            }
        }
        return this.f5774q == 2;
    }

    /* renamed from: a */
    private void m38084a(float f, float f2) {
        this.f5771J = true;
        this.f5769H.mo12817a(this.f5770I, f, f2);
        this.f5771J = false;
        if (this.f5774q == 1) {
            m38056c(0);
        }
    }

    /* renamed from: i */
    private void m38039i() {
        float[] fArr = this.f5777t;
        if (fArr != null) {
            Arrays.fill(fArr, 0.0f);
            Arrays.fill(this.f5778u, 0.0f);
            Arrays.fill(this.f5779v, 0.0f);
            Arrays.fill(this.f5780w, 0.0f);
            Arrays.fill(this.f5781x, 0);
            Arrays.fill(this.f5782y, 0);
            Arrays.fill(this.f5783z, 0);
            this.f5762A = 0;
        }
    }

    /* renamed from: f */
    private void m38045f(int i) {
        if (this.f5777t != null && m38064b(i)) {
            this.f5777t[i] = 0.0f;
            this.f5778u[i] = 0.0f;
            this.f5779v[i] = 0.0f;
            this.f5780w[i] = 0.0f;
            this.f5781x[i] = 0;
            this.f5782y[i] = 0;
            this.f5783z[i] = 0;
            this.f5762A = (~(1 << i)) & this.f5762A;
        }
    }

    /* renamed from: g */
    private void m38042g(int i) {
        float[] fArr = this.f5777t;
        if (fArr == null || fArr.length <= i) {
            int i2 = i + 1;
            float[] fArr2 = new float[i2];
            float[] fArr3 = new float[i2];
            float[] fArr4 = new float[i2];
            float[] fArr5 = new float[i2];
            int[] iArr = new int[i2];
            int[] iArr2 = new int[i2];
            int[] iArr3 = new int[i2];
            float[] fArr6 = this.f5777t;
            if (fArr6 != null) {
                System.arraycopy(fArr6, 0, fArr2, 0, fArr6.length);
                float[] fArr7 = this.f5778u;
                System.arraycopy(fArr7, 0, fArr3, 0, fArr7.length);
                float[] fArr8 = this.f5779v;
                System.arraycopy(fArr8, 0, fArr4, 0, fArr8.length);
                float[] fArr9 = this.f5780w;
                System.arraycopy(fArr9, 0, fArr5, 0, fArr9.length);
                int[] iArr4 = this.f5781x;
                System.arraycopy(iArr4, 0, iArr, 0, iArr4.length);
                int[] iArr5 = this.f5782y;
                System.arraycopy(iArr5, 0, iArr2, 0, iArr5.length);
                int[] iArr6 = this.f5783z;
                System.arraycopy(iArr6, 0, iArr3, 0, iArr6.length);
            }
            this.f5777t = fArr2;
            this.f5778u = fArr3;
            this.f5779v = fArr4;
            this.f5780w = fArr5;
            this.f5781x = iArr;
            this.f5782y = iArr2;
            this.f5783z = iArr3;
        }
    }

    /* renamed from: a */
    private void m38082a(float f, float f2, int i) {
        m38042g(i);
        float[] fArr = this.f5777t;
        this.f5779v[i] = f;
        fArr[i] = f;
        float[] fArr2 = this.f5778u;
        this.f5780w[i] = f2;
        fArr2[i] = f2;
        this.f5781x[i] = m38044f((int) f, (int) f2);
        this.f5762A |= 1 << i;
    }

    /* renamed from: c */
    private void m38053c(MotionEvent motionEvent) {
        int pointerCount = motionEvent.getPointerCount();
        for (int i = 0; i < pointerCount; i++) {
            int pointerId = motionEvent.getPointerId(i);
            if (m38040h(pointerId)) {
                float x = motionEvent.getX(i);
                float y = motionEvent.getY(i);
                this.f5779v[pointerId] = x;
                this.f5780w[pointerId] = y;
            }
        }
    }

    /* renamed from: b */
    public boolean m38064b(int i) {
        return ((1 << i) & this.f5762A) != 0;
    }

    /* renamed from: c */
    void m38056c(int i) {
        this.f5772K.removeCallbacks(this.f5773M);
        if (this.f5774q != i) {
            this.f5774q = i;
            this.f5769H.mo17841a(i);
            if (this.f5774q == 0) {
                this.f5770I = null;
            }
        }
    }

    /* renamed from: b */
    boolean m38059b(View view, int i) {
        if (view == this.f5770I && this.f5776s == i) {
            return true;
        }
        if (view == null || !this.f5769H.mo12814b(view, i)) {
            return false;
        }
        this.f5776s = i;
        m38074a(view, i);
        return true;
    }

    /* renamed from: a */
    protected boolean m38071a(@NonNull View view, boolean z, int i, int i2, int i3, int i4) {
        int i5;
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int scrollX = view.getScrollX();
            int scrollY = view.getScrollY();
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = viewGroup.getChildAt(childCount);
                int i6 = i3 + scrollX;
                if (i6 >= childAt.getLeft() && i6 < childAt.getRight() && (i5 = i4 + scrollY) >= childAt.getTop() && i5 < childAt.getBottom() && m38071a(childAt, true, i, i2, i6 - childAt.getLeft(), i5 - childAt.getTop())) {
                    return true;
                }
            }
        }
        return z && (view.canScrollHorizontally(-i) || view.canScrollVertically(-i2));
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x00d9, code lost:
        if (r12 != r11) goto L_0x00e2;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean m38076a(@androidx.annotation.NonNull android.view.MotionEvent r17) {
        /*
            Method dump skipped, instructions count: 332
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.customview.p037a.ViewDragHelper.m38076a(android.view.MotionEvent):boolean");
    }

    /* renamed from: b */
    public void m38060b(@NonNull MotionEvent motionEvent) {
        int i;
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            m38043g();
        }
        if (this.f5763B == null) {
            this.f5763B = VelocityTracker.obtain();
        }
        this.f5763B.addMovement(motionEvent);
        int i2 = 0;
        switch (actionMasked) {
            case 0:
                float x = motionEvent.getX();
                float y = motionEvent.getY();
                int pointerId = motionEvent.getPointerId(0);
                View e = m38047e((int) x, (int) y);
                m38082a(x, y, pointerId);
                m38059b(e, pointerId);
                int i3 = this.f5781x[pointerId];
                int i4 = this.f5767F;
                if ((i3 & i4) != 0) {
                    this.f5769H.mo37932a(i3 & i4, pointerId);
                    return;
                }
                return;
            case 1:
                if (this.f5774q == 1) {
                    m38038j();
                }
                m38043g();
                return;
            case 2:
                if (this.f5774q != 1) {
                    int pointerCount = motionEvent.getPointerCount();
                    while (i2 < pointerCount) {
                        int pointerId2 = motionEvent.getPointerId(i2);
                        if (m38040h(pointerId2)) {
                            float x2 = motionEvent.getX(i2);
                            float y2 = motionEvent.getY(i2);
                            float f = x2 - this.f5777t[pointerId2];
                            float f2 = y2 - this.f5778u[pointerId2];
                            m38065b(f, f2, pointerId2);
                            if (this.f5774q != 1) {
                                View e2 = m38047e((int) x2, (int) y2);
                                if (m38075a(e2, f, f2) && m38059b(e2, pointerId2)) {
                                }
                            }
                            m38053c(motionEvent);
                            return;
                        }
                        i2++;
                    }
                    m38053c(motionEvent);
                    return;
                } else if (m38040h(this.f5776s)) {
                    int findPointerIndex = motionEvent.findPointerIndex(this.f5776s);
                    float x3 = motionEvent.getX(findPointerIndex);
                    float y3 = motionEvent.getY(findPointerIndex);
                    float[] fArr = this.f5779v;
                    int i5 = this.f5776s;
                    int i6 = (int) (x3 - fArr[i5]);
                    int i7 = (int) (y3 - this.f5780w[i5]);
                    m38054c(this.f5770I.getLeft() + i6, this.f5770I.getTop() + i7, i6, i7);
                    m38053c(motionEvent);
                    return;
                } else {
                    return;
                }
            case 3:
                if (this.f5774q == 1) {
                    m38084a(0.0f, 0.0f);
                }
                m38043g();
                return;
            case 4:
            default:
                return;
            case 5:
                int pointerId3 = motionEvent.getPointerId(actionIndex);
                float x4 = motionEvent.getX(actionIndex);
                float y4 = motionEvent.getY(actionIndex);
                m38082a(x4, y4, pointerId3);
                if (this.f5774q == 0) {
                    m38059b(m38047e((int) x4, (int) y4), pointerId3);
                    int i8 = this.f5781x[pointerId3];
                    int i9 = this.f5767F;
                    if ((i8 & i9) != 0) {
                        this.f5769H.mo37932a(i8 & i9, pointerId3);
                        return;
                    }
                    return;
                } else if (m38050d((int) x4, (int) y4)) {
                    m38059b(this.f5770I, pointerId3);
                    return;
                } else {
                    return;
                }
            case 6:
                int pointerId4 = motionEvent.getPointerId(actionIndex);
                if (this.f5774q == 1 && pointerId4 == this.f5776s) {
                    int pointerCount2 = motionEvent.getPointerCount();
                    while (true) {
                        if (i2 < pointerCount2) {
                            int pointerId5 = motionEvent.getPointerId(i2);
                            if (pointerId5 != this.f5776s) {
                                View e3 = m38047e((int) motionEvent.getX(i2), (int) motionEvent.getY(i2));
                                View view = this.f5770I;
                                if (e3 == view && m38059b(view, pointerId5)) {
                                    i = this.f5776s;
                                }
                            }
                            i2++;
                        } else {
                            i = -1;
                        }
                    }
                    if (i == -1) {
                        m38038j();
                    }
                }
                m38045f(pointerId4);
                return;
        }
    }

    /* renamed from: b */
    private void m38065b(float f, float f2, int i) {
        int i2 = 1;
        if (!m38081a(f, f2, i, 1)) {
            i2 = 0;
        }
        if (m38081a(f2, f, i, 4)) {
            i2 |= 4;
        }
        if (m38081a(f, f2, i, 2)) {
            i2 |= 2;
        }
        if (m38081a(f2, f, i, 8)) {
            i2 |= 8;
        }
        if (i2 != 0) {
            int[] iArr = this.f5782y;
            iArr[i] = iArr[i] | i2;
            this.f5769H.mo35813b(i2, i);
        }
    }

    /* renamed from: a */
    private boolean m38081a(float f, float f2, int i, int i2) {
        float abs = Math.abs(f);
        float abs2 = Math.abs(f2);
        if (!((this.f5781x[i] & i2) != i2 || (this.f5767F & i2) == 0 || (this.f5783z[i] & i2) == i2 || (this.f5782y[i] & i2) == i2)) {
            int i3 = this.f5775r;
            if (abs > i3 || abs2 > i3) {
                if (abs >= abs2 * 0.5f || !this.f5769H.mo37929b(i2)) {
                    return (this.f5782y[i] & i2) == 0 && abs > ((float) this.f5775r);
                }
                int[] iArr = this.f5783z;
                iArr[i] = iArr[i] | i2;
                return false;
            }
        }
        return false;
    }

    /* renamed from: a */
    private boolean m38075a(View view, float f, float f2) {
        if (view == null) {
            return false;
        }
        boolean z = this.f5769H.mo12818a(view) > 0;
        boolean z2 = this.f5769H.mo12827b(view) > 0;
        if (!z || !z2) {
            return z ? Math.abs(f) > ((float) this.f5775r) : z2 && Math.abs(f2) > ((float) this.f5775r);
        }
        int i = this.f5775r;
        return (f * f) + (f2 * f2) > ((float) (i * i));
    }

    /* renamed from: d */
    public boolean m38051d(int i) {
        int length = this.f5777t.length;
        for (int i2 = 0; i2 < length; i2++) {
            if (m38063b(i, i2)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: b */
    public boolean m38063b(int i, int i2) {
        if (!m38064b(i2)) {
            return false;
        }
        boolean z = (i & 1) == 1;
        boolean z2 = (i & 2) == 2;
        float f = this.f5779v[i2] - this.f5777t[i2];
        float f2 = this.f5780w[i2] - this.f5778u[i2];
        if (!z || !z2) {
            return z ? Math.abs(f) > ((float) this.f5775r) : z2 && Math.abs(f2) > ((float) this.f5775r);
        }
        int i3 = this.f5775r;
        return (f * f) + (f2 * f2) > ((float) (i3 * i3));
    }

    /* renamed from: e */
    public boolean m38048e(int i) {
        int length = this.f5781x.length;
        for (int i2 = 0; i2 < length; i2++) {
            if (m38055c(i, i2)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: c */
    public boolean m38055c(int i, int i2) {
        return m38064b(i2) && (i & this.f5781x[i2]) != 0;
    }

    /* renamed from: j */
    private void m38038j() {
        this.f5763B.computeCurrentVelocity(1000, this.f5764C);
        m38084a(m38083a(this.f5763B.getXVelocity(this.f5776s), this.f5765D, this.f5764C), m38083a(this.f5763B.getYVelocity(this.f5776s), this.f5765D, this.f5764C));
    }

    /* renamed from: c */
    private void m38054c(int i, int i2, int i3, int i4) {
        int i5;
        int i6;
        int left = this.f5770I.getLeft();
        int top2 = this.f5770I.getTop();
        if (i3 != 0) {
            int a = this.f5769H.mo12816a(this.f5770I, i, i3);
            ViewCompat.m38954o(this.f5770I, a - left);
            i5 = a;
        } else {
            i5 = i;
        }
        if (i4 != 0) {
            int b = this.f5769H.mo12826b(this.f5770I, i2, i4);
            ViewCompat.m38957n(this.f5770I, b - top2);
            i6 = b;
        } else {
            i6 = i2;
        }
        if (i3 != 0 || i4 != 0) {
            this.f5769H.mo12815a(this.f5770I, i5, i6, i5 - left, i6 - top2);
        }
    }

    /* renamed from: d */
    public boolean m38050d(int i, int i2) {
        return m38058b(this.f5770I, i, i2);
    }

    /* renamed from: b */
    public boolean m38058b(@Nullable View view, int i, int i2) {
        return view != null && i >= view.getLeft() && i < view.getRight() && i2 >= view.getTop() && i2 < view.getBottom();
    }

    @Nullable
    /* renamed from: e */
    public View m38047e(int i, int i2) {
        for (int childCount = this.f5772K.getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = this.f5772K.getChildAt(this.f5769H.m38037c(childCount));
            if (i >= childAt.getLeft() && i < childAt.getRight() && i2 >= childAt.getTop() && i2 < childAt.getBottom()) {
                return childAt;
            }
        }
        return null;
    }

    /* renamed from: f */
    private int m38044f(int i, int i2) {
        int i3 = i < this.f5772K.getLeft() + this.f5766E ? 1 : 0;
        if (i2 < this.f5772K.getTop() + this.f5766E) {
            i3 |= 4;
        }
        if (i > this.f5772K.getRight() - this.f5766E) {
            i3 |= 2;
        }
        return i2 > this.f5772K.getBottom() - this.f5766E ? i3 | 8 : i3;
    }

    /* renamed from: h */
    private boolean m38040h(int i) {
        if (m38064b(i)) {
            return true;
        }
        Log.e(f5758m, "Ignoring pointerId=" + i + " because ACTION_DOWN was not received for this pointer before ACTION_MOVE. It likely happened because  ViewDragHelper did not receive all the events in the event stream.");
        return false;
    }
}
