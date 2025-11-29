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
    private static final int f10434a = -1;

    /* renamed from: b */
    private static final int f10435b = 0;

    /* renamed from: c */
    private static final int f10436c = 1;

    /* renamed from: d */
    private static final int f10437d = 2;

    /* renamed from: e */
    private static final int f10438e = -1;

    /* renamed from: f */
    private static final int f10439f = 0;

    /* renamed from: g */
    private static final int f10440g = 1;

    /* renamed from: h */
    private static final int f10441h = 2;

    /* renamed from: i */
    private static float f10442i = 3.0f;

    /* renamed from: j */
    private static float f10443j = 1.75f;

    /* renamed from: k */
    private static float f10444k = 1.0f;

    /* renamed from: l */
    private static int f10445l = 200;

    /* renamed from: m */
    private static int f10446m = 1;

    /* renamed from: A */
    private GestureDetector f10447A;

    /* renamed from: B */
    private CustomGestureDetector f10448B;

    /* renamed from: C */
    private OnMatrixChangedListener f10449C;

    /* renamed from: D */
    private OnPhotoTapListener f10450D;

    /* renamed from: E */
    private OnOutsidePhotoTapListener f10451E;

    /* renamed from: F */
    private OnViewTapListener f10452F;

    /* renamed from: G */
    private View.OnClickListener f10453G;

    /* renamed from: H */
    private View.OnLongClickListener f10454H;

    /* renamed from: I */
    private OnScaleChangedListener f10455I;

    /* renamed from: J */
    private OnSingleFlingListener f10456J;

    /* renamed from: K */
    private OnViewDragListener f10457K;

    /* renamed from: L */
    private RunnableC1499b f10458L;

    /* renamed from: O */
    private float f10461O;

    /* renamed from: z */
    private ImageView f10477z;

    /* renamed from: n */
    private final Matrix f10465n = new Matrix();

    /* renamed from: o */
    private final Matrix f10466o = new Matrix();

    /* renamed from: p */
    private final Matrix f10467p = new Matrix();

    /* renamed from: q */
    private final RectF f10468q = new RectF();

    /* renamed from: r */
    private final float[] f10469r = new float[9];

    /* renamed from: s */
    private Interpolator f10470s = new AccelerateDecelerateInterpolator();

    /* renamed from: t */
    private int f10471t = f10445l;

    /* renamed from: u */
    private float f10472u = f10444k;

    /* renamed from: v */
    private float f10473v = f10443j;

    /* renamed from: w */
    private float f10474w = f10442i;

    /* renamed from: x */
    private boolean f10475x = true;

    /* renamed from: y */
    private boolean f10476y = false;

    /* renamed from: M */
    private int f10459M = 2;

    /* renamed from: N */
    private int f10460N = 2;

    /* renamed from: P */
    private boolean f10462P = true;

    /* renamed from: Q */
    private ImageView.ScaleType f10463Q = ImageView.ScaleType.FIT_CENTER;

    /* renamed from: R */
    private OnGestureListener f10464R = new OnGestureListener() { // from class: cc.shinichi.library.view.photoview.k.1
        @Override // cc.shinichi.library.view.photoview.OnGestureListener
        /* renamed from: a */
        public void mo33602a(float f, float f2) {
            if (!PhotoViewAttacher.this.f10448B.m33691a()) {
                if (PhotoViewAttacher.this.f10457K != null) {
                    PhotoViewAttacher.this.f10457K.m33679a(f, f2);
                }
                PhotoViewAttacher.this.f10467p.postTranslate(f, f2);
                PhotoViewAttacher.this.m33612o();
                ViewParent parent = PhotoViewAttacher.this.f10477z.getParent();
                if (!PhotoViewAttacher.this.f10475x || PhotoViewAttacher.this.f10448B.m33691a() || PhotoViewAttacher.this.f10476y) {
                    if (parent != null) {
                        parent.requestDisallowInterceptTouchEvent(true);
                    }
                } else if ((PhotoViewAttacher.this.f10459M == 2 || ((PhotoViewAttacher.this.f10459M == 0 && f >= 1.0f) || ((PhotoViewAttacher.this.f10459M == 1 && f <= -1.0f) || ((PhotoViewAttacher.this.f10460N == 0 && f2 >= 1.0f) || (PhotoViewAttacher.this.f10460N == 1 && f2 <= -1.0f))))) && parent != null) {
                    parent.requestDisallowInterceptTouchEvent(false);
                }
            }
        }

        @Override // cc.shinichi.library.view.photoview.OnGestureListener
        /* renamed from: a */
        public void mo33600a(float f, float f2, float f3, float f4) {
            PhotoViewAttacher kVar = PhotoViewAttacher.this;
            kVar.f10458L = new RunnableC1499b(kVar.f10477z.getContext());
            RunnableC1499b bVar = PhotoViewAttacher.this.f10458L;
            PhotoViewAttacher kVar2 = PhotoViewAttacher.this;
            int a = kVar2.m33663a(kVar2.f10477z);
            PhotoViewAttacher kVar3 = PhotoViewAttacher.this;
            bVar.m33597a(a, kVar3.m33648b(kVar3.f10477z), (int) f3, (int) f4);
            PhotoViewAttacher.this.f10477z.post(PhotoViewAttacher.this.f10458L);
        }

        @Override // cc.shinichi.library.view.photoview.OnGestureListener
        /* renamed from: a */
        public void mo33601a(float f, float f2, float f3) {
            if (PhotoViewAttacher.this.m33632f() < PhotoViewAttacher.this.f10474w || f < 1.0f) {
                if (PhotoViewAttacher.this.f10455I != null) {
                    PhotoViewAttacher.this.f10455I.m33681a(f, f2, f3);
                }
                PhotoViewAttacher.this.f10467p.postScale(f, f, f2, f3);
                PhotoViewAttacher.this.m33612o();
            }
        }
    };

    public PhotoViewAttacher(ImageView imageView) {
        this.f10477z = imageView;
        imageView.setOnTouchListener(this);
        imageView.addOnLayoutChangeListener(this);
        if (!imageView.isInEditMode()) {
            this.f10461O = 0.0f;
            this.f10448B = new CustomGestureDetector(imageView.getContext(), this.f10464R);
            this.f10447A = new GestureDetector(imageView.getContext(), new GestureDetector.SimpleOnGestureListener() { // from class: cc.shinichi.library.view.photoview.k.2
                @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
                public void onLongPress(MotionEvent motionEvent) {
                    if (PhotoViewAttacher.this.f10454H != null) {
                        PhotoViewAttacher.this.f10454H.onLongClick(PhotoViewAttacher.this.f10477z);
                    }
                }

                @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
                public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
                    if (PhotoViewAttacher.this.f10456J == null || PhotoViewAttacher.this.m33632f() > PhotoViewAttacher.f10444k || motionEvent.getPointerCount() > PhotoViewAttacher.f10446m || motionEvent2.getPointerCount() > PhotoViewAttacher.f10446m) {
                        return false;
                    }
                    return PhotoViewAttacher.this.f10456J.m33680a(motionEvent, motionEvent2, f, f2);
                }
            });
            this.f10447A.setOnDoubleTapListener(new GestureDetector.OnDoubleTapListener() { // from class: cc.shinichi.library.view.photoview.k.3
                @Override // android.view.GestureDetector.OnDoubleTapListener
                public boolean onDoubleTapEvent(MotionEvent motionEvent) {
                    return false;
                }

                @Override // android.view.GestureDetector.OnDoubleTapListener
                public boolean onSingleTapConfirmed(MotionEvent motionEvent) {
                    if (PhotoViewAttacher.this.f10453G != null) {
                        PhotoViewAttacher.this.f10453G.onClick(PhotoViewAttacher.this.f10477z);
                    }
                    RectF b = PhotoViewAttacher.this.m33651b();
                    float x = motionEvent.getX();
                    float y = motionEvent.getY();
                    if (PhotoViewAttacher.this.f10452F != null) {
                        PhotoViewAttacher.this.f10452F.m33678a(PhotoViewAttacher.this.f10477z, x, y);
                    }
                    if (b == null) {
                        return false;
                    }
                    if (b.contains(x, y)) {
                        float width = (x - b.left) / b.width();
                        float height = (y - b.top) / b.height();
                        if (PhotoViewAttacher.this.f10450D == null) {
                            return true;
                        }
                        PhotoViewAttacher.this.f10450D.m33682a(PhotoViewAttacher.this.f10477z, width, height);
                        return true;
                    } else if (PhotoViewAttacher.this.f10451E == null) {
                        return false;
                    } else {
                        PhotoViewAttacher.this.f10451E.m33683a(PhotoViewAttacher.this.f10477z);
                        return false;
                    }
                }

                @Override // android.view.GestureDetector.OnDoubleTapListener
                public boolean onDoubleTap(MotionEvent motionEvent) {
                    try {
                        float f = PhotoViewAttacher.this.m33632f();
                        float x = motionEvent.getX();
                        float y = motionEvent.getY();
                        if (f < PhotoViewAttacher.this.m33640d()) {
                            PhotoViewAttacher.this.m33674a(PhotoViewAttacher.this.m33640d(), x, y, true);
                        } else if (f < PhotoViewAttacher.this.m33640d() || f >= PhotoViewAttacher.this.m33636e()) {
                            PhotoViewAttacher.this.m33674a(PhotoViewAttacher.this.m33644c(), x, y, true);
                        } else {
                            PhotoViewAttacher.this.m33674a(PhotoViewAttacher.this.m33636e(), x, y, true);
                        }
                    } catch (ArrayIndexOutOfBoundsException unused) {
                    }
                    return true;
                }
            });
        }
    }

    /* renamed from: a */
    public void m33668a(GestureDetector.OnDoubleTapListener onDoubleTapListener) {
        this.f10447A.setOnDoubleTapListener(onDoubleTapListener);
    }

    /* renamed from: a */
    public void m33659a(OnScaleChangedListener gVar) {
        this.f10455I = gVar;
    }

    /* renamed from: a */
    public void m33658a(OnSingleFlingListener hVar) {
        this.f10456J = hVar;
    }

    @Deprecated
    /* renamed from: a */
    public boolean m33677a() {
        return this.f10462P;
    }

    /* renamed from: b */
    public RectF m33651b() {
        m33610p();
        return m33634e(m33616m());
    }

    /* renamed from: a */
    public boolean m33671a(Matrix matrix) {
        if (matrix == null) {
            throw new IllegalArgumentException("Matrix cannot be null");
        } else if (this.f10477z.getDrawable() == null) {
            return false;
        } else {
            this.f10467p.set(matrix);
            m33612o();
            return true;
        }
    }

    /* renamed from: a */
    public void m33676a(float f) {
        this.f10461O = f % 360.0f;
        m33624i();
        m33643c(this.f10461O);
        m33612o();
    }

    /* renamed from: b */
    public void m33650b(float f) {
        this.f10467p.setRotate(f % 360.0f);
        m33612o();
    }

    /* renamed from: c */
    public void m33643c(float f) {
        this.f10467p.postRotate(f % 360.0f);
        m33612o();
    }

    /* renamed from: c */
    public float m33644c() {
        return this.f10472u;
    }

    /* renamed from: d */
    public void m33639d(float f) {
        Util.m33596a(f, this.f10473v, this.f10474w);
        this.f10472u = f;
    }

    /* renamed from: d */
    public float m33640d() {
        return this.f10473v;
    }

    /* renamed from: e */
    public void m33635e(float f) {
        Util.m33596a(this.f10472u, f, this.f10474w);
        this.f10473v = f;
    }

    /* renamed from: e */
    public float m33636e() {
        return this.f10474w;
    }

    /* renamed from: f */
    public void m33631f(float f) {
        Util.m33596a(this.f10472u, this.f10473v, f);
        this.f10474w = f;
    }

    /* renamed from: f */
    public float m33632f() {
        return (float) Math.sqrt(((float) Math.pow(m33670a(this.f10467p, 0), 2.0d)) + ((float) Math.pow(m33670a(this.f10467p, 3), 2.0d)));
    }

    /* renamed from: g */
    public void m33628g(float f) {
        m33673a(f, false);
    }

    /* renamed from: g */
    public ImageView.ScaleType m33629g() {
        return this.f10463Q;
    }

    /* renamed from: a */
    public void m33664a(ImageView.ScaleType scaleType) {
        if (Util.m33594a(scaleType) && scaleType != this.f10463Q) {
            this.f10463Q = scaleType;
            m33624i();
        }
    }

    @Override // android.view.View.OnLayoutChangeListener
    public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        if (i != i5 || i2 != i6 || i3 != i7 || i4 != i8) {
            m33669a(this.f10477z.getDrawable());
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
            boolean r0 = r10.f10462P
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L_0x00c1
            r0 = r11
            android.widget.ImageView r0 = (android.widget.ImageView) r0
            boolean r0 = cc.shinichi.library.view.photoview.Util.m33593a(r0)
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
            r10.m33608q()
            goto L_0x007d
        L_0x0027:
            float r0 = r10.m33632f()
            float r3 = r10.f10472u
            int r0 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r0 >= 0) goto L_0x0053
            android.graphics.RectF r0 = r10.m33651b()
            if (r0 == 0) goto L_0x0051
            cc.shinichi.library.view.photoview.k$a r9 = new cc.shinichi.library.view.photoview.k$a
            float r5 = r10.m33632f()
            float r6 = r10.f10472u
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
            float r0 = r10.m33632f()
            float r3 = r10.f10474w
            int r0 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r0 <= 0) goto L_0x007d
            android.graphics.RectF r0 = r10.m33651b()
            if (r0 == 0) goto L_0x007d
            cc.shinichi.library.view.photoview.k$a r9 = new cc.shinichi.library.view.photoview.k$a
            float r5 = r10.m33632f()
            float r6 = r10.f10474w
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
            cc.shinichi.library.view.photoview.b r0 = r10.f10448B
            if (r0 == 0) goto L_0x00b5
            boolean r11 = r0.m33691a()
            cc.shinichi.library.view.photoview.b r0 = r10.f10448B
            boolean r0 = r0.m33688b()
            cc.shinichi.library.view.photoview.b r3 = r10.f10448B
            boolean r3 = r3.m33690a(r12)
            if (r11 != 0) goto L_0x009e
            cc.shinichi.library.view.photoview.b r11 = r10.f10448B
            boolean r11 = r11.m33691a()
            if (r11 != 0) goto L_0x009e
            r11 = 1
            goto L_0x009f
        L_0x009e:
            r11 = 0
        L_0x009f:
            if (r0 != 0) goto L_0x00ab
            cc.shinichi.library.view.photoview.b r0 = r10.f10448B
            boolean r0 = r0.m33688b()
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
            r10.f10476y = r1
            r1 = r3
            goto L_0x00b6
        L_0x00b5:
            r1 = r11
        L_0x00b6:
            android.view.GestureDetector r11 = r10.f10447A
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
    public void m33652a(boolean z) {
        this.f10475x = z;
    }

    /* renamed from: a */
    public void m33675a(float f, float f2, float f3) {
        Util.m33596a(f, f2, f3);
        this.f10472u = f;
        this.f10473v = f2;
        this.f10474w = f3;
    }

    /* renamed from: a */
    public void m33666a(View.OnLongClickListener onLongClickListener) {
        this.f10454H = onLongClickListener;
    }

    /* renamed from: a */
    public void m33667a(View.OnClickListener onClickListener) {
        this.f10453G = onClickListener;
    }

    /* renamed from: a */
    public void m33662a(OnMatrixChangedListener dVar) {
        this.f10449C = dVar;
    }

    /* renamed from: a */
    public void m33660a(OnPhotoTapListener fVar) {
        this.f10450D = fVar;
    }

    /* renamed from: a */
    public void m33661a(OnOutsidePhotoTapListener eVar) {
        this.f10451E = eVar;
    }

    /* renamed from: a */
    public void m33656a(OnViewTapListener jVar) {
        this.f10452F = jVar;
    }

    /* renamed from: a */
    public void m33657a(OnViewDragListener iVar) {
        this.f10457K = iVar;
    }

    /* renamed from: a */
    public void m33673a(float f, boolean z) {
        m33674a(f, this.f10477z.getRight() / 2, this.f10477z.getBottom() / 2, z);
    }

    /* renamed from: a */
    public void m33674a(float f, float f2, float f3, boolean z) {
        if (f < this.f10472u || f > this.f10474w) {
            throw new IllegalArgumentException("Scale must be within the range of minScale and maxScale");
        } else if (z) {
            this.f10477z.post(new RunnableC1498a(m33632f(), f, f2, f3));
        } else {
            this.f10467p.setScale(f, f, f2, f3);
            m33612o();
        }
    }

    /* renamed from: a */
    public void m33665a(Interpolator interpolator) {
        this.f10470s = interpolator;
    }

    /* renamed from: h */
    public boolean m33626h() {
        return this.f10462P;
    }

    /* renamed from: b */
    public void m33645b(boolean z) {
        this.f10462P = z;
        m33624i();
    }

    /* renamed from: i */
    public void m33624i() {
        if (this.f10462P) {
            m33669a(this.f10477z.getDrawable());
        } else {
            m33614n();
        }
    }

    /* renamed from: b */
    public void m33649b(Matrix matrix) {
        matrix.set(m33616m());
    }

    /* renamed from: c */
    public void m33642c(Matrix matrix) {
        matrix.set(this.f10467p);
    }

    /* renamed from: m */
    private Matrix m33616m() {
        this.f10466o.set(this.f10465n);
        this.f10466o.postConcat(this.f10467p);
        return this.f10466o;
    }

    /* renamed from: j */
    public Matrix m33622j() {
        return this.f10466o;
    }

    /* renamed from: a */
    public void m33672a(int i) {
        this.f10471t = i;
    }

    /* renamed from: a */
    private float m33670a(Matrix matrix, int i) {
        matrix.getValues(this.f10469r);
        return this.f10469r[i];
    }

    /* renamed from: n */
    private void m33614n() {
        this.f10467p.reset();
        m33643c(this.f10461O);
        m33638d(m33616m());
        m33610p();
    }

    /* renamed from: d */
    private void m33638d(Matrix matrix) {
        RectF e;
        this.f10477z.setImageMatrix(matrix);
        if (this.f10449C != null && (e = m33634e(matrix)) != null) {
            this.f10449C.m33684a(e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: o */
    public void m33612o() {
        if (m33610p()) {
            m33638d(m33616m());
        }
    }

    /* renamed from: e */
    private RectF m33634e(Matrix matrix) {
        Drawable drawable = this.f10477z.getDrawable();
        if (drawable == null) {
            return null;
        }
        this.f10468q.set(0.0f, 0.0f, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
        matrix.mapRect(this.f10468q);
        return this.f10468q;
    }

    /* renamed from: a */
    private void m33669a(Drawable drawable) {
        if (drawable != null) {
            float a = m33663a(this.f10477z);
            float b = m33648b(this.f10477z);
            int intrinsicWidth = drawable.getIntrinsicWidth();
            int intrinsicHeight = drawable.getIntrinsicHeight();
            this.f10465n.reset();
            float f = intrinsicWidth;
            float f2 = a / f;
            float f3 = intrinsicHeight;
            float f4 = b / f3;
            if (this.f10463Q != ImageView.ScaleType.CENTER) {
                if (this.f10463Q != ImageView.ScaleType.CENTER_CROP) {
                    if (this.f10463Q != ImageView.ScaleType.CENTER_INSIDE) {
                        RectF rectF = new RectF(0.0f, 0.0f, f, f3);
                        RectF rectF2 = new RectF(0.0f, 0.0f, a, b);
                        if (((int) this.f10461O) % 180 != 0) {
                            rectF = new RectF(0.0f, 0.0f, f3, f);
                        }
                        switch (C14974.f10481a[this.f10463Q.ordinal()]) {
                            case 1:
                                this.f10465n.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.CENTER);
                                break;
                            case 2:
                                this.f10465n.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.START);
                                break;
                            case 3:
                                this.f10465n.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.END);
                                break;
                            case 4:
                                this.f10465n.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.FILL);
                                break;
                        }
                    } else {
                        float min = Math.min(1.0f, Math.min(f2, f4));
                        this.f10465n.postScale(min, min);
                        this.f10465n.postTranslate((a - (f * min)) / 2.0f, (b - (f3 * min)) / 2.0f);
                    }
                } else {
                    float max = Math.max(f2, f4);
                    this.f10465n.postScale(max, max);
                    this.f10465n.postTranslate((a - (f * max)) / 2.0f, (b - (f3 * max)) / 2.0f);
                }
            } else {
                this.f10465n.postTranslate((a - f) / 2.0f, (b - f3) / 2.0f);
            }
            m33614n();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: PhotoViewAttacher.java */
    /* renamed from: cc.shinichi.library.view.photoview.k$4 */
    /* loaded from: classes.dex */
    public static /* synthetic */ class C14974 {

        /* renamed from: a */
        static final /* synthetic */ int[] f10481a = new int[ImageView.ScaleType.values().length];

        static {
            try {
                f10481a[ImageView.ScaleType.FIT_CENTER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f10481a[ImageView.ScaleType.FIT_START.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f10481a[ImageView.ScaleType.FIT_END.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f10481a[ImageView.ScaleType.FIT_XY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* renamed from: p */
    private boolean m33610p() {
        float f;
        RectF e = m33634e(m33616m());
        if (e == null) {
            return false;
        }
        float height = e.height();
        float width = e.width();
        float b = m33648b(this.f10477z);
        float f2 = 0.0f;
        if (height <= b) {
            switch (C14974.f10481a[this.f10463Q.ordinal()]) {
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
            this.f10460N = 2;
        } else if (e.top > 0.0f) {
            this.f10460N = 0;
            f = -e.top;
        } else if (e.bottom < b) {
            this.f10460N = 1;
            f = b - e.bottom;
        } else {
            this.f10460N = -1;
            f = 0.0f;
        }
        float a = m33663a(this.f10477z);
        if (width <= a) {
            switch (C14974.f10481a[this.f10463Q.ordinal()]) {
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
            this.f10459M = 2;
        } else if (e.left > 0.0f) {
            this.f10459M = 0;
            f2 = -e.left;
        } else if (e.right < a) {
            f2 = a - e.right;
            this.f10459M = 1;
        } else {
            this.f10459M = -1;
        }
        this.f10467p.postTranslate(f2, f);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public int m33663a(ImageView imageView) {
        return (imageView.getWidth() - imageView.getPaddingLeft()) - imageView.getPaddingRight();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public int m33648b(ImageView imageView) {
        return (imageView.getHeight() - imageView.getPaddingTop()) - imageView.getPaddingBottom();
    }

    /* renamed from: q */
    private void m33608q() {
        RunnableC1499b bVar = this.f10458L;
        if (bVar != null) {
            bVar.m33598a();
            this.f10458L = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: PhotoViewAttacher.java */
    /* renamed from: cc.shinichi.library.view.photoview.k$a */
    /* loaded from: classes.dex */
    public class RunnableC1498a implements Runnable {

        /* renamed from: b */
        private final float f10483b;

        /* renamed from: c */
        private final float f10484c;

        /* renamed from: d */
        private final long f10485d = System.currentTimeMillis();

        /* renamed from: e */
        private final float f10486e;

        /* renamed from: f */
        private final float f10487f;

        public RunnableC1498a(float f, float f2, float f3, float f4) {
            this.f10483b = f3;
            this.f10484c = f4;
            this.f10486e = f;
            this.f10487f = f2;
        }

        @Override // java.lang.Runnable
        public void run() {
            float a = m33599a();
            float f = this.f10486e;
            PhotoViewAttacher.this.f10464R.mo33601a((f + ((this.f10487f - f) * a)) / PhotoViewAttacher.this.m33632f(), this.f10483b, this.f10484c);
            if (a < 1.0f) {
                Compat.m33693a(PhotoViewAttacher.this.f10477z, this);
            }
        }

        /* renamed from: a */
        private float m33599a() {
            return PhotoViewAttacher.this.f10470s.getInterpolation(Math.min(1.0f, (((float) (System.currentTimeMillis() - this.f10485d)) * 1.0f) / PhotoViewAttacher.this.f10471t));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: PhotoViewAttacher.java */
    /* renamed from: cc.shinichi.library.view.photoview.k$b */
    /* loaded from: classes.dex */
    public class RunnableC1499b implements Runnable {

        /* renamed from: b */
        private final OverScroller f10489b;

        /* renamed from: c */
        private int f10490c;

        /* renamed from: d */
        private int f10491d;

        public RunnableC1499b(Context context) {
            this.f10489b = new OverScroller(context);
        }

        /* renamed from: a */
        public void m33598a() {
            this.f10489b.forceFinished(true);
        }

        /* renamed from: a */
        public void m33597a(int i, int i2, int i3, int i4) {
            int i5;
            int i6;
            int i7;
            int i8;
            RectF b = PhotoViewAttacher.this.m33651b();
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
                this.f10490c = round;
                this.f10491d = round2;
                if (round != i5 || round2 != i7) {
                    this.f10489b.fling(round, round2, i3, i4, i6, i5, i8, i7, 0, 0);
                }
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            if (!this.f10489b.isFinished() && this.f10489b.computeScrollOffset()) {
                int currX = this.f10489b.getCurrX();
                int currY = this.f10489b.getCurrY();
                PhotoViewAttacher.this.f10467p.postTranslate(this.f10490c - currX, this.f10491d - currY);
                PhotoViewAttacher.this.m33612o();
                this.f10490c = currX;
                this.f10491d = currY;
                Compat.m33693a(PhotoViewAttacher.this.f10477z, this);
            }
        }
    }
}
