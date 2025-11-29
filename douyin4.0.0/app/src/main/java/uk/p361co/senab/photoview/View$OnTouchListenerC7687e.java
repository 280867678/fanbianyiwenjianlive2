package uk.p361co.senab.photoview;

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
import uk.p361co.senab.photoview.p362a.AbstractC7684g;
import uk.p361co.senab.photoview.p362a.IRotateListener;
import uk.p361co.senab.photoview.p362a.RotateGestureDetector;
import uk.p361co.senab.photoview.p362a.VersionedGestureDetector;
import uk.p361co.senab.photoview.p363b.AbstractC7686b;
import uk.p361co.senab.photoview.p363b.LogManager;
import uk.p361co.senab.photoview.p364c.ScrollerProxy;

/* compiled from: PhotoViewAttacher.java */
/* renamed from: uk.co.senab.photoview.e */
/* loaded from: classes2.dex */
public class View$OnTouchListenerC7687e implements View.OnTouchListener, ViewTreeObserver.OnGlobalLayoutListener, AbstractC7684g, IPhotoView {

    /* renamed from: i */
    private static final int f38099i = -1;

    /* renamed from: j */
    private static final int f38100j = 0;

    /* renamed from: k */
    private static final int f38101k = 1;

    /* renamed from: l */
    private static final int f38102l = 2;

    /* renamed from: A */
    private final float[] f38104A;

    /* renamed from: B */
    private AbstractC7693c f38105B;

    /* renamed from: C */
    private AbstractC7694d f38106C;

    /* renamed from: D */
    private AbstractC7698h f38107D;

    /* renamed from: E */
    private View.OnLongClickListener f38108E;

    /* renamed from: F */
    private AbstractC7696f f38109F;

    /* renamed from: G */
    private AbstractC7695e f38110G;

    /* renamed from: H */
    private AbstractC7697g f38111H;

    /* renamed from: I */
    private int f38112I;

    /* renamed from: J */
    private int f38113J;

    /* renamed from: K */
    private int f38114K;

    /* renamed from: L */
    private int f38115L;

    /* renamed from: M */
    private RunnableC7692b f38116M;

    /* renamed from: N */
    private int f38117N;

    /* renamed from: O */
    private float f38118O;

    /* renamed from: P */
    private boolean f38119P;

    /* renamed from: Q */
    private ImageView.ScaleType f38120Q;

    /* renamed from: R */
    private boolean f38121R;

    /* renamed from: S */
    private boolean f38122S;

    /* renamed from: T */
    private boolean f38123T;

    /* renamed from: U */
    private RunnableC7699i f38124U;

    /* renamed from: g */
    private Interpolator f38125g;

    /* renamed from: h */
    private int f38126h;

    /* renamed from: n */
    private float f38127n;

    /* renamed from: o */
    private float f38128o;

    /* renamed from: p */
    private float f38129p;

    /* renamed from: q */
    private boolean f38130q;

    /* renamed from: r */
    private boolean f38131r;

    /* renamed from: s */
    private WeakReference<ImageView> f38132s;

    /* renamed from: t */
    private GestureDetector f38133t;

    /* renamed from: u */
    private uk.p361co.senab.photoview.p362a.GestureDetector f38134u;

    /* renamed from: v */
    private RotateGestureDetector f38135v;

    /* renamed from: w */
    private final Matrix f38136w;

    /* renamed from: x */
    private final Matrix f38137x;

    /* renamed from: y */
    private final Matrix f38138y;

    /* renamed from: z */
    private final RectF f38139z;

    /* renamed from: e */
    private static final String f38097e = "PhotoViewAttacher";

    /* renamed from: f */
    private static final boolean f38098f = Log.isLoggable(f38097e, 3);

    /* renamed from: m */
    private static int f38103m = 1;

    /* compiled from: PhotoViewAttacher.java */
    /* renamed from: uk.co.senab.photoview.e$c */
    /* loaded from: classes2.dex */
    public interface AbstractC7693c {
        /* renamed from: a */
        void m7a(RectF rectF);
    }

    /* compiled from: PhotoViewAttacher.java */
    /* renamed from: uk.co.senab.photoview.e$d */
    /* loaded from: classes2.dex */
    public interface AbstractC7694d {
        /* renamed from: a */
        void m6a();

