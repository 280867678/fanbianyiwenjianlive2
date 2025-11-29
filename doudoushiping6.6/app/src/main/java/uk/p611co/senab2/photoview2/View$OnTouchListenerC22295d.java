package uk.p611co.senab2.photoview2;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.support.annotation.AbstractC0209ag;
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
import uk.p611co.senab2.photoview2.p615a.AbstractC22283d;
import uk.p611co.senab2.photoview2.p615a.AbstractC22284e;
import uk.p611co.senab2.photoview2.p615a.C22285f;
import uk.p611co.senab2.photoview2.p616b.AbstractC22288b;
import uk.p611co.senab2.photoview2.p616b.C22287a;
import uk.p611co.senab2.photoview2.p617c.AbstractC22294d;

/* renamed from: uk.co.senab2.photoview2.d */
/* loaded from: classes.dex */
public class View$OnTouchListenerC22295d implements View.OnTouchListener, ViewTreeObserver.OnGlobalLayoutListener, AbstractC22284e, AbstractC22290c {

    /* renamed from: f */
    static final int f67827f = -1;

    /* renamed from: g */
    static final int f67828g = 0;

    /* renamed from: h */
    static final int f67829h = 1;

    /* renamed from: i */
    static final int f67830i = 2;

    /* renamed from: A */
    private AbstractC22300c f67834A;

    /* renamed from: B */
    private AbstractC22301d f67835B;

    /* renamed from: C */
    private AbstractC22304g f67836C;

    /* renamed from: D */
    private View.OnLongClickListener f67837D;

    /* renamed from: E */
    private AbstractC22302e f67838E;

    /* renamed from: F */
    private AbstractC22303f f67839F;

    /* renamed from: G */
    private int f67840G;

    /* renamed from: H */
    private int f67841H;

    /* renamed from: I */
    private int f67842I;

    /* renamed from: J */
    private int f67843J;

    /* renamed from: K */
    private RunnableC22299b f67844K;

    /* renamed from: L */
    private int f67845L;

    /* renamed from: M */
    private float f67846M;

    /* renamed from: N */
    private boolean f67847N;

    /* renamed from: O */
    private ImageView.ScaleType f67848O;

    /* renamed from: a */
    int f67849a;

    /* renamed from: m */
    private Interpolator f67850m;

    /* renamed from: n */
    private float f67851n;

    /* renamed from: o */
    private float f67852o;

    /* renamed from: p */
    private float f67853p;

    /* renamed from: q */
    private boolean f67854q;

    /* renamed from: r */
    private boolean f67855r;

    /* renamed from: s */
    private WeakReference<ImageView> f67856s;

    /* renamed from: t */
    private GestureDetector f67857t;

    /* renamed from: u */
    private AbstractC22283d f67858u;

    /* renamed from: v */
    private final Matrix f67859v;

    /* renamed from: w */
    private final Matrix f67860w;

    /* renamed from: x */
    private final Matrix f67861x;

    /* renamed from: y */
    private final RectF f67862y;

    /* renamed from: z */
    private final float[] f67863z;

    /* renamed from: k */
    private static final String f67832k = "PhotoViewAttacher";

    /* renamed from: l */
    private static final boolean f67833l = Log.isLoggable(f67832k, 3);

    /* renamed from: j */
    static int f67831j = 1;

    /* renamed from: uk.co.senab2.photoview2.d$c */
    /* loaded from: classes.dex */
    public interface AbstractC22300c {
        /* renamed from: a */
        void m5a(RectF rectF);
    }

    /* renamed from: uk.co.senab2.photoview2.d$d */
    /* loaded from: classes.dex */
    public interface AbstractC22301d {
        /* renamed from: a */
        void mo4a();

        /* renamed from: a */
        void mo3a(View view, float f, float f2);
    }

    /* renamed from: uk.co.senab2.photoview2.d$e */
    /* loaded from: classes.dex */
    public interface AbstractC22302e {
        /* renamed from: a */
        void m2a(float f, float f2, float f3);
    }

    /* renamed from: uk.co.senab2.photoview2.d$f */
    /* loaded from: classes.dex */
    public interface AbstractC22303f {
        /* renamed from: a */
        boolean m1a(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2);
    }

