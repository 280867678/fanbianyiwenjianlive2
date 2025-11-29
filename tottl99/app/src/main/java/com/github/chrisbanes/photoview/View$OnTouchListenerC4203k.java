package com.github.chrisbanes.photoview;

import android.content.Context;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.Interpolator;
import android.widget.ImageView;
import android.widget.OverScroller;

/* renamed from: com.github.chrisbanes.photoview.k */
/* loaded from: classes.dex */
public class View$OnTouchListenerC4203k implements View.OnTouchListener, View.OnLayoutChangeListener {

    /* renamed from: a */
    private static float f15797a = 3.0f;

    /* renamed from: b */
    private static float f15798b = 1.75f;

    /* renamed from: c */
    private static float f15799c = 1.0f;

    /* renamed from: d */
    private static int f15800d = 200;

    /* renamed from: e */
    private static int f15801e = 1;

    /* renamed from: A */
    private AbstractC4199g f15802A;

    /* renamed from: B */
    private AbstractC4200h f15803B;

    /* renamed from: C */
    private AbstractC4201i f15804C;

    /* renamed from: D */
    private RunnableC4209f f15805D;

    /* renamed from: I */
    private float f15808I;

    /* renamed from: m */
    private ImageView f15819m;

    /* renamed from: n */
    private GestureDetector f15820n;

    /* renamed from: o */
    private C4193b f15821o;

    /* renamed from: u */
    private AbstractC4196d f15827u;

    /* renamed from: v */
    private AbstractC4198f f15828v;

    /* renamed from: w */
    private AbstractC4197e f15829w;

    /* renamed from: x */
    private AbstractC4202j f15830x;

    /* renamed from: y */
    private View.OnClickListener f15831y;

    /* renamed from: z */
    private View.OnLongClickListener f15832z;

    /* renamed from: f */
    private Interpolator f15812f = new AccelerateDecelerateInterpolator();

    /* renamed from: g */
    private int f15813g = f15800d;

    /* renamed from: h */
    private float f15814h = f15799c;

    /* renamed from: i */
    private float f15815i = f15798b;

    /* renamed from: j */
    private float f15816j = f15797a;

    /* renamed from: k */
    private boolean f15817k = true;

    /* renamed from: l */
    private boolean f15818l = false;

    /* renamed from: p */
    private final Matrix f15822p = new Matrix();

    /* renamed from: q */
    private final Matrix f15823q = new Matrix();

    /* renamed from: r */
    private final Matrix f15824r = new Matrix();

    /* renamed from: s */
    private final RectF f15825s = new RectF();

    /* renamed from: t */
    private final float[] f15826t = new float[9];

    /* renamed from: G */
    private int f15806G = 2;

    /* renamed from: H */
    private int f15807H = 2;

    /* renamed from: J */
    private boolean f15809J = true;

    /* renamed from: K */
    private ImageView.ScaleType f15810K = ImageView.ScaleType.FIT_CENTER;

    /* renamed from: L */
    private AbstractC4195c f15811L = new C4204a();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.github.chrisbanes.photoview.k$a */
    /* loaded from: classes.dex */
    public class C4204a implements AbstractC4195c {
        C4204a() {
            View$OnTouchListenerC4203k.this = r1;
        }

        @Override // com.github.chrisbanes.photoview.AbstractC4195c
        /* renamed from: a */
        public void mo14942a(float f, float f2) {
            if (View$OnTouchListenerC4203k.this.f15821o.mo14937e()) {
                return;
            }
            if (View$OnTouchListenerC4203k.this.f15804C != null) {
                View$OnTouchListenerC4203k.this.f15804C.mo14950a(f, f2);
            }
            View$OnTouchListenerC4203k.this.f15824r.postTranslate(f, f2);
            View$OnTouchListenerC4203k.this.m18078B();
            ViewParent parent = View$OnTouchListenerC4203k.this.f15819m.getParent();
            if (!View$OnTouchListenerC4203k.this.f15817k || View$OnTouchListenerC4203k.this.f15821o.mo14937e() || View$OnTouchListenerC4203k.this.f15818l) {
                if (parent == null) {
                    return;
                }
                parent.requestDisallowInterceptTouchEvent(true);
            } else if ((View$OnTouchListenerC4203k.this.f15806G != 2 && ((View$OnTouchListenerC4203k.this.f15806G != 0 || f < 1.0f) && ((View$OnTouchListenerC4203k.this.f15806G != 1 || f > -1.0f) && ((View$OnTouchListenerC4203k.this.f15807H != 0 || f2 < 1.0f) && (View$OnTouchListenerC4203k.this.f15807H != 1 || f2 > -1.0f))))) || parent == null) {
            } else {
                parent.requestDisallowInterceptTouchEvent(false);
            }
        }

