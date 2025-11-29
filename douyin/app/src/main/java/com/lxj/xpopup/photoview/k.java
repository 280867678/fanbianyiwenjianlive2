package com.lxj.xpopup.photoview;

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

/* compiled from: PhotoViewAttacher.java */
/* loaded from: classes2.dex */
public class k implements View.OnTouchListener, View.OnLayoutChangeListener {
    private static float c1 = 4.0f;
    private static float d1 = 2.5f;
    private static float e1 = 1.0f;
    private static int f1 = 200;
    private static final int g1 = -1;
    private static final int h1 = 0;
    private static final int i1 = 1;
    private static final int j1 = 2;
    private static final int k1 = -1;
    private static final int l1 = 0;
    private static final int m1 = 1;
    private static final int n1 = 2;
    private static int o1 = 1;
    private com.lxj.xpopup.photoview.d D0;
    private com.lxj.xpopup.photoview.f E0;
    private com.lxj.xpopup.photoview.e F0;
    private j G0;
    private View.OnClickListener H0;
    private View.OnLongClickListener I0;
    private g J0;
    private h K0;
    private i L0;
    private f M0;
    private float P0;
    public boolean Q0;
    public boolean R0;
    public boolean S0;
    public boolean U0;
    public boolean V0;
    float a1;
    float b1;
    private ImageView v0;
    private GestureDetector w0;
    private com.lxj.xpopup.photoview.b x0;
    private Interpolator o0 = new AccelerateDecelerateInterpolator();
    private int p0 = f1;
    private float q0 = e1;
    private float r0 = d1;
    private float s0 = c1;
    private boolean t0 = true;
    private boolean u0 = false;
    private final Matrix y0 = new Matrix();
    private final Matrix z0 = new Matrix();
    private final Matrix A0 = new Matrix();
    private final RectF B0 = new RectF();
    private final float[] C0 = new float[9];
    private int N0 = 2;
    private int O0 = 2;
    public boolean T0 = false;
    private boolean W0 = true;
    private boolean X0 = false;
    private ImageView.ScaleType Y0 = ImageView.ScaleType.FIT_CENTER;
    private com.lxj.xpopup.photoview.c Z0 = new a();

    /* compiled from: PhotoViewAttacher.java */
    /* loaded from: classes2.dex */
    class b extends GestureDetector.SimpleOnGestureListener {
        b() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
            if (k.this.K0 == null || k.this.f() > k.e1 || motionEvent.getPointerCount() > k.o1 || motionEvent2.getPointerCount() > k.o1) {
                return false;
            }
            return k.this.K0.onFling(motionEvent, motionEvent2, f, f2);
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public void onLongPress(MotionEvent motionEvent) {
            if (k.this.I0 != null) {
                k.this.I0.onLongClick(k.this.v0);
            }
        }
    }

    /* compiled from: PhotoViewAttacher.java */
    /* loaded from: classes2.dex */
    class c implements GestureDetector.OnDoubleTapListener {
        c() {
        }

        @Override // android.view.GestureDetector.OnDoubleTapListener
        public boolean onDoubleTap(MotionEvent motionEvent) {
            try {
                float f = k.this.f();
                float x = motionEvent.getX();
                float y = motionEvent.getY();
                if (f < k.this.d()) {
                    k.this.a(k.this.d(), x, y, true);
                } else if (f < k.this.d() || f >= k.this.c()) {
                    k.this.a(k.this.e(), x, y, true);
                } else {
                    k.this.a(k.this.c(), x, y, true);
                }
            } catch (ArrayIndexOutOfBoundsException unused) {
            }
            return true;
        }

        @Override // android.view.GestureDetector.OnDoubleTapListener
        public boolean onDoubleTapEvent(MotionEvent motionEvent) {
            return true;
        }