    /* renamed from: uk.co.senab2.photoview2.d$g */
    /* loaded from: classes.dex */
    public interface AbstractC22304g {
        /* renamed from: a */
        void mo0a(View view, float f, float f2);
    }

    @Override // uk.p611co.senab2.photoview2.AbstractC22290c
    public AbstractC22290c getIPhotoViewImplementation() {
        return this;
    }

    /* renamed from: b */
    private static void m32b(float f, float f2, float f3) {
        if (f >= f2) {
            throw new IllegalArgumentException("Minimum zoom has to be less than Medium zoom. Call setMinimumZoom() with a more appropriate value");
        } else if (f2 >= f3) {
            throw new IllegalArgumentException("Medium zoom has to be less than Maximum zoom. Call setMaximumZoom() with a more appropriate value");
        }
    }

    /* renamed from: a */
    private static boolean m36a(ImageView imageView) {
        return (imageView == null || imageView.getDrawable() == null) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: uk.co.senab2.photoview2.d$2 */
    /* loaded from: classes.dex */
    public static /* synthetic */ class C222972 {

        /* renamed from: a */
        static final /* synthetic */ int[] f67865a = new int[ImageView.ScaleType.values().length];

        static {
            try {
                f67865a[ImageView.ScaleType.MATRIX.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f67865a[ImageView.ScaleType.FIT_START.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f67865a[ImageView.ScaleType.FIT_END.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f67865a[ImageView.ScaleType.FIT_CENTER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f67865a[ImageView.ScaleType.FIT_XY.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* renamed from: a */
    private static boolean m37a(ImageView.ScaleType scaleType) {
        if (scaleType == null) {
            return false;
        }
        if (C222972.f67865a[scaleType.ordinal()] != 1) {
            return true;
        }
        throw new IllegalArgumentException(scaleType.name() + " is not supported in PhotoView");
    }

    /* renamed from: b */
    private static void m30b(ImageView imageView) {
        if (imageView != null && !(imageView instanceof AbstractC22290c) && !ImageView.ScaleType.MATRIX.equals(imageView.getScaleType())) {
            imageView.setScaleType(ImageView.ScaleType.MATRIX);
        }
    }

    public View$OnTouchListenerC22295d(ImageView imageView) {
        this(imageView, true);
    }

    public View$OnTouchListenerC22295d(ImageView imageView, boolean z) {
        this.f67850m = new AccelerateDecelerateInterpolator();
        this.f67849a = 200;
        this.f67851n = 1.0f;
        this.f67852o = 1.75f;
        this.f67853p = 3.0f;
        this.f67854q = true;
        this.f67855r = false;
        this.f67859v = new Matrix();
        this.f67860w = new Matrix();
        this.f67861x = new Matrix();
        this.f67862y = new RectF();
        this.f67863z = new float[9];
        this.f67845L = 2;
        this.f67848O = ImageView.ScaleType.FIT_CENTER;
        this.f67856s = new WeakReference<>(imageView);
        imageView.setDrawingCacheEnabled(true);
        imageView.setOnTouchListener(this);
        ViewTreeObserver viewTreeObserver = imageView.getViewTreeObserver();
        if (viewTreeObserver != null) {
            viewTreeObserver.addOnGlobalLayoutListener(this);
        }
        m30b(imageView);
        if (!imageView.isInEditMode()) {
            this.f67858u = C22285f.m67a(imageView.getContext(), this);
            this.f67857t = new GestureDetector(imageView.getContext(), new GestureDetector.SimpleOnGestureListener() { // from class: uk.co.senab2.photoview2.d.1
                @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
                public void onLongPress(MotionEvent motionEvent) {
                    if (View$OnTouchListenerC22295d.this.m28c() != null && View$OnTouchListenerC22295d.this.f67837D != null && View$OnTouchListenerC22295d.this.m28c().getY() == 0.0f && View$OnTouchListenerC22295d.this.m28c().getX() == 0.0f) {
                        View$OnTouchListenerC22295d.this.f67837D.onLongClick(View$OnTouchListenerC22295d.this.m28c());
                    }
                }

                @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
                public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
                    if (View$OnTouchListenerC22295d.this.f67839F == null || View$OnTouchListenerC22295d.this.getScale() > 1.0f || MotionEventCompat.getPointerCount(motionEvent) > View$OnTouchListenerC22295d.f67831j || MotionEventCompat.getPointerCount(motionEvent2) > View$OnTouchListenerC22295d.f67831j) {
                        return false;
                    }
                    return View$OnTouchListenerC22295d.this.f67839F.m1a(motionEvent, motionEvent2, f, f2);
                }
            });
            this.f67857t.setOnDoubleTapListener(new GestureDetector$OnDoubleTapListenerC22286b(this));
            this.f67846M = 0.0f;
            setZoomable(z);
        }
    }

    @Override // uk.p611co.senab2.photoview2.AbstractC22290c
    public void setOnDoubleTapListener(GestureDetector.OnDoubleTapListener onDoubleTapListener) {
        if (onDoubleTapListener != null) {
            this.f67857t.setOnDoubleTapListener(onDoubleTapListener);
        } else {
            this.f67857t.setOnDoubleTapListener(new GestureDetector$OnDoubleTapListenerC22286b(this));
        }
    }

    @Override // uk.p611co.senab2.photoview2.AbstractC22290c
    public void setOnScaleChangeListener(AbstractC22302e eVar) {
        this.f67838E = eVar;
    }

    @Override // uk.p611co.senab2.photoview2.AbstractC22290c
    public void setOnSingleFlingListener(AbstractC22303f fVar) {
        this.f67839F = fVar;
    }

    @Override // uk.p611co.senab2.photoview2.AbstractC22290c
    /* renamed from: b */
    public boolean mo33b() {
        return this.f67847N;
    }

    /* renamed from: a */
    public void m46a() {
        WeakReference<ImageView> weakReference = this.f67856s;
        if (weakReference != null) {
            ImageView imageView = weakReference.get();
            if (imageView != null) {
                ViewTreeObserver viewTreeObserver = imageView.getViewTreeObserver();
                if (viewTreeObserver != null && viewTreeObserver.isAlive()) {
                    viewTreeObserver.removeGlobalOnLayoutListener(this);
                }
                imageView.setOnTouchListener(null);
                m12k();
            }
            GestureDetector gestureDetector = this.f67857t;
            if (gestureDetector != null) {
                gestureDetector.setOnDoubleTapListener(null);
            }
            this.f67834A = null;
            this.f67835B = null;
            this.f67836C = null;
            this.f67856s = null;
        }
    }

    @Override // uk.p611co.senab2.photoview2.AbstractC22290c
    public RectF getDisplayRect() {
        m9n();
        return m23d(m13j());
    }

    @Override // uk.p611co.senab2.photoview2.AbstractC22290c
    /* renamed from: a */
    public boolean mo41a(Matrix matrix) {
        if (matrix != null) {
            ImageView c = m28c();
            if (c == null || c.getDrawable() == null) {
                return false;
            }
            this.f67861x.set(matrix);
            m19e(m13j());
            m9n();
            return true;
        }
        throw new IllegalArgumentException("Matrix cannot be null");
    }

    /* renamed from: a */
    public void m45a(float f) {
        this.f67846M = f % 360.0f;
        m17f();
        setRotationBy(this.f67846M);
        m11l();
    }

    @Override // uk.p611co.senab2.photoview2.AbstractC22290c
    public void setRotationTo(float f) {
        this.f67861x.setRotate(f % 360.0f);
        m11l();
    }

    @Override // uk.p611co.senab2.photoview2.AbstractC22290c
    public void setRotationBy(float f) {
        this.f67861x.postRotate(f % 360.0f);
        m11l();
    }

    /* renamed from: c */
    public ImageView m28c() {
        WeakReference<ImageView> weakReference = this.f67856s;
        ImageView imageView = weakReference != null ? weakReference.get() : null;
        if (imageView == null) {
            m46a();
            C22287a.m65a().mo59c(f67832k, "ImageView no longer exists. You should not use this PhotoViewAttacher any more.");
        }
        return imageView;
    }

    @Override // uk.p611co.senab2.photoview2.AbstractC22290c
    public float getMinimumScale() {
        return this.f67851n;
    }

    @Override // uk.p611co.senab2.photoview2.AbstractC22290c
    public float getMediumScale() {
        return this.f67852o;
    }

    @Override // uk.p611co.senab2.photoview2.AbstractC22290c
    public float getMaximumScale() {
        return this.f67853p;
    }

    @Override // uk.p611co.senab2.photoview2.AbstractC22290c
    public float getScale() {
        return (float) Math.sqrt(((float) Math.pow(m40a(this.f67861x, 0), 2.0d)) + ((float) Math.pow(m40a(this.f67861x, 3), 2.0d)));
    }

    @Override // uk.p611co.senab2.photoview2.AbstractC22290c
    public ImageView.ScaleType getScaleType() {
        return this.f67848O;
    }

    @Override // uk.p611co.senab2.photoview2.p615a.AbstractC22284e
    /* renamed from: a */
    public void mo44a(float f, float f2) {
        if (!this.f67858u.mo70a()) {
            if (f67833l) {
                C22287a.m65a().mo61b(f67832k, String.format("onDrag: dx: %.2f. dy: %.2f", Float.valueOf(f), Float.valueOf(f2)));
            }
            ImageView c = m28c();
            this.f67861x.postTranslate(f, f2);
            m11l();
            ViewParent parent = c.getParent();
            if (this.f67854q && !this.f67858u.mo70a() && !this.f67855r) {
                int i = this.f67845L;
                if ((i == 2 || ((i == 0 && f >= 1.0f) || (this.f67845L == 1 && f <= -1.0f))) && parent != null) {
                    parent.requestDisallowInterceptTouchEvent(false);
                }
            } else if (parent != null) {
                parent.requestDisallowInterceptTouchEvent(true);
            }
        }
    }

    @Override // uk.p611co.senab2.photoview2.p615a.AbstractC22284e
    /* renamed from: a */
    public void mo42a(float f, float f2, float f3, float f4) {
        if (f67833l) {
            AbstractC22288b a = C22287a.m65a();
            a.mo61b(f67832k, "onFling. sX: " + f + " sY: " + f2 + " Vx: " + f3 + " Vy: " + f4);
        }
        ImageView c = m28c();
        this.f67844K = new RunnableC22299b(c.getContext());
        this.f67844K.m6a(m26c(c), m22d(c), (int) f3, (int) f4);
        c.post(this.f67844K);
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        ImageView c = m28c();
        if (c == null) {
            return;
        }
        if (this.f67847N) {
            int top2 = c.getTop();
            int right = c.getRight();
            int bottom = c.getBottom();
            int left = c.getLeft();
            if (top2 != this.f67840G || bottom != this.f67842I || left != this.f67843J || right != this.f67841H) {
                m39a(c.getDrawable());
                this.f67840G = top2;
                this.f67841H = right;
                this.f67842I = bottom;
                this.f67843J = left;
                return;
            }
            return;
        }
        m39a(c.getDrawable());
    }

    @Override // uk.p611co.senab2.photoview2.p615a.AbstractC22284e
    /* renamed from: a */
    public void mo43a(float f, float f2, float f3) {
        if (f67833l) {
            C22287a.m65a().mo61b(f67832k, String.format("onScale: scale: %.2f. fX: %.2f. fY: %.2f", Float.valueOf(f), Float.valueOf(f2), Float.valueOf(f3)));
        }
        if (getScale() >= this.f67853p && f >= 1.0f) {
            return;
        }
        if (getScale() > this.f67851n || f > 1.0f) {
            AbstractC22302e eVar = this.f67838E;
            if (eVar != null) {
                eVar.m2a(f, f2, f3);
            }
            this.f67861x.postScale(f, f, f2, f3);
            m11l();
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
            boolean r0 = r10.f67847N
            r1 = 0
            r2 = 1
            if (r0 == 0) goto La1
            r0 = r11
            android.widget.ImageView r0 = (android.widget.ImageView) r0
            boolean r0 = m36a(r0)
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
            float r3 = r10.f67851n
            int r0 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r0 >= 0) goto L5d
            android.graphics.RectF r0 = r10.getDisplayRect()
            if (r0 == 0) goto L5d
            uk.co.senab2.photoview2.d$a r9 = new uk.co.senab2.photoview2.d$a
            float r5 = r10.getScale()
            float r6 = r10.f67851n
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
            uk.co.senab2.photoview2.b.b r11 = uk.p611co.senab2.photoview2.p616b.C22287a.m65a()
            java.lang.String r0 = "PhotoViewAttacher"
            java.lang.String r3 = "onTouch getParent() returned null"
            r11.mo59c(r0, r3)
        L5a:
            r10.m12k()
        L5d:
            r11 = 0
        L5e:
            uk.co.senab2.photoview2.a.d r0 = r10.f67858u
            if (r0 == 0) goto L95
            boolean r11 = r0.mo70a()
            uk.co.senab2.photoview2.a.d r0 = r10.f67858u
            boolean r0 = r0.mo69b()
            uk.co.senab2.photoview2.a.d r3 = r10.f67858u
            boolean r3 = r3.mo68c(r12)
            if (r11 != 0) goto L7e
            uk.co.senab2.photoview2.a.d r11 = r10.f67858u
            boolean r11 = r11.mo70a()
            if (r11 != 0) goto L7e
            r11 = 1
            goto L7f
        L7e:
            r11 = 0
        L7f:
            if (r0 != 0) goto L8b
            uk.co.senab2.photoview2.a.d r0 = r10.f67858u
            boolean r0 = r0.mo69b()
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
            r10.f67855r = r1
            r1 = r3
            goto L96
        L95:
            r1 = r11
        L96:
            android.view.GestureDetector r11 = r10.f67857t
            if (r11 == 0) goto La1
            boolean r11 = r11.onTouchEvent(r12)
            if (r11 == 0) goto La1
            r1 = 1
        La1:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: uk.p611co.senab2.photoview2.View$OnTouchListenerC22295d.onTouch(android.view.View, android.view.MotionEvent):boolean");
    }

    @Override // uk.p611co.senab2.photoview2.AbstractC22290c
    public void setAllowParentInterceptOnEdge(boolean z) {
        this.f67854q = z;
    }

    @Override // uk.p611co.senab2.photoview2.AbstractC22290c
    public void setMinimumScale(float f) {
        m32b(f, this.f67852o, this.f67853p);
        this.f67851n = f;
    }

    @Override // uk.p611co.senab2.photoview2.AbstractC22290c
    public void setMediumScale(float f) {
        m32b(this.f67851n, f, this.f67853p);
        this.f67852o = f;
    }

    @Override // uk.p611co.senab2.photoview2.AbstractC22290c
    public void setMaximumScale(float f) {
        m32b(this.f67851n, this.f67852o, f);
        this.f67853p = f;
    }

    @Override // uk.p611co.senab2.photoview2.AbstractC22290c
    public void setScaleLevels(float f, float f2, float f3) {
        m32b(f, f2, f3);
        this.f67851n = f;
        this.f67852o = f2;
        this.f67853p = f3;
    }

    @Override // uk.p611co.senab2.photoview2.AbstractC22290c
    public void setOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        this.f67837D = onLongClickListener;
    }

    @Override // uk.p611co.senab2.photoview2.AbstractC22290c
    public void setOnMatrixChangeListener(AbstractC22300c cVar) {
        this.f67834A = cVar;
    }

    @Override // uk.p611co.senab2.photoview2.AbstractC22290c
    public void setOnPhotoTapListener(AbstractC22301d dVar) {
        this.f67835B = dVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @AbstractC0209ag
    /* renamed from: d */
    public AbstractC22301d m24d() {
        return this.f67835B;
    }

    @Override // uk.p611co.senab2.photoview2.AbstractC22290c
    public void setOnViewTapListener(AbstractC22304g gVar) {
        this.f67836C = gVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @AbstractC0209ag
    /* renamed from: e */
    public AbstractC22304g m20e() {
        return this.f67836C;
    }

    @Override // uk.p611co.senab2.photoview2.AbstractC22290c
    public void setScale(float f) {
        setScale(f, false);
    }

    @Override // uk.p611co.senab2.photoview2.AbstractC22290c
    public void setScale(float f, boolean z) {
        ImageView c = m28c();
        if (c != null) {
            setScale(f, c.getRight() / 2, c.getBottom() / 2, z);
        }
    }

    @Override // uk.p611co.senab2.photoview2.AbstractC22290c
    public void setScale(float f, float f2, float f3, boolean z) {
        ImageView c = m28c();
        if (c == null) {
            return;
        }
        if (f < this.f67851n || f > this.f67853p) {
            C22287a.m65a().mo59c(f67832k, "Scale must be within the range of minScale and maxScale");
        } else if (z) {
            c.post(new RunnableC22298a(getScale(), f, f2, f3));
        } else {
            this.f67861x.setScale(f, f, f2, f3);
            m11l();
        }
    }

    /* renamed from: a */
    public void m38a(Interpolator interpolator) {
        this.f67850m = interpolator;
    }

    @Override // uk.p611co.senab2.photoview2.AbstractC22290c
    public void setScaleType(ImageView.ScaleType scaleType) {
        if (m37a(scaleType) && scaleType != this.f67848O) {
            this.f67848O = scaleType;
            m17f();
        }
    }

    @Override // uk.p611co.senab2.photoview2.AbstractC22290c
    public void setZoomable(boolean z) {
        this.f67847N = z;
        m17f();
    }

    /* renamed from: f */
    public void m17f() {
        ImageView c = m28c();
        if (c == null) {
            return;
        }
        if (this.f67847N) {
            m30b(c);
            m39a(c.getDrawable());
            return;
        }
        m15h();
    }

    @Override // uk.p611co.senab2.photoview2.AbstractC22290c
    /* renamed from: b */
    public void mo31b(Matrix matrix) {
        matrix.set(m13j());
    }

    /* renamed from: c */
    public void m27c(Matrix matrix) {
        matrix.set(this.f67861x);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: j */
    public Matrix m13j() {
        this.f67860w.set(this.f67859v);
        this.f67860w.postConcat(this.f67861x);
        return this.f67860w;
    }

    /* renamed from: k */
    private void m12k() {
        RunnableC22299b bVar = this.f67844K;
        if (bVar != null) {
            bVar.m7a();
            this.f67844K = null;
        }
    }

    /* renamed from: g */
    public Matrix m16g() {
        return this.f67860w;
    }

    /* renamed from: l */
    private void m11l() {
        if (m9n()) {
            m19e(m13j());
        }
    }

    /* renamed from: m */
    private void m10m() {
        ImageView c = m28c();
        if (c != null && !(c instanceof AbstractC22290c) && !ImageView.ScaleType.MATRIX.equals(c.getScaleType())) {
            throw new IllegalStateException("The ImageView's ScaleType has been changed since attaching a PhotoViewAttacher. You should call setScaleType on the PhotoViewAttacher instead of on the ImageView");
        }
    }

    /* renamed from: n */
    private boolean m9n() {
        RectF d;
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        ImageView c = m28c();
        if (c == null || (d = m23d(m13j())) == null) {
            return false;
        }
        float height = d.height();
        float width = d.width();
        float d2 = m22d(c);
        float f7 = 0.0f;
        if (height <= d2) {
            int i = C222972.f67865a[this.f67848O.ordinal()];
            if (i != 2) {
                if (i != 3) {
                    d2 = (d2 - height) / 2.0f;
                    f6 = d.top;
                } else {
                    d2 -= height;
                    f6 = d.top;
                }
                f = d2 - f6;
            } else {
                f5 = d.top;
                f = -f5;
            }
        } else if (d.top > 0.0f) {
            f5 = d.top;
            f = -f5;
        } else if (d.bottom < d2) {
            f6 = d.bottom;
            f = d2 - f6;
        } else {
            f = 0.0f;
        }
        float c2 = m26c(c);
        if (width <= c2) {
            int i2 = C222972.f67865a[this.f67848O.ordinal()];
            if (i2 != 2) {
                if (i2 != 3) {
                    f3 = (c2 - width) / 2.0f;
                    f4 = d.left;
                } else {
                    f3 = c2 - width;
                    f4 = d.left;
                }
                f2 = f3 - f4;
            } else {
                f2 = -d.left;
            }
            f7 = f2;
            this.f67845L = 2;
        } else if (d.left > 0.0f) {
            this.f67845L = 0;
            f7 = -d.left;
        } else if (d.right < c2) {
            f7 = c2 - d.right;
            this.f67845L = 1;
        } else {
            this.f67845L = -1;
        }
        this.f67861x.postTranslate(f7, f);
        return true;
    }

    /* renamed from: d */
    private RectF m23d(Matrix matrix) {
        Drawable drawable;
        ImageView c = m28c();
        if (c == null || (drawable = c.getDrawable()) == null) {
            return null;
        }
        this.f67862y.set(0.0f, 0.0f, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
        matrix.mapRect(this.f67862y);
        return this.f67862y;
    }

    @Override // uk.p611co.senab2.photoview2.AbstractC22290c
    public Bitmap getVisibleRectangleBitmap() {
        ImageView c = m28c();
        if (c == null) {
            return null;
        }
        return c.getDrawingCache();
    }

    @Override // uk.p611co.senab2.photoview2.AbstractC22290c
    public void setZoomTransitionDuration(int i) {
        if (i < 0) {
            i = 200;
        }
        this.f67849a = i;
    }

    /* renamed from: a */
    private float m40a(Matrix matrix, int i) {
        matrix.getValues(this.f67863z);
        return this.f67863z[i];
    }

    /* renamed from: h */
    public void m15h() {
        this.f67861x.reset();
        setRotationBy(this.f67846M);
        m19e(m13j());
        m9n();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public void m19e(Matrix matrix) {
        RectF d;
        ImageView c = m28c();
        if (c != null) {
            m10m();
            c.setImageMatrix(matrix);
            if (this.f67834A != null && (d = m23d(matrix)) != null) {
                this.f67834A.m5a(d);
            }
        }
    }

    /* renamed from: a */
    private void m39a(Drawable drawable) {
        ImageView c = m28c();
        if (c != null && drawable != null) {
            float c2 = m26c(c);
            float d = m22d(c);
            int intrinsicWidth = drawable.getIntrinsicWidth();
            int intrinsicHeight = drawable.getIntrinsicHeight();
            this.f67859v.reset();
            float f = intrinsicWidth;
            float f2 = c2 / f;
            float f3 = intrinsicHeight;
            float f4 = d / f3;
            if (this.f67848O == ImageView.ScaleType.CENTER) {
                this.f67859v.postTranslate((c2 - f) / 2.0f, (d - f3) / 2.0f);
            } else if (this.f67848O == ImageView.ScaleType.CENTER_CROP) {
                float max = Math.max(f2, f4);
                this.f67859v.postScale(max, max);
                this.f67859v.postTranslate((c2 - (f * max)) / 2.0f, (d - (f3 * max)) / 2.0f);
            } else if (this.f67848O == ImageView.ScaleType.CENTER_INSIDE) {
                float min = Math.min(1.0f, Math.min(f2, f4));
                this.f67859v.postScale(min, min);
                this.f67859v.postTranslate((c2 - (f * min)) / 2.0f, (d - (f3 * min)) / 2.0f);
            } else {
                RectF rectF = new RectF(0.0f, 0.0f, f, f3);
                RectF rectF2 = new RectF(0.0f, 0.0f, c2, d);
                if (((int) this.f67846M) % 180 != 0) {
                    rectF = new RectF(0.0f, 0.0f, f3, f);
                }
                int i = C222972.f67865a[this.f67848O.ordinal()];
                if (i == 2) {
                    this.f67859v.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.START);
                } else if (i == 3) {
                    this.f67859v.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.END);
                } else if (i == 4) {
                    this.f67859v.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.CENTER);
                } else if (i == 5) {
                    this.f67859v.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.FILL);
                }
            }
            m15h();
        }
    }

    /* renamed from: c */
    private int m26c(ImageView imageView) {
        if (imageView == null) {
            return 0;
        }
        return (imageView.getWidth() - imageView.getPaddingLeft()) - imageView.getPaddingRight();
    }

    /* renamed from: d */
    private int m22d(ImageView imageView) {
        if (imageView == null) {
            return 0;
        }
        return (imageView.getHeight() - imageView.getPaddingTop()) - imageView.getPaddingBottom();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: uk.co.senab2.photoview2.d$a */
    /* loaded from: classes.dex */
    public class RunnableC22298a implements Runnable {

        /* renamed from: b */
        private final float f67867b;

        /* renamed from: c */
        private final float f67868c;

        /* renamed from: d */
        private final long f67869d = System.currentTimeMillis();

        /* renamed from: e */
        private final float f67870e;

        /* renamed from: f */
        private final float f67871f;

        public RunnableC22298a(float f, float f2, float f3, float f4) {
            this.f67867b = f3;
            this.f67868c = f4;
            this.f67870e = f;
            this.f67871f = f2;
        }

        @Override // java.lang.Runnable
        public void run() {
            ImageView c = View$OnTouchListenerC22295d.this.m28c();
            if (c != null) {
                float a = m8a();
                float f = this.f67870e;
                View$OnTouchListenerC22295d.this.mo43a((f + ((this.f67871f - f) * a)) / View$OnTouchListenerC22295d.this.getScale(), this.f67867b, this.f67868c);
                if (a < 1.0f) {
                    C22278a.m76a(c, this);
                }
            }
        }

        /* renamed from: a */
        private float m8a() {
            return View$OnTouchListenerC22295d.this.f67850m.getInterpolation(Math.min(1.0f, (((float) (System.currentTimeMillis() - this.f67869d)) * 1.0f) / View$OnTouchListenerC22295d.this.f67849a));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: uk.co.senab2.photoview2.d$b */
    /* loaded from: classes.dex */
    public class RunnableC22299b implements Runnable {

        /* renamed from: b */
        private final AbstractC22294d f67873b;

        /* renamed from: c */
        private int f67874c;

        /* renamed from: d */
        private int f67875d;

        public RunnableC22299b(Context context) {
            this.f67873b = AbstractC22294d.m51a(context);
        }

        /* renamed from: a */
        public void m7a() {
            if (View$OnTouchListenerC22295d.f67833l) {
                C22287a.m65a().mo61b(View$OnTouchListenerC22295d.f67832k, "Cancel Fling");
            }
            this.f67873b.mo50a(true);
        }

        /* renamed from: a */
        public void m6a(int i, int i2, int i3, int i4) {
            int i5;
            int i6;
            int i7;
            int i8;
            RectF displayRect = View$OnTouchListenerC22295d.this.getDisplayRect();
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
                this.f67874c = round;
                this.f67875d = round2;
                if (View$OnTouchListenerC22295d.f67833l) {
                    C22287a.m65a().mo61b(View$OnTouchListenerC22295d.f67832k, "fling. StartX:" + round + " StartY:" + round2 + " MaxX:" + i5 + " MaxY:" + i7);
                }
                if (round != i5 || round2 != i7) {
                    this.f67873b.mo52a(round, round2, i3, i4, i6, i5, i8, i7, 0, 0);
                }
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            ImageView c;
            if (!this.f67873b.mo49b() && (c = View$OnTouchListenerC22295d.this.m28c()) != null && this.f67873b.mo53a()) {
                int c2 = this.f67873b.mo48c();
                int d = this.f67873b.mo47d();
                if (View$OnTouchListenerC22295d.f67833l) {
                    AbstractC22288b a = C22287a.m65a();
                    a.mo61b(View$OnTouchListenerC22295d.f67832k, "fling run(). CurrentX:" + this.f67874c + " CurrentY:" + this.f67875d + " NewX:" + c2 + " NewY:" + d);
                }
                View$OnTouchListenerC22295d.this.f67861x.postTranslate(this.f67874c - c2, this.f67875d - d);
                View$OnTouchListenerC22295d dVar = View$OnTouchListenerC22295d.this;
                dVar.m19e(dVar.m13j());
                this.f67874c = c2;
                this.f67875d = d;
                C22278a.m76a(c, this);
            }
        }
    }
}
