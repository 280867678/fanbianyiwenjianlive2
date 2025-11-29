package cc.shinichi.library.view.photoview;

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
/* loaded from: classes.dex */
public class k implements View.OnTouchListener, View.OnLayoutChangeListener {
    private static final int T0 = -1;
    private static final int U0 = 0;
    private static final int V0 = 1;
    private static final int W0 = 2;
    private static final int X0 = -1;
    private static final int Y0 = 0;
    private static final int Z0 = 1;
    private static final int a1 = 2;
    private static float b1 = 3.0f;
    private static float c1 = 1.75f;
    private static float d1 = 1.0f;
    private static int e1 = 200;
    private static int f1 = 1;
    private ImageView A0;
    private GestureDetector B0;
    private cc.shinichi.library.view.photoview.b C0;
    private cc.shinichi.library.view.photoview.d D0;
    private cc.shinichi.library.view.photoview.f E0;
    private cc.shinichi.library.view.photoview.e F0;
    private j G0;
    private View.OnClickListener H0;
    private View.OnLongClickListener I0;
    private g J0;
    private h K0;
    private i L0;
    private f M0;
    private float P0;
    private final Matrix o0 = new Matrix();
    private final Matrix p0 = new Matrix();
    private final Matrix q0 = new Matrix();
    private final RectF r0 = new RectF();
    private final float[] s0 = new float[9];
    private Interpolator t0 = new AccelerateDecelerateInterpolator();
    private int u0 = e1;
    private float v0 = d1;
    private float w0 = c1;
    private float x0 = b1;
    private boolean y0 = true;
    private boolean z0 = false;
    private int N0 = 2;
    private int O0 = 2;
    private boolean Q0 = true;
    private ImageView.ScaleType R0 = ImageView.ScaleType.FIT_CENTER;
    private cc.shinichi.library.view.photoview.c S0 = new a();

    /* compiled from: PhotoViewAttacher.java */
    /* loaded from: classes.dex */
    class b extends GestureDetector.SimpleOnGestureListener {
        b() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
            if (k.this.K0 == null || k.this.f() > k.d1 || motionEvent.getPointerCount() > k.f1 || motionEvent2.getPointerCount() > k.f1) {
                return false;
            }
            return k.this.K0.onFling(motionEvent, motionEvent2, f, f2);
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public void onLongPress(MotionEvent motionEvent) {
            if (k.this.I0 != null) {
                k.this.I0.onLongClick(k.this.A0);
            }
        }
    }

