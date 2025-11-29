package e.q.c.e;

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
    public static float P = 4.0f;
    public static float Q = 2.5f;
    public static float R = 1.0f;
    public static int S = 200;
    public static int T = 1;
    public float C;
    public boolean D;
    public boolean E;
    public boolean F;
    public boolean G;
    public boolean H;
    public boolean I;
    public float N;
    public float O;

    /* renamed from: i  reason: collision with root package name */
    public ImageView f11579i;
    public GestureDetector j;
    public e.q.c.e.b k;
    public e.q.c.e.d q;
    public e.q.c.e.f r;
    public e.q.c.e.e s;
    public j t;
    public View.OnClickListener u;
    public View.OnLongClickListener v;
    public g w;
    public h x;
    public i y;
    public f z;

    /* renamed from: b  reason: collision with root package name */
    public Interpolator f11572b = new AccelerateDecelerateInterpolator();

    /* renamed from: c  reason: collision with root package name */
    public int f11573c = S;

    /* renamed from: d  reason: collision with root package name */
    public float f11574d = R;

    /* renamed from: e  reason: collision with root package name */
    public float f11575e = Q;

    /* renamed from: f  reason: collision with root package name */
    public float f11576f = P;

    /* renamed from: g  reason: collision with root package name */
    public boolean f11577g = true;

    /* renamed from: h  reason: collision with root package name */
    public boolean f11578h = false;
    public final Matrix l = new Matrix();
    public final Matrix m = new Matrix();
    public final Matrix n = new Matrix();
    public final RectF o = new RectF();
    public final float[] p = new float[9];
    public int A = 2;
    public int B = 2;
    public boolean J = true;
    public boolean K = false;
    public ImageView.ScaleType L = ImageView.ScaleType.FIT_CENTER;
    public e.q.c.e.c M = new a();

    /* compiled from: PhotoViewAttacher.java */
    /* loaded from: classes.dex */
    public class a implements e.q.c.e.c {
        public a() {
        }

        @Override // e.q.c.e.c
        public void onDrag(float f2, float f3) {
            if (!k.this.k.b()) {
                if (k.this.y != null) {
                    k.this.y.onDrag(f2, f3);
                }
                k.this.n.postTranslate(f2, f3);
                k.this.b();
                k kVar = k.this;
                kVar.D = kVar.B == 0 && k.this.j() != 1.0f;
                k kVar2 = k.this;
                kVar2.E = kVar2.B == 1 && k.this.j() != 1.0f;
                k kVar3 = k.this;
                kVar3.F = kVar3.A == 0 && k.this.j() != 1.0f;
                k kVar4 = k.this;
                kVar4.G = kVar4.A == 1 && k.this.j() != 1.0f;
                ViewParent parent = k.this.f11579i.getParent();
                if (parent != null) {
                    if (!k.this.f11577g || k.this.k.b() || k.this.f11578h) {
                        if (k.this.A != 2 || !k.this.K || !k.this.I) {
                            parent.requestDisallowInterceptTouchEvent(true);
                        } else {
                            parent.requestDisallowInterceptTouchEvent(false);
                        }
                    } else if ((k.this.A != 2 || k.this.K) && ((k.this.A != 0 || f2 < 0.0f || !k.this.I) && (k.this.A != 1 || f2 > -0.0f || !k.this.I))) {
                        if (k.this.B != 2 || !k.this.H) {
                            k kVar5 = k.this;
                            if (!kVar5.D || f3 <= 0.0f || !kVar5.H) {
                                k kVar6 = k.this;
                                if (!kVar6.E || f3 >= 0.0f || !kVar6.H) {
                                    if (!k.this.K) {
                                        return;
                                    }
                                    if ((k.this.B == 0 && f3 > 0.0f && k.this.H) || (k.this.B == 1 && f3 < 0.0f && k.this.H)) {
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

        @Override // e.q.c.e.c
        public void onFling(float f2, float f3, float f4, float f5) {
            k kVar = k.this;
            kVar.z = new f(kVar.f11579i.getContext());
            f fVar = k.this.z;
            k kVar2 = k.this;
            int b2 = kVar2.b(kVar2.f11579i);
            k kVar3 = k.this;
            fVar.a(b2, kVar3.a(kVar3.f11579i), (int) f4, (int) f5);
            k.this.f11579i.post(k.this.z);
        }

        @Override // e.q.c.e.c
        public void onScale(float f2, float f3, float f4) {
            if (k.this.j() < k.this.f11576f || f2 < 1.0f) {
                if (k.this.w != null) {
                    k.this.w.onScaleChange(f2, f3, f4);
                }
                k.this.n.postScale(f2, f2, f3, f4);
                k.this.b();
            }
        }
    }

    /* compiled from: PhotoViewAttacher.java */
    /* loaded from: classes.dex */
    public class b extends GestureDetector.SimpleOnGestureListener {
        public b() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f2, float f3) {
            if (k.this.x == null || k.this.j() > k.R || motionEvent.getPointerCount() > k.T || motionEvent2.getPointerCount() > k.T) {
                return false;
            }
            return k.this.x.onFling(motionEvent, motionEvent2, f2, f3);
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public void onLongPress(MotionEvent motionEvent) {
            if (k.this.v != null) {
                k.this.v.onLongClick(k.this.f11579i);
            }
        }
    }

    /* compiled from: PhotoViewAttacher.java */
    /* loaded from: classes.dex */
    public class c implements GestureDetector.OnDoubleTapListener {
        public c() {
        }

        @Override // android.view.GestureDetector.OnDoubleTapListener
        public boolean onDoubleTap(MotionEvent motionEvent) {
            try {
                float j = k.this.j();
                float x = motionEvent.getX();
                float y = motionEvent.getY();
                if (j < k.this.h()) {
                    k.this.a(k.this.h(), x, y, true);
                } else if (j < k.this.h() || j >= k.this.g()) {
                    k.this.a(k.this.i(), x, y, true);
                } else {
                    k.this.a(k.this.g(), x, y, true);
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
            if (k.this.u != null) {
                k.this.u.onClick(k.this.f11579i);
            }
            RectF d2 = k.this.d();
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            if (k.this.t != null) {
                k.this.t.onViewTap(k.this.f11579i, x, y);
            }
            if (d2 == null) {
                return false;
            }
            if (d2.contains(x, y)) {
                float width = (x - d2.left) / d2.width();
                float height = (y - d2.top) / d2.height();
                if (k.this.r == null) {
                    return true;
                }
                k.this.r.onPhotoTap(k.this.f11579i, width, height);
                return true;
            } else if (k.this.s == null) {
                return false;
            } else {
                k.this.s.onOutsidePhotoTap(k.this.f11579i);
                return false;
            }
        }
    }

    /* compiled from: PhotoViewAttacher.java */
    /* loaded from: classes.dex */
    public static /* synthetic */ class d {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f11583a = new int[ImageView.ScaleType.values().length];

        static {
            try {
                f11583a[ImageView.ScaleType.FIT_CENTER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f11583a[ImageView.ScaleType.FIT_START.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f11583a[ImageView.ScaleType.FIT_END.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f11583a[ImageView.ScaleType.FIT_XY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* compiled from: PhotoViewAttacher.java */
    /* loaded from: classes.dex */
    public class e implements Runnable {

        /* renamed from: b  reason: collision with root package name */
        public final float f11584b;

        /* renamed from: c  reason: collision with root package name */
        public final float f11585c;

        /* renamed from: d  reason: collision with root package name */
        public final long f11586d = System.currentTimeMillis();

        /* renamed from: e  reason: collision with root package name */
        public final float f11587e;

        /* renamed from: f  reason: collision with root package name */
        public final float f11588f;

        public e(float f2, float f3, float f4, float f5) {
            this.f11584b = f4;
            this.f11585c = f5;
            this.f11587e = f2;
            this.f11588f = f3;
        }

        public final float a() {
            return k.this.f11572b.getInterpolation(Math.min(1.0f, (((float) (System.currentTimeMillis() - this.f11586d)) * 1.0f) / k.this.f11573c));
        }

        @Override // java.lang.Runnable
        public void run() {
            float a2 = a();
            float f2 = this.f11587e;
            k.this.M.onScale((f2 + ((this.f11588f - f2) * a2)) / k.this.j(), this.f11584b, this.f11585c);
            if (a2 < 1.0f) {
                e.q.c.e.a.a(k.this.f11579i, this);
            }
        }
    }

    /* compiled from: PhotoViewAttacher.java */
    /* loaded from: classes.dex */
    public class f implements Runnable {

        /* renamed from: b  reason: collision with root package name */
        public final OverScroller f11590b;

        /* renamed from: c  reason: collision with root package name */
        public int f11591c;

        /* renamed from: d  reason: collision with root package name */
        public int f11592d;

        public f(Context context) {
            this.f11590b = new OverScroller(context);
        }

        public void a() {
            this.f11590b.forceFinished(true);
        }

        @Override // java.lang.Runnable
        public void run() {
            if (!this.f11590b.isFinished() && this.f11590b.computeScrollOffset()) {
                int currX = this.f11590b.getCurrX();
                int currY = this.f11590b.getCurrY();
                k.this.n.postTranslate(this.f11591c - currX, this.f11592d - currY);
                k.this.b();
                this.f11591c = currX;
                this.f11592d = currY;
                e.q.c.e.a.a(k.this.f11579i, this);
            }
        }

        public void a(int i2, int i3, int i4, int i5) {
            int i6;
            int i7;
            int i8;
            int i9;
            RectF d2 = k.this.d();
            if (d2 != null) {
                int round = Math.round(-d2.left);
                float f2 = i2;
                if (f2 < d2.width()) {
                    i6 = Math.round(d2.width() - f2);
                    i7 = 0;
                } else {
                    i7 = round;
                    i6 = i7;
                }
                int round2 = Math.round(-d2.top);
                float f3 = i3;
                if (f3 < d2.height()) {
                    i8 = Math.round(d2.height() - f3);
                    i9 = 0;
                } else {
                    i9 = round2;
                    i8 = i9;
                }
                this.f11591c = round;
                this.f11592d = round2;
                if (round != i6 || round2 != i8) {
                    this.f11590b.fling(round, round2, i4, i5, i7, i6, i9, i8, 0, 0);
                }
            }
        }
    }

    public k(ImageView imageView) {
        this.f11579i = imageView;
        imageView.setOnTouchListener(this);
        imageView.addOnLayoutChangeListener(this);
        if (!imageView.isInEditMode()) {
            this.C = 0.0f;
            this.k = new e.q.c.e.b(imageView.getContext(), this.M);
            this.j = new GestureDetector(imageView.getContext(), new b());
            this.j.setOnDoubleTapListener(new c());
        }
    }

    @Override // android.view.View.OnLayoutChangeListener
    public void onLayoutChange(View view, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
        if (i2 != i6 || i3 != i7 || i4 != i8 || i5 != i9) {
            a(this.f11579i.getDrawable());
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
        throw new UnsupportedOperationException("Method not decompiled: e.q.c.e.k.onTouch(android.view.View, android.view.MotionEvent):boolean");
    }

    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.u = onClickListener;
    }

    public void setOnDoubleTapListener(GestureDetector.OnDoubleTapListener onDoubleTapListener) {
        this.j.setOnDoubleTapListener(onDoubleTapListener);
    }

    public void setOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        this.v = onLongClickListener;
    }

    public void setOnMatrixChangeListener(e.q.c.e.d dVar) {
        this.q = dVar;
    }

    public void setOnOutsidePhotoTapListener(e.q.c.e.e eVar) {
        this.s = eVar;
    }

    public void setOnPhotoTapListener(e.q.c.e.f fVar) {
        this.r = fVar;
    }

    public void setOnScaleChangeListener(g gVar) {
        this.w = gVar;
    }

    public void setOnSingleFlingListener(h hVar) {
        this.x = hVar;
    }

    public void setOnViewDragListener(i iVar) {
        this.y = iVar;
    }

    public void setOnViewTapListener(j jVar) {
        this.t = jVar;
    }

    public boolean c(Matrix matrix) {
        if (matrix == null) {
            throw new IllegalArgumentException("Matrix cannot be null");
        } else if (this.f11579i.getDrawable() == null) {
            return false;
        } else {
            this.n.set(matrix);
            b();
            return true;
        }
    }

    public RectF d() {
        c();
        return a(e());
    }

    public void e(float f2) {
        this.n.setRotate(f2 % 360.0f);
        b();
    }

    public void f(float f2) {
        a(f2, false);
    }

    public float g() {
        return this.f11576f;
    }

    public float h() {
        return this.f11575e;
    }

    public float i() {
        return this.f11574d;
    }

    public float j() {
        return (float) Math.sqrt(((float) Math.pow(a(this.n, 0), 2.0d)) + ((float) Math.pow(a(this.n, 3), 2.0d)));
    }

    public ImageView.ScaleType k() {
        return this.L;
    }

    public final void l() {
        this.n.reset();
        d(this.C);
        d(e());
        c();
    }

    public void m() {
        if (this.J) {
            a(this.f11579i.getDrawable());
        } else {
            l();
        }
    }

    public void b(float f2) {
        l.a(this.f11574d, f2, this.f11576f);
        this.f11575e = f2;
    }

    public Matrix f() {
        return this.m;
    }

    public void a(boolean z) {
        this.f11577g = z;
    }

    public void d(float f2) {
        this.n.postRotate(f2 % 360.0f);
        b();
    }

    public final Matrix e() {
        this.m.set(this.l);
        this.m.postConcat(this.n);
        return this.m;
    }

    public void a(float f2) {
        l.a(this.f11574d, this.f11575e, f2);
        this.f11576f = f2;
    }

    public void b(boolean z) {
        this.J = z;
        m();
    }

    public void c(float f2) {
        l.a(f2, this.f11575e, this.f11576f);
        this.f11574d = f2;
    }

    public final void d(Matrix matrix) {
        RectF a2;
        this.f11579i.setImageMatrix(matrix);
        if (this.q != null && (a2 = a(matrix)) != null) {
            this.q.onMatrixChanged(a2);
        }
    }

    public void a(float f2, float f3, float f4) {
        l.a(f2, f3, f4);
        this.f11574d = f2;
        this.f11575e = f3;
        this.f11576f = f4;
    }

    public void b(Matrix matrix) {
        matrix.set(this.n);
    }

    public final void b() {
        if (c()) {
            d(e());
        }
    }

    public final boolean c() {
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        RectF a2 = a(e());
        if (a2 == null) {
            return false;
        }
        float height = a2.height();
        float width = a2.width();
        float a3 = a(this.f11579i);
        float f7 = 0.0f;
        if (height > a3 || a2.top < 0.0f) {
            float f8 = a2.top;
            if (f8 >= 0.0f) {
                this.B = 0;
                f2 = -f8;
            } else {
                float f9 = a2.bottom;
                if (f9 <= a3) {
                    this.B = 1;
                    f2 = a3 - f9;
                } else {
                    this.B = -1;
                    f2 = 0.0f;
                }
            }
        } else {
            int i2 = d.f11583a[this.L.ordinal()];
            if (i2 != 2) {
                if (i2 != 3) {
                    f5 = (a3 - height) / 2.0f;
                    f6 = a2.top;
                } else {
                    f5 = a3 - height;
                    f6 = a2.top;
                }
                f2 = f5 - f6;
            } else {
                f2 = -a2.top;
            }
            this.B = 2;
        }
        float b2 = b(this.f11579i);
        if (width > b2 || a2.left < 0.0f) {
            float f10 = a2.left;
            if (f10 >= 0.0f) {
                this.A = 0;
                f7 = -f10;
            } else {
                float f11 = a2.right;
                if (f11 <= b2) {
                    f7 = b2 - f11;
                    this.A = 1;
                } else {
                    this.A = -1;
                }
            }
        } else {
            int i3 = d.f11583a[this.L.ordinal()];
            if (i3 != 2) {
                if (i3 != 3) {
                    f3 = (b2 - width) / 2.0f;
                    f4 = a2.left;
                } else {
                    f3 = b2 - width;
                    f4 = a2.left;
                }
                f7 = f3 - f4;
            } else {
                f7 = -a2.left;
            }
            this.A = 2;
        }
        this.n.postTranslate(f7, f2);
        return true;
    }

    public final int b(ImageView imageView) {
        return (imageView.getWidth() - imageView.getPaddingLeft()) - imageView.getPaddingRight();
    }

    public void a(float f2, boolean z) {
        a(f2, this.f11579i.getRight() / 2, this.f11579i.getBottom() / 2, z);
    }

    public void a(float f2, float f3, float f4, boolean z) {
        if (z) {
            this.f11579i.post(new e(j(), f2, f3, f4));
            return;
        }
        this.n.setScale(f2, f2, f3, f4);
        b();
    }

    public void a(ImageView.ScaleType scaleType) {
        if (l.a(scaleType) && scaleType != this.L) {
            this.L = scaleType;
            m();
        }
    }

    public void a(int i2) {
        this.f11573c = i2;
    }

    public float a(Matrix matrix, int i2) {
        matrix.getValues(this.p);
        return this.p[i2];
    }

    public final RectF a(Matrix matrix) {
        Drawable drawable = this.f11579i.getDrawable();
        if (drawable == null) {
            return null;
        }
        this.o.set(0.0f, 0.0f, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
        matrix.mapRect(this.o);
        return this.o;
    }

    public final void a(Drawable drawable) {
        if (drawable != null) {
            float b2 = b(this.f11579i);
            float a2 = a(this.f11579i);
            int intrinsicWidth = drawable.getIntrinsicWidth();
            int intrinsicHeight = drawable.getIntrinsicHeight();
            this.l.reset();
            float f2 = intrinsicWidth;
            float f3 = b2 / f2;
            float f4 = intrinsicHeight;
            float f5 = a2 / f4;
            ImageView.ScaleType scaleType = this.L;
            if (scaleType == ImageView.ScaleType.CENTER) {
                this.l.postTranslate((b2 - f2) / 2.0f, (a2 - f4) / 2.0f);
            } else if (scaleType == ImageView.ScaleType.CENTER_CROP) {
                float max = Math.max(f3, f5);
                this.l.postScale(max, max);
                this.l.postTranslate((b2 - (f2 * max)) / 2.0f, (a2 - (f4 * max)) / 2.0f);
            } else if (scaleType == ImageView.ScaleType.CENTER_INSIDE) {
                float min = Math.min(1.0f, Math.min(f3, f5));
                this.l.postScale(min, min);
                this.l.postTranslate((b2 - (f2 * min)) / 2.0f, (a2 - (f4 * min)) / 2.0f);
            } else {
                RectF rectF = new RectF(0.0f, 0.0f, f2, f4);
                RectF rectF2 = new RectF(0.0f, 0.0f, b2, a2);
                if (((int) this.C) % 180 != 0) {
                    rectF = new RectF(0.0f, 0.0f, f4, f2);
                }
                int i2 = d.f11583a[this.L.ordinal()];
                if (i2 != 1) {
                    if (i2 == 2) {
                        this.l.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.START);
                    } else if (i2 == 3) {
                        this.l.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.END);
                    } else if (i2 == 4) {
                        this.l.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.FILL);
                    }
                } else if (f4 <= a2 || (f4 * 1.0f) / f2 <= (a2 * 1.0f) / b2) {
                    this.l.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.CENTER);
                } else {
                    this.K = true;
                    this.l.setRectToRect(rectF, new RectF(0.0f, 0.0f, b2, f4 * f3), Matrix.ScaleToFit.START);
                }
            }
            l();
        }
    }

    public final int a(ImageView imageView) {
        return (imageView.getHeight() - imageView.getPaddingTop()) - imageView.getPaddingBottom();
    }

    public final void a() {
        f fVar = this.z;
        if (fVar != null) {
            fVar.a();
            this.z = null;
        }
    }
}
