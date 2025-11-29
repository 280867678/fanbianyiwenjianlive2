package androidx.customview.p034a;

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
    private static final Interpolator f4340L = new Interpolator() { // from class: androidx.customview.a.c.1
        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f) {
            float f2 = f - 1.0f;
            return (f2 * f2 * f2 * f2 * f2) + 1.0f;
        }
    };

    /* renamed from: a */
    public static final int f4341a = -1;

    /* renamed from: b */
    public static final int f4342b = 0;

    /* renamed from: c */
    public static final int f4343c = 1;

    /* renamed from: d */
    public static final int f4344d = 2;

    /* renamed from: e */
    public static final int f4345e = 1;

    /* renamed from: f */
    public static final int f4346f = 2;

    /* renamed from: g */
    public static final int f4347g = 4;

    /* renamed from: h */
    public static final int f4348h = 8;

    /* renamed from: i */
    public static final int f4349i = 15;

    /* renamed from: j */
    public static final int f4350j = 1;

    /* renamed from: k */
    public static final int f4351k = 2;

    /* renamed from: l */
    public static final int f4352l = 3;

    /* renamed from: m */
    private static final String f4353m = "ViewDragHelper";

    /* renamed from: n */
    private static final int f4354n = 20;

    /* renamed from: o */
    private static final int f4355o = 256;

    /* renamed from: p */
    private static final int f4356p = 600;

    /* renamed from: A */
    private int f4357A;

    /* renamed from: B */
    private VelocityTracker f4358B;

    /* renamed from: C */
    private float f4359C;

    /* renamed from: D */
    private float f4360D;

    /* renamed from: E */
    private int f4361E;

    /* renamed from: F */
    private int f4362F;

    /* renamed from: G */
    private OverScroller f4363G;

    /* renamed from: H */
    private final AbstractC0530a f4364H;

    /* renamed from: I */
    private View f4365I;

    /* renamed from: J */
    private boolean f4366J;

    /* renamed from: K */
    private final ViewGroup f4367K;

    /* renamed from: q */
    private int f4369q;

    /* renamed from: r */
    private int f4370r;

    /* renamed from: t */
    private float[] f4372t;

    /* renamed from: u */
    private float[] f4373u;

    /* renamed from: v */
    private float[] f4374v;

    /* renamed from: w */
    private float[] f4375w;

    /* renamed from: x */
    private int[] f4376x;

    /* renamed from: y */
    private int[] f4377y;

    /* renamed from: z */
    private int[] f4378z;

    /* renamed from: s */
    private int f4371s = -1;

    /* renamed from: M */
    private final Runnable f4368M = new Runnable() { // from class: androidx.customview.a.c.2
        @Override // java.lang.Runnable
        public void run() {
            ViewDragHelper.this.m34352c(0);
        }
    };

    /* compiled from: ViewDragHelper.java */
    /* renamed from: androidx.customview.a.c$a */
    /* loaded from: classes.dex */
    public static abstract class AbstractC0530a {
        /* renamed from: a */
        public int mo10405a(@NonNull View view) {
            return 0;
        }

        /* renamed from: a */
        public int mo10403a(@NonNull View view, int i, int i2) {
            return 0;
        }

        /* renamed from: a */
        public void mo15256a(int i) {
        }

        /* renamed from: a */
        public void mo34228a(int i, int i2) {
        }

        /* renamed from: a */
        public void mo10404a(@NonNull View view, float f, float f2) {
        }

        /* renamed from: a */
        public void mo15366a(@NonNull View view, int i) {
        }

        /* renamed from: a */
        public void mo10402a(@NonNull View view, int i, int i2, @AbstractC0059Px int i3, @AbstractC0059Px int i4) {
        }

        /* renamed from: b */
        public int mo10414b(@NonNull View view) {
            return 0;
        }

        /* renamed from: b */
        public int mo10413b(@NonNull View view, int i, int i2) {
            return 0;
        }

        /* renamed from: b */
        public void mo31827b(int i, int i2) {
        }

        /* renamed from: b */
        public boolean mo34225b(int i) {
            return false;
        }

        /* renamed from: b */
        public abstract boolean mo10401b(@NonNull View view, int i);

        /* renamed from: c */
        public int m34333c(int i) {
            return i;
        }
    }

    /* renamed from: a */
    public static ViewDragHelper m34365a(@NonNull ViewGroup viewGroup, @NonNull AbstractC0530a aVar) {
        return new ViewDragHelper(viewGroup.getContext(), viewGroup, aVar);
    }

    /* renamed from: a */
    public static ViewDragHelper m34366a(@NonNull ViewGroup viewGroup, float f, @NonNull AbstractC0530a aVar) {
        ViewDragHelper a = m34365a(viewGroup, aVar);
        a.f4370r = (int) (a.f4370r * (1.0f / f));
        return a;
    }

    private ViewDragHelper(@NonNull Context context, @NonNull ViewGroup viewGroup, @NonNull AbstractC0530a aVar) {
        if (viewGroup == null) {
            throw new IllegalArgumentException("Parent view may not be null");
        } else if (aVar != null) {
            this.f4367K = viewGroup;
            this.f4364H = aVar;
            ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
            this.f4361E = (int) ((context.getResources().getDisplayMetrics().density * 20.0f) + 0.5f);
            this.f4370r = viewConfiguration.getScaledTouchSlop();
            this.f4359C = viewConfiguration.getScaledMaximumFlingVelocity();
            this.f4360D = viewConfiguration.getScaledMinimumFlingVelocity();
            this.f4363G = new OverScroller(context, f4340L);
        } else {
            throw new IllegalArgumentException("Callback may not be null");
        }
    }

    /* renamed from: a */
    public void m34381a(float f) {
        this.f4360D = f;
    }

    /* renamed from: a */
    public float m34382a() {
        return this.f4360D;
    }

    /* renamed from: b */
    public int m34363b() {
        return this.f4369q;
    }

    /* renamed from: a */
    public void m34376a(int i) {
        this.f4362F = i;
    }

    @AbstractC0059Px
    /* renamed from: c */
    public int m34353c() {
        return this.f4361E;
    }

    /* renamed from: a */
    public void m34370a(@NonNull View view, int i) {
        if (view.getParent() == this.f4367K) {
            this.f4365I = view;
            this.f4371s = i;
            this.f4364H.mo15366a(view, i);
            m34352c(1);
            return;
        }
        throw new IllegalArgumentException("captureChildView: parameter must be a descendant of the ViewDragHelper's tracked parent view (" + this.f4367K + ")");
    }

    @Nullable
    /* renamed from: d */
    public View m34348d() {
        return this.f4365I;
    }

    /* renamed from: e */
    public int m34345e() {
        return this.f4371s;
    }

    @AbstractC0059Px
    /* renamed from: f */
    public int m34342f() {
        return this.f4370r;
    }

    /* renamed from: g */
    public void m34339g() {
        this.f4371s = -1;
        m34335i();
        VelocityTracker velocityTracker = this.f4358B;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f4358B = null;
        }
    }

    /* renamed from: h */
    public void m34337h() {
        m34339g();
        if (this.f4369q == 2) {
            int currX = this.f4363G.getCurrX();
            int currY = this.f4363G.getCurrY();
            this.f4363G.abortAnimation();
            int currX2 = this.f4363G.getCurrX();
            int currY2 = this.f4363G.getCurrY();
            this.f4364H.mo10402a(this.f4365I, currX2, currY2, currX2 - currX, currY2 - currY);
        }
        m34352c(0);
    }

    /* renamed from: a */
    public boolean m34369a(@NonNull View view, int i, int i2) {
        this.f4365I = view;
        this.f4371s = -1;
        boolean b = m34357b(i, i2, 0, 0);
        if (!b && this.f4369q == 0 && this.f4365I != null) {
            this.f4365I = null;
        }
        return b;
    }

    /* renamed from: a */
    public boolean m34375a(int i, int i2) {
        if (this.f4366J) {
            return m34357b(i, i2, (int) this.f4358B.getXVelocity(this.f4371s), (int) this.f4358B.getYVelocity(this.f4371s));
        }
        throw new IllegalStateException("Cannot settleCapturedViewAt outside of a call to Callback#onViewReleased");
    }

    /* renamed from: b */
    private boolean m34357b(int i, int i2, int i3, int i4) {
        int left = this.f4365I.getLeft();
        int top2 = this.f4365I.getTop();
        int i5 = i - left;
        int i6 = i2 - top2;
        if (i5 == 0 && i6 == 0) {
            this.f4363G.abortAnimation();
            m34352c(0);
            return false;
        }
        this.f4363G.startScroll(left, top2, i5, i6, m34368a(this.f4365I, i5, i6, i3, i4));
        m34352c(2);
        return true;
    }

    /* renamed from: a */
    private int m34368a(View view, int i, int i2, int i3, int i4) {
        float f;
        float f2;
        float f3;
        float f4;
        int b = m34358b(i3, (int) this.f4360D, (int) this.f4359C);
        int b2 = m34358b(i4, (int) this.f4360D, (int) this.f4359C);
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
        return (int) ((m34374a(i, b, this.f4364H.mo10405a(view)) * f5) + (m34374a(i2, b2, this.f4364H.mo10414b(view)) * (f4 / f3)));
    }

    /* renamed from: a */
    private int m34374a(int i, int i2, int i3) {
        int i4;
        if (i == 0) {
            return 0;
        }
        int width = this.f4367K.getWidth();
        float f = width / 2;
        float b = f + (m34362b(Math.min(1.0f, Math.abs(i) / width)) * f);
        int abs = Math.abs(i2);
        if (abs > 0) {
            i4 = Math.round(Math.abs(b / abs) * 1000.0f) * 4;
        } else {
            i4 = (int) (((Math.abs(i) / i3) + 1.0f) * 256.0f);
        }
        return Math.min(i4, 600);
    }

    /* renamed from: b */
    private int m34358b(int i, int i2, int i3) {
        int abs = Math.abs(i);
        if (abs < i2) {
            return 0;
        }
        return abs > i3 ? i > 0 ? i3 : -i3 : i;
    }

    /* renamed from: a */
    private float m34379a(float f, float f2, float f3) {
        float abs = Math.abs(f);
        if (abs < f2) {
            return 0.0f;
        }
        return abs > f3 ? f > 0.0f ? f3 : -f3 : f;
    }

    /* renamed from: b */
    private float m34362b(float f) {
        return (float) Math.sin((f - 0.5f) * 0.47123894f);
    }

    /* renamed from: a */
    public void m34373a(int i, int i2, int i3, int i4) {
        if (this.f4366J) {
            this.f4363G.fling(this.f4365I.getLeft(), this.f4365I.getTop(), (int) this.f4358B.getXVelocity(this.f4371s), (int) this.f4358B.getYVelocity(this.f4371s), i, i3, i2, i4);
            m34352c(2);
            return;
        }
        throw new IllegalStateException("Cannot flingCapturedView outside of a call to Callback#onViewReleased");
    }

    /* renamed from: a */
    public boolean m34364a(boolean z) {
        if (this.f4369q == 2) {
            boolean computeScrollOffset = this.f4363G.computeScrollOffset();
            int currX = this.f4363G.getCurrX();
            int currY = this.f4363G.getCurrY();
            int left = currX - this.f4365I.getLeft();
            int top2 = currY - this.f4365I.getTop();
            if (left != 0) {
                ViewCompat.m35192o(this.f4365I, left);
            }
            if (top2 != 0) {
                ViewCompat.m35195n(this.f4365I, top2);
            }
            if (!(left == 0 && top2 == 0)) {
                this.f4364H.mo10402a(this.f4365I, currX, currY, left, top2);
            }
            if (computeScrollOffset && currX == this.f4363G.getFinalX() && currY == this.f4363G.getFinalY()) {
                this.f4363G.abortAnimation();
                computeScrollOffset = false;
            }
            if (!computeScrollOffset) {
                if (z) {
                    this.f4367K.post(this.f4368M);
                } else {
                    m34352c(0);
                }
            }
        }
        return this.f4369q == 2;
    }

    /* renamed from: a */
    private void m34380a(float f, float f2) {
        this.f4366J = true;
        this.f4364H.mo10404a(this.f4365I, f, f2);
        this.f4366J = false;
        if (this.f4369q == 1) {
            m34352c(0);
        }
    }

    /* renamed from: i */
    private void m34335i() {
        float[] fArr = this.f4372t;
        if (fArr != null) {
            Arrays.fill(fArr, 0.0f);
            Arrays.fill(this.f4373u, 0.0f);
            Arrays.fill(this.f4374v, 0.0f);
            Arrays.fill(this.f4375w, 0.0f);
            Arrays.fill(this.f4376x, 0);
            Arrays.fill(this.f4377y, 0);
            Arrays.fill(this.f4378z, 0);
            this.f4357A = 0;
        }
    }

    /* renamed from: f */
    private void m34341f(int i) {
        if (this.f4372t != null && m34360b(i)) {
            this.f4372t[i] = 0.0f;
            this.f4373u[i] = 0.0f;
            this.f4374v[i] = 0.0f;
            this.f4375w[i] = 0.0f;
            this.f4376x[i] = 0;
            this.f4377y[i] = 0;
            this.f4378z[i] = 0;
            this.f4357A = (~(1 << i)) & this.f4357A;
        }
    }

    /* renamed from: g */
    private void m34338g(int i) {
        float[] fArr = this.f4372t;
        if (fArr == null || fArr.length <= i) {
            int i2 = i + 1;
            float[] fArr2 = new float[i2];
            float[] fArr3 = new float[i2];
            float[] fArr4 = new float[i2];
            float[] fArr5 = new float[i2];
            int[] iArr = new int[i2];
            int[] iArr2 = new int[i2];
            int[] iArr3 = new int[i2];
            float[] fArr6 = this.f4372t;
            if (fArr6 != null) {
                System.arraycopy(fArr6, 0, fArr2, 0, fArr6.length);
                float[] fArr7 = this.f4373u;
                System.arraycopy(fArr7, 0, fArr3, 0, fArr7.length);
                float[] fArr8 = this.f4374v;
                System.arraycopy(fArr8, 0, fArr4, 0, fArr8.length);
                float[] fArr9 = this.f4375w;
                System.arraycopy(fArr9, 0, fArr5, 0, fArr9.length);
                int[] iArr4 = this.f4376x;
                System.arraycopy(iArr4, 0, iArr, 0, iArr4.length);
                int[] iArr5 = this.f4377y;
                System.arraycopy(iArr5, 0, iArr2, 0, iArr5.length);
                int[] iArr6 = this.f4378z;
                System.arraycopy(iArr6, 0, iArr3, 0, iArr6.length);
            }
            this.f4372t = fArr2;
            this.f4373u = fArr3;
            this.f4374v = fArr4;
            this.f4375w = fArr5;
            this.f4376x = iArr;
            this.f4377y = iArr2;
            this.f4378z = iArr3;
        }
    }

    /* renamed from: a */
    private void m34378a(float f, float f2, int i) {
        m34338g(i);
        float[] fArr = this.f4372t;
        this.f4374v[i] = f;
        fArr[i] = f;
        float[] fArr2 = this.f4373u;
        this.f4375w[i] = f2;
        fArr2[i] = f2;
        this.f4376x[i] = m34340f((int) f, (int) f2);
        this.f4357A |= 1 << i;
    }

    /* renamed from: c */
    private void m34349c(MotionEvent motionEvent) {
        int pointerCount = motionEvent.getPointerCount();
        for (int i = 0; i < pointerCount; i++) {
            int pointerId = motionEvent.getPointerId(i);
            if (m34336h(pointerId)) {
                float x = motionEvent.getX(i);
                float y = motionEvent.getY(i);
                this.f4374v[pointerId] = x;
                this.f4375w[pointerId] = y;
            }
        }
    }

    /* renamed from: b */
    public boolean m34360b(int i) {
        return ((1 << i) & this.f4357A) != 0;
    }

    /* renamed from: c */
    void m34352c(int i) {
        this.f4367K.removeCallbacks(this.f4368M);
        if (this.f4369q != i) {
            this.f4369q = i;
            this.f4364H.mo15256a(i);
            if (this.f4369q == 0) {
                this.f4365I = null;
            }
        }
    }

    /* renamed from: b */
    boolean m34355b(View view, int i) {
        if (view == this.f4365I && this.f4371s == i) {
            return true;
        }
        if (view == null || !this.f4364H.mo10401b(view, i)) {
            return false;
        }
        this.f4371s = i;
        m34370a(view, i);
        return true;
    }

    /* renamed from: a */
    protected boolean m34367a(@NonNull View view, boolean z, int i, int i2, int i3, int i4) {
        int i5;
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int scrollX = view.getScrollX();
            int scrollY = view.getScrollY();
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = viewGroup.getChildAt(childCount);
                int i6 = i3 + scrollX;
                if (i6 >= childAt.getLeft() && i6 < childAt.getRight() && (i5 = i4 + scrollY) >= childAt.getTop() && i5 < childAt.getBottom() && m34367a(childAt, true, i, i2, i6 - childAt.getLeft(), i5 - childAt.getTop())) {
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
    public boolean m34372a(@androidx.annotation.NonNull android.view.MotionEvent r17) {
        /*
            Method dump skipped, instructions count: 332
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.customview.p034a.ViewDragHelper.m34372a(android.view.MotionEvent):boolean");
    }

    /* renamed from: b */
    public void m34356b(@NonNull MotionEvent motionEvent) {
        int i;
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            m34339g();
        }
        if (this.f4358B == null) {
            this.f4358B = VelocityTracker.obtain();
        }
        this.f4358B.addMovement(motionEvent);
        int i2 = 0;
        switch (actionMasked) {
            case 0:
                float x = motionEvent.getX();
                float y = motionEvent.getY();
                int pointerId = motionEvent.getPointerId(0);
                View e = m34343e((int) x, (int) y);
                m34378a(x, y, pointerId);
                m34355b(e, pointerId);
                int i3 = this.f4376x[pointerId];
                int i4 = this.f4362F;
                if ((i3 & i4) != 0) {
                    this.f4364H.mo34228a(i3 & i4, pointerId);
                    return;
                }
                return;
            case 1:
                if (this.f4369q == 1) {
                    m34334j();
                }
                m34339g();
                return;
            case 2:
                if (this.f4369q != 1) {
                    int pointerCount = motionEvent.getPointerCount();
                    while (i2 < pointerCount) {
                        int pointerId2 = motionEvent.getPointerId(i2);
                        if (m34336h(pointerId2)) {
                            float x2 = motionEvent.getX(i2);
                            float y2 = motionEvent.getY(i2);
                            float f = x2 - this.f4372t[pointerId2];
                            float f2 = y2 - this.f4373u[pointerId2];
                            m34361b(f, f2, pointerId2);
                            if (this.f4369q != 1) {
                                View e2 = m34343e((int) x2, (int) y2);
                                if (m34371a(e2, f, f2) && m34355b(e2, pointerId2)) {
                                }
                            }
                            m34349c(motionEvent);
                            return;
                        }
                        i2++;
                    }
                    m34349c(motionEvent);
                    return;
                } else if (m34336h(this.f4371s)) {
                    int findPointerIndex = motionEvent.findPointerIndex(this.f4371s);
                    float x3 = motionEvent.getX(findPointerIndex);
                    float y3 = motionEvent.getY(findPointerIndex);
                    float[] fArr = this.f4374v;
                    int i5 = this.f4371s;
                    int i6 = (int) (x3 - fArr[i5]);
                    int i7 = (int) (y3 - this.f4375w[i5]);
                    m34350c(this.f4365I.getLeft() + i6, this.f4365I.getTop() + i7, i6, i7);
                    m34349c(motionEvent);
                    return;
                } else {
                    return;
                }
            case 3:
                if (this.f4369q == 1) {
                    m34380a(0.0f, 0.0f);
                }
                m34339g();
                return;
            case 4:
            default:
                return;
            case 5:
                int pointerId3 = motionEvent.getPointerId(actionIndex);
                float x4 = motionEvent.getX(actionIndex);
                float y4 = motionEvent.getY(actionIndex);
                m34378a(x4, y4, pointerId3);
                if (this.f4369q == 0) {
                    m34355b(m34343e((int) x4, (int) y4), pointerId3);
                    int i8 = this.f4376x[pointerId3];
                    int i9 = this.f4362F;
                    if ((i8 & i9) != 0) {
                        this.f4364H.mo34228a(i8 & i9, pointerId3);
                        return;
                    }
                    return;
                } else if (m34346d((int) x4, (int) y4)) {
                    m34355b(this.f4365I, pointerId3);
                    return;
                } else {
                    return;
                }
            case 6:
                int pointerId4 = motionEvent.getPointerId(actionIndex);
                if (this.f4369q == 1 && pointerId4 == this.f4371s) {
                    int pointerCount2 = motionEvent.getPointerCount();
                    while (true) {
                        if (i2 < pointerCount2) {
                            int pointerId5 = motionEvent.getPointerId(i2);
                            if (pointerId5 != this.f4371s) {
                                View e3 = m34343e((int) motionEvent.getX(i2), (int) motionEvent.getY(i2));
                                View view = this.f4365I;
                                if (e3 == view && m34355b(view, pointerId5)) {
                                    i = this.f4371s;
                                }
                            }
                            i2++;
                        } else {
                            i = -1;
                        }
                    }
                    if (i == -1) {
                        m34334j();
                    }
                }
                m34341f(pointerId4);
                return;
        }
    }

    /* renamed from: b */
    private void m34361b(float f, float f2, int i) {
        int i2 = 1;
        if (!m34377a(f, f2, i, 1)) {
            i2 = 0;
        }
        if (m34377a(f2, f, i, 4)) {
            i2 |= 4;
        }
        if (m34377a(f, f2, i, 2)) {
            i2 |= 2;
        }
        if (m34377a(f2, f, i, 8)) {
            i2 |= 8;
        }
        if (i2 != 0) {
            int[] iArr = this.f4377y;
            iArr[i] = iArr[i] | i2;
            this.f4364H.mo31827b(i2, i);
        }
    }

    /* renamed from: a */
    private boolean m34377a(float f, float f2, int i, int i2) {
        float abs = Math.abs(f);
        float abs2 = Math.abs(f2);
        if (!((this.f4376x[i] & i2) != i2 || (this.f4362F & i2) == 0 || (this.f4378z[i] & i2) == i2 || (this.f4377y[i] & i2) == i2)) {
            int i3 = this.f4370r;
            if (abs > i3 || abs2 > i3) {
                if (abs >= abs2 * 0.5f || !this.f4364H.mo34225b(i2)) {
                    return (this.f4377y[i] & i2) == 0 && abs > ((float) this.f4370r);
                }
                int[] iArr = this.f4378z;
                iArr[i] = iArr[i] | i2;
                return false;
            }
        }
        return false;
    }

    /* renamed from: a */
    private boolean m34371a(View view, float f, float f2) {
        if (view == null) {
            return false;
        }
        boolean z = this.f4364H.mo10405a(view) > 0;
        boolean z2 = this.f4364H.mo10414b(view) > 0;
        if (!z || !z2) {
            return z ? Math.abs(f) > ((float) this.f4370r) : z2 && Math.abs(f2) > ((float) this.f4370r);
        }
        int i = this.f4370r;
        return (f * f) + (f2 * f2) > ((float) (i * i));
    }

    /* renamed from: d */
    public boolean m34347d(int i) {
        int length = this.f4372t.length;
        for (int i2 = 0; i2 < length; i2++) {
            if (m34359b(i, i2)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: b */
    public boolean m34359b(int i, int i2) {
        if (!m34360b(i2)) {
            return false;
        }
        boolean z = (i & 1) == 1;
        boolean z2 = (i & 2) == 2;
        float f = this.f4374v[i2] - this.f4372t[i2];
        float f2 = this.f4375w[i2] - this.f4373u[i2];
        if (!z || !z2) {
            return z ? Math.abs(f) > ((float) this.f4370r) : z2 && Math.abs(f2) > ((float) this.f4370r);
        }
        int i3 = this.f4370r;
        return (f * f) + (f2 * f2) > ((float) (i3 * i3));
    }

    /* renamed from: e */
    public boolean m34344e(int i) {
        int length = this.f4376x.length;
        for (int i2 = 0; i2 < length; i2++) {
            if (m34351c(i, i2)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: c */
    public boolean m34351c(int i, int i2) {
        return m34360b(i2) && (i & this.f4376x[i2]) != 0;
    }

    /* renamed from: j */
    private void m34334j() {
        this.f4358B.computeCurrentVelocity(1000, this.f4359C);
        m34380a(m34379a(this.f4358B.getXVelocity(this.f4371s), this.f4360D, this.f4359C), m34379a(this.f4358B.getYVelocity(this.f4371s), this.f4360D, this.f4359C));
    }

    /* renamed from: c */
    private void m34350c(int i, int i2, int i3, int i4) {
        int i5;
        int i6;
        int left = this.f4365I.getLeft();
        int top2 = this.f4365I.getTop();
        if (i3 != 0) {
            int a = this.f4364H.mo10403a(this.f4365I, i, i3);
            ViewCompat.m35192o(this.f4365I, a - left);
            i5 = a;
        } else {
            i5 = i;
        }
        if (i4 != 0) {
            int b = this.f4364H.mo10413b(this.f4365I, i2, i4);
            ViewCompat.m35195n(this.f4365I, b - top2);
            i6 = b;
        } else {
            i6 = i2;
        }
        if (i3 != 0 || i4 != 0) {
            this.f4364H.mo10402a(this.f4365I, i5, i6, i5 - left, i6 - top2);
        }
    }

    /* renamed from: d */
    public boolean m34346d(int i, int i2) {
        return m34354b(this.f4365I, i, i2);
    }

    /* renamed from: b */
    public boolean m34354b(@Nullable View view, int i, int i2) {
        return view != null && i >= view.getLeft() && i < view.getRight() && i2 >= view.getTop() && i2 < view.getBottom();
    }

    @Nullable
    /* renamed from: e */
    public View m34343e(int i, int i2) {
        for (int childCount = this.f4367K.getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = this.f4367K.getChildAt(this.f4364H.m34333c(childCount));
            if (i >= childAt.getLeft() && i < childAt.getRight() && i2 >= childAt.getTop() && i2 < childAt.getBottom()) {
                return childAt;
            }
        }
        return null;
    }

    /* renamed from: f */
    private int m34340f(int i, int i2) {
        int i3 = i < this.f4367K.getLeft() + this.f4361E ? 1 : 0;
        if (i2 < this.f4367K.getTop() + this.f4361E) {
            i3 |= 4;
        }
        if (i > this.f4367K.getRight() - this.f4361E) {
            i3 |= 2;
        }
        return i2 > this.f4367K.getBottom() - this.f4361E ? i3 | 8 : i3;
    }

    /* renamed from: h */
    private boolean m34336h(int i) {
        if (m34360b(i)) {
            return true;
        }
        Log.e(f4353m, "Ignoring pointerId=" + i + " because ACTION_DOWN was not received for this pointer before ACTION_MOVE. It likely happened because  ViewDragHelper did not receive all the events in the event stream.");
        return false;
    }
}
