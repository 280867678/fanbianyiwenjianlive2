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

/* renamed from: cc.shinichi.library.view.photoview.k */
/* loaded from: classes.dex */
public class PhotoViewAttacher implements View.OnLayoutChangeListener, View.OnTouchListener {

    /* renamed from: a */
    private static final int f8910a = -1;

    /* renamed from: b */
    private static final int f8911b = 0;

    /* renamed from: c */
    private static final int f8912c = 1;

    /* renamed from: d */
    private static final int f8913d = 2;

    /* renamed from: e */
    private static final int f8914e = -1;

    /* renamed from: f */
    private static final int f8915f = 0;

    /* renamed from: g */
    private static final int f8916g = 1;

    /* renamed from: h */
    private static final int f8917h = 2;

    /* renamed from: i */
    private static float f8918i = 3.0f;

    /* renamed from: j */
    private static float f8919j = 1.75f;

    /* renamed from: k */
    private static float f8920k = 1.0f;

    /* renamed from: l */
    private static int f8921l = 200;

    /* renamed from: m */
    private static int f8922m = 1;

    /* renamed from: A */
    private GestureDetector f8923A;

    /* renamed from: B */
    private CustomGestureDetector f8924B;

    /* renamed from: C */
    private OnMatrixChangedListener f8925C;

    /* renamed from: D */
    private OnPhotoTapListener f8926D;

    /* renamed from: E */
    private OnOutsidePhotoTapListener f8927E;

    /* renamed from: F */
    private OnViewTapListener f8928F;

    /* renamed from: G */
    private View.OnClickListener f8929G;

    /* renamed from: H */
    private View.OnLongClickListener f8930H;

    /* renamed from: I */
    private OnScaleChangedListener f8931I;

    /* renamed from: J */
    private OnSingleFlingListener f8932J;

    /* renamed from: K */
    private OnViewDragListener f8933K;

    /* renamed from: L */
    private RunnableC1293b f8934L;

    /* renamed from: O */
    private float f8937O;

    /* renamed from: z */
    private ImageView f8953z;

    /* renamed from: n */
    private final Matrix f8941n = new Matrix();

    /* renamed from: o */
    private final Matrix f8942o = new Matrix();

    /* renamed from: p */
    private final Matrix f8943p = new Matrix();

    /* renamed from: q */
    private final RectF f8944q = new RectF();

    /* renamed from: r */
    private final float[] f8945r = new float[9];

    /* renamed from: s */
    private Interpolator f8946s = new AccelerateDecelerateInterpolator();

    /* renamed from: t */
    private int f8947t = f8921l;

    /* renamed from: u */
    private float f8948u = f8920k;

    /* renamed from: v */
    private float f8949v = f8919j;

    /* renamed from: w */
    private float f8950w = f8918i;

    /* renamed from: x */
    private boolean f8951x = true;

    /* renamed from: y */
    private boolean f8952y = false;

    /* renamed from: M */
    private int f8935M = 2;

    /* renamed from: N */
    private int f8936N = 2;

    /* renamed from: P */
    private boolean f8938P = true;

    /* renamed from: Q */
    private ImageView.ScaleType f8939Q = ImageView.ScaleType.FIT_CENTER;

