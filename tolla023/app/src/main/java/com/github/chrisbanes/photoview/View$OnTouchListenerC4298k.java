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
public class View$OnTouchListenerC4298k implements View.OnTouchListener, View.OnLayoutChangeListener {

    /* renamed from: a */
    private static float f15983a = 3.0f;

    /* renamed from: b */
    private static float f15984b = 1.75f;

    /* renamed from: c */
    private static float f15985c = 1.0f;

    /* renamed from: d */
    private static int f15986d = 200;

    /* renamed from: e */
    private static int f15987e = 1;

    /* renamed from: A */
    private AbstractC4294g f15988A;

    /* renamed from: B */
    private AbstractC4295h f15989B;

    /* renamed from: C */
    private AbstractC4296i f15990C;

    /* renamed from: D */
    private RunnableC4304f f15991D;

    /* renamed from: I */
    private float f15994I;

    /* renamed from: m */
    private ImageView f16005m;

    /* renamed from: n */
    private GestureDetector f16006n;

    /* renamed from: o */
    private C4288b f16007o;

    /* renamed from: u */
    private AbstractC4291d f16013u;

    /* renamed from: v */
    private AbstractC4293f f16014v;

    /* renamed from: w */
    private AbstractC4292e f16015w;

    /* renamed from: x */
    private AbstractC4297j f16016x;

    /* renamed from: y */
    private View.OnClickListener f16017y;

    /* renamed from: z */
    private View.OnLongClickListener f16018z;

    /* renamed from: f */
    private Interpolator f15998f = new AccelerateDecelerateInterpolator();

    /* renamed from: g */
    private int f15999g = f15986d;

    /* renamed from: h */
    private float f16000h = f15985c;

    /* renamed from: i */
    private float f16001i = f15984b;

    /* renamed from: j */
    private float f16002j = f15983a;

    /* renamed from: k */
    private boolean f16003k = true;

    /* renamed from: l */
    private boolean f16004l = false;

    /* renamed from: p */
    private final Matrix f16008p = new Matrix();

    /* renamed from: q */
    private final Matrix f16009q = new Matrix();

    /* renamed from: r */
    private final Matrix f16010r = new Matrix();

    /* renamed from: s */
    private final RectF f16011s = new RectF();

    /* renamed from: t */
    private final float[] f16012t = new float[9];

    /* renamed from: G */
    private int f15992G = 2;

    /* renamed from: H */
    private int f15993H = 2;

    /* renamed from: J */
    private boolean f15995J = true;

    /* renamed from: K */
    private ImageView.ScaleType f15996K = ImageView.ScaleType.FIT_CENTER;

    /* renamed from: L */
    private AbstractC4290c f15997L = new C4299a();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.github.chrisbanes.photoview.k$a */
    /* loaded from: classes.dex */
    public class C4299a implements AbstractC4290c {
        C4299a() {
            View$OnTouchListenerC4298k.this = r1;
        }

        @Override // com.github.chrisbanes.photoview.AbstractC4290c
        /* renamed from: a */
        public void mo13220a(float f, float f2) {
            if (View$OnTouchListenerC4298k.this.f16007o.m13295e()) {
                return;
            }
            if (View$OnTouchListenerC4298k.this.f15990C != null) {
                View$OnTouchListenerC4298k.this.f15990C.m13289a(f, f2);
            }
            View$OnTouchListenerC4298k.this.f16010r.postTranslate(f, f2);
            View$OnTouchListenerC4298k.this.m13286B();
            ViewParent parent = View$OnTouchListenerC4298k.this.f16005m.getParent();
            if (!View$OnTouchListenerC4298k.this.f16003k || View$OnTouchListenerC4298k.this.f16007o.m13295e() || View$OnTouchListenerC4298k.this.f16004l) {
                if (parent == null) {
                    return;
                }
                parent.requestDisallowInterceptTouchEvent(true);
            } else if ((View$OnTouchListenerC4298k.this.f15992G != 2 && ((View$OnTouchListenerC4298k.this.f15992G != 0 || f < 1.0f) && ((View$OnTouchListenerC4298k.this.f15992G != 1 || f > -1.0f) && ((View$OnTouchListenerC4298k.this.f15993H != 0 || f2 < 1.0f) && (View$OnTouchListenerC4298k.this.f15993H != 1 || f2 > -1.0f))))) || parent == null) {
            } else {
                parent.requestDisallowInterceptTouchEvent(false);
            }
        }

