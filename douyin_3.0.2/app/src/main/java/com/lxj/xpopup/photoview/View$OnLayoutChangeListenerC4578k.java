package com.lxj.xpopup.photoview;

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
/* renamed from: com.lxj.xpopup.photoview.k */
/* loaded from: classes2.dex */
public class View$OnLayoutChangeListenerC4578k implements View.OnLayoutChangeListener, View.OnTouchListener {

    /* renamed from: i */
    private static float f25883i = 4.0f;

    /* renamed from: j */
    private static float f25884j = 2.5f;

    /* renamed from: k */
    private static float f25885k = 1.0f;

    /* renamed from: l */
    private static int f25886l = 200;

    /* renamed from: m */
    private static final int f25887m = -1;

    /* renamed from: n */
    private static final int f25888n = 0;

    /* renamed from: o */
    private static final int f25889o = 1;

    /* renamed from: p */
    private static final int f25890p = 2;

    /* renamed from: q */
    private static final int f25891q = -1;

    /* renamed from: r */
    private static final int f25892r = 0;

    /* renamed from: s */
    private static final int f25893s = 1;

    /* renamed from: t */
    private static final int f25894t = 2;

    /* renamed from: u */
    private static int f25895u = 1;

    /* renamed from: C */
    private ImageView f25898C;

    /* renamed from: D */
    private GestureDetector f25899D;

    /* renamed from: E */
    private C4568b f25900E;

    /* renamed from: K */
    private AbstractC4571d f25906K;

    /* renamed from: L */
    private AbstractC4573f f25907L;

    /* renamed from: M */
    private AbstractC4572e f25908M;

    /* renamed from: N */
    private AbstractC4577j f25909N;

    /* renamed from: O */
    private View.OnClickListener f25910O;

    /* renamed from: P */
    private View.OnLongClickListener f25911P;

    /* renamed from: Q */
    private AbstractC4574g f25912Q;

    /* renamed from: R */
    private AbstractC4575h f25913R;

    /* renamed from: S */
    private AbstractC4576i f25914S;

    /* renamed from: T */
    private RunnableC4584b f25915T;

    /* renamed from: W */
    private float f25918W;

    /* renamed from: a */
    public boolean f25922a;

    /* renamed from: b */
    public boolean f25924b;

    /* renamed from: c */
    public boolean f25925c;

    /* renamed from: e */
    public boolean f25927e;

    /* renamed from: f */
    public boolean f25928f;

    /* renamed from: g */
    float f25929g;

    /* renamed from: h */
    float f25930h;

    /* renamed from: v */
    private Interpolator f25931v = new AccelerateDecelerateInterpolator();

    /* renamed from: w */
    private int f25932w = f25886l;

    /* renamed from: x */
    private float f25933x = f25885k;

    /* renamed from: y */
    private float f25934y = f25884j;

    /* renamed from: z */
    private float f25935z = f25883i;

    /* renamed from: A */
    private boolean f25896A = true;

    /* renamed from: B */
    private boolean f25897B = false;

    /* renamed from: F */
    private final Matrix f25901F = new Matrix();

    /* renamed from: G */
    private final Matrix f25902G = new Matrix();

    /* renamed from: H */
    private final Matrix f25903H = new Matrix();

    /* renamed from: I */
    private final RectF f25904I = new RectF();

    /* renamed from: J */
    private final float[] f25905J = new float[9];

    /* renamed from: U */
    private int f25916U = 2;

    /* renamed from: V */
    private int f25917V = 2;

    /* renamed from: d */
    public boolean f25926d = false;

    /* renamed from: X */
    private boolean f25919X = true;

    /* renamed from: Y */
    private boolean f25920Y = false;

    /* renamed from: Z */
    private ImageView.ScaleType f25921Z = ImageView.ScaleType.FIT_CENTER;

