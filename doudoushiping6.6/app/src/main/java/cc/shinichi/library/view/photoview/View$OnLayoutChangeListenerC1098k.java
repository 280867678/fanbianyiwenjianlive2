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
/* loaded from: classes2.dex */
public class View$OnLayoutChangeListenerC1098k implements View.OnLayoutChangeListener, View.OnTouchListener {

    /* renamed from: a */
    private static final int f3342a = -1;

    /* renamed from: b */
    private static final int f3343b = 0;

    /* renamed from: c */
    private static final int f3344c = 1;

    /* renamed from: d */
    private static final int f3345d = 2;

    /* renamed from: e */
    private static final int f3346e = -1;

    /* renamed from: f */
    private static final int f3347f = 0;

    /* renamed from: g */
    private static final int f3348g = 1;

    /* renamed from: h */
    private static final int f3349h = 2;

    /* renamed from: i */
    private static float f3350i = 3.0f;

    /* renamed from: j */
    private static float f3351j = 1.75f;

    /* renamed from: k */
    private static float f3352k = 1.0f;

    /* renamed from: l */
    private static int f3353l = 200;

    /* renamed from: m */
    private static int f3354m = 1;

    /* renamed from: A */
    private GestureDetector f3355A;

    /* renamed from: B */
    private C1088b f3356B;

    /* renamed from: C */
    private AbstractC1091d f3357C;

    /* renamed from: D */
    private AbstractC1093f f3358D;

    /* renamed from: E */
    private AbstractC1092e f3359E;

    /* renamed from: F */
    private AbstractC1097j f3360F;

    /* renamed from: G */
    private View.OnClickListener f3361G;

    /* renamed from: H */
    private View.OnLongClickListener f3362H;

    /* renamed from: I */
    private AbstractC1094g f3363I;

    /* renamed from: J */
    private AbstractC1095h f3364J;

    /* renamed from: K */
    private AbstractC1096i f3365K;

    /* renamed from: L */
    private RunnableC1104b f3366L;

    /* renamed from: O */
    private float f3369O;

    /* renamed from: z */
    private ImageView f3385z;

    /* renamed from: n */
    private final Matrix f3373n = new Matrix();

    /* renamed from: o */
    private final Matrix f3374o = new Matrix();

    /* renamed from: p */
    private final Matrix f3375p = new Matrix();

    /* renamed from: q */
    private final RectF f3376q = new RectF();

    /* renamed from: r */
    private final float[] f3377r = new float[9];

    /* renamed from: s */
    private Interpolator f3378s = new AccelerateDecelerateInterpolator();

    /* renamed from: t */
    private int f3379t = f3353l;

    /* renamed from: u */
    private float f3380u = f3352k;

    /* renamed from: v */
    private float f3381v = f3351j;

    /* renamed from: w */
    private float f3382w = f3350i;

    /* renamed from: x */
    private boolean f3383x = true;

    /* renamed from: y */
    private boolean f3384y = false;

    /* renamed from: M */
    private int f3367M = 2;

    /* renamed from: N */
    private int f3368N = 2;

    /* renamed from: P */
    private boolean f3370P = true;

    /* renamed from: Q */
    private ImageView.ScaleType f3371Q = ImageView.ScaleType.FIT_CENTER;

