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
import p006b.p028g.p038l.C1158w;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* renamed from: b.i.b.c */
/* loaded from: classes.dex */
public class C1190c {

    /* renamed from: a */
    private static final Interpolator f5823a = new animationInterpolatorC1191a();

    /* renamed from: b */
    private int f5824b;

    /* renamed from: c */
    private int f5825c;

    /* renamed from: e */
    private float[] f5827e;

    /* renamed from: f */
    private float[] f5828f;

    /* renamed from: g */
    private float[] f5829g;

    /* renamed from: h */
    private float[] f5830h;

    /* renamed from: i */
    private int[] f5831i;

    /* renamed from: j */
    private int[] f5832j;

    /* renamed from: k */
    private int[] f5833k;

    /* renamed from: l */
    private int f5834l;

    /* renamed from: m */
    private VelocityTracker f5835m;

    /* renamed from: n */
    private float f5836n;

    /* renamed from: o */
    private float f5837o;

    /* renamed from: p */
    private int f5838p;

    /* renamed from: q */
    private int f5839q;

    /* renamed from: r */
    private OverScroller f5840r;

    /* renamed from: s */
    private final AbstractC1193c f5841s;

    /* renamed from: t */
    private View f5842t;

    /* renamed from: u */
    private boolean f5843u;

    /* renamed from: v */
    private final ViewGroup f5844v;

    /* renamed from: d */
    private int f5826d = -1;

    /* renamed from: w */
    private final Runnable f5845w = new RunnableC1192b();

    /* renamed from: b.i.b.c$a  reason: invalid class name */
    /* loaded from: classes.dex */
    static class animationInterpolatorC1191a implements Interpolator {
        animationInterpolatorC1191a() {
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f) {
            float f2 = f - 1.0f;
            return (f2 * f2 * f2 * f2 * f2) + 1.0f;
        }
    }

