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
import p006b.p028g.p038l.C1132w;
import p485tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* renamed from: b.i.b.c */
/* loaded from: classes.dex */
public class C1164c {

    /* renamed from: a */
    private static final Interpolator f5832a = new animationInterpolatorC1165a();

    /* renamed from: b */
    private int f5833b;

    /* renamed from: c */
    private int f5834c;

    /* renamed from: e */
    private float[] f5836e;

    /* renamed from: f */
    private float[] f5837f;

    /* renamed from: g */
    private float[] f5838g;

    /* renamed from: h */
    private float[] f5839h;

    /* renamed from: i */
    private int[] f5840i;

    /* renamed from: j */
    private int[] f5841j;

    /* renamed from: k */
    private int[] f5842k;

    /* renamed from: l */
    private int f5843l;

    /* renamed from: m */
    private VelocityTracker f5844m;

    /* renamed from: n */
    private float f5845n;

    /* renamed from: o */
    private float f5846o;

    /* renamed from: p */
    private int f5847p;

    /* renamed from: q */
    private int f5848q;

    /* renamed from: r */
    private OverScroller f5849r;

    /* renamed from: s */
    private final AbstractC1167c f5850s;

    /* renamed from: t */
    private View f5851t;

    /* renamed from: u */
    private boolean f5852u;

    /* renamed from: v */
    private final ViewGroup f5853v;

    /* renamed from: d */
    private int f5835d = -1;

    /* renamed from: w */
    private final Runnable f5854w = new RunnableC1166b();

    /* renamed from: b.i.b.c$a  reason: invalid class name */
    /* loaded from: classes.dex */
    static class animationInterpolatorC1165a implements Interpolator {
        animationInterpolatorC1165a() {
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f) {
            float f2 = f - 1.0f;
            return (f2 * f2 * f2 * f2 * f2) + 1.0f;
        }
    }

