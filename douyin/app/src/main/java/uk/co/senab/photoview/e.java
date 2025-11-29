package uk.co.senab.photoview;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.Interpolator;
import android.widget.ImageView;
import androidx.annotation.Nullable;
import androidx.core.view.p;
import java.lang.ref.WeakReference;

/* compiled from: PhotoViewAttacher.java */
/* loaded from: classes2.dex */
public class e implements uk.co.senab.photoview.d, View.OnTouchListener, uk.co.senab.photoview.f.g, ViewTreeObserver.OnGlobalLayoutListener {
    private static final int a1 = -1;
    private static final int b1 = 0;
    private static final int c1 = 1;
    private static final int d1 = 2;
    private final Matrix A0;
    private final Matrix B0;
    private final RectF C0;
    private final float[] D0;
    private f E0;
    private g F0;
    private k G0;
    private View.OnLongClickListener H0;
    private i I0;
    private h J0;
    private j K0;
    private int L0;
    private int M0;
    private int N0;
    private int O0;
    private RunnableC0404e P0;
    private int Q0;
    private float R0;
    private boolean S0;
    private ImageView.ScaleType T0;
    private boolean U0;
    private boolean V0;
    private boolean W0;
    private l X0;
    private Interpolator o0;
    private int p0;
    private float q0;
    private float r0;
    private float s0;
    private boolean t0;
    private boolean u0;
    private WeakReference<ImageView> v0;
    private GestureDetector w0;
    private uk.co.senab.photoview.f.d x0;
    private uk.co.senab.photoview.f.h y0;
    private final Matrix z0;
    private static final String Y0 = "PhotoViewAttacher";
    private static final boolean Z0 = Log.isLoggable(Y0, 3);
    private static int e1 = 1;