    /* renamed from: R */
    private AbstractC1090c f3372R = new AbstractC1090c() { // from class: cc.shinichi.library.view.photoview.k.1
        @Override // cc.shinichi.library.view.photoview.AbstractC1090c
        /* renamed from: a */
        public void mo69676a(float f, float f2) {
            if (!View$OnLayoutChangeListenerC1098k.this.f3356B.m69755a()) {
                if (View$OnLayoutChangeListenerC1098k.this.f3365K != null) {
                    View$OnLayoutChangeListenerC1098k.this.f3365K.m69743a(f, f2);
                }
                View$OnLayoutChangeListenerC1098k.this.f3375p.postTranslate(f, f2);
                View$OnLayoutChangeListenerC1098k.this.m69686o();
                ViewParent parent = View$OnLayoutChangeListenerC1098k.this.f3385z.getParent();
                if (!View$OnLayoutChangeListenerC1098k.this.f3383x || View$OnLayoutChangeListenerC1098k.this.f3356B.m69755a() || View$OnLayoutChangeListenerC1098k.this.f3384y) {
                    if (parent != null) {
                        parent.requestDisallowInterceptTouchEvent(true);
                    }
                } else if ((View$OnLayoutChangeListenerC1098k.this.f3367M == 2 || ((View$OnLayoutChangeListenerC1098k.this.f3367M == 0 && f >= 1.0f) || ((View$OnLayoutChangeListenerC1098k.this.f3367M == 1 && f <= -1.0f) || ((View$OnLayoutChangeListenerC1098k.this.f3368N == 0 && f2 >= 1.0f) || (View$OnLayoutChangeListenerC1098k.this.f3368N == 1 && f2 <= -1.0f))))) && parent != null) {
                    parent.requestDisallowInterceptTouchEvent(false);
                }
            }
        }

        @Override // cc.shinichi.library.view.photoview.AbstractC1090c
        /* renamed from: a */
        public void mo69674a(float f, float f2, float f3, float f4) {
            View$OnLayoutChangeListenerC1098k kVar = View$OnLayoutChangeListenerC1098k.this;
            kVar.f3366L = new RunnableC1104b(kVar.f3385z.getContext());
            RunnableC1104b bVar = View$OnLayoutChangeListenerC1098k.this.f3366L;
            View$OnLayoutChangeListenerC1098k kVar2 = View$OnLayoutChangeListenerC1098k.this;
            int a = kVar2.m69730a(kVar2.f3385z);
            View$OnLayoutChangeListenerC1098k kVar3 = View$OnLayoutChangeListenerC1098k.this;
            bVar.m69671a(a, kVar3.m69722b(kVar3.f3385z), (int) f3, (int) f4);
            View$OnLayoutChangeListenerC1098k.this.f3385z.post(View$OnLayoutChangeListenerC1098k.this.f3366L);
        }

        @Override // cc.shinichi.library.view.photoview.AbstractC1090c
        /* renamed from: a */
        public void mo69675a(float f, float f2, float f3) {
            if (View$OnLayoutChangeListenerC1098k.this.m69706f() < View$OnLayoutChangeListenerC1098k.this.f3382w || f < 1.0f) {
                if (View$OnLayoutChangeListenerC1098k.this.f3363I != null) {
                    View$OnLayoutChangeListenerC1098k.this.f3363I.m69745a(f, f2, f3);
                }
                View$OnLayoutChangeListenerC1098k.this.f3375p.postScale(f, f, f2, f3);
                View$OnLayoutChangeListenerC1098k.this.m69686o();
            }
        }
    };