        @Override // android.view.GestureDetector.OnDoubleTapListener
        public boolean onSingleTapConfirmed(MotionEvent motionEvent) {
            if (k.this.H0 != null) {
                k.this.H0.onClick(k.this.v0);
            }
            RectF a2 = k.this.a();
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            if (k.this.G0 != null) {
                k.this.G0.a(k.this.v0, x, y);
            }
            if (a2 == null) {
                return false;
            }
            if (a2.contains(x, y)) {
                float width = (x - a2.left) / a2.width();
                float height = (y - a2.top) / a2.height();
                if (k.this.E0 == null) {
                    return true;
                }
                k.this.E0.a(k.this.v0, width, height);
                return true;
            } else if (k.this.F0 == null) {
                return false;
            } else {
                k.this.F0.a(k.this.v0);
                return false;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: PhotoViewAttacher.java */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class d {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f8119a = new int[ImageView.ScaleType.values().length];

        static {
            try {
                f8119a[ImageView.ScaleType.FIT_CENTER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f8119a[ImageView.ScaleType.FIT_START.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f8119a[ImageView.ScaleType.FIT_END.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f8119a[ImageView.ScaleType.FIT_XY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: PhotoViewAttacher.java */
    /* loaded from: classes2.dex */
    public class e implements Runnable {
        private final float o0;
        private final float p0;
        private final long q0 = System.currentTimeMillis();
        private final float r0;
        private final float s0;

        public e(float f, float f2, float f3, float f4) {
            this.o0 = f3;
            this.p0 = f4;
            this.r0 = f;
            this.s0 = f2;
        }

        private float a() {
            return k.this.o0.getInterpolation(Math.min(1.0f, (((float) (System.currentTimeMillis() - this.q0)) * 1.0f) / k.this.p0));
        }

        @Override // java.lang.Runnable
        public void run() {
            float a2 = a();
            float f = this.r0;
            k.this.Z0.a((f + ((this.s0 - f) * a2)) / k.this.f(), this.o0, this.p0);
            if (a2 < 1.0f) {
                com.lxj.xpopup.photoview.a.a(k.this.v0, this);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: PhotoViewAttacher.java */
    /* loaded from: classes2.dex */
    public class f implements Runnable {
        private final OverScroller o0;
        private int p0;
        private int q0;

        public f(Context context) {
            this.o0 = new OverScroller(context);
        }

        public void a() {
            this.o0.forceFinished(true);
        }

        @Override // java.lang.Runnable
        public void run() {
            if (!this.o0.isFinished() && this.o0.computeScrollOffset()) {
                int currX = this.o0.getCurrX();
                int currY = this.o0.getCurrY();
                k.this.A0.postTranslate(this.p0 - currX, this.q0 - currY);
                k.this.n();
                this.p0 = currX;
                this.q0 = currY;
                com.lxj.xpopup.photoview.a.a(k.this.v0, this);
            }
        }

        public void a(int i, int i2, int i3, int i4) {
            int i5;
            int i6;
            int i7;
            int i8;
            RectF a2 = k.this.a();
            if (a2 != null) {
                int round = Math.round(-a2.left);
                float f = i;
                if (f < a2.width()) {
                    i5 = Math.round(a2.width() - f);
                    i6 = 0;
                } else {
                    i6 = round;
                    i5 = i6;
                }
                int round2 = Math.round(-a2.top);
                float f2 = i2;
                if (f2 < a2.height()) {
                    i7 = Math.round(a2.height() - f2);
                    i8 = 0;
                } else {
                    i8 = round2;
                    i7 = i8;
                }
                this.p0 = round;
                this.q0 = round2;
                if (round != i5 || round2 != i7) {
                    this.o0.fling(round, round2, i3, i4, i6, i5, i8, i7, 0, 0);
                }
            }
        }
    }

    public k(ImageView imageView) {
        this.v0 = imageView;
        imageView.setOnTouchListener(this);
        imageView.addOnLayoutChangeListener(this);
        if (!imageView.isInEditMode()) {
            this.P0 = 0.0f;
            this.x0 = new com.lxj.xpopup.photoview.b(imageView.getContext(), this.Z0);
            this.w0 = new GestureDetector(imageView.getContext(), new b());
            this.w0.setOnDoubleTapListener(new c());
        }
    }

    @Override // android.view.View.OnLayoutChangeListener
    public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        if (i != i5 || i2 != i6 || i3 != i7 || i4 != i8) {
            a(this.v0.getDrawable());
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x001b, code lost:
        if (r0 != 3) goto L_0x00e8;
     */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0120  */
    @Override // android.view.View.OnTouchListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouch(android.view.View r11, android.view.MotionEvent r12) {
        /*
            Method dump skipped, instructions count: 301
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lxj.xpopup.photoview.k.onTouch(android.view.View, android.view.MotionEvent):boolean");
    }

    private void m() {
        f fVar = this.M0;
        if (fVar != null) {
            fVar.a();
            this.M0 = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void n() {
        if (o()) {
            e(p());
        }
    }

    private boolean o() {
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        RectF d2 = d(p());
        if (d2 == null) {
            return false;
        }
        float height = d2.height();
        float width = d2.width();
        float a2 = a(this.v0);
        float f7 = 0.0f;
        if (height > a2 || d2.top < 0.0f) {
            float f8 = d2.top;
            if (f8 >= 0.0f) {
                this.O0 = 0;
                f2 = -f8;
            } else {
                float f9 = d2.bottom;
                if (f9 <= a2) {
                    this.O0 = 1;
                    f2 = a2 - f9;
                } else {
                    this.O0 = -1;
                    f2 = 0.0f;
                }
            }
        } else {
            int i = d.f8119a[this.Y0.ordinal()];
            if (i != 2) {
                if (i != 3) {
                    f5 = (a2 - height) / 2.0f;
                    f6 = d2.top;
                } else {
                    f5 = a2 - height;
                    f6 = d2.top;
                }
                f2 = f5 - f6;
            } else {
                f2 = -d2.top;
            }
            this.O0 = 2;
        }
        float b2 = b(this.v0);
        if (width > b2 || d2.left < 0.0f) {
            float f10 = d2.left;
            if (f10 >= 0.0f) {
                this.N0 = 0;
                f7 = -f10;
            } else {
                float f11 = d2.right;
                if (f11 <= b2) {
                    f7 = b2 - f11;
                    this.N0 = 1;
                } else {
                    this.N0 = -1;
                }
            }
        } else {
            int i2 = d.f8119a[this.Y0.ordinal()];
            if (i2 != 2) {
                if (i2 != 3) {
                    f3 = (b2 - width) / 2.0f;
                    f4 = d2.left;
                } else {
                    f3 = b2 - width;
                    f4 = d2.left;
                }
                f7 = f3 - f4;
            } else {
                f7 = -d2.left;
            }
            this.N0 = 2;
        }
        this.A0.postTranslate(f7, f2);
        return true;
    }

    private Matrix p() {
        this.z0.set(this.y0);
        this.z0.postConcat(this.A0);
        return this.z0;
    }

    private void q() {
        this.A0.reset();
        e(this.P0);
        e(p());
        o();
    }

    public boolean c(Matrix matrix) {
        if (matrix == null) {
            throw new IllegalArgumentException("Matrix cannot be null");
        } else if (this.v0.getDrawable() == null) {
            return false;
        } else {
            this.A0.set(matrix);
            n();
            return true;
        }
    }

    public float d() {
        return this.r0;
    }

    public void e(float f2) {
        this.A0.postRotate(f2 % 360.0f);
        n();
    }

    public void f(float f2) {
        this.A0.setRotate(f2 % 360.0f);
        n();
    }

    public ImageView.ScaleType g() {
        return this.Y0;
    }

    @Deprecated
    public boolean h() {
        return this.W0;
    }

    public boolean i() {
        return this.W0;
    }

    public void j() {
        if (this.W0) {
            a(this.v0.getDrawable());
        } else {
            q();
        }
    }

    public void b(float f2) {
        l.a(this.q0, this.r0, f2);
        this.s0 = f2;
    }

    public void d(float f2) {
        l.a(f2, this.r0, this.s0);
        this.q0 = f2;
    }

    public void g(float f2) {
        a(f2, false);
    }

    public void a(GestureDetector.OnDoubleTapListener onDoubleTapListener) {
        this.w0.setOnDoubleTapListener(onDoubleTapListener);
    }

    public float e() {
        return this.q0;
    }

    public float f() {
        return (float) Math.sqrt(((float) Math.pow(a(this.A0, 0), 2.0d)) + ((float) Math.pow(a(this.A0, 3), 2.0d)));
    }

    private RectF d(Matrix matrix) {
        Drawable drawable = this.v0.getDrawable();
        if (drawable == null) {
            return null;
        }
        this.B0.set(0.0f, 0.0f, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
        matrix.mapRect(this.B0);
        return this.B0;
    }

    private void e(Matrix matrix) {
        RectF d2;
        this.v0.setImageMatrix(matrix);
        if (this.D0 != null && (d2 = d(matrix)) != null) {
            this.D0.a(d2);
        }
    }

    public void a(g gVar) {
        this.J0 = gVar;
    }

    public void b(boolean z) {
        this.W0 = z;
        j();
    }

    public void a(h hVar) {
        this.K0 = hVar;
    }

    public float c() {
        return this.s0;
    }

    public RectF a() {
        o();
        return d(p());
    }

    public void b(Matrix matrix) {
        matrix.set(this.A0);
    }

    public void c(float f2) {
        l.a(this.q0, f2, this.s0);
        this.r0 = f2;
    }

    public Matrix b() {
        return this.z0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int b(ImageView imageView) {
        return (imageView.getWidth() - imageView.getPaddingLeft()) - imageView.getPaddingRight();
    }

    public void a(float f2) {
        this.P0 = f2 % 360.0f;
        j();
        e(this.P0);
        n();
    }

    public void a(boolean z) {
        this.t0 = z;
    }

    public void a(float f2, float f3, float f4) {
        l.a(f2, f3, f4);
        this.q0 = f2;
        this.r0 = f3;
        this.s0 = f4;
    }

    public void a(View.OnLongClickListener onLongClickListener) {
        this.I0 = onLongClickListener;
    }

    public void a(View.OnClickListener onClickListener) {
        this.H0 = onClickListener;
    }

    public void a(com.lxj.xpopup.photoview.d dVar) {
        this.D0 = dVar;
    }

    public void a(com.lxj.xpopup.photoview.f fVar) {
        this.E0 = fVar;
    }

    public void a(com.lxj.xpopup.photoview.e eVar) {
        this.F0 = eVar;
    }

    public void a(j jVar) {
        this.G0 = jVar;
    }

    /* compiled from: PhotoViewAttacher.java */
    /* loaded from: classes2.dex */
    class a implements com.lxj.xpopup.photoview.c {
        a() {
        }

        @Override // com.lxj.xpopup.photoview.c
        public void a(float f, float f2) {
            if (!k.this.x0.b()) {
                if (k.this.L0 != null) {
                    k.this.L0.a(f, f2);
                }
                k.this.A0.postTranslate(f, f2);
                k.this.n();
                k kVar = k.this;
                kVar.Q0 = kVar.O0 == 0 && k.this.f() != 1.0f;
                k kVar2 = k.this;
                kVar2.R0 = kVar2.O0 == 1 && k.this.f() != 1.0f;
                k kVar3 = k.this;
                kVar3.S0 = kVar3.N0 == 0 && k.this.f() != 1.0f;
                k kVar4 = k.this;
                kVar4.T0 = kVar4.N0 == 1 && k.this.f() != 1.0f;
                ViewParent parent = k.this.v0.getParent();
                if (parent != null) {
                    if (!k.this.t0 || k.this.x0.b() || k.this.u0) {
                        if (k.this.N0 != 2 || !k.this.X0 || !k.this.V0) {
                            parent.requestDisallowInterceptTouchEvent(true);
                        } else {
                            parent.requestDisallowInterceptTouchEvent(false);
                        }
                    } else if ((k.this.N0 != 2 || k.this.X0) && ((k.this.N0 != 0 || f < 0.0f || !k.this.V0) && (k.this.N0 != 1 || f > -0.0f || !k.this.V0))) {
                        if (k.this.O0 != 2 || !k.this.U0) {
                            k kVar5 = k.this;
                            if (!kVar5.Q0 || f2 <= 0.0f || !kVar5.U0) {
                                k kVar6 = k.this;
                                if (!kVar6.R0 || f2 >= 0.0f || !kVar6.U0) {
                                    if (!k.this.X0) {
                                        return;
                                    }
                                    if ((k.this.O0 == 0 && f2 > 0.0f && k.this.U0) || (k.this.O0 == 1 && f2 < 0.0f && k.this.U0)) {
                                        parent.requestDisallowInterceptTouchEvent(false);
                                        return;
                                    }
                                    return;
                                }
                            }
                        }
                        parent.requestDisallowInterceptTouchEvent(false);
                    } else {
                        parent.requestDisallowInterceptTouchEvent(false);
                    }
                }
            }
        }

        @Override // com.lxj.xpopup.photoview.c
        public void a(float f, float f2, float f3, float f4) {
            k kVar = k.this;
            kVar.M0 = new f(kVar.v0.getContext());
            f fVar = k.this.M0;
            k kVar2 = k.this;
            int b2 = kVar2.b(kVar2.v0);
            k kVar3 = k.this;
            fVar.a(b2, kVar3.a(kVar3.v0), (int) f3, (int) f4);
            k.this.v0.post(k.this.M0);
        }

        @Override // com.lxj.xpopup.photoview.c
        public void a(float f, float f2, float f3) {
            if (k.this.f() < k.this.s0 || f < 1.0f) {
                if (k.this.J0 != null) {
                    k.this.J0.a(f, f2, f3);
                }
                k.this.A0.postScale(f, f, f2, f3);
                k.this.n();
            }
        }
    }

    public void a(i iVar) {
        this.L0 = iVar;
    }

    public void a(float f2, boolean z) {
        a(f2, this.v0.getRight() / 2, this.v0.getBottom() / 2, z);
    }

    public void a(float f2, float f3, float f4, boolean z) {
        if (z) {
            this.v0.post(new e(f(), f2, f3, f4));
            return;
        }
        this.A0.setScale(f2, f2, f3, f4);
        n();
    }

    public void a(Interpolator interpolator) {
        this.o0 = interpolator;
    }

    public void a(ImageView.ScaleType scaleType) {
        if (l.a(scaleType) && scaleType != this.Y0) {
            this.Y0 = scaleType;
            j();
        }
    }

    public void a(Matrix matrix) {
        matrix.set(p());
    }

    public void a(int i) {
        this.p0 = i;
    }

    public float a(Matrix matrix, int i) {
        matrix.getValues(this.C0);
        return this.C0[i];
    }

    private void a(Drawable drawable) {
        if (drawable != null) {
            float b2 = b(this.v0);
            float a2 = a(this.v0);
            int intrinsicWidth = drawable.getIntrinsicWidth();
            int intrinsicHeight = drawable.getIntrinsicHeight();
            this.y0.reset();
            float f2 = intrinsicWidth;
            float f3 = b2 / f2;
            float f4 = intrinsicHeight;
            float f5 = a2 / f4;
            ImageView.ScaleType scaleType = this.Y0;
            if (scaleType == ImageView.ScaleType.CENTER) {
                this.y0.postTranslate((b2 - f2) / 2.0f, (a2 - f4) / 2.0f);
            } else if (scaleType == ImageView.ScaleType.CENTER_CROP) {
                float max = Math.max(f3, f5);
                this.y0.postScale(max, max);
                this.y0.postTranslate((b2 - (f2 * max)) / 2.0f, (a2 - (f4 * max)) / 2.0f);
            } else if (scaleType == ImageView.ScaleType.CENTER_INSIDE) {
                float min = Math.min(1.0f, Math.min(f3, f5));
                this.y0.postScale(min, min);
                this.y0.postTranslate((b2 - (f2 * min)) / 2.0f, (a2 - (f4 * min)) / 2.0f);
            } else {
                RectF rectF = new RectF(0.0f, 0.0f, f2, f4);
                RectF rectF2 = new RectF(0.0f, 0.0f, b2, a2);
                if (((int) this.P0) % 180 != 0) {
                    rectF = new RectF(0.0f, 0.0f, f4, f2);
                }
                int i = d.f8119a[this.Y0.ordinal()];
                if (i != 1) {
                    if (i == 2) {
                        this.y0.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.START);
                    } else if (i == 3) {
                        this.y0.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.END);
                    } else if (i == 4) {
                        this.y0.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.FILL);
                    }
                } else if (f4 <= a2 || (f4 * 1.0f) / f2 <= (a2 * 1.0f) / b2) {
                    this.y0.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.CENTER);
                } else {
                    this.X0 = true;
                    this.y0.setRectToRect(rectF, new RectF(0.0f, 0.0f, b2, f4 * f3), Matrix.ScaleToFit.START);
                }
            }
            q();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int a(ImageView imageView) {
        return (imageView.getHeight() - imageView.getPaddingTop()) - imageView.getPaddingBottom();
    }
}
