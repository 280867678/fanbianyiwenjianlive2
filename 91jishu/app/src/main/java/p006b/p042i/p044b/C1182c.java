package p006b.p042i.p044b;

import android.content.Context;
import android.util.Log;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.widget.OverScroller;
import java.util.Arrays;
import p006b.p028g.p038l.C1150w;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* renamed from: b.i.b.c */
/* loaded from: classes.dex */
public class C1182c {

    /* renamed from: a */
    private static final Interpolator f5838a = new animationInterpolatorC1183a();

    /* renamed from: b */
    private int f5839b;

    /* renamed from: c */
    private int f5840c;

    /* renamed from: e */
    private float[] f5842e;

    /* renamed from: f */
    private float[] f5843f;

    /* renamed from: g */
    private float[] f5844g;

    /* renamed from: h */
    private float[] f5845h;

    /* renamed from: i */
    private int[] f5846i;

    /* renamed from: j */
    private int[] f5847j;

    /* renamed from: k */
    private int[] f5848k;

    /* renamed from: l */
    private int f5849l;

    /* renamed from: m */
    private VelocityTracker f5850m;

    /* renamed from: n */
    private float f5851n;

    /* renamed from: o */
    private float f5852o;

    /* renamed from: p */
    private int f5853p;

    /* renamed from: q */
    private int f5854q;

    /* renamed from: r */
    private OverScroller f5855r;

    /* renamed from: s */
    private final AbstractC1185c f5856s;

    /* renamed from: t */
    private View f5857t;

    /* renamed from: u */
    private boolean f5858u;

    /* renamed from: v */
    private final ViewGroup f5859v;

    /* renamed from: d */
    private int f5841d = -1;

    /* renamed from: w */
    private final Runnable f5860w = new RunnableC1184b();

    /* renamed from: b.i.b.c$a  reason: invalid class name */
    /* loaded from: classes.dex */
    static class animationInterpolatorC1183a implements Interpolator {
        animationInterpolatorC1183a() {
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f) {
            float f2 = f - 1.0f;
            return (f2 * f2 * f2 * f2 * f2) + 1.0f;
        }
    }