    /* compiled from: PhotoViewAttacher.java */
    /* loaded from: classes.dex */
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
            return false;
        }

        @Override // android.view.GestureDetector.OnDoubleTapListener
        public boolean onSingleTapConfirmed(MotionEvent motionEvent) {
            if (k.this.H0 != null) {
                k.this.H0.onClick(k.this.A0);
            }
            RectF a2 = k.this.a();
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            if (k.this.G0 != null) {
                k.this.G0.a(k.this.A0, x, y);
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
                k.this.E0.a(k.this.A0, width, height);
                return true;
            } else if (k.this.F0 == null) {
                return false;
            } else {
                k.this.F0.a(k.this.A0);
                return false;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: PhotoViewAttacher.java */
    /* loaded from: classes.dex */
    public static /* synthetic */ class d {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f2896a = new int[ImageView.ScaleType.values().length];

        static {
            try {
                f2896a[ImageView.ScaleType.FIT_CENTER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f2896a[ImageView.ScaleType.FIT_START.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f2896a[ImageView.ScaleType.FIT_END.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f2896a[ImageView.ScaleType.FIT_XY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: PhotoViewAttacher.java */
    /* loaded from: classes.dex */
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
            return k.this.t0.getInterpolation(Math.min(1.0f, (((float) (System.currentTimeMillis() - this.q0)) * 1.0f) / k.this.u0));
        }

        @Override // java.lang.Runnable
        public void run() {
            float a2 = a();
            float f = this.r0;
            k.this.S0.a((f + ((this.s0 - f) * a2)) / k.this.f(), this.o0, this.p0);
            if (a2 < 1.0f) {
                cc.shinichi.library.view.photoview.a.a(k.this.A0, this);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: PhotoViewAttacher.java */
    /* loaded from: classes.dex */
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
                k.this.q0.postTranslate(this.p0 - currX, this.q0 - currY);
                k.this.n();
                this.p0 = currX;
                this.q0 = currY;
                cc.shinichi.library.view.photoview.a.a(k.this.A0, this);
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
        this.A0 = imageView;
        imageView.setOnTouchListener(this);
        imageView.addOnLayoutChangeListener(this);
        if (!imageView.isInEditMode()) {
            this.P0 = 0.0f;
            this.C0 = new cc.shinichi.library.view.photoview.b(imageView.getContext(), this.S0);
            this.B0 = new GestureDetector(imageView.getContext(), new b());
            this.B0.setOnDoubleTapListener(new c());
        }
    }

    @Override // android.view.View.OnLayoutChangeListener
    public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        if (i != i5 || i2 != i6 || i3 != i7 || i4 != i8) {
            a(this.A0.getDrawable());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00b2  */
    @Override // android.view.View.OnTouchListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouch(android.view.View r11, android.view.MotionEvent r12) {
        /*
            r10 = this;
            boolean r0 = r10.Q0
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L_0x00be
            r0 = r11
            android.widget.ImageView r0 = (android.widget.ImageView) r0
            boolean r0 = cc.shinichi.library.view.photoview.l.a(r0)
            if (r0 == 0) goto L_0x00be
            int r0 = r12.getAction()
            if (r0 == 0) goto L_0x006e
            if (r0 == r2) goto L_0x001b
            r3 = 3
            if (r0 == r3) goto L_0x001b
            goto L_0x007a
        L_0x001b:
            float r0 = r10.f()
            float r3 = r10.v0
            int r0 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r0 >= 0) goto L_0x0044
            android.graphics.RectF r0 = r10.a()
            if (r0 == 0) goto L_0x007a
            cc.shinichi.library.view.photoview.k$e r9 = new cc.shinichi.library.view.photoview.k$e
            float r5 = r10.f()
            float r6 = r10.v0
            float r7 = r0.centerX()
            float r8 = r0.centerY()
            r3 = r9
            r4 = r10
            r3.<init>(r5, r6, r7, r8)
            r11.post(r9)
            goto L_0x006c
        L_0x0044:
            float r0 = r10.f()
            float r3 = r10.x0
            int r0 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r0 <= 0) goto L_0x007a
            android.graphics.RectF r0 = r10.a()
            if (r0 == 0) goto L_0x007a
            cc.shinichi.library.view.photoview.k$e r9 = new cc.shinichi.library.view.photoview.k$e
            float r5 = r10.f()
            float r6 = r10.x0
            float r7 = r0.centerX()
            float r8 = r0.centerY()
            r3 = r9
            r4 = r10
            r3.<init>(r5, r6, r7, r8)
            r11.post(r9)
        L_0x006c:
            r11 = 1
            goto L_0x007b
        L_0x006e:
            android.view.ViewParent r11 = r11.getParent()
            if (r11 == 0) goto L_0x0077
            r11.requestDisallowInterceptTouchEvent(r2)
        L_0x0077:
            r10.m()
        L_0x007a:
            r11 = 0
        L_0x007b:
            cc.shinichi.library.view.photoview.b r0 = r10.C0
            if (r0 == 0) goto L_0x00b2
            boolean r11 = r0.b()
            cc.shinichi.library.view.photoview.b r0 = r10.C0
            boolean r0 = r0.a()
            cc.shinichi.library.view.photoview.b r3 = r10.C0
            boolean r3 = r3.a(r12)
            if (r11 != 0) goto L_0x009b
            cc.shinichi.library.view.photoview.b r11 = r10.C0
            boolean r11 = r11.b()
            if (r11 != 0) goto L_0x009b
            r11 = 1
            goto L_0x009c
        L_0x009b:
            r11 = 0
        L_0x009c:
            if (r0 != 0) goto L_0x00a8
            cc.shinichi.library.view.photoview.b r0 = r10.C0
            boolean r0 = r0.a()
            if (r0 != 0) goto L_0x00a8
            r0 = 1
            goto L_0x00a9
        L_0x00a8:
            r0 = 0
        L_0x00a9:
            if (r11 == 0) goto L_0x00ae
            if (r0 == 0) goto L_0x00ae
            r1 = 1
        L_0x00ae:
            r10.z0 = r1
            r1 = r3
            goto L_0x00b3
        L_0x00b2:
            r1 = r11
        L_0x00b3:
            android.view.GestureDetector r11 = r10.B0
            if (r11 == 0) goto L_0x00be
            boolean r11 = r11.onTouchEvent(r12)
            if (r11 == 0) goto L_0x00be
            r1 = 1
        L_0x00be:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: cc.shinichi.library.view.photoview.k.onTouch(android.view.View, android.view.MotionEvent):boolean");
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
        float a2 = a(this.A0);
        float f7 = 0.0f;
        if (height <= a2) {
            int i = d.f2896a[this.R0.ordinal()];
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
        } else {
            float f8 = d2.top;
            if (f8 > 0.0f) {
                this.O0 = 0;
                f2 = -f8;
            } else {
                float f9 = d2.bottom;
                if (f9 < a2) {
                    this.O0 = 1;
                    f2 = a2 - f9;
                } else {
                    this.O0 = -1;
                    f2 = 0.0f;
                }
            }
        }
        float b2 = b(this.A0);
        if (width <= b2) {
            int i2 = d.f2896a[this.R0.ordinal()];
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
        } else {
            float f10 = d2.left;
            if (f10 > 0.0f) {
                this.N0 = 0;
                f7 = -f10;
            } else {
                float f11 = d2.right;
                if (f11 < b2) {
                    f7 = b2 - f11;
                    this.N0 = 1;
                } else {
                    this.N0 = -1;
                }
            }
        }
        this.q0.postTranslate(f7, f2);
        return true;
    }

    private Matrix p() {
        this.p0.set(this.o0);
        this.p0.postConcat(this.q0);
        return this.p0;
    }

    private void q() {
        this.q0.reset();
        e(this.P0);
        e(p());
        o();
    }

    public boolean c(Matrix matrix) {
        if (matrix == null) {
            throw new IllegalArgumentException("Matrix cannot be null");
        } else if (this.A0.getDrawable() == null) {
            return false;
        } else {
            this.q0.set(matrix);
            n();
            return true;
        }
    }

    public void d(float f2) {
        l.a(f2, this.w0, this.x0);
        this.v0 = f2;
    }

    public void e(float f2) {
        this.q0.postRotate(f2 % 360.0f);
        n();
    }

    public void f(float f2) {
        this.q0.setRotate(f2 % 360.0f);
        n();
    }

    public void g(float f2) {
        a(f2, false);
    }

    @Deprecated
    public boolean h() {
        return this.Q0;
    }

    public boolean i() {
        return this.Q0;
    }

    public void j() {
        if (this.Q0) {
            a(this.A0.getDrawable());
        } else {
            q();
        }
    }

    public void b(float f2) {
        l.a(this.v0, this.w0, f2);
        this.x0 = f2;
    }

    public ImageView.ScaleType g() {
        return this.R0;
    }

    public void a(GestureDetector.OnDoubleTapListener onDoubleTapListener) {
        this.B0.setOnDoubleTapListener(onDoubleTapListener);
    }

    public float d() {
        return this.w0;
    }

    public float e() {
        return this.v0;
    }

    public float f() {
        return (float) Math.sqrt(((float) Math.pow(a(this.q0, 0), 2.0d)) + ((float) Math.pow(a(this.q0, 3), 2.0d)));
    }

    private RectF d(Matrix matrix) {
        Drawable drawable = this.A0.getDrawable();
        if (drawable == null) {
            return null;
        }
        this.r0.set(0.0f, 0.0f, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
        matrix.mapRect(this.r0);
        return this.r0;
    }

    private void e(Matrix matrix) {
        RectF d2;
        this.A0.setImageMatrix(matrix);
        if (this.D0 != null && (d2 = d(matrix)) != null) {
            this.D0.a(d2);
        }
    }

    public void a(g gVar) {
        this.J0 = gVar;
    }

    public void b(boolean z) {
        this.Q0 = z;
        j();
    }

    public void a(h hVar) {
        this.K0 = hVar;
    }

    public void c(float f2) {
        l.a(this.v0, f2, this.x0);
        this.w0 = f2;
    }

    public RectF a() {
        o();
        return d(p());
    }

    public void b(Matrix matrix) {
        matrix.set(this.q0);
    }

    public Matrix b() {
        return this.p0;
    }

    public float c() {
        return this.x0;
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

    /* compiled from: PhotoViewAttacher.java */
    /* loaded from: classes.dex */
    class a implements cc.shinichi.library.view.photoview.c {
        a() {
        }

        @Override // cc.shinichi.library.view.photoview.c
        public void a(float f, float f2) {
            if (!k.this.C0.b()) {
                if (k.this.L0 != null) {
                    k.this.L0.a(f, f2);
                }
                k.this.q0.postTranslate(f, f2);
                k.this.n();
                ViewParent parent = k.this.A0.getParent();
                if (!k.this.y0 || k.this.C0.b() || k.this.z0) {
                    if (parent != null) {
                        parent.requestDisallowInterceptTouchEvent(true);
                    }
                } else if ((k.this.N0 == 2 || ((k.this.N0 == 0 && f >= 1.0f) || ((k.this.N0 == 1 && f <= -1.0f) || ((k.this.O0 == 0 && f2 >= 1.0f) || (k.this.O0 == 1 && f2 <= -1.0f))))) && parent != null) {
                    parent.requestDisallowInterceptTouchEvent(false);
                }
            }
        }

        @Override // cc.shinichi.library.view.photoview.c
        public void a(float f, float f2, float f3, float f4) {
            k kVar = k.this;
            kVar.M0 = new f(kVar.A0.getContext());
            f fVar = k.this.M0;
            k kVar2 = k.this;
            int b2 = kVar2.b(kVar2.A0);
            k kVar3 = k.this;
            fVar.a(b2, kVar3.a(kVar3.A0), (int) f3, (int) f4);
            k.this.A0.post(k.this.M0);
        }

        @Override // cc.shinichi.library.view.photoview.c
        public void a(float f, float f2, float f3) {
            if (k.this.f() < k.this.x0 || f < 1.0f) {
                if (k.this.J0 != null) {
                    k.this.J0.a(f, f2, f3);
                }
                k.this.q0.postScale(f, f, f2, f3);
                k.this.n();
            }
        }
    }

    public void a(ImageView.ScaleType scaleType) {
        if (l.a(scaleType) && scaleType != this.R0) {
            this.R0 = scaleType;
            j();
        }
    }

    public void a(boolean z) {
        this.y0 = z;
    }

    public void a(float f2, float f3, float f4) {
        l.a(f2, f3, f4);
        this.v0 = f2;
        this.w0 = f3;
        this.x0 = f4;
    }

    public void a(View.OnLongClickListener onLongClickListener) {
        this.I0 = onLongClickListener;
    }

    public void a(View.OnClickListener onClickListener) {
        this.H0 = onClickListener;
    }

    public void a(cc.shinichi.library.view.photoview.d dVar) {
        this.D0 = dVar;
    }

    public void a(cc.shinichi.library.view.photoview.f fVar) {
        this.E0 = fVar;
    }

    public void a(cc.shinichi.library.view.photoview.e eVar) {
        this.F0 = eVar;
    }

    public void a(j jVar) {
        this.G0 = jVar;
    }

    public void a(i iVar) {
        this.L0 = iVar;
    }

    public void a(float f2, boolean z) {
        a(f2, this.A0.getRight() / 2, this.A0.getBottom() / 2, z);
    }

    public void a(float f2, float f3, float f4, boolean z) {
        if (f2 < this.v0 || f2 > this.x0) {
            throw new IllegalArgumentException("Scale must be within the range of minScale and maxScale");
        } else if (z) {
            this.A0.post(new e(f(), f2, f3, f4));
        } else {
            this.q0.setScale(f2, f2, f3, f4);
            n();
        }
    }

    public void a(Interpolator interpolator) {
        this.t0 = interpolator;
    }

    public void a(Matrix matrix) {
        matrix.set(p());
    }

    public void a(int i) {
        this.u0 = i;
    }

    private float a(Matrix matrix, int i) {
        matrix.getValues(this.s0);
        return this.s0[i];
    }

    private void a(Drawable drawable) {
        if (drawable != null) {
            float b2 = b(this.A0);
            float a2 = a(this.A0);
            int intrinsicWidth = drawable.getIntrinsicWidth();
            int intrinsicHeight = drawable.getIntrinsicHeight();
            this.o0.reset();
            float f2 = intrinsicWidth;
            float f3 = b2 / f2;
            float f4 = intrinsicHeight;
            float f5 = a2 / f4;
            ImageView.ScaleType scaleType = this.R0;
            if (scaleType == ImageView.ScaleType.CENTER) {
                this.o0.postTranslate((b2 - f2) / 2.0f, (a2 - f4) / 2.0f);
            } else if (scaleType == ImageView.ScaleType.CENTER_CROP) {
                float max = Math.max(f3, f5);
                this.o0.postScale(max, max);
                this.o0.postTranslate((b2 - (f2 * max)) / 2.0f, (a2 - (f4 * max)) / 2.0f);
            } else if (scaleType == ImageView.ScaleType.CENTER_INSIDE) {
                float min = Math.min(1.0f, Math.min(f3, f5));
                this.o0.postScale(min, min);
                this.o0.postTranslate((b2 - (f2 * min)) / 2.0f, (a2 - (f4 * min)) / 2.0f);
            } else {
                RectF rectF = new RectF(0.0f, 0.0f, f2, f4);
                RectF rectF2 = new RectF(0.0f, 0.0f, b2, a2);
                if (((int) this.P0) % 180 != 0) {
                    rectF = new RectF(0.0f, 0.0f, f4, f2);
                }
                int i = d.f2896a[this.R0.ordinal()];
                if (i == 1) {
                    this.o0.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.CENTER);
                } else if (i == 2) {
                    this.o0.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.START);
                } else if (i == 3) {
                    this.o0.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.END);
                } else if (i == 4) {
                    this.o0.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.FILL);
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