        @Override // com.github.chrisbanes.photoview.AbstractC4195c
        /* renamed from: b */
        public void mo14943b(float f, float f2, float f3) {
            if (View$OnTouchListenerC4203k.this.mo14957M() < View$OnTouchListenerC4203k.this.f15816j || f < 1.0f) {
                if (View$OnTouchListenerC4203k.this.f15802A != null) {
                    View$OnTouchListenerC4203k.this.f15802A.mo14948a(f, f2, f3);
                }
                View$OnTouchListenerC4203k.this.f15824r.postScale(f, f, f2, f3);
                View$OnTouchListenerC4203k.this.m18078B();
            }
        }

        @Override // com.github.chrisbanes.photoview.AbstractC4195c
        /* renamed from: c */
        public void mo14944c(float f, float f2, float f3, float f4) {
            View$OnTouchListenerC4203k view$OnTouchListenerC4203k = View$OnTouchListenerC4203k.this;
            view$OnTouchListenerC4203k.f15805D = new RunnableC4209f(view$OnTouchListenerC4203k.f15819m.getContext());
            RunnableC4209f runnableC4209f = View$OnTouchListenerC4203k.this.f15805D;
            View$OnTouchListenerC4203k view$OnTouchListenerC4203k2 = View$OnTouchListenerC4203k.this;
            int m18083I = view$OnTouchListenerC4203k2.m18083I(view$OnTouchListenerC4203k2.f15819m);
            View$OnTouchListenerC4203k view$OnTouchListenerC4203k3 = View$OnTouchListenerC4203k.this;
            runnableC4209f.mo14991b(m18083I, view$OnTouchListenerC4203k3.m18082H(view$OnTouchListenerC4203k3.f15819m), (int) f3, (int) f4);
            View$OnTouchListenerC4203k.this.f15819m.post(View$OnTouchListenerC4203k.this.f15805D);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.github.chrisbanes.photoview.k$b */
    /* loaded from: classes.dex */
    public class C4205b extends GestureDetector.SimpleOnGestureListener {
        C4205b() {
            View$OnTouchListenerC4203k.this = r1;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
            if (View$OnTouchListenerC4203k.this.f15803B == null || View$OnTouchListenerC4203k.this.mo14957M() > View$OnTouchListenerC4203k.f15799c || motionEvent.getPointerCount() > View$OnTouchListenerC4203k.f15801e || motionEvent2.getPointerCount() > View$OnTouchListenerC4203k.f15801e) {
                return false;
            }
            return View$OnTouchListenerC4203k.this.f15803B.onFling(motionEvent, motionEvent2, f, f2);
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public void onLongPress(MotionEvent motionEvent) {
            if (View$OnTouchListenerC4203k.this.f15832z != null) {
                View$OnTouchListenerC4203k.this.f15832z.onLongClick(View$OnTouchListenerC4203k.this.f15819m);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.github.chrisbanes.photoview.k$c */
    /* loaded from: classes.dex */
    public class GestureDetector$OnDoubleTapListenerC4206c implements GestureDetector.OnDoubleTapListener {
        GestureDetector$OnDoubleTapListenerC4206c() {
            View$OnTouchListenerC4203k.this = r1;
        }

        @Override // android.view.GestureDetector.OnDoubleTapListener
        public boolean onDoubleTap(MotionEvent motionEvent) {
            View$OnTouchListenerC4203k view$OnTouchListenerC4203k;
            float mo14956L;
            try {
                float mo14957M = View$OnTouchListenerC4203k.this.mo14957M();
                float x = motionEvent.getX();
                float y = motionEvent.getY();
                if (mo14957M < View$OnTouchListenerC4203k.this.mo14955K()) {
                    view$OnTouchListenerC4203k = View$OnTouchListenerC4203k.this;
                    mo14956L = view$OnTouchListenerC4203k.mo14955K();
                } else if (mo14957M < View$OnTouchListenerC4203k.this.mo14955K() || mo14957M >= View$OnTouchListenerC4203k.this.mo14954J()) {
                    view$OnTouchListenerC4203k = View$OnTouchListenerC4203k.this;
                    mo14956L = view$OnTouchListenerC4203k.mo14956L();
                } else {
                    view$OnTouchListenerC4203k = View$OnTouchListenerC4203k.this;
                    mo14956L = view$OnTouchListenerC4203k.mo14954J();
                }
                view$OnTouchListenerC4203k.mo14976i0(mo14956L, x, y, true);
            } catch (ArrayIndexOutOfBoundsException unused) {
            }
            return true;
        }

        @Override // android.view.GestureDetector.OnDoubleTapListener
        public boolean onDoubleTapEvent(MotionEvent motionEvent) {
            return false;
        }

        @Override // android.view.GestureDetector.OnDoubleTapListener
        public boolean onSingleTapConfirmed(MotionEvent motionEvent) {
            if (View$OnTouchListenerC4203k.this.f15831y != null) {
                View$OnTouchListenerC4203k.this.f15831y.onClick(View$OnTouchListenerC4203k.this.f15819m);
            }
            RectF mo14952D = View$OnTouchListenerC4203k.this.mo14952D();
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            if (View$OnTouchListenerC4203k.this.f15830x != null) {
                View$OnTouchListenerC4203k.this.f15830x.mo14951a(View$OnTouchListenerC4203k.this.f15819m, x, y);
            }
            if (mo14952D != null) {
                if (!mo14952D.contains(x, y)) {
                    if (View$OnTouchListenerC4203k.this.f15829w == null) {
                        return false;
                    }
                    View$OnTouchListenerC4203k.this.f15829w.mo14946a(View$OnTouchListenerC4203k.this.f15819m);
                    return false;
                }
                float width = (x - mo14952D.left) / mo14952D.width();
                float height = (y - mo14952D.top) / mo14952D.height();
                if (View$OnTouchListenerC4203k.this.f15828v == null) {
                    return true;
                }
                View$OnTouchListenerC4203k.this.f15828v.mo14947a(View$OnTouchListenerC4203k.this.f15819m, width, height);
                return true;
            }
            return false;
        }
    }

    /* renamed from: com.github.chrisbanes.photoview.k$d */
    /* loaded from: classes.dex */
    public static /* synthetic */ class C4207d {

        /* renamed from: a */
        static final /* synthetic */ int[] f15836a;

        static {
            int[] iArr = new int[ImageView.ScaleType.values().length];
            f15836a = iArr;
            try {
                iArr[ImageView.ScaleType.FIT_CENTER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f15836a[ImageView.ScaleType.FIT_START.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f15836a[ImageView.ScaleType.FIT_END.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f15836a[ImageView.ScaleType.FIT_XY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* renamed from: com.github.chrisbanes.photoview.k$e */
    /* loaded from: classes.dex */
    public class RunnableC4208e implements Runnable {

        /* renamed from: a */
        private final float f15837a;

        /* renamed from: b */
        private final float f15838b;

        /* renamed from: c */
        private final long f15839c = System.currentTimeMillis();

        /* renamed from: d */
        private final float f15840d;

        /* renamed from: e */
        private final float f15841e;

        public RunnableC4208e(float f, float f2, float f3, float f4) {
            View$OnTouchListenerC4203k.this = r1;
            this.f15837a = f3;
            this.f15838b = f4;
            this.f15840d = f;
            this.f15841e = f2;
        }

        /* renamed from: a */
        private float m18147a() {
            return View$OnTouchListenerC4203k.this.f15812f.getInterpolation(Math.min(1.0f, (((float) (System.currentTimeMillis() - this.f15839c)) * 1.0f) / View$OnTouchListenerC4203k.this.f15813g));
        }

        @Override // java.lang.Runnable
        public void run() {
            float m18147a = m18147a();
            float f = this.f15840d;
            View$OnTouchListenerC4203k.this.f15811L.mo14943b((f + ((this.f15841e - f) * m18147a)) / View$OnTouchListenerC4203k.this.mo14957M(), this.f15837a, this.f15838b);
            if (m18147a < 1.0f) {
                C4192a.m18059a(View$OnTouchListenerC4203k.this.f15819m, this);
            }
        }
    }

    /* renamed from: com.github.chrisbanes.photoview.k$f */
    /* loaded from: classes.dex */
    public class RunnableC4209f implements Runnable {

        /* renamed from: a */
        private final OverScroller f15843a;

        /* renamed from: b */
        private int f15844b;

        /* renamed from: c */
        private int f15845c;

        public RunnableC4209f(Context context) {
            View$OnTouchListenerC4203k.this = r1;
            this.f15843a = new OverScroller(context);
        }

        /* renamed from: a */
        public void mo14990a() {
            this.f15843a.forceFinished(true);
        }

        /* renamed from: b */
        public void mo14991b(int i, int i2, int i3, int i4) {
            int i5;
            int i6;
            int i7;
            int i8;
            RectF mo14952D = View$OnTouchListenerC4203k.this.mo14952D();
            if (mo14952D == null) {
                return;
            }
            int round = Math.round(-mo14952D.left);
            float f = i;
            if (f < mo14952D.width()) {
                i6 = Math.round(mo14952D.width() - f);
                i5 = 0;
            } else {
                i5 = round;
                i6 = i5;
            }
            int round2 = Math.round(-mo14952D.top);
            float f2 = i2;
            if (f2 < mo14952D.height()) {
                i8 = Math.round(mo14952D.height() - f2);
                i7 = 0;
            } else {
                i7 = round2;
                i8 = i7;
            }
            this.f15844b = round;
            this.f15845c = round2;
            if (round == i6 && round2 == i8) {
                return;
            }
            this.f15843a.fling(round, round2, i3, i4, i5, i6, i7, i8, 0, 0);
        }

        @Override // java.lang.Runnable
        public void run() {
            if (!this.f15843a.isFinished() && this.f15843a.computeScrollOffset()) {
                int currX = this.f15843a.getCurrX();
                int currY = this.f15843a.getCurrY();
                View$OnTouchListenerC4203k.this.f15824r.postTranslate(this.f15844b - currX, this.f15845c - currY);
                View$OnTouchListenerC4203k.this.m18078B();
                this.f15844b = currX;
                this.f15845c = currY;
                C4192a.m18059a(View$OnTouchListenerC4203k.this.f15819m, this);
            }
        }
    }

    public View$OnTouchListenerC4203k(ImageView imageView) {
        this.f15819m = imageView;
        imageView.setOnTouchListener(this);
        imageView.addOnLayoutChangeListener(this);
        if (imageView.isInEditMode()) {
            return;
        }
        this.f15808I = 0.0f;
        this.f15821o = new C4193b(imageView.getContext(), this.f15811L);
        GestureDetector gestureDetector = new GestureDetector(imageView.getContext(), new C4205b());
        this.f15820n = gestureDetector;
        gestureDetector.setOnDoubleTapListener(new GestureDetector$OnDoubleTapListenerC4206c());
    }

    /* renamed from: A */
    private void m18077A() {
        RunnableC4209f runnableC4209f = this.f15805D;
        if (runnableC4209f != null) {
            runnableC4209f.mo14990a();
            this.f15805D = null;
        }
    }

    /* renamed from: B */
    public void m18078B() {
        if (m18079C()) {
            m18086R(m18081F());
        }
    }

    /* renamed from: C */
    private boolean m18079C() {
        float f;
        RectF m18080E = m18080E(m18081F());
        if (m18080E == null) {
            return false;
        }
        float height = m18080E.height();
        float width = m18080E.width();
        float m18082H = m18082H(this.f15819m);
        float f2 = 0.0f;
        if (height <= m18082H) {
            int i = C4207d.f15836a[this.f15810K.ordinal()];
            if (i != 2) {
                float f3 = m18082H - height;
                if (i != 3) {
                    f3 /= 2.0f;
                }
                f = f3 - m18080E.top;
            } else {
                f = -m18080E.top;
            }
            this.f15807H = 2;
        } else {
            float f4 = m18080E.top;
            if (f4 > 0.0f) {
                this.f15807H = 0;
                f = -f4;
            } else {
                float f5 = m18080E.bottom;
                if (f5 < m18082H) {
                    this.f15807H = 1;
                    f = m18082H - f5;
                } else {
                    this.f15807H = -1;
                    f = 0.0f;
                }
            }
        }
        float m18083I = m18083I(this.f15819m);
        if (width <= m18083I) {
            int i2 = C4207d.f15836a[this.f15810K.ordinal()];
            if (i2 != 2) {
                float f6 = m18083I - width;
                if (i2 != 3) {
                    f6 /= 2.0f;
                }
                f2 = f6 - m18080E.left;
            } else {
                f2 = -m18080E.left;
            }
            this.f15806G = 2;
        } else {
            float f7 = m18080E.left;
            if (f7 > 0.0f) {
                this.f15806G = 0;
                f2 = -f7;
            } else {
                float f8 = m18080E.right;
                if (f8 < m18083I) {
                    f2 = m18083I - f8;
                    this.f15806G = 1;
                } else {
                    this.f15806G = -1;
                }
            }
        }
        this.f15824r.postTranslate(f2, f);
        return true;
    }

    /* renamed from: E */
    private RectF m18080E(Matrix matrix) {
        Drawable drawable = this.f15819m.getDrawable();
        if (drawable != null) {
            this.f15825s.set(0.0f, 0.0f, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
            matrix.mapRect(this.f15825s);
            return this.f15825s;
        }
        return null;
    }

    /* renamed from: F */
    private Matrix m18081F() {
        this.f15823q.set(this.f15822p);
        this.f15823q.postConcat(this.f15824r);
        return this.f15823q;
    }

    /* renamed from: H */
    public int m18082H(ImageView imageView) {
        return (imageView.getHeight() - imageView.getPaddingTop()) - imageView.getPaddingBottom();
    }

    /* renamed from: I */
    public int m18083I(ImageView imageView) {
        return (imageView.getWidth() - imageView.getPaddingLeft()) - imageView.getPaddingRight();
    }

    /* renamed from: O */
    private float m18084O(Matrix matrix, int i) {
        matrix.getValues(this.f15826t);
        return this.f15826t[i];
    }

    /* renamed from: P */
    private void m18085P() {
        this.f15824r.reset();
        mo14973f0(this.f15808I);
        m18086R(m18081F());
        m18079C();
    }

    /* renamed from: R */
    private void m18086R(Matrix matrix) {
        RectF m18080E;
        this.f15819m.setImageMatrix(matrix);
        if (this.f15827u == null || (m18080E = m18080E(matrix)) == null) {
            return;
        }
        this.f15827u.mo14945a(m18080E);
    }

    /* renamed from: o0 */
    private void m18102o0(Drawable drawable) {
        Matrix matrix;
        Matrix.ScaleToFit scaleToFit;
        float min;
        if (drawable == null) {
            return;
        }
        float m18083I = m18083I(this.f15819m);
        float m18082H = m18082H(this.f15819m);
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        this.f15822p.reset();
        float f = intrinsicWidth;
        float f2 = m18083I / f;
        float f3 = intrinsicHeight;
        float f4 = m18082H / f3;
        ImageView.ScaleType scaleType = this.f15810K;
        if (scaleType == ImageView.ScaleType.CENTER) {
            this.f15822p.postTranslate((m18083I - f) / 2.0f, (m18082H - f3) / 2.0f);
        } else {
            if (scaleType == ImageView.ScaleType.CENTER_CROP) {
                min = Math.max(f2, f4);
            } else if (scaleType == ImageView.ScaleType.CENTER_INSIDE) {
                min = Math.min(1.0f, Math.min(f2, f4));
            } else {
                RectF rectF = new RectF(0.0f, 0.0f, f, f3);
                RectF rectF2 = new RectF(0.0f, 0.0f, m18083I, m18082H);
                if (((int) this.f15808I) % 180 != 0) {
                    rectF = new RectF(0.0f, 0.0f, f3, f);
                }
                int i = C4207d.f15836a[this.f15810K.ordinal()];
                if (i == 1) {
                    matrix = this.f15822p;
                    scaleToFit = Matrix.ScaleToFit.CENTER;
                } else if (i == 2) {
                    matrix = this.f15822p;
                    scaleToFit = Matrix.ScaleToFit.START;
                } else if (i == 3) {
                    matrix = this.f15822p;
                    scaleToFit = Matrix.ScaleToFit.END;
                } else if (i == 4) {
                    matrix = this.f15822p;
                    scaleToFit = Matrix.ScaleToFit.FILL;
                }
                matrix.setRectToRect(rectF, rectF2, scaleToFit);
            }
            this.f15822p.postScale(min, min);
            this.f15822p.postTranslate((m18083I - (f * min)) / 2.0f, (m18082H - (f3 * min)) / 2.0f);
        }
        m18085P();
    }

    /* renamed from: D */
    public RectF mo14952D() {
        m18079C();
        return m18080E(m18081F());
    }

    /* renamed from: G */
    public Matrix mo14953G() {
        return this.f15823q;
    }

    /* renamed from: J */
    public float mo14954J() {
        return this.f15816j;
    }

    /* renamed from: K */
    public float mo14955K() {
        return this.f15815i;
    }

    /* renamed from: L */
    public float mo14956L() {
        return this.f15814h;
    }

    /* renamed from: M */
    public float mo14957M() {
        return (float) Math.sqrt(((float) Math.pow(m18084O(this.f15824r, 0), 2.0d)) + ((float) Math.pow(m18084O(this.f15824r, 3), 2.0d)));
    }

    /* renamed from: N */
    public ImageView.ScaleType mo14958N() {
        return this.f15810K;
    }

    /* renamed from: Q */
    public void mo14959Q(boolean z) {
        this.f15817k = z;
    }

    /* renamed from: S */
    public void mo14960S(float f) {
        C4210l.m18150a(this.f15814h, this.f15815i, f);
        this.f15816j = f;
    }

    /* renamed from: T */
    public void mo14961T(float f) {
        C4210l.m18150a(this.f15814h, f, this.f15816j);
        this.f15815i = f;
    }

    /* renamed from: U */
    public void mo14962U(float f) {
        C4210l.m18150a(f, this.f15815i, this.f15816j);
        this.f15814h = f;
    }

    /* renamed from: V */
    public void mo14963V(View.OnClickListener onClickListener) {
        this.f15831y = onClickListener;
    }

    /* renamed from: W */
    public void mo14964W(GestureDetector.OnDoubleTapListener onDoubleTapListener) {
        this.f15820n.setOnDoubleTapListener(onDoubleTapListener);
    }

    /* renamed from: X */
    public void mo14965X(View.OnLongClickListener onLongClickListener) {
        this.f15832z = onLongClickListener;
    }

    /* renamed from: Y */
    public void mo14966Y(AbstractC4196d abstractC4196d) {
        this.f15827u = abstractC4196d;
    }

    /* renamed from: Z */
    public void mo14967Z(AbstractC4197e abstractC4197e) {
        this.f15829w = abstractC4197e;
    }

    /* renamed from: a0 */
    public void mo14968a0(AbstractC4198f abstractC4198f) {
        this.f15828v = abstractC4198f;
    }

    /* renamed from: b0 */
    public void mo14969b0(AbstractC4199g abstractC4199g) {
        this.f15802A = abstractC4199g;
    }

    /* renamed from: c0 */
    public void mo14970c0(AbstractC4200h abstractC4200h) {
        this.f15803B = abstractC4200h;
    }

    /* renamed from: d0 */
    public void mo14971d0(AbstractC4201i abstractC4201i) {
        this.f15804C = abstractC4201i;
    }

    /* renamed from: e0 */
    public void mo14972e0(AbstractC4202j abstractC4202j) {
        this.f15830x = abstractC4202j;
    }

    /* renamed from: f0 */
    public void mo14973f0(float f) {
        this.f15824r.postRotate(f % 360.0f);
        m18078B();
    }

    /* renamed from: g0 */
    public void mo14974g0(float f) {
        this.f15824r.setRotate(f % 360.0f);
        m18078B();
    }

    /* renamed from: h0 */
    public void mo14975h0(float f) {
        mo14977j0(f, false);
    }

    /* renamed from: i0 */
    public void mo14976i0(float f, float f2, float f3, boolean z) {
        if (f < this.f15814h || f > this.f15816j) {
            throw new IllegalArgumentException("Scale must be within the range of minScale and maxScale");
        }
        if (z) {
            this.f15819m.post(new RunnableC4208e(mo14957M(), f, f2, f3));
            return;
        }
        this.f15824r.setScale(f, f, f2, f3);
        m18078B();
    }

    /* renamed from: j0 */
    public void mo14977j0(float f, boolean z) {
        mo14976i0(f, this.f15819m.getRight() / 2, this.f15819m.getBottom() / 2, z);
    }

    /* renamed from: k0 */
    public void mo14978k0(ImageView.ScaleType scaleType) {
        if (!C4210l.m18153d(scaleType) || scaleType == this.f15810K) {
            return;
        }
        this.f15810K = scaleType;
        mo14981n0();
    }

    /* renamed from: l0 */
    public void mo14979l0(int i) {
        this.f15813g = i;
    }

    /* renamed from: m0 */
    public void mo14980m0(boolean z) {
        this.f15809J = z;
        mo14981n0();
    }

    /* renamed from: n0 */
    public void mo14981n0() {
        if (this.f15809J) {
            m18102o0(this.f15819m.getDrawable());
        } else {
            m18085P();
        }
    }

    @Override // android.view.View.OnLayoutChangeListener
    public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        if (i == i5 && i2 == i6 && i3 == i7 && i4 == i8) {
            return;
        }
        m18102o0(this.f15819m.getDrawable());
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00af  */
    @Override // android.view.View.OnTouchListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onTouch(View view, MotionEvent motionEvent) {
        boolean z;
        C4193b c4193b;
        boolean z2;
        GestureDetector gestureDetector;
        RectF mo14952D;
        RunnableC4208e runnableC4208e;
        boolean z3 = false;
        if (!this.f15809J || !C4210l.m18152c((ImageView) view)) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action == 0) {
            ViewParent parent = view.getParent();
            if (parent != null) {
                parent.requestDisallowInterceptTouchEvent(true);
            }
            m18077A();
        } else if (action == 1 || action == 3) {
            if (mo14957M() < this.f15814h) {
                RectF mo14952D2 = mo14952D();
                if (mo14952D2 != null) {
                    runnableC4208e = new RunnableC4208e(mo14957M(), this.f15814h, mo14952D2.centerX(), mo14952D2.centerY());
                    view.post(runnableC4208e);
                    z = true;
                }
            } else if (mo14957M() > this.f15816j && (mo14952D = mo14952D()) != null) {
                runnableC4208e = new RunnableC4208e(mo14957M(), this.f15816j, mo14952D.centerX(), mo14952D.centerY());
                view.post(runnableC4208e);
                z = true;
            }
            c4193b = this.f15821o;
            if (c4193b == null) {
                boolean mo14937e = c4193b.mo14937e();
                boolean mo14936d = this.f15821o.mo14936d();
                boolean mo14938f = this.f15821o.mo14938f(motionEvent);
                boolean z4 = !mo14937e && !this.f15821o.mo14937e();
                boolean z5 = !mo14936d && !this.f15821o.mo14936d();
                if (z4 && z5) {
                    z3 = true;
                }
                this.f15818l = z3;
                z2 = mo14938f;
            } else {
                z2 = z;
            }
            gestureDetector = this.f15820n;
            if (gestureDetector == null && gestureDetector.onTouchEvent(motionEvent)) {
                return true;
            }
        }
        z = false;
        c4193b = this.f15821o;
        if (c4193b == null) {
        }
        gestureDetector = this.f15820n;
        return gestureDetector == null ? z2 : z2;
    }
}
