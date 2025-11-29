package tencent.p644u0;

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
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import tencent.p458o0.ViewCompat;
import tencent.p583s1.outline;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* compiled from: ViewDragHelper.java */
/* renamed from: tencent.u0.e */
/* loaded from: classes.dex */
public class C5549e {

    /* renamed from: w */
    public static final Interpolator f20955w = new animationInterpolatorC5550a();

    /* renamed from: a */
    public int f20956a;

    /* renamed from: b */
    public int f20957b;

    /* renamed from: d */
    public float[] f20959d;

    /* renamed from: e */
    public float[] f20960e;

    /* renamed from: f */
    public float[] f20961f;

    /* renamed from: g */
    public float[] f20962g;

    /* renamed from: h */
    public int[] f20963h;

    /* renamed from: i */
    public int[] f20964i;

    /* renamed from: j */
    public int[] f20965j;

    /* renamed from: k */
    public int f20966k;

    /* renamed from: l */
    public VelocityTracker f20967l;

    /* renamed from: m */
    public float f20968m;

    /* renamed from: n */
    public float f20969n;

    /* renamed from: o */
    public int f20970o;

    /* renamed from: p */
    public int f20971p;

    /* renamed from: q */
    public OverScroller f20972q;

    /* renamed from: r */
    public final AbstractC5552c f20973r;

    /* renamed from: s */
    public View f20974s;

    /* renamed from: t */
    public boolean f20975t;

    /* renamed from: u */
    public final ViewGroup f20976u;

    /* renamed from: c */
    public int f20958c = -1;

    /* renamed from: v */
    public final Runnable f20977v = new RunnableC5551b();

