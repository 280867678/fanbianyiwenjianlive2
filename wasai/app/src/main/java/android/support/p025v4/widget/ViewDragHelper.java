package android.support.p025v4.widget;

import android.content.Context;
import android.support.p025v4.view.ViewCompat;
import android.util.Log;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.widget.OverScroller;
import com.p416ut.device.AidConstants;
import java.util.Arrays;

/* renamed from: android.support.v4.widget.r */
/* loaded from: classes.dex */
public class ViewDragHelper {

    /* renamed from: v */
    private static final Interpolator f2623v = new Interpolator() { // from class: android.support.v4.widget.r.1
        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f) {
            float f2 = f - 1.0f;
            return (f2 * f2 * f2 * f2 * f2) + 1.0f;
        }
    };

    /* renamed from: a */
    private int f2624a;

    /* renamed from: b */
    private int f2625b;

    /* renamed from: d */
    private float[] f2627d;

    /* renamed from: e */
    private float[] f2628e;

    /* renamed from: f */
    private float[] f2629f;

    /* renamed from: g */
    private float[] f2630g;

    /* renamed from: h */
    private int[] f2631h;

    /* renamed from: i */
    private int[] f2632i;

    /* renamed from: j */
    private int[] f2633j;

    /* renamed from: k */
    private int f2634k;

    /* renamed from: l */
    private VelocityTracker f2635l;

    /* renamed from: m */
    private float f2636m;

    /* renamed from: n */
    private float f2637n;

    /* renamed from: o */
    private int f2638o;

    /* renamed from: p */
    private int f2639p;

    /* renamed from: q */
    private OverScroller f2640q;

    /* renamed from: r */
    private final AbstractC0510a f2641r;

    /* renamed from: s */
    private View f2642s;

    /* renamed from: t */
    private boolean f2643t;

    /* renamed from: u */
    private final ViewGroup f2644u;

    /* renamed from: c */
    private int f2626c = -1;

    /* renamed from: w */
    private final Runnable f2645w = new Runnable() { // from class: android.support.v4.widget.r.2
        @Override // java.lang.Runnable
        public void run() {
            ViewDragHelper.this.m23425b(0);
        }
    };

    /* compiled from: ViewDragHelper.java */
    /* renamed from: android.support.v4.widget.r$a */
    /* loaded from: classes.dex */
    public static abstract class AbstractC0510a {
        /* renamed from: a */
        public int mo23403a(View view) {
            return 0;
        }

        /* renamed from: a */
        public int mo23400a(View view, int i, int i2) {
            return 0;
        }

        /* renamed from: a */
        public void mo23405a(int i) {
        }

        /* renamed from: a */
        public void mo23404a(int i, int i2) {
        }

        /* renamed from: a */
        public void mo23402a(View view, float f, float f2) {
        }

        /* renamed from: a */
        public void mo23399a(View view, int i, int i2, int i3, int i4) {
        }

        /* renamed from: a */
        public abstract boolean mo23401a(View view, int i);

        /* renamed from: b */
        public int mo23396b(View view) {
            return 0;
        }

        /* renamed from: b */
        public int mo23394b(View view, int i, int i2) {
            return 0;
        }

        /* renamed from: b */
        public void mo23397b(int i, int i2) {
        }

        /* renamed from: b */
        public void mo23395b(View view, int i) {
        }

        /* renamed from: b */
        public boolean mo23398b(int i) {
            return false;
        }

        /* renamed from: c */
        public int m23393c(int i) {
            return i;
        }
    }

    /* renamed from: a */
    public static ViewDragHelper m23429a(ViewGroup viewGroup, AbstractC0510a aVar) {
        return new ViewDragHelper(viewGroup.getContext(), viewGroup, aVar);
    }

    /* renamed from: a */
    public static ViewDragHelper m23430a(ViewGroup viewGroup, float f, AbstractC0510a aVar) {
        ViewDragHelper a = m23429a(viewGroup, aVar);
        a.f2625b = (int) (a.f2625b * (1.0f / f));
        return a;
    }

    private ViewDragHelper(Context context, ViewGroup viewGroup, AbstractC0510a aVar) {
        if (viewGroup == null) {
            throw new IllegalArgumentException("Parent view may not be null");
        } else if (aVar != null) {
            this.f2644u = viewGroup;
            this.f2641r = aVar;
            ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
            this.f2638o = (int) ((context.getResources().getDisplayMetrics().density * 20.0f) + 0.5f);
            this.f2625b = viewConfiguration.getScaledTouchSlop();
            this.f2636m = viewConfiguration.getScaledMaximumFlingVelocity();
            this.f2637n = viewConfiguration.getScaledMinimumFlingVelocity();
            this.f2640q = new OverScroller(context, f2623v);
        } else {
            throw new IllegalArgumentException("Callback may not be null");
        }
    }

    /* renamed from: a */
    public int m23445a() {
        return this.f2624a;
    }

    /* renamed from: b */
    public int m23427b() {
        return this.f2638o;
    }

    /* renamed from: a */
    public void m23433a(View view, int i) {
        if (view.getParent() == this.f2644u) {
            this.f2642s = view;
            this.f2626c = i;
            this.f2641r.mo23395b(view, i);
            m23425b(1);
            return;
        }
        throw new IllegalArgumentException("captureChildView: parameter must be a descendant of the ViewDragHelper's tracked parent view (" + this.f2644u + ")");
    }

    /* renamed from: c */
    public View m23418c() {
        return this.f2642s;
    }

    /* renamed from: d */
    public int m23414d() {
        return this.f2625b;
    }

    /* renamed from: e */
    public void m23411e() {
        this.f2626c = -1;
        m23408f();
        VelocityTracker velocityTracker = this.f2635l;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f2635l = null;
        }
    }

    /* renamed from: a */
    public boolean m23432a(View view, int i, int i2) {
        this.f2642s = view;
        this.f2626c = -1;
        boolean a = m23436a(i, i2, 0, 0);
        if (!a && this.f2624a == 0 && this.f2642s != null) {
            this.f2642s = null;
        }
        return a;
    }

    /* renamed from: a */
    public boolean m23438a(int i, int i2) {
        if (this.f2643t) {
            return m23436a(i, i2, (int) this.f2635l.getXVelocity(this.f2626c), (int) this.f2635l.getYVelocity(this.f2626c));
        }
        throw new IllegalStateException("Cannot settleCapturedViewAt outside of a call to Callback#onViewReleased");
    }

    /* renamed from: a */
    private boolean m23436a(int i, int i2, int i3, int i4) {
        int left = this.f2642s.getLeft();
        int top = this.f2642s.getTop();
        int i5 = i - left;
        int i6 = i2 - top;
        if (i5 == 0 && i6 == 0) {
            this.f2640q.abortAnimation();
            m23425b(0);
            return false;
        }
        this.f2640q.startScroll(left, top, i5, i6, m23431a(this.f2642s, i5, i6, i3, i4));
        m23425b(2);
        return true;
    }

    /* renamed from: a */
    private int m23431a(View view, int i, int i2, int i3, int i4) {
        float f;
        float f2;
        float f3;
        float f4;
        int b = m23423b(i3, (int) this.f2637n, (int) this.f2636m);
        int b2 = m23423b(i4, (int) this.f2637n, (int) this.f2636m);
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
        return (int) ((m23437a(i, b, this.f2641r.mo23396b(view)) * f5) + (m23437a(i2, b2, this.f2641r.mo23403a(view)) * (f4 / f3)));
    }

    /* renamed from: a */
    private int m23437a(int i, int i2, int i3) {
        int i4;
        if (i == 0) {
            return 0;
        }
        int width = this.f2644u.getWidth();
        float f = width / 2;
        float a = f + (m23444a(Math.min(1.0f, Math.abs(i) / width)) * f);
        int abs = Math.abs(i2);
        if (abs > 0) {
            i4 = Math.round(Math.abs(a / abs) * 1000.0f) * 4;
        } else {
            i4 = (int) (((Math.abs(i) / i3) + 1.0f) * 256.0f);
        }
        return Math.min(i4, 600);
    }

    /* renamed from: b */
    private int m23423b(int i, int i2, int i3) {
        int abs = Math.abs(i);
        if (abs < i2) {
            return 0;
        }
        return abs > i3 ? i > 0 ? i3 : -i3 : i;
    }

    /* renamed from: a */
    private float m23442a(float f, float f2, float f3) {
        float abs = Math.abs(f);
        if (abs < f2) {
            return 0.0f;
        }
        return abs > f3 ? f > 0.0f ? f3 : -f3 : f;
    }

    /* renamed from: a */
    private float m23444a(float f) {
        return (float) Math.sin((f - 0.5f) * 0.47123894f);
    }

    /* renamed from: a */
    public boolean m23428a(boolean z) {
        if (this.f2624a == 2) {
            boolean computeScrollOffset = this.f2640q.computeScrollOffset();
            int currX = this.f2640q.getCurrX();
            int currY = this.f2640q.getCurrY();
            int left = currX - this.f2642s.getLeft();
            int top = currY - this.f2642s.getTop();
            if (left != 0) {
                ViewCompat.m23670f(this.f2642s, left);
            }
            if (top != 0) {
                ViewCompat.m23672e(this.f2642s, top);
            }
            if (!(left == 0 && top == 0)) {
                this.f2641r.mo23399a(this.f2642s, currX, currY, left, top);
            }
            if (computeScrollOffset && currX == this.f2640q.getFinalX() && currY == this.f2640q.getFinalY()) {
                this.f2640q.abortAnimation();
                computeScrollOffset = false;
            }
            if (!computeScrollOffset) {
                if (z) {
                    this.f2644u.post(this.f2645w);
                } else {
                    m23425b(0);
                }
            }
        }
        return this.f2624a == 2;
    }

    /* renamed from: a */
    private void m23443a(float f, float f2) {
        this.f2643t = true;
        this.f2641r.mo23402a(this.f2642s, f, f2);
        this.f2643t = false;
        if (this.f2624a == 1) {
            m23425b(0);
        }
    }

    /* renamed from: f */
    private void m23408f() {
        float[] fArr = this.f2627d;
        if (fArr != null) {
            Arrays.fill(fArr, 0.0f);
            Arrays.fill(this.f2628e, 0.0f);
            Arrays.fill(this.f2629f, 0.0f);
            Arrays.fill(this.f2630g, 0.0f);
            Arrays.fill(this.f2631h, 0);
            Arrays.fill(this.f2632i, 0);
            Arrays.fill(this.f2633j, 0);
            this.f2634k = 0;
        }
    }

    /* renamed from: d */
    private void m23413d(int i) {
        if (this.f2627d != null && m23439a(i)) {
            this.f2627d[i] = 0.0f;
            this.f2628e[i] = 0.0f;
            this.f2629f[i] = 0.0f;
            this.f2630g[i] = 0.0f;
            this.f2631h[i] = 0;
            this.f2632i[i] = 0;
            this.f2633j[i] = 0;
            this.f2634k = (~(1 << i)) & this.f2634k;
        }
    }

    /* renamed from: e */
    private void m23410e(int i) {
        float[] fArr = this.f2627d;
        if (fArr == null || fArr.length <= i) {
            int i2 = i + 1;
            float[] fArr2 = new float[i2];
            float[] fArr3 = new float[i2];
            float[] fArr4 = new float[i2];
            float[] fArr5 = new float[i2];
            int[] iArr = new int[i2];
            int[] iArr2 = new int[i2];
            int[] iArr3 = new int[i2];
            float[] fArr6 = this.f2627d;
            if (fArr6 != null) {
                System.arraycopy(fArr6, 0, fArr2, 0, fArr6.length);
                float[] fArr7 = this.f2628e;
                System.arraycopy(fArr7, 0, fArr3, 0, fArr7.length);
                float[] fArr8 = this.f2629f;
                System.arraycopy(fArr8, 0, fArr4, 0, fArr8.length);
                float[] fArr9 = this.f2630g;
                System.arraycopy(fArr9, 0, fArr5, 0, fArr9.length);
                int[] iArr4 = this.f2631h;
                System.arraycopy(iArr4, 0, iArr, 0, iArr4.length);
                int[] iArr5 = this.f2632i;
                System.arraycopy(iArr5, 0, iArr2, 0, iArr5.length);
                int[] iArr6 = this.f2633j;
                System.arraycopy(iArr6, 0, iArr3, 0, iArr6.length);
            }
            this.f2627d = fArr2;
            this.f2628e = fArr3;
            this.f2629f = fArr4;
            this.f2630g = fArr5;
            this.f2631h = iArr;
            this.f2632i = iArr2;
            this.f2633j = iArr3;
        }
    }

    /* renamed from: a */
    private void m23441a(float f, float f2, int i) {
        m23410e(i);
        float[] fArr = this.f2627d;
        this.f2629f[i] = f;
        fArr[i] = f;
        float[] fArr2 = this.f2628e;
        this.f2630g[i] = f2;
        fArr2[i] = f2;
        this.f2631h[i] = m23409e((int) f, (int) f2);
        this.f2634k |= 1 << i;
    }

    /* renamed from: c */
    private void m23415c(MotionEvent motionEvent) {
        int pointerCount = motionEvent.getPointerCount();
        for (int i = 0; i < pointerCount; i++) {
            int pointerId = motionEvent.getPointerId(i);
            if (m23407f(pointerId)) {
                float x = motionEvent.getX(i);
                float y = motionEvent.getY(i);
                this.f2629f[pointerId] = x;
                this.f2630g[pointerId] = y;
            }
        }
    }

    /* renamed from: a */
    public boolean m23439a(int i) {
        return ((1 << i) & this.f2634k) != 0;
    }

    /* renamed from: b */
    void m23425b(int i) {
        this.f2644u.removeCallbacks(this.f2645w);
        if (this.f2624a != i) {
            this.f2624a = i;
            this.f2641r.mo23405a(i);
            if (this.f2624a == 0) {
                this.f2642s = null;
            }
        }
    }

    /* renamed from: b */
    boolean m23420b(View view, int i) {
        if (view == this.f2642s && this.f2626c == i) {
            return true;
        }
        if (view == null || !this.f2641r.mo23401a(view, i)) {
            return false;
        }
        this.f2626c = i;
        m23433a(view, i);
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x00d9, code lost:
        if (r12 != r11) goto L_0x00e2;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean m23435a(android.view.MotionEvent r17) {
        /*
            Method dump skipped, instructions count: 332
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: android.support.p025v4.widget.ViewDragHelper.m23435a(android.view.MotionEvent):boolean");
    }

    /* renamed from: b */
    public void m23421b(MotionEvent motionEvent) {
        int i;
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            m23411e();
        }
        if (this.f2635l == null) {
            this.f2635l = VelocityTracker.obtain();
        }
        this.f2635l.addMovement(motionEvent);
        int i2 = 0;
        switch (actionMasked) {
            case 0:
                float x = motionEvent.getX();
                float y = motionEvent.getY();
                int pointerId = motionEvent.getPointerId(0);
                View d = m23412d((int) x, (int) y);
                m23441a(x, y, pointerId);
                m23420b(d, pointerId);
                int i3 = this.f2631h[pointerId];
                int i4 = this.f2639p;
                if ((i3 & i4) != 0) {
                    this.f2641r.mo23404a(i3 & i4, pointerId);
                    return;
                }
                return;
            case 1:
                if (this.f2624a == 1) {
                    m23406g();
                }
                m23411e();
                return;
            case 2:
                if (this.f2624a != 1) {
                    int pointerCount = motionEvent.getPointerCount();
                    while (i2 < pointerCount) {
                        int pointerId2 = motionEvent.getPointerId(i2);
                        if (m23407f(pointerId2)) {
                            float x2 = motionEvent.getX(i2);
                            float y2 = motionEvent.getY(i2);
                            float f = x2 - this.f2627d[pointerId2];
                            float f2 = y2 - this.f2628e[pointerId2];
                            m23426b(f, f2, pointerId2);
                            if (this.f2624a != 1) {
                                View d2 = m23412d((int) x2, (int) y2);
                                if (m23434a(d2, f, f2) && m23420b(d2, pointerId2)) {
                                }
                            }
                            m23415c(motionEvent);
                            return;
                        }
                        i2++;
                    }
                    m23415c(motionEvent);
                    return;
                } else if (m23407f(this.f2626c)) {
                    int findPointerIndex = motionEvent.findPointerIndex(this.f2626c);
                    float x3 = motionEvent.getX(findPointerIndex);
                    float y3 = motionEvent.getY(findPointerIndex);
                    float[] fArr = this.f2629f;
                    int i5 = this.f2626c;
                    int i6 = (int) (x3 - fArr[i5]);
                    int i7 = (int) (y3 - this.f2630g[i5]);
                    m23422b(this.f2642s.getLeft() + i6, this.f2642s.getTop() + i7, i6, i7);
                    m23415c(motionEvent);
                    return;
                } else {
                    return;
                }
            case 3:
                if (this.f2624a == 1) {
                    m23443a(0.0f, 0.0f);
                }
                m23411e();
                return;
            case 4:
            default:
                return;
            case 5:
                int pointerId3 = motionEvent.getPointerId(actionIndex);
                float x4 = motionEvent.getX(actionIndex);
                float y4 = motionEvent.getY(actionIndex);
                m23441a(x4, y4, pointerId3);
                if (this.f2624a == 0) {
                    m23420b(m23412d((int) x4, (int) y4), pointerId3);
                    int i8 = this.f2631h[pointerId3];
                    int i9 = this.f2639p;
                    if ((i8 & i9) != 0) {
                        this.f2641r.mo23404a(i8 & i9, pointerId3);
                        return;
                    }
                    return;
                } else if (m23416c((int) x4, (int) y4)) {
                    m23420b(this.f2642s, pointerId3);
                    return;
                } else {
                    return;
                }
            case 6:
                int pointerId4 = motionEvent.getPointerId(actionIndex);
                if (this.f2624a == 1 && pointerId4 == this.f2626c) {
                    int pointerCount2 = motionEvent.getPointerCount();
                    while (true) {
                        if (i2 < pointerCount2) {
                            int pointerId5 = motionEvent.getPointerId(i2);
                            if (pointerId5 != this.f2626c) {
                                View d3 = m23412d((int) motionEvent.getX(i2), (int) motionEvent.getY(i2));
                                View view = this.f2642s;
                                if (d3 == view && m23420b(view, pointerId5)) {
                                    i = this.f2626c;
                                }
                            }
                            i2++;
                        } else {
                            i = -1;
                        }
                    }
                    if (i == -1) {
                        m23406g();
                    }
                }
                m23413d(pointerId4);
                return;
        }
    }

    /* renamed from: b */
    private void m23426b(float f, float f2, int i) {
        int i2 = 1;
        if (!m23440a(f, f2, i, 1)) {
            i2 = 0;
        }
        if (m23440a(f2, f, i, 4)) {
            i2 |= 4;
        }
        if (m23440a(f, f2, i, 2)) {
            i2 |= 2;
        }
        if (m23440a(f2, f, i, 8)) {
            i2 |= 8;
        }
        if (i2 != 0) {
            int[] iArr = this.f2632i;
            iArr[i] = iArr[i] | i2;
            this.f2641r.mo23397b(i2, i);
        }
    }

    /* renamed from: a */
    private boolean m23440a(float f, float f2, int i, int i2) {
        float abs = Math.abs(f);
        float abs2 = Math.abs(f2);
        if (!((this.f2631h[i] & i2) != i2 || (this.f2639p & i2) == 0 || (this.f2633j[i] & i2) == i2 || (this.f2632i[i] & i2) == i2)) {
            int i3 = this.f2625b;
            if (abs > i3 || abs2 > i3) {
                if (abs >= abs2 * 0.5f || !this.f2641r.mo23398b(i2)) {
                    return (this.f2632i[i] & i2) == 0 && abs > ((float) this.f2625b);
                }
                int[] iArr = this.f2633j;
                iArr[i] = iArr[i] | i2;
                return false;
            }
        }
        return false;
    }

    /* renamed from: a */
    private boolean m23434a(View view, float f, float f2) {
        if (view == null) {
            return false;
        }
        boolean z = this.f2641r.mo23396b(view) > 0;
        boolean z2 = this.f2641r.mo23403a(view) > 0;
        if (!z || !z2) {
            return z ? Math.abs(f) > ((float) this.f2625b) : z2 && Math.abs(f2) > ((float) this.f2625b);
        }
        int i = this.f2625b;
        return (f * f) + (f2 * f2) > ((float) (i * i));
    }

    /* renamed from: c */
    public boolean m23417c(int i) {
        int length = this.f2627d.length;
        for (int i2 = 0; i2 < length; i2++) {
            if (m23424b(i, i2)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: b */
    public boolean m23424b(int i, int i2) {
        if (!m23439a(i2)) {
            return false;
        }
        boolean z = (i & 1) == 1;
        boolean z2 = (i & 2) == 2;
        float f = this.f2629f[i2] - this.f2627d[i2];
        float f2 = this.f2630g[i2] - this.f2628e[i2];
        if (!z || !z2) {
            return z ? Math.abs(f) > ((float) this.f2625b) : z2 && Math.abs(f2) > ((float) this.f2625b);
        }
        int i3 = this.f2625b;
        return (f * f) + (f2 * f2) > ((float) (i3 * i3));
    }

    /* renamed from: g */
    private void m23406g() {
        this.f2635l.computeCurrentVelocity(AidConstants.EVENT_REQUEST_STARTED, this.f2636m);
        m23443a(m23442a(this.f2635l.getXVelocity(this.f2626c), this.f2637n, this.f2636m), m23442a(this.f2635l.getYVelocity(this.f2626c), this.f2637n, this.f2636m));
    }

    /* renamed from: b */
    private void m23422b(int i, int i2, int i3, int i4) {
        int i5;
        int i6;
        int left = this.f2642s.getLeft();
        int top = this.f2642s.getTop();
        if (i3 != 0) {
            int b = this.f2641r.mo23394b(this.f2642s, i, i3);
            ViewCompat.m23670f(this.f2642s, b - left);
            i5 = b;
        } else {
            i5 = i;
        }
        if (i4 != 0) {
            int a = this.f2641r.mo23400a(this.f2642s, i2, i4);
            ViewCompat.m23672e(this.f2642s, a - top);
            i6 = a;
        } else {
            i6 = i2;
        }
        if (i3 != 0 || i4 != 0) {
            this.f2641r.mo23399a(this.f2642s, i5, i6, i5 - left, i6 - top);
        }
    }

    /* renamed from: c */
    public boolean m23416c(int i, int i2) {
        return m23419b(this.f2642s, i, i2);
    }

    /* renamed from: b */
    public boolean m23419b(View view, int i, int i2) {
        return view != null && i >= view.getLeft() && i < view.getRight() && i2 >= view.getTop() && i2 < view.getBottom();
    }

    /* renamed from: d */
    public View m23412d(int i, int i2) {
        for (int childCount = this.f2644u.getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = this.f2644u.getChildAt(this.f2641r.m23393c(childCount));
            if (i >= childAt.getLeft() && i < childAt.getRight() && i2 >= childAt.getTop() && i2 < childAt.getBottom()) {
                return childAt;
            }
        }
        return null;
    }

    /* renamed from: e */
    private int m23409e(int i, int i2) {
        int i3 = i < this.f2644u.getLeft() + this.f2638o ? 1 : 0;
        if (i2 < this.f2644u.getTop() + this.f2638o) {
            i3 |= 4;
        }
        if (i > this.f2644u.getRight() - this.f2638o) {
            i3 |= 2;
        }
        return i2 > this.f2644u.getBottom() - this.f2638o ? i3 | 8 : i3;
    }

    /* renamed from: f */
    private boolean m23407f(int i) {
        if (m23439a(i)) {
            return true;
        }
        Log.e("ViewDragHelper", "Ignoring pointerId=" + i + " because ACTION_DOWN was not received for this pointer before ACTION_MOVE. It likely happened because  ViewDragHelper did not receive all the events in the event stream.");
        return false;
    }
}
