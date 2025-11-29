package uk.p611co.senab.photoview;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.support.p019v4.view.MotionEventCompat;
import android.util.Log;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.Interpolator;
import android.widget.ImageView;
import java.lang.ref.WeakReference;
import uk.p611co.senab.photoview.p612a.AbstractC22254d;
import uk.p611co.senab.photoview.p612a.AbstractC22255e;
import uk.p611co.senab.photoview.p612a.C22256f;
import uk.p611co.senab.photoview.p613b.AbstractC22259b;
import uk.p611co.senab.photoview.p613b.C22258a;
import uk.p611co.senab.photoview.p614c.AbstractC22265d;

/* renamed from: uk.co.senab.photoview.e */
/* loaded from: classes.dex */
public class View$OnTouchListenerC22267e implements View.OnTouchListener, ViewTreeObserver.OnGlobalLayoutListener, AbstractC22255e, AbstractC22266d {

    /* renamed from: g */
    static final int f67755g = -1;

    /* renamed from: h */
    static final int f67756h = 0;

    /* renamed from: i */
    static final int f67757i = 1;

    /* renamed from: j */
    static final int f67758j = 2;

    /* renamed from: A */
    private AbstractC22272c f67762A;

    /* renamed from: B */
    private AbstractC22273d f67763B;

    /* renamed from: C */
    private AbstractC22276g f67764C;

    /* renamed from: D */
    private View.OnLongClickListener f67765D;

    /* renamed from: E */
    private AbstractC22274e f67766E;

    /* renamed from: F */
    private AbstractC22275f f67767F;

    /* renamed from: G */
    private int f67768G;

    /* renamed from: H */
    private int f67769H;

    /* renamed from: I */
    private int f67770I;

    /* renamed from: J */
    private int f67771J;

    /* renamed from: K */
    private RunnableC22271b f67772K;

    /* renamed from: L */
    private int f67773L;

    /* renamed from: M */
    private float f67774M;

    /* renamed from: N */
    private boolean f67775N;

    /* renamed from: O */
    private ImageView.ScaleType f67776O;

    /* renamed from: f */
    int f67777f;

    /* renamed from: n */
    private float f67778n;

    /* renamed from: o */
    private float f67779o;

    /* renamed from: p */
    private float f67780p;

    /* renamed from: q */
    private boolean f67781q;

    /* renamed from: r */
    private boolean f67782r;

    /* renamed from: s */
    private WeakReference<ImageView> f67783s;

    /* renamed from: t */
    private GestureDetector f67784t;

    /* renamed from: u */
    private AbstractC22254d f67785u;

    /* renamed from: v */
    private final Matrix f67786v;

    /* renamed from: w */
    private final Matrix f67787w;

    /* renamed from: x */
    private final Matrix f67788x;

    /* renamed from: y */
    private final RectF f67789y;

    /* renamed from: z */
    private final float[] f67790z;

    /* renamed from: l */
    private static final String f67760l = "PhotoViewAttacher";

    /* renamed from: m */
    private static final boolean f67761m = Log.isLoggable(f67760l, 3);

    /* renamed from: e */
    static final Interpolator f67754e = new AccelerateDecelerateInterpolator();

    /* renamed from: k */
    static int f67759k = 1;

    /* renamed from: uk.co.senab.photoview.e$c */
    /* loaded from: classes.dex */
    public interface AbstractC22272c {
        /* renamed from: a */
        void m85a(RectF rectF);
    }

    /* renamed from: uk.co.senab.photoview.e$d */
    /* loaded from: classes.dex */
    public interface AbstractC22273d {
        /* renamed from: a */
        void m84a();

        /* renamed from: a */
        void m83a(View view, float f, float f2);
    }

    /* renamed from: uk.co.senab.photoview.e$e */
    /* loaded from: classes.dex */
    public interface AbstractC22274e {
        /* renamed from: a */
        void m82a(float f, float f2, float f3);
    }

    /* renamed from: uk.co.senab.photoview.e$f */
    /* loaded from: classes.dex */
    public interface AbstractC22275f {
        /* renamed from: a */
        boolean m81a(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2);
    }

    /* renamed from: uk.co.senab.photoview.e$g */
    /* loaded from: classes.dex */
    public interface AbstractC22276g {
        /* renamed from: a */
        void m80a(View view, float f, float f2);
    }