    /* compiled from: ViewDragHelper.java */
    /* renamed from: tencent.u0.e$a  reason: invalid class name */
    /* loaded from: classes.dex */
    public static class animationInterpolatorC5550a implements Interpolator {
        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f) {
            float f2 = f - 1.0f;
            return (f2 * f2 * f2 * f2 * f2) + 1.0f;
        }
    }

    /* compiled from: ViewDragHelper.java */
    /* renamed from: tencent.u0.e$b */
    /* loaded from: classes.dex */
    public class RunnableC5551b implements Runnable {
        public RunnableC5551b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C5549e.this.m3171w(0);
        }
    }

    /* compiled from: ViewDragHelper.java */
    /* renamed from: tencent.u0.e$c */
    /* loaded from: classes.dex */
    public static abstract class AbstractC5552c {
        /* renamed from: a */
        public abstract int mo3167a(View view, int i, int i2);

        /* renamed from: b */
        public abstract int mo3166b(View view, int i, int i2);

        /* renamed from: c */
        public int mo3165c(View view) {
            return 0;
        }

        /* renamed from: d */
        public int mo3164d(View view) {
            return 0;
        }

        /* renamed from: e */
        public void mo3163e(int i, int i2) {
        }

        /* renamed from: f */
        public boolean mo3162f(int i) {
            return false;
        }

        /* renamed from: g */
        public void mo3161g(int i, int i2) {
        }

        /* renamed from: h */
        public void mo3160h(View view, int i) {
        }

        /* renamed from: i */
        public abstract void mo3159i(int i);

        /* renamed from: j */
        public abstract void mo3158j(View view, int i, int i2, int i3, int i4);

        /* renamed from: k */
        public abstract void mo3157k(View view, float f, float f2);

        /* renamed from: l */
        public abstract boolean mo3156l(View view, int i);
    }

    public C5549e(Context context, ViewGroup viewGroup, AbstractC5552c cVar) {
        if (cVar != null) {
            this.f20976u = viewGroup;
            this.f20973r = cVar;
            ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
            this.f20970o = (int) ((context.getResources().getDisplayMetrics().density * 20.0f) + 0.5f);
            this.f20957b = viewConfiguration.getScaledTouchSlop();
            this.f20968m = viewConfiguration.getScaledMaximumFlingVelocity();
            this.f20969n = viewConfiguration.getScaledMinimumFlingVelocity();
            this.f20972q = new OverScroller(context, f20955w);
            return;
        }
        throw new IllegalArgumentException("Callback may not be null");
    }

    /* renamed from: k */
    public static C5549e m3183k(ViewGroup viewGroup, float f, AbstractC5552c cVar) {
        C5549e eVar = new C5549e(viewGroup.getContext(), viewGroup, cVar);
        eVar.f20957b = (int) ((1.0f / f) * eVar.f20957b);
        return eVar;
    }

    /* renamed from: A */
    public boolean m3194A(View view, int i) {
        if (view == this.f20974s && this.f20958c == i) {
            return true;
        }
        if (view == null || !this.f20973r.mo3156l(view, i)) {
            return false;
        }
        this.f20958c = i;
        m3191c(view, i);
        return true;
    }

    /* renamed from: a */
    public void m3193a() {
        m3192b();
        if (this.f20956a == 2) {
            int currX = this.f20972q.getCurrX();
            int currY = this.f20972q.getCurrY();
            this.f20972q.abortAnimation();
            int currX2 = this.f20972q.getCurrX();
            int currY2 = this.f20972q.getCurrY();
            this.f20973r.mo3158j(this.f20974s, currX2, currY2, currX2 - currX, currY2 - currY);
        }
        m3171w(0);
    }

    /* renamed from: b */
    public void m3192b() {
        this.f20958c = -1;
        float[] fArr = this.f20959d;
        if (fArr != null) {
            Arrays.fill(fArr, 0.0f);
            Arrays.fill(this.f20960e, 0.0f);
            Arrays.fill(this.f20961f, 0.0f);
            Arrays.fill(this.f20962g, 0.0f);
            Arrays.fill(this.f20963h, 0);
            Arrays.fill(this.f20964i, 0);
            Arrays.fill(this.f20965j, 0);
            this.f20966k = 0;
        }
        VelocityTracker velocityTracker = this.f20967l;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f20967l = null;
        }
    }

    /* renamed from: c */
    public void m3191c(View view, int i) {
        if (view.getParent() == this.f20976u) {
            this.f20974s = view;
            this.f20958c = i;
            this.f20973r.mo3160h(view, i);
            m3171w(1);
            return;
        }
        StringBuilder T = outline.m3646T("captureChildView: parameter must be a descendant of the ViewDragHelper's tracked parent view (");
        T.append(this.f20976u);
        T.append(")");
        throw new IllegalArgumentException(T.toString());
    }

    /* renamed from: d */
    public final boolean m3190d(float f, float f2, int i, int i2) {
        float abs = Math.abs(f);
        float abs2 = Math.abs(f2);
        if ((this.f20963h[i] & i2) != i2 || (this.f20971p & i2) == 0 || (this.f20965j[i] & i2) == i2 || (this.f20964i[i] & i2) == i2) {
            return false;
        }
        int i3 = this.f20957b;
        if (abs <= i3 && abs2 <= i3) {
            return false;
        }
        if (abs >= abs2 * 0.5f || !this.f20973r.mo3162f(i2)) {
            return (this.f20964i[i] & i2) == 0 && abs > ((float) this.f20957b);
        }
        int[] iArr = this.f20965j;
        iArr[i] = iArr[i] | i2;
        return false;
    }

    /* renamed from: e */
    public final boolean m3189e(View view, float f, float f2) {
        if (view == null) {
            return false;
        }
        boolean z = this.f20973r.mo3165c(view) > 0;
        boolean z2 = this.f20973r.mo3164d(view) > 0;
        if (!z || !z2) {
            return z ? Math.abs(f) > ((float) this.f20957b) : z2 && Math.abs(f2) > ((float) this.f20957b);
        }
        float f3 = f2 * f2;
        int i = this.f20957b;
        return f3 + (f * f) > ((float) (i * i));
    }

    /* renamed from: f */
    public final float m3188f(float f, float f2, float f3) {
        float abs = Math.abs(f);
        if (abs < f2) {
            return 0.0f;
        }
        return abs > f3 ? f > 0.0f ? f3 : -f3 : f;
    }

    /* renamed from: g */
    public final int m3187g(int i, int i2, int i3) {
        int abs = Math.abs(i);
        if (abs < i2) {
            return 0;
        }
        return abs > i3 ? i > 0 ? i3 : -i3 : i;
    }

    /* renamed from: h */
    public final void m3186h(int i) {
        if (this.f20959d != null && m3179o(i)) {
            this.f20959d[i] = 0.0f;
            this.f20960e[i] = 0.0f;
            this.f20961f[i] = 0.0f;
            this.f20962g[i] = 0.0f;
            this.f20963h[i] = 0;
            this.f20964i[i] = 0;
            this.f20965j[i] = 0;
            this.f20966k = (~(1 << i)) & this.f20966k;
        }
    }

    /* renamed from: i */
    public final int m3185i(int i, int i2, int i3) {
        int width;
        int i4;
        if (i == 0) {
            return 0;
        }
        float width2 = this.f20976u.getWidth() / 2;
        float sin = (((float) Math.sin((Math.min(1.0f, Math.abs(i) / width) - 0.5f) * 0.47123894f)) * width2) + width2;
        int abs = Math.abs(i2);
        if (abs > 0) {
            i4 = Math.round(Math.abs(sin / abs) * 1000.0f) * 4;
        } else {
            i4 = (int) (((Math.abs(i) / i3) + 1.0f) * 256.0f);
        }
        return Math.min(i4, 600);
    }

    /* renamed from: j */
    public boolean m3184j(boolean z) {
        if (this.f20956a == 2) {
            boolean computeScrollOffset = this.f20972q.computeScrollOffset();
            int currX = this.f20972q.getCurrX();
            int currY = this.f20972q.getCurrY();
            int left = currX - this.f20974s.getLeft();
            int top = currY - this.f20974s.getTop();
            if (left != 0) {
                View view = this.f20974s;
                AtomicInteger atomicInteger = ViewCompat.f15283a;
                view.offsetLeftAndRight(left);
            }
            if (top != 0) {
                View view2 = this.f20974s;
                AtomicInteger atomicInteger2 = ViewCompat.f15283a;
                view2.offsetTopAndBottom(top);
            }
            if (!(left == 0 && top == 0)) {
                this.f20973r.mo3158j(this.f20974s, currX, currY, left, top);
            }
            if (computeScrollOffset && currX == this.f20972q.getFinalX() && currY == this.f20972q.getFinalY()) {
                this.f20972q.abortAnimation();
                computeScrollOffset = false;
            }
            if (!computeScrollOffset) {
                if (z) {
                    this.f20976u.post(this.f20977v);
                } else {
                    m3171w(0);
                }
            }
        }
        return this.f20956a == 2;
    }

    /* renamed from: l */
    public final void m3182l(float f, float f2) {
        this.f20975t = true;
        this.f20973r.mo3157k(this.f20974s, f, f2);
        this.f20975t = false;
        if (this.f20956a == 1) {
            m3171w(0);
        }
    }

    /* renamed from: m */
    public View m3181m(int i, int i2) {
        for (int childCount = this.f20976u.getChildCount() - 1; childCount >= 0; childCount--) {
            ViewGroup viewGroup = this.f20976u;
            Objects.requireNonNull(this.f20973r);
            View childAt = viewGroup.getChildAt(childCount);
            if (i >= childAt.getLeft() && i < childAt.getRight() && i2 >= childAt.getTop() && i2 < childAt.getBottom()) {
                return childAt;
            }
        }
        return null;
    }

    /* renamed from: n */
    public final boolean m3180n(int i, int i2, int i3, int i4) {
        float f;
        float f2;
        float f3;
        float f4;
        int left = this.f20974s.getLeft();
        int top = this.f20974s.getTop();
        int i5 = i - left;
        int i6 = i2 - top;
        if (i5 == 0 && i6 == 0) {
            this.f20972q.abortAnimation();
            m3171w(0);
            return false;
        }
        View view = this.f20974s;
        int g = m3187g(i3, (int) this.f20969n, (int) this.f20968m);
        int g2 = m3187g(i4, (int) this.f20969n, (int) this.f20968m);
        int abs = Math.abs(i5);
        int abs2 = Math.abs(i6);
        int abs3 = Math.abs(g);
        int abs4 = Math.abs(g2);
        int i7 = abs3 + abs4;
        int i8 = abs + abs2;
        if (g != 0) {
            f = abs3;
            f2 = i7;
        } else {
            f = abs;
            f2 = i8;
        }
        float f5 = f / f2;
        if (g2 != 0) {
            f4 = abs4;
            f3 = i7;
        } else {
            f4 = abs2;
            f3 = i8;
        }
        int i9 = m3185i(i5, g, this.f20973r.mo3165c(view));
        this.f20972q.startScroll(left, top, i5, i6, (int) ((m3185i(i6, g2, this.f20973r.mo3164d(view)) * (f4 / f3)) + (i9 * f5)));
        m3171w(2);
        return true;
    }

    /* renamed from: o */
    public boolean m3179o(int i) {
        return ((1 << i) & this.f20966k) != 0;
    }

    /* renamed from: p */
    public final boolean m3178p(int i) {
        if (m3179o(i)) {
            return true;
        }
        Log.e("ViewDragHelper", "Ignoring pointerId=" + i + " because ACTION_DOWN was not received for this pointer before ACTION_MOVE. It likely happened because  ViewDragHelper did not receive all the events in the event stream.");
        return false;
    }

    /* renamed from: q */
    public boolean m3177q(View view, int i, int i2) {
        return view != null && i >= view.getLeft() && i < view.getRight() && i2 >= view.getTop() && i2 < view.getBottom();
    }

    /* renamed from: r */
    public void m3176r(MotionEvent motionEvent) {
        int i;
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            m3192b();
        }
        if (this.f20967l == null) {
            this.f20967l = VelocityTracker.obtain();
        }
        this.f20967l.addMovement(motionEvent);
        int i2 = 0;
        if (actionMasked == 0) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            int pointerId = motionEvent.getPointerId(0);
            View m = m3181m((int) x, (int) y);
            m3173u(x, y, pointerId);
            m3194A(m, pointerId);
            int i3 = this.f20963h[pointerId];
            int i4 = this.f20971p;
            if ((i3 & i4) != 0) {
                this.f20973r.mo3161g(i3 & i4, pointerId);
            }
        } else if (actionMasked == 1) {
            if (this.f20956a == 1) {
                m3175s();
            }
            m3192b();
        } else if (actionMasked != 2) {
            if (actionMasked == 3) {
                if (this.f20956a == 1) {
                    m3182l(0.0f, 0.0f);
                }
                m3192b();
            } else if (actionMasked == 5) {
                int pointerId2 = motionEvent.getPointerId(actionIndex);
                float x2 = motionEvent.getX(actionIndex);
                float y2 = motionEvent.getY(actionIndex);
                m3173u(x2, y2, pointerId2);
                if (this.f20956a == 0) {
                    m3194A(m3181m((int) x2, (int) y2), pointerId2);
                    int i5 = this.f20963h[pointerId2];
                    int i6 = this.f20971p;
                    if ((i5 & i6) != 0) {
                        this.f20973r.mo3161g(i5 & i6, pointerId2);
                        return;
                    }
                    return;
                }
                if (m3177q(this.f20974s, (int) x2, (int) y2)) {
                    m3194A(this.f20974s, pointerId2);
                }
            } else if (actionMasked == 6) {
                int pointerId3 = motionEvent.getPointerId(actionIndex);
                if (this.f20956a == 1 && pointerId3 == this.f20958c) {
                    int pointerCount = motionEvent.getPointerCount();
                    while (true) {
                        if (i2 >= pointerCount) {
                            i = -1;
                            break;
                        }
                        int pointerId4 = motionEvent.getPointerId(i2);
                        if (pointerId4 != this.f20958c) {
                            View m2 = m3181m((int) motionEvent.getX(i2), (int) motionEvent.getY(i2));
                            View view = this.f20974s;
                            if (m2 == view && m3194A(view, pointerId4)) {
                                i = this.f20958c;
                                break;
                            }
                        }
                        i2++;
                    }
                    if (i == -1) {
                        m3175s();
                    }
                }
                m3186h(pointerId3);
            }
        } else if (this.f20956a != 1) {
            int pointerCount2 = motionEvent.getPointerCount();
            while (i2 < pointerCount2) {
                int pointerId5 = motionEvent.getPointerId(i2);
                if (m3178p(pointerId5)) {
                    float x3 = motionEvent.getX(i2);
                    float y3 = motionEvent.getY(i2);
                    float f = x3 - this.f20959d[pointerId5];
                    float f2 = y3 - this.f20960e[pointerId5];
                    m3174t(f, f2, pointerId5);
                    if (this.f20956a != 1) {
                        View m3 = m3181m((int) x3, (int) y3);
                        if (m3189e(m3, f, f2) && m3194A(m3, pointerId5)) {
                            break;
                        }
                    } else {
                        break;
                    }
                }
                i2++;
            }
            m3172v(motionEvent);
        } else if (m3178p(this.f20958c)) {
            int findPointerIndex = motionEvent.findPointerIndex(this.f20958c);
            float x4 = motionEvent.getX(findPointerIndex);
            float y4 = motionEvent.getY(findPointerIndex);
            float[] fArr = this.f20961f;
            int i7 = this.f20958c;
            int i8 = (int) (x4 - fArr[i7]);
            int i9 = (int) (y4 - this.f20962g[i7]);
            int left = this.f20974s.getLeft() + i8;
            int top = this.f20974s.getTop() + i9;
            int left2 = this.f20974s.getLeft();
            int top2 = this.f20974s.getTop();
            if (i8 != 0) {
                left = this.f20973r.mo3167a(this.f20974s, left, i8);
                AtomicInteger atomicInteger = ViewCompat.f15283a;
                this.f20974s.offsetLeftAndRight(left - left2);
            }
            int i10 = left;
            if (i9 != 0) {
                top = this.f20973r.mo3166b(this.f20974s, top, i9);
                AtomicInteger atomicInteger2 = ViewCompat.f15283a;
                this.f20974s.offsetTopAndBottom(top - top2);
            }
            int i11 = top;
            if (!(i8 == 0 && i9 == 0)) {
                this.f20973r.mo3158j(this.f20974s, i10, i11, i10 - left2, i11 - top2);
            }
            m3172v(motionEvent);
        }
    }

    /* renamed from: s */
    public final void m3175s() {
        this.f20967l.computeCurrentVelocity(IjkMediaCodecInfo.RANK_MAX, this.f20968m);
        m3182l(m3188f(this.f20967l.getXVelocity(this.f20958c), this.f20969n, this.f20968m), m3188f(this.f20967l.getYVelocity(this.f20958c), this.f20969n, this.f20968m));
    }

    /* renamed from: t */
    public final void m3174t(float f, float f2, int i) {
        int i2 = 1;
        if (!m3190d(f, f2, i, 1)) {
            i2 = 0;
        }
        if (m3190d(f2, f, i, 4)) {
            i2 |= 4;
        }
        if (m3190d(f, f2, i, 2)) {
            i2 |= 2;
        }
        if (m3190d(f2, f, i, 8)) {
            i2 |= 8;
        }
        if (i2 != 0) {
            int[] iArr = this.f20964i;
            iArr[i] = iArr[i] | i2;
            this.f20973r.mo3163e(i2, i);
        }
    }

    /* renamed from: u */
    public final void m3173u(float f, float f2, int i) {
        float[] fArr = this.f20959d;
        int i2 = 0;
        if (fArr == null || fArr.length <= i) {
            int i3 = i + 1;
            float[] fArr2 = new float[i3];
            float[] fArr3 = new float[i3];
            float[] fArr4 = new float[i3];
            float[] fArr5 = new float[i3];
            int[] iArr = new int[i3];
            int[] iArr2 = new int[i3];
            int[] iArr3 = new int[i3];
            if (fArr != null) {
                System.arraycopy(fArr, 0, fArr2, 0, fArr.length);
                float[] fArr6 = this.f20960e;
                System.arraycopy(fArr6, 0, fArr3, 0, fArr6.length);
                float[] fArr7 = this.f20961f;
                System.arraycopy(fArr7, 0, fArr4, 0, fArr7.length);
                float[] fArr8 = this.f20962g;
                System.arraycopy(fArr8, 0, fArr5, 0, fArr8.length);
                int[] iArr4 = this.f20963h;
                System.arraycopy(iArr4, 0, iArr, 0, iArr4.length);
                int[] iArr5 = this.f20964i;
                System.arraycopy(iArr5, 0, iArr2, 0, iArr5.length);
                int[] iArr6 = this.f20965j;
                System.arraycopy(iArr6, 0, iArr3, 0, iArr6.length);
            }
            this.f20959d = fArr2;
            this.f20960e = fArr3;
            this.f20961f = fArr4;
            this.f20962g = fArr5;
            this.f20963h = iArr;
            this.f20964i = iArr2;
            this.f20965j = iArr3;
        }
        float[] fArr9 = this.f20959d;
        this.f20961f[i] = f;
        fArr9[i] = f;
        float[] fArr10 = this.f20960e;
        this.f20962g[i] = f2;
        fArr10[i] = f2;
        int[] iArr7 = this.f20963h;
        int i4 = (int) f;
        int i5 = (int) f2;
        if (i4 < this.f20976u.getLeft() + this.f20970o) {
            i2 = 1;
        }
        if (i5 < this.f20976u.getTop() + this.f20970o) {
            i2 |= 4;
        }
        if (i4 > this.f20976u.getRight() - this.f20970o) {
            i2 |= 2;
        }
        if (i5 > this.f20976u.getBottom() - this.f20970o) {
            i2 |= 8;
        }
        iArr7[i] = i2;
        this.f20966k |= 1 << i;
    }

    /* renamed from: v */
    public final void m3172v(MotionEvent motionEvent) {
        int pointerCount = motionEvent.getPointerCount();
        for (int i = 0; i < pointerCount; i++) {
            int pointerId = motionEvent.getPointerId(i);
            if (m3178p(pointerId)) {
                float x = motionEvent.getX(i);
                float y = motionEvent.getY(i);
                this.f20961f[pointerId] = x;
                this.f20962g[pointerId] = y;
            }
        }
    }

    /* renamed from: w */
    public void m3171w(int i) {
        this.f20976u.removeCallbacks(this.f20977v);
        if (this.f20956a != i) {
            this.f20956a = i;
            this.f20973r.mo3159i(i);
            if (this.f20956a == 0) {
                this.f20974s = null;
            }
        }
    }

    /* renamed from: x */
    public boolean m3170x(int i, int i2) {
        if (this.f20975t) {
            return m3180n(i, i2, (int) this.f20967l.getXVelocity(this.f20958c), (int) this.f20967l.getYVelocity(this.f20958c));
        }
        throw new IllegalStateException("Cannot settleCapturedViewAt outside of a call to Callback#onViewReleased");
    }

    /* JADX WARN: Code restructure failed: missing block: B:46:0x00de, code lost:
        if (r12 != r11) goto L50;
     */
    /* renamed from: y */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean m3169y(android.view.MotionEvent r17) {
        /*
            Method dump skipped, instructions count: 314
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p644u0.C5549e.m3169y(android.view.MotionEvent):boolean");
    }

    /* renamed from: z */
    public boolean m3168z(View view, int i, int i2) {
        this.f20974s = view;
        this.f20958c = -1;
        boolean n = m3180n(i, i2, 0, 0);
        if (!n && this.f20956a == 0 && this.f20974s != null) {
            this.f20974s = null;
        }
        return n;
    }
}