        @Override // com.github.chrisbanes.photoview.AbstractC4290c
        /* renamed from: b */
        public void mo13219b(float f, float f2, float f3) {
            if (View$OnTouchListenerC4298k.this.m13275M() < View$OnTouchListenerC4298k.this.f16002j || f < 1.0f) {
                if (View$OnTouchListenerC4298k.this.f15988A != null) {
                    View$OnTouchListenerC4298k.this.f15988A.mo8852a(f, f2, f3);
                }
                View$OnTouchListenerC4298k.this.f16010r.postScale(f, f, f2, f3);
                View$OnTouchListenerC4298k.this.m13286B();
            }
        }

        @Override // com.github.chrisbanes.photoview.AbstractC4290c
        /* renamed from: c */
        public void mo13218c(float f, float f2, float f3, float f4) {
            View$OnTouchListenerC4298k view$OnTouchListenerC4298k = View$OnTouchListenerC4298k.this;
            view$OnTouchListenerC4298k.f15991D = new RunnableC4304f(view$OnTouchListenerC4298k.f16005m.getContext());
            RunnableC4304f runnableC4304f = View$OnTouchListenerC4298k.this.f15991D;
            View$OnTouchListenerC4298k view$OnTouchListenerC4298k2 = View$OnTouchListenerC4298k.this;
            int m13279I = view$OnTouchListenerC4298k2.m13279I(view$OnTouchListenerC4298k2.f16005m);
            View$OnTouchListenerC4298k view$OnTouchListenerC4298k3 = View$OnTouchListenerC4298k.this;
            runnableC4304f.m13215b(m13279I, view$OnTouchListenerC4298k3.m13280H(view$OnTouchListenerC4298k3.f16005m), (int) f3, (int) f4);
            View$OnTouchListenerC4298k.this.f16005m.post(View$OnTouchListenerC4298k.this.f15991D);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.github.chrisbanes.photoview.k$b */
    /* loaded from: classes.dex */
    public class C4300b extends GestureDetector.SimpleOnGestureListener {
        C4300b() {
            View$OnTouchListenerC4298k.this = r1;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
            if (View$OnTouchListenerC4298k.this.f15989B == null || View$OnTouchListenerC4298k.this.m13275M() > View$OnTouchListenerC4298k.f15985c || motionEvent.getPointerCount() > View$OnTouchListenerC4298k.f15987e || motionEvent2.getPointerCount() > View$OnTouchListenerC4298k.f15987e) {
                return false;
            }
            return View$OnTouchListenerC4298k.this.f15989B.onFling(motionEvent, motionEvent2, f, f2);
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public void onLongPress(MotionEvent motionEvent) {
            if (View$OnTouchListenerC4298k.this.f16018z != null) {
                View$OnTouchListenerC4298k.this.f16018z.onLongClick(View$OnTouchListenerC4298k.this.f16005m);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.github.chrisbanes.photoview.k$c */
    /* loaded from: classes.dex */
    public class GestureDetector$OnDoubleTapListenerC4301c implements GestureDetector.OnDoubleTapListener {
        GestureDetector$OnDoubleTapListenerC4301c() {
            View$OnTouchListenerC4298k.this = r1;
        }

        @Override // android.view.GestureDetector.OnDoubleTapListener
        public boolean onDoubleTap(MotionEvent motionEvent) {
            View$OnTouchListenerC4298k view$OnTouchListenerC4298k;
            float m13276L;
            try {
                float m13275M = View$OnTouchListenerC4298k.this.m13275M();
                float x = motionEvent.getX();
                float y = motionEvent.getY();
                if (m13275M < View$OnTouchListenerC4298k.this.m13277K()) {
                    view$OnTouchListenerC4298k = View$OnTouchListenerC4298k.this;
                    m13276L = view$OnTouchListenerC4298k.m13277K();
                } else if (m13275M < View$OnTouchListenerC4298k.this.m13277K() || m13275M >= View$OnTouchListenerC4298k.this.m13278J()) {
                    view$OnTouchListenerC4298k = View$OnTouchListenerC4298k.this;
                    m13276L = view$OnTouchListenerC4298k.m13276L();
                } else {
                    view$OnTouchListenerC4298k = View$OnTouchListenerC4298k.this;
                    m13276L = view$OnTouchListenerC4298k.m13278J();
                }
                view$OnTouchListenerC4298k.m13244i0(m13276L, x, y, true);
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
            if (View$OnTouchListenerC4298k.this.f16017y != null) {
                View$OnTouchListenerC4298k.this.f16017y.onClick(View$OnTouchListenerC4298k.this.f16005m);
            }
            RectF m13284D = View$OnTouchListenerC4298k.this.m13284D();
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            if (View$OnTouchListenerC4298k.this.f16016x != null) {
                View$OnTouchListenerC4298k.this.f16016x.m13288a(View$OnTouchListenerC4298k.this.f16005m, x, y);
            }
            if (m13284D != null) {
                if (!m13284D.contains(x, y)) {
                    if (View$OnTouchListenerC4298k.this.f16015w == null) {
                        return false;
                    }
                    View$OnTouchListenerC4298k.this.f16015w.m13291a(View$OnTouchListenerC4298k.this.f16005m);
                    return false;
                }
                float width = (x - m13284D.left) / m13284D.width();
                float height = (y - m13284D.top) / m13284D.height();
                if (View$OnTouchListenerC4298k.this.f16014v == null) {
                    return true;
                }
                View$OnTouchListenerC4298k.this.f16014v.m13290a(View$OnTouchListenerC4298k.this.f16005m, width, height);
                return true;
            }
            return false;
        }
    }

    /* renamed from: com.github.chrisbanes.photoview.k$d */
    /* loaded from: classes.dex */
    public static /* synthetic */ class C4302d {

        /* renamed from: a */
        static final /* synthetic */ int[] f16022a;

        static {
            int[] iArr = new int[ImageView.ScaleType.values().length];
            f16022a = iArr;
            try {
                iArr[ImageView.ScaleType.FIT_CENTER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f16022a[ImageView.ScaleType.FIT_START.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f16022a[ImageView.ScaleType.FIT_END.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f16022a[ImageView.ScaleType.FIT_XY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* renamed from: com.github.chrisbanes.photoview.k$e */
    /* loaded from: classes.dex */
    public class RunnableC4303e implements Runnable {

        /* renamed from: a */
        private final float f16023a;

        /* renamed from: b */
        private final float f16024b;

        /* renamed from: c */
        private final long f16025c = System.currentTimeMillis();

        /* renamed from: d */
        private final float f16026d;

        /* renamed from: e */
        private final float f16027e;

        public RunnableC4303e(float f, float f2, float f3, float f4) {
            View$OnTouchListenerC4298k.this = r1;
            this.f16023a = f3;
            this.f16024b = f4;
            this.f16026d = f;
            this.f16027e = f2;
        }

        /* renamed from: a */
        private float m13217a() {
            return View$OnTouchListenerC4298k.this.f15998f.getInterpolation(Math.min(1.0f, (((float) (System.currentTimeMillis() - this.f16025c)) * 1.0f) / View$OnTouchListenerC4298k.this.f15999g));
        }

        @Override // java.lang.Runnable
        public void run() {
            float m13217a = m13217a();
            float f = this.f16026d;
            View$OnTouchListenerC4298k.this.f15997L.mo13219b((f + ((this.f16027e - f) * m13217a)) / View$OnTouchListenerC4298k.this.m13275M(), this.f16023a, this.f16024b);
            if (m13217a < 1.0f) {
                C4287a.m13301a(View$OnTouchListenerC4298k.this.f16005m, this);
            }
        }
    }

    /* renamed from: com.github.chrisbanes.photoview.k$f */
    /* loaded from: classes.dex */
    public class RunnableC4304f implements Runnable {

        /* renamed from: a */
        private final OverScroller f16029a;

        /* renamed from: b */
        private int f16030b;

        /* renamed from: c */
        private int f16031c;

        public RunnableC4304f(Context context) {
            View$OnTouchListenerC4298k.this = r1;
            this.f16029a = new OverScroller(context);
        }

        /* renamed from: a */
        public void m13216a() {
            this.f16029a.forceFinished(true);
        }

        /* renamed from: b */
        public void m13215b(int i, int i2, int i3, int i4) {
            int i5;
            int i6;
            int i7;
            int i8;
            RectF m13284D = View$OnTouchListenerC4298k.this.m13284D();
            if (m13284D == null) {
                return;
            }
            int round = Math.round(-m13284D.left);
            float f = i;
            if (f < m13284D.width()) {
                i6 = Math.round(m13284D.width() - f);
                i5 = 0;
            } else {
                i5 = round;
                i6 = i5;
            }
            int round2 = Math.round(-m13284D.top);
            float f2 = i2;
            if (f2 < m13284D.height()) {
                i8 = Math.round(m13284D.height() - f2);
                i7 = 0;
            } else {
                i7 = round2;
                i8 = i7;
            }
            this.f16030b = round;
            this.f16031c = round2;
            if (round == i6 && round2 == i8) {
                return;
            }
            this.f16029a.fling(round, round2, i3, i4, i5, i6, i7, i8, 0, 0);
        }

        @Override // java.lang.Runnable
        public void run() {
            if (!this.f16029a.isFinished() && this.f16029a.computeScrollOffset()) {
                int currX = this.f16029a.getCurrX();
                int currY = this.f16029a.getCurrY();
                View$OnTouchListenerC4298k.this.f16010r.postTranslate(this.f16030b - currX, this.f16031c - currY);
                View$OnTouchListenerC4298k.this.m13286B();
                this.f16030b = currX;
                this.f16031c = currY;
                C4287a.m13301a(View$OnTouchListenerC4298k.this.f16005m, this);
            }
        }
    }

    public View$OnTouchListenerC4298k(ImageView imageView) {
        this.f16005m = imageView;
        imageView.setOnTouchListener(this);
        imageView.addOnLayoutChangeListener(this);
        if (imageView.isInEditMode()) {
            return;
        }
        this.f15994I = 0.0f;
        this.f16007o = new C4288b(imageView.getContext(), this.f15997L);
        GestureDetector gestureDetector = new GestureDetector(imageView.getContext(), new C4300b());
        this.f16006n = gestureDetector;
        gestureDetector.setOnDoubleTapListener(new GestureDetector$OnDoubleTapListenerC4301c());
    }

    /* renamed from: A */
    private void m13287A() {
        RunnableC4304f runnableC4304f = this.f15991D;
        if (runnableC4304f != null) {
            runnableC4304f.m13216a();
            this.f15991D = null;
        }
    }

    /* renamed from: B */
    public void m13286B() {
        if (m13285C()) {
            m13270R(m13282F());
        }
    }

    /* renamed from: C */
    private boolean m13285C() {
        float f;
        RectF m13283E = m13283E(m13282F());
        if (m13283E == null) {
            return false;
        }
        float height = m13283E.height();
        float width = m13283E.width();
        float m13280H = m13280H(this.f16005m);
        float f2 = 0.0f;
        if (height <= m13280H) {
            int i = C4302d.f16022a[this.f15996K.ordinal()];
            if (i != 2) {
                float f3 = m13280H - height;
                if (i != 3) {
                    f3 /= 2.0f;
                }
                f = f3 - m13283E.top;
            } else {
                f = -m13283E.top;
            }
            this.f15993H = 2;
        } else {
            float f4 = m13283E.top;
            if (f4 > 0.0f) {
                this.f15993H = 0;
                f = -f4;
            } else {
                float f5 = m13283E.bottom;
                if (f5 < m13280H) {
                    this.f15993H = 1;
                    f = m13280H - f5;
                } else {
                    this.f15993H = -1;
                    f = 0.0f;
                }
            }
        }
        float m13279I = m13279I(this.f16005m);
        if (width <= m13279I) {
            int i2 = C4302d.f16022a[this.f15996K.ordinal()];
            if (i2 != 2) {
                float f6 = m13279I - width;
                if (i2 != 3) {
                    f6 /= 2.0f;
                }
                f2 = f6 - m13283E.left;
            } else {
                f2 = -m13283E.left;
            }
            this.f15992G = 2;
        } else {
            float f7 = m13283E.left;
            if (f7 > 0.0f) {
                this.f15992G = 0;
                f2 = -f7;
            } else {
                float f8 = m13283E.right;
                if (f8 < m13279I) {
                    f2 = m13279I - f8;
                    this.f15992G = 1;
                } else {
                    this.f15992G = -1;
                }
            }
        }
        this.f16010r.postTranslate(f2, f);
        return true;
    }

    /* renamed from: E */
    private RectF m13283E(Matrix matrix) {
        Drawable drawable = this.f16005m.getDrawable();
        if (drawable != null) {
            this.f16011s.set(0.0f, 0.0f, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
            matrix.mapRect(this.f16011s);
            return this.f16011s;
        }
        return null;
    }

    /* renamed from: F */
    private Matrix m13282F() {
        this.f16009q.set(this.f16008p);
        this.f16009q.postConcat(this.f16010r);
        return this.f16009q;
    }

    /* renamed from: H */
    public int m13280H(ImageView imageView) {
        return (imageView.getHeight() - imageView.getPaddingTop()) - imageView.getPaddingBottom();
    }

    /* renamed from: I */
    public int m13279I(ImageView imageView) {
        return (imageView.getWidth() - imageView.getPaddingLeft()) - imageView.getPaddingRight();
    }

    /* renamed from: O */
    private float m13273O(Matrix matrix, int i) {
        matrix.getValues(this.f16012t);
        return this.f16012t[i];
    }

    /* renamed from: P */
    private void m13272P() {
        this.f16010r.reset();
        m13250f0(this.f15994I);
        m13270R(m13282F());
        m13285C();
    }

    /* renamed from: R */
    private void m13270R(Matrix matrix) {
        RectF m13283E;
        this.f16005m.setImageMatrix(matrix);
        if (this.f16013u == null || (m13283E = m13283E(matrix)) == null) {
            return;
        }
        this.f16013u.m13292a(m13283E);
    }

    /* renamed from: o0 */
    private void m13232o0(Drawable drawable) {
        Matrix matrix;
        Matrix.ScaleToFit scaleToFit;
        float min;
        if (drawable == null) {
            return;
        }
        float m13279I = m13279I(this.f16005m);
        float m13280H = m13280H(this.f16005m);
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        this.f16008p.reset();
        float f = intrinsicWidth;
        float f2 = m13279I / f;
        float f3 = intrinsicHeight;
        float f4 = m13280H / f3;
        ImageView.ScaleType scaleType = this.f15996K;
        if (scaleType == ImageView.ScaleType.CENTER) {
            this.f16008p.postTranslate((m13279I - f) / 2.0f, (m13280H - f3) / 2.0f);
        } else {
            if (scaleType == ImageView.ScaleType.CENTER_CROP) {
                min = Math.max(f2, f4);
            } else if (scaleType == ImageView.ScaleType.CENTER_INSIDE) {
                min = Math.min(1.0f, Math.min(f2, f4));
            } else {
                RectF rectF = new RectF(0.0f, 0.0f, f, f3);
                RectF rectF2 = new RectF(0.0f, 0.0f, m13279I, m13280H);
                if (((int) this.f15994I) % 180 != 0) {
                    rectF = new RectF(0.0f, 0.0f, f3, f);
                }
                int i = C4302d.f16022a[this.f15996K.ordinal()];
                if (i == 1) {
                    matrix = this.f16008p;
                    scaleToFit = Matrix.ScaleToFit.CENTER;
                } else if (i == 2) {
                    matrix = this.f16008p;
                    scaleToFit = Matrix.ScaleToFit.START;
                } else if (i == 3) {
                    matrix = this.f16008p;
                    scaleToFit = Matrix.ScaleToFit.END;
                } else if (i == 4) {
                    matrix = this.f16008p;
                    scaleToFit = Matrix.ScaleToFit.FILL;
                }
                matrix.setRectToRect(rectF, rectF2, scaleToFit);
            }
            this.f16008p.postScale(min, min);
            this.f16008p.postTranslate((m13279I - (f * min)) / 2.0f, (m13280H - (f3 * min)) / 2.0f);
        }
        m13272P();
    }

    /* renamed from: D */
    public RectF m13284D() {
        m13285C();
        return m13283E(m13282F());
    }

    /* renamed from: G */
    public Matrix m13281G() {
        return this.f16009q;
    }

    /* renamed from: J */
    public float m13278J() {
        return this.f16002j;
    }

    /* renamed from: K */
    public float m13277K() {
        return this.f16001i;
    }

    /* renamed from: L */
    public float m13276L() {
        return this.f16000h;
    }

    /* renamed from: M */
    public float m13275M() {
        return (float) Math.sqrt(((float) Math.pow(m13273O(this.f16010r, 0), 2.0d)) + ((float) Math.pow(m13273O(this.f16010r, 3), 2.0d)));
    }

    /* renamed from: N */
    public ImageView.ScaleType m13274N() {
        return this.f15996K;
    }

    /* renamed from: Q */
    public void m13271Q(boolean z) {
        this.f16003k = z;
    }

    /* renamed from: S */
    public void m13269S(float f) {
        C4305l.m13214a(this.f16000h, this.f16001i, f);
        this.f16002j = f;
    }

    /* renamed from: T */
    public void m13268T(float f) {
        C4305l.m13214a(this.f16000h, f, this.f16002j);
        this.f16001i = f;
    }

    /* renamed from: U */
    public void m13267U(float f) {
        C4305l.m13214a(f, this.f16001i, this.f16002j);
        this.f16000h = f;
    }

    /* renamed from: V */
    public void m13266V(View.OnClickListener onClickListener) {
        this.f16017y = onClickListener;
    }

    /* renamed from: W */
    public void m13265W(GestureDetector.OnDoubleTapListener onDoubleTapListener) {
        this.f16006n.setOnDoubleTapListener(onDoubleTapListener);
    }

    /* renamed from: X */
    public void m13264X(View.OnLongClickListener onLongClickListener) {
        this.f16018z = onLongClickListener;
    }

    /* renamed from: Y */
    public void m13263Y(AbstractC4291d abstractC4291d) {
        this.f16013u = abstractC4291d;
    }

    /* renamed from: Z */
    public void m13262Z(AbstractC4292e abstractC4292e) {
        this.f16015w = abstractC4292e;
    }

    /* renamed from: a0 */
    public void m13260a0(AbstractC4293f abstractC4293f) {
        this.f16014v = abstractC4293f;
    }

    /* renamed from: b0 */
    public void m13258b0(AbstractC4294g abstractC4294g) {
        this.f15988A = abstractC4294g;
    }

    /* renamed from: c0 */
    public void m13256c0(AbstractC4295h abstractC4295h) {
        this.f15989B = abstractC4295h;
    }

    /* renamed from: d0 */
    public void m13254d0(AbstractC4296i abstractC4296i) {
        this.f15990C = abstractC4296i;
    }

    /* renamed from: e0 */
    public void m13252e0(AbstractC4297j abstractC4297j) {
        this.f16016x = abstractC4297j;
    }

    /* renamed from: f0 */
    public void m13250f0(float f) {
        this.f16010r.postRotate(f % 360.0f);
        m13286B();
    }

    /* renamed from: g0 */
    public void m13248g0(float f) {
        this.f16010r.setRotate(f % 360.0f);
        m13286B();
    }

    /* renamed from: h0 */
    public void m13246h0(float f) {
        m13242j0(f, false);
    }

    /* renamed from: i0 */
    public void m13244i0(float f, float f2, float f3, boolean z) {
        if (f < this.f16000h || f > this.f16002j) {
            throw new IllegalArgumentException("Scale must be within the range of minScale and maxScale");
        }
        if (z) {
            this.f16005m.post(new RunnableC4303e(m13275M(), f, f2, f3));
            return;
        }
        this.f16010r.setScale(f, f, f2, f3);
        m13286B();
    }

    /* renamed from: j0 */
    public void m13242j0(float f, boolean z) {
        m13244i0(f, this.f16005m.getRight() / 2, this.f16005m.getBottom() / 2, z);
    }

    /* renamed from: k0 */
    public void m13240k0(ImageView.ScaleType scaleType) {
        if (!C4305l.m13211d(scaleType) || scaleType == this.f15996K) {
            return;
        }
        this.f15996K = scaleType;
        m13234n0();
    }

    /* renamed from: l0 */
    public void m13238l0(int i) {
        this.f15999g = i;
    }

    /* renamed from: m0 */
    public void m13236m0(boolean z) {
        this.f15995J = z;
        m13234n0();
    }

    /* renamed from: n0 */
    public void m13234n0() {
        if (this.f15995J) {
            m13232o0(this.f16005m.getDrawable());
        } else {
            m13272P();
        }
    }

    @Override // android.view.View.OnLayoutChangeListener
    public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        if (i == i5 && i2 == i6 && i3 == i7 && i4 == i8) {
            return;
        }
        m13232o0(this.f16005m.getDrawable());
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00af  */
    @Override // android.view.View.OnTouchListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onTouch(View view, MotionEvent motionEvent) {
        boolean z;
        C4288b c4288b;
        boolean z2;
        GestureDetector gestureDetector;
        RectF m13284D;
        RunnableC4303e runnableC4303e;
        boolean z3 = false;
        if (!this.f15995J || !C4305l.m13212c((ImageView) view)) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action == 0) {
            ViewParent parent = view.getParent();
            if (parent != null) {
                parent.requestDisallowInterceptTouchEvent(true);
            }
            m13287A();
        } else if (action == 1 || action == 3) {
            if (m13275M() < this.f16000h) {
                RectF m13284D2 = m13284D();
                if (m13284D2 != null) {
                    runnableC4303e = new RunnableC4303e(m13275M(), this.f16000h, m13284D2.centerX(), m13284D2.centerY());
                    view.post(runnableC4303e);
                    z = true;
                }
            } else if (m13275M() > this.f16002j && (m13284D = m13284D()) != null) {
                runnableC4303e = new RunnableC4303e(m13275M(), this.f16002j, m13284D.centerX(), m13284D.centerY());
                view.post(runnableC4303e);
                z = true;
            }
            c4288b = this.f16007o;
            if (c4288b == null) {
                boolean m13295e = c4288b.m13295e();
                boolean m13296d = this.f16007o.m13296d();
                boolean m13294f = this.f16007o.m13294f(motionEvent);
                boolean z4 = !m13295e && !this.f16007o.m13295e();
                boolean z5 = !m13296d && !this.f16007o.m13296d();
                if (z4 && z5) {
                    z3 = true;
                }
                this.f16004l = z3;
                z2 = m13294f;
            } else {
                z2 = z;
            }
            gestureDetector = this.f16006n;
            if (gestureDetector == null && gestureDetector.onTouchEvent(motionEvent)) {
                return true;
            }
        }
        z = false;
        c4288b = this.f16007o;
        if (c4288b == null) {
        }
        gestureDetector = this.f16006n;
        return gestureDetector == null ? z2 : z2;
    }
}
