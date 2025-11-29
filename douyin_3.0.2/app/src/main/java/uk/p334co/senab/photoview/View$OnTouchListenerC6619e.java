package uk.p334co.senab.photoview;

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
import androidx.core.view.MotionEventCompat;
import java.lang.ref.WeakReference;
import uk.p334co.senab.photoview.p335a.AbstractC6616g;
import uk.p334co.senab.photoview.p335a.IRotateListener;
import uk.p334co.senab.photoview.p335a.RotateGestureDetector;
import uk.p334co.senab.photoview.p335a.VersionedGestureDetector;
import uk.p334co.senab.photoview.p336b.AbstractC6618b;
import uk.p334co.senab.photoview.p336b.LogManager;
import uk.p334co.senab.photoview.p337c.ScrollerProxy;

/* compiled from: PhotoViewAttacher.java */
/* renamed from: uk.co.senab.photoview.e */
/* loaded from: classes2.dex */
public class View$OnTouchListenerC6619e implements View.OnTouchListener, ViewTreeObserver.OnGlobalLayoutListener, AbstractC6616g, IPhotoView {

    /* renamed from: i */
    private static final int f34581i = -1;

    /* renamed from: j */
    private static final int f34582j = 0;

    /* renamed from: k */
    private static final int f34583k = 1;

    /* renamed from: l */
    private static final int f34584l = 2;

    /* renamed from: A */
    private final float[] f34586A;

    /* renamed from: B */
    private AbstractC6625c f34587B;

    /* renamed from: C */
    private AbstractC6626d f34588C;

    /* renamed from: D */
    private AbstractC6630h f34589D;

    /* renamed from: E */
    private View.OnLongClickListener f34590E;

    /* renamed from: F */
    private AbstractC6628f f34591F;

    /* renamed from: G */
    private AbstractC6627e f34592G;

    /* renamed from: H */
    private AbstractC6629g f34593H;

    /* renamed from: I */
    private int f34594I;

    /* renamed from: J */
    private int f34595J;

    /* renamed from: K */
    private int f34596K;

    /* renamed from: L */
    private int f34597L;

    /* renamed from: M */
    private RunnableC6624b f34598M;

    /* renamed from: N */
    private int f34599N;

    /* renamed from: O */
    private float f34600O;

    /* renamed from: P */
    private boolean f34601P;

    /* renamed from: Q */
    private ImageView.ScaleType f34602Q;

    /* renamed from: R */
    private boolean f34603R;

    /* renamed from: S */
    private boolean f34604S;

    /* renamed from: T */
    private boolean f34605T;

    /* renamed from: U */
    private RunnableC6631i f34606U;

    /* renamed from: g */
    private Interpolator f34607g;

    /* renamed from: h */
    private int f34608h;

    /* renamed from: n */
    private float f34609n;

    /* renamed from: o */
    private float f34610o;

    /* renamed from: p */
    private float f34611p;

    /* renamed from: q */
    private boolean f34612q;

    /* renamed from: r */
    private boolean f34613r;

    /* renamed from: s */
    private WeakReference<ImageView> f34614s;

    /* renamed from: t */
    private GestureDetector f34615t;

    /* renamed from: u */
    private uk.p334co.senab.photoview.p335a.GestureDetector f34616u;

    /* renamed from: v */
    private RotateGestureDetector f34617v;

    /* renamed from: w */
    private final Matrix f34618w;

    /* renamed from: x */
    private final Matrix f34619x;

    /* renamed from: y */
    private final Matrix f34620y;

    /* renamed from: z */
    private final RectF f34621z;

    /* renamed from: e */
    private static final String f34579e = "PhotoViewAttacher";

    /* renamed from: f */
    private static final boolean f34580f = Log.isLoggable(f34579e, 3);

    /* renamed from: m */
    private static int f34585m = 1;

    /* compiled from: PhotoViewAttacher.java */
    /* renamed from: uk.co.senab.photoview.e$c */
    /* loaded from: classes2.dex */
    public interface AbstractC6625c {
        /* renamed from: a */
        void m7a(RectF rectF);
    }

    /* compiled from: PhotoViewAttacher.java */
    /* renamed from: uk.co.senab.photoview.e$d */
    /* loaded from: classes2.dex */
    public interface AbstractC6626d {
        /* renamed from: a */
        void m6a();

        /* renamed from: a */
        void m5a(View view, float f, float f2);
    }

    /* compiled from: PhotoViewAttacher.java */
    /* renamed from: uk.co.senab.photoview.e$e */
    /* loaded from: classes2.dex */
    public interface AbstractC6627e {
        /* renamed from: a */
        void m4a(int i);
    }

    /* compiled from: PhotoViewAttacher.java */
    /* renamed from: uk.co.senab.photoview.e$f */
    /* loaded from: classes2.dex */
    public interface AbstractC6628f {
        /* renamed from: a */
        void m3a(float f, float f2, float f3);
    }