    public View$OnLayoutChangeListenerC1098k(ImageView imageView) {
        this.f3385z = imageView;
        imageView.setOnTouchListener(this);
        imageView.addOnLayoutChangeListener(this);
        if (!imageView.isInEditMode()) {
            this.f3369O = 0.0f;
            this.f3356B = new C1088b(imageView.getContext(), this.f3372R);
            this.f3355A = new GestureDetector(imageView.getContext(), new GestureDetector.SimpleOnGestureListener() { // from class: cc.shinichi.library.view.photoview.k.2
                @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
                public void onLongPress(MotionEvent motionEvent) {
                    if (View$OnLayoutChangeListenerC1098k.this.f3362H != null) {
                        View$OnLayoutChangeListenerC1098k.this.f3362H.onLongClick(View$OnLayoutChangeListenerC1098k.this.f3385z);
                    }
                }

                @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
                public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
                    if (View$OnLayoutChangeListenerC1098k.this.f3364J == null || View$OnLayoutChangeListenerC1098k.this.m69706f() > View$OnLayoutChangeListenerC1098k.f3352k || motionEvent.getPointerCount() > View$OnLayoutChangeListenerC1098k.f3354m || motionEvent2.getPointerCount() > View$OnLayoutChangeListenerC1098k.f3354m) {
                        return false;
                    }
                    return View$OnLayoutChangeListenerC1098k.this.f3364J.m69744a(motionEvent, motionEvent2, f, f2);
                }
            });
            this.f3355A.setOnDoubleTapListener(new GestureDetector.OnDoubleTapListener() { // from class: cc.shinichi.library.view.photoview.k.3
                @Override // android.view.GestureDetector.OnDoubleTapListener
                public boolean onDoubleTapEvent(MotionEvent motionEvent) {
                    return false;
                }

                @Override // android.view.GestureDetector.OnDoubleTapListener
                public boolean onSingleTapConfirmed(MotionEvent motionEvent) {
                    if (View$OnLayoutChangeListenerC1098k.this.f3361G != null) {
                        View$OnLayoutChangeListenerC1098k.this.f3361G.onClick(View$OnLayoutChangeListenerC1098k.this.f3385z);
                    }
                    RectF b = View$OnLayoutChangeListenerC1098k.this.m69725b();
                    float x = motionEvent.getX();
                    float y = motionEvent.getY();
                    if (View$OnLayoutChangeListenerC1098k.this.f3360F != null) {
                        View$OnLayoutChangeListenerC1098k.this.f3360F.m69742a(View$OnLayoutChangeListenerC1098k.this.f3385z, x, y);
                    }
                    if (b == null) {
                        return false;
                    }
                    if (b.contains(x, y)) {
                        float width = (x - b.left) / b.width();
                        float height = (y - b.top) / b.height();
                        if (View$OnLayoutChangeListenerC1098k.this.f3358D == null) {
                            return true;
                        }
                        View$OnLayoutChangeListenerC1098k.this.f3358D.m69746a(View$OnLayoutChangeListenerC1098k.this.f3385z, width, height);
                        return true;
                    } else if (View$OnLayoutChangeListenerC1098k.this.f3359E == null) {
                        return false;
                    } else {
                        View$OnLayoutChangeListenerC1098k.this.f3359E.m69747a(View$OnLayoutChangeListenerC1098k.this.f3385z);
                        return false;
                    }
                }

                @Override // android.view.GestureDetector.OnDoubleTapListener
                public boolean onDoubleTap(MotionEvent motionEvent) {
                    try {
                        float f = View$OnLayoutChangeListenerC1098k.this.m69706f();
                        float x = motionEvent.getX();
                        float y = motionEvent.getY();
                        if (f < View$OnLayoutChangeListenerC1098k.this.m69714d()) {
                            View$OnLayoutChangeListenerC1098k.this.m69738a(View$OnLayoutChangeListenerC1098k.this.m69714d(), x, y, true);
                        } else if (f < View$OnLayoutChangeListenerC1098k.this.m69714d() || f >= View$OnLayoutChangeListenerC1098k.this.m69710e()) {
                            View$OnLayoutChangeListenerC1098k.this.m69738a(View$OnLayoutChangeListenerC1098k.this.m69718c(), x, y, true);
                        } else {
                            View$OnLayoutChangeListenerC1098k.this.m69738a(View$OnLayoutChangeListenerC1098k.this.m69710e(), x, y, true);
                        }
                    } catch (ArrayIndexOutOfBoundsException unused) {
                    }
                    return true;
                }
            });
        }
    }

    public void setOnDoubleTapListener(GestureDetector.OnDoubleTapListener onDoubleTapListener) {
        this.f3355A.setOnDoubleTapListener(onDoubleTapListener);
    }

    public void setOnScaleChangeListener(AbstractC1094g gVar) {
        this.f3363I = gVar;
    }

    public void setOnSingleFlingListener(AbstractC1095h hVar) {
        this.f3364J = hVar;
    }

    @Deprecated
    /* renamed from: a */
    public boolean m69741a() {
        return this.f3370P;
    }

    /* renamed from: b */
    public RectF m69725b() {
        m69684p();
        return m69708e(m69690m());
    }

    /* renamed from: a */
    public boolean m69735a(Matrix matrix) {
        if (matrix == null) {
            throw new IllegalArgumentException("Matrix cannot be null");
        } else if (this.f3385z.getDrawable() == null) {
            return false;
        } else {
            this.f3375p.set(matrix);
            m69686o();
            return true;
        }
    }

    /* renamed from: a */
    public void m69740a(float f) {
        this.f3369O = f % 360.0f;
        m69698i();
        m69717c(this.f3369O);
        m69686o();
    }

    /* renamed from: b */
    public void m69724b(float f) {
        this.f3375p.setRotate(f % 360.0f);
        m69686o();
    }

    /* renamed from: c */
    public void m69717c(float f) {
        this.f3375p.postRotate(f % 360.0f);
        m69686o();
    }

    /* renamed from: c */
    public float m69718c() {
        return this.f3380u;
    }

    /* renamed from: d */
    public void m69713d(float f) {
        C1105l.m69670a(f, this.f3381v, this.f3382w);
        this.f3380u = f;
    }

    /* renamed from: d */
    public float m69714d() {
        return this.f3381v;
    }

    /* renamed from: e */
    public void m69709e(float f) {
        C1105l.m69670a(this.f3380u, f, this.f3382w);
        this.f3381v = f;
    }

    /* renamed from: e */
    public float m69710e() {
        return this.f3382w;
    }

    /* renamed from: f */
    public void m69705f(float f) {
        C1105l.m69670a(this.f3380u, this.f3381v, f);
        this.f3382w = f;
    }

    /* renamed from: f */
    public float m69706f() {
        return (float) Math.sqrt(((float) Math.pow(m69734a(this.f3375p, 0), 2.0d)) + ((float) Math.pow(m69734a(this.f3375p, 3), 2.0d)));
    }

    /* renamed from: g */
    public void m69702g(float f) {
        m69737a(f, false);
    }

    /* renamed from: g */
    public ImageView.ScaleType m69703g() {
        return this.f3371Q;
    }

    /* renamed from: a */
    public void m69731a(ImageView.ScaleType scaleType) {
        if (C1105l.m69668a(scaleType) && scaleType != this.f3371Q) {
            this.f3371Q = scaleType;
            m69698i();
        }
    }

    @Override // android.view.View.OnLayoutChangeListener
    public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        if (i != i5 || i2 != i6 || i3 != i7 || i4 != i8) {
            m69733a(this.f3385z.getDrawable());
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
            boolean r0 = r10.f3370P
            r1 = 0
            r2 = 1
            if (r0 == 0) goto Lbe
            r0 = r11
            android.widget.ImageView r0 = (android.widget.ImageView) r0
            boolean r0 = cc.shinichi.library.view.photoview.C1105l.m69667a(r0)
            if (r0 == 0) goto Lbe
            int r0 = r12.getAction()
            if (r0 == 0) goto L6e
            if (r0 == r2) goto L1b
            r3 = 3
            if (r0 == r3) goto L1b
            goto L7a
        L1b:
            float r0 = r10.m69706f()
            float r3 = r10.f3380u
            int r0 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r0 >= 0) goto L44
            android.graphics.RectF r0 = r10.m69725b()
            if (r0 == 0) goto L7a
            cc.shinichi.library.view.photoview.k$a r9 = new cc.shinichi.library.view.photoview.k$a
            float r5 = r10.m69706f()
            float r6 = r10.f3380u
            float r7 = r0.centerX()
            float r8 = r0.centerY()
            r3 = r9
            r4 = r10
            r3.<init>(r5, r6, r7, r8)
            r11.post(r9)
            goto L6c
        L44:
            float r0 = r10.m69706f()
            float r3 = r10.f3382w
            int r0 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r0 <= 0) goto L7a
            android.graphics.RectF r0 = r10.m69725b()
            if (r0 == 0) goto L7a
            cc.shinichi.library.view.photoview.k$a r9 = new cc.shinichi.library.view.photoview.k$a
            float r5 = r10.m69706f()
            float r6 = r10.f3382w
            float r7 = r0.centerX()
            float r8 = r0.centerY()
            r3 = r9
            r4 = r10
            r3.<init>(r5, r6, r7, r8)
            r11.post(r9)
        L6c:
            r11 = 1
            goto L7b
        L6e:
            android.view.ViewParent r11 = r11.getParent()
            if (r11 == 0) goto L77
            r11.requestDisallowInterceptTouchEvent(r2)
        L77:
            r10.m69682q()
        L7a:
            r11 = 0
        L7b:
            cc.shinichi.library.view.photoview.b r0 = r10.f3356B
            if (r0 == 0) goto Lb2
            boolean r11 = r0.m69755a()
            cc.shinichi.library.view.photoview.b r0 = r10.f3356B
            boolean r0 = r0.m69752b()
            cc.shinichi.library.view.photoview.b r3 = r10.f3356B
            boolean r3 = r3.m69754a(r12)
            if (r11 != 0) goto L9b
            cc.shinichi.library.view.photoview.b r11 = r10.f3356B
            boolean r11 = r11.m69755a()
            if (r11 != 0) goto L9b
            r11 = 1
            goto L9c
        L9b:
            r11 = 0
        L9c:
            if (r0 != 0) goto La8
            cc.shinichi.library.view.photoview.b r0 = r10.f3356B
            boolean r0 = r0.m69752b()
            if (r0 != 0) goto La8
            r0 = 1
            goto La9
        La8:
            r0 = 0
        La9:
            if (r11 == 0) goto Lae
            if (r0 == 0) goto Lae
            r1 = 1
        Lae:
            r10.f3384y = r1
            r1 = r3
            goto Lb3
        Lb2:
            r1 = r11
        Lb3:
            android.view.GestureDetector r11 = r10.f3355A
            if (r11 == 0) goto Lbe
            boolean r11 = r11.onTouchEvent(r12)
            if (r11 == 0) goto Lbe
            r1 = 1
        Lbe:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: cc.shinichi.library.view.photoview.View$OnLayoutChangeListenerC1098k.onTouch(android.view.View, android.view.MotionEvent):boolean");
    }

    /* renamed from: a */
    public void m69726a(boolean z) {
        this.f3383x = z;
    }

    /* renamed from: a */
    public void m69739a(float f, float f2, float f3) {
        C1105l.m69670a(f, f2, f3);
        this.f3380u = f;
        this.f3381v = f2;
        this.f3382w = f3;
    }

    public void setOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        this.f3362H = onLongClickListener;
    }

    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.f3361G = onClickListener;
    }

    public void setOnMatrixChangeListener(AbstractC1091d dVar) {
        this.f3357C = dVar;
    }

    public void setOnPhotoTapListener(AbstractC1093f fVar) {
        this.f3358D = fVar;
    }

    public void setOnOutsidePhotoTapListener(AbstractC1092e eVar) {
        this.f3359E = eVar;
    }

    public void setOnViewTapListener(AbstractC1097j jVar) {
        this.f3360F = jVar;
    }

    public void setOnViewDragListener(AbstractC1096i iVar) {
        this.f3365K = iVar;
    }

    /* renamed from: a */
    public void m69737a(float f, boolean z) {
        m69738a(f, this.f3385z.getRight() / 2, this.f3385z.getBottom() / 2, z);
    }

    /* renamed from: a */
    public void m69738a(float f, float f2, float f3, boolean z) {
        if (f < this.f3380u || f > this.f3382w) {
            throw new IllegalArgumentException("Scale must be within the range of minScale and maxScale");
        } else if (z) {
            this.f3385z.post(new RunnableC1103a(m69706f(), f, f2, f3));
        } else {
            this.f3375p.setScale(f, f, f2, f3);
            m69686o();
        }
    }

    /* renamed from: a */
    public void m69732a(Interpolator interpolator) {
        this.f3378s = interpolator;
    }

    /* renamed from: h */
    public boolean m69700h() {
        return this.f3370P;
    }

    /* renamed from: b */
    public void m69719b(boolean z) {
        this.f3370P = z;
        m69698i();
    }

    /* renamed from: i */
    public void m69698i() {
        if (this.f3370P) {
            m69733a(this.f3385z.getDrawable());
        } else {
            m69688n();
        }
    }

    /* renamed from: b */
    public void m69723b(Matrix matrix) {
        matrix.set(m69690m());
    }

    /* renamed from: c */
    public void m69716c(Matrix matrix) {
        matrix.set(this.f3375p);
    }

    /* renamed from: m */
    private Matrix m69690m() {
        this.f3374o.set(this.f3373n);
        this.f3374o.postConcat(this.f3375p);
        return this.f3374o;
    }

    /* renamed from: j */
    public Matrix m69696j() {
        return this.f3374o;
    }

    /* renamed from: a */
    public void m69736a(int i) {
        this.f3379t = i;
    }

    /* renamed from: a */
    private float m69734a(Matrix matrix, int i) {
        matrix.getValues(this.f3377r);
        return this.f3377r[i];
    }

    /* renamed from: n */
    private void m69688n() {
        this.f3375p.reset();
        m69717c(this.f3369O);
        m69712d(m69690m());
        m69684p();
    }

    /* renamed from: d */
    private void m69712d(Matrix matrix) {
        RectF e;
        this.f3385z.setImageMatrix(matrix);
        if (this.f3357C != null && (e = m69708e(matrix)) != null) {
            this.f3357C.m69748a(e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: o */
    public void m69686o() {
        if (m69684p()) {
            m69712d(m69690m());
        }
    }

    /* renamed from: e */
    private RectF m69708e(Matrix matrix) {
        Drawable drawable = this.f3385z.getDrawable();
        if (drawable == null) {
            return null;
        }
        this.f3376q.set(0.0f, 0.0f, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
        matrix.mapRect(this.f3376q);
        return this.f3376q;
    }

    /* renamed from: a */
    private void m69733a(Drawable drawable) {
        if (drawable != null) {
            float a = m69730a(this.f3385z);
            float b = m69722b(this.f3385z);
            int intrinsicWidth = drawable.getIntrinsicWidth();
            int intrinsicHeight = drawable.getIntrinsicHeight();
            this.f3373n.reset();
            float f = intrinsicWidth;
            float f2 = a / f;
            float f3 = intrinsicHeight;
            float f4 = b / f3;
            if (this.f3371Q == ImageView.ScaleType.CENTER) {
                this.f3373n.postTranslate((a - f) / 2.0f, (b - f3) / 2.0f);
            } else if (this.f3371Q == ImageView.ScaleType.CENTER_CROP) {
                float max = Math.max(f2, f4);
                this.f3373n.postScale(max, max);
                this.f3373n.postTranslate((a - (f * max)) / 2.0f, (b - (f3 * max)) / 2.0f);
            } else if (this.f3371Q == ImageView.ScaleType.CENTER_INSIDE) {
                float min = Math.min(1.0f, Math.min(f2, f4));
                this.f3373n.postScale(min, min);
                this.f3373n.postTranslate((a - (f * min)) / 2.0f, (b - (f3 * min)) / 2.0f);
            } else {
                RectF rectF = new RectF(0.0f, 0.0f, f, f3);
                RectF rectF2 = new RectF(0.0f, 0.0f, a, b);
                if (((int) this.f3369O) % 180 != 0) {
                    rectF = new RectF(0.0f, 0.0f, f3, f);
                }
                int i = C11024.f3389a[this.f3371Q.ordinal()];
                if (i == 1) {
                    this.f3373n.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.CENTER);
                } else if (i == 2) {
                    this.f3373n.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.START);
                } else if (i == 3) {
                    this.f3373n.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.END);
                } else if (i == 4) {
                    this.f3373n.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.FILL);
                }
            }
            m69688n();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: cc.shinichi.library.view.photoview.k$4 */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class C11024 {

        /* renamed from: a */
        static final /* synthetic */ int[] f3389a = new int[ImageView.ScaleType.values().length];

        static {
            try {
                f3389a[ImageView.ScaleType.FIT_CENTER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f3389a[ImageView.ScaleType.FIT_START.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f3389a[ImageView.ScaleType.FIT_END.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f3389a[ImageView.ScaleType.FIT_XY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* renamed from: p */
    private boolean m69684p() {
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        RectF e = m69708e(m69690m());
        if (e == null) {
            return false;
        }
        float height = e.height();
        float width = e.width();
        float b = m69722b(this.f3385z);
        float f7 = 0.0f;
        if (height <= b) {
            int i = C11024.f3389a[this.f3371Q.ordinal()];
            if (i != 2) {
                if (i != 3) {
                    f5 = (b - height) / 2.0f;
                    f6 = e.top;
                } else {
                    f5 = b - height;
                    f6 = e.top;
                }
                f4 = f5 - f6;
            } else {
                f4 = -e.top;
            }
            this.f3368N = 2;
            f = f4;
        } else if (e.top > 0.0f) {
            this.f3368N = 0;
            f = -e.top;
        } else if (e.bottom < b) {
            this.f3368N = 1;
            f = b - e.bottom;
        } else {
            this.f3368N = -1;
            f = 0.0f;
        }
        float a = m69730a(this.f3385z);
        if (width <= a) {
            int i2 = C11024.f3389a[this.f3371Q.ordinal()];
            if (i2 != 2) {
                if (i2 != 3) {
                    f2 = (a - width) / 2.0f;
                    f3 = e.left;
                } else {
                    f2 = a - width;
                    f3 = e.left;
                }
                f7 = f2 - f3;
            } else {
                f7 = -e.left;
            }
            this.f3367M = 2;
        } else if (e.left > 0.0f) {
            this.f3367M = 0;
            f7 = -e.left;
        } else if (e.right < a) {
            f7 = a - e.right;
            this.f3367M = 1;
        } else {
            this.f3367M = -1;
        }
        this.f3375p.postTranslate(f7, f);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public int m69730a(ImageView imageView) {
        return (imageView.getWidth() - imageView.getPaddingLeft()) - imageView.getPaddingRight();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public int m69722b(ImageView imageView) {
        return (imageView.getHeight() - imageView.getPaddingTop()) - imageView.getPaddingBottom();
    }

    /* renamed from: q */
    private void m69682q() {
        RunnableC1104b bVar = this.f3366L;
        if (bVar != null) {
            bVar.m69672a();
            this.f3366L = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: cc.shinichi.library.view.photoview.k$a */
    /* loaded from: classes2.dex */
    public class RunnableC1103a implements Runnable {

        /* renamed from: b */
        private final float f3391b;

        /* renamed from: c */
        private final float f3392c;

        /* renamed from: d */
        private final long f3393d = System.currentTimeMillis();

        /* renamed from: e */
        private final float f3394e;

        /* renamed from: f */
        private final float f3395f;

        public RunnableC1103a(float f, float f2, float f3, float f4) {
            this.f3391b = f3;
            this.f3392c = f4;
            this.f3394e = f;
            this.f3395f = f2;
        }

        @Override // java.lang.Runnable
        public void run() {
            float a = m69673a();
            float f = this.f3394e;
            View$OnLayoutChangeListenerC1098k.this.f3372R.mo69675a((f + ((this.f3395f - f) * a)) / View$OnLayoutChangeListenerC1098k.this.m69706f(), this.f3391b, this.f3392c);
            if (a < 1.0f) {
                C1087a.m69757a(View$OnLayoutChangeListenerC1098k.this.f3385z, this);
            }
        }

        /* renamed from: a */
        private float m69673a() {
            return View$OnLayoutChangeListenerC1098k.this.f3378s.getInterpolation(Math.min(1.0f, (((float) (System.currentTimeMillis() - this.f3393d)) * 1.0f) / View$OnLayoutChangeListenerC1098k.this.f3379t));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: cc.shinichi.library.view.photoview.k$b */
    /* loaded from: classes2.dex */
    public class RunnableC1104b implements Runnable {

        /* renamed from: b */
        private final OverScroller f3397b;

        /* renamed from: c */
        private int f3398c;

        /* renamed from: d */
        private int f3399d;

        public RunnableC1104b(Context context) {
            this.f3397b = new OverScroller(context);
        }

        /* renamed from: a */
        public void m69672a() {
            this.f3397b.forceFinished(true);
        }

        /* renamed from: a */
        public void m69671a(int i, int i2, int i3, int i4) {
            int i5;
            int i6;
            int i7;
            int i8;
            RectF b = View$OnLayoutChangeListenerC1098k.this.m69725b();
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
                this.f3398c = round;
                this.f3399d = round2;
                if (round != i5 || round2 != i7) {
                    this.f3397b.fling(round, round2, i3, i4, i6, i5, i8, i7, 0, 0);
                }
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            if (!this.f3397b.isFinished() && this.f3397b.computeScrollOffset()) {
                int currX = this.f3397b.getCurrX();
                int currY = this.f3397b.getCurrY();
                View$OnLayoutChangeListenerC1098k.this.f3375p.postTranslate(this.f3398c - currX, this.f3399d - currY);
                View$OnLayoutChangeListenerC1098k.this.m69686o();
                this.f3398c = currX;
                this.f3399d = currY;
                C1087a.m69757a(View$OnLayoutChangeListenerC1098k.this.f3385z, this);
            }
        }
    }
}