    /* renamed from: R */
    private OnGestureListener f8940R = new OnGestureListener() { // from class: cc.shinichi.library.view.photoview.k.1
        @Override // cc.shinichi.library.view.photoview.OnGestureListener
        /* renamed from: a */
        public void mo29745a(float f, float f2) {
            if (!PhotoViewAttacher.this.f8924B.m29834a()) {
                if (PhotoViewAttacher.this.f8933K != null) {
                    PhotoViewAttacher.this.f8933K.m29822a(f, f2);
                }
                PhotoViewAttacher.this.f8943p.postTranslate(f, f2);
                PhotoViewAttacher.this.m29755o();
                ViewParent parent = PhotoViewAttacher.this.f8953z.getParent();
                if (!PhotoViewAttacher.this.f8951x || PhotoViewAttacher.this.f8924B.m29834a() || PhotoViewAttacher.this.f8952y) {
                    if (parent != null) {
                        parent.requestDisallowInterceptTouchEvent(true);
                    }
                } else if ((PhotoViewAttacher.this.f8935M == 2 || ((PhotoViewAttacher.this.f8935M == 0 && f >= 1.0f) || ((PhotoViewAttacher.this.f8935M == 1 && f <= -1.0f) || ((PhotoViewAttacher.this.f8936N == 0 && f2 >= 1.0f) || (PhotoViewAttacher.this.f8936N == 1 && f2 <= -1.0f))))) && parent != null) {
                    parent.requestDisallowInterceptTouchEvent(false);
                }
            }
        }

        @Override // cc.shinichi.library.view.photoview.OnGestureListener
        /* renamed from: a */
        public void mo29743a(float f, float f2, float f3, float f4) {
            PhotoViewAttacher kVar = PhotoViewAttacher.this;
            kVar.f8934L = new RunnableC1293b(kVar.f8953z.getContext());
            RunnableC1293b bVar = PhotoViewAttacher.this.f8934L;
            PhotoViewAttacher kVar2 = PhotoViewAttacher.this;
            int a = kVar2.m29806a(kVar2.f8953z);
            PhotoViewAttacher kVar3 = PhotoViewAttacher.this;
            bVar.m29740a(a, kVar3.m29791b(kVar3.f8953z), (int) f3, (int) f4);
            PhotoViewAttacher.this.f8953z.post(PhotoViewAttacher.this.f8934L);
        }

        @Override // cc.shinichi.library.view.photoview.OnGestureListener
        /* renamed from: a */
        public void mo29744a(float f, float f2, float f3) {
            if (PhotoViewAttacher.this.m29775f() < PhotoViewAttacher.this.f8950w || f < 1.0f) {
                if (PhotoViewAttacher.this.f8931I != null) {
                    PhotoViewAttacher.this.f8931I.m29824a(f, f2, f3);
                }
                PhotoViewAttacher.this.f8943p.postScale(f, f, f2, f3);
                PhotoViewAttacher.this.m29755o();
            }
        }
    };