    /* renamed from: b.i.b.c$b */
    /* loaded from: classes.dex */
    class RunnableC1184b implements Runnable {
        RunnableC1184b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C1182c.this.m21380K(0);
        }
    }

    /* renamed from: b.i.b.c$c */
    /* loaded from: classes.dex */
    public static abstract class AbstractC1185c {
        /* renamed from: a */
        public abstract int mo10208a(View view, int i, int i2);

        /* renamed from: b */
        public abstract int mo10207b(View view, int i, int i2);

        /* renamed from: c */
        public int m21347c(int i) {
            return i;
        }

        /* renamed from: d */
        public int mo10394d(View view) {
            return 0;
        }

        /* renamed from: e */
        public int mo10206e(View view) {
            return 0;
        }

        /* renamed from: f */
        public void mo21346f(int i, int i2) {
        }

        /* renamed from: g */
        public boolean mo21345g(int i) {
            return false;
        }

        /* renamed from: h */
        public void mo21344h(int i, int i2) {
        }

        /* renamed from: i */
        public void mo10393i(View view, int i) {
        }

        /* renamed from: j */
        public abstract void mo10205j(int i);

        /* renamed from: k */
        public abstract void mo10204k(View view, int i, int i2, int i3, int i4);

        /* renamed from: l */
        public abstract void mo10203l(View view, float f, float f2);

        /* renamed from: m */
        public abstract boolean mo10202m(View view, int i);
    }

    private C1182c(Context context, ViewGroup viewGroup, AbstractC1185c abstractC1185c) {
        if (viewGroup != null) {
            if (abstractC1185c == null) {
                throw new IllegalArgumentException("Callback may not be null");
            }
            this.f5859v = viewGroup;
            this.f5856s = abstractC1185c;
            ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
            this.f5853p = (int) ((context.getResources().getDisplayMetrics().density * 20.0f) + 0.5f);
            this.f5840c = viewConfiguration.getScaledTouchSlop();
            this.f5851n = viewConfiguration.getScaledMaximumFlingVelocity();
            this.f5852o = viewConfiguration.getScaledMinimumFlingVelocity();
            this.f5855r = new OverScroller(context, f5838a);
            return;
        }
        throw new IllegalArgumentException("Parent view may not be null");
    }

    /* renamed from: D */
    private boolean m21387D(int i) {
        if (!m21388C(i)) {
            Log.e("ViewDragHelper", "Ignoring pointerId=" + i + " because ACTION_DOWN was not received for this pointer before ACTION_MOVE. It likely happened because  ViewDragHelper did not receive all the events in the event stream.");
            return false;
        }
        return true;
    }

    /* renamed from: G */
    private void m21384G() {
        this.f5850m.computeCurrentVelocity(IjkMediaCodecInfo.RANK_MAX, this.f5851n);
        m21357q(m21366h(this.f5850m.getXVelocity(this.f5841d), this.f5852o, this.f5851n), m21366h(this.f5850m.getYVelocity(this.f5841d), this.f5852o, this.f5851n));
    }

    /* renamed from: H */
    private void m21383H(float f, float f2, int i) {
        int i2 = 1;
        if (!m21370d(f, f2, i, 1)) {
            i2 = 0;
        }
        if (m21370d(f2, f, i, 4)) {
            i2 |= 4;
        }
        if (m21370d(f, f2, i, 2)) {
            i2 |= 2;
        }
        if (m21370d(f2, f, i, 8)) {
            i2 |= 8;
        }
        if (i2 != 0) {
            int[] iArr = this.f5847j;
            iArr[i] = iArr[i] | i2;
            this.f5856s.mo21346f(i2, i);
        }
    }

    /* renamed from: I */
    private void m21382I(float f, float f2, int i) {
        m21354t(i);
        float[] fArr = this.f5842e;
        this.f5844g[i] = f;
        fArr[i] = f;
        float[] fArr2 = this.f5843f;
        this.f5845h[i] = f2;
        fArr2[i] = f2;
        this.f5846i[i] = m21349y((int) f, (int) f2);
        this.f5849l |= 1 << i;
    }

    /* renamed from: J */
    private void m21381J(MotionEvent motionEvent) {
        int pointerCount = motionEvent.getPointerCount();
        for (int i = 0; i < pointerCount; i++) {
            int pointerId = motionEvent.getPointerId(i);
            if (m21387D(pointerId)) {
                float x = motionEvent.getX(i);
                float y = motionEvent.getY(i);
                this.f5844g[pointerId] = x;
                this.f5845h[pointerId] = y;
            }
        }
    }

    /* renamed from: d */
    private boolean m21370d(float f, float f2, int i, int i2) {
        float abs = Math.abs(f);
        float abs2 = Math.abs(f2);
        if ((this.f5846i[i] & i2) != i2 || (this.f5854q & i2) == 0 || (this.f5848k[i] & i2) == i2 || (this.f5847j[i] & i2) == i2) {
            return false;
        }
        int i3 = this.f5840c;
        if (abs <= i3 && abs2 <= i3) {
            return false;
        }
        if (abs >= abs2 * 0.5f || !this.f5856s.mo21345g(i2)) {
            return (this.f5847j[i] & i2) == 0 && abs > ((float) this.f5840c);
        }
        int[] iArr = this.f5848k;
        iArr[i] = iArr[i] | i2;
        return false;
    }

    /* renamed from: g */
    private boolean m21367g(View view, float f, float f2) {
        if (view == null) {
            return false;
        }
        boolean z = this.f5856s.mo10394d(view) > 0;
        boolean z2 = this.f5856s.mo10206e(view) > 0;
        if (!z || !z2) {
            return z ? Math.abs(f) > ((float) this.f5840c) : z2 && Math.abs(f2) > ((float) this.f5840c);
        }
        int i = this.f5840c;
        return (f * f) + (f2 * f2) > ((float) (i * i));
    }

    /* renamed from: h */
    private float m21366h(float f, float f2, float f3) {
        float abs = Math.abs(f);
        if (abs < f2) {
            return 0.0f;
        }
        return abs > f3 ? f > 0.0f ? f3 : -f3 : f;
    }

    /* renamed from: i */
    private int m21365i(int i, int i2, int i3) {
        int abs = Math.abs(i);
        if (abs < i2) {
            return 0;
        }
        return abs > i3 ? i > 0 ? i3 : -i3 : i;
    }

    /* renamed from: j */
    private void m21364j() {
        float[] fArr = this.f5842e;
        if (fArr == null) {
            return;
        }
        Arrays.fill(fArr, 0.0f);
        Arrays.fill(this.f5843f, 0.0f);
        Arrays.fill(this.f5844g, 0.0f);
        Arrays.fill(this.f5845h, 0.0f);
        Arrays.fill(this.f5846i, 0);
        Arrays.fill(this.f5847j, 0);
        Arrays.fill(this.f5848k, 0);
        this.f5849l = 0;
    }

    /* renamed from: k */
    private void m21363k(int i) {
        if (this.f5842e == null || !m21388C(i)) {
            return;
        }
        this.f5842e[i] = 0.0f;
        this.f5843f[i] = 0.0f;
        this.f5844g[i] = 0.0f;
        this.f5845h[i] = 0.0f;
        this.f5846i[i] = 0;
        this.f5847j[i] = 0;
        this.f5848k[i] = 0;
        this.f5849l = (~(1 << i)) & this.f5849l;
    }

    /* renamed from: l */
    private int m21362l(int i, int i2, int i3) {
        if (i == 0) {
            return 0;
        }
        int width = this.f5859v.getWidth();
        float f = width / 2;
        float m21356r = f + (m21356r(Math.min(1.0f, Math.abs(i) / width)) * f);
        int abs = Math.abs(i2);
        return Math.min(abs > 0 ? Math.round(Math.abs(m21356r / abs) * 1000.0f) * 4 : (int) (((Math.abs(i) / i3) + 1.0f) * 256.0f), 600);
    }

    /* renamed from: m */
    private int m21361m(View view, int i, int i2, int i3, int i4) {
        float f;
        float f2;
        float f3;
        float f4;
        int m21365i = m21365i(i3, (int) this.f5852o, (int) this.f5851n);
        int m21365i2 = m21365i(i4, (int) this.f5852o, (int) this.f5851n);
        int abs = Math.abs(i);
        int abs2 = Math.abs(i2);
        int abs3 = Math.abs(m21365i);
        int abs4 = Math.abs(m21365i2);
        int i5 = abs3 + abs4;
        int i6 = abs + abs2;
        if (m21365i != 0) {
            f = abs3;
            f2 = i5;
        } else {
            f = abs;
            f2 = i6;
        }
        float f5 = f / f2;
        if (m21365i2 != 0) {
            f3 = abs4;
            f4 = i5;
        } else {
            f3 = abs2;
            f4 = i6;
        }
        return (int) ((m21362l(i, m21365i, this.f5856s.mo10394d(view)) * f5) + (m21362l(i2, m21365i2, this.f5856s.mo10206e(view)) * (f3 / f4)));
    }

    /* renamed from: o */
    public static C1182c m21359o(ViewGroup viewGroup, float f, AbstractC1185c abstractC1185c) {
        C1182c m21358p = m21358p(viewGroup, abstractC1185c);
        m21358p.f5840c = (int) (m21358p.f5840c * (1.0f / f));
        return m21358p;
    }

    /* renamed from: p */
    public static C1182c m21358p(ViewGroup viewGroup, AbstractC1185c abstractC1185c) {
        return new C1182c(viewGroup.getContext(), viewGroup, abstractC1185c);
    }

    /* renamed from: q */
    private void m21357q(float f, float f2) {
        this.f5858u = true;
        this.f5856s.mo10203l(this.f5857t, f, f2);
        this.f5858u = false;
        if (this.f5839b == 1) {
            m21380K(0);
        }
    }

    /* renamed from: r */
    private float m21356r(float f) {
        return (float) Math.sin((f - 0.5f) * 0.47123894f);
    }

    /* renamed from: s */
    private void m21355s(int i, int i2, int i3, int i4) {
        int left = this.f5857t.getLeft();
        int top = this.f5857t.getTop();
        if (i3 != 0) {
            i = this.f5856s.mo10208a(this.f5857t, i, i3);
            C1150w.m21559X(this.f5857t, i - left);
        }
        int i5 = i;
        if (i4 != 0) {
            i2 = this.f5856s.mo10207b(this.f5857t, i2, i4);
            C1150w.m21558Y(this.f5857t, i2 - top);
        }
        int i6 = i2;
        if (i3 == 0 && i4 == 0) {
            return;
        }
        this.f5856s.mo10204k(this.f5857t, i5, i6, i5 - left, i6 - top);
    }

    /* renamed from: t */
    private void m21354t(int i) {
        float[] fArr = this.f5842e;
        if (fArr == null || fArr.length <= i) {
            int i2 = i + 1;
            float[] fArr2 = new float[i2];
            float[] fArr3 = new float[i2];
            float[] fArr4 = new float[i2];
            float[] fArr5 = new float[i2];
            int[] iArr = new int[i2];
            int[] iArr2 = new int[i2];
            int[] iArr3 = new int[i2];
            if (fArr != null) {
                System.arraycopy(fArr, 0, fArr2, 0, fArr.length);
                float[] fArr6 = this.f5843f;
                System.arraycopy(fArr6, 0, fArr3, 0, fArr6.length);
                float[] fArr7 = this.f5844g;
                System.arraycopy(fArr7, 0, fArr4, 0, fArr7.length);
                float[] fArr8 = this.f5845h;
                System.arraycopy(fArr8, 0, fArr5, 0, fArr8.length);
                int[] iArr4 = this.f5846i;
                System.arraycopy(iArr4, 0, iArr, 0, iArr4.length);
                int[] iArr5 = this.f5847j;
                System.arraycopy(iArr5, 0, iArr2, 0, iArr5.length);
                int[] iArr6 = this.f5848k;
                System.arraycopy(iArr6, 0, iArr3, 0, iArr6.length);
            }
            this.f5842e = fArr2;
            this.f5843f = fArr3;
            this.f5844g = fArr4;
            this.f5845h = fArr5;
            this.f5846i = iArr;
            this.f5847j = iArr2;
            this.f5848k = iArr3;
        }
    }

    /* renamed from: v */
    private boolean m21352v(int i, int i2, int i3, int i4) {
        int left = this.f5857t.getLeft();
        int top = this.f5857t.getTop();
        int i5 = i - left;
        int i6 = i2 - top;
        if (i5 == 0 && i6 == 0) {
            this.f5855r.abortAnimation();
            m21380K(0);
            return false;
        }
        this.f5855r.startScroll(left, top, i5, i6, m21361m(this.f5857t, i5, i6, i3, i4));
        m21380K(2);
        return true;
    }

    /* renamed from: y */
    private int m21349y(int i, int i2) {
        int i3 = i < this.f5859v.getLeft() + this.f5853p ? 1 : 0;
        if (i2 < this.f5859v.getTop() + this.f5853p) {
            i3 |= 4;
        }
        if (i > this.f5859v.getRight() - this.f5853p) {
            i3 |= 2;
        }
        return i2 > this.f5859v.getBottom() - this.f5853p ? i3 | 8 : i3;
    }

    /* renamed from: A */
    public int m21390A() {
        return this.f5839b;
    }

    /* renamed from: B */
    public boolean m21389B(int i, int i2) {
        return m21386E(this.f5857t, i, i2);
    }

    /* renamed from: C */
    public boolean m21388C(int i) {
        return ((1 << i) & this.f5849l) != 0;
    }

    /* renamed from: E */
    public boolean m21386E(View view, int i, int i2) {
        return view != null && i >= view.getLeft() && i < view.getRight() && i2 >= view.getTop() && i2 < view.getBottom();
    }

    /* renamed from: F */
    public void m21385F(MotionEvent motionEvent) {
        int i;
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            m21372b();
        }
        if (this.f5850m == null) {
            this.f5850m = VelocityTracker.obtain();
        }
        this.f5850m.addMovement(motionEvent);
        int i2 = 0;
        if (actionMasked == 0) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            int pointerId = motionEvent.getPointerId(0);
            View m21353u = m21353u((int) x, (int) y);
            m21382I(x, y, pointerId);
            m21374Q(m21353u, pointerId);
            int i3 = this.f5846i[pointerId];
            int i4 = this.f5854q;
            if ((i3 & i4) == 0) {
                return;
            }
            this.f5856s.mo21344h(i3 & i4, pointerId);
            return;
        }
        if (actionMasked != 1) {
            if (actionMasked == 2) {
                if (this.f5839b != 1) {
                    int pointerCount = motionEvent.getPointerCount();
                    while (i2 < pointerCount) {
                        int pointerId2 = motionEvent.getPointerId(i2);
                        if (m21387D(pointerId2)) {
                            float x2 = motionEvent.getX(i2);
                            float y2 = motionEvent.getY(i2);
                            float f = x2 - this.f5842e[pointerId2];
                            float f2 = y2 - this.f5843f[pointerId2];
                            m21383H(f, f2, pointerId2);
                            if (this.f5839b != 1) {
                                View m21353u2 = m21353u((int) x2, (int) y2);
                                if (m21367g(m21353u2, f, f2) && m21374Q(m21353u2, pointerId2)) {
                                    break;
                                }
                            } else {
                                break;
                            }
                        }
                        i2++;
                    }
                } else if (!m21387D(this.f5841d)) {
                    return;
                } else {
                    int findPointerIndex = motionEvent.findPointerIndex(this.f5841d);
                    float x3 = motionEvent.getX(findPointerIndex);
                    float y3 = motionEvent.getY(findPointerIndex);
                    float[] fArr = this.f5844g;
                    int i5 = this.f5841d;
                    int i6 = (int) (x3 - fArr[i5]);
                    int i7 = (int) (y3 - this.f5845h[i5]);
                    m21355s(this.f5857t.getLeft() + i6, this.f5857t.getTop() + i7, i6, i7);
                }
                m21381J(motionEvent);
                return;
            } else if (actionMasked != 3) {
                if (actionMasked == 5) {
                    int pointerId3 = motionEvent.getPointerId(actionIndex);
                    float x4 = motionEvent.getX(actionIndex);
                    float y4 = motionEvent.getY(actionIndex);
                    m21382I(x4, y4, pointerId3);
                    if (this.f5839b != 0) {
                        if (!m21389B((int) x4, (int) y4)) {
                            return;
                        }
                        m21374Q(this.f5857t, pointerId3);
                        return;
                    }
                    m21374Q(m21353u((int) x4, (int) y4), pointerId3);
                    int i8 = this.f5846i[pointerId3];
                    int i9 = this.f5854q;
                    if ((i8 & i9) == 0) {
                        return;
                    }
                    this.f5856s.mo21344h(i8 & i9, pointerId3);
                    return;
                } else if (actionMasked != 6) {
                    return;
                } else {
                    int pointerId4 = motionEvent.getPointerId(actionIndex);
                    if (this.f5839b == 1 && pointerId4 == this.f5841d) {
                        int pointerCount2 = motionEvent.getPointerCount();
                        while (true) {
                            if (i2 >= pointerCount2) {
                                i = -1;
                                break;
                            }
                            int pointerId5 = motionEvent.getPointerId(i2);
                            if (pointerId5 != this.f5841d) {
                                View m21353u3 = m21353u((int) motionEvent.getX(i2), (int) motionEvent.getY(i2));
                                View view = this.f5857t;
                                if (m21353u3 == view && m21374Q(view, pointerId5)) {
                                    i = this.f5841d;
                                    break;
                                }
                            }
                            i2++;
                        }
                        if (i == -1) {
                            m21384G();
                        }
                    }
                    m21363k(pointerId4);
                    return;
                }
            } else if (this.f5839b == 1) {
                m21357q(0.0f, 0.0f);
            }
        } else if (this.f5839b == 1) {
            m21384G();
        }
        m21372b();
    }

    /* renamed from: K */
    void m21380K(int i) {
        this.f5859v.removeCallbacks(this.f5860w);
        if (this.f5839b != i) {
            this.f5839b = i;
            this.f5856s.mo10205j(i);
            if (this.f5839b != 0) {
                return;
            }
            this.f5857t = null;
        }
    }

    /* renamed from: L */
    public void m21379L(int i) {
        this.f5854q = i;
    }

    /* renamed from: M */
    public void m21378M(float f) {
        this.f5852o = f;
    }

    /* renamed from: N */
    public boolean m21377N(int i, int i2) {
        if (this.f5858u) {
            return m21352v(i, i2, (int) this.f5850m.getXVelocity(this.f5841d), (int) this.f5850m.getYVelocity(this.f5841d));
        }
        throw new IllegalStateException("Cannot settleCapturedViewAt outside of a call to Callback#onViewReleased");
    }

    /* JADX WARN: Code restructure failed: missing block: B:50:0x00dd, code lost:
        if (r12 != r11) goto L57;
     */
    /* renamed from: O */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean m21376O(MotionEvent motionEvent) {
        boolean z;
        View m21353u;
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            m21372b();
        }
        if (this.f5850m == null) {
            this.f5850m = VelocityTracker.obtain();
        }
        this.f5850m.addMovement(motionEvent);
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked != 2) {
                    if (actionMasked != 3) {
                        if (actionMasked == 5) {
                            int pointerId = motionEvent.getPointerId(actionIndex);
                            float x = motionEvent.getX(actionIndex);
                            float y = motionEvent.getY(actionIndex);
                            m21382I(x, y, pointerId);
                            int i = this.f5839b;
                            if (i == 0) {
                                int i2 = this.f5846i[pointerId];
                                int i3 = this.f5854q;
                                if ((i2 & i3) != 0) {
                                    this.f5856s.mo21344h(i2 & i3, pointerId);
                                }
                            } else if (i == 2 && (m21353u = m21353u((int) x, (int) y)) == this.f5857t) {
                                m21374Q(m21353u, pointerId);
                            }
                        } else if (actionMasked == 6) {
                            m21363k(motionEvent.getPointerId(actionIndex));
                        }
                    }
                } else if (this.f5842e != null && this.f5843f != null) {
                    int pointerCount = motionEvent.getPointerCount();
                    for (int i4 = 0; i4 < pointerCount; i4++) {
                        int pointerId2 = motionEvent.getPointerId(i4);
                        if (m21387D(pointerId2)) {
                            float x2 = motionEvent.getX(i4);
                            float y2 = motionEvent.getY(i4);
                            float f = x2 - this.f5842e[pointerId2];
                            float f2 = y2 - this.f5843f[pointerId2];
                            View m21353u2 = m21353u((int) x2, (int) y2);
                            boolean z2 = m21353u2 != null && m21367g(m21353u2, f, f2);
                            if (z2) {
                                int left = m21353u2.getLeft();
                                int i5 = (int) f;
                                int mo10208a = this.f5856s.mo10208a(m21353u2, left + i5, i5);
                                int top = m21353u2.getTop();
                                int i6 = (int) f2;
                                int mo10207b = this.f5856s.mo10207b(m21353u2, top + i6, i6);
                                int mo10394d = this.f5856s.mo10394d(m21353u2);
                                int mo10206e = this.f5856s.mo10206e(m21353u2);
                                if (mo10394d != 0) {
                                    if (mo10394d > 0) {
                                    }
                                }
                                if (mo10206e == 0) {
                                    break;
                                } else if (mo10206e > 0 && mo10207b == top) {
                                    break;
                                }
                            }
                            m21383H(f, f2, pointerId2);
                            if (this.f5839b != 1) {
                                if (z2 && m21374Q(m21353u2, pointerId2)) {
                                    break;
                                }
                            } else {
                                break;
                            }
                        }
                    }
                    m21381J(motionEvent);
                }
                z = false;
            }
            m21372b();
            z = false;
        } else {
            float x3 = motionEvent.getX();
            float y3 = motionEvent.getY();
            z = false;
            int pointerId3 = motionEvent.getPointerId(0);
            m21382I(x3, y3, pointerId3);
            View m21353u3 = m21353u((int) x3, (int) y3);
            if (m21353u3 == this.f5857t && this.f5839b == 2) {
                m21374Q(m21353u3, pointerId3);
            }
            int i7 = this.f5846i[pointerId3];
            int i8 = this.f5854q;
            if ((i7 & i8) != 0) {
                this.f5856s.mo21344h(i7 & i8, pointerId3);
            }
        }
        if (this.f5839b == 1) {
            return true;
        }
        return z;
    }

    /* renamed from: P */
    public boolean m21375P(View view, int i, int i2) {
        this.f5857t = view;
        this.f5841d = -1;
        boolean m21352v = m21352v(i, i2, 0, 0);
        if (!m21352v && this.f5839b == 0 && this.f5857t != null) {
            this.f5857t = null;
        }
        return m21352v;
    }

    /* renamed from: Q */
    boolean m21374Q(View view, int i) {
        if (view == this.f5857t && this.f5841d == i) {
            return true;
        }
        if (view == null || !this.f5856s.mo10202m(view, i)) {
            return false;
        }
        this.f5841d = i;
        m21371c(view, i);
        return true;
    }

    /* renamed from: a */
    public void m21373a() {
        m21372b();
        if (this.f5839b == 2) {
            int currX = this.f5855r.getCurrX();
            int currY = this.f5855r.getCurrY();
            this.f5855r.abortAnimation();
            int currX2 = this.f5855r.getCurrX();
            int currY2 = this.f5855r.getCurrY();
            this.f5856s.mo10204k(this.f5857t, currX2, currY2, currX2 - currX, currY2 - currY);
        }
        m21380K(0);
    }

    /* renamed from: b */
    public void m21372b() {
        this.f5841d = -1;
        m21364j();
        VelocityTracker velocityTracker = this.f5850m;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f5850m = null;
        }
    }

    /* renamed from: c */
    public void m21371c(View view, int i) {
        if (view.getParent() == this.f5859v) {
            this.f5857t = view;
            this.f5841d = i;
            this.f5856s.mo10393i(view, i);
            m21380K(1);
            return;
        }
        throw new IllegalArgumentException("captureChildView: parameter must be a descendant of the ViewDragHelper's tracked parent view (" + this.f5859v + ")");
    }

    /* renamed from: e */
    public boolean m21369e(int i) {
        int length = this.f5842e.length;
        for (int i2 = 0; i2 < length; i2++) {
            if (m21368f(i, i2)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: f */
    public boolean m21368f(int i, int i2) {
        if (!m21388C(i2)) {
            return false;
        }
        boolean z = (i & 1) == 1;
        boolean z2 = (i & 2) == 2;
        float f = this.f5844g[i2] - this.f5842e[i2];
        float f2 = this.f5845h[i2] - this.f5843f[i2];
        if (!z || !z2) {
            return z ? Math.abs(f) > ((float) this.f5840c) : z2 && Math.abs(f2) > ((float) this.f5840c);
        }
        int i3 = this.f5840c;
        return (f * f) + (f2 * f2) > ((float) (i3 * i3));
    }

    /* renamed from: n */
    public boolean m21360n(boolean z) {
        if (this.f5839b == 2) {
            boolean computeScrollOffset = this.f5855r.computeScrollOffset();
            int currX = this.f5855r.getCurrX();
            int currY = this.f5855r.getCurrY();
            int left = currX - this.f5857t.getLeft();
            int top = currY - this.f5857t.getTop();
            if (left != 0) {
                C1150w.m21559X(this.f5857t, left);
            }
            if (top != 0) {
                C1150w.m21558Y(this.f5857t, top);
            }
            if (left != 0 || top != 0) {
                this.f5856s.mo10204k(this.f5857t, currX, currY, left, top);
            }
            if (computeScrollOffset && currX == this.f5855r.getFinalX() && currY == this.f5855r.getFinalY()) {
                this.f5855r.abortAnimation();
                computeScrollOffset = false;
            }
            if (!computeScrollOffset) {
                if (z) {
                    this.f5859v.post(this.f5860w);
                } else {
                    m21380K(0);
                }
            }
        }
        return this.f5839b == 2;
    }

    /* renamed from: u */
    public View m21353u(int i, int i2) {
        for (int childCount = this.f5859v.getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = this.f5859v.getChildAt(this.f5856s.m21347c(childCount));
            if (i >= childAt.getLeft() && i < childAt.getRight() && i2 >= childAt.getTop() && i2 < childAt.getBottom()) {
                return childAt;
            }
        }
        return null;
    }

    /* renamed from: w */
    public View m21351w() {
        return this.f5857t;
    }

    /* renamed from: x */
    public int m21350x() {
        return this.f5853p;
    }

    /* renamed from: z */
    public int m21348z() {
        return this.f5840c;
    }
}
