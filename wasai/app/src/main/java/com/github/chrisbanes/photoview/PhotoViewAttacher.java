package com.github.chrisbanes.photoview;

import android.content.Context;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.support.p025v4.view.MotionEventCompat;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.Interpolator;
import android.widget.ImageView;
import android.widget.OverScroller;

/* renamed from: com.github.chrisbanes.photoview.k */
/* loaded from: classes.dex */
public class PhotoViewAttacher implements View.OnLayoutChangeListener, View.OnTouchListener {

    /* renamed from: a */
    private static float f14887a = 3.0f;

    /* renamed from: b */
    private static float f14888b = 1.75f;

    /* renamed from: c */
    private static float f14889c = 1.0f;

    /* renamed from: d */
    private static int f14890d = 200;

    /* renamed from: e */
    private static int f14891e = 1;

    /* renamed from: A */
    private OnScaleChangedListener f14892A;

    /* renamed from: B */
    private OnSingleFlingListener f14893B;

    /* renamed from: C */
    private OnViewDragListener f14894C;

    /* renamed from: D */
    private RunnableC3031b f14895D;

    /* renamed from: F */
    private float f14897F;

    /* renamed from: m */
    private ImageView f14908m;

    /* renamed from: n */
    private GestureDetector f14909n;

    /* renamed from: o */
    private CustomGestureDetector f14910o;

    /* renamed from: u */
    private OnMatrixChangedListener f14916u;

    /* renamed from: v */
    private OnPhotoTapListener f14917v;

    /* renamed from: w */
    private OnOutsidePhotoTapListener f14918w;

    /* renamed from: x */
    private OnViewTapListener f14919x;

    /* renamed from: y */
    private View.OnClickListener f14920y;

    /* renamed from: z */
    private View.OnLongClickListener f14921z;

    /* renamed from: f */
    private Interpolator f14901f = new AccelerateDecelerateInterpolator();

    /* renamed from: g */
    private int f14902g = f14890d;

    /* renamed from: h */
    private float f14903h = f14889c;

    /* renamed from: i */
    private float f14904i = f14888b;

    /* renamed from: j */
    private float f14905j = f14887a;

    /* renamed from: k */
    private boolean f14906k = true;

    /* renamed from: l */
    private boolean f14907l = false;

    /* renamed from: p */
    private final Matrix f14911p = new Matrix();

    /* renamed from: q */
    private final Matrix f14912q = new Matrix();

    /* renamed from: r */
    private final Matrix f14913r = new Matrix();

    /* renamed from: s */
    private final RectF f14914s = new RectF();

    /* renamed from: t */
    private final float[] f14915t = new float[9];

    /* renamed from: E */
    private int f14896E = 2;

    /* renamed from: G */
    private boolean f14898G = true;

    /* renamed from: H */
    private ImageView.ScaleType f14899H = ImageView.ScaleType.FIT_CENTER;

    /* renamed from: I */
    private OnGestureListener f14900I = new OnGestureListener() { // from class: com.github.chrisbanes.photoview.k.1
        @Override // com.github.chrisbanes.photoview.OnGestureListener
        /* renamed from: a */
        public void mo9840a(float f, float f2) {
            if (!PhotoViewAttacher.this.f14910o.m9920a()) {
                if (PhotoViewAttacher.this.f14894C != null) {
                    PhotoViewAttacher.this.f14894C.m9909a(f, f2);
                }
                PhotoViewAttacher.this.f14913r.postTranslate(f, f2);
                PhotoViewAttacher.this.m9852m();
                ViewParent parent = PhotoViewAttacher.this.f14908m.getParent();
                if (!PhotoViewAttacher.this.f14906k || PhotoViewAttacher.this.f14910o.m9920a() || PhotoViewAttacher.this.f14907l) {
                    if (parent != null) {
                        parent.requestDisallowInterceptTouchEvent(true);
                    }
                } else if ((PhotoViewAttacher.this.f14896E == 2 || ((PhotoViewAttacher.this.f14896E == 0 && f >= 1.0f) || (PhotoViewAttacher.this.f14896E == 1 && f <= -1.0f))) && parent != null) {
                    parent.requestDisallowInterceptTouchEvent(false);
                }
            }
        }

        @Override // com.github.chrisbanes.photoview.OnGestureListener
        /* renamed from: a */
        public void mo9838a(float f, float f2, float f3, float f4) {
            PhotoViewAttacher kVar = PhotoViewAttacher.this;
            kVar.f14895D = new RunnableC3031b(kVar.f14908m.getContext());
            RunnableC3031b bVar = PhotoViewAttacher.this.f14895D;
            PhotoViewAttacher kVar2 = PhotoViewAttacher.this;
            int a = kVar2.m9895a(kVar2.f14908m);
            PhotoViewAttacher kVar3 = PhotoViewAttacher.this;
            bVar.m9835a(a, kVar3.m9880b(kVar3.f14908m), (int) f3, (int) f4);
            PhotoViewAttacher.this.f14908m.post(PhotoViewAttacher.this.f14895D);
        }

        @Override // com.github.chrisbanes.photoview.OnGestureListener
        /* renamed from: a */
        public void mo9839a(float f, float f2, float f3) {
            if (PhotoViewAttacher.this.m9870e() >= PhotoViewAttacher.this.f14905j && f >= 1.0f) {
                return;
            }
            if (PhotoViewAttacher.this.m9870e() > PhotoViewAttacher.this.f14903h || f > 1.0f) {
                if (PhotoViewAttacher.this.f14892A != null) {
                    PhotoViewAttacher.this.f14892A.m9911a(f, f2, f3);
                }
                PhotoViewAttacher.this.f14913r.postScale(f, f, f2, f3);
                PhotoViewAttacher.this.m9852m();
            }
        }
    };