        /* renamed from: a */
        void m5a(View view, float f, float f2);
    }

    /* compiled from: PhotoViewAttacher.java */
    /* renamed from: uk.co.senab.photoview.e$e */
    /* loaded from: classes2.dex */
    public interface AbstractC7695e {
        /* renamed from: a */
        void m4a(int i);
    }

    /* compiled from: PhotoViewAttacher.java */
    /* renamed from: uk.co.senab.photoview.e$f */
    /* loaded from: classes2.dex */
    public interface AbstractC7696f {
        /* renamed from: a */
        void m3a(float f, float f2, float f3);
    }

    /* compiled from: PhotoViewAttacher.java */
    /* renamed from: uk.co.senab.photoview.e$g */
    /* loaded from: classes2.dex */
    public interface AbstractC7697g {
        /* renamed from: a */
        boolean m2a(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2);
    }

    /* compiled from: PhotoViewAttacher.java */
    /* renamed from: uk.co.senab.photoview.e$h */
    /* loaded from: classes2.dex */
    public interface AbstractC7698h {
        /* renamed from: a */
        void m1a(View view, float f, float f2);
    }

    @Override // uk.p361co.senab.photoview.IPhotoView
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
    public static /* synthetic */ class C76903 {

        /* renamed from: a */
        static final /* synthetic */ int[] f38142a = new int[ImageView.ScaleType.values().length];

        static {
            try {
                f38142a[ImageView.ScaleType.MATRIX.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f38142a[ImageView.ScaleType.FIT_START.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f38142a[ImageView.ScaleType.FIT_END.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f38142a[ImageView.ScaleType.FIT_CENTER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f38142a[ImageView.ScaleType.FIT_XY.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* renamed from: a */
    private static boolean m53a(ImageView.ScaleType scaleType) {
        if (scaleType == null) {
            return false;
        }
        if (C76903.f38142a[scaleType.ordinal()] != 1) {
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

    public View$OnTouchListenerC7687e(ImageView imageView) {
        this(imageView, true);
    }

    public View$OnTouchListenerC7687e(ImageView imageView, boolean z) {
        this.f38125g = new AccelerateDecelerateInterpolator();
        this.f38126h = 200;
        this.f38127n = 1.0f;
        this.f38128o = 1.75f;
        this.f38129p = 3.0f;
        this.f38130q = true;
        this.f38131r = false;
        this.f38136w = new Matrix();
        this.f38137x = new Matrix();
        this.f38138y = new Matrix();
        this.f38139z = new RectF();
        this.f38104A = new float[9];
        this.f38117N = 2;
        this.f38120Q = ImageView.ScaleType.FIT_CENTER;
        this.f38132s = new WeakReference<>(imageView);
        imageView.setDrawingCacheEnabled(true);
        imageView.setOnTouchListener(this);
        ViewTreeObserver viewTreeObserver = imageView.getViewTreeObserver();
        if (viewTreeObserver != null) {
            viewTreeObserver.addOnGlobalLayoutListener(this);
        }
        m43b(imageView);
        if (!imageView.isInEditMode()) {
            this.f38134u = VersionedGestureDetector.m90a(imageView.getContext(), this);
            this.f38133t = new GestureDetector(imageView.getContext(), new GestureDetector.SimpleOnGestureListener() { // from class: uk.co.senab.photoview.e.1
                @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
                public void onLongPress(MotionEvent motionEvent) {
                    if (View$OnTouchListenerC7687e.this.f38108E != null) {
                        View$OnTouchListenerC7687e.this.f38108E.onLongClick(View$OnTouchListenerC7687e.this.m40c());
                    }
                }

                @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
                public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
                    if (View$OnTouchListenerC7687e.this.f38111H == null || View$OnTouchListenerC7687e.this.getScale() > 1.0f || MotionEventCompat.m38351c(motionEvent) > View$OnTouchListenerC7687e.f38103m || MotionEventCompat.m38351c(motionEvent2) > View$OnTouchListenerC7687e.f38103m) {
                        return false;
                    }
                    return View$OnTouchListenerC7687e.this.f38111H.m2a(motionEvent, motionEvent2, f, f2);
                }
            });
            m22i();
            this.f38133t.setOnDoubleTapListener(new DefaultOnDoubleTapListener(this));
            this.f38118O = 0.0f;
            setZoomable(z);
        }
    }

    /* renamed from: i */
    private void m22i() {
        if (this.f38135v == null) {
            this.f38135v = new RotateGestureDetector();
            this.f38135v.m92a(new IRotateListener() { // from class: uk.co.senab.photoview.e.2
                @Override // uk.p361co.senab.photoview.p362a.IRotateListener
                /* renamed from: a */
                public void mo11a(int i, int i2, int i3) {
                    if (View$OnTouchListenerC7687e.this.f38124U != null && View$OnTouchListenerC7687e.this.f38123T) {
                        View$OnTouchListenerC7687e.this.m40c().removeCallbacks(View$OnTouchListenerC7687e.this.f38124U);
                    }
                    View$OnTouchListenerC7687e.this.f38138y.postRotate(i, i2, i3);
                    if (View$OnTouchListenerC7687e.this.f38110G != null) {
                        View$OnTouchListenerC7687e.this.f38110G.m4a(i);
                    }
                    View$OnTouchListenerC7687e.this.m16l();
                }

                @Override // uk.p361co.senab.photoview.p362a.IRotateListener
                /* renamed from: a */
                public void mo12a(int i, int i2) {
                    if (View$OnTouchListenerC7687e.this.f38122S) {
                        float[] fArr = new float[9];
                        View$OnTouchListenerC7687e.this.f38138y.getValues(fArr);
                        int round = (int) Math.round(Math.atan2(fArr[1], fArr[0]) * 57.29577951308232d);
                        int i3 = round <= 0 ? -round : 360 - round;
                        View$OnTouchListenerC7687e eVar = View$OnTouchListenerC7687e.this;
                        eVar.f38124U = new RunnableC7699i(i3, i, i2);
                        View$OnTouchListenerC7687e.this.m40c().post(View$OnTouchListenerC7687e.this.f38124U);
                    }
                }
            });
        }
    }

    @Override // uk.p361co.senab.photoview.IPhotoView
    public void setOnDoubleTapListener(GestureDetector.OnDoubleTapListener onDoubleTapListener) {
        if (onDoubleTapListener != null) {
            this.f38133t.setOnDoubleTapListener(onDoubleTapListener);
        } else {
            this.f38133t.setOnDoubleTapListener(new DefaultOnDoubleTapListener(this));
        }
    }

    @Override // uk.p361co.senab.photoview.IPhotoView
    public void setOnScaleChangeListener(AbstractC7696f fVar) {
        this.f38109F = fVar;
    }

    @Override // uk.p361co.senab.photoview.IPhotoView
    public void setOnSingleFlingListener(AbstractC7697g gVar) {
        this.f38111H = gVar;
    }

    /* renamed from: a */
    public void m47a(boolean z) {
        this.f38121R = z;
    }

    /* renamed from: b */
    public void m41b(boolean z) {
        this.f38122S = z;
    }

    @Override // uk.p361co.senab.photoview.IPhotoView
    /* renamed from: a */
    public boolean mo64a() {
        return this.f38119P;
    }

    /* renamed from: b */
    public void m46b() {
        WeakReference<ImageView> weakReference = this.f38132s;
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
            GestureDetector gestureDetector = this.f38133t;
            if (gestureDetector != null) {
                gestureDetector.setOnDoubleTapListener(null);
            }
            RotateGestureDetector hVar = this.f38135v;
            if (hVar != null) {
                hVar.m92a((IRotateListener) null);
            }
            this.f38105B = null;
            this.f38106C = null;
            this.f38107D = null;
            this.f38110G = null;
            this.f38132s = null;
        }
    }

    @Override // uk.p361co.senab.photoview.IPhotoView
    public RectF getDisplayRect() {
        m14n();
        return m34d(m20j());
    }

    @Override // uk.p361co.senab.photoview.IPhotoView
    /* renamed from: a */
    public boolean mo57a(Matrix matrix) {
        if (matrix != null) {
            ImageView c = m40c();
            if (c == null || c.getDrawable() == null) {
                return false;
            }
            this.f38138y.set(matrix);
            m30e(m20j());
            m14n();
            return true;
        }
        throw new IllegalArgumentException("Matrix cannot be null");
    }

    /* renamed from: a */
    public void m63a(float f) {
        this.f38118O = f % 360.0f;
        m31e();
        setRotationBy(this.f38118O);
        m16l();
    }

    @Override // uk.p361co.senab.photoview.IPhotoView
    public void setRotationTo(float f) {
        this.f38138y.setRotate(f % 360.0f);
        m16l();
    }

    @Override // uk.p361co.senab.photoview.IPhotoView
    public void setRotationBy(float f) {
        this.f38138y.postRotate(f % 360.0f);
        m16l();
    }

    /* renamed from: c */
    public ImageView m40c() {
        WeakReference<ImageView> weakReference = this.f38132s;
        ImageView imageView = weakReference != null ? weakReference.get() : null;
        if (imageView == null) {
            m46b();
            LogManager.m84a().mo78c(f38097e, "ImageView no longer exists. You should not use this PhotoViewAttacher any more.");
        }
        return imageView;
    }

    @Override // uk.p361co.senab.photoview.IPhotoView
    public float getMinimumScale() {
        return this.f38127n;
    }

    @Override // uk.p361co.senab.photoview.IPhotoView
    public float getMediumScale() {
        return this.f38128o;
    }

    @Override // uk.p361co.senab.photoview.IPhotoView
    public float getMaximumScale() {
        return this.f38129p;
    }

    @Override // uk.p361co.senab.photoview.IPhotoView
    public float getScale() {
        return (float) Math.sqrt(((float) Math.pow(m56a(this.f38138y, 0), 2.0d)) + ((float) Math.pow(m56a(this.f38138y, 3), 2.0d)));
    }

    @Override // uk.p361co.senab.photoview.IPhotoView
    public ImageView.ScaleType getScaleType() {
        return this.f38120Q;
    }

    @Override // uk.p361co.senab.photoview.p362a.AbstractC7684g
    /* renamed from: a */
    public void mo62a(float f, float f2) {
        if (!this.f38134u.mo100a()) {
            if (f38098f) {
                LogManager.m84a().mo80b(f38097e, String.format("onDrag: dx: %.2f. dy: %.2f", Float.valueOf(f), Float.valueOf(f2)));
            }
            ImageView c = m40c();
            this.f38138y.postTranslate(f, f2);
            m16l();
            ViewParent parent = c.getParent();
            if (this.f38130q && !this.f38134u.mo100a() && !this.f38131r) {
                int i = this.f38117N;
                if ((i == 2 || ((i == 0 && f >= 1.0f) || (this.f38117N == 1 && f <= -1.0f))) && parent != null) {
                    parent.requestDisallowInterceptTouchEvent(false);
                }
            } else if (parent != null) {
                parent.requestDisallowInterceptTouchEvent(true);
            }
        }
    }

    @Override // uk.p361co.senab.photoview.p362a.AbstractC7684g
    /* renamed from: a */
    public void mo60a(float f, float f2, float f3, float f4) {
        if (f38098f) {
            AbstractC7686b a = LogManager.m84a();
            a.mo80b(f38097e, "onFling. sX: " + f + " sY: " + f2 + " Vx: " + f3 + " Vy: " + f4);
        }
        ImageView c = m40c();
        this.f38116M = new RunnableC7692b(c.getContext());
        this.f38116M.m8a(m37c(c), m33d(c), (int) f3, (int) f4);
        c.post(this.f38116M);
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        ImageView c = m40c();
        if (c == null) {
            return;
        }
        if (this.f38119P) {
            int top2 = c.getTop();
            int right = c.getRight();
            int bottom = c.getBottom();
            int left = c.getLeft();
            if (top2 != this.f38112I || bottom != this.f38114K || left != this.f38115L || right != this.f38113J) {
                m55a(c.getDrawable());
                this.f38112I = top2;
                this.f38113J = right;
                this.f38114K = bottom;
                this.f38115L = left;
                return;
            }
            return;
        }
        m55a(c.getDrawable());
    }

    @Override // uk.p361co.senab.photoview.p362a.AbstractC7684g
    /* renamed from: b */
    public void mo45b(float f, float f2, float f3) {
        if (f38098f) {
            LogManager.m84a().mo80b(f38097e, String.format("onScale: scale: %.2f. fX: %.2f. fY: %.2f", Float.valueOf(f), Float.valueOf(f2), Float.valueOf(f3)));
        }
        if (getScale() >= this.f38129p && f >= 1.0f) {
            return;
        }
        if (getScale() > this.f38127n || f > 1.0f) {
            AbstractC7696f fVar = this.f38109F;
            if (fVar != null) {
                fVar.m3a(f, f2, f3);
            }
            this.f38138y.postScale(f, f, f2, f3);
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
            boolean r0 = r10.f38119P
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
            uk.co.senab.photoview.b.b r11 = uk.p361co.senab.photoview.p363b.LogManager.m84a()
            java.lang.String r0 = "PhotoViewAttacher"
            java.lang.String r3 = "onTouch getParent() returned null"
            r11.mo78c(r0, r3)
        L_0x002f:
            r10.m18k()
            goto L_0x005d
        L_0x0033:
            float r0 = r10.getScale()
            float r3 = r10.f38127n
            int r0 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r0 >= 0) goto L_0x005d
            android.graphics.RectF r0 = r10.getDisplayRect()
            if (r0 == 0) goto L_0x005d
            uk.co.senab.photoview.e$a r9 = new uk.co.senab.photoview.e$a
            float r5 = r10.getScale()
            float r6 = r10.f38127n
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
            boolean r0 = r10.f38121R
            if (r0 == 0) goto L_0x006e
            int r0 = r12.getPointerCount()
            r3 = 2
            if (r0 != r3) goto L_0x006e
            uk.co.senab.photoview.a.h r0 = r10.f38135v
            r0.mo93a(r12)
        L_0x006e:
            uk.co.senab.photoview.a.h r0 = r10.f38135v
            boolean r0 = r0.mo96a()
            uk.co.senab.photoview.a.d r3 = r10.f38134u
            if (r3 == 0) goto L_0x00ba
            boolean r11 = r3.mo100a()
            uk.co.senab.photoview.a.d r3 = r10.f38134u
            boolean r3 = r3.mo98b()
            uk.co.senab.photoview.a.d r4 = r10.f38134u
            boolean r4 = r4.mo97c(r12)
            if (r11 != 0) goto L_0x0094
            uk.co.senab.photoview.a.d r11 = r10.f38134u
            boolean r11 = r11.mo100a()
            if (r11 != 0) goto L_0x0094
            r11 = 1
            goto L_0x0095
        L_0x0094:
            r11 = 0
        L_0x0095:
            if (r3 != 0) goto L_0x00a1
            uk.co.senab.photoview.a.d r3 = r10.f38134u
            boolean r3 = r3.mo98b()
            if (r3 != 0) goto L_0x00a1
            r3 = 1
            goto L_0x00a2
        L_0x00a1:
            r3 = 0
        L_0x00a2:
            if (r0 != 0) goto L_0x00ae
            uk.co.senab.photoview.a.h r0 = r10.f38135v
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
            r10.f38131r = r1
            r1 = r4
            goto L_0x00bb
        L_0x00ba:
            r1 = r11
        L_0x00bb:
            android.view.GestureDetector r11 = r10.f38133t
            if (r11 == 0) goto L_0x00c6
            boolean r11 = r11.onTouchEvent(r12)
            if (r11 == 0) goto L_0x00c6
            r1 = 1
        L_0x00c6:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: uk.p361co.senab.photoview.View$OnTouchListenerC7687e.onTouch(android.view.View, android.view.MotionEvent):boolean");
    }

    @Override // uk.p361co.senab.photoview.IPhotoView
    public void setAllowParentInterceptOnEdge(boolean z) {
        this.f38130q = z;
    }

    @Override // uk.p361co.senab.photoview.IPhotoView
    public void setMinimumScale(float f) {
        m39c(f, this.f38128o, this.f38129p);
        this.f38127n = f;
    }

    @Override // uk.p361co.senab.photoview.IPhotoView
    public void setMediumScale(float f) {
        m39c(this.f38127n, f, this.f38129p);
        this.f38128o = f;
    }

    @Override // uk.p361co.senab.photoview.IPhotoView
    public void setMaximumScale(float f) {
        m39c(this.f38127n, this.f38128o, f);
        this.f38129p = f;
    }

    @Override // uk.p361co.senab.photoview.IPhotoView
    /* renamed from: a */
    public void mo61a(float f, float f2, float f3) {
        m39c(f, f2, f3);
        this.f38127n = f;
        this.f38128o = f2;
        this.f38129p = f3;
    }

    @Override // uk.p361co.senab.photoview.IPhotoView
    public void setOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        this.f38108E = onLongClickListener;
    }

    @Override // uk.p361co.senab.photoview.IPhotoView
    public void setOnMatrixChangeListener(AbstractC7693c cVar) {
        this.f38105B = cVar;
    }

    @Override // uk.p361co.senab.photoview.IPhotoView
    public void setOnPhotoTapListener(AbstractC7694d dVar) {
        this.f38106C = dVar;
    }

    @Override // uk.p361co.senab.photoview.IPhotoView
    public void setOnRotateListener(AbstractC7695e eVar) {
        this.f38110G = eVar;
    }

    @Override // uk.p361co.senab.photoview.IPhotoView
    public AbstractC7698h getOnViewTapListener() {
        return this.f38107D;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Nullable
    /* renamed from: d */
    public AbstractC7694d m35d() {
        return this.f38106C;
    }

    @Override // uk.p361co.senab.photoview.IPhotoView
    public void setOnViewTapListener(AbstractC7698h hVar) {
        this.f38107D = hVar;
    }

    @Override // uk.p361co.senab.photoview.IPhotoView
    public void setScale(float f) {
        mo58a(f, false);
    }

    @Override // uk.p361co.senab.photoview.IPhotoView
    /* renamed from: a */
    public void mo58a(float f, boolean z) {
        ImageView c = m40c();
        if (c != null) {
            mo59a(f, c.getRight() / 2, c.getBottom() / 2, z);
        }
    }

    @Override // uk.p361co.senab.photoview.IPhotoView
    /* renamed from: a */
    public void mo59a(float f, float f2, float f3, boolean z) {
        ImageView c = m40c();
        if (c == null) {
            return;
        }
        if (f < this.f38127n || f > this.f38129p) {
            LogManager.m84a().mo78c(f38097e, "Scale must be within the range of minScale and maxScale");
        } else if (z) {
            c.post(new RunnableC7691a(getScale(), f, f2, f3));
        } else {
            this.f38138y.setScale(f, f, f2, f3);
            m16l();
        }
    }

    /* renamed from: a */
    public void m54a(Interpolator interpolator) {
        this.f38125g = interpolator;
    }

    @Override // uk.p361co.senab.photoview.IPhotoView
    public void setScaleType(ImageView.ScaleType scaleType) {
        if (m53a(scaleType) && scaleType != this.f38120Q) {
            this.f38120Q = scaleType;
            m31e();
        }
    }

    @Override // uk.p361co.senab.photoview.IPhotoView
    public void setZoomable(boolean z) {
        this.f38119P = z;
        m31e();
    }

    /* renamed from: e */
    public void m31e() {
        ImageView c = m40c();
        if (c == null) {
            return;
        }
        if (this.f38119P) {
            m43b(c);
            m55a(c.getDrawable());
            return;
        }
        m13o();
    }

    @Override // uk.p361co.senab.photoview.IPhotoView
    /* renamed from: b */
    public void mo44b(Matrix matrix) {
        matrix.set(m20j());
    }

    /* renamed from: c */
    public void m38c(Matrix matrix) {
        matrix.set(this.f38138y);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: j */
    public Matrix m20j() {
        this.f38137x.set(this.f38136w);
        this.f38137x.postConcat(this.f38138y);
        return this.f38137x;
    }

    /* renamed from: k */
    private void m18k() {
        RunnableC7692b bVar = this.f38116M;
        if (bVar != null) {
            bVar.m9a();
            this.f38116M = null;
        }
    }

    /* renamed from: f */
    public Matrix m28f() {
        return this.f38137x;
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
            switch (C76903.f38142a[this.f38120Q.ordinal()]) {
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
            switch (C76903.f38142a[this.f38120Q.ordinal()]) {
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
            this.f38117N = 2;
        } else if (d.left > 0.0f) {
            this.f38117N = 0;
            f2 = -d.left;
        } else if (d.right < c2) {
            f2 = c2 - d.right;
            this.f38117N = 1;
        } else {
            this.f38117N = -1;
        }
        this.f38138y.postTranslate(f2, f);
        return true;
    }

    /* renamed from: d */
    private RectF m34d(Matrix matrix) {
        Drawable drawable;
        ImageView c = m40c();
        if (c == null || (drawable = c.getDrawable()) == null) {
            return null;
        }
        this.f38139z.set(0.0f, 0.0f, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
        matrix.mapRect(this.f38139z);
        return this.f38139z;
    }

    @Override // uk.p361co.senab.photoview.IPhotoView
    public Bitmap getVisibleRectangleBitmap() {
        ImageView c = m40c();
        if (c == null) {
            return null;
        }
        return c.getDrawingCache();
    }

    @Override // uk.p361co.senab.photoview.IPhotoView
    public void setZoomTransitionDuration(int i) {
        if (i < 0) {
            i = 200;
        }
        this.f38126h = i;
    }

    /* renamed from: a */
    private float m56a(Matrix matrix, int i) {
        matrix.getValues(this.f38104A);
        return this.f38104A[i];
    }

    /* renamed from: o */
    private void m13o() {
        this.f38138y.reset();
        setRotationBy(this.f38118O);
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
            if (this.f38105B != null && (d = m34d(matrix)) != null) {
                this.f38105B.m7a(d);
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
            this.f38136w.reset();
            float f = intrinsicWidth;
            float f2 = c2 / f;
            float f3 = intrinsicHeight;
            float f4 = d / f3;
            if (this.f38120Q != ImageView.ScaleType.CENTER) {
                if (this.f38120Q != ImageView.ScaleType.CENTER_CROP) {
                    if (this.f38120Q != ImageView.ScaleType.CENTER_INSIDE) {
                        RectF rectF = new RectF(0.0f, 0.0f, f, f3);
                        RectF rectF2 = new RectF(0.0f, 0.0f, c2, d);
                        if (((int) this.f38118O) % 180 != 0) {
                            rectF = new RectF(0.0f, 0.0f, f3, f);
                        }
                        switch (C76903.f38142a[this.f38120Q.ordinal()]) {
                            case 2:
                                this.f38136w.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.START);
                                break;
                            case 3:
                                this.f38136w.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.END);
                                break;
                            case 4:
                                this.f38136w.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.CENTER);
                                break;
                            case 5:
                                this.f38136w.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.FILL);
                                break;
                        }
                    } else {
                        float min = Math.min(1.0f, Math.min(f2, f4));
                        this.f38136w.postScale(min, min);
                        this.f38136w.postTranslate((c2 - (f * min)) / 2.0f, (d - (f3 * min)) / 2.0f);
                    }
                } else {
                    float max = Math.max(f2, f4);
                    this.f38136w.postScale(max, max);
                    this.f38136w.postTranslate((c2 - (f * max)) / 2.0f, (d - (f3 * max)) / 2.0f);
                }
            } else {
                this.f38136w.postTranslate((c2 - f) / 2.0f, (d - f3) / 2.0f);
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
    public class RunnableC7691a implements Runnable {

        /* renamed from: b */
        private final float f38144b;

        /* renamed from: c */
        private final float f38145c;

        /* renamed from: d */
        private final long f38146d = System.currentTimeMillis();

        /* renamed from: e */
        private final float f38147e;

        /* renamed from: f */
        private final float f38148f;

        public RunnableC7691a(float f, float f2, float f3, float f4) {
            this.f38144b = f3;
            this.f38145c = f4;
            this.f38147e = f;
            this.f38148f = f2;
        }

        @Override // java.lang.Runnable
        public void run() {
            ImageView c = View$OnTouchListenerC7687e.this.m40c();
            if (c != null) {
                float a = m10a();
                float f = this.f38147e;
                View$OnTouchListenerC7687e.this.mo45b((f + ((this.f38148f - f) * a)) / View$OnTouchListenerC7687e.this.getScale(), this.f38144b, this.f38145c);
                if (a < 1.0f) {
                    C7685b.m88a(c, this);
                }
            }
        }

        /* renamed from: a */
        private float m10a() {
            return View$OnTouchListenerC7687e.this.f38125g.getInterpolation(Math.min(1.0f, (((float) (System.currentTimeMillis() - this.f38146d)) * 1.0f) / View$OnTouchListenerC7687e.this.f38126h));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: PhotoViewAttacher.java */
    /* renamed from: uk.co.senab.photoview.e$b */
    /* loaded from: classes2.dex */
    public class RunnableC7692b implements Runnable {

        /* renamed from: b */
        private final ScrollerProxy f38150b;

        /* renamed from: c */
        private int f38151c;

        /* renamed from: d */
        private int f38152d;

        public RunnableC7692b(Context context) {
            this.f38150b = ScrollerProxy.m69a(context);
        }

        /* renamed from: a */
        public void m9a() {
            if (View$OnTouchListenerC7687e.f38098f) {
                LogManager.m84a().mo80b(View$OnTouchListenerC7687e.f38097e, "Cancel Fling");
            }
            this.f38150b.mo68a(true);
        }

        /* renamed from: a */
        public void m8a(int i, int i2, int i3, int i4) {
            int i5;
            int i6;
            int i7;
            int i8;
            RectF displayRect = View$OnTouchListenerC7687e.this.getDisplayRect();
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
                this.f38151c = round;
                this.f38152d = round2;
                if (View$OnTouchListenerC7687e.f38098f) {
                    LogManager.m84a().mo80b(View$OnTouchListenerC7687e.f38097e, "fling. StartX:" + round + " StartY:" + round2 + " MaxX:" + i5 + " MaxY:" + i7);
                }
                if (round != i5 || round2 != i7) {
                    this.f38150b.mo70a(round, round2, i3, i4, i6, i5, i8, i7, 0, 0);
                }
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            ImageView c;
            if (!this.f38150b.mo67b() && (c = View$OnTouchListenerC7687e.this.m40c()) != null && this.f38150b.mo71a()) {
                int c2 = this.f38150b.mo66c();
                int d = this.f38150b.mo65d();
                if (View$OnTouchListenerC7687e.f38098f) {
                    AbstractC7686b a = LogManager.m84a();
                    a.mo80b(View$OnTouchListenerC7687e.f38097e, "fling run(). CurrentX:" + this.f38151c + " CurrentY:" + this.f38152d + " NewX:" + c2 + " NewY:" + d);
                }
                View$OnTouchListenerC7687e.this.f38138y.postTranslate(this.f38151c - c2, this.f38152d - d);
                View$OnTouchListenerC7687e eVar = View$OnTouchListenerC7687e.this;
                eVar.m30e(eVar.m20j());
                this.f38151c = c2;
                this.f38152d = d;
                C7685b.m88a(c, this);
            }
        }
    }

    /* compiled from: PhotoViewAttacher.java */
    /* renamed from: uk.co.senab.photoview.e$i */
    /* loaded from: classes2.dex */
    private class RunnableC7699i implements Runnable {

        /* renamed from: b */
        private static final int f38153b = 4;

        /* renamed from: c */
        private int f38155c;

        /* renamed from: d */
        private int f38156d;

        /* renamed from: e */
        private int f38157e;

        /* renamed from: f */
        private int f38158f;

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

        RunnableC7699i(int i, int i2, int i3) {
            this.f38155c = i;
            this.f38156d = m0a(i) - this.f38155c;
            this.f38157e = i2;
            this.f38158f = i3;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f38156d == 0) {
                View$OnTouchListenerC7687e.this.f38123T = false;
                return;
            }
            ImageView c = View$OnTouchListenerC7687e.this.m40c();
            if (c == null) {
                View$OnTouchListenerC7687e.this.f38123T = false;
                return;
            }
            View$OnTouchListenerC7687e.this.f38123T = true;
            int i = this.f38156d;
            if (i > 0) {
                if (i >= 4) {
                    View$OnTouchListenerC7687e.this.f38138y.postRotate(4.0f, this.f38157e, this.f38158f);
                    this.f38156d -= 4;
                } else {
                    View$OnTouchListenerC7687e.this.f38138y.postRotate(this.f38156d, this.f38157e, this.f38158f);
                    this.f38156d = 0;
                }
            } else if (i < 0) {
                if (i <= -4) {
                    View$OnTouchListenerC7687e.this.f38138y.postRotate(-4.0f, this.f38157e, this.f38158f);
                    this.f38156d += 4;
                } else {
                    View$OnTouchListenerC7687e.this.f38138y.postRotate(this.f38156d, this.f38157e, this.f38158f);
                    this.f38156d = 0;
                }
            }
            View$OnTouchListenerC7687e.this.m16l();
            C7685b.m88a(c, this);
        }
    }
}