    /* compiled from: PhotoViewAttacher.java */
    /* loaded from: classes2.dex */
    class a extends GestureDetector.SimpleOnGestureListener {
        a() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
            if (e.this.K0 == null || e.this.getScale() > 1.0f || p.d(motionEvent) > e.e1 || p.d(motionEvent2) > e.e1) {
                return false;
            }
            return e.this.K0.onFling(motionEvent, motionEvent2, f, f2);
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public void onLongPress(MotionEvent motionEvent) {
            if (e.this.H0 != null) {
                e.this.H0.onLongClick(e.this.d());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: PhotoViewAttacher.java */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class c {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f10738a = new int[ImageView.ScaleType.values().length];

        static {
            try {
                f10738a[ImageView.ScaleType.MATRIX.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f10738a[ImageView.ScaleType.FIT_START.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f10738a[ImageView.ScaleType.FIT_END.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f10738a[ImageView.ScaleType.FIT_CENTER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f10738a[ImageView.ScaleType.FIT_XY.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: PhotoViewAttacher.java */
    /* loaded from: classes2.dex */
    public class d implements Runnable {
        private final float o0;
        private final float p0;
        private final long q0 = System.currentTimeMillis();
        private final float r0;
        private final float s0;

        public d(float f, float f2, float f3, float f4) {
            this.o0 = f3;
            this.p0 = f4;
            this.r0 = f;
            this.s0 = f2;
        }

        private float a() {
            return e.this.o0.getInterpolation(Math.min(1.0f, (((float) (System.currentTimeMillis() - this.q0)) * 1.0f) / e.this.p0));
        }

        @Override // java.lang.Runnable
        public void run() {
            ImageView d2 = e.this.d();
            if (d2 != null) {
                float a2 = a();
                float f = this.r0;
                e.this.a((f + ((this.s0 - f) * a2)) / e.this.getScale(), this.o0, this.p0);
                if (a2 < 1.0f) {
                    uk.co.senab.photoview.b.a(d2, this);
                }
            }
        }
    }

    /* compiled from: PhotoViewAttacher.java */
    /* loaded from: classes2.dex */
    public interface f {
        void a(RectF rectF);
    }

    /* compiled from: PhotoViewAttacher.java */
    /* loaded from: classes2.dex */
    public interface g {
        void a();

        void a(View view, float f, float f2);
    }

    /* compiled from: PhotoViewAttacher.java */
    /* loaded from: classes2.dex */
    public interface h {
        void a(int i);
    }

    /* compiled from: PhotoViewAttacher.java */
    /* loaded from: classes2.dex */
    public interface i {
        void a(float f, float f2, float f3);
    }

    /* compiled from: PhotoViewAttacher.java */
    /* loaded from: classes2.dex */
    public interface j {
        boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2);
    }

    /* compiled from: PhotoViewAttacher.java */
    /* loaded from: classes2.dex */
    public interface k {
        void a(View view, float f, float f2);
    }

    /* compiled from: PhotoViewAttacher.java */
    /* loaded from: classes2.dex */
    private class l implements Runnable {
        private static final int t0 = 4;
        private int o0;
        private int p0;
        private int q0;
        private int r0;

        l(int i, int i2, int i3) {
            this.o0 = i;
            this.p0 = a(i) - this.o0;
            this.q0 = i2;
            this.r0 = i3;
        }

        private int a(int i) {
            float f = i / 45.0f;
            if (f >= 0.0f && f < 1.0f) {
                return 0;
            }
            if (f >= 1.0f && f <= 2.5d) {
                return 90;
            }
            double d2 = f;
            if (d2 <= 2.5d || d2 >= 5.5d) {
                return (d2 < 5.5d || f > 7.0f) ? 360 : 270;
            }
            return 180;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.p0 == 0) {
                e.this.W0 = false;
                return;
            }
            ImageView d2 = e.this.d();
            if (d2 == null) {
                e.this.W0 = false;
                return;
            }
            e.this.W0 = true;
            int i = this.p0;
            if (i > 0) {
                if (i >= 4) {
                    e.this.B0.postRotate(4.0f, this.q0, this.r0);
                    this.p0 -= 4;
                } else {
                    e.this.B0.postRotate(this.p0, this.q0, this.r0);
                    this.p0 = 0;
                }
            } else if (i < 0) {
                if (i <= -4) {
                    e.this.B0.postRotate(-4.0f, this.q0, this.r0);
                    this.p0 += 4;
                } else {
                    e.this.B0.postRotate(this.p0, this.q0, this.r0);
                    this.p0 = 0;
                }
            }
            e.this.j();
            uk.co.senab.photoview.b.a(d2, this);
        }
    }

    public e(ImageView imageView) {
        this(imageView, true);
    }

    private boolean l() {
        RectF d2;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        ImageView d3 = d();
        if (d3 == null || (d2 = d(m())) == null) {
            return false;
        }
        float height = d2.height();
        float width = d2.width();
        float a2 = a(d3);
        float f7 = 0.0f;
        if (height <= a2) {
            int i2 = c.f10738a[this.T0.ordinal()];
            if (i2 != 2) {
                if (i2 != 3) {
                    a2 = (a2 - height) / 2.0f;
                    f6 = d2.top;
                } else {
                    a2 -= height;
                    f6 = d2.top;
                }
                f2 = a2 - f6;
            } else {
                f5 = d2.top;
                f2 = -f5;
            }
        } else {
            f5 = d2.top;
            if (f5 <= 0.0f) {
                f6 = d2.bottom;
                if (f6 >= a2) {
                    f2 = 0.0f;
                }
                f2 = a2 - f6;
            }
            f2 = -f5;
        }
        float b2 = b(d3);
        if (width <= b2) {
            int i3 = c.f10738a[this.T0.ordinal()];
            if (i3 != 2) {
                if (i3 != 3) {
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
            this.Q0 = 2;
        } else {
            float f8 = d2.left;
            if (f8 > 0.0f) {
                this.Q0 = 0;
                f7 = -f8;
            } else {
                float f9 = d2.right;
                if (f9 < b2) {
                    f7 = b2 - f9;
                    this.Q0 = 1;
                } else {
                    this.Q0 = -1;
                }
            }
        }
        this.B0.postTranslate(f7, f2);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Matrix m() {
        this.A0.set(this.z0);
        this.A0.postConcat(this.B0);
        return this.A0;
    }

    private void n() {
        this.B0.reset();
        setRotationBy(this.R0);
        e(m());
        l();
    }

    private void o() {
        if (this.y0 == null) {
            this.y0 = new uk.co.senab.photoview.f.h();
            this.y0.a(new b());
        }
    }

    @Override // uk.co.senab.photoview.d
    public RectF getDisplayRect() {
        l();
        return d(m());
    }

    @Override // uk.co.senab.photoview.d
    public uk.co.senab.photoview.d getIPhotoViewImplementation() {
        return this;
    }

    @Override // uk.co.senab.photoview.d
    public float getMaximumScale() {
        return this.s0;
    }

    @Override // uk.co.senab.photoview.d
    public float getMediumScale() {
        return this.r0;
    }

    @Override // uk.co.senab.photoview.d
    public float getMinimumScale() {
        return this.q0;
    }

    @Override // uk.co.senab.photoview.d
    public k getOnViewTapListener() {
        return this.G0;
    }

    @Override // uk.co.senab.photoview.d
    public float getScale() {
        return (float) Math.sqrt(((float) Math.pow(a(this.B0, 0), 2.0d)) + ((float) Math.pow(a(this.B0, 3), 2.0d)));
    }

    @Override // uk.co.senab.photoview.d
    public ImageView.ScaleType getScaleType() {
        return this.T0;
    }

    @Override // uk.co.senab.photoview.d
    public Bitmap getVisibleRectangleBitmap() {
        ImageView d2 = d();
        if (d2 == null) {
            return null;
        }
        return d2.getDrawingCache();
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        ImageView d2 = d();
        if (d2 == null) {
            return;
        }
        if (this.S0) {
            int top2 = d2.getTop();
            int right = d2.getRight();
            int bottom = d2.getBottom();
            int left = d2.getLeft();
            if (top2 != this.L0 || bottom != this.N0 || left != this.O0 || right != this.M0) {
                a(d2.getDrawable());
                this.L0 = top2;
                this.M0 = right;
                this.N0 = bottom;
                this.O0 = left;
                return;
            }
            return;
        }
        a(d2.getDrawable());
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00ba  */
    @Override // android.view.View.OnTouchListener
    @android.annotation.SuppressLint({"ClickableViewAccessibility"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouch(android.view.View r11, android.view.MotionEvent r12) {
        /*
            r10 = this;
            boolean r0 = r10.S0
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L_0x00c6
            r0 = r11
            android.widget.ImageView r0 = (android.widget.ImageView) r0
            boolean r0 = c(r0)
            if (r0 == 0) goto L_0x00c6
            android.view.ViewParent r0 = r11.getParent()
            int r3 = r12.getAction()
            if (r3 == 0) goto L_0x0049
            if (r3 == r2) goto L_0x001f
            r0 = 3
            if (r3 == r0) goto L_0x001f
            goto L_0x005d
        L_0x001f:
            float r0 = r10.getScale()
            float r3 = r10.q0
            int r0 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r0 >= 0) goto L_0x005d
            android.graphics.RectF r0 = r10.getDisplayRect()
            if (r0 == 0) goto L_0x005d
            uk.co.senab.photoview.e$d r9 = new uk.co.senab.photoview.e$d
            float r5 = r10.getScale()
            float r6 = r10.q0
            float r7 = r0.centerX()
            float r8 = r0.centerY()
            r3 = r9
            r4 = r10
            r3.<init>(r5, r6, r7, r8)
            r11.post(r9)
            r11 = 1
            goto L_0x005e
        L_0x0049:
            if (r0 == 0) goto L_0x004f
            r0.requestDisallowInterceptTouchEvent(r2)
            goto L_0x005a
        L_0x004f:
            uk.co.senab.photoview.g.b r11 = uk.co.senab.photoview.g.a.a()
            java.lang.String r0 = "PhotoViewAttacher"
            java.lang.String r3 = "onTouch getParent() returned null"
            r11.e(r0, r3)
        L_0x005a:
            r10.i()
        L_0x005d:
            r11 = 0
        L_0x005e:
            boolean r0 = r10.U0
            if (r0 == 0) goto L_0x006e
            int r0 = r12.getPointerCount()
            r3 = 2
            if (r0 != r3) goto L_0x006e
            uk.co.senab.photoview.f.h r0 = r10.y0
            r0.a(r12)
        L_0x006e:
            uk.co.senab.photoview.f.h r0 = r10.y0
            boolean r0 = r0.a()
            uk.co.senab.photoview.f.d r3 = r10.x0
            if (r3 == 0) goto L_0x00ba
            boolean r11 = r3.b()
            uk.co.senab.photoview.f.d r3 = r10.x0
            boolean r3 = r3.a()
            uk.co.senab.photoview.f.d r4 = r10.x0
            boolean r4 = r4.a(r12)
            if (r11 != 0) goto L_0x0094
            uk.co.senab.photoview.f.d r11 = r10.x0
            boolean r11 = r11.b()
            if (r11 != 0) goto L_0x0094
            r11 = 1
            goto L_0x0095
        L_0x0094:
            r11 = 0
        L_0x0095:
            if (r3 != 0) goto L_0x00a1
            uk.co.senab.photoview.f.d r3 = r10.x0
            boolean r3 = r3.a()
            if (r3 != 0) goto L_0x00a1
            r3 = 1
            goto L_0x00a2
        L_0x00a1:
            r3 = 0
        L_0x00a2:
            if (r0 != 0) goto L_0x00ae
            uk.co.senab.photoview.f.h r0 = r10.y0
            boolean r0 = r0.a()
            if (r0 != 0) goto L_0x00ae
            r0 = 1
            goto L_0x00af
        L_0x00ae:
            r0 = 0
        L_0x00af:
            if (r11 == 0) goto L_0x00b6
            if (r3 == 0) goto L_0x00b6
            if (r0 == 0) goto L_0x00b6
            r1 = 1
        L_0x00b6:
            r10.u0 = r1
            r1 = r4
            goto L_0x00bb
        L_0x00ba:
            r1 = r11
        L_0x00bb:
            android.view.GestureDetector r11 = r10.w0
            if (r11 == 0) goto L_0x00c6
            boolean r11 = r11.onTouchEvent(r12)
            if (r11 == 0) goto L_0x00c6
            r1 = 1
        L_0x00c6:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: uk.co.senab.photoview.e.onTouch(android.view.View, android.view.MotionEvent):boolean");
    }

    @Override // uk.co.senab.photoview.d
    public void setAllowParentInterceptOnEdge(boolean z) {
        this.t0 = z;
    }

    @Override // uk.co.senab.photoview.d
    public void setMaximumScale(float f2) {
        c(this.q0, this.r0, f2);
        this.s0 = f2;
    }

    @Override // uk.co.senab.photoview.d
    public void setMediumScale(float f2) {
        c(this.q0, f2, this.s0);
        this.r0 = f2;
    }

    @Override // uk.co.senab.photoview.d
    public void setMinimumScale(float f2) {
        c(f2, this.r0, this.s0);
        this.q0 = f2;
    }

    @Override // uk.co.senab.photoview.d
    public void setOnDoubleTapListener(GestureDetector.OnDoubleTapListener onDoubleTapListener) {
        if (onDoubleTapListener != null) {
            this.w0.setOnDoubleTapListener(onDoubleTapListener);
        } else {
            this.w0.setOnDoubleTapListener(new uk.co.senab.photoview.c(this));
        }
    }

    @Override // uk.co.senab.photoview.d
    public void setOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        this.H0 = onLongClickListener;
    }

    @Override // uk.co.senab.photoview.d
    public void setOnMatrixChangeListener(f fVar) {
        this.E0 = fVar;
    }

    @Override // uk.co.senab.photoview.d
    public void setOnPhotoTapListener(g gVar) {
        this.F0 = gVar;
    }

    @Override // uk.co.senab.photoview.d
    public void setOnRotateListener(h hVar) {
        this.J0 = hVar;
    }

    @Override // uk.co.senab.photoview.d
    public void setOnScaleChangeListener(i iVar) {
        this.I0 = iVar;
    }

    @Override // uk.co.senab.photoview.d
    public void setOnSingleFlingListener(j jVar) {
        this.K0 = jVar;
    }

    @Override // uk.co.senab.photoview.d
    public void setOnViewTapListener(k kVar) {
        this.G0 = kVar;
    }

    @Override // uk.co.senab.photoview.d
    public void setRotationBy(float f2) {
        this.B0.postRotate(f2 % 360.0f);
        j();
    }

    @Override // uk.co.senab.photoview.d
    public void setRotationTo(float f2) {
        this.B0.setRotate(f2 % 360.0f);
        j();
    }

    @Override // uk.co.senab.photoview.d
    public void setScale(float f2) {
        a(f2, false);
    }

    @Override // uk.co.senab.photoview.d
    public void setScaleType(ImageView.ScaleType scaleType) {
        if (a(scaleType) && scaleType != this.T0) {
            this.T0 = scaleType;
            f();
        }
    }

    @Override // uk.co.senab.photoview.d
    public void setZoomTransitionDuration(int i2) {
        if (i2 < 0) {
            i2 = 200;
        }
        this.p0 = i2;
    }

    @Override // uk.co.senab.photoview.d
    public void setZoomable(boolean z) {
        this.S0 = z;
        f();
    }

    public e(ImageView imageView, boolean z) {
        this.o0 = new AccelerateDecelerateInterpolator();
        this.p0 = 200;
        this.q0 = 1.0f;
        this.r0 = 1.75f;
        this.s0 = 3.0f;
        this.t0 = true;
        this.u0 = false;
        this.z0 = new Matrix();
        this.A0 = new Matrix();
        this.B0 = new Matrix();
        this.C0 = new RectF();
        this.D0 = new float[9];
        this.Q0 = 2;
        this.T0 = ImageView.ScaleType.FIT_CENTER;
        this.v0 = new WeakReference<>(imageView);
        imageView.setDrawingCacheEnabled(true);
        imageView.setOnTouchListener(this);
        ViewTreeObserver viewTreeObserver = imageView.getViewTreeObserver();
        if (viewTreeObserver != null) {
            viewTreeObserver.addOnGlobalLayoutListener(this);
        }
        d(imageView);
        if (!imageView.isInEditMode()) {
            this.x0 = uk.co.senab.photoview.f.i.a(imageView.getContext(), this);
            this.w0 = new GestureDetector(imageView.getContext(), new a());
            o();
            this.w0.setOnDoubleTapListener(new uk.co.senab.photoview.c(this));
            this.R0 = 0.0f;
            setZoomable(z);
        }
    }

    private static void c(float f2, float f3, float f4) {
        if (f2 >= f3) {
            throw new IllegalArgumentException("Minimum zoom has to be less than Medium zoom. Call setMinimumZoom() with a more appropriate value");
        } else if (f3 >= f4) {
            throw new IllegalArgumentException("Medium zoom has to be less than Maximum zoom. Call setMaximumZoom() with a more appropriate value");
        }
    }

    private static void d(ImageView imageView) {
        if (imageView != null && !(imageView instanceof uk.co.senab.photoview.d) && !ImageView.ScaleType.MATRIX.equals(imageView.getScaleType())) {
            imageView.setScaleType(ImageView.ScaleType.MATRIX);
        }
    }

    private void i() {
        RunnableC0404e eVar = this.P0;
        if (eVar != null) {
            eVar.a();
            this.P0 = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j() {
        if (l()) {
            e(m());
        }
    }

    private void k() {
        ImageView d2 = d();
        if (d2 != null && !(d2 instanceof uk.co.senab.photoview.d) && !ImageView.ScaleType.MATRIX.equals(d2.getScaleType())) {
            throw new IllegalStateException("The ImageView's ScaleType has been changed since attaching a PhotoViewAttacher. You should call setScaleType on the PhotoViewAttacher instead of on the ImageView");
        }
    }

    public void b(boolean z) {
        this.V0 = z;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Nullable
    public g e() {
        return this.F0;
    }

    public void f() {
        ImageView d2 = d();
        if (d2 == null) {
            return;
        }
        if (this.S0) {
            d(d2);
            a(d2.getDrawable());
            return;
        }
        n();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: PhotoViewAttacher.java */
    /* renamed from: uk.co.senab.photoview.e$e  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public class RunnableC0404e implements Runnable {
        private final uk.co.senab.photoview.h.d o0;
        private int p0;
        private int q0;

        public RunnableC0404e(Context context) {
            this.o0 = uk.co.senab.photoview.h.d.a(context);
        }

        public void a() {
            if (e.Z0) {
                uk.co.senab.photoview.g.a.a().d(e.Y0, "Cancel Fling");
            }
            this.o0.a(true);
        }

        @Override // java.lang.Runnable
        public void run() {
            ImageView d2;
            if (!this.o0.d() && (d2 = e.this.d()) != null && this.o0.a()) {
                int b2 = this.o0.b();
                int c2 = this.o0.c();
                if (e.Z0) {
                    uk.co.senab.photoview.g.b a2 = uk.co.senab.photoview.g.a.a();
                    a2.d(e.Y0, "fling run(). CurrentX:" + this.p0 + " CurrentY:" + this.q0 + " NewX:" + b2 + " NewY:" + c2);
                }
                e.this.B0.postTranslate(this.p0 - b2, this.q0 - c2);
                e eVar = e.this;
                eVar.e(eVar.m());
                this.p0 = b2;
                this.q0 = c2;
                uk.co.senab.photoview.b.a(d2, this);
            }
        }

        public void a(int i, int i2, int i3, int i4) {
            int i5;
            int i6;
            int i7;
            int i8;
            RectF displayRect = e.this.getDisplayRect();
            if (displayRect != null) {
                int round = Math.round(-displayRect.left);
                float f = i;
                if (f < displayRect.width()) {
                    i5 = Math.round(displayRect.width() - f);
                    i6 = 0;
                } else {
                    i6 = round;
                    i5 = i6;
                }
                int round2 = Math.round(-displayRect.top);
                float f2 = i2;
                if (f2 < displayRect.height()) {
                    i7 = Math.round(displayRect.height() - f2);
                    i8 = 0;
                } else {
                    i8 = round2;
                    i7 = i8;
                }
                this.p0 = round;
                this.q0 = round2;
                if (e.Z0) {
                    uk.co.senab.photoview.g.a.a().d(e.Y0, "fling. StartX:" + round + " StartY:" + round2 + " MaxX:" + i5 + " MaxY:" + i7);
                }
                if (round != i5 || round2 != i7) {
                    this.o0.a(round, round2, i3, i4, i6, i5, i8, i7, 0, 0);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e(Matrix matrix) {
        RectF d2;
        ImageView d3 = d();
        if (d3 != null) {
            k();
            d3.setImageMatrix(matrix);
            if (this.E0 != null && (d2 = d(matrix)) != null) {
                this.E0.a(d2);
            }
        }
    }

    public void b() {
        WeakReference<ImageView> weakReference = this.v0;
        if (weakReference != null) {
            ImageView imageView = weakReference.get();
            if (imageView != null) {
                ViewTreeObserver viewTreeObserver = imageView.getViewTreeObserver();
                if (viewTreeObserver != null && viewTreeObserver.isAlive()) {
                    viewTreeObserver.removeGlobalOnLayoutListener(this);
                }
                imageView.setOnTouchListener(null);
                i();
            }
            GestureDetector gestureDetector = this.w0;
            if (gestureDetector != null) {
                gestureDetector.setOnDoubleTapListener(null);
            }
            uk.co.senab.photoview.f.h hVar = this.y0;
            if (hVar != null) {
                hVar.a((uk.co.senab.photoview.f.f) null);
            }
            this.E0 = null;
            this.F0 = null;
            this.G0 = null;
            this.J0 = null;
            this.v0 = null;
        }
    }

    private static boolean c(ImageView imageView) {
        return (imageView == null || imageView.getDrawable() == null) ? false : true;
    }

    private static boolean a(ImageView.ScaleType scaleType) {
        if (scaleType == null) {
            return false;
        }
        if (c.f10738a[scaleType.ordinal()] != 1) {
            return true;
        }
        throw new IllegalArgumentException(scaleType.name() + " is not supported in PhotoView");
    }

    public void c(Matrix matrix) {
        matrix.set(this.B0);
    }

    public ImageView d() {
        WeakReference<ImageView> weakReference = this.v0;
        ImageView imageView = weakReference != null ? weakReference.get() : null;
        if (imageView == null) {
            b();
            uk.co.senab.photoview.g.a.a().e(Y0, "ImageView no longer exists. You should not use this PhotoViewAttacher any more.");
        }
        return imageView;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: PhotoViewAttacher.java */
    /* loaded from: classes2.dex */
    public class b implements uk.co.senab.photoview.f.f {
        b() {
        }

        @Override // uk.co.senab.photoview.f.f
        public void a(int i, int i2, int i3) {
            if (e.this.X0 != null && e.this.W0) {
                e.this.d().removeCallbacks(e.this.X0);
            }
            e.this.B0.postRotate(i, i2, i3);
            if (e.this.J0 != null) {
                e.this.J0.a(i);
            }
            e.this.j();
        }

        @Override // uk.co.senab.photoview.f.f
        public void a(int i, int i2) {
            if (e.this.V0) {
                float[] fArr = new float[9];
                e.this.B0.getValues(fArr);
                int round = (int) Math.round(Math.atan2(fArr[1], fArr[0]) * 57.29577951308232d);
                int i3 = round <= 0 ? -round : 360 - round;
                e eVar = e.this;
                eVar.X0 = new l(i3, i, i2);
                e.this.d().post(e.this.X0);
            }
        }
    }

    public Matrix c() {
        return this.A0;
    }

    public void a(boolean z) {
        this.U0 = z;
    }

    @Override // uk.co.senab.photoview.d
    public boolean a() {
        return this.S0;
    }

    private RectF d(Matrix matrix) {
        Drawable drawable;
        ImageView d2 = d();
        if (d2 == null || (drawable = d2.getDrawable()) == null) {
            return null;
        }
        this.C0.set(0.0f, 0.0f, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
        matrix.mapRect(this.C0);
        return this.C0;
    }

    public void a(float f2) {
        this.R0 = f2 % 360.0f;
        f();
        setRotationBy(this.R0);
        j();
    }

    @Override // uk.co.senab.photoview.f.g
    public void a(float f2, float f3) {
        if (!this.x0.b()) {
            if (Z0) {
                uk.co.senab.photoview.g.a.a().d(Y0, String.format("onDrag: dx: %.2f. dy: %.2f", Float.valueOf(f2), Float.valueOf(f3)));
            }
            ImageView d2 = d();
            this.B0.postTranslate(f2, f3);
            j();
            ViewParent parent = d2.getParent();
            if (this.t0 && !this.x0.b() && !this.u0) {
                int i2 = this.Q0;
                if ((i2 == 2 || ((i2 == 0 && f2 >= 1.0f) || (this.Q0 == 1 && f2 <= -1.0f))) && parent != null) {
                    parent.requestDisallowInterceptTouchEvent(false);
                }
            } else if (parent != null) {
                parent.requestDisallowInterceptTouchEvent(true);
            }
        }
    }

    @Override // uk.co.senab.photoview.d
    public boolean b(Matrix matrix) {
        if (matrix != null) {
            ImageView d2 = d();
            if (d2 == null || d2.getDrawable() == null) {
                return false;
            }
            this.B0.set(matrix);
            e(m());
            l();
            return true;
        }
        throw new IllegalArgumentException("Matrix cannot be null");
    }

    @Override // uk.co.senab.photoview.d
    public void b(float f2, float f3, float f4) {
        c(f2, f3, f4);
        this.q0 = f2;
        this.r0 = f3;
        this.s0 = f4;
    }

    @Override // uk.co.senab.photoview.f.g
    public void a(float f2, float f3, float f4, float f5) {
        if (Z0) {
            uk.co.senab.photoview.g.b a2 = uk.co.senab.photoview.g.a.a();
            a2.d(Y0, "onFling. sX: " + f2 + " sY: " + f3 + " Vx: " + f4 + " Vy: " + f5);
        }
        ImageView d2 = d();
        this.P0 = new RunnableC0404e(d2.getContext());
        this.P0.a(b(d2), a(d2), (int) f4, (int) f5);
        d2.post(this.P0);
    }

    private int b(ImageView imageView) {
        if (imageView == null) {
            return 0;
        }
        return (imageView.getWidth() - imageView.getPaddingLeft()) - imageView.getPaddingRight();
    }

    @Override // uk.co.senab.photoview.f.g
    public void a(float f2, float f3, float f4) {
        if (Z0) {
            uk.co.senab.photoview.g.a.a().d(Y0, String.format("onScale: scale: %.2f. fX: %.2f. fY: %.2f", Float.valueOf(f2), Float.valueOf(f3), Float.valueOf(f4)));
        }
        if (getScale() >= this.s0 && f2 >= 1.0f) {
            return;
        }
        if (getScale() > this.q0 || f2 > 1.0f) {
            i iVar = this.I0;
            if (iVar != null) {
                iVar.a(f2, f3, f4);
            }
            this.B0.postScale(f2, f2, f3, f4);
            j();
        }
    }

    @Override // uk.co.senab.photoview.d
    public void a(float f2, boolean z) {
        ImageView d2 = d();
        if (d2 != null) {
            a(f2, d2.getRight() / 2, d2.getBottom() / 2, z);
        }
    }

    @Override // uk.co.senab.photoview.d
    public void a(float f2, float f3, float f4, boolean z) {
        ImageView d2 = d();
        if (d2 == null) {
            return;
        }
        if (f2 < this.q0 || f2 > this.s0) {
            uk.co.senab.photoview.g.a.a().e(Y0, "Scale must be within the range of minScale and maxScale");
        } else if (z) {
            d2.post(new d(getScale(), f2, f3, f4));
        } else {
            this.B0.setScale(f2, f2, f3, f4);
            j();
        }
    }

    public void a(Interpolator interpolator) {
        this.o0 = interpolator;
    }

    @Override // uk.co.senab.photoview.d
    public void a(Matrix matrix) {
        matrix.set(m());
    }

    private float a(Matrix matrix, int i2) {
        matrix.getValues(this.D0);
        return this.D0[i2];
    }

    private void a(Drawable drawable) {
        ImageView d2 = d();
        if (d2 != null && drawable != null) {
            float b2 = b(d2);
            float a2 = a(d2);
            int intrinsicWidth = drawable.getIntrinsicWidth();
            int intrinsicHeight = drawable.getIntrinsicHeight();
            this.z0.reset();
            float f2 = intrinsicWidth;
            float f3 = b2 / f2;
            float f4 = intrinsicHeight;
            float f5 = a2 / f4;
            ImageView.ScaleType scaleType = this.T0;
            if (scaleType == ImageView.ScaleType.CENTER) {
                this.z0.postTranslate((b2 - f2) / 2.0f, (a2 - f4) / 2.0f);
            } else if (scaleType == ImageView.ScaleType.CENTER_CROP) {
                float max = Math.max(f3, f5);
                this.z0.postScale(max, max);
                this.z0.postTranslate((b2 - (f2 * max)) / 2.0f, (a2 - (f4 * max)) / 2.0f);
            } else if (scaleType == ImageView.ScaleType.CENTER_INSIDE) {
                float min = Math.min(1.0f, Math.min(f3, f5));
                this.z0.postScale(min, min);
                this.z0.postTranslate((b2 - (f2 * min)) / 2.0f, (a2 - (f4 * min)) / 2.0f);
            } else {
                RectF rectF = new RectF(0.0f, 0.0f, f2, f4);
                RectF rectF2 = new RectF(0.0f, 0.0f, b2, a2);
                if (((int) this.R0) % 180 != 0) {
                    rectF = new RectF(0.0f, 0.0f, f4, f2);
                }
                int i2 = c.f10738a[this.T0.ordinal()];
                if (i2 == 2) {
                    this.z0.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.START);
                } else if (i2 == 3) {
                    this.z0.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.END);
                } else if (i2 == 4) {
                    this.z0.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.CENTER);
                } else if (i2 == 5) {
                    this.z0.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.FILL);
                }
            }
            n();
        }
    }

    private int a(ImageView imageView) {
        if (imageView == null) {
            return 0;
        }
        return (imageView.getHeight() - imageView.getPaddingTop()) - imageView.getPaddingBottom();
    }
}