    public PhotoViewAttacher(ImageView imageView) {
        this.f14908m = imageView;
        imageView.setOnTouchListener(this);
        imageView.addOnLayoutChangeListener(this);
        if (!imageView.isInEditMode()) {
            this.f14897F = 0.0f;
            this.f14910o = new CustomGestureDetector(imageView.getContext(), this.f14900I);
            this.f14909n = new GestureDetector(imageView.getContext(), new GestureDetector.SimpleOnGestureListener() { // from class: com.github.chrisbanes.photoview.k.2
                @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
                public void onLongPress(MotionEvent motionEvent) {
                    if (PhotoViewAttacher.this.f14921z != null) {
                        PhotoViewAttacher.this.f14921z.onLongClick(PhotoViewAttacher.this.f14908m);
                    }
                }

                @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
                public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
                    if (PhotoViewAttacher.this.f14893B == null || PhotoViewAttacher.this.m9870e() > PhotoViewAttacher.f14889c || MotionEventCompat.m23731b(motionEvent) > PhotoViewAttacher.f14891e || MotionEventCompat.m23731b(motionEvent2) > PhotoViewAttacher.f14891e) {
                        return false;
                    }
                    return PhotoViewAttacher.this.f14893B.m9910a(motionEvent, motionEvent2, f, f2);
                }
            });
            this.f14909n.setOnDoubleTapListener(new GestureDetector.OnDoubleTapListener() { // from class: com.github.chrisbanes.photoview.k.3
                @Override // android.view.GestureDetector.OnDoubleTapListener
                public boolean onDoubleTapEvent(MotionEvent motionEvent) {
                    return false;
                }

                @Override // android.view.GestureDetector.OnDoubleTapListener
                public boolean onSingleTapConfirmed(MotionEvent motionEvent) {
                    if (PhotoViewAttacher.this.f14920y != null) {
                        PhotoViewAttacher.this.f14920y.onClick(PhotoViewAttacher.this.f14908m);
                    }
                    RectF a = PhotoViewAttacher.this.m9907a();
                    float x = motionEvent.getX();
                    float y = motionEvent.getY();
                    if (PhotoViewAttacher.this.f14919x != null) {
                        PhotoViewAttacher.this.f14919x.m9908a(PhotoViewAttacher.this.f14908m, x, y);
                    }
                    if (a == null) {
                        return false;
                    }
                    if (a.contains(x, y)) {
                        float width = (x - a.left) / a.width();
                        float height = (y - a.top) / a.height();
                        if (PhotoViewAttacher.this.f14917v == null) {
                            return true;
                        }
                        PhotoViewAttacher.this.f14917v.mo4112a(PhotoViewAttacher.this.f14908m, width, height);
                        return true;
                    } else if (PhotoViewAttacher.this.f14918w == null) {
                        return false;
                    } else {
                        PhotoViewAttacher.this.f14918w.m9912a(PhotoViewAttacher.this.f14908m);
                        return false;
                    }
                }

                @Override // android.view.GestureDetector.OnDoubleTapListener
                public boolean onDoubleTap(MotionEvent motionEvent) {
                    try {
                        float e = PhotoViewAttacher.this.m9870e();
                        float x = motionEvent.getX();
                        float y = motionEvent.getY();
                        if (e < PhotoViewAttacher.this.m9876c()) {
                            PhotoViewAttacher.this.m9905a(PhotoViewAttacher.this.m9876c(), x, y, true);
                        } else if (e < PhotoViewAttacher.this.m9876c() || e >= PhotoViewAttacher.this.m9873d()) {
                            PhotoViewAttacher.this.m9905a(PhotoViewAttacher.this.m9883b(), x, y, true);
                        } else {
                            PhotoViewAttacher.this.m9905a(PhotoViewAttacher.this.m9873d(), x, y, true);
                        }
                    } catch (ArrayIndexOutOfBoundsException unused) {
                    }
                    return true;
                }
            });
        }
    }

    /* renamed from: a */
    public void m9899a(GestureDetector.OnDoubleTapListener onDoubleTapListener) {
        this.f14909n.setOnDoubleTapListener(onDoubleTapListener);
    }

    /* renamed from: a */
    public void m9891a(OnScaleChangedListener gVar) {
        this.f14892A = gVar;
    }

    /* renamed from: a */
    public void m9890a(OnSingleFlingListener hVar) {
        this.f14893B = hVar;
    }

    /* renamed from: a */
    public RectF m9907a() {
        m9850n();
        return m9881b(m9856k());
    }

    /* renamed from: a */
    public void m9906a(float f) {
        this.f14913r.setRotate(f % 360.0f);
        m9852m();
    }

    /* renamed from: b */
    public void m9882b(float f) {
        this.f14913r.postRotate(f % 360.0f);
        m9852m();
    }

    /* renamed from: b */
    public float m9883b() {
        return this.f14903h;
    }

    /* renamed from: c */
    public float m9876c() {
        return this.f14904i;
    }

    /* renamed from: d */
    public float m9873d() {
        return this.f14905j;
    }

    /* renamed from: e */
    public float m9870e() {
        return (float) Math.sqrt(((float) Math.pow(m9901a(this.f14913r, 0), 2.0d)) + ((float) Math.pow(m9901a(this.f14913r, 3), 2.0d)));
    }

    /* renamed from: f */
    public ImageView.ScaleType m9867f() {
        return this.f14899H;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        if (i != i5 || i2 != i6 || i3 != i7 || i4 != i8) {
            m9900a(this.f14908m.getDrawable());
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
            boolean r0 = r10.f14898G
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L_0x00c1
            r0 = r11
            android.widget.ImageView r0 = (android.widget.ImageView) r0
            boolean r0 = com.github.chrisbanes.photoview.C3032l.m9831a(r0)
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
            r10.m9848o()
            goto L_0x007d
        L_0x0027:
            float r0 = r10.m9870e()
            float r3 = r10.f14903h
            int r0 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r0 >= 0) goto L_0x0053
            android.graphics.RectF r0 = r10.m9907a()
            if (r0 == 0) goto L_0x0051
            com.github.chrisbanes.photoview.k$a r9 = new com.github.chrisbanes.photoview.k$a
            float r5 = r10.m9870e()
            float r6 = r10.f14903h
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
            float r0 = r10.m9870e()
            float r3 = r10.f14905j
            int r0 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r0 <= 0) goto L_0x007d
            android.graphics.RectF r0 = r10.m9907a()
            if (r0 == 0) goto L_0x007d
            com.github.chrisbanes.photoview.k$a r9 = new com.github.chrisbanes.photoview.k$a
            float r5 = r10.m9870e()
            float r6 = r10.f14905j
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
            com.github.chrisbanes.photoview.b r0 = r10.f14910o
            if (r0 == 0) goto L_0x00b5
            boolean r11 = r0.m9920a()
            com.github.chrisbanes.photoview.b r0 = r10.f14910o
            boolean r0 = r0.m9917b()
            com.github.chrisbanes.photoview.b r3 = r10.f14910o
            boolean r3 = r3.m9919a(r12)
            if (r11 != 0) goto L_0x009e
            com.github.chrisbanes.photoview.b r11 = r10.f14910o
            boolean r11 = r11.m9920a()
            if (r11 != 0) goto L_0x009e
            r11 = 1
            goto L_0x009f
        L_0x009e:
            r11 = 0
        L_0x009f:
            if (r0 != 0) goto L_0x00ab
            com.github.chrisbanes.photoview.b r0 = r10.f14910o
            boolean r0 = r0.m9917b()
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
            r10.f14907l = r1
            r1 = r3
            goto L_0x00b6
        L_0x00b5:
            r1 = r11
        L_0x00b6:
            android.view.GestureDetector r11 = r10.f14909n
            if (r11 == 0) goto L_0x00c1
            boolean r11 = r11.onTouchEvent(r12)
            if (r11 == 0) goto L_0x00c1
            r1 = 1
        L_0x00c1:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.github.chrisbanes.photoview.PhotoViewAttacher.onTouch(android.view.View, android.view.MotionEvent):boolean");
    }

    /* renamed from: a */
    public void m9884a(boolean z) {
        this.f14906k = z;
    }

    /* renamed from: c */
    public void m9875c(float f) {
        C3032l.m9834a(f, this.f14904i, this.f14905j);
        this.f14903h = f;
    }

    /* renamed from: d */
    public void m9872d(float f) {
        C3032l.m9834a(this.f14903h, f, this.f14905j);
        this.f14904i = f;
    }

    /* renamed from: e */
    public void m9869e(float f) {
        C3032l.m9834a(this.f14903h, this.f14904i, f);
        this.f14905j = f;
    }

    /* renamed from: a */
    public void m9897a(View.OnLongClickListener onLongClickListener) {
        this.f14921z = onLongClickListener;
    }

    /* renamed from: a */
    public void m9898a(View.OnClickListener onClickListener) {
        this.f14920y = onClickListener;
    }

    /* renamed from: a */
    public void m9894a(OnMatrixChangedListener dVar) {
        this.f14916u = dVar;
    }

    /* renamed from: a */
    public void m9892a(OnPhotoTapListener fVar) {
        this.f14917v = fVar;
    }

    /* renamed from: a */
    public void m9893a(OnOutsidePhotoTapListener eVar) {
        this.f14918w = eVar;
    }

    /* renamed from: a */
    public void m9888a(OnViewTapListener jVar) {
        this.f14919x = jVar;
    }

    /* renamed from: a */
    public void m9889a(OnViewDragListener iVar) {
        this.f14894C = iVar;
    }

    /* renamed from: f */
    public void m9866f(float f) {
        m9904a(f, false);
    }

    /* renamed from: a */
    public void m9904a(float f, boolean z) {
        m9905a(f, this.f14908m.getRight() / 2, this.f14908m.getBottom() / 2, z);
    }

    /* renamed from: a */
    public void m9905a(float f, float f2, float f3, boolean z) {
        if (f < this.f14903h || f > this.f14905j) {
            throw new IllegalArgumentException("Scale must be within the range of minScale and maxScale");
        } else if (z) {
            this.f14908m.post(new RunnableC3030a(m9870e(), f, f2, f3));
        } else {
            this.f14913r.setScale(f, f, f2, f3);
            m9852m();
        }
    }

    /* renamed from: a */
    public void m9896a(ImageView.ScaleType scaleType) {
        if (C3032l.m9832a(scaleType) && scaleType != this.f14899H) {
            this.f14899H = scaleType;
            m9864g();
        }
    }

    /* renamed from: b */
    public void m9877b(boolean z) {
        this.f14898G = z;
        m9864g();
    }

    /* renamed from: g */
    public void m9864g() {
        if (this.f14898G) {
            m9900a(this.f14908m.getDrawable());
        } else {
            m9854l();
        }
    }

    /* renamed from: k */
    private Matrix m9856k() {
        this.f14912q.set(this.f14911p);
        this.f14912q.postConcat(this.f14913r);
        return this.f14912q;
    }

    /* renamed from: h */
    public Matrix m9862h() {
        return this.f14912q;
    }

    /* renamed from: a */
    public void m9903a(int i) {
        this.f14902g = i;
    }

    /* renamed from: a */
    private float m9901a(Matrix matrix, int i) {
        matrix.getValues(this.f14915t);
        return this.f14915t[i];
    }

    /* renamed from: l */
    private void m9854l() {
        this.f14913r.reset();
        m9882b(this.f14897F);
        m9902a(m9856k());
        m9850n();
    }

    /* renamed from: a */
    private void m9902a(Matrix matrix) {
        RectF b;
        this.f14908m.setImageMatrix(matrix);
        if (this.f14916u != null && (b = m9881b(matrix)) != null) {
            this.f14916u.m9913a(b);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: m */
    public void m9852m() {
        if (m9850n()) {
            m9902a(m9856k());
        }
    }

    /* renamed from: b */
    private RectF m9881b(Matrix matrix) {
        Drawable drawable = this.f14908m.getDrawable();
        if (drawable == null) {
            return null;
        }
        this.f14914s.set(0.0f, 0.0f, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
        matrix.mapRect(this.f14914s);
        return this.f14914s;
    }

    /* renamed from: a */
    private void m9900a(Drawable drawable) {
        if (drawable != null) {
            float a = m9895a(this.f14908m);
            float b = m9880b(this.f14908m);
            int intrinsicWidth = drawable.getIntrinsicWidth();
            int intrinsicHeight = drawable.getIntrinsicHeight();
            this.f14911p.reset();
            float f = intrinsicWidth;
            float f2 = a / f;
            float f3 = intrinsicHeight;
            float f4 = b / f3;
            if (this.f14899H != ImageView.ScaleType.CENTER) {
                if (this.f14899H != ImageView.ScaleType.CENTER_CROP) {
                    if (this.f14899H != ImageView.ScaleType.CENTER_INSIDE) {
                        RectF rectF = new RectF(0.0f, 0.0f, f, f3);
                        RectF rectF2 = new RectF(0.0f, 0.0f, a, b);
                        if (((int) this.f14897F) % 180 != 0) {
                            rectF = new RectF(0.0f, 0.0f, f3, f);
                        }
                        switch (C30294.f14925a[this.f14899H.ordinal()]) {
                            case 1:
                                this.f14911p.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.CENTER);
                                break;
                            case 2:
                                this.f14911p.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.START);
                                break;
                            case 3:
                                this.f14911p.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.END);
                                break;
                            case 4:
                                this.f14911p.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.FILL);
                                break;
                        }
                    } else {
                        float min = Math.min(1.0f, Math.min(f2, f4));
                        this.f14911p.postScale(min, min);
                        this.f14911p.postTranslate((a - (f * min)) / 2.0f, (b - (f3 * min)) / 2.0f);
                    }
                } else {
                    float max = Math.max(f2, f4);
                    this.f14911p.postScale(max, max);
                    this.f14911p.postTranslate((a - (f * max)) / 2.0f, (b - (f3 * max)) / 2.0f);
                }
            } else {
                this.f14911p.postTranslate((a - f) / 2.0f, (b - f3) / 2.0f);
            }
            m9854l();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: PhotoViewAttacher.java */
    /* renamed from: com.github.chrisbanes.photoview.k$4 */
    /* loaded from: classes.dex */
    public static /* synthetic */ class C30294 {

        /* renamed from: a */
        static final /* synthetic */ int[] f14925a = new int[ImageView.ScaleType.values().length];

        static {
            try {
                f14925a[ImageView.ScaleType.FIT_CENTER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f14925a[ImageView.ScaleType.FIT_START.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f14925a[ImageView.ScaleType.FIT_END.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f14925a[ImageView.ScaleType.FIT_XY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* renamed from: n */
    private boolean m9850n() {
        float f;
        RectF b = m9881b(m9856k());
        if (b == null) {
            return false;
        }
        float height = b.height();
        float width = b.width();
        float b2 = m9880b(this.f14908m);
        float f2 = 0.0f;
        if (height <= b2) {
            switch (C30294.f14925a[this.f14899H.ordinal()]) {
                case 2:
                    f = -b.top;
                    break;
                case 3:
                    f = (b2 - height) - b.top;
                    break;
                default:
                    f = ((b2 - height) / 2.0f) - b.top;
                    break;
            }
        } else if (b.top > 0.0f) {
            f = -b.top;
        } else {
            f = b.bottom < b2 ? b2 - b.bottom : 0.0f;
        }
        float a = m9895a(this.f14908m);
        if (width <= a) {
            switch (C30294.f14925a[this.f14899H.ordinal()]) {
                case 2:
                    f2 = -b.left;
                    break;
                case 3:
                    f2 = (a - width) - b.left;
                    break;
                default:
                    f2 = ((a - width) / 2.0f) - b.left;
                    break;
            }
            this.f14896E = 2;
        } else if (b.left > 0.0f) {
            this.f14896E = 0;
            f2 = -b.left;
        } else if (b.right < a) {
            f2 = a - b.right;
            this.f14896E = 1;
        } else {
            this.f14896E = -1;
        }
        this.f14913r.postTranslate(f2, f);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public int m9895a(ImageView imageView) {
        return (imageView.getWidth() - imageView.getPaddingLeft()) - imageView.getPaddingRight();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public int m9880b(ImageView imageView) {
        return (imageView.getHeight() - imageView.getPaddingTop()) - imageView.getPaddingBottom();
    }

    /* renamed from: o */
    private void m9848o() {
        RunnableC3031b bVar = this.f14895D;
        if (bVar != null) {
            bVar.m9836a();
            this.f14895D = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: PhotoViewAttacher.java */
    /* renamed from: com.github.chrisbanes.photoview.k$a */
    /* loaded from: classes.dex */
    public class RunnableC3030a implements Runnable {

        /* renamed from: b */
        private final float f14927b;

        /* renamed from: c */
        private final float f14928c;

        /* renamed from: d */
        private final long f14929d = System.currentTimeMillis();

        /* renamed from: e */
        private final float f14930e;

        /* renamed from: f */
        private final float f14931f;

        public RunnableC3030a(float f, float f2, float f3, float f4) {
            this.f14927b = f3;
            this.f14928c = f4;
            this.f14930e = f;
            this.f14931f = f2;
        }

        @Override // java.lang.Runnable
        public void run() {
            float a = m9837a();
            float f = this.f14930e;
            PhotoViewAttacher.this.f14900I.mo9839a((f + ((this.f14931f - f) * a)) / PhotoViewAttacher.this.m9870e(), this.f14927b, this.f14928c);
            if (a < 1.0f) {
                Compat.m9922a(PhotoViewAttacher.this.f14908m, this);
            }
        }

        /* renamed from: a */
        private float m9837a() {
            return PhotoViewAttacher.this.f14901f.getInterpolation(Math.min(1.0f, (((float) (System.currentTimeMillis() - this.f14929d)) * 1.0f) / PhotoViewAttacher.this.f14902g));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: PhotoViewAttacher.java */
    /* renamed from: com.github.chrisbanes.photoview.k$b */
    /* loaded from: classes.dex */
    public class RunnableC3031b implements Runnable {

        /* renamed from: b */
        private final OverScroller f14933b;

        /* renamed from: c */
        private int f14934c;

        /* renamed from: d */
        private int f14935d;

        public RunnableC3031b(Context context) {
            this.f14933b = new OverScroller(context);
        }

        /* renamed from: a */
        public void m9836a() {
            this.f14933b.forceFinished(true);
        }

        /* renamed from: a */
        public void m9835a(int i, int i2, int i3, int i4) {
            int i5;
            int i6;
            int i7;
            int i8;
            RectF a = PhotoViewAttacher.this.m9907a();
            if (a != null) {
                int round = Math.round(-a.left);
                float f = i;
                if (f < a.width()) {
                    i5 = Math.round(a.width() - f);
                    i6 = 0;
                } else {
                    i6 = round;
                    i5 = i6;
                }
                int round2 = Math.round(-a.top);
                float f2 = i2;
                if (f2 < a.height()) {
                    i7 = Math.round(a.height() - f2);
                    i8 = 0;
                } else {
                    i8 = round2;
                    i7 = i8;
                }
                this.f14934c = round;
                this.f14935d = round2;
                if (round != i5 || round2 != i7) {
                    this.f14933b.fling(round, round2, i3, i4, i6, i5, i8, i7, 0, 0);
                }
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            if (!this.f14933b.isFinished() && this.f14933b.computeScrollOffset()) {
                int currX = this.f14933b.getCurrX();
                int currY = this.f14933b.getCurrY();
                PhotoViewAttacher.this.f14913r.postTranslate(this.f14934c - currX, this.f14935d - currY);
                PhotoViewAttacher.this.m9852m();
                this.f14934c = currX;
                this.f14935d = currY;
                Compat.m9922a(PhotoViewAttacher.this.f14908m, this);
            }
        }
    }
}