    /* renamed from: b.i.b.c$b */
    /* loaded from: classes.dex */
    class RunnableC1166b implements Runnable {
        RunnableC1166b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C1164c.this.mo6177K(0);
        }
    }

    /* renamed from: b.i.b.c$c */
    /* loaded from: classes.dex */
    public static abstract class AbstractC1167c {
        /* renamed from: a */
        public abstract int mo2940a(View view, int i, int i2);

        /* renamed from: b */
        public abstract int mo2941b(View view, int i, int i2);

        /* renamed from: c */
        public int mo6196c(int i) {
            return i;
        }

        /* renamed from: d */
        public int mo2942d(View view) {
            return 0;
        }

        /* renamed from: e */
        public int mo6197e(View view) {
            return 0;
        }

        /* renamed from: f */
        public void mo2943f(int i, int i2) {
        }

        /* renamed from: g */
        public boolean mo2944g(int i) {
            return false;
        }

        /* renamed from: h */
        public void mo2945h(int i, int i2) {
        }

        /* renamed from: i */
        public void mo2946i(View view, int i) {
        }

        /* renamed from: j */
        public abstract void mo2947j(int i);

        /* renamed from: k */
        public abstract void mo2948k(View view, int i, int i2, int i3, int i4);

        /* renamed from: l */
        public abstract void mo2949l(View view, float f, float f2);

        /* renamed from: m */
        public abstract boolean mo2950m(View view, int i);
    }

    private C1164c(Context context, ViewGroup viewGroup, AbstractC1167c abstractC1167c) {
        if (viewGroup != null) {
            if (abstractC1167c == null) {
                throw new IllegalArgumentException("Callback may not be null");
            }
            this.f5853v = viewGroup;
            this.f5850s = abstractC1167c;
            ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
            this.f5847p = (int) ((context.getResources().getDisplayMetrics().density * 20.0f) + 0.5f);
            this.f5834c = viewConfiguration.getScaledTouchSlop();
            this.f5845n = viewConfiguration.getScaledMaximumFlingVelocity();
            this.f5846o = viewConfiguration.getScaledMinimumFlingVelocity();
            this.f5849r = new OverScroller(context, f5832a);
            return;
        }
        throw new IllegalArgumentException("Parent view may not be null");
    }

    /* renamed from: D */
    private boolean m6483D(int i) {
        if (!mo6174C(i)) {
            Log.e("ViewDragHelper", "Ignoring pointerId=" + i + " because ACTION_DOWN was not received for this pointer before ACTION_MOVE. It likely happened because  ViewDragHelper did not receive all the events in the event stream.");
            return false;
        }
        return true;
    }

    /* renamed from: G */
    private void m6484G() {
        this.f5844m.computeCurrentVelocity(IjkMediaCodecInfo.RANK_MAX, this.f5845n);
        m6498q(m6490h(this.f5844m.getXVelocity(this.f5835d), this.f5846o, this.f5845n), m6490h(this.f5844m.getYVelocity(this.f5835d), this.f5846o, this.f5845n));
    }

    /* renamed from: H */
    private void m6485H(float f, float f2, int i) {
        int i2 = 1;
        if (!m6488d(f, f2, i, 1)) {
            i2 = 0;
        }
        if (m6488d(f2, f, i, 4)) {
            i2 |= 4;
        }
        if (m6488d(f, f2, i, 2)) {
            i2 |= 2;
        }
        if (m6488d(f2, f, i, 8)) {
            i2 |= 8;
        }
        if (i2 != 0) {
            int[] iArr = this.f5841j;
            iArr[i] = iArr[i] | i2;
            this.f5850s.mo2943f(i2, i);
        }
    }

    /* renamed from: I */
    private void m6486I(float f, float f2, int i) {
        m6501t(i);
        float[] fArr = this.f5836e;
        this.f5838g[i] = f;
        fArr[i] = f;
        float[] fArr2 = this.f5837f;
        this.f5839h[i] = f2;
        fArr2[i] = f2;
        this.f5840i[i] = m6503y((int) f, (int) f2);
        this.f5843l |= 1 << i;
    }

    /* renamed from: J */
    private void m6487J(MotionEvent motionEvent) {
        int pointerCount = motionEvent.getPointerCount();
        for (int i = 0; i < pointerCount; i++) {
            int pointerId = motionEvent.getPointerId(i);
            if (m6483D(pointerId)) {
                float x = motionEvent.getX(i);
                float y = motionEvent.getY(i);
                this.f5838g[pointerId] = x;
                this.f5839h[pointerId] = y;
            }
        }
    }

    /* renamed from: d */
    private boolean m6488d(float f, float f2, int i, int i2) {
        float abs = Math.abs(f);
        float abs2 = Math.abs(f2);
        if ((this.f5840i[i] & i2) != i2 || (this.f5848q & i2) == 0 || (this.f5842k[i] & i2) == i2 || (this.f5841j[i] & i2) == i2) {
            return false;
        }
        int i3 = this.f5834c;
        if (abs <= i3 && abs2 <= i3) {
            return false;
        }
        if (abs >= abs2 * 0.5f || !this.f5850s.mo2944g(i2)) {
            return (this.f5841j[i] & i2) == 0 && abs > ((float) this.f5834c);
        }
        int[] iArr = this.f5842k;
        iArr[i] = iArr[i] | i2;
        return false;
    }

    /* renamed from: g */
    private boolean m6489g(View view, float f, float f2) {
        if (view == null) {
            return false;
        }
        boolean z = this.f5850s.mo2942d(view) > 0;
        boolean z2 = this.f5850s.mo6197e(view) > 0;
        if (!z || !z2) {
            return z ? Math.abs(f) > ((float) this.f5834c) : z2 && Math.abs(f2) > ((float) this.f5834c);
        }
        int i = this.f5834c;
        return (f * f) + (f2 * f2) > ((float) (i * i));
    }

    /* renamed from: h */
    private float m6490h(float f, float f2, float f3) {
        float abs = Math.abs(f);
        if (abs < f2) {
            return 0.0f;
        }
        return abs > f3 ? f > 0.0f ? f3 : -f3 : f;
    }

    /* renamed from: i */
    private int m6491i(int i, int i2, int i3) {
        int abs = Math.abs(i);
        if (abs < i2) {
            return 0;
        }
        return abs > i3 ? i > 0 ? i3 : -i3 : i;
    }

    /* renamed from: j */
    private void m6492j() {
        float[] fArr = this.f5836e;
        if (fArr == null) {
            return;
        }
        Arrays.fill(fArr, 0.0f);
        Arrays.fill(this.f5837f, 0.0f);
        Arrays.fill(this.f5838g, 0.0f);
        Arrays.fill(this.f5839h, 0.0f);
        Arrays.fill(this.f5840i, 0);
        Arrays.fill(this.f5841j, 0);
        Arrays.fill(this.f5842k, 0);
        this.f5843l = 0;
    }

    /* renamed from: k */
    private void m6493k(int i) {
        if (this.f5836e == null || !mo6174C(i)) {
            return;
        }
        this.f5836e[i] = 0.0f;
        this.f5837f[i] = 0.0f;
        this.f5838g[i] = 0.0f;
        this.f5839h[i] = 0.0f;
        this.f5840i[i] = 0;
        this.f5841j[i] = 0;
        this.f5842k[i] = 0;
        this.f5843l = (~(1 << i)) & this.f5843l;
    }

    /* renamed from: l */
    private int m6494l(int i, int i2, int i3) {
        if (i == 0) {
            return 0;
        }
        int width = this.f5853v.getWidth();
        float f = width / 2;
        float m6499r = f + (m6499r(Math.min(1.0f, Math.abs(i) / width)) * f);
        int abs = Math.abs(i2);
        return Math.min(abs > 0 ? Math.round(Math.abs(m6499r / abs) * 1000.0f) * 4 : (int) (((Math.abs(i) / i3) + 1.0f) * 256.0f), 600);
    }

    /* renamed from: m */
    private int m6495m(View view, int i, int i2, int i3, int i4) {
        float f;
        float f2;
        float f3;
        float f4;
        int m6491i = m6491i(i3, (int) this.f5846o, (int) this.f5845n);
        int m6491i2 = m6491i(i4, (int) this.f5846o, (int) this.f5845n);
        int abs = Math.abs(i);
        int abs2 = Math.abs(i2);
        int abs3 = Math.abs(m6491i);
        int abs4 = Math.abs(m6491i2);
        int i5 = abs3 + abs4;
        int i6 = abs + abs2;
        if (m6491i != 0) {
            f = abs3;
            f2 = i5;
        } else {
            f = abs;
            f2 = i6;
        }
        float f5 = f / f2;
        if (m6491i2 != 0) {
            f3 = abs4;
            f4 = i5;
        } else {
            f3 = abs2;
            f4 = i6;
        }
        return (int) ((m6494l(i, m6491i, this.f5850s.mo2942d(view)) * f5) + (m6494l(i2, m6491i2, this.f5850s.mo6197e(view)) * (f3 / f4)));
    }

    /* renamed from: o */
    public static C1164c m6496o(ViewGroup viewGroup, float f, AbstractC1167c abstractC1167c) {
        C1164c m6497p = m6497p(viewGroup, abstractC1167c);
        m6497p.f5834c = (int) (m6497p.f5834c * (1.0f / f));
        return m6497p;
    }

    /* renamed from: p */
    public static C1164c m6497p(ViewGroup viewGroup, AbstractC1167c abstractC1167c) {
        return new C1164c(viewGroup.getContext(), viewGroup, abstractC1167c);
    }

    /* renamed from: q */
    private void m6498q(float f, float f2) {
        this.f5852u = true;
        this.f5850s.mo2949l(this.f5851t, f, f2);
        this.f5852u = false;
        if (this.f5833b == 1) {
            mo6177K(0);
        }
    }

    /* renamed from: r */
    private float m6499r(float f) {
        return (float) Math.sin((f - 0.5f) * 0.47123894f);
    }

    /* renamed from: s */
    private void m6500s(int i, int i2, int i3, int i4) {
        int left = this.f5851t.getLeft();
        int top = this.f5851t.getTop();
        if (i3 != 0) {
            i = this.f5850s.mo2940a(this.f5851t, i, i3);
            C1132w.m6289X(this.f5851t, i - left);
        }
        int i5 = i;
        if (i4 != 0) {
            i2 = this.f5850s.mo2941b(this.f5851t, i2, i4);
            C1132w.m6290Y(this.f5851t, i2 - top);
        }
        int i6 = i2;
        if (i3 == 0 && i4 == 0) {
            return;
        }
        this.f5850s.mo2948k(this.f5851t, i5, i6, i5 - left, i6 - top);
    }

    /* renamed from: t */
    private void m6501t(int i) {
        float[] fArr = this.f5836e;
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
                float[] fArr6 = this.f5837f;
                System.arraycopy(fArr6, 0, fArr3, 0, fArr6.length);
                float[] fArr7 = this.f5838g;
                System.arraycopy(fArr7, 0, fArr4, 0, fArr7.length);
                float[] fArr8 = this.f5839h;
                System.arraycopy(fArr8, 0, fArr5, 0, fArr8.length);
                int[] iArr4 = this.f5840i;
                System.arraycopy(iArr4, 0, iArr, 0, iArr4.length);
                int[] iArr5 = this.f5841j;
                System.arraycopy(iArr5, 0, iArr2, 0, iArr5.length);
                int[] iArr6 = this.f5842k;
                System.arraycopy(iArr6, 0, iArr3, 0, iArr6.length);
            }
            this.f5836e = fArr2;
            this.f5837f = fArr3;
            this.f5838g = fArr4;
            this.f5839h = fArr5;
            this.f5840i = iArr;
            this.f5841j = iArr2;
            this.f5842k = iArr3;
        }
    }

    /* renamed from: v */
    private boolean m6502v(int i, int i2, int i3, int i4) {
        int left = this.f5851t.getLeft();
        int top = this.f5851t.getTop();
        int i5 = i - left;
        int i6 = i2 - top;
        if (i5 == 0 && i6 == 0) {
            this.f5849r.abortAnimation();
            mo6177K(0);
            return false;
        }
        this.f5849r.startScroll(left, top, i5, i6, m6495m(this.f5851t, i5, i6, i3, i4));
        mo6177K(2);
        return true;
    }

    /* renamed from: y */
    private int m6503y(int i, int i2) {
        int i3 = i < this.f5853v.getLeft() + this.f5847p ? 1 : 0;
        if (i2 < this.f5853v.getTop() + this.f5847p) {
            i3 |= 4;
        }
        if (i > this.f5853v.getRight() - this.f5847p) {
            i3 |= 2;
        }
        return i2 > this.f5853v.getBottom() - this.f5847p ? i3 | 8 : i3;
    }

    /* renamed from: A */
    public int mo6172A() {
        return this.f5833b;
    }

    /* renamed from: B */
    public boolean mo6173B(int i, int i2) {
        return mo6175E(this.f5851t, i, i2);
    }

    /* renamed from: C */
    public boolean mo6174C(int i) {
        return ((1 << i) & this.f5843l) != 0;
    }

    /* renamed from: E */
    public boolean mo6175E(View view, int i, int i2) {
        return view != null && i >= view.getLeft() && i < view.getRight() && i2 >= view.getTop() && i2 < view.getBottom();
    }

    /* renamed from: F */
    public void mo6176F(MotionEvent motionEvent) {
        int i;
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            mo6185b();
        }
        if (this.f5844m == null) {
            this.f5844m = VelocityTracker.obtain();
        }
        this.f5844m.addMovement(motionEvent);
        int i2 = 0;
        if (actionMasked == 0) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            int pointerId = motionEvent.getPointerId(0);
            View mo6190u = mo6190u((int) x, (int) y);
            m6486I(x, y, pointerId);
            mo6183Q(mo6190u, pointerId);
            int i3 = this.f5840i[pointerId];
            int i4 = this.f5848q;
            if ((i3 & i4) == 0) {
                return;
            }
            this.f5850s.mo2945h(i3 & i4, pointerId);
            return;
        }
        if (actionMasked != 1) {
            if (actionMasked == 2) {
                if (this.f5833b != 1) {
                    int pointerCount = motionEvent.getPointerCount();
                    while (i2 < pointerCount) {
                        int pointerId2 = motionEvent.getPointerId(i2);
                        if (m6483D(pointerId2)) {
                            float x2 = motionEvent.getX(i2);
                            float y2 = motionEvent.getY(i2);
                            float f = x2 - this.f5836e[pointerId2];
                            float f2 = y2 - this.f5837f[pointerId2];
                            m6485H(f, f2, pointerId2);
                            if (this.f5833b != 1) {
                                View mo6190u2 = mo6190u((int) x2, (int) y2);
                                if (m6489g(mo6190u2, f, f2) && mo6183Q(mo6190u2, pointerId2)) {
                                    break;
                                }
                            } else {
                                break;
                            }
                        }
                        i2++;
                    }
                } else if (!m6483D(this.f5835d)) {
                    return;
                } else {
                    int findPointerIndex = motionEvent.findPointerIndex(this.f5835d);
                    float x3 = motionEvent.getX(findPointerIndex);
                    float y3 = motionEvent.getY(findPointerIndex);
                    float[] fArr = this.f5838g;
                    int i5 = this.f5835d;
                    int i6 = (int) (x3 - fArr[i5]);
                    int i7 = (int) (y3 - this.f5839h[i5]);
                    m6500s(this.f5851t.getLeft() + i6, this.f5851t.getTop() + i7, i6, i7);
                }
                m6487J(motionEvent);
                return;
            } else if (actionMasked != 3) {
                if (actionMasked == 5) {
                    int pointerId3 = motionEvent.getPointerId(actionIndex);
                    float x4 = motionEvent.getX(actionIndex);
                    float y4 = motionEvent.getY(actionIndex);
                    m6486I(x4, y4, pointerId3);
                    if (this.f5833b != 0) {
                        if (!mo6173B((int) x4, (int) y4)) {
                            return;
                        }
                        mo6183Q(this.f5851t, pointerId3);
                        return;
                    }
                    mo6183Q(mo6190u((int) x4, (int) y4), pointerId3);
                    int i8 = this.f5840i[pointerId3];
                    int i9 = this.f5848q;
                    if ((i8 & i9) == 0) {
                        return;
                    }
                    this.f5850s.mo2945h(i8 & i9, pointerId3);
                    return;
                } else if (actionMasked != 6) {
                    return;
                } else {
                    int pointerId4 = motionEvent.getPointerId(actionIndex);
                    if (this.f5833b == 1 && pointerId4 == this.f5835d) {
                        int pointerCount2 = motionEvent.getPointerCount();
                        while (true) {
                            if (i2 >= pointerCount2) {
                                i = -1;
                                break;
                            }
                            int pointerId5 = motionEvent.getPointerId(i2);
                            if (pointerId5 != this.f5835d) {
                                View mo6190u3 = mo6190u((int) motionEvent.getX(i2), (int) motionEvent.getY(i2));
                                View view = this.f5851t;
                                if (mo6190u3 == view && mo6183Q(view, pointerId5)) {
                                    i = this.f5835d;
                                    break;
                                }
                            }
                            i2++;
                        }
                        if (i == -1) {
                            m6484G();
                        }
                    }
                    m6493k(pointerId4);
                    return;
                }
            } else if (this.f5833b == 1) {
                m6498q(0.0f, 0.0f);
            }
        } else if (this.f5833b == 1) {
            m6484G();
        }
        mo6185b();
    }

    /* renamed from: K */
    void mo6177K(int i) {
        this.f5853v.removeCallbacks(this.f5854w);
        if (this.f5833b != i) {
            this.f5833b = i;
            this.f5850s.mo2947j(i);
            if (this.f5833b != 0) {
                return;
            }
            this.f5851t = null;
        }
    }

    /* renamed from: L */
    public void mo6178L(int i) {
        this.f5848q = i;
    }

    /* renamed from: M */
    public void mo6179M(float f) {
        this.f5846o = f;
    }

    /* renamed from: N */
    public boolean mo6180N(int i, int i2) {
        if (this.f5852u) {
            return m6502v(i, i2, (int) this.f5844m.getXVelocity(this.f5835d), (int) this.f5844m.getYVelocity(this.f5835d));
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
    public boolean mo6181O(MotionEvent motionEvent) {
        boolean z;
        View mo6190u;
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            mo6185b();
        }
        if (this.f5844m == null) {
            this.f5844m = VelocityTracker.obtain();
        }
        this.f5844m.addMovement(motionEvent);
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked != 2) {
                    if (actionMasked != 3) {
                        if (actionMasked == 5) {
                            int pointerId = motionEvent.getPointerId(actionIndex);
                            float x = motionEvent.getX(actionIndex);
                            float y = motionEvent.getY(actionIndex);
                            m6486I(x, y, pointerId);
                            int i = this.f5833b;
                            if (i == 0) {
                                int i2 = this.f5840i[pointerId];
                                int i3 = this.f5848q;
                                if ((i2 & i3) != 0) {
                                    this.f5850s.mo2945h(i2 & i3, pointerId);
                                }
                            } else if (i == 2 && (mo6190u = mo6190u((int) x, (int) y)) == this.f5851t) {
                                mo6183Q(mo6190u, pointerId);
                            }
                        } else if (actionMasked == 6) {
                            m6493k(motionEvent.getPointerId(actionIndex));
                        }
                    }
                } else if (this.f5836e != null && this.f5837f != null) {
                    int pointerCount = motionEvent.getPointerCount();
                    for (int i4 = 0; i4 < pointerCount; i4++) {
                        int pointerId2 = motionEvent.getPointerId(i4);
                        if (m6483D(pointerId2)) {
                            float x2 = motionEvent.getX(i4);
                            float y2 = motionEvent.getY(i4);
                            float f = x2 - this.f5836e[pointerId2];
                            float f2 = y2 - this.f5837f[pointerId2];
                            View mo6190u2 = mo6190u((int) x2, (int) y2);
                            boolean z2 = mo6190u2 != null && m6489g(mo6190u2, f, f2);
                            if (z2) {
                                int left = mo6190u2.getLeft();
                                int i5 = (int) f;
                                int mo2940a = this.f5850s.mo2940a(mo6190u2, left + i5, i5);
                                int top = mo6190u2.getTop();
                                int i6 = (int) f2;
                                int mo2941b = this.f5850s.mo2941b(mo6190u2, top + i6, i6);
                                int mo2942d = this.f5850s.mo2942d(mo6190u2);
                                int mo6197e = this.f5850s.mo6197e(mo6190u2);
                                if (mo2942d != 0) {
                                    if (mo2942d > 0) {
                                    }
                                }
                                if (mo6197e == 0) {
                                    break;
                                } else if (mo6197e > 0 && mo2941b == top) {
                                    break;
                                }
                            }
                            m6485H(f, f2, pointerId2);
                            if (this.f5833b != 1) {
                                if (z2 && mo6183Q(mo6190u2, pointerId2)) {
                                    break;
                                }
                            } else {
                                break;
                            }
                        }
                    }
                    m6487J(motionEvent);
                }
                z = false;
            }
            mo6185b();
            z = false;
        } else {
            float x3 = motionEvent.getX();
            float y3 = motionEvent.getY();
            z = false;
            int pointerId3 = motionEvent.getPointerId(0);
            m6486I(x3, y3, pointerId3);
            View mo6190u3 = mo6190u((int) x3, (int) y3);
            if (mo6190u3 == this.f5851t && this.f5833b == 2) {
                mo6183Q(mo6190u3, pointerId3);
            }
            int i7 = this.f5840i[pointerId3];
            int i8 = this.f5848q;
            if ((i7 & i8) != 0) {
                this.f5850s.mo2945h(i7 & i8, pointerId3);
            }
        }
        if (this.f5833b == 1) {
            return true;
        }
        return z;
    }

    /* renamed from: P */
    public boolean mo6182P(View view, int i, int i2) {
        this.f5851t = view;
        this.f5835d = -1;
        boolean m6502v = m6502v(i, i2, 0, 0);
        if (!m6502v && this.f5833b == 0 && this.f5851t != null) {
            this.f5851t = null;
        }
        return m6502v;
    }

    /* renamed from: Q */
    boolean mo6183Q(View view, int i) {
        if (view == this.f5851t && this.f5835d == i) {
            return true;
        }
        if (view == null || !this.f5850s.mo2950m(view, i)) {
            return false;
        }
        this.f5835d = i;
        mo6186c(view, i);
        return true;
    }

    /* renamed from: a */
    public void mo6184a() {
        mo6185b();
        if (this.f5833b == 2) {
            int currX = this.f5849r.getCurrX();
            int currY = this.f5849r.getCurrY();
            this.f5849r.abortAnimation();
            int currX2 = this.f5849r.getCurrX();
            int currY2 = this.f5849r.getCurrY();
            this.f5850s.mo2948k(this.f5851t, currX2, currY2, currX2 - currX, currY2 - currY);
        }
        mo6177K(0);
    }

    /* renamed from: b */
    public void mo6185b() {
        this.f5835d = -1;
        m6492j();
        VelocityTracker velocityTracker = this.f5844m;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f5844m = null;
        }
    }

    /* renamed from: c */
    public void mo6186c(View view, int i) {
        if (view.getParent() == this.f5853v) {
            this.f5851t = view;
            this.f5835d = i;
            this.f5850s.mo2946i(view, i);
            mo6177K(1);
            return;
        }
        throw new IllegalArgumentException("captureChildView: parameter must be a descendant of the ViewDragHelper's tracked parent view (" + this.f5853v + ")");
    }

    /* renamed from: e */
    public boolean mo6187e(int i) {
        int length = this.f5836e.length;
        for (int i2 = 0; i2 < length; i2++) {
            if (mo6188f(i, i2)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: f */
    public boolean mo6188f(int i, int i2) {
        if (!mo6174C(i2)) {
            return false;
        }
        boolean z = (i & 1) == 1;
        boolean z2 = (i & 2) == 2;
        float f = this.f5838g[i2] - this.f5836e[i2];
        float f2 = this.f5839h[i2] - this.f5837f[i2];
        if (!z || !z2) {
            return z ? Math.abs(f) > ((float) this.f5834c) : z2 && Math.abs(f2) > ((float) this.f5834c);
        }
        int i3 = this.f5834c;
        return (f * f) + (f2 * f2) > ((float) (i3 * i3));
    }

    /* renamed from: n */
    public boolean mo6189n(boolean z) {
        if (this.f5833b == 2) {
            boolean computeScrollOffset = this.f5849r.computeScrollOffset();
            int currX = this.f5849r.getCurrX();
            int currY = this.f5849r.getCurrY();
            int left = currX - this.f5851t.getLeft();
            int top = currY - this.f5851t.getTop();
            if (left != 0) {
                C1132w.m6289X(this.f5851t, left);
            }
            if (top != 0) {
                C1132w.m6290Y(this.f5851t, top);
            }
            if (left != 0 || top != 0) {
                this.f5850s.mo2948k(this.f5851t, currX, currY, left, top);
            }
            if (computeScrollOffset && currX == this.f5849r.getFinalX() && currY == this.f5849r.getFinalY()) {
                this.f5849r.abortAnimation();
                computeScrollOffset = false;
            }
            if (!computeScrollOffset) {
                if (z) {
                    this.f5853v.post(this.f5854w);
                } else {
                    mo6177K(0);
                }
            }
        }
        return this.f5833b == 2;
    }

    /* renamed from: u */
    public View mo6190u(int i, int i2) {
        for (int childCount = this.f5853v.getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = this.f5853v.getChildAt(this.f5850s.mo6196c(childCount));
            if (i >= childAt.getLeft() && i < childAt.getRight() && i2 >= childAt.getTop() && i2 < childAt.getBottom()) {
                return childAt;
            }
        }
        return null;
    }

    /* renamed from: w */
    public View mo6191w() {
        return this.f5851t;
    }

    /* renamed from: x */
    public int mo6192x() {
        return this.f5847p;
    }

    /* renamed from: z */
    public int mo6193z() {
        return this.f5834c;
    }
}
