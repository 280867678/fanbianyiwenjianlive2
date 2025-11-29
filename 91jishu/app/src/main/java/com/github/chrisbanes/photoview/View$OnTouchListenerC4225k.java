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
public class View$OnTouchListenerC4225k implements View.OnTouchListener, View.OnLayoutChangeListener {

    /* renamed from: a */
    private static float f15810a = 3.0f;

    /* renamed from: b */
    private static float f15811b = 1.75f;

    /* renamed from: c */
    private static float f15812c = 1.0f;

    /* renamed from: d */
    private static int f15813d = 200;

    /* renamed from: e */
    private static int f15814e = 1;

    /* renamed from: A */
    private AbstractC4221g f15815A;

    /* renamed from: B */
    private AbstractC4222h f15816B;

    /* renamed from: C */
    private AbstractC4223i f15817C;

    /* renamed from: D */
    private RunnableC4231f f15818D;

    /* renamed from: I */
    private float f15821I;

    /* renamed from: m */
    private ImageView f15832m;

    /* renamed from: n */
    private GestureDetector f15833n;

    /* renamed from: o */
    private C4215b f15834o;

    /* renamed from: u */
    private AbstractC4218d f15840u;

    /* renamed from: v */
    private AbstractC4220f f15841v;

    /* renamed from: w */
    private AbstractC4219e f15842w;

    /* renamed from: x */
    private AbstractC4224j f15843x;

    /* renamed from: y */
    private View.OnClickListener f15844y;

    /* renamed from: z */
    private View.OnLongClickListener f15845z;

    /* renamed from: f */
    private Interpolator f15825f = new AccelerateDecelerateInterpolator();

    /* renamed from: g */
    private int f15826g = f15813d;

    /* renamed from: h */
    private float f15827h = f15812c;

    /* renamed from: i */
    private float f15828i = f15811b;

    /* renamed from: j */
    private float f15829j = f15810a;

    /* renamed from: k */
    private boolean f15830k = true;

    /* renamed from: l */
    private boolean f15831l = false;

    /* renamed from: p */
    private final Matrix f15835p = new Matrix();

    /* renamed from: q */
    private final Matrix f15836q = new Matrix();

    /* renamed from: r */
    private final Matrix f15837r = new Matrix();

    /* renamed from: s */
    private final RectF f15838s = new RectF();

    /* renamed from: t */
    private final float[] f15839t = new float[9];

    /* renamed from: G */
    private int f15819G = 2;

    /* renamed from: H */
    private int f15820H = 2;

    /* renamed from: J */
    private boolean f15822J = true;

    /* renamed from: K */
    private ImageView.ScaleType f15823K = ImageView.ScaleType.FIT_CENTER;

    /* renamed from: L */
    private AbstractC4217c f15824L = new C4226a();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.github.chrisbanes.photoview.k$a */
    /* loaded from: classes.dex */
    public class C4226a implements AbstractC4217c {
        C4226a() {
            View$OnTouchListenerC4225k.this = r1;
        }

        @Override // com.github.chrisbanes.photoview.AbstractC4217c
        /* renamed from: a */
        public void mo12310a(float f, float f2) {
            if (View$OnTouchListenerC4225k.this.f15834o.m12385e()) {
                return;
            }
            if (View$OnTouchListenerC4225k.this.f15817C != null) {
                View$OnTouchListenerC4225k.this.f15817C.m12379a(f, f2);
            }
            View$OnTouchListenerC4225k.this.f15837r.postTranslate(f, f2);
            View$OnTouchListenerC4225k.this.m12376B();
            ViewParent parent = View$OnTouchListenerC4225k.this.f15832m.getParent();
            if (!View$OnTouchListenerC4225k.this.f15830k || View$OnTouchListenerC4225k.this.f15834o.m12385e() || View$OnTouchListenerC4225k.this.f15831l) {
                if (parent == null) {
                    return;
                }
                parent.requestDisallowInterceptTouchEvent(true);
            } else if ((View$OnTouchListenerC4225k.this.f15819G != 2 && ((View$OnTouchListenerC4225k.this.f15819G != 0 || f < 1.0f) && ((View$OnTouchListenerC4225k.this.f15819G != 1 || f > -1.0f) && ((View$OnTouchListenerC4225k.this.f15820H != 0 || f2 < 1.0f) && (View$OnTouchListenerC4225k.this.f15820H != 1 || f2 > -1.0f))))) || parent == null) {
            } else {
                parent.requestDisallowInterceptTouchEvent(false);
            }
        }