    /* compiled from: PhotoViewAttacher.java */
    /* renamed from: uk.co.senab.photoview.e$g */
    /* loaded from: classes2.dex */
    public interface AbstractC6629g {
        /* renamed from: a */
        boolean m2a(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2);
    }

    /* compiled from: PhotoViewAttacher.java */
    /* renamed from: uk.co.senab.photoview.e$h */
    /* loaded from: classes2.dex */
    public interface AbstractC6630h {
        /* renamed from: a */
        void m1a(View view, float f, float f2);
    }

    @Override // uk.p334co.senab.photoview.IPhotoView
    public IPhotoView getIPhotoViewImplementation() {
        return this;
    }

    /* renamed from: c */
    private static void m39c(float f, float f2, float f3) {
        if (f >= f2) {
            throw new IllegalArgumentException("Minimum zoom has to be less than Medium zoom. Call setMinimumZoom() with a more appropriate value");
        } else if (f2 >= f3) {
            throw new IllegalArgumentException("Medium zoom has to be less than Maximum zoom. Call setMaximumZoom() with a more appropriate value");
        }
    }

    /* renamed from: a */
    private static boolean m52a(ImageView imageView) {
        return (imageView == null || imageView.getDrawable() == null) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: PhotoViewAttacher.java */
    /* renamed from: uk.co.senab.photoview.e$3 */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class C66223 {

        /* renamed from: a */
        static final /* synthetic */ int[] f34624a = new int[ImageView.ScaleType.values().length];

        static {
            try {
                f34624a[ImageView.ScaleType.MATRIX.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f34624a[ImageView.ScaleType.FIT_START.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f34624a[ImageView.ScaleType.FIT_END.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f34624a[ImageView.ScaleType.FIT_CENTER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f34624a[ImageView.ScaleType.FIT_XY.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* renamed from: a */
    private static boolean m53a(ImageView.ScaleType scaleType) {
        if (scaleType == null) {
            return false;
        }
        if (C66223.f34624a[scaleType.ordinal()] != 1) {
            return true;
        }
        throw new IllegalArgumentException(scaleType.name() + " is not supported in PhotoView");
    }

    /* renamed from: b */
    private static void m43b(ImageView imageView) {
        if (imageView != null && !(imageView instanceof IPhotoView) && !ImageView.ScaleType.MATRIX.equals(imageView.getScaleType())) {
            imageView.setScaleType(ImageView.ScaleType.MATRIX);
        }
    }

    public View$OnTouchListenerC6619e(ImageView imageView) {
        this(imageView, true);
    }

    public View$OnTouchListenerC6619e(ImageView imageView, boolean z) {
        this.f34607g = new AccelerateDecelerateInterpolator();
        this.f34608h = 200;
        this.f34609n = 1.0f;
        this.f34610o = 1.75f;
        this.f34611p = 3.0f;
        this.f34612q = true;
        this.f34613r = false;
        this.f34618w = new Matrix();
        this.f34619x = new Matrix();
        this.f34620y = new Matrix();
        this.f34621z = new RectF();
        this.f34586A = new float[9];
        this.f34599N = 2;
        this.f34602Q = ImageView.ScaleType.FIT_CENTER;
        this.f34614s = new WeakReference<>(imageView);
        imageView.setDrawingCacheEnabled(true);
        imageView.setOnTouchListener(this);
        ViewTreeObserver viewTreeObserver = imageView.getViewTreeObserver();
        if (viewTreeObserver != null) {
            viewTreeObserver.addOnGlobalLayoutListener(this);
        }
        m43b(imageView);
        if (!imageView.isInEditMode()) {
            this.f34616u = VersionedGestureDetector.m90a(imageView.getContext(), this);
            this.f34615t = new GestureDetector(imageView.getContext(), new GestureDetector.SimpleOnGestureListener() { // from class: uk.co.senab.photoview.e.1
                @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
                public void onLongPress(MotionEvent motionEvent) {
                    if (View$OnTouchListenerC6619e.this.f34590E != null) {
                        View$OnTouchListenerC6619e.this.f34590E.onLongClick(View$OnTouchListenerC6619e.this.m40c());
                    }
                }

                @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
                public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
                    if (View$OnTouchListenerC6619e.this.f34593H == null || View$OnTouchListenerC6619e.this.getScale() > 1.0f || MotionEventCompat.m34647c(motionEvent) > View$OnTouchListenerC6619e.f34585m || MotionEventCompat.m34647c(motionEvent2) > View$OnTouchListenerC6619e.f34585m) {
                        return false;
                    }
                    return View$OnTouchListenerC6619e.this.f34593H.m2a(motionEvent, motionEvent2, f, f2);
                }
            });
            m22i();
            this.f34615t.setOnDoubleTapListener(new DefaultOnDoubleTapListener(this));
            this.f34600O = 0.0f;
            setZoomable(z);
        }
    }

    /* renamed from: i */
    private void m22i() {
        if (this.f34617v == null) {
            this.f34617v = new RotateGestureDetector();
            this.f34617v.m92a(new IRotateListener() { // from class: uk.co.senab.photoview.e.2
                @Override // uk.p334co.senab.photoview.p335a.IRotateListener
                /* renamed from: a */
                public void mo11a(int i, int i2, int i3) {
                    if (View$OnTouchListenerC6619e.this.f34606U != null && View$OnTouchListenerC6619e.this.f34605T) {
                        View$OnTouchListenerC6619e.this.m40c().removeCallbacks(View$OnTouchListenerC6619e.this.f34606U);
                    }
                    View$OnTouchListenerC6619e.this.f34620y.postRotate(i, i2, i3);
                    if (View$OnTouchListenerC6619e.this.f34592G != null) {
                        View$OnTouchListenerC6619e.this.f34592G.m4a(i);
                    }
                    View$OnTouchListenerC6619e.this.m16l();
                }

                @Override // uk.p334co.senab.photoview.p335a.IRotateListener
                /* renamed from: a */
                public void mo12a(int i, int i2) {
                    if (View$OnTouchListenerC6619e.this.f34604S) {
                        float[] fArr = new float[9];
                        View$OnTouchListenerC6619e.this.f34620y.getValues(fArr);
                        int round = (int) Math.round(Math.atan2(fArr[1], fArr[0]) * 57.29577951308232d);
                        int i3 = round <= 0 ? -round : 360 - round;
                        View$OnTouchListenerC6619e eVar = View$OnTouchListenerC6619e.this;
                        eVar.f34606U = new RunnableC6631i(i3, i, i2);
                        View$OnTouchListenerC6619e.this.m40c().post(View$OnTouchListenerC6619e.this.f34606U);
                    }
                }
            });
        }
    }

    @Override // uk.p334co.senab.photoview.IPhotoView
    public void setOnDoubleTapListener(GestureDetector.OnDoubleTapListener onDoubleTapListener) {
        if (onDoubleTapListener != null) {
            this.f34615t.setOnDoubleTapListener(onDoubleTapListener);
        } else {
            this.f34615t.setOnDoubleTapListener(new DefaultOnDoubleTapListener(this));
        }
    }

    @Override // uk.p334co.senab.photoview.IPhotoView
    public void setOnScaleChangeListener(AbstractC6628f fVar) {
        this.f34591F = fVar;
    }

    @Override // uk.p334co.senab.photoview.IPhotoView
    public void setOnSingleFlingListener(AbstractC6629g gVar) {
        this.f34593H = gVar;
    }

    /* renamed from: a */
    public void m47a(boolean z) {
        this.f34603R = z;
    }

    /* renamed from: b */
    public void m41b(boolean z) {
        this.f34604S = z;
    }

    @Override // uk.p334co.senab.photoview.IPhotoView
    /* renamed from: a */
    public boolean mo64a() {
        return this.f34601P;
    }

    /* renamed from: b */
    public void m46b() {
        WeakReference<ImageView> weakReference = this.f34614s;
        if (weakReference != null) {
            ImageView imageView = weakReference.get();
            if (imageView != null) {
                ViewTreeObserver viewTreeObserver = imageView.getViewTreeObserver();
                if (viewTreeObserver != null && viewTreeObserver.isAlive()) {
                    viewTreeObserver.removeGlobalOnLayoutListener(this);
                }
                imageView.setOnTouchListener(null);
                m18k();
            }
            GestureDetector gestureDetector = this.f34615t;
            if (gestureDetector != null) {
                gestureDetector.setOnDoubleTapListener(null);
            }
            RotateGestureDetector hVar = this.f34617v;
            if (hVar != null) {
                hVar.m92a((IRotateListener) null);
            }
            this.f34587B = null;
            this.f34588C = null;
            this.f34589D = null;
            this.f34592G = null;
            this.f34614s = null;
        }
    }

    @Override // uk.p334co.senab.photoview.IPhotoView
    public RectF getDisplayRect() {
        m14n();
        return m34d(m20j());
    }

    @Override // uk.p334co.senab.photoview.IPhotoView
    /* renamed from: a */
    public boolean mo57a(Matrix matrix) {
        if (matrix != null) {
            ImageView c = m40c();
            if (c == null || c.getDrawable() == null) {
                return false;
            }
            this.f34620y.set(matrix);
            m30e(m20j());
            m14n();
            return true;
        }
        throw new IllegalArgumentException("Matrix cannot be null");
    }

    /* renamed from: a */
    public void m63a(float f) {
        this.f34600O = f % 360.0f;
        m31e();
        setRotationBy(this.f34600O);
        m16l();
    }

    @Override // uk.p334co.senab.photoview.IPhotoView
    public void setRotationTo(float f) {
        this.f34620y.setRotate(f % 360.0f);
        m16l();
    }

    @Override // uk.p334co.senab.photoview.IPhotoView
    public void setRotationBy(float f) {
        this.f34620y.postRotate(f % 360.0f);
        m16l();
    }

    /* renamed from: c */
    public ImageView m40c() {
        WeakReference<ImageView> weakReference = this.f34614s;
        ImageView imageView = weakReference != null ? weakReference.get() : null;
        if (imageView == null) {
            m46b();
            LogManager.m84a().mo78c(f34579e, "ImageView no longer exists. You should not use this PhotoViewAttacher any more.");
        }
        return imageView;
    }

    @Override // uk.p334co.senab.photoview.IPhotoView
    public float getMinimumScale() {
        return this.f34609n;
    }

    @Override // uk.p334co.senab.photoview.IPhotoView
    public float getMediumScale() {
        return this.f34610o;
    }

    @Override // uk.p334co.senab.photoview.IPhotoView
    public float getMaximumScale() {
        return this.f34611p;
    }

    @Override // uk.p334co.senab.photoview.IPhotoView
    public float getScale() {
        return (float) Math.sqrt(((float) Math.pow(m56a(this.f34620y, 0), 2.0d)) + ((float) Math.pow(m56a(this.f34620y, 3), 2.0d)));
    }

    @Override // uk.p334co.senab.photoview.IPhotoView
    public ImageView.ScaleType getScaleType() {
        return this.f34602Q;
    }

    @Override // uk.p334co.senab.photoview.p335a.AbstractC6616g
    /* renamed from: a */
    public void mo62a(float f, float f2) {
        if (!this.f34616u.mo100a()) {
            if (f34580f) {
                LogManager.m84a().mo80b(f34579e, String.format("onDrag: dx: %.2f. dy: %.2f", Float.valueOf(f), Float.valueOf(f2)));
            }
            ImageView c = m40c();
            this.f34620y.postTranslate(f, f2);
            m16l();
            ViewParent parent = c.getParent();
            if (this.f34612q && !this.f34616u.mo100a() && !this.f34613r) {
                int i = this.f34599N;
                if ((i == 2 || ((i == 0 && f >= 1.0f) || (this.f34599N == 1 && f <= -1.0f))) && parent != null) {
                    parent.requestDisallowInterceptTouchEvent(false);
                }
            } else if (parent != null) {
                parent.requestDisallowInterceptTouchEvent(true);
            }
        }
    }

    @Override // uk.p334co.senab.photoview.p335a.AbstractC6616g
    /* renamed from: a */
    public void mo60a(float f, float f2, float f3, float f4) {
        if (f34580f) {
            AbstractC6618b a = LogManager.m84a();
            a.mo80b(f34579e, "onFling. sX: " + f + " sY: " + f2 + " Vx: " + f3 + " Vy: " + f4);
        }
        ImageView c = m40c();
        this.f34598M = new RunnableC6624b(c.getContext());
        this.f34598M.m8a(m37c(c), m33d(c), (int) f3, (int) f4);
        c.post(this.f34598M);
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        ImageView c = m40c();
        if (c == null) {
            return;
        }
        if (this.f34601P) {
            int top2 = c.getTop();
            int right = c.getRight();
            int bottom = c.getBottom();
            int left = c.getLeft();
            if (top2 != this.f34594I || bottom != this.f34596K || left != this.f34597L || right != this.f34595J) {
                m55a(c.getDrawable());
                this.f34594I = top2;
                this.f34595J = right;
                this.f34596K = bottom;
                this.f34597L = left;
                return;
            }
            return;
        }
        m55a(c.getDrawable());
    }

    @Override // uk.p334co.senab.photoview.p335a.AbstractC6616g
    /* renamed from: b */
    public void mo45b(float f, float f2, float f3) {
        if (f34580f) {
            LogManager.m84a().mo80b(f34579e, String.format("onScale: scale: %.2f. fX: %.2f. fY: %.2f", Float.valueOf(f), Float.valueOf(f2), Float.valueOf(f3)));
        }
        if (getScale() >= this.f34611p && f >= 1.0f) {
            return;
        }
        if (getScale() > this.f34609n || f > 1.0f) {
            AbstractC6628f fVar = this.f34591F;
            if (fVar != null) {
                fVar.m3a(f, f2, f3);
            }
            this.f34620y.postScale(f, f, f2, f3);
            m16l();
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:55:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    @Override // android.view.View.OnTouchListener
    @android.annotation.SuppressLint({"ClickableViewAccessibility"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouch(android.view.View r11, android.view.MotionEvent r12) {
        /*
            r10 = this;
            boolean r0 = r10.f34601P
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L_0x00c6
            r0 = r11
            android.widget.ImageView r0 = (android.widget.ImageView) r0
            boolean r0 = m52a(r0)
            if (r0 == 0) goto L_0x00c6
            android.view.ViewParent r0 = r11.getParent()
            int r3 = r12.getAction()
            r4 = 3
            if (r3 == r4) goto L_0x0033
            switch(r3) {
                case 0: goto L_0x001e;
                case 1: goto L_0x0033;
                default: goto L_0x001d;
            }
        L_0x001d:
            goto L_0x005d
        L_0x001e:
            if (r0 == 0) goto L_0x0024
            r0.requestDisallowInterceptTouchEvent(r2)
            goto L_0x002f
        L_0x0024:
            uk.co.senab.photoview.b.b r11 = uk.p334co.senab.photoview.p336b.LogManager.m84a()
            java.lang.String r0 = "PhotoViewAttacher"
            java.lang.String r3 = "onTouch getParent() returned null"
            r11.mo78c(r0, r3)
        L_0x002f:
            r10.m18k()
            goto L_0x005d
        L_0x0033:
            float r0 = r10.getScale()
            float r3 = r10.f34609n
            int r0 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r0 >= 0) goto L_0x005d
            android.graphics.RectF r0 = r10.getDisplayRect()
            if (r0 == 0) goto L_0x005d
            uk.co.senab.photoview.e$a r9 = new uk.co.senab.photoview.e$a
            float r5 = r10.getScale()
            float r6 = r10.f34609n
            float r7 = r0.centerX()
            float r8 = r0.centerY()
            r3 = r9
            r4 = r10
            r3.<init>(r5, r6, r7, r8)
            r11.post(r9)
            r11 = 1
            goto L_0x005e
        L_0x005d:
            r11 = 0
        L_0x005e:
            boolean r0 = r10.f34603R
            if (r0 == 0) goto L_0x006e
            int r0 = r12.getPointerCount()
            r3 = 2
            if (r0 != r3) goto L_0x006e
            uk.co.senab.photoview.a.h r0 = r10.f34617v
            r0.mo93a(r12)
        L_0x006e:
            uk.co.senab.photoview.a.h r0 = r10.f34617v
            boolean r0 = r0.mo96a()
            uk.co.senab.photoview.a.d r3 = r10.f34616u
            if (r3 == 0) goto L_0x00ba
            boolean r11 = r3.mo100a()
            uk.co.senab.photoview.a.d r3 = r10.f34616u
            boolean r3 = r3.mo98b()
            uk.co.senab.photoview.a.d r4 = r10.f34616u
            boolean r4 = r4.mo97c(r12)
            if (r11 != 0) goto L_0x0094
            uk.co.senab.photoview.a.d r11 = r10.f34616u
            boolean r11 = r11.mo100a()
            if (r11 != 0) goto L_0x0094
            r11 = 1
            goto L_0x0095
        L_0x0094:
            r11 = 0
        L_0x0095:
            if (r3 != 0) goto L_0x00a1
            uk.co.senab.photoview.a.d r3 = r10.f34616u
            boolean r3 = r3.mo98b()
            if (r3 != 0) goto L_0x00a1
            r3 = 1
            goto L_0x00a2
        L_0x00a1:
            r3 = 0
        L_0x00a2:
            if (r0 != 0) goto L_0x00ae
            uk.co.senab.photoview.a.h r0 = r10.f34617v
            boolean r0 = r0.mo96a()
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
            r10.f34613r = r1
            r1 = r4
            goto L_0x00bb
        L_0x00ba:
            r1 = r11
        L_0x00bb:
            android.view.GestureDetector r11 = r10.f34615t
            if (r11 == 0) goto L_0x00c6
            boolean r11 = r11.onTouchEvent(r12)
            if (r11 == 0) goto L_0x00c6
            r1 = 1
        L_0x00c6:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: uk.p334co.senab.photoview.View$OnTouchListenerC6619e.onTouch(android.view.View, android.view.MotionEvent):boolean");
    }

    @Override // uk.p334co.senab.photoview.IPhotoView
    public void setAllowParentInterceptOnEdge(boolean z) {
        this.f34612q = z;
    }

    @Override // uk.p334co.senab.photoview.IPhotoView
    public void setMinimumScale(float f) {
        m39c(f, this.f34610o, this.f34611p);
        this.f34609n = f;
    }

    @Override // uk.p334co.senab.photoview.IPhotoView
    public void setMediumScale(float f) {
        m39c(this.f34609n, f, this.f34611p);
        this.f34610o = f;
    }

    @Override // uk.p334co.senab.photoview.IPhotoView
    public void setMaximumScale(float f) {
        m39c(this.f34609n, this.f34610o, f);
        this.f34611p = f;
    }

    @Override // uk.p334co.senab.photoview.IPhotoView
    /* renamed from: a */
    public void mo61a(float f, float f2, float f3) {
        m39c(f, f2, f3);
        this.f34609n = f;
        this.f34610o = f2;
        this.f34611p = f3;
    }

    @Override // uk.p334co.senab.photoview.IPhotoView
    public void setOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        this.f34590E = onLongClickListener;
    }

    @Override // uk.p334co.senab.photoview.IPhotoView
    public void setOnMatrixChangeListener(AbstractC6625c cVar) {
        this.f34587B = cVar;
    }

    @Override // uk.p334co.senab.photoview.IPhotoView
    public void setOnPhotoTapListener(AbstractC6626d dVar) {
        this.f34588C = dVar;
    }

    @Override // uk.p334co.senab.photoview.IPhotoView
    public void setOnRotateListener(AbstractC6627e eVar) {
        this.f34592G = eVar;
    }

    @Override // uk.p334co.senab.photoview.IPhotoView
    public AbstractC6630h getOnViewTapListener() {
        return this.f34589D;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Nullable
    /* renamed from: d */
    public AbstractC6626d m35d() {
        return this.f34588C;
    }

    @Override // uk.p334co.senab.photoview.IPhotoView
    public void setOnViewTapListener(AbstractC6630h hVar) {
        this.f34589D = hVar;
    }

    @Override // uk.p334co.senab.photoview.IPhotoView
    public void setScale(float f) {
        mo58a(f, false);
    }

    @Override // uk.p334co.senab.photoview.IPhotoView
    /* renamed from: a */
    public void mo58a(float f, boolean z) {
        ImageView c = m40c();
        if (c != null) {
            mo59a(f, c.getRight() / 2, c.getBottom() / 2, z);
        }
    }

    @Override // uk.p334co.senab.photoview.IPhotoView
    /* renamed from: a */
    public void mo59a(float f, float f2, float f3, boolean z) {
        ImageView c = m40c();
        if (c == null) {
            return;
        }
        if (f < this.f34609n || f > this.f34611p) {
            LogManager.m84a().mo78c(f34579e, "Scale must be within the range of minScale and maxScale");
        } else if (z) {
            c.post(new RunnableC6623a(getScale(), f, f2, f3));
        } else {
            this.f34620y.setScale(f, f, f2, f3);
            m16l();
        }
    }

    /* renamed from: a */
    public void m54a(Interpolator interpolator) {
        this.f34607g = interpolator;
    }

    @Override // uk.p334co.senab.photoview.IPhotoView
    public void setScaleType(ImageView.ScaleType scaleType) {
        if (m53a(scaleType) && scaleType != this.f34602Q) {
            this.f34602Q = scaleType;
            m31e();
        }
    }

    @Override // uk.p334co.senab.photoview.IPhotoView
    public void setZoomable(boolean z) {
        this.f34601P = z;
        m31e();
    }

    /* renamed from: e */
    public void m31e() {
        ImageView c = m40c();
        if (c == null) {
            return;
        }
        if (this.f34601P) {
            m43b(c);
            m55a(c.getDrawable());
            return;
        }
        m13o();
    }

    @Override // uk.p334co.senab.photoview.IPhotoView
    /* renamed from: b */
    public void mo44b(Matrix matrix) {
        matrix.set(m20j());
    }

    /* renamed from: c */
    public void m38c(Matrix matrix) {
        matrix.set(this.f34620y);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: j */
    public Matrix m20j() {
        this.f34619x.set(this.f34618w);
        this.f34619x.postConcat(this.f34620y);
        return this.f34619x;
    }

    /* renamed from: k */
    private void m18k() {
        RunnableC6624b bVar = this.f34598M;
        if (bVar != null) {
            bVar.m9a();
            this.f34598M = null;
        }
    }

    /* renamed from: f */
    public Matrix m28f() {
        return this.f34619x;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: l */
    public void m16l() {
        if (m14n()) {
            m30e(m20j());
        }
    }

    /* renamed from: m */
    private void m15m() {
        ImageView c = m40c();
        if (c != null && !(c instanceof IPhotoView) && !ImageView.ScaleType.MATRIX.equals(c.getScaleType())) {
            throw new IllegalStateException("The ImageView's ScaleType has been changed since attaching a PhotoViewAttacher. You should call setScaleType on the PhotoViewAttacher instead of on the ImageView");
        }
    }

    /* renamed from: n */
    private boolean m14n() {
        RectF d;
        float f;
        ImageView c = m40c();
        if (c == null || (d = m34d(m20j())) == null) {
            return false;
        }
        float height = d.height();
        float width = d.width();
        float d2 = m33d(c);
        float f2 = 0.0f;
        if (height <= d2) {
            switch (C66223.f34624a[this.f34602Q.ordinal()]) {
                case 2:
                    f = -d.top;
                    break;
                case 3:
                    f = (d2 - height) - d.top;
                    break;
                default:
                    f = ((d2 - height) / 2.0f) - d.top;
                    break;
            }
        } else if (d.top > 0.0f) {
            f = -d.top;
        } else {
            f = d.bottom < d2 ? d2 - d.bottom : 0.0f;
        }
        float c2 = m37c(c);
        if (width <= c2) {
            switch (C66223.f34624a[this.f34602Q.ordinal()]) {
                case 2:
                    f2 = -d.left;
                    break;
                case 3:
                    f2 = (c2 - width) - d.left;
                    break;
                default:
                    f2 = ((c2 - width) / 2.0f) - d.left;
                    break;
            }
            this.f34599N = 2;
        } else if (d.left > 0.0f) {
            this.f34599N = 0;
            f2 = -d.left;
        } else if (d.right < c2) {
            f2 = c2 - d.right;
            this.f34599N = 1;
        } else {
            this.f34599N = -1;
        }
        this.f34620y.postTranslate(f2, f);
        return true;
    }

    /* renamed from: d */
    private RectF m34d(Matrix matrix) {
        Drawable drawable;
        ImageView c = m40c();
        if (c == null || (drawable = c.getDrawable()) == null) {
            return null;
        }
        this.f34621z.set(0.0f, 0.0f, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
        matrix.mapRect(this.f34621z);
        return this.f34621z;
    }

    @Override // uk.p334co.senab.photoview.IPhotoView
    public Bitmap getVisibleRectangleBitmap() {
        ImageView c = m40c();
        if (c == null) {
            return null;
        }
        return c.getDrawingCache();
    }

    @Override // uk.p334co.senab.photoview.IPhotoView
    public void setZoomTransitionDuration(int i) {
        if (i < 0) {
            i = 200;
        }
        this.f34608h = i;
    }

    /* renamed from: a */
    private float m56a(Matrix matrix, int i) {
        matrix.getValues(this.f34586A);
        return this.f34586A[i];
    }

    /* renamed from: o */
    private void m13o() {
        this.f34620y.reset();
        setRotationBy(this.f34600O);
        m30e(m20j());
        m14n();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public void m30e(Matrix matrix) {
        RectF d;
        ImageView c = m40c();
        if (c != null) {
            m15m();
            c.setImageMatrix(matrix);
            if (this.f34587B != null && (d = m34d(matrix)) != null) {
                this.f34587B.m7a(d);
            }
        }
    }

    /* renamed from: a */
    private void m55a(Drawable drawable) {
        ImageView c = m40c();
        if (c != null && drawable != null) {
            float c2 = m37c(c);
            float d = m33d(c);
            int intrinsicWidth = drawable.getIntrinsicWidth();
            int intrinsicHeight = drawable.getIntrinsicHeight();
            this.f34618w.reset();
            float f = intrinsicWidth;
            float f2 = c2 / f;
            float f3 = intrinsicHeight;
            float f4 = d / f3;
            if (this.f34602Q != ImageView.ScaleType.CENTER) {
                if (this.f34602Q != ImageView.ScaleType.CENTER_CROP) {
                    if (this.f34602Q != ImageView.ScaleType.CENTER_INSIDE) {
                        RectF rectF = new RectF(0.0f, 0.0f, f, f3);
                        RectF rectF2 = new RectF(0.0f, 0.0f, c2, d);
                        if (((int) this.f34600O) % 180 != 0) {
                            rectF = new RectF(0.0f, 0.0f, f3, f);
                        }
                        switch (C66223.f34624a[this.f34602Q.ordinal()]) {
                            case 2:
                                this.f34618w.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.START);
                                break;
                            case 3:
                                this.f34618w.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.END);
                                break;
                            case 4:
                                this.f34618w.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.CENTER);
                                break;
                            case 5:
                                this.f34618w.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.FILL);
                                break;
                        }
                    } else {
                        float min = Math.min(1.0f, Math.min(f2, f4));
                        this.f34618w.postScale(min, min);
                        this.f34618w.postTranslate((c2 - (f * min)) / 2.0f, (d - (f3 * min)) / 2.0f);
                    }
                } else {
                    float max = Math.max(f2, f4);
                    this.f34618w.postScale(max, max);
                    this.f34618w.postTranslate((c2 - (f * max)) / 2.0f, (d - (f3 * max)) / 2.0f);
                }
            } else {
                this.f34618w.postTranslate((c2 - f) / 2.0f, (d - f3) / 2.0f);
            }
            m13o();
        }
    }

    /* renamed from: c */
    private int m37c(ImageView imageView) {
        if (imageView == null) {
            return 0;
        }
        return (imageView.getWidth() - imageView.getPaddingLeft()) - imageView.getPaddingRight();
    }

    /* renamed from: d */
    private int m33d(ImageView imageView) {
        if (imageView == null) {
            return 0;
        }
        return (imageView.getHeight() - imageView.getPaddingTop()) - imageView.getPaddingBottom();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: PhotoViewAttacher.java */
    /* renamed from: uk.co.senab.photoview.e$a */
    /* loaded from: classes2.dex */
    public class RunnableC6623a implements Runnable {

        /* renamed from: b */
        private final float f34626b;

        /* renamed from: c */
        private final float f34627c;

        /* renamed from: d */
        private final long f34628d = System.currentTimeMillis();

        /* renamed from: e */
        private final float f34629e;

        /* renamed from: f */
        private final float f34630f;

        public RunnableC6623a(float f, float f2, float f3, float f4) {
            this.f34626b = f3;
            this.f34627c = f4;
            this.f34629e = f;
            this.f34630f = f2;
        }

        @Override // java.lang.Runnable
        public void run() {
            ImageView c = View$OnTouchListenerC6619e.this.m40c();
            if (c != null) {
                float a = m10a();
                float f = this.f34629e;
                View$OnTouchListenerC6619e.this.mo45b((f + ((this.f34630f - f) * a)) / View$OnTouchListenerC6619e.this.getScale(), this.f34626b, this.f34627c);
                if (a < 1.0f) {
                    C6617b.m88a(c, this);
                }
            }
        }

        /* renamed from: a */
        private float m10a() {
            return View$OnTouchListenerC6619e.this.f34607g.getInterpolation(Math.min(1.0f, (((float) (System.currentTimeMillis() - this.f34628d)) * 1.0f) / View$OnTouchListenerC6619e.this.f34608h));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: PhotoViewAttacher.java */
    /* renamed from: uk.co.senab.photoview.e$b */
    /* loaded from: classes2.dex */
    public class RunnableC6624b implements Runnable {

        /* renamed from: b */
        private final ScrollerProxy f34632b;

        /* renamed from: c */
        private int f34633c;

        /* renamed from: d */
        private int f34634d;

        public RunnableC6624b(Context context) {
            this.f34632b = ScrollerProxy.m69a(context);
        }

        /* renamed from: a */
        public void m9a() {
            if (View$OnTouchListenerC6619e.f34580f) {
                LogManager.m84a().mo80b(View$OnTouchListenerC6619e.f34579e, "Cancel Fling");
            }
            this.f34632b.mo68a(true);
        }

        /* renamed from: a */
        public void m8a(int i, int i2, int i3, int i4) {
            int i5;
            int i6;
            int i7;
            int i8;
            RectF displayRect = View$OnTouchListenerC6619e.this.getDisplayRect();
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
                this.f34633c = round;
                this.f34634d = round2;
                if (View$OnTouchListenerC6619e.f34580f) {
                    LogManager.m84a().mo80b(View$OnTouchListenerC6619e.f34579e, "fling. StartX:" + round + " StartY:" + round2 + " MaxX:" + i5 + " MaxY:" + i7);
                }
                if (round != i5 || round2 != i7) {
                    this.f34632b.mo70a(round, round2, i3, i4, i6, i5, i8, i7, 0, 0);
                }
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            ImageView c;
            if (!this.f34632b.mo67b() && (c = View$OnTouchListenerC6619e.this.m40c()) != null && this.f34632b.mo71a()) {
                int c2 = this.f34632b.mo66c();
                int d = this.f34632b.mo65d();
                if (View$OnTouchListenerC6619e.f34580f) {
                    AbstractC6618b a = LogManager.m84a();
                    a.mo80b(View$OnTouchListenerC6619e.f34579e, "fling run(). CurrentX:" + this.f34633c + " CurrentY:" + this.f34634d + " NewX:" + c2 + " NewY:" + d);
                }
                View$OnTouchListenerC6619e.this.f34620y.postTranslate(this.f34633c - c2, this.f34634d - d);
                View$OnTouchListenerC6619e eVar = View$OnTouchListenerC6619e.this;
                eVar.m30e(eVar.m20j());
                this.f34633c = c2;
                this.f34634d = d;
                C6617b.m88a(c, this);
            }
        }
    }

    /* compiled from: PhotoViewAttacher.java */
    /* renamed from: uk.co.senab.photoview.e$i */
    /* loaded from: classes2.dex */
    private class RunnableC6631i implements Runnable {

        /* renamed from: b */
        private static final int f34635b = 4;

        /* renamed from: c */
        private int f34637c;

        /* renamed from: d */
        private int f34638d;

        /* renamed from: e */
        private int f34639e;

        /* renamed from: f */
        private int f34640f;

        /* renamed from: a */
        private int m0a(int i) {
            float f = i / 45.0f;
            if (f >= 0.0f && f < 1.0f) {
                return 0;
            }
            if (f >= 1.0f && f <= 2.5d) {
                return 90;
            }
            double d = f;
            if (d <= 2.5d || d >= 5.5d) {
                return (d < 5.5d || f > 7.0f) ? 360 : 270;
            }
            return 180;
        }

        RunnableC6631i(int i, int i2, int i3) {
            this.f34637c = i;
            this.f34638d = m0a(i) - this.f34637c;
            this.f34639e = i2;
            this.f34640f = i3;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f34638d == 0) {
                View$OnTouchListenerC6619e.this.f34605T = false;
                return;
            }
            ImageView c = View$OnTouchListenerC6619e.this.m40c();
            if (c == null) {
                View$OnTouchListenerC6619e.this.f34605T = false;
                return;
            }
            View$OnTouchListenerC6619e.this.f34605T = true;
            int i = this.f34638d;
            if (i > 0) {
                if (i >= 4) {
                    View$OnTouchListenerC6619e.this.f34620y.postRotate(4.0f, this.f34639e, this.f34640f);
                    this.f34638d -= 4;
                } else {
                    View$OnTouchListenerC6619e.this.f34620y.postRotate(this.f34638d, this.f34639e, this.f34640f);
                    this.f34638d = 0;
                }
            } else if (i < 0) {
                if (i <= -4) {
                    View$OnTouchListenerC6619e.this.f34620y.postRotate(-4.0f, this.f34639e, this.f34640f);
                    this.f34638d += 4;
                } else {
                    View$OnTouchListenerC6619e.this.f34620y.postRotate(this.f34638d, this.f34639e, this.f34640f);
                    this.f34638d = 0;
                }
            }
            View$OnTouchListenerC6619e.this.m16l();
            C6617b.m88a(c, this);
        }
    }
}