    /* renamed from: b.i.b.c$b */
    /* loaded from: classes.dex */
    class RunnableC1192b implements Runnable {
        RunnableC1192b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C1190c.this.m22425K(0);
        }
    }

    /* renamed from: b.i.b.c$c */
    /* loaded from: classes.dex */
    public static abstract class AbstractC1193c {
        /* renamed from: a */
        public abstract int mo11118a(View view, int i, int i2);

        /* renamed from: b */
        public abstract int mo11117b(View view, int i, int i2);

        /* renamed from: c */
        public int m22392c(int i) {
            return i;
        }

        /* renamed from: d */
        public int mo11304d(View view) {
            return 0;
        }

        /* renamed from: e */
        public int mo11116e(View view) {
            return 0;
        }

        /* renamed from: f */
        public void mo22391f(int i, int i2) {
        }

        /* renamed from: g */
        public boolean mo22390g(int i) {
            return false;
        }

        /* renamed from: h */
        public void mo22389h(int i, int i2) {
        }

        /* renamed from: i */
        public void mo11303i(View view, int i) {
        }

        /* renamed from: j */
        public abstract void mo11115j(int i);

        /* renamed from: k */
        public abstract void mo11114k(View view, int i, int i2, int i3, int i4);

        /* renamed from: l */
        public abstract void mo11113l(View view, float f, float f2);

        /* renamed from: m */
        public abstract boolean mo11112m(View view, int i);
    }

    private C1190c(Context context, ViewGroup viewGroup, AbstractC1193c abstractC1193c) {
        if (viewGroup != null) {
            if (abstractC1193c == null) {
                throw new IllegalArgumentException("Callback may not be null");
            }
            this.f5844v = viewGroup;
            this.f5841s = abstractC1193c;
            ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
            this.f5838p = (int) ((context.getResources().getDisplayMetrics().density * 20.0f) + 0.5f);
            this.f5825c = viewConfiguration.getScaledTouchSlop();
            this.f5836n = viewConfiguration.getScaledMaximumFlingVelocity();
            this.f5837o = viewConfiguration.getScaledMinimumFlingVelocity();
            this.f5840r = new OverScroller(context, f5823a);
            return;
        }
        throw new IllegalArgumentException("Parent view may not be null");
    }

    /* renamed from: D */
    private boolean m22432D(int i) {
        if (!m22433C(i)) {
            Log.e("ViewDragHelper", "Ignoring pointerId=" + i + " because ACTION_DOWN was not received for this pointer before ACTION_MOVE. It likely happened because  ViewDragHelper did not receive all the events in the event stream.");
            return false;
        }
        return true;
    }

    /* renamed from: G */
    private void m22429G() {
        this.f5835m.computeCurrentVelocity(IjkMediaCodecInfo.RANK_MAX, this.f5836n);
        m22402q(m22411h(this.f5835m.getXVelocity(this.f5826d), this.f5837o, this.f5836n), m22411h(this.f5835m.getYVelocity(this.f5826d), this.f5837o, this.f5836n));
    }

    /* renamed from: H */
    private void m22428H(float f, float f2, int i) {
        int i2 = 1;
        if (!m22415d(f, f2, i, 1)) {
            i2 = 0;
        }
        if (m22415d(f2, f, i, 4)) {
            i2 |= 4;
        }
        if (m22415d(f, f2, i, 2)) {
            i2 |= 2;
        }
        if (m22415d(f2, f, i, 8)) {
            i2 |= 8;
        }
        if (i2 != 0) {
            int[] iArr = this.f5832j;
            iArr[i] = iArr[i] | i2;
            this.f5841s.mo22391f(i2, i);
        }
    }

    /* renamed from: I */
    private void m22427I(float f, float f2, int i) {
        m22399t(i);
        float[] fArr = this.f5827e;
        this.f5829g[i] = f;
        fArr[i] = f;
        float[] fArr2 = this.f5828f;
        this.f5830h[i] = f2;
        fArr2[i] = f2;
        this.f5831i[i] = m22394y((int) f, (int) f2);
        this.f5834l |= 1 << i;
    }

    /* renamed from: J */
    private void m22426J(MotionEvent motionEvent) {
        int pointerCount = motionEvent.getPointerCount();
        for (int i = 0; i < pointerCount; i++) {
            int pointerId = motionEvent.getPointerId(i);
            if (m22432D(pointerId)) {
                float x = motionEvent.getX(i);
                float y = motionEvent.getY(i);
                this.f5829g[pointerId] = x;
                this.f5830h[pointerId] = y;
            }
        }
    }

    /* renamed from: d */
    private boolean m22415d(float f, float f2, int i, int i2) {
        float abs = Math.abs(f);
        float abs2 = Math.abs(f2);
        if ((this.f5831i[i] & i2) != i2 || (this.f5839q & i2) == 0 || (this.f5833k[i] & i2) == i2 || (this.f5832j[i] & i2) == i2) {
            return false;
        }
        int i3 = this.f5825c;
        if (abs <= i3 && abs2 <= i3) {
            return false;
        }
        if (abs >= abs2 * 0.5f || !this.f5841s.mo22390g(i2)) {
            return (this.f5832j[i] & i2) == 0 && abs > ((float) this.f5825c);
        }
        int[] iArr = this.f5833k;
        iArr[i] = iArr[i] | i2;
        return false;
    }

    /* renamed from: g */
    private boolean m22412g(View view, float f, float f2) {
        if (view == null) {
            return false;
        }
        boolean z = this.f5841s.mo11304d(view) > 0;
        boolean z2 = this.f5841s.mo11116e(view) > 0;
        if (!z || !z2) {
            return z ? Math.abs(f) > ((float) this.f5825c) : z2 && Math.abs(f2) > ((float) this.f5825c);
        }
        int i = this.f5825c;
        return (f * f) + (f2 * f2) > ((float) (i * i));
    }

    /* renamed from: h */
    private float m22411h(float f, float f2, float f3) {
        float abs = Math.abs(f);
        if (abs < f2) {
            return 0.0f;
        }
        return abs > f3 ? f > 0.0f ? f3 : -f3 : f;
    }

    /* renamed from: i */
    private int m22410i(int i, int i2, int i3) {
        int abs = Math.abs(i);
        if (abs < i2) {
            return 0;
        }
        return abs > i3 ? i > 0 ? i3 : -i3 : i;
    }

    /* renamed from: j */
    private void m22409j() {
        float[] fArr = this.f5827e;
        if (fArr == null) {
            return;
        }
        Arrays.fill(fArr, 0.0f);
        Arrays.fill(this.f5828f, 0.0f);
        Arrays.fill(this.f5829g, 0.0f);
        Arrays.fill(this.f5830h, 0.0f);
        Arrays.fill(this.f5831i, 0);
        Arrays.fill(this.f5832j, 0);
        Arrays.fill(this.f5833k, 0);
        this.f5834l = 0;
    }

    /* renamed from: k */
    private void m22408k(int i) {
        if (this.f5827e == null || !m22433C(i)) {
            return;
        }
        this.f5827e[i] = 0.0f;
        this.f5828f[i] = 0.0f;
        this.f5829g[i] = 0.0f;
        this.f5830h[i] = 0.0f;
        this.f5831i[i] = 0;
        this.f5832j[i] = 0;
        this.f5833k[i] = 0;
        this.f5834l = (~(1 << i)) & this.f5834l;
    }

    /* renamed from: l */
    private int m22407l(int i, int i2, int i3) {
        if (i == 0) {
            return 0;
        }
        int width = this.f5844v.getWidth();
        float f = width / 2;
        float m22401r = f + (m22401r(Math.min(1.0f, Math.abs(i) / width)) * f);
        int abs = Math.abs(i2);
        return Math.min(abs > 0 ? Math.round(Math.abs(m22401r / abs) * 1000.0f) * 4 : (int) (((Math.abs(i) / i3) + 1.0f) * 256.0f), 600);
    }

    /* renamed from: m */
    private int m22406m(View view, int i, int i2, int i3, int i4) {
        float f;
        float f2;
        float f3;
        float f4;
        int m22410i = m22410i(i3, (int) this.f5837o, (int) this.f5836n);
        int m22410i2 = m22410i(i4, (int) this.f5837o, (int) this.f5836n);
        int abs = Math.abs(i);
        int abs2 = Math.abs(i2);
        int abs3 = Math.abs(m22410i);
        int abs4 = Math.abs(m22410i2);
        int i5 = abs3 + abs4;
        int i6 = abs + abs2;
        if (m22410i != 0) {
            f = abs3;
            f2 = i5;
        } else {
            f = abs;
            f2 = i6;
        }
        float f5 = f / f2;
        if (m22410i2 != 0) {
            f3 = abs4;
            f4 = i5;
        } else {
            f3 = abs2;
            f4 = i6;
        }
        return (int) ((m22407l(i, m22410i, this.f5841s.mo11304d(view)) * f5) + (m22407l(i2, m22410i2, this.f5841s.mo11116e(view)) * (f3 / f4)));
    }

    /* renamed from: o */
    public static C1190c m22404o(ViewGroup viewGroup, float f, AbstractC1193c abstractC1193c) {
        C1190c m22403p = m22403p(viewGroup, abstractC1193c);
        m22403p.f5825c = (int) (m22403p.f5825c * (1.0f / f));
        return m22403p;
    }

    /* renamed from: p */
    public static C1190c m22403p(ViewGroup viewGroup, AbstractC1193c abstractC1193c) {
        return new C1190c(viewGroup.getContext(), viewGroup, abstractC1193c);
    }

    /* renamed from: q */
    private void m22402q(float f, float f2) {
        this.f5843u = true;
        this.f5841s.mo11113l(this.f5842t, f, f2);
        this.f5843u = false;
        if (this.f5824b == 1) {
            m22425K(0);
        }
    }

    /* renamed from: r */
    private float m22401r(float f) {
        return (float) Math.sin((f - 0.5f) * 0.47123894f);
    }

    /* renamed from: s */
    private void m22400s(int i, int i2, int i3, int i4) {
        int left = this.f5842t.getLeft();
        int top = this.f5842t.getTop();
        if (i3 != 0) {
            i = this.f5841s.mo11118a(this.f5842t, i, i3);
            C1158w.m22604X(this.f5842t, i - left);
        }
        int i5 = i;
        if (i4 != 0) {
            i2 = this.f5841s.mo11117b(this.f5842t, i2, i4);
            C1158w.m22603Y(this.f5842t, i2 - top);
        }
        int i6 = i2;
        if (i3 == 0 && i4 == 0) {
            return;
        }
        this.f5841s.mo11114k(this.f5842t, i5, i6, i5 - left, i6 - top);
    }

    /* renamed from: t */
    private void m22399t(int i) {
        float[] fArr = this.f5827e;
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
                float[] fArr6 = this.f5828f;
                System.arraycopy(fArr6, 0, fArr3, 0, fArr6.length);
                float[] fArr7 = this.f5829g;
                System.arraycopy(fArr7, 0, fArr4, 0, fArr7.length);
                float[] fArr8 = this.f5830h;
                System.arraycopy(fArr8, 0, fArr5, 0, fArr8.length);
                int[] iArr4 = this.f5831i;
                System.arraycopy(iArr4, 0, iArr, 0, iArr4.length);
                int[] iArr5 = this.f5832j;
                System.arraycopy(iArr5, 0, iArr2, 0, iArr5.length);
                int[] iArr6 = this.f5833k;
                System.arraycopy(iArr6, 0, iArr3, 0, iArr6.length);
            }
            this.f5827e = fArr2;
            this.f5828f = fArr3;
            this.f5829g = fArr4;
            this.f5830h = fArr5;
            this.f5831i = iArr;
            this.f5832j = iArr2;
            this.f5833k = iArr3;
        }
    }

    /* renamed from: v */
    private boolean m22397v(int i, int i2, int i3, int i4) {
        int left = this.f5842t.getLeft();
        int top = this.f5842t.getTop();
        int i5 = i - left;
        int i6 = i2 - top;
        if (i5 == 0 && i6 == 0) {
            this.f5840r.abortAnimation();
            m22425K(0);
            return false;
        }
        this.f5840r.startScroll(left, top, i5, i6, m22406m(this.f5842t, i5, i6, i3, i4));
        m22425K(2);
        return true;
    }

    /* renamed from: y */
    private int m22394y(int i, int i2) {
        int i3 = i < this.f5844v.getLeft() + this.f5838p ? 1 : 0;
        if (i2 < this.f5844v.getTop() + this.f5838p) {
            i3 |= 4;
        }
        if (i > this.f5844v.getRight() - this.f5838p) {
            i3 |= 2;
        }
        return i2 > this.f5844v.getBottom() - this.f5838p ? i3 | 8 : i3;
    }

    /* renamed from: A */
    public int m22435A() {
        return this.f5824b;
    }

    /* renamed from: B */
    public boolean m22434B(int i, int i2) {
        return m22431E(this.f5842t, i, i2);
    }

    /* renamed from: C */
    public boolean m22433C(int i) {
        return ((1 << i) & this.f5834l) != 0;
    }

    /* renamed from: E */
    public boolean m22431E(View view, int i, int i2) {
        return view != null && i >= view.getLeft() && i < view.getRight() && i2 >= view.getTop() && i2 < view.getBottom();
    }

    /* renamed from: F */
    public void m22430F(MotionEvent motionEvent) {
        int i;
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            m22417b();
        }
        if (this.f5835m == null) {
            this.f5835m = VelocityTracker.obtain();
        }
        this.f5835m.addMovement(motionEvent);
        int i2 = 0;
        if (actionMasked == 0) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            int pointerId = motionEvent.getPointerId(0);
            View m22398u = m22398u((int) x, (int) y);
            m22427I(x, y, pointerId);
            m22419Q(m22398u, pointerId);
            int i3 = this.f5831i[pointerId];
            int i4 = this.f5839q;
            if ((i3 & i4) == 0) {
                return;
            }
            this.f5841s.mo22389h(i3 & i4, pointerId);
            return;
        }
        if (actionMasked != 1) {
            if (actionMasked == 2) {
                if (this.f5824b != 1) {
                    int pointerCount = motionEvent.getPointerCount();
                    while (i2 < pointerCount) {
                        int pointerId2 = motionEvent.getPointerId(i2);
                        if (m22432D(pointerId2)) {
                            float x2 = motionEvent.getX(i2);
                            float y2 = motionEvent.getY(i2);
                            float f = x2 - this.f5827e[pointerId2];
                            float f2 = y2 - this.f5828f[pointerId2];
                            m22428H(f, f2, pointerId2);
                            if (this.f5824b != 1) {
                                View m22398u2 = m22398u((int) x2, (int) y2);
                                if (m22412g(m22398u2, f, f2) && m22419Q(m22398u2, pointerId2)) {
                                    break;
                                }
                            } else {
                                break;
                            }
                        }
                        i2++;
                    }
                } else if (!m22432D(this.f5826d)) {
                    return;
                } else {
                    int findPointerIndex = motionEvent.findPointerIndex(this.f5826d);
                    float x3 = motionEvent.getX(findPointerIndex);
                    float y3 = motionEvent.getY(findPointerIndex);
                    float[] fArr = this.f5829g;
                    int i5 = this.f5826d;
                    int i6 = (int) (x3 - fArr[i5]);
                    int i7 = (int) (y3 - this.f5830h[i5]);
                    m22400s(this.f5842t.getLeft() + i6, this.f5842t.getTop() + i7, i6, i7);
                }
                m22426J(motionEvent);
                return;
            } else if (actionMasked != 3) {
                if (actionMasked == 5) {
                    int pointerId3 = motionEvent.getPointerId(actionIndex);
                    float x4 = motionEvent.getX(actionIndex);
                    float y4 = motionEvent.getY(actionIndex);
                    m22427I(x4, y4, pointerId3);
                    if (this.f5824b != 0) {
                        if (!m22434B((int) x4, (int) y4)) {
                            return;
                        }
                        m22419Q(this.f5842t, pointerId3);
                        return;
                    }
                    m22419Q(m22398u((int) x4, (int) y4), pointerId3);
                    int i8 = this.f5831i[pointerId3];
                    int i9 = this.f5839q;
                    if ((i8 & i9) == 0) {
                        return;
                    }
                    this.f5841s.mo22389h(i8 & i9, pointerId3);
                    return;
                } else if (actionMasked != 6) {
                    return;
                } else {
                    int pointerId4 = motionEvent.getPointerId(actionIndex);
                    if (this.f5824b == 1 && pointerId4 == this.f5826d) {
                        int pointerCount2 = motionEvent.getPointerCount();
                        while (true) {
                            if (i2 >= pointerCount2) {
                                i = -1;
                                break;
                            }
                            int pointerId5 = motionEvent.getPointerId(i2);
                            if (pointerId5 != this.f5826d) {
                                View m22398u3 = m22398u((int) motionEvent.getX(i2), (int) motionEvent.getY(i2));
                                View view = this.f5842t;
                                if (m22398u3 == view && m22419Q(view, pointerId5)) {
                                    i = this.f5826d;
                                    break;
                                }
                            }
                            i2++;
                        }
                        if (i == -1) {
                            m22429G();
                        }
                    }
                    m22408k(pointerId4);
                    return;
                }
            } else if (this.f5824b == 1) {
                m22402q(0.0f, 0.0f);
            }
        } else if (this.f5824b == 1) {
            m22429G();
        }
        m22417b();
    }

    /* renamed from: K */
    void m22425K(int i) {
        this.f5844v.removeCallbacks(this.f5845w);
        if (this.f5824b != i) {
            this.f5824b = i;
            this.f5841s.mo11115j(i);
            if (this.f5824b != 0) {
                return;
            }
            this.f5842t = null;
        }
    }

    /* renamed from: L */
    public void m22424L(int i) {
        this.f5839q = i;
    }

    /* renamed from: M */
    public void m22423M(float f) {
        this.f5837o = f;
    }

    /* renamed from: N */
    public boolean m22422N(int i, int i2) {
        if (this.f5843u) {
            return m22397v(i, i2, (int) this.f5835m.getXVelocity(this.f5826d), (int) this.f5835m.getYVelocity(this.f5826d));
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
    public boolean m22421O(MotionEvent motionEvent) {
        boolean z;
        View m22398u;
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            m22417b();
        }
        if (this.f5835m == null) {
            this.f5835m = VelocityTracker.obtain();
        }
        this.f5835m.addMovement(motionEvent);
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked != 2) {
                    if (actionMasked != 3) {
                        if (actionMasked == 5) {
                            int pointerId = motionEvent.getPointerId(actionIndex);
                            float x = motionEvent.getX(actionIndex);
                            float y = motionEvent.getY(actionIndex);
                            m22427I(x, y, pointerId);
                            int i = this.f5824b;
                            if (i == 0) {
                                int i2 = this.f5831i[pointerId];
                                int i3 = this.f5839q;
                                if ((i2 & i3) != 0) {
                                    this.f5841s.mo22389h(i2 & i3, pointerId);
                                }
                            } else if (i == 2 && (m22398u = m22398u((int) x, (int) y)) == this.f5842t) {
                                m22419Q(m22398u, pointerId);
                            }
                        } else if (actionMasked == 6) {
                            m22408k(motionEvent.getPointerId(actionIndex));
                        }
                    }
                } else if (this.f5827e != null && this.f5828f != null) {
                    int pointerCount = motionEvent.getPointerCount();
                    for (int i4 = 0; i4 < pointerCount; i4++) {
                        int pointerId2 = motionEvent.getPointerId(i4);
                        if (m22432D(pointerId2)) {
                            float x2 = motionEvent.getX(i4);
                            float y2 = motionEvent.getY(i4);
                            float f = x2 - this.f5827e[pointerId2];
                            float f2 = y2 - this.f5828f[pointerId2];
                            View m22398u2 = m22398u((int) x2, (int) y2);
                            boolean z2 = m22398u2 != null && m22412g(m22398u2, f, f2);
                            if (z2) {
                                int left = m22398u2.getLeft();
                                int i5 = (int) f;
                                int mo11118a = this.f5841s.mo11118a(m22398u2, left + i5, i5);
                                int top = m22398u2.getTop();
                                int i6 = (int) f2;
                                int mo11117b = this.f5841s.mo11117b(m22398u2, top + i6, i6);
                                int mo11304d = this.f5841s.mo11304d(m22398u2);
                                int mo11116e = this.f5841s.mo11116e(m22398u2);
                                if (mo11304d != 0) {
                                    if (mo11304d > 0) {
                                    }
                                }
                                if (mo11116e == 0) {
                                    break;
                                } else if (mo11116e > 0 && mo11117b == top) {
                                    break;
                                }
                            }
                            m22428H(f, f2, pointerId2);
                            if (this.f5824b != 1) {
                                if (z2 && m22419Q(m22398u2, pointerId2)) {
                                    break;
                                }
                            } else {
                                break;
                            }
                        }
                    }
                    m22426J(motionEvent);
                }
                z = false;
            }
            m22417b();
            z = false;
        } else {
            float x3 = motionEvent.getX();
            float y3 = motionEvent.getY();
            z = false;
            int pointerId3 = motionEvent.getPointerId(0);
            m22427I(x3, y3, pointerId3);
            View m22398u3 = m22398u((int) x3, (int) y3);
            if (m22398u3 == this.f5842t && this.f5824b == 2) {
                m22419Q(m22398u3, pointerId3);
            }
            int i7 = this.f5831i[pointerId3];
            int i8 = this.f5839q;
            if ((i7 & i8) != 0) {
                this.f5841s.mo22389h(i7 & i8, pointerId3);
            }
        }
        if (this.f5824b == 1) {
            return true;
        }
        return z;
    }

    /* renamed from: P */
    public boolean m22420P(View view, int i, int i2) {
        this.f5842t = view;
        this.f5826d = -1;
        boolean m22397v = m22397v(i, i2, 0, 0);
        if (!m22397v && this.f5824b == 0 && this.f5842t != null) {
            this.f5842t = null;
        }
        return m22397v;
    }

    /* renamed from: Q */
    boolean m22419Q(View view, int i) {
        if (view == this.f5842t && this.f5826d == i) {
            return true;
        }
        if (view == null || !this.f5841s.mo11112m(view, i)) {
            return false;
        }
        this.f5826d = i;
        m22416c(view, i);
        return true;
    }

    /* renamed from: a */
    public void m22418a() {
        m22417b();
        if (this.f5824b == 2) {
            int currX = this.f5840r.getCurrX();
            int currY = this.f5840r.getCurrY();
            this.f5840r.abortAnimation();
            int currX2 = this.f5840r.getCurrX();
            int currY2 = this.f5840r.getCurrY();
            this.f5841s.mo11114k(this.f5842t, currX2, currY2, currX2 - currX, currY2 - currY);
        }
        m22425K(0);
    }

    /* renamed from: b */
    public void m22417b() {
        this.f5826d = -1;
        m22409j();
        VelocityTracker velocityTracker = this.f5835m;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f5835m = null;
        }
    }

    /* renamed from: c */
    public void m22416c(View view, int i) {
        if (view.getParent() == this.f5844v) {
            this.f5842t = view;
            this.f5826d = i;
            this.f5841s.mo11303i(view, i);
            m22425K(1);
            return;
        }
        throw new IllegalArgumentException("captureChildView: parameter must be a descendant of the ViewDragHelper's tracked parent view (" + this.f5844v + ")");
    }

    /* renamed from: e */
    public boolean m22414e(int i) {
        int length = this.f5827e.length;
        for (int i2 = 0; i2 < length; i2++) {
            if (m22413f(i, i2)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: f */
    public boolean m22413f(int i, int i2) {
        if (!m22433C(i2)) {
            return false;
        }
        boolean z = (i & 1) == 1;
        boolean z2 = (i & 2) == 2;
        float f = this.f5829g[i2] - this.f5827e[i2];
        float f2 = this.f5830h[i2] - this.f5828f[i2];
        if (!z || !z2) {
            return z ? Math.abs(f) > ((float) this.f5825c) : z2 && Math.abs(f2) > ((float) this.f5825c);
        }
        int i3 = this.f5825c;
        return (f * f) + (f2 * f2) > ((float) (i3 * i3));
    }

    /* renamed from: n */
    public boolean m22405n(boolean z) {
        if (this.f5824b == 2) {
            boolean computeScrollOffset = this.f5840r.computeScrollOffset();
            int currX = this.f5840r.getCurrX();
            int currY = this.f5840r.getCurrY();
            int left = currX - this.f5842t.getLeft();
            int top = currY - this.f5842t.getTop();
            if (left != 0) {
                C1158w.m22604X(this.f5842t, left);
            }
            if (top != 0) {
                C1158w.m22603Y(this.f5842t, top);
            }
            if (left != 0 || top != 0) {
                this.f5841s.mo11114k(this.f5842t, currX, currY, left, top);
            }
            if (computeScrollOffset && currX == this.f5840r.getFinalX() && currY == this.f5840r.getFinalY()) {
                this.f5840r.abortAnimation();
                computeScrollOffset = false;
            }
            if (!computeScrollOffset) {
                if (z) {
                    this.f5844v.post(this.f5845w);
                } else {
                    m22425K(0);
                }
            }
        }
        return this.f5824b == 2;
    }

    /* renamed from: u */
    public View m22398u(int i, int i2) {
        for (int childCount = this.f5844v.getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = this.f5844v.getChildAt(this.f5841s.m22392c(childCount));
            if (i >= childAt.getLeft() && i < childAt.getRight() && i2 >= childAt.getTop() && i2 < childAt.getBottom()) {
                return childAt;
            }
        }
        return null;
    }

    /* renamed from: w */
    public View m22396w() {
        return this.f5842t;
    }

    /* renamed from: x */
    public int m22395x() {
        return this.f5838p;
    }

    /* renamed from: z */
    public int m22393z() {
        return this.f5825c;
    }
}