    /* renamed from: aa */
    private AbstractC4570c f25923aa = new AbstractC4570c() { // from class: com.lxj.xpopup.photoview.k.1
        @Override // com.lxj.xpopup.photoview.AbstractC4570c
        /* renamed from: a */
        public void mo10435a(float f, float f2) {
            if (!View$OnLayoutChangeListenerC4578k.this.f25900E.m10525a()) {
                if (View$OnLayoutChangeListenerC4578k.this.f25914S != null) {
                    View$OnLayoutChangeListenerC4578k.this.f25914S.m10513a(f, f2);
                }
                View$OnLayoutChangeListenerC4578k.this.f25903H.postTranslate(f, f2);
                View$OnLayoutChangeListenerC4578k.this.m10446o();
                View$OnLayoutChangeListenerC4578k kVar = View$OnLayoutChangeListenerC4578k.this;
                kVar.f25922a = kVar.f25917V == 0 && View$OnLayoutChangeListenerC4578k.this.m10466f() != 1.0f;
                View$OnLayoutChangeListenerC4578k kVar2 = View$OnLayoutChangeListenerC4578k.this;
                kVar2.f25924b = kVar2.f25917V == 1 && View$OnLayoutChangeListenerC4578k.this.m10466f() != 1.0f;
                View$OnLayoutChangeListenerC4578k kVar3 = View$OnLayoutChangeListenerC4578k.this;
                kVar3.f25925c = kVar3.f25916U == 0 && View$OnLayoutChangeListenerC4578k.this.m10466f() != 1.0f;
                View$OnLayoutChangeListenerC4578k kVar4 = View$OnLayoutChangeListenerC4578k.this;
                kVar4.f25926d = kVar4.f25916U == 1 && View$OnLayoutChangeListenerC4578k.this.m10466f() != 1.0f;
                ViewParent parent = View$OnLayoutChangeListenerC4578k.this.f25898C.getParent();
                if (parent != null) {
                    if (!View$OnLayoutChangeListenerC4578k.this.f25896A || View$OnLayoutChangeListenerC4578k.this.f25900E.m10525a() || View$OnLayoutChangeListenerC4578k.this.f25897B) {
                        if (View$OnLayoutChangeListenerC4578k.this.f25916U != 2 || !View$OnLayoutChangeListenerC4578k.this.f25920Y || !View$OnLayoutChangeListenerC4578k.this.f25928f) {
                            parent.requestDisallowInterceptTouchEvent(true);
                        } else {
                            parent.requestDisallowInterceptTouchEvent(false);
                        }
                    } else if ((View$OnLayoutChangeListenerC4578k.this.f25916U == 2 && !View$OnLayoutChangeListenerC4578k.this.f25920Y) || ((View$OnLayoutChangeListenerC4578k.this.f25916U == 0 && f >= 0.0f && View$OnLayoutChangeListenerC4578k.this.f25928f) || (View$OnLayoutChangeListenerC4578k.this.f25916U == 1 && f <= -0.0f && View$OnLayoutChangeListenerC4578k.this.f25928f))) {
                        parent.requestDisallowInterceptTouchEvent(false);
                    } else if ((View$OnLayoutChangeListenerC4578k.this.f25917V == 2 && View$OnLayoutChangeListenerC4578k.this.f25927e) || ((View$OnLayoutChangeListenerC4578k.this.f25922a && f2 > 0.0f && View$OnLayoutChangeListenerC4578k.this.f25927e) || (View$OnLayoutChangeListenerC4578k.this.f25924b && f2 < 0.0f && View$OnLayoutChangeListenerC4578k.this.f25927e))) {
                        parent.requestDisallowInterceptTouchEvent(false);
                    } else if (!View$OnLayoutChangeListenerC4578k.this.f25920Y) {
                    } else {
                        if ((View$OnLayoutChangeListenerC4578k.this.f25917V == 0 && f2 > 0.0f && View$OnLayoutChangeListenerC4578k.this.f25927e) || (View$OnLayoutChangeListenerC4578k.this.f25917V == 1 && f2 < 0.0f && View$OnLayoutChangeListenerC4578k.this.f25927e)) {
                            parent.requestDisallowInterceptTouchEvent(false);
                        }
                    }
                }
            }
        }

        @Override // com.lxj.xpopup.photoview.AbstractC4570c
        /* renamed from: a */
        public void mo10433a(float f, float f2, float f3, float f4) {
            View$OnLayoutChangeListenerC4578k kVar = View$OnLayoutChangeListenerC4578k.this;
            kVar.f25915T = new RunnableC4584b(kVar.f25898C.getContext());
            RunnableC4584b bVar = View$OnLayoutChangeListenerC4578k.this.f25915T;
            View$OnLayoutChangeListenerC4578k kVar2 = View$OnLayoutChangeListenerC4578k.this;
            int a = kVar2.m10497a(kVar2.f25898C);
            View$OnLayoutChangeListenerC4578k kVar3 = View$OnLayoutChangeListenerC4578k.this;
            bVar.m10430a(a, kVar3.m10482b(kVar3.f25898C), (int) f3, (int) f4);
            View$OnLayoutChangeListenerC4578k.this.f25898C.post(View$OnLayoutChangeListenerC4578k.this.f25915T);
        }

        @Override // com.lxj.xpopup.photoview.AbstractC4570c
        /* renamed from: a */
        public void mo10434a(float f, float f2, float f3) {
            if (View$OnLayoutChangeListenerC4578k.this.m10466f() < View$OnLayoutChangeListenerC4578k.this.f25935z || f < 1.0f) {
                if (View$OnLayoutChangeListenerC4578k.this.f25912Q != null) {
                    View$OnLayoutChangeListenerC4578k.this.f25912Q.m10515a(f, f2, f3);
                }
                View$OnLayoutChangeListenerC4578k.this.f25903H.postScale(f, f, f2, f3);
                View$OnLayoutChangeListenerC4578k.this.m10446o();
            }
        }
    };