    @Override // uk.p611co.senab.photoview.AbstractC22266d
    public AbstractC22266d getIPhotoViewImplementation() {
        return this;
    }

    /* renamed from: b */
    private static void m106b(float f, float f2, float f3) {
        if (f >= f2) {
            throw new IllegalArgumentException("MinZoom has to be less than MidZoom");
        } else if (f2 >= f3) {
            throw new IllegalArgumentException("MidZoom has to be less than MaxZoom");
        }
    }

    /* renamed from: a */
    private static boolean m110a(ImageView imageView) {
        return (imageView == null || imageView.getDrawable() == null) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: uk.co.senab.photoview.e$2 */
    /* loaded from: classes.dex */
    public static /* synthetic */ class C222692 {

        /* renamed from: a */
        static final /* synthetic */ int[] f67792a = new int[ImageView.ScaleType.values().length];

        static {
            try {
                f67792a[ImageView.ScaleType.MATRIX.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f67792a[ImageView.ScaleType.FIT_START.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f67792a[ImageView.ScaleType.FIT_END.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f67792a[ImageView.ScaleType.FIT_CENTER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f67792a[ImageView.ScaleType.FIT_XY.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* renamed from: a */
    private static boolean m111a(ImageView.ScaleType scaleType) {
        if (scaleType == null) {
            return false;
        }
        if (C222692.f67792a[scaleType.ordinal()] != 1) {
            return true;
        }
        throw new IllegalArgumentException(scaleType.name() + " is not supported in PhotoView");
    }

    /* renamed from: b */
    private static void m104b(ImageView imageView) {
        if (imageView != null && !(imageView instanceof AbstractC22266d) && !ImageView.ScaleType.MATRIX.equals(imageView.getScaleType())) {
            imageView.setScaleType(ImageView.ScaleType.MATRIX);
        }
    }

    public View$OnTouchListenerC22267e(ImageView imageView) {
        this(imageView, true);
    }

    public View$OnTouchListenerC22267e(ImageView imageView, boolean z) {
        this.f67777f = 200;
        this.f67778n = 1.0f;
        this.f67779o = 1.75f;
        this.f67780p = 3.0f;
        this.f67781q = true;
        this.f67782r = false;
        this.f67786v = new Matrix();
        this.f67787w = new Matrix();
        this.f67788x = new Matrix();
        this.f67789y = new RectF();
        this.f67790z = new float[9];
        this.f67773L = 2;
        this.f67776O = ImageView.ScaleType.FIT_CENTER;
        this.f67783s = new WeakReference<>(imageView);
        imageView.setDrawingCacheEnabled(true);
        imageView.setOnTouchListener(this);
        ViewTreeObserver viewTreeObserver = imageView.getViewTreeObserver();
        if (viewTreeObserver != null) {
            viewTreeObserver.addOnGlobalLayoutListener(this);
        }
        m104b(imageView);
        if (!imageView.isInEditMode()) {
            this.f67785u = C22256f.m145a(imageView.getContext(), this);
            this.f67784t = new GestureDetector(imageView.getContext(), new GestureDetector.SimpleOnGestureListener() { // from class: uk.co.senab.photoview.e.1
                @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
                public void onLongPress(MotionEvent motionEvent) {
                    if (View$OnTouchListenerC22267e.this.f67765D != null) {
                        View$OnTouchListenerC22267e.this.f67765D.onLongClick(View$OnTouchListenerC22267e.this.m102c());
                    }
                }

                @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
                public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
                    if (View$OnTouchListenerC22267e.this.f67767F == null || View$OnTouchListenerC22267e.this.getScale() > 1.0f || MotionEventCompat.getPointerCount(motionEvent) > View$OnTouchListenerC22267e.f67759k || MotionEventCompat.getPointerCount(motionEvent2) > View$OnTouchListenerC22267e.f67759k) {
                        return false;
                    }
                    return View$OnTouchListenerC22267e.this.f67767F.m81a(motionEvent, motionEvent2, f, f2);
                }
            });
            this.f67784t.setOnDoubleTapListener(new GestureDetector$OnDoubleTapListenerC22261c(this));
            this.f67774M = 0.0f;
            setZoomable(z);
        }
    }

    @Override // uk.p611co.senab.photoview.AbstractC22266d
    public void setOnDoubleTapListener(GestureDetector.OnDoubleTapListener onDoubleTapListener) {
        if (onDoubleTapListener != null) {
            this.f67784t.setOnDoubleTapListener(onDoubleTapListener);
        } else {
            this.f67784t.setOnDoubleTapListener(new GestureDetector$OnDoubleTapListenerC22261c(this));
        }
    }

    @Override // uk.p611co.senab.photoview.AbstractC22266d
    public void setOnScaleChangeListener(AbstractC22274e eVar) {
        this.f67766E = eVar;
    }

    @Override // uk.p611co.senab.photoview.AbstractC22266d
    public void setOnSingleFlingListener(AbstractC22275f fVar) {
        this.f67767F = fVar;
    }

    @Override // uk.p611co.senab.photoview.AbstractC22266d
    /* renamed from: a */
    public boolean mo119a() {
        return this.f67775N;
    }

    /* renamed from: b */
    public void m107b() {
        WeakReference<ImageView> weakReference = this.f67783s;
        if (weakReference != null) {
            ImageView imageView = weakReference.get();
            if (imageView != null) {
                ViewTreeObserver viewTreeObserver = imageView.getViewTreeObserver();
                if (viewTreeObserver != null && viewTreeObserver.isAlive()) {
                    viewTreeObserver.removeGlobalOnLayoutListener(this);
                }
                imageView.setOnTouchListener(null);
                m93g();
            }
            GestureDetector gestureDetector = this.f67784t;
            if (gestureDetector != null) {
                gestureDetector.setOnDoubleTapListener(null);
            }
            this.f67762A = null;
            this.f67763B = null;
            this.f67764C = null;
            this.f67783s = null;
        }
    }

    @Override // uk.p611co.senab.photoview.AbstractC22266d
    public RectF getDisplayRect() {
        m90j();
        return m101c(m95e());
    }

    @Override // uk.p611co.senab.photoview.AbstractC22266d
    /* renamed from: a */
    public boolean mo114a(Matrix matrix) {
        if (matrix != null) {
            ImageView c = m102c();
            if (c == null || c.getDrawable() == null) {
                return false;
            }
            this.f67788x.set(matrix);
            m97d(m95e());
            m90j();
            return true;
        }
        throw new IllegalArgumentException("Matrix cannot be null");
    }

    /* renamed from: a */
    public void m118a(float f) {
        this.f67774M = f % 360.0f;
        m98d();
        setRotationBy(this.f67774M);
        m92h();
    }

    @Override // uk.p611co.senab.photoview.AbstractC22266d
    public void setPhotoViewRotation(float f) {
        this.f67788x.setRotate(f % 360.0f);
        m92h();
    }

    @Override // uk.p611co.senab.photoview.AbstractC22266d
    public void setRotationTo(float f) {
        this.f67788x.setRotate(f % 360.0f);
        m92h();
    }

    @Override // uk.p611co.senab.photoview.AbstractC22266d
    public void setRotationBy(float f) {
        this.f67788x.postRotate(f % 360.0f);
        m92h();
    }

    /* renamed from: c */
    public ImageView m102c() {
        WeakReference<ImageView> weakReference = this.f67783s;
        ImageView imageView = weakReference != null ? weakReference.get() : null;
        if (imageView == null) {
            m107b();
            C22258a.m139a().mo133c(f67760l, "ImageView no longer exists. You should not use this PhotoViewAttacher any more.");
        }
        return imageView;
    }

    @Override // uk.p611co.senab.photoview.AbstractC22266d
    @Deprecated
    public float getMinScale() {
        return getMinimumScale();
    }

    @Override // uk.p611co.senab.photoview.AbstractC22266d
    public float getMinimumScale() {
        return this.f67778n;
    }

    @Override // uk.p611co.senab.photoview.AbstractC22266d
    @Deprecated
    public float getMidScale() {
        return getMediumScale();
    }

    @Override // uk.p611co.senab.photoview.AbstractC22266d
    public float getMediumScale() {
        return this.f67779o;
    }

    @Override // uk.p611co.senab.photoview.AbstractC22266d
    @Deprecated
    public float getMaxScale() {
        return getMaximumScale();
    }

    @Override // uk.p611co.senab.photoview.AbstractC22266d
    public float getMaximumScale() {
        return this.f67780p;
    }

    @Override // uk.p611co.senab.photoview.AbstractC22266d
    public float getScale() {
        return (float) Math.sqrt(((float) Math.pow(m113a(this.f67788x, 0), 2.0d)) + ((float) Math.pow(m113a(this.f67788x, 3), 2.0d)));
    }

    @Override // uk.p611co.senab.photoview.AbstractC22266d
    public ImageView.ScaleType getScaleType() {
        return this.f67776O;
    }

    @Override // uk.p611co.senab.photoview.p612a.AbstractC22255e
    /* renamed from: a */
    public void mo117a(float f, float f2) {
        if (!this.f67785u.mo148a()) {
            if (f67761m) {
                C22258a.m139a().mo135b(f67760l, String.format("onDrag: dx: %.2f. dy: %.2f", Float.valueOf(f), Float.valueOf(f2)));
            }
            ImageView c = m102c();
            this.f67788x.postTranslate(f, f2);
            m92h();
            ViewParent parent = c.getParent();
            if (this.f67781q && !this.f67785u.mo148a() && !this.f67782r) {
                int i = this.f67773L;
                if ((i == 2 || ((i == 0 && f >= 1.0f) || (this.f67773L == 1 && f <= -1.0f))) && parent != null) {
                    parent.requestDisallowInterceptTouchEvent(false);
                }
            } else if (parent != null) {
                parent.requestDisallowInterceptTouchEvent(true);
            }
        }
    }

    @Override // uk.p611co.senab.photoview.p612a.AbstractC22255e
    /* renamed from: a */
    public void mo115a(float f, float f2, float f3, float f4) {
        if (f67761m) {
            AbstractC22259b a = C22258a.m139a();
            a.mo135b(f67760l, "onFling. sX: " + f + " sY: " + f2 + " Vx: " + f3 + " Vy: " + f4);
        }
        ImageView c = m102c();
        this.f67772K = new RunnableC22271b(c.getContext());
        this.f67772K.m86a(m100c(c), m96d(c), (int) f3, (int) f4);
        c.post(this.f67772K);
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        ImageView c = m102c();
        if (c == null) {
            return;
        }
        if (this.f67775N) {
            int top2 = c.getTop();
            int right = c.getRight();
            int bottom = c.getBottom();
            int left = c.getLeft();
            if (top2 != this.f67768G || bottom != this.f67770I || left != this.f67771J || right != this.f67769H) {
                m112a(c.getDrawable());
                this.f67768G = top2;
                this.f67769H = right;
                this.f67770I = bottom;
                this.f67771J = left;
                return;
            }
            return;
        }
        m112a(c.getDrawable());
    }

    @Override // uk.p611co.senab.photoview.p612a.AbstractC22255e
    /* renamed from: a */
    public void mo116a(float f, float f2, float f3) {
        if (f67761m) {
            C22258a.m139a().mo135b(f67760l, String.format("onScale: scale: %.2f. fX: %.2f. fY: %.2f", Float.valueOf(f), Float.valueOf(f2), Float.valueOf(f3)));
        }
        if (getScale() >= this.f67780p && f >= 1.0f) {
            return;
        }
        if (getScale() > this.f67778n || f > 1.0f) {
            AbstractC22274e eVar = this.f67766E;
            if (eVar != null) {
                eVar.m82a(f, f2, f3);
            }
            this.f67788x.postScale(f, f, f2, f3);
            m92h();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0095  */
    @Override // android.view.View.OnTouchListener
    @android.annotation.SuppressLint({"ClickableViewAccessibility"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouch(android.view.View r11, android.view.MotionEvent r12) {
        /*
            r10 = this;
            boolean r0 = r10.f67775N
            r1 = 0
            r2 = 1
            if (r0 == 0) goto La1
            r0 = r11
            android.widget.ImageView r0 = (android.widget.ImageView) r0
            boolean r0 = m110a(r0)
            if (r0 == 0) goto La1
            android.view.ViewParent r0 = r11.getParent()
            int r3 = r12.getAction()
            if (r3 == 0) goto L49
            if (r3 == r2) goto L1f
            r0 = 3
            if (r3 == r0) goto L1f
            goto L5d
        L1f:
            float r0 = r10.getScale()
            float r3 = r10.f67778n
            int r0 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r0 >= 0) goto L5d
            android.graphics.RectF r0 = r10.getDisplayRect()
            if (r0 == 0) goto L5d
            uk.co.senab.photoview.e$a r9 = new uk.co.senab.photoview.e$a
            float r5 = r10.getScale()
            float r6 = r10.f67778n
            float r7 = r0.centerX()
            float r8 = r0.centerY()
            r3 = r9
            r4 = r10
            r3.<init>(r5, r6, r7, r8)
            r11.post(r9)
            r11 = 1
            goto L5e
        L49:
            if (r0 == 0) goto L4f
            r0.requestDisallowInterceptTouchEvent(r2)
            goto L5a
        L4f:
            uk.co.senab.photoview.b.b r11 = uk.p611co.senab.photoview.p613b.C22258a.m139a()
            java.lang.String r0 = "PhotoViewAttacher"
            java.lang.String r3 = "onTouch getParent() returned null"
            r11.mo133c(r0, r3)
        L5a:
            r10.m93g()
        L5d:
            r11 = 0
        L5e:
            uk.co.senab.photoview.a.d r0 = r10.f67785u
            if (r0 == 0) goto L95
            boolean r11 = r0.mo148a()
            uk.co.senab.photoview.a.d r0 = r10.f67785u
            boolean r0 = r0.mo147b()
            uk.co.senab.photoview.a.d r3 = r10.f67785u
            boolean r3 = r3.mo146c(r12)
            if (r11 != 0) goto L7e
            uk.co.senab.photoview.a.d r11 = r10.f67785u
            boolean r11 = r11.mo148a()
            if (r11 != 0) goto L7e
            r11 = 1
            goto L7f
        L7e:
            r11 = 0
        L7f:
            if (r0 != 0) goto L8b
            uk.co.senab.photoview.a.d r0 = r10.f67785u
            boolean r0 = r0.mo147b()
            if (r0 != 0) goto L8b
            r0 = 1
            goto L8c
        L8b:
            r0 = 0
        L8c:
            if (r11 == 0) goto L91
            if (r0 == 0) goto L91
            r1 = 1
        L91:
            r10.f67782r = r1
            r1 = r3
            goto L96
        L95:
            r1 = r11
        L96:
            android.view.GestureDetector r11 = r10.f67784t
            if (r11 == 0) goto La1
            boolean r11 = r11.onTouchEvent(r12)
            if (r11 == 0) goto La1
            r1 = 1
        La1:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: uk.p611co.senab.photoview.View$OnTouchListenerC22267e.onTouch(android.view.View, android.view.MotionEvent):boolean");
    }

    @Override // uk.p611co.senab.photoview.AbstractC22266d
    public void setAllowParentInterceptOnEdge(boolean z) {
        this.f67781q = z;
    }

    @Override // uk.p611co.senab.photoview.AbstractC22266d
    @Deprecated
    public void setMinScale(float f) {
        setMinimumScale(f);
    }

    @Override // uk.p611co.senab.photoview.AbstractC22266d
    public void setMinimumScale(float f) {
        m106b(f, this.f67779o, this.f67780p);
        this.f67778n = f;
    }

    @Override // uk.p611co.senab.photoview.AbstractC22266d
    @Deprecated
    public void setMidScale(float f) {
        setMediumScale(f);
    }

    @Override // uk.p611co.senab.photoview.AbstractC22266d
    public void setMediumScale(float f) {
        m106b(this.f67778n, f, this.f67780p);
        this.f67779o = f;
    }

    @Override // uk.p611co.senab.photoview.AbstractC22266d
    @Deprecated
    public void setMaxScale(float f) {
        setMaximumScale(f);
    }

    @Override // uk.p611co.senab.photoview.AbstractC22266d
    public void setMaximumScale(float f) {
        m106b(this.f67778n, this.f67779o, f);
        this.f67780p = f;
    }

    @Override // uk.p611co.senab.photoview.AbstractC22266d
    public void setScaleLevels(float f, float f2, float f3) {
        m106b(f, f2, f3);
        this.f67778n = f;
        this.f67779o = f2;
        this.f67780p = f3;
    }

    @Override // uk.p611co.senab.photoview.AbstractC22266d
    public void setOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        this.f67765D = onLongClickListener;
    }

    @Override // uk.p611co.senab.photoview.AbstractC22266d
    public void setOnMatrixChangeListener(AbstractC22272c cVar) {
        this.f67762A = cVar;
    }

    @Override // uk.p611co.senab.photoview.AbstractC22266d
    public void setOnPhotoTapListener(AbstractC22273d dVar) {
        this.f67763B = dVar;
    }

    @Override // uk.p611co.senab.photoview.AbstractC22266d
    @Deprecated
    public AbstractC22273d getOnPhotoTapListener() {
        return this.f67763B;
    }

    @Override // uk.p611co.senab.photoview.AbstractC22266d
    public void setOnViewTapListener(AbstractC22276g gVar) {
        this.f67764C = gVar;
    }

    @Override // uk.p611co.senab.photoview.AbstractC22266d
    @Deprecated
    public AbstractC22276g getOnViewTapListener() {
        return this.f67764C;
    }

    @Override // uk.p611co.senab.photoview.AbstractC22266d
    public void setScale(float f) {
        setScale(f, false);
    }

    @Override // uk.p611co.senab.photoview.AbstractC22266d
    public void setScale(float f, boolean z) {
        ImageView c = m102c();
        if (c != null) {
            setScale(f, c.getRight() / 2, c.getBottom() / 2, z);
        }
    }

    @Override // uk.p611co.senab.photoview.AbstractC22266d
    public void setScale(float f, float f2, float f3, boolean z) {
        ImageView c = m102c();
        if (c == null) {
            return;
        }
        if (f < this.f67778n || f > this.f67780p) {
            C22258a.m139a().mo133c(f67760l, "Scale must be within the range of minScale and maxScale");
        } else if (z) {
            c.post(new RunnableC22270a(getScale(), f, f2, f3));
        } else {
            this.f67788x.setScale(f, f, f2, f3);
            m92h();
        }
    }

    @Override // uk.p611co.senab.photoview.AbstractC22266d
    public void setScaleType(ImageView.ScaleType scaleType) {
        if (m111a(scaleType) && scaleType != this.f67776O) {
            this.f67776O = scaleType;
            m98d();
        }
    }

    @Override // uk.p611co.senab.photoview.AbstractC22266d
    public void setZoomable(boolean z) {
        this.f67775N = z;
        m98d();
    }

    /* renamed from: d */
    public void m98d() {
        ImageView c = m102c();
        if (c == null) {
            return;
        }
        if (this.f67775N) {
            m104b(c);
            m112a(c.getDrawable());
            return;
        }
        m89k();
    }

    @Override // uk.p611co.senab.photoview.AbstractC22266d
    public Matrix getDisplayMatrix() {
        return new Matrix(m95e());
    }

    @Override // uk.p611co.senab.photoview.AbstractC22266d
    /* renamed from: b */
    public void mo105b(Matrix matrix) {
        matrix.set(m95e());
    }

    /* renamed from: e */
    public Matrix m95e() {
        this.f67787w.set(this.f67786v);
        this.f67787w.postConcat(this.f67788x);
        return this.f67787w;
    }

    /* renamed from: g */
    private void m93g() {
        RunnableC22271b bVar = this.f67772K;
        if (bVar != null) {
            bVar.m87a();
            this.f67772K = null;
        }
    }

    /* renamed from: h */
    private void m92h() {
        if (m90j()) {
            m97d(m95e());
        }
    }

    /* renamed from: i */
    private void m91i() {
        ImageView c = m102c();
        if (c != null && !(c instanceof AbstractC22266d) && !ImageView.ScaleType.MATRIX.equals(c.getScaleType())) {
            throw new IllegalStateException("The ImageView's ScaleType has been changed since attaching a PhotoViewAttacher");
        }
    }

    /* renamed from: j */
    private boolean m90j() {
        RectF c;
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        ImageView c2 = m102c();
        if (c2 == null || (c = m101c(m95e())) == null) {
            return false;
        }
        float height = c.height();
        float width = c.width();
        float d = m96d(c2);
        float f7 = 0.0f;
        if (height <= d) {
            int i = C222692.f67792a[this.f67776O.ordinal()];
            if (i != 2) {
                if (i != 3) {
                    d = (d - height) / 2.0f;
                    f6 = c.top;
                } else {
                    d -= height;
                    f6 = c.top;
                }
                f = d - f6;
            } else {
                f5 = c.top;
                f = -f5;
            }
        } else if (c.top > 0.0f) {
            f5 = c.top;
            f = -f5;
        } else if (c.bottom < d) {
            f6 = c.bottom;
            f = d - f6;
        } else {
            f = 0.0f;
        }
        float c3 = m100c(c2);
        if (width <= c3) {
            int i2 = C222692.f67792a[this.f67776O.ordinal()];
            if (i2 != 2) {
                if (i2 != 3) {
                    f3 = (c3 - width) / 2.0f;
                    f4 = c.left;
                } else {
                    f3 = c3 - width;
                    f4 = c.left;
                }
                f2 = f3 - f4;
            } else {
                f2 = -c.left;
            }
            f7 = f2;
            this.f67773L = 2;
        } else if (c.left > 0.0f) {
            this.f67773L = 0;
            f7 = -c.left;
        } else if (c.right < c3) {
            f7 = c3 - c.right;
            this.f67773L = 1;
        } else {
            this.f67773L = -1;
        }
        this.f67788x.postTranslate(f7, f);
        return true;
    }

    /* renamed from: c */
    private RectF m101c(Matrix matrix) {
        Drawable drawable;
        ImageView c = m102c();
        if (c == null || (drawable = c.getDrawable()) == null) {
            return null;
        }
        this.f67789y.set(0.0f, 0.0f, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
        matrix.mapRect(this.f67789y);
        return this.f67789y;
    }

    @Override // uk.p611co.senab.photoview.AbstractC22266d
    public Bitmap getVisibleRectangleBitmap() {
        ImageView c = m102c();
        if (c == null) {
            return null;
        }
        return c.getDrawingCache();
    }

    @Override // uk.p611co.senab.photoview.AbstractC22266d
    public void setZoomTransitionDuration(int i) {
        if (i < 0) {
            i = 200;
        }
        this.f67777f = i;
    }

    /* renamed from: a */
    private float m113a(Matrix matrix, int i) {
        matrix.getValues(this.f67790z);
        return this.f67790z[i];
    }

    /* renamed from: k */
    private void m89k() {
        this.f67788x.reset();
        setRotationBy(this.f67774M);
        m97d(m95e());
        m90j();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public void m97d(Matrix matrix) {
        RectF c;
        ImageView c2 = m102c();
        if (c2 != null) {
            m91i();
            c2.setImageMatrix(matrix);
            if (this.f67762A != null && (c = m101c(matrix)) != null) {
                this.f67762A.m85a(c);
            }
        }
    }

    /* renamed from: a */
    private void m112a(Drawable drawable) {
        ImageView c = m102c();
        if (c != null && drawable != null) {
            float c2 = m100c(c);
            float d = m96d(c);
            int intrinsicWidth = drawable.getIntrinsicWidth();
            int intrinsicHeight = drawable.getIntrinsicHeight();
            this.f67786v.reset();
            float f = intrinsicWidth;
            float f2 = c2 / f;
            float f3 = intrinsicHeight;
            float f4 = d / f3;
            if (this.f67776O == ImageView.ScaleType.CENTER) {
                this.f67786v.postTranslate((c2 - f) / 2.0f, (d - f3) / 2.0f);
            } else if (this.f67776O == ImageView.ScaleType.CENTER_CROP) {
                float max = Math.max(f2, f4);
                this.f67786v.postScale(max, max);
                this.f67786v.postTranslate((c2 - (f * max)) / 2.0f, (d - (f3 * max)) / 2.0f);
            } else if (this.f67776O == ImageView.ScaleType.CENTER_INSIDE) {
                float min = Math.min(1.0f, Math.min(f2, f4));
                this.f67786v.postScale(min, min);
                this.f67786v.postTranslate((c2 - (f * min)) / 2.0f, (d - (f3 * min)) / 2.0f);
            } else {
                RectF rectF = new RectF(0.0f, 0.0f, f, f3);
                RectF rectF2 = new RectF(0.0f, 0.0f, c2, d);
                if (((int) this.f67774M) % 180 != 0) {
                    rectF = new RectF(0.0f, 0.0f, f3, f);
                }
                int i = C222692.f67792a[this.f67776O.ordinal()];
                if (i == 2) {
                    this.f67786v.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.START);
                } else if (i == 3) {
                    this.f67786v.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.END);
                } else if (i == 4) {
                    this.f67786v.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.CENTER);
                } else if (i == 5) {
                    this.f67786v.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.FILL);
                }
            }
            m89k();
        }
    }

    /* renamed from: c */
    private int m100c(ImageView imageView) {
        if (imageView == null) {
            return 0;
        }
        return (imageView.getWidth() - imageView.getPaddingLeft()) - imageView.getPaddingRight();
    }

    /* renamed from: d */
    private int m96d(ImageView imageView) {
        if (imageView == null) {
            return 0;
        }
        return (imageView.getHeight() - imageView.getPaddingTop()) - imageView.getPaddingBottom();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: uk.co.senab.photoview.e$a */
    /* loaded from: classes.dex */
    public class RunnableC22270a implements Runnable {

        /* renamed from: b */
        private final float f67794b;

        /* renamed from: c */
        private final float f67795c;

        /* renamed from: d */
        private final long f67796d = System.currentTimeMillis();

        /* renamed from: e */
        private final float f67797e;

        /* renamed from: f */
        private final float f67798f;

        public RunnableC22270a(float f, float f2, float f3, float f4) {
            this.f67794b = f3;
            this.f67795c = f4;
            this.f67797e = f;
            this.f67798f = f2;
        }

        @Override // java.lang.Runnable
        public void run() {
            ImageView c = View$OnTouchListenerC22267e.this.m102c();
            if (c != null) {
                float a = m88a();
                float f = this.f67797e;
                View$OnTouchListenerC22267e.this.mo116a((f + ((this.f67798f - f) * a)) / View$OnTouchListenerC22267e.this.getScale(), this.f67794b, this.f67795c);
                if (a < 1.0f) {
                    C22257b.m143a(c, this);
                }
            }
        }

        /* renamed from: a */
        private float m88a() {
            return View$OnTouchListenerC22267e.f67754e.getInterpolation(Math.min(1.0f, (((float) (System.currentTimeMillis() - this.f67796d)) * 1.0f) / View$OnTouchListenerC22267e.this.f67777f));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: uk.co.senab.photoview.e$b */
    /* loaded from: classes.dex */
    public class RunnableC22271b implements Runnable {

        /* renamed from: b */
        private final AbstractC22265d f67800b;

        /* renamed from: c */
        private int f67801c;

        /* renamed from: d */
        private int f67802d;

        public RunnableC22271b(Context context) {
            this.f67800b = AbstractC22265d.m124a(context);
        }

        /* renamed from: a */
        public void m87a() {
            if (View$OnTouchListenerC22267e.f67761m) {
                C22258a.m139a().mo135b(View$OnTouchListenerC22267e.f67760l, "Cancel Fling");
            }
            this.f67800b.mo123a(true);
        }

        /* renamed from: a */
        public void m86a(int i, int i2, int i3, int i4) {
            int i5;
            int i6;
            int i7;
            int i8;
            RectF displayRect = View$OnTouchListenerC22267e.this.getDisplayRect();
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
                this.f67801c = round;
                this.f67802d = round2;
                if (View$OnTouchListenerC22267e.f67761m) {
                    C22258a.m139a().mo135b(View$OnTouchListenerC22267e.f67760l, "fling. StartX:" + round + " StartY:" + round2 + " MaxX:" + i5 + " MaxY:" + i7);
                }
                if (round != i5 || round2 != i7) {
                    this.f67800b.mo125a(round, round2, i3, i4, i6, i5, i8, i7, 0, 0);
                }
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            ImageView c;
            if (!this.f67800b.mo122b() && (c = View$OnTouchListenerC22267e.this.m102c()) != null && this.f67800b.mo126a()) {
                int c2 = this.f67800b.mo121c();
                int d = this.f67800b.mo120d();
                if (View$OnTouchListenerC22267e.f67761m) {
                    AbstractC22259b a = C22258a.m139a();
                    a.mo135b(View$OnTouchListenerC22267e.f67760l, "fling run(). CurrentX:" + this.f67801c + " CurrentY:" + this.f67802d + " NewX:" + c2 + " NewY:" + d);
                }
                View$OnTouchListenerC22267e.this.f67788x.postTranslate(this.f67801c - c2, this.f67802d - d);
                View$OnTouchListenerC22267e eVar = View$OnTouchListenerC22267e.this;
                eVar.m97d(eVar.m95e());
                this.f67801c = c2;
                this.f67802d = d;
                C22257b.m143a(c, this);
            }
        }
    }
}