    public PhotoViewAttacher(ImageView imageView) {
        this.f8953z = imageView;
        imageView.setOnTouchListener(this);
        imageView.addOnLayoutChangeListener(this);
        if (!imageView.isInEditMode()) {
            this.f8937O = 0.0f;
            this.f8924B = new CustomGestureDetector(imageView.getContext(), this.f8940R);
            this.f8923A = new GestureDetector(imageView.getContext(), new GestureDetector.SimpleOnGestureListener() { // from class: cc.shinichi.library.view.photoview.k.2
                @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
                public void onLongPress(MotionEvent motionEvent) {
                    if (PhotoViewAttacher.this.f8930H != null) {
                        PhotoViewAttacher.this.f8930H.onLongClick(PhotoViewAttacher.this.f8953z);
                    }
                }

                @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
                public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
                    if (PhotoViewAttacher.this.f8932J == null || PhotoViewAttacher.this.m29775f() > PhotoViewAttacher.f8920k || motionEvent.getPointerCount() > PhotoViewAttacher.f8922m || motionEvent2.getPointerCount() > PhotoViewAttacher.f8922m) {
                        return false;
                    }
                    return PhotoViewAttacher.this.f8932J.m29823a(motionEvent, motionEvent2, f, f2);
                }
            });
            this.f8923A.setOnDoubleTapListener(new GestureDetector.OnDoubleTapListener() { // from class: cc.shinichi.library.view.photoview.k.3
                @Override // android.view.GestureDetector.OnDoubleTapListener
                public boolean onDoubleTapEvent(MotionEvent motionEvent) {
                    return false;
                }

                @Override // android.view.GestureDetector.OnDoubleTapListener
                public boolean onSingleTapConfirmed(MotionEvent motionEvent) {
                    if (PhotoViewAttacher.this.f8929G != null) {
                        PhotoViewAttacher.this.f8929G.onClick(PhotoViewAttacher.this.f8953z);
                    }
                    RectF b = PhotoViewAttacher.this.m29794b();
                    float x = motionEvent.getX();
                    float y = motionEvent.getY();
                    if (PhotoViewAttacher.this.f8928F != null) {
                        PhotoViewAttacher.this.f8928F.m29821a(PhotoViewAttacher.this.f8953z, x, y);
                    }
                    if (b == null) {
                        return false;
                    }
                    if (b.contains(x, y)) {
                        float width = (x - b.left) / b.width();
                        float height = (y - b.top) / b.height();
                        if (PhotoViewAttacher.this.f8926D == null) {
                            return true;
                        }
                        PhotoViewAttacher.this.f8926D.m29825a(PhotoViewAttacher.this.f8953z, width, height);
                        return true;
                    } else if (PhotoViewAttacher.this.f8927E == null) {
                        return false;
                    } else {
                        PhotoViewAttacher.this.f8927E.m29826a(PhotoViewAttacher.this.f8953z);
                        return false;
                    }
                }

                @Override // android.view.GestureDetector.OnDoubleTapListener
                public boolean onDoubleTap(MotionEvent motionEvent) {
                    try {
                        float f = PhotoViewAttacher.this.m29775f();
                        float x = motionEvent.getX();
                        float y = motionEvent.getY();
                        if (f < PhotoViewAttacher.this.m29783d()) {
                            PhotoViewAttacher.this.m29817a(PhotoViewAttacher.this.m29783d(), x, y, true);
                        } else if (f < PhotoViewAttacher.this.m29783d() || f >= PhotoViewAttacher.this.m29779e()) {
                            PhotoViewAttacher.this.m29817a(PhotoViewAttacher.this.m29787c(), x, y, true);
                        } else {
                            PhotoViewAttacher.this.m29817a(PhotoViewAttacher.this.m29779e(), x, y, true);
                        }
                    } catch (ArrayIndexOutOfBoundsException unused) {
                    }
                    return true;
                }
            });
        }
    }

    /* renamed from: a */
    public void m29811a(GestureDetector.OnDoubleTapListener onDoubleTapListener) {
        this.f8923A.setOnDoubleTapListener(onDoubleTapListener);
    }

    /* renamed from: a */
    public void m29802a(OnScaleChangedListener gVar) {
        this.f8931I = gVar;
    }

    /* renamed from: a */
    public void m29801a(OnSingleFlingListener hVar) {
        this.f8932J = hVar;
    }

    @Deprecated
    /* renamed from: a */
    public boolean m29820a() {
        return this.f8938P;
    }

    /* renamed from: b */
    public RectF m29794b() {
        m29753p();
        return m29777e(m29759m());
    }

    /* renamed from: a */
    public boolean m29814a(Matrix matrix) {
        if (matrix == null) {
            throw new IllegalArgumentException("Matrix cannot be null");
        } else if (this.f8953z.getDrawable() == null) {
            return false;
        } else {
            this.f8943p.set(matrix);
            m29755o();
            return true;
        }
    }

    /* renamed from: a */
    public void m29819a(float f) {
        this.f8937O = f % 360.0f;
        m29767i();
        m29786c(this.f8937O);
        m29755o();
    }

    /* renamed from: b */
    public void m29793b(float f) {
        this.f8943p.setRotate(f % 360.0f);
        m29755o();
    }

    /* renamed from: c */
    public void m29786c(float f) {
        this.f8943p.postRotate(f % 360.0f);
        m29755o();
    }

    /* renamed from: c */
    public float m29787c() {
        return this.f8948u;
    }

    /* renamed from: d */
    public void m29782d(float f) {
        Util.m29739a(f, this.f8949v, this.f8950w);
        this.f8948u = f;
    }

    /* renamed from: d */
    public float m29783d() {
        return this.f8949v;
    }

    /* renamed from: e */
    public void m29778e(float f) {
        Util.m29739a(this.f8948u, f, this.f8950w);
        this.f8949v = f;
    }

    /* renamed from: e */
    public float m29779e() {
        return this.f8950w;
    }

    /* renamed from: f */
    public void m29774f(float f) {
        Util.m29739a(this.f8948u, this.f8949v, f);
        this.f8950w = f;
    }

    /* renamed from: f */
    public float m29775f() {
        return (float) Math.sqrt(((float) Math.pow(m29813a(this.f8943p, 0), 2.0d)) + ((float) Math.pow(m29813a(this.f8943p, 3), 2.0d)));
    }

    /* renamed from: g */
    public void m29771g(float f) {
        m29816a(f, false);
    }

    /* renamed from: g */
    public ImageView.ScaleType m29772g() {
        return this.f8939Q;
    }

    /* renamed from: a */
    public void m29807a(ImageView.ScaleType scaleType) {
        if (Util.m29737a(scaleType) && scaleType != this.f8939Q) {
            this.f8939Q = scaleType;
            m29767i();
        }
    }

    @Override // android.view.View.OnLayoutChangeListener
    public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        if (i != i5 || i2 != i6 || i3 != i7 || i4 != i8) {
            m29812a(this.f8953z.getDrawable());
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00b5  */
    @Override // android.view.View.OnTouchListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouch(android.view.View r11, android.view.MotionEvent r12) {
        /*
            r10 = this;
            boolean r0 = r10.f8938P
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L_0x00c1
            r0 = r11
            android.widget.ImageView r0 = (android.widget.ImageView) r0
            boolean r0 = cc.shinichi.library.view.photoview.Util.m29736a(r0)
            if (r0 == 0) goto L_0x00c1
            int r0 = r12.getAction()
            r3 = 3
            if (r0 == r3) goto L_0x0027
            switch(r0) {
                case 0: goto L_0x001a;
                case 1: goto L_0x0027;
                default: goto L_0x0019;
            }
        L_0x0019:
            goto L_0x007d
        L_0x001a:
            android.view.ViewParent r11 = r11.getParent()
            if (r11 == 0) goto L_0x0023
            r11.requestDisallowInterceptTouchEvent(r2)
        L_0x0023:
            r10.m29751q()
            goto L_0x007d
        L_0x0027:
            float r0 = r10.m29775f()
            float r3 = r10.f8948u
            int r0 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r0 >= 0) goto L_0x0053
            android.graphics.RectF r0 = r10.m29794b()
            if (r0 == 0) goto L_0x0051
            cc.shinichi.library.view.photoview.k$a r9 = new cc.shinichi.library.view.photoview.k$a
            float r5 = r10.m29775f()
            float r6 = r10.f8948u
            float r7 = r0.centerX()
            float r8 = r0.centerY()
            r3 = r9
            r4 = r10
            r3.<init>(r5, r6, r7, r8)
            r11.post(r9)
            r11 = 1
            goto L_0x007e
        L_0x0051:
            r11 = 0
            goto L_0x007e
        L_0x0053:
            float r0 = r10.m29775f()
            float r3 = r10.f8950w
            int r0 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r0 <= 0) goto L_0x007d
            android.graphics.RectF r0 = r10.m29794b()
            if (r0 == 0) goto L_0x007d
            cc.shinichi.library.view.photoview.k$a r9 = new cc.shinichi.library.view.photoview.k$a
            float r5 = r10.m29775f()
            float r6 = r10.f8950w
            float r7 = r0.centerX()
            float r8 = r0.centerY()
            r3 = r9
            r4 = r10
            r3.<init>(r5, r6, r7, r8)
            r11.post(r9)
            r11 = 1
            goto L_0x007e
        L_0x007d:
            r11 = 0
        L_0x007e:
            cc.shinichi.library.view.photoview.b r0 = r10.f8924B
            if (r0 == 0) goto L_0x00b5
            boolean r11 = r0.m29834a()
            cc.shinichi.library.view.photoview.b r0 = r10.f8924B
            boolean r0 = r0.m29831b()
            cc.shinichi.library.view.photoview.b r3 = r10.f8924B
            boolean r3 = r3.m29833a(r12)
            if (r11 != 0) goto L_0x009e
            cc.shinichi.library.view.photoview.b r11 = r10.f8924B
            boolean r11 = r11.m29834a()
            if (r11 != 0) goto L_0x009e
            r11 = 1
            goto L_0x009f
        L_0x009e:
            r11 = 0
        L_0x009f:
            if (r0 != 0) goto L_0x00ab
            cc.shinichi.library.view.photoview.b r0 = r10.f8924B
            boolean r0 = r0.m29831b()
            if (r0 != 0) goto L_0x00ab
            r0 = 1
            goto L_0x00ac
        L_0x00ab:
            r0 = 0
        L_0x00ac:
            if (r11 == 0) goto L_0x00b1
            if (r0 == 0) goto L_0x00b1
            r1 = 1
        L_0x00b1:
            r10.f8952y = r1
            r1 = r3
            goto L_0x00b6
        L_0x00b5:
            r1 = r11
        L_0x00b6:
            android.view.GestureDetector r11 = r10.f8923A
            if (r11 == 0) goto L_0x00c1
            boolean r11 = r11.onTouchEvent(r12)
            if (r11 == 0) goto L_0x00c1
            r1 = 1
        L_0x00c1:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: cc.shinichi.library.view.photoview.PhotoViewAttacher.onTouch(android.view.View, android.view.MotionEvent):boolean");
    }

    /* renamed from: a */
    public void m29795a(boolean z) {
        this.f8951x = z;
    }

    /* renamed from: a */
    public void m29818a(float f, float f2, float f3) {
        Util.m29739a(f, f2, f3);
        this.f8948u = f;
        this.f8949v = f2;
        this.f8950w = f3;
    }

    /* renamed from: a */
    public void m29809a(View.OnLongClickListener onLongClickListener) {
        this.f8930H = onLongClickListener;
    }

    /* renamed from: a */
    public void m29810a(View.OnClickListener onClickListener) {
        this.f8929G = onClickListener;
    }

    /* renamed from: a */
    public void m29805a(OnMatrixChangedListener dVar) {
        this.f8925C = dVar;
    }

    /* renamed from: a */
    public void m29803a(OnPhotoTapListener fVar) {
        this.f8926D = fVar;
    }

    /* renamed from: a */
    public void m29804a(OnOutsidePhotoTapListener eVar) {
        this.f8927E = eVar;
    }

    /* renamed from: a */
    public void m29799a(OnViewTapListener jVar) {
        this.f8928F = jVar;
    }

    /* renamed from: a */
    public void m29800a(OnViewDragListener iVar) {
        this.f8933K = iVar;
    }

    /* renamed from: a */
    public void m29816a(float f, boolean z) {
        m29817a(f, this.f8953z.getRight() / 2, this.f8953z.getBottom() / 2, z);
    }

    /* renamed from: a */
    public void m29817a(float f, float f2, float f3, boolean z) {
        if (f < this.f8948u || f > this.f8950w) {
            throw new IllegalArgumentException("Scale must be within the range of minScale and maxScale");
        } else if (z) {
            this.f8953z.post(new RunnableC1292a(m29775f(), f, f2, f3));
        } else {
            this.f8943p.setScale(f, f, f2, f3);
            m29755o();
        }
    }

    /* renamed from: a */
    public void m29808a(Interpolator interpolator) {
        this.f8946s = interpolator;
    }

    /* renamed from: h */
    public boolean m29769h() {
        return this.f8938P;
    }

    /* renamed from: b */
    public void m29788b(boolean z) {
        this.f8938P = z;
        m29767i();
    }

    /* renamed from: i */
    public void m29767i() {
        if (this.f8938P) {
            m29812a(this.f8953z.getDrawable());
        } else {
            m29757n();
        }
    }

    /* renamed from: b */
    public void m29792b(Matrix matrix) {
        matrix.set(m29759m());
    }

    /* renamed from: c */
    public void m29785c(Matrix matrix) {
        matrix.set(this.f8943p);
    }

    /* renamed from: m */
    private Matrix m29759m() {
        this.f8942o.set(this.f8941n);
        this.f8942o.postConcat(this.f8943p);
        return this.f8942o;
    }

    /* renamed from: j */
    public Matrix m29765j() {
        return this.f8942o;
    }

    /* renamed from: a */
    public void m29815a(int i) {
        this.f8947t = i;
    }

    /* renamed from: a */
    private float m29813a(Matrix matrix, int i) {
        matrix.getValues(this.f8945r);
        return this.f8945r[i];
    }

    /* renamed from: n */
    private void m29757n() {
        this.f8943p.reset();
        m29786c(this.f8937O);
        m29781d(m29759m());
        m29753p();
    }

    /* renamed from: d */
    private void m29781d(Matrix matrix) {
        RectF e;
        this.f8953z.setImageMatrix(matrix);
        if (this.f8925C != null && (e = m29777e(matrix)) != null) {
            this.f8925C.m29827a(e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: o */
    public void m29755o() {
        if (m29753p()) {
            m29781d(m29759m());
        }
    }

    /* renamed from: e */
    private RectF m29777e(Matrix matrix) {
        Drawable drawable = this.f8953z.getDrawable();
        if (drawable == null) {
            return null;
        }
        this.f8944q.set(0.0f, 0.0f, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
        matrix.mapRect(this.f8944q);
        return this.f8944q;
    }

    /* renamed from: a */
    private void m29812a(Drawable drawable) {
        if (drawable != null) {
            float a = m29806a(this.f8953z);
            float b = m29791b(this.f8953z);
            int intrinsicWidth = drawable.getIntrinsicWidth();
            int intrinsicHeight = drawable.getIntrinsicHeight();
            this.f8941n.reset();
            float f = intrinsicWidth;
            float f2 = a / f;
            float f3 = intrinsicHeight;
            float f4 = b / f3;
            if (this.f8939Q != ImageView.ScaleType.CENTER) {
                if (this.f8939Q != ImageView.ScaleType.CENTER_CROP) {
                    if (this.f8939Q != ImageView.ScaleType.CENTER_INSIDE) {
                        RectF rectF = new RectF(0.0f, 0.0f, f, f3);
                        RectF rectF2 = new RectF(0.0f, 0.0f, a, b);
                        if (((int) this.f8937O) % 180 != 0) {
                            rectF = new RectF(0.0f, 0.0f, f3, f);
                        }
                        switch (C12914.f8957a[this.f8939Q.ordinal()]) {
                            case 1:
                                this.f8941n.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.CENTER);
                                break;
                            case 2:
                                this.f8941n.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.START);
                                break;
                            case 3:
                                this.f8941n.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.END);
                                break;
                            case 4:
                                this.f8941n.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.FILL);
                                break;
                        }
                    } else {
                        float min = Math.min(1.0f, Math.min(f2, f4));
                        this.f8941n.postScale(min, min);
                        this.f8941n.postTranslate((a - (f * min)) / 2.0f, (b - (f3 * min)) / 2.0f);
                    }
                } else {
                    float max = Math.max(f2, f4);
                    this.f8941n.postScale(max, max);
                    this.f8941n.postTranslate((a - (f * max)) / 2.0f, (b - (f3 * max)) / 2.0f);
                }
            } else {
                this.f8941n.postTranslate((a - f) / 2.0f, (b - f3) / 2.0f);
            }
            m29757n();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: PhotoViewAttacher.java */
    /* renamed from: cc.shinichi.library.view.photoview.k$4 */
    /* loaded from: classes.dex */
    public static /* synthetic */ class C12914 {

        /* renamed from: a */
        static final /* synthetic */ int[] f8957a = new int[ImageView.ScaleType.values().length];

        static {
            try {
                f8957a[ImageView.ScaleType.FIT_CENTER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f8957a[ImageView.ScaleType.FIT_START.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f8957a[ImageView.ScaleType.FIT_END.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f8957a[ImageView.ScaleType.FIT_XY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* renamed from: p */
    private boolean m29753p() {
        float f;
        RectF e = m29777e(m29759m());
        if (e == null) {
            return false;
        }
        float height = e.height();
        float width = e.width();
        float b = m29791b(this.f8953z);
        float f2 = 0.0f;
        if (height <= b) {
            switch (C12914.f8957a[this.f8939Q.ordinal()]) {
                case 2:
                    f = -e.top;
                    break;
                case 3:
                    f = (b - height) - e.top;
                    break;
                default:
                    f = ((b - height) / 2.0f) - e.top;
                    break;
            }
            this.f8936N = 2;
        } else if (e.top > 0.0f) {
            this.f8936N = 0;
            f = -e.top;
        } else if (e.bottom < b) {
            this.f8936N = 1;
            f = b - e.bottom;
        } else {
            this.f8936N = -1;
            f = 0.0f;
        }
        float a = m29806a(this.f8953z);
        if (width <= a) {
            switch (C12914.f8957a[this.f8939Q.ordinal()]) {
                case 2:
                    f2 = -e.left;
                    break;
                case 3:
                    f2 = (a - width) - e.left;
                    break;
                default:
                    f2 = ((a - width) / 2.0f) - e.left;
                    break;
            }
            this.f8935M = 2;
        } else if (e.left > 0.0f) {
            this.f8935M = 0;
            f2 = -e.left;
        } else if (e.right < a) {
            f2 = a - e.right;
            this.f8935M = 1;
        } else {
            this.f8935M = -1;
        }
        this.f8943p.postTranslate(f2, f);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public int m29806a(ImageView imageView) {
        return (imageView.getWidth() - imageView.getPaddingLeft()) - imageView.getPaddingRight();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public int m29791b(ImageView imageView) {
        return (imageView.getHeight() - imageView.getPaddingTop()) - imageView.getPaddingBottom();
    }

    /* renamed from: q */
    private void m29751q() {
        RunnableC1293b bVar = this.f8934L;
        if (bVar != null) {
            bVar.m29741a();
            this.f8934L = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: PhotoViewAttacher.java */
    /* renamed from: cc.shinichi.library.view.photoview.k$a */
    /* loaded from: classes.dex */
    public class RunnableC1292a implements Runnable {

        /* renamed from: b */
        private final float f8959b;

        /* renamed from: c */
        private final float f8960c;

        /* renamed from: d */
        private final long f8961d = System.currentTimeMillis();

        /* renamed from: e */
        private final float f8962e;

        /* renamed from: f */
        private final float f8963f;

        public RunnableC1292a(float f, float f2, float f3, float f4) {
            this.f8959b = f3;
            this.f8960c = f4;
            this.f8962e = f;
            this.f8963f = f2;
        }

        @Override // java.lang.Runnable
        public void run() {
            float a = m29742a();
            float f = this.f8962e;
            PhotoViewAttacher.this.f8940R.mo29744a((f + ((this.f8963f - f) * a)) / PhotoViewAttacher.this.m29775f(), this.f8959b, this.f8960c);
            if (a < 1.0f) {
                Compat.m29836a(PhotoViewAttacher.this.f8953z, this);
            }
        }

        /* renamed from: a */
        private float m29742a() {
            return PhotoViewAttacher.this.f8946s.getInterpolation(Math.min(1.0f, (((float) (System.currentTimeMillis() - this.f8961d)) * 1.0f) / PhotoViewAttacher.this.f8947t));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: PhotoViewAttacher.java */
    /* renamed from: cc.shinichi.library.view.photoview.k$b */
    /* loaded from: classes.dex */
    public class RunnableC1293b implements Runnable {

        /* renamed from: b */
        private final OverScroller f8965b;

        /* renamed from: c */
        private int f8966c;

        /* renamed from: d */
        private int f8967d;

        public RunnableC1293b(Context context) {
            this.f8965b = new OverScroller(context);
        }

        /* renamed from: a */
        public void m29741a() {
            this.f8965b.forceFinished(true);
        }

        /* renamed from: a */
        public void m29740a(int i, int i2, int i3, int i4) {
            int i5;
            int i6;
            int i7;
            int i8;
            RectF b = PhotoViewAttacher.this.m29794b();
            if (b != null) {
                int round = Math.round(-b.left);
                float f = i;
                if (f < b.width()) {
                    i5 = Math.round(b.width() - f);
                    i6 = 0;
                } else {
                    i6 = round;
                    i5 = i6;
                }
                int round2 = Math.round(-b.top);
                float f2 = i2;
                if (f2 < b.height()) {
                    i7 = Math.round(b.height() - f2);
                    i8 = 0;
                } else {
                    i8 = round2;
                    i7 = i8;
                }
                this.f8966c = round;
                this.f8967d = round2;
                if (round != i5 || round2 != i7) {
                    this.f8965b.fling(round, round2, i3, i4, i6, i5, i8, i7, 0, 0);
                }
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            if (!this.f8965b.isFinished() && this.f8965b.computeScrollOffset()) {
                int currX = this.f8965b.getCurrX();
                int currY = this.f8965b.getCurrY();
                PhotoViewAttacher.this.f8943p.postTranslate(this.f8966c - currX, this.f8967d - currY);
                PhotoViewAttacher.this.m29755o();
                this.f8966c = currX;
                this.f8967d = currY;
                Compat.m29836a(PhotoViewAttacher.this.f8953z, this);
            }
        }
    }
}