    public View$OnLayoutChangeListenerC4578k(ImageView imageView) {
        this.f25898C = imageView;
        imageView.setOnTouchListener(this);
        imageView.addOnLayoutChangeListener(this);
        if (!imageView.isInEditMode()) {
            this.f25918W = 0.0f;
            this.f25900E = new C4568b(imageView.getContext(), this.f25923aa);
            this.f25899D = new GestureDetector(imageView.getContext(), new GestureDetector.SimpleOnGestureListener() { // from class: com.lxj.xpopup.photoview.k.2
                @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
                public void onLongPress(MotionEvent motionEvent) {
                    if (View$OnLayoutChangeListenerC4578k.this.f25911P != null) {
                        View$OnLayoutChangeListenerC4578k.this.f25911P.onLongClick(View$OnLayoutChangeListenerC4578k.this.f25898C);
                    }
                }

                @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
                public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
                    if (View$OnLayoutChangeListenerC4578k.this.f25913R == null || View$OnLayoutChangeListenerC4578k.this.m10466f() > View$OnLayoutChangeListenerC4578k.f25885k || motionEvent.getPointerCount() > View$OnLayoutChangeListenerC4578k.f25895u || motionEvent2.getPointerCount() > View$OnLayoutChangeListenerC4578k.f25895u) {
                        return false;
                    }
                    return View$OnLayoutChangeListenerC4578k.this.f25913R.m10514a(motionEvent, motionEvent2, f, f2);
                }
            });
            this.f25899D.setOnDoubleTapListener(new GestureDetector.OnDoubleTapListener() { // from class: com.lxj.xpopup.photoview.k.3
                @Override // android.view.GestureDetector.OnDoubleTapListener
                public boolean onDoubleTapEvent(MotionEvent motionEvent) {
                    return true;
                }

                @Override // android.view.GestureDetector.OnDoubleTapListener
                public boolean onSingleTapConfirmed(MotionEvent motionEvent) {
                    if (View$OnLayoutChangeListenerC4578k.this.f25910O != null) {
                        View$OnLayoutChangeListenerC4578k.this.f25910O.onClick(View$OnLayoutChangeListenerC4578k.this.f25898C);
                    }
                    RectF b = View$OnLayoutChangeListenerC4578k.this.m10485b();
                    float x = motionEvent.getX();
                    float y = motionEvent.getY();
                    if (View$OnLayoutChangeListenerC4578k.this.f25909N != null) {
                        View$OnLayoutChangeListenerC4578k.this.f25909N.m10512a(View$OnLayoutChangeListenerC4578k.this.f25898C, x, y);
                    }
                    if (b == null) {
                        return false;
                    }
                    if (b.contains(x, y)) {
                        float width = (x - b.left) / b.width();
                        float height = (y - b.top) / b.height();
                        if (View$OnLayoutChangeListenerC4578k.this.f25907L == null) {
                            return true;
                        }
                        View$OnLayoutChangeListenerC4578k.this.f25907L.m10516a(View$OnLayoutChangeListenerC4578k.this.f25898C, width, height);
                        return true;
                    } else if (View$OnLayoutChangeListenerC4578k.this.f25908M == null) {
                        return false;
                    } else {
                        View$OnLayoutChangeListenerC4578k.this.f25908M.m10517a(View$OnLayoutChangeListenerC4578k.this.f25898C);
                        return false;
                    }
                }

                @Override // android.view.GestureDetector.OnDoubleTapListener
                public boolean onDoubleTap(MotionEvent motionEvent) {
                    try {
                        float f = View$OnLayoutChangeListenerC4578k.this.m10466f();
                        float x = motionEvent.getX();
                        float y = motionEvent.getY();
                        if (f < View$OnLayoutChangeListenerC4578k.this.m10474d()) {
                            View$OnLayoutChangeListenerC4578k.this.m10508a(View$OnLayoutChangeListenerC4578k.this.m10474d(), x, y, true);
                        } else if (f < View$OnLayoutChangeListenerC4578k.this.m10474d() || f >= View$OnLayoutChangeListenerC4578k.this.m10470e()) {
                            View$OnLayoutChangeListenerC4578k.this.m10508a(View$OnLayoutChangeListenerC4578k.this.m10478c(), x, y, true);
                        } else {
                            View$OnLayoutChangeListenerC4578k.this.m10508a(View$OnLayoutChangeListenerC4578k.this.m10470e(), x, y, true);
                        }
                    } catch (ArrayIndexOutOfBoundsException unused) {
                    }
                    return true;
                }
            });
        }
    }

    /* renamed from: a */
    public void m10502a(GestureDetector.OnDoubleTapListener onDoubleTapListener) {
        this.f25899D.setOnDoubleTapListener(onDoubleTapListener);
    }

    /* renamed from: a */
    public void m10493a(AbstractC4574g gVar) {
        this.f25912Q = gVar;
    }

    /* renamed from: a */
    public void m10492a(AbstractC4575h hVar) {
        this.f25913R = hVar;
    }

    @Deprecated
    /* renamed from: a */
    public boolean m10511a() {
        return this.f25919X;
    }

    /* renamed from: b */
    public RectF m10485b() {
        m10444p();
        return m10468e(m10450m());
    }

    /* renamed from: a */
    public boolean m10505a(Matrix matrix) {
        if (matrix == null) {
            throw new IllegalArgumentException("Matrix cannot be null");
        } else if (this.f25898C.getDrawable() == null) {
            return false;
        } else {
            this.f25903H.set(matrix);
            m10446o();
            return true;
        }
    }

    /* renamed from: a */
    public void m10510a(float f) {
        this.f25918W = f % 360.0f;
        m10458i();
        m10477c(this.f25918W);
        m10446o();
    }

    /* renamed from: b */
    public void m10484b(float f) {
        this.f25903H.setRotate(f % 360.0f);
        m10446o();
    }

    /* renamed from: c */
    public void m10477c(float f) {
        this.f25903H.postRotate(f % 360.0f);
        m10446o();
    }

    /* renamed from: c */
    public float m10478c() {
        return this.f25933x;
    }

    /* renamed from: d */
    public float m10474d() {
        return this.f25934y;
    }

    /* renamed from: e */
    public float m10470e() {
        return this.f25935z;
    }

    /* renamed from: f */
    public float m10466f() {
        return (float) Math.sqrt(((float) Math.pow(m10504a(this.f25903H, 0), 2.0d)) + ((float) Math.pow(m10504a(this.f25903H, 3), 2.0d)));
    }

    /* renamed from: g */
    public ImageView.ScaleType m10463g() {
        return this.f25921Z;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        if (i != i5 || i2 != i6 || i3 != i7 || i4 != i8) {
            m10503a(this.f25898C.getDrawable());
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        boolean z;
        boolean z2 = false;
        if (!this.f25919X || !C4585l.m10426a((ImageView) view)) {
            return false;
        }
        switch (motionEvent.getAction()) {
            case 0:
                this.f25929g = motionEvent.getX();
                this.f25930h = motionEvent.getY();
                ViewParent parent = view.getParent();
                m10442q();
                if (parent != null) {
                    parent.requestDisallowInterceptTouchEvent(true);
                }
                z = false;
                break;
            case 1:
            case 3:
                this.f25922a = false;
                if (m10466f() >= this.f25933x) {
                    if (m10466f() > this.f25935z) {
                        RectF b = m10485b();
                        if (b == null) {
                            z = false;
                            break;
                        } else {
                            view.post(new RunnableC4583a(m10466f(), this.f25935z, b.centerX(), b.centerY()));
                            z = true;
                            break;
                        }
                    }
                    z = false;
                    break;
                } else {
                    RectF b2 = m10485b();
                    if (b2 == null) {
                        z = false;
                        break;
                    } else {
                        view.post(new RunnableC4583a(m10466f(), this.f25933x, b2.centerX(), b2.centerY()));
                        z = true;
                        break;
                    }
                }
            case 2:
                float abs = Math.abs(motionEvent.getX() - this.f25929g);
                float abs2 = Math.abs(motionEvent.getY() - this.f25930h);
                if (this.f25920Y) {
                    this.f25927e = abs2 > abs;
                    this.f25928f = abs > abs2 * 2.0f;
                } else {
                    this.f25927e = ((double) m10466f()) != 1.0d && abs2 > abs;
                    this.f25928f = ((double) m10466f()) != 1.0d && abs > abs2 * 2.0f;
                }
                z = false;
                break;
            default:
                z = false;
                break;
        }
        C4568b bVar = this.f25900E;
        if (bVar != null) {
            boolean a = bVar.m10525a();
            boolean b3 = this.f25900E.m10522b();
            z = this.f25900E.m10524a(motionEvent);
            boolean z3 = !a && !this.f25900E.m10525a();
            boolean z4 = !b3 && !this.f25900E.m10522b();
            if (z3 && z4) {
                z2 = true;
            }
            this.f25897B = z2;
        }
        GestureDetector gestureDetector = this.f25899D;
        if (gestureDetector == null || !gestureDetector.onTouchEvent(motionEvent)) {
            return z;
        }
        return true;
    }

    /* renamed from: a */
    public void m10486a(boolean z) {
        this.f25896A = z;
    }

    /* renamed from: d */
    public void m10473d(float f) {
        C4585l.m10429a(f, this.f25934y, this.f25935z);
        this.f25933x = f;
    }

    /* renamed from: e */
    public void m10469e(float f) {
        C4585l.m10429a(this.f25933x, f, this.f25935z);
        this.f25934y = f;
    }

    /* renamed from: f */
    public void m10465f(float f) {
        C4585l.m10429a(this.f25933x, this.f25934y, f);
        this.f25935z = f;
    }

    /* renamed from: a */
    public void m10509a(float f, float f2, float f3) {
        C4585l.m10429a(f, f2, f3);
        this.f25933x = f;
        this.f25934y = f2;
        this.f25935z = f3;
    }

    /* renamed from: a */
    public void m10500a(View.OnLongClickListener onLongClickListener) {
        this.f25911P = onLongClickListener;
    }

    /* renamed from: a */
    public void m10501a(View.OnClickListener onClickListener) {
        this.f25910O = onClickListener;
    }

    /* renamed from: a */
    public void m10496a(AbstractC4571d dVar) {
        this.f25906K = dVar;
    }

    /* renamed from: a */
    public void m10494a(AbstractC4573f fVar) {
        this.f25907L = fVar;
    }

    /* renamed from: a */
    public void m10495a(AbstractC4572e eVar) {
        this.f25908M = eVar;
    }

    /* renamed from: a */
    public void m10490a(AbstractC4577j jVar) {
        this.f25909N = jVar;
    }

    /* renamed from: a */
    public void m10491a(AbstractC4576i iVar) {
        this.f25914S = iVar;
    }

    /* renamed from: g */
    public void m10462g(float f) {
        m10507a(f, false);
    }

    /* renamed from: a */
    public void m10507a(float f, boolean z) {
        m10508a(f, this.f25898C.getRight() / 2, this.f25898C.getBottom() / 2, z);
    }

    /* renamed from: a */
    public void m10508a(float f, float f2, float f3, boolean z) {
        if (z) {
            this.f25898C.post(new RunnableC4583a(m10466f(), f, f2, f3));
            return;
        }
        this.f25903H.setScale(f, f, f2, f3);
        m10446o();
    }

    /* renamed from: a */
    public void m10499a(Interpolator interpolator) {
        this.f25931v = interpolator;
    }

    /* renamed from: a */
    public void m10498a(ImageView.ScaleType scaleType) {
        if (C4585l.m10427a(scaleType) && scaleType != this.f25921Z) {
            this.f25921Z = scaleType;
            m10458i();
        }
    }

    /* renamed from: h */
    public boolean m10460h() {
        return this.f25919X;
    }

    /* renamed from: b */
    public void m10479b(boolean z) {
        this.f25919X = z;
        m10458i();
    }

    /* renamed from: i */
    public void m10458i() {
        if (this.f25919X) {
            m10503a(this.f25898C.getDrawable());
        } else {
            m10448n();
        }
    }

    /* renamed from: b */
    public void m10483b(Matrix matrix) {
        matrix.set(m10450m());
    }

    /* renamed from: c */
    public void m10476c(Matrix matrix) {
        matrix.set(this.f25903H);
    }

    /* renamed from: m */
    private Matrix m10450m() {
        this.f25902G.set(this.f25901F);
        this.f25902G.postConcat(this.f25903H);
        return this.f25902G;
    }

    /* renamed from: j */
    public Matrix m10456j() {
        return this.f25902G;
    }

    /* renamed from: a */
    public void m10506a(int i) {
        this.f25932w = i;
    }

    /* renamed from: a */
    public float m10504a(Matrix matrix, int i) {
        matrix.getValues(this.f25905J);
        return this.f25905J[i];
    }

    /* renamed from: n */
    private void m10448n() {
        this.f25903H.reset();
        m10477c(this.f25918W);
        m10472d(m10450m());
        m10444p();
    }

    /* renamed from: d */
    private void m10472d(Matrix matrix) {
        RectF e;
        this.f25898C.setImageMatrix(matrix);
        if (this.f25906K != null && (e = m10468e(matrix)) != null) {
            this.f25906K.m10518a(e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: o */
    public void m10446o() {
        if (m10444p()) {
            m10472d(m10450m());
        }
    }

    /* renamed from: e */
    private RectF m10468e(Matrix matrix) {
        Drawable drawable = this.f25898C.getDrawable();
        if (drawable == null) {
            return null;
        }
        this.f25904I.set(0.0f, 0.0f, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
        matrix.mapRect(this.f25904I);
        return this.f25904I;
    }

    /* renamed from: a */
    private void m10503a(Drawable drawable) {
        if (drawable != null) {
            float a = m10497a(this.f25898C);
            float b = m10482b(this.f25898C);
            int intrinsicWidth = drawable.getIntrinsicWidth();
            int intrinsicHeight = drawable.getIntrinsicHeight();
            this.f25901F.reset();
            float f = intrinsicWidth;
            float f2 = a / f;
            float f3 = intrinsicHeight;
            float f4 = b / f3;
            if (this.f25921Z != ImageView.ScaleType.CENTER) {
                if (this.f25921Z != ImageView.ScaleType.CENTER_CROP) {
                    if (this.f25921Z != ImageView.ScaleType.CENTER_INSIDE) {
                        RectF rectF = new RectF(0.0f, 0.0f, f, f3);
                        RectF rectF2 = new RectF(0.0f, 0.0f, a, b);
                        if (((int) this.f25918W) % 180 != 0) {
                            rectF = new RectF(0.0f, 0.0f, f3, f);
                        }
                        switch (C45824.f25939a[this.f25921Z.ordinal()]) {
                            case 1:
                                if (f3 > b && (f3 * 1.0f) / f > (b * 1.0f) / a) {
                                    this.f25920Y = true;
                                    this.f25901F.setRectToRect(rectF, new RectF(0.0f, 0.0f, a, f3 * f2), Matrix.ScaleToFit.START);
                                    break;
                                } else {
                                    this.f25901F.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.CENTER);
                                    break;
                                }
                            case 2:
                                this.f25901F.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.START);
                                break;
                            case 3:
                                this.f25901F.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.END);
                                break;
                            case 4:
                                this.f25901F.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.FILL);
                                break;
                        }
                    } else {
                        float min = Math.min(1.0f, Math.min(f2, f4));
                        this.f25901F.postScale(min, min);
                        this.f25901F.postTranslate((a - (f * min)) / 2.0f, (b - (f3 * min)) / 2.0f);
                    }
                } else {
                    float max = Math.max(f2, f4);
                    this.f25901F.postScale(max, max);
                    this.f25901F.postTranslate((a - (f * max)) / 2.0f, (b - (f3 * max)) / 2.0f);
                }
            } else {
                this.f25901F.postTranslate((a - f) / 2.0f, (b - f3) / 2.0f);
            }
            m10448n();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: PhotoViewAttacher.java */
    /* renamed from: com.lxj.xpopup.photoview.k$4 */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class C45824 {

        /* renamed from: a */
        static final /* synthetic */ int[] f25939a = new int[ImageView.ScaleType.values().length];

        static {
            try {
                f25939a[ImageView.ScaleType.FIT_CENTER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f25939a[ImageView.ScaleType.FIT_START.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f25939a[ImageView.ScaleType.FIT_END.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f25939a[ImageView.ScaleType.FIT_XY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* renamed from: p */
    private boolean m10444p() {
        float f;
        RectF e = m10468e(m10450m());
        if (e == null) {
            return false;
        }
        float height = e.height();
        float width = e.width();
        float b = m10482b(this.f25898C);
        float f2 = 0.0f;
        if (height <= b && e.top >= 0.0f) {
            switch (C45824.f25939a[this.f25921Z.ordinal()]) {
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
            this.f25917V = 2;
        } else if (e.top >= 0.0f) {
            this.f25917V = 0;
            f = -e.top;
        } else if (e.bottom <= b) {
            this.f25917V = 1;
            f = b - e.bottom;
        } else {
            this.f25917V = -1;
            f = 0.0f;
        }
        float a = m10497a(this.f25898C);
        if (width <= a && e.left >= 0.0f) {
            switch (C45824.f25939a[this.f25921Z.ordinal()]) {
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
            this.f25916U = 2;
        } else if (e.left >= 0.0f) {
            this.f25916U = 0;
            f2 = -e.left;
        } else if (e.right <= a) {
            f2 = a - e.right;
            this.f25916U = 1;
        } else {
            this.f25916U = -1;
        }
        this.f25903H.postTranslate(f2, f);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public int m10497a(ImageView imageView) {
        return (imageView.getWidth() - imageView.getPaddingLeft()) - imageView.getPaddingRight();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public int m10482b(ImageView imageView) {
        return (imageView.getHeight() - imageView.getPaddingTop()) - imageView.getPaddingBottom();
    }

    /* renamed from: q */
    private void m10442q() {
        RunnableC4584b bVar = this.f25915T;
        if (bVar != null) {
            bVar.m10431a();
            this.f25915T = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: PhotoViewAttacher.java */
    /* renamed from: com.lxj.xpopup.photoview.k$a */
    /* loaded from: classes2.dex */
    public class RunnableC4583a implements Runnable {

        /* renamed from: b */
        private final float f25941b;

        /* renamed from: c */
        private final float f25942c;

        /* renamed from: d */
        private final long f25943d = System.currentTimeMillis();

        /* renamed from: e */
        private final float f25944e;

        /* renamed from: f */
        private final float f25945f;

        public RunnableC4583a(float f, float f2, float f3, float f4) {
            this.f25941b = f3;
            this.f25942c = f4;
            this.f25944e = f;
            this.f25945f = f2;
        }

        @Override // java.lang.Runnable
        public void run() {
            float a = m10432a();
            float f = this.f25944e;
            View$OnLayoutChangeListenerC4578k.this.f25923aa.mo10434a((f + ((this.f25945f - f) * a)) / View$OnLayoutChangeListenerC4578k.this.m10466f(), this.f25941b, this.f25942c);
            if (a < 1.0f) {
                C4567a.m10527a(View$OnLayoutChangeListenerC4578k.this.f25898C, this);
            }
        }

        /* renamed from: a */
        private float m10432a() {
            return View$OnLayoutChangeListenerC4578k.this.f25931v.getInterpolation(Math.min(1.0f, (((float) (System.currentTimeMillis() - this.f25943d)) * 1.0f) / View$OnLayoutChangeListenerC4578k.this.f25932w));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: PhotoViewAttacher.java */
    /* renamed from: com.lxj.xpopup.photoview.k$b */
    /* loaded from: classes2.dex */
    public class RunnableC4584b implements Runnable {

        /* renamed from: b */
        private final OverScroller f25947b;

        /* renamed from: c */
        private int f25948c;

        /* renamed from: d */
        private int f25949d;

        public RunnableC4584b(Context context) {
            this.f25947b = new OverScroller(context);
        }

        /* renamed from: a */
        public void m10431a() {
            this.f25947b.forceFinished(true);
        }

        /* renamed from: a */
        public void m10430a(int i, int i2, int i3, int i4) {
            int i5;
            int i6;
            int i7;
            int i8;
            RectF b = View$OnLayoutChangeListenerC4578k.this.m10485b();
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
                this.f25948c = round;
                this.f25949d = round2;
                if (round != i5 || round2 != i7) {
                    this.f25947b.fling(round, round2, i3, i4, i6, i5, i8, i7, 0, 0);
                }
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            if (!this.f25947b.isFinished() && this.f25947b.computeScrollOffset()) {
                int currX = this.f25947b.getCurrX();
                int currY = this.f25947b.getCurrY();
                View$OnLayoutChangeListenerC4578k.this.f25903H.postTranslate(this.f25948c - currX, this.f25949d - currY);
                View$OnLayoutChangeListenerC4578k.this.m10446o();
                this.f25948c = currX;
                this.f25949d = currY;
                C4567a.m10527a(View$OnLayoutChangeListenerC4578k.this.f25898C, this);
            }
        }
    }
}