        @Override // com.github.chrisbanes.photoview.AbstractC4217c
        /* renamed from: b */
        public void mo12309b(float f, float f2, float f3) {
            if (View$OnTouchListenerC4225k.this.m12365M() < View$OnTouchListenerC4225k.this.f15829j || f < 1.0f) {
                if (View$OnTouchListenerC4225k.this.f15815A != null) {
                    View$OnTouchListenerC4225k.this.f15815A.mo7942a(f, f2, f3);
                }
                View$OnTouchListenerC4225k.this.f15837r.postScale(f, f, f2, f3);
                View$OnTouchListenerC4225k.this.m12376B();
            }
        }

        @Override // com.github.chrisbanes.photoview.AbstractC4217c
        /* renamed from: c */
        public void mo12308c(float f, float f2, float f3, float f4) {
            View$OnTouchListenerC4225k view$OnTouchListenerC4225k = View$OnTouchListenerC4225k.this;
            view$OnTouchListenerC4225k.f15818D = new RunnableC4231f(view$OnTouchListenerC4225k.f15832m.getContext());
            RunnableC4231f runnableC4231f = View$OnTouchListenerC4225k.this.f15818D;
            View$OnTouchListenerC4225k view$OnTouchListenerC4225k2 = View$OnTouchListenerC4225k.this;
            int m12369I = view$OnTouchListenerC4225k2.m12369I(view$OnTouchListenerC4225k2.f15832m);
            View$OnTouchListenerC4225k view$OnTouchListenerC4225k3 = View$OnTouchListenerC4225k.this;
            runnableC4231f.m12305b(m12369I, view$OnTouchListenerC4225k3.m12370H(view$OnTouchListenerC4225k3.f15832m), (int) f3, (int) f4);
            View$OnTouchListenerC4225k.this.f15832m.post(View$OnTouchListenerC4225k.this.f15818D);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.github.chrisbanes.photoview.k$b */
    /* loaded from: classes.dex */
    public class C4227b extends GestureDetector.SimpleOnGestureListener {
        C4227b() {
            View$OnTouchListenerC4225k.this = r1;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
            if (View$OnTouchListenerC4225k.this.f15816B == null || View$OnTouchListenerC4225k.this.m12365M() > View$OnTouchListenerC4225k.f15812c || motionEvent.getPointerCount() > View$OnTouchListenerC4225k.f15814e || motionEvent2.getPointerCount() > View$OnTouchListenerC4225k.f15814e) {
                return false;
            }
            return View$OnTouchListenerC4225k.this.f15816B.onFling(motionEvent, motionEvent2, f, f2);
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public void onLongPress(MotionEvent motionEvent) {
            if (View$OnTouchListenerC4225k.this.f15845z != null) {
                View$OnTouchListenerC4225k.this.f15845z.onLongClick(View$OnTouchListenerC4225k.this.f15832m);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.github.chrisbanes.photoview.k$c */
    /* loaded from: classes.dex */
    public class GestureDetector$OnDoubleTapListenerC4228c implements GestureDetector.OnDoubleTapListener {
        GestureDetector$OnDoubleTapListenerC4228c() {
            View$OnTouchListenerC4225k.this = r1;
        }

        @Override // android.view.GestureDetector.OnDoubleTapListener
        public boolean onDoubleTap(MotionEvent motionEvent) {
            View$OnTouchListenerC4225k view$OnTouchListenerC4225k;
            float m12366L;
            try {
                float m12365M = View$OnTouchListenerC4225k.this.m12365M();
                float x = motionEvent.getX();
                float y = motionEvent.getY();
                if (m12365M < View$OnTouchListenerC4225k.this.m12367K()) {
                    view$OnTouchListenerC4225k = View$OnTouchListenerC4225k.this;
                    m12366L = view$OnTouchListenerC4225k.m12367K();
                } else if (m12365M < View$OnTouchListenerC4225k.this.m12367K() || m12365M >= View$OnTouchListenerC4225k.this.m12368J()) {
                    view$OnTouchListenerC4225k = View$OnTouchListenerC4225k.this;
                    m12366L = view$OnTouchListenerC4225k.m12366L();
                } else {
                    view$OnTouchListenerC4225k = View$OnTouchListenerC4225k.this;
                    m12366L = view$OnTouchListenerC4225k.m12368J();
                }
                view$OnTouchListenerC4225k.m12334i0(m12366L, x, y, true);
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
            if (View$OnTouchListenerC4225k.this.f15844y != null) {
                View$OnTouchListenerC4225k.this.f15844y.onClick(View$OnTouchListenerC4225k.this.f15832m);
            }
            RectF m12374D = View$OnTouchListenerC4225k.this.m12374D();
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            if (View$OnTouchListenerC4225k.this.f15843x != null) {
                View$OnTouchListenerC4225k.this.f15843x.m12378a(View$OnTouchListenerC4225k.this.f15832m, x, y);
            }
            if (m12374D != null) {
                if (!m12374D.contains(x, y)) {
                    if (View$OnTouchListenerC4225k.this.f15842w == null) {
                        return false;
                    }
                    View$OnTouchListenerC4225k.this.f15842w.m12381a(View$OnTouchListenerC4225k.this.f15832m);
                    return false;
                }
                float width = (x - m12374D.left) / m12374D.width();
                float height = (y - m12374D.top) / m12374D.height();
                if (View$OnTouchListenerC4225k.this.f15841v == null) {
                    return true;
                }
                View$OnTouchListenerC4225k.this.f15841v.m12380a(View$OnTouchListenerC4225k.this.f15832m, width, height);
                return true;
            }
            return false;
        }
    }

    /* renamed from: com.github.chrisbanes.photoview.k$d */
    /* loaded from: classes.dex */
    public static /* synthetic */ class C4229d {

        /* renamed from: a */
        static final /* synthetic */ int[] f15849a;

        static {
            int[] iArr = new int[ImageView.ScaleType.values().length];
            f15849a = iArr;
            try {
                iArr[ImageView.ScaleType.FIT_CENTER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f15849a[ImageView.ScaleType.FIT_START.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f15849a[ImageView.ScaleType.FIT_END.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f15849a[ImageView.ScaleType.FIT_XY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* renamed from: com.github.chrisbanes.photoview.k$e */
    /* loaded from: classes.dex */
    public class RunnableC4230e implements Runnable {

        /* renamed from: a */
        private final float f15850a;

        /* renamed from: b */
        private final float f15851b;

        /* renamed from: c */
        private final long f15852c = System.currentTimeMillis();

        /* renamed from: d */
        private final float f15853d;

        /* renamed from: e */
        private final float f15854e;

        public RunnableC4230e(float f, float f2, float f3, float f4) {
            View$OnTouchListenerC4225k.this = r1;
            this.f15850a = f3;
            this.f15851b = f4;
            this.f15853d = f;
            this.f15854e = f2;
        }

        /* renamed from: a */
        private float m12307a() {
            return View$OnTouchListenerC4225k.this.f15825f.getInterpolation(Math.min(1.0f, (((float) (System.currentTimeMillis() - this.f15852c)) * 1.0f) / View$OnTouchListenerC4225k.this.f15826g));
        }

        @Override // java.lang.Runnable
        public void run() {
            float m12307a = m12307a();
            float f = this.f15853d;
            View$OnTouchListenerC4225k.this.f15824L.mo12309b((f + ((this.f15854e - f) * m12307a)) / View$OnTouchListenerC4225k.this.m12365M(), this.f15850a, this.f15851b);
            if (m12307a < 1.0f) {
                C4214a.m12391a(View$OnTouchListenerC4225k.this.f15832m, this);
            }
        }
    }

    /* renamed from: com.github.chrisbanes.photoview.k$f */
    /* loaded from: classes.dex */
    public class RunnableC4231f implements Runnable {

        /* renamed from: a */
        private final OverScroller f15856a;

        /* renamed from: b */
        private int f15857b;

        /* renamed from: c */
        private int f15858c;

        public RunnableC4231f(Context context) {
            View$OnTouchListenerC4225k.this = r1;
            this.f15856a = new OverScroller(context);
        }

        /* renamed from: a */
        public void m12306a() {
            this.f15856a.forceFinished(true);
        }

        /* renamed from: b */
        public void m12305b(int i, int i2, int i3, int i4) {
            int i5;
            int i6;
            int i7;
            int i8;
            RectF m12374D = View$OnTouchListenerC4225k.this.m12374D();
            if (m12374D == null) {
                return;
            }
            int round = Math.round(-m12374D.left);
            float f = i;
            if (f < m12374D.width()) {
                i6 = Math.round(m12374D.width() - f);
                i5 = 0;
            } else {
                i5 = round;
                i6 = i5;
            }
            int round2 = Math.round(-m12374D.top);
            float f2 = i2;
            if (f2 < m12374D.height()) {
                i8 = Math.round(m12374D.height() - f2);
                i7 = 0;
            } else {
                i7 = round2;
                i8 = i7;
            }
            this.f15857b = round;
            this.f15858c = round2;
            if (round == i6 && round2 == i8) {
                return;
            }
            this.f15856a.fling(round, round2, i3, i4, i5, i6, i7, i8, 0, 0);
        }

        @Override // java.lang.Runnable
        public void run() {
            if (!this.f15856a.isFinished() && this.f15856a.computeScrollOffset()) {
                int currX = this.f15856a.getCurrX();
                int currY = this.f15856a.getCurrY();
                View$OnTouchListenerC4225k.this.f15837r.postTranslate(this.f15857b - currX, this.f15858c - currY);
                View$OnTouchListenerC4225k.this.m12376B();
                this.f15857b = currX;
                this.f15858c = currY;
                C4214a.m12391a(View$OnTouchListenerC4225k.this.f15832m, this);
            }
        }
    }

    public View$OnTouchListenerC4225k(ImageView imageView) {
        this.f15832m = imageView;
        imageView.setOnTouchListener(this);
        imageView.addOnLayoutChangeListener(this);
        if (imageView.isInEditMode()) {
            return;
        }
        this.f15821I = 0.0f;
        this.f15834o = new C4215b(imageView.getContext(), this.f15824L);
        GestureDetector gestureDetector = new GestureDetector(imageView.getContext(), new C4227b());
        this.f15833n = gestureDetector;
        gestureDetector.setOnDoubleTapListener(new GestureDetector$OnDoubleTapListenerC4228c());
    }

    /* renamed from: A */
    private void m12377A() {
        RunnableC4231f runnableC4231f = this.f15818D;
        if (runnableC4231f != null) {
            runnableC4231f.m12306a();
            this.f15818D = null;
        }
    }

    /* renamed from: B */
    public void m12376B() {
        if (m12375C()) {
            m12360R(m12372F());
        }
    }

    /* renamed from: C */
    private boolean m12375C() {
        float f;
        RectF m12373E = m12373E(m12372F());
        if (m12373E == null) {
            return false;
        }
        float height = m12373E.height();
        float width = m12373E.width();
        float m12370H = m12370H(this.f15832m);
        float f2 = 0.0f;
        if (height <= m12370H) {
            int i = C4229d.f15849a[this.f15823K.ordinal()];
            if (i != 2) {
                float f3 = m12370H - height;
                if (i != 3) {
                    f3 /= 2.0f;
                }
                f = f3 - m12373E.top;
            } else {
                f = -m12373E.top;
            }
            this.f15820H = 2;
        } else {
            float f4 = m12373E.top;
            if (f4 > 0.0f) {
                this.f15820H = 0;
                f = -f4;
            } else {
                float f5 = m12373E.bottom;
                if (f5 < m12370H) {
                    this.f15820H = 1;
                    f = m12370H - f5;
                } else {
                    this.f15820H = -1;
                    f = 0.0f;
                }
            }
        }
        float m12369I = m12369I(this.f15832m);
        if (width <= m12369I) {
            int i2 = C4229d.f15849a[this.f15823K.ordinal()];
            if (i2 != 2) {
                float f6 = m12369I - width;
                if (i2 != 3) {
                    f6 /= 2.0f;
                }
                f2 = f6 - m12373E.left;
            } else {
                f2 = -m12373E.left;
            }
            this.f15819G = 2;
        } else {
            float f7 = m12373E.left;
            if (f7 > 0.0f) {
                this.f15819G = 0;
                f2 = -f7;
            } else {
                float f8 = m12373E.right;
                if (f8 < m12369I) {
                    f2 = m12369I - f8;
                    this.f15819G = 1;
                } else {
                    this.f15819G = -1;
                }
            }
        }
        this.f15837r.postTranslate(f2, f);
        return true;
    }

    /* renamed from: E */
    private RectF m12373E(Matrix matrix) {
        Drawable drawable = this.f15832m.getDrawable();
        if (drawable != null) {
            this.f15838s.set(0.0f, 0.0f, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
            matrix.mapRect(this.f15838s);
            return this.f15838s;
        }
        return null;
    }

    /* renamed from: F */
    private Matrix m12372F() {
        this.f15836q.set(this.f15835p);
        this.f15836q.postConcat(this.f15837r);
        return this.f15836q;
    }

    /* renamed from: H */
    public int m12370H(ImageView imageView) {
        return (imageView.getHeight() - imageView.getPaddingTop()) - imageView.getPaddingBottom();
    }

    /* renamed from: I */
    public int m12369I(ImageView imageView) {
        return (imageView.getWidth() - imageView.getPaddingLeft()) - imageView.getPaddingRight();
    }

    /* renamed from: O */
    private float m12363O(Matrix matrix, int i) {
        matrix.getValues(this.f15839t);
        return this.f15839t[i];
    }

    /* renamed from: P */
    private void m12362P() {
        this.f15837r.reset();
        m12340f0(this.f15821I);
        m12360R(m12372F());
        m12375C();
    }

    /* renamed from: R */
    private void m12360R(Matrix matrix) {
        RectF m12373E;
        this.f15832m.setImageMatrix(matrix);
        if (this.f15840u == null || (m12373E = m12373E(matrix)) == null) {
            return;
        }
        this.f15840u.m12382a(m12373E);
    }

    /* renamed from: o0 */
    private void m12322o0(Drawable drawable) {
        Matrix matrix;
        Matrix.ScaleToFit scaleToFit;
        float min;
        if (drawable == null) {
            return;
        }
        float m12369I = m12369I(this.f15832m);
        float m12370H = m12370H(this.f15832m);
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        this.f15835p.reset();
        float f = intrinsicWidth;
        float f2 = m12369I / f;
        float f3 = intrinsicHeight;
        float f4 = m12370H / f3;
        ImageView.ScaleType scaleType = this.f15823K;
        if (scaleType == ImageView.ScaleType.CENTER) {
            this.f15835p.postTranslate((m12369I - f) / 2.0f, (m12370H - f3) / 2.0f);
        } else {
            if (scaleType == ImageView.ScaleType.CENTER_CROP) {
                min = Math.max(f2, f4);
            } else if (scaleType == ImageView.ScaleType.CENTER_INSIDE) {
                min = Math.min(1.0f, Math.min(f2, f4));
            } else {
                RectF rectF = new RectF(0.0f, 0.0f, f, f3);
                RectF rectF2 = new RectF(0.0f, 0.0f, m12369I, m12370H);
                if (((int) this.f15821I) % 180 != 0) {
                    rectF = new RectF(0.0f, 0.0f, f3, f);
                }
                int i = C4229d.f15849a[this.f15823K.ordinal()];
                if (i == 1) {
                    matrix = this.f15835p;
                    scaleToFit = Matrix.ScaleToFit.CENTER;
                } else if (i == 2) {
                    matrix = this.f15835p;
                    scaleToFit = Matrix.ScaleToFit.START;
                } else if (i == 3) {
                    matrix = this.f15835p;
                    scaleToFit = Matrix.ScaleToFit.END;
                } else if (i == 4) {
                    matrix = this.f15835p;
                    scaleToFit = Matrix.ScaleToFit.FILL;
                }
                matrix.setRectToRect(rectF, rectF2, scaleToFit);
            }
            this.f15835p.postScale(min, min);
            this.f15835p.postTranslate((m12369I - (f * min)) / 2.0f, (m12370H - (f3 * min)) / 2.0f);
        }
        m12362P();
    }

    /* renamed from: D */
    public RectF m12374D() {
        m12375C();
        return m12373E(m12372F());
    }

    /* renamed from: G */
    public Matrix m12371G() {
        return this.f15836q;
    }

    /* renamed from: J */
    public float m12368J() {
        return this.f15829j;
    }

    /* renamed from: K */
    public float m12367K() {
        return this.f15828i;
    }

    /* renamed from: L */
    public float m12366L() {
        return this.f15827h;
    }

    /* renamed from: M */
    public float m12365M() {
        return (float) Math.sqrt(((float) Math.pow(m12363O(this.f15837r, 0), 2.0d)) + ((float) Math.pow(m12363O(this.f15837r, 3), 2.0d)));
    }

    /* renamed from: N */
    public ImageView.ScaleType m12364N() {
        return this.f15823K;
    }

    /* renamed from: Q */
    public void m12361Q(boolean z) {
        this.f15830k = z;
    }

    /* renamed from: S */
    public void m12359S(float f) {
        C4232l.m12304a(this.f15827h, this.f15828i, f);
        this.f15829j = f;
    }

    /* renamed from: T */
    public void m12358T(float f) {
        C4232l.m12304a(this.f15827h, f, this.f15829j);
        this.f15828i = f;
    }

    /* renamed from: U */
    public void m12357U(float f) {
        C4232l.m12304a(f, this.f15828i, this.f15829j);
        this.f15827h = f;
    }

    /* renamed from: V */
    public void m12356V(View.OnClickListener onClickListener) {
        this.f15844y = onClickListener;
    }

    /* renamed from: W */
    public void m12355W(GestureDetector.OnDoubleTapListener onDoubleTapListener) {
        this.f15833n.setOnDoubleTapListener(onDoubleTapListener);
    }

    /* renamed from: X */
    public void m12354X(View.OnLongClickListener onLongClickListener) {
        this.f15845z = onLongClickListener;
    }

    /* renamed from: Y */
    public void m12353Y(AbstractC4218d abstractC4218d) {
        this.f15840u = abstractC4218d;
    }

    /* renamed from: Z */
    public void m12352Z(AbstractC4219e abstractC4219e) {
        this.f15842w = abstractC4219e;
    }

    /* renamed from: a0 */
    public void m12350a0(AbstractC4220f abstractC4220f) {
        this.f15841v = abstractC4220f;
    }

    /* renamed from: b0 */
    public void m12348b0(AbstractC4221g abstractC4221g) {
        this.f15815A = abstractC4221g;
    }

    /* renamed from: c0 */
    public void m12346c0(AbstractC4222h abstractC4222h) {
        this.f15816B = abstractC4222h;
    }

    /* renamed from: d0 */
    public void m12344d0(AbstractC4223i abstractC4223i) {
        this.f15817C = abstractC4223i;
    }

    /* renamed from: e0 */
    public void m12342e0(AbstractC4224j abstractC4224j) {
        this.f15843x = abstractC4224j;
    }

    /* renamed from: f0 */
    public void m12340f0(float f) {
        this.f15837r.postRotate(f % 360.0f);
        m12376B();
    }

    /* renamed from: g0 */
    public void m12338g0(float f) {
        this.f15837r.setRotate(f % 360.0f);
        m12376B();
    }

    /* renamed from: h0 */
    public void m12336h0(float f) {
        m12332j0(f, false);
    }

    /* renamed from: i0 */
    public void m12334i0(float f, float f2, float f3, boolean z) {
        if (f < this.f15827h || f > this.f15829j) {
            throw new IllegalArgumentException("Scale must be within the range of minScale and maxScale");
        }
        if (z) {
            this.f15832m.post(new RunnableC4230e(m12365M(), f, f2, f3));
            return;
        }
        this.f15837r.setScale(f, f, f2, f3);
        m12376B();
    }

    /* renamed from: j0 */
    public void m12332j0(float f, boolean z) {
        m12334i0(f, this.f15832m.getRight() / 2, this.f15832m.getBottom() / 2, z);
    }

    /* renamed from: k0 */
    public void m12330k0(ImageView.ScaleType scaleType) {
        if (!C4232l.m12301d(scaleType) || scaleType == this.f15823K) {
            return;
        }
        this.f15823K = scaleType;
        m12324n0();
    }

    /* renamed from: l0 */
    public void m12328l0(int i) {
        this.f15826g = i;
    }

    /* renamed from: m0 */
    public void m12326m0(boolean z) {
        this.f15822J = z;
        m12324n0();
    }

    /* renamed from: n0 */
    public void m12324n0() {
        if (this.f15822J) {
            m12322o0(this.f15832m.getDrawable());
        } else {
            m12362P();
        }
    }

    @Override // android.view.View.OnLayoutChangeListener
    public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        if (i == i5 && i2 == i6 && i3 == i7 && i4 == i8) {
            return;
        }
        m12322o0(this.f15832m.getDrawable());
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00af  */
    @Override // android.view.View.OnTouchListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onTouch(View view, MotionEvent motionEvent) {
        boolean z;
        C4215b c4215b;
        boolean z2;
        GestureDetector gestureDetector;
        RectF m12374D;
        RunnableC4230e runnableC4230e;
        boolean z3 = false;
        if (!this.f15822J || !C4232l.m12302c((ImageView) view)) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action == 0) {
            ViewParent parent = view.getParent();
            if (parent != null) {
                parent.requestDisallowInterceptTouchEvent(true);
            }
            m12377A();
        } else if (action == 1 || action == 3) {
            if (m12365M() < this.f15827h) {
                RectF m12374D2 = m12374D();
                if (m12374D2 != null) {
                    runnableC4230e = new RunnableC4230e(m12365M(), this.f15827h, m12374D2.centerX(), m12374D2.centerY());
                    view.post(runnableC4230e);
                    z = true;
                }
            } else if (m12365M() > this.f15829j && (m12374D = m12374D()) != null) {
                runnableC4230e = new RunnableC4230e(m12365M(), this.f15829j, m12374D.centerX(), m12374D.centerY());
                view.post(runnableC4230e);
                z = true;
            }
            c4215b = this.f15834o;
            if (c4215b == null) {
                boolean m12385e = c4215b.m12385e();
                boolean m12386d = this.f15834o.m12386d();
                boolean m12384f = this.f15834o.m12384f(motionEvent);
                boolean z4 = !m12385e && !this.f15834o.m12385e();
                boolean z5 = !m12386d && !this.f15834o.m12386d();
                if (z4 && z5) {
                    z3 = true;
                }
                this.f15831l = z3;
                z2 = m12384f;
            } else {
                z2 = z;
            }
            gestureDetector = this.f15833n;
            if (gestureDetector == null && gestureDetector.onTouchEvent(motionEvent)) {
                return true;
            }
        }
        z = false;
        c4215b = this.f15834o;
        if (c4215b == null) {
        }
        gestureDetector = this.f15833n;
        return gestureDetector == null ? z2 : z2;
    }
}
