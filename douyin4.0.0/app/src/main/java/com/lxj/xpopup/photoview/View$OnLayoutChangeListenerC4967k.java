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
public class View$OnLayoutChangeListenerC4967k implements View.OnLayoutChangeListener, View.OnTouchListener {

    /* renamed from: i */
    private static float f28067i = 4.0f;

    /* renamed from: j */
    private static float f28068j = 2.5f;

    /* renamed from: k */
    private static float f28069k = 1.0f;

    /* renamed from: l */
    private static int f28070l = 200;

    /* renamed from: m */
    private static final int f28071m = -1;

    /* renamed from: n */
    private static final int f28072n = 0;

    /* renamed from: o */
    private static final int f28073o = 1;

    /* renamed from: p */
    private static final int f28074p = 2;

    /* renamed from: q */
    private static final int f28075q = -1;

    /* renamed from: r */
    private static final int f28076r = 0;

    /* renamed from: s */
    private static final int f28077s = 1;

    /* renamed from: t */
    private static final int f28078t = 2;

    /* renamed from: u */
    private static int f28079u = 1;

    /* renamed from: C */
    private ImageView f28082C;

    /* renamed from: D */
    private GestureDetector f28083D;

    /* renamed from: E */
    private C4957b f28084E;

    /* renamed from: K */
    private AbstractC4960d f28090K;

    /* renamed from: L */
    private AbstractC4962f f28091L;

    /* renamed from: M */
    private AbstractC4961e f28092M;

    /* renamed from: N */
    private AbstractC4966j f28093N;

    /* renamed from: O */
    private View.OnClickListener f28094O;

    /* renamed from: P */
    private View.OnLongClickListener f28095P;

    /* renamed from: Q */
    private AbstractC4963g f28096Q;

    /* renamed from: R */
    private AbstractC4964h f28097R;

    /* renamed from: S */
    private AbstractC4965i f28098S;

    /* renamed from: T */
    private RunnableC4973b f28099T;

    /* renamed from: W */
    private float f28102W;

    /* renamed from: a */
    public boolean f28106a;

    /* renamed from: b */
    public boolean f28108b;

    /* renamed from: c */
    public boolean f28109c;

    /* renamed from: e */
    public boolean f28111e;

    /* renamed from: f */
    public boolean f28112f;

    /* renamed from: g */
    float f28113g;

    /* renamed from: h */
    float f28114h;

    /* renamed from: v */
    private Interpolator f28115v = new AccelerateDecelerateInterpolator();

    /* renamed from: w */
    private int f28116w = f28070l;

    /* renamed from: x */
    private float f28117x = f28069k;

    /* renamed from: y */
    private float f28118y = f28068j;

    /* renamed from: z */
    private float f28119z = f28067i;

    /* renamed from: A */
    private boolean f28080A = true;

    /* renamed from: B */
    private boolean f28081B = false;

    /* renamed from: F */
    private final Matrix f28085F = new Matrix();

    /* renamed from: G */
    private final Matrix f28086G = new Matrix();

    /* renamed from: H */
    private final Matrix f28087H = new Matrix();

    /* renamed from: I */
    private final RectF f28088I = new RectF();

    /* renamed from: J */
    private final float[] f28089J = new float[9];

    /* renamed from: U */
    private int f28100U = 2;

    /* renamed from: V */
    private int f28101V = 2;

    /* renamed from: d */
    public boolean f28110d = false;

    /* renamed from: X */
    private boolean f28103X = true;

    /* renamed from: Y */
    private boolean f28104Y = false;

    /* renamed from: Z */
    private ImageView.ScaleType f28105Z = ImageView.ScaleType.FIT_CENTER;

    /* renamed from: aa */
    private AbstractC4959c f28107aa = new AbstractC4959c() { // from class: com.lxj.xpopup.photoview.k.1
        @Override // com.lxj.xpopup.photoview.AbstractC4959c
        /* renamed from: a */
        public void mo12848a(float f, float f2) {
            if (!View$OnLayoutChangeListenerC4967k.this.f28084E.m12938a()) {
                if (View$OnLayoutChangeListenerC4967k.this.f28098S != null) {
                    View$OnLayoutChangeListenerC4967k.this.f28098S.m12926a(f, f2);
                }
                View$OnLayoutChangeListenerC4967k.this.f28087H.postTranslate(f, f2);
                View$OnLayoutChangeListenerC4967k.this.m12859o();
                View$OnLayoutChangeListenerC4967k kVar = View$OnLayoutChangeListenerC4967k.this;
                kVar.f28106a = kVar.f28101V == 0 && View$OnLayoutChangeListenerC4967k.this.m12879f() != 1.0f;
                View$OnLayoutChangeListenerC4967k kVar2 = View$OnLayoutChangeListenerC4967k.this;
                kVar2.f28108b = kVar2.f28101V == 1 && View$OnLayoutChangeListenerC4967k.this.m12879f() != 1.0f;
                View$OnLayoutChangeListenerC4967k kVar3 = View$OnLayoutChangeListenerC4967k.this;
                kVar3.f28109c = kVar3.f28100U == 0 && View$OnLayoutChangeListenerC4967k.this.m12879f() != 1.0f;
                View$OnLayoutChangeListenerC4967k kVar4 = View$OnLayoutChangeListenerC4967k.this;
                kVar4.f28110d = kVar4.f28100U == 1 && View$OnLayoutChangeListenerC4967k.this.m12879f() != 1.0f;
                ViewParent parent = View$OnLayoutChangeListenerC4967k.this.f28082C.getParent();
                if (parent != null) {
                    if (!View$OnLayoutChangeListenerC4967k.this.f28080A || View$OnLayoutChangeListenerC4967k.this.f28084E.m12938a() || View$OnLayoutChangeListenerC4967k.this.f28081B) {
                        if (View$OnLayoutChangeListenerC4967k.this.f28100U != 2 || !View$OnLayoutChangeListenerC4967k.this.f28104Y || !View$OnLayoutChangeListenerC4967k.this.f28112f) {
                            parent.requestDisallowInterceptTouchEvent(true);
                        } else {
                            parent.requestDisallowInterceptTouchEvent(false);
                        }
                    } else if ((View$OnLayoutChangeListenerC4967k.this.f28100U == 2 && !View$OnLayoutChangeListenerC4967k.this.f28104Y) || ((View$OnLayoutChangeListenerC4967k.this.f28100U == 0 && f >= 0.0f && View$OnLayoutChangeListenerC4967k.this.f28112f) || (View$OnLayoutChangeListenerC4967k.this.f28100U == 1 && f <= -0.0f && View$OnLayoutChangeListenerC4967k.this.f28112f))) {
                        parent.requestDisallowInterceptTouchEvent(false);
                    } else if ((View$OnLayoutChangeListenerC4967k.this.f28101V == 2 && View$OnLayoutChangeListenerC4967k.this.f28111e) || ((View$OnLayoutChangeListenerC4967k.this.f28106a && f2 > 0.0f && View$OnLayoutChangeListenerC4967k.this.f28111e) || (View$OnLayoutChangeListenerC4967k.this.f28108b && f2 < 0.0f && View$OnLayoutChangeListenerC4967k.this.f28111e))) {
                        parent.requestDisallowInterceptTouchEvent(false);
                    } else if (!View$OnLayoutChangeListenerC4967k.this.f28104Y) {
                    } else {
                        if ((View$OnLayoutChangeListenerC4967k.this.f28101V == 0 && f2 > 0.0f && View$OnLayoutChangeListenerC4967k.this.f28111e) || (View$OnLayoutChangeListenerC4967k.this.f28101V == 1 && f2 < 0.0f && View$OnLayoutChangeListenerC4967k.this.f28111e)) {
                            parent.requestDisallowInterceptTouchEvent(false);
                        }
                    }
                }
            }
        }

        @Override // com.lxj.xpopup.photoview.AbstractC4959c
        /* renamed from: a */
        public void mo12846a(float f, float f2, float f3, float f4) {
            View$OnLayoutChangeListenerC4967k kVar = View$OnLayoutChangeListenerC4967k.this;
            kVar.f28099T = new RunnableC4973b(kVar.f28082C.getContext());
            RunnableC4973b bVar = View$OnLayoutChangeListenerC4967k.this.f28099T;
            View$OnLayoutChangeListenerC4967k kVar2 = View$OnLayoutChangeListenerC4967k.this;
            int a = kVar2.m12910a(kVar2.f28082C);
            View$OnLayoutChangeListenerC4967k kVar3 = View$OnLayoutChangeListenerC4967k.this;
            bVar.m12843a(a, kVar3.m12895b(kVar3.f28082C), (int) f3, (int) f4);
            View$OnLayoutChangeListenerC4967k.this.f28082C.post(View$OnLayoutChangeListenerC4967k.this.f28099T);
        }

        @Override // com.lxj.xpopup.photoview.AbstractC4959c
        /* renamed from: a */
        public void mo12847a(float f, float f2, float f3) {
            if (View$OnLayoutChangeListenerC4967k.this.m12879f() < View$OnLayoutChangeListenerC4967k.this.f28119z || f < 1.0f) {
                if (View$OnLayoutChangeListenerC4967k.this.f28096Q != null) {
                    View$OnLayoutChangeListenerC4967k.this.f28096Q.m12928a(f, f2, f3);
                }
                View$OnLayoutChangeListenerC4967k.this.f28087H.postScale(f, f, f2, f3);
                View$OnLayoutChangeListenerC4967k.this.m12859o();
            }
        }
    };

    public View$OnLayoutChangeListenerC4967k(ImageView imageView) {
        this.f28082C = imageView;
        imageView.setOnTouchListener(this);
        imageView.addOnLayoutChangeListener(this);
        if (!imageView.isInEditMode()) {
            this.f28102W = 0.0f;
            this.f28084E = new C4957b(imageView.getContext(), this.f28107aa);
            this.f28083D = new GestureDetector(imageView.getContext(), new GestureDetector.SimpleOnGestureListener() { // from class: com.lxj.xpopup.photoview.k.2
                @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
                public void onLongPress(MotionEvent motionEvent) {
                    if (View$OnLayoutChangeListenerC4967k.this.f28095P != null) {
                        View$OnLayoutChangeListenerC4967k.this.f28095P.onLongClick(View$OnLayoutChangeListenerC4967k.this.f28082C);
                    }
                }

                @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
                public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
                    if (View$OnLayoutChangeListenerC4967k.this.f28097R == null || View$OnLayoutChangeListenerC4967k.this.m12879f() > View$OnLayoutChangeListenerC4967k.f28069k || motionEvent.getPointerCount() > View$OnLayoutChangeListenerC4967k.f28079u || motionEvent2.getPointerCount() > View$OnLayoutChangeListenerC4967k.f28079u) {
                        return false;
                    }
                    return View$OnLayoutChangeListenerC4967k.this.f28097R.m12927a(motionEvent, motionEvent2, f, f2);
                }
            });
            this.f28083D.setOnDoubleTapListener(new GestureDetector.OnDoubleTapListener() { // from class: com.lxj.xpopup.photoview.k.3
                @Override // android.view.GestureDetector.OnDoubleTapListener
                public boolean onDoubleTapEvent(MotionEvent motionEvent) {
                    return true;
                }

                @Override // android.view.GestureDetector.OnDoubleTapListener
                public boolean onSingleTapConfirmed(MotionEvent motionEvent) {
                    if (View$OnLayoutChangeListenerC4967k.this.f28094O != null) {
                        View$OnLayoutChangeListenerC4967k.this.f28094O.onClick(View$OnLayoutChangeListenerC4967k.this.f28082C);
                    }
                    RectF b = View$OnLayoutChangeListenerC4967k.this.m12898b();
                    float x = motionEvent.getX();
                    float y = motionEvent.getY();
                    if (View$OnLayoutChangeListenerC4967k.this.f28093N != null) {
                        View$OnLayoutChangeListenerC4967k.this.f28093N.m12925a(View$OnLayoutChangeListenerC4967k.this.f28082C, x, y);
                    }
                    if (b == null) {
                        return false;
                    }
                    if (b.contains(x, y)) {
                        float width = (x - b.left) / b.width();
                        float height = (y - b.top) / b.height();
                        if (View$OnLayoutChangeListenerC4967k.this.f28091L == null) {
                            return true;
                        }
                        View$OnLayoutChangeListenerC4967k.this.f28091L.m12929a(View$OnLayoutChangeListenerC4967k.this.f28082C, width, height);
                        return true;
                    } else if (View$OnLayoutChangeListenerC4967k.this.f28092M == null) {
                        return false;
                    } else {
                        View$OnLayoutChangeListenerC4967k.this.f28092M.m12930a(View$OnLayoutChangeListenerC4967k.this.f28082C);
                        return false;
                    }
                }

                @Override // android.view.GestureDetector.OnDoubleTapListener
                public boolean onDoubleTap(MotionEvent motionEvent) {
                    try {
                        float f = View$OnLayoutChangeListenerC4967k.this.m12879f();
                        float x = motionEvent.getX();
                        float y = motionEvent.getY();
                        if (f < View$OnLayoutChangeListenerC4967k.this.m12887d()) {
                            View$OnLayoutChangeListenerC4967k.this.m12921a(View$OnLayoutChangeListenerC4967k.this.m12887d(), x, y, true);
                        } else if (f < View$OnLayoutChangeListenerC4967k.this.m12887d() || f >= View$OnLayoutChangeListenerC4967k.this.m12883e()) {
                            View$OnLayoutChangeListenerC4967k.this.m12921a(View$OnLayoutChangeListenerC4967k.this.m12891c(), x, y, true);
                        } else {
                            View$OnLayoutChangeListenerC4967k.this.m12921a(View$OnLayoutChangeListenerC4967k.this.m12883e(), x, y, true);
                        }
                    } catch (ArrayIndexOutOfBoundsException unused) {
                    }
                    return true;
                }
            });
        }
    }

    /* renamed from: a */
    public void m12915a(GestureDetector.OnDoubleTapListener onDoubleTapListener) {
        this.f28083D.setOnDoubleTapListener(onDoubleTapListener);
    }

    /* renamed from: a */
    public void m12906a(AbstractC4963g gVar) {
        this.f28096Q = gVar;
    }

    /* renamed from: a */
    public void m12905a(AbstractC4964h hVar) {
        this.f28097R = hVar;
    }

    @Deprecated
    /* renamed from: a */
    public boolean m12924a() {
        return this.f28103X;
    }

    /* renamed from: b */
    public RectF m12898b() {
        m12857p();
        return m12881e(m12863m());
    }

    /* renamed from: a */
    public boolean m12918a(Matrix matrix) {
        if (matrix == null) {
            throw new IllegalArgumentException("Matrix cannot be null");
        } else if (this.f28082C.getDrawable() == null) {
            return false;
        } else {
            this.f28087H.set(matrix);
            m12859o();
            return true;
        }
    }

    /* renamed from: a */
    public void m12923a(float f) {
        this.f28102W = f % 360.0f;
        m12871i();
        m12890c(this.f28102W);
        m12859o();
    }

    /* renamed from: b */
    public void m12897b(float f) {
        this.f28087H.setRotate(f % 360.0f);
        m12859o();
    }

    /* renamed from: c */
    public void m12890c(float f) {
        this.f28087H.postRotate(f % 360.0f);
        m12859o();
    }

    /* renamed from: c */
    public float m12891c() {
        return this.f28117x;
    }

    /* renamed from: d */
    public float m12887d() {
        return this.f28118y;
    }

    /* renamed from: e */
    public float m12883e() {
        return this.f28119z;
    }

    /* renamed from: f */
    public float m12879f() {
        return (float) Math.sqrt(((float) Math.pow(m12917a(this.f28087H, 0), 2.0d)) + ((float) Math.pow(m12917a(this.f28087H, 3), 2.0d)));
    }

    /* renamed from: g */
    public ImageView.ScaleType m12876g() {
        return this.f28105Z;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        if (i != i5 || i2 != i6 || i3 != i7 || i4 != i8) {
            m12916a(this.f28082C.getDrawable());
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        boolean z;
        boolean z2 = false;
        if (!this.f28103X || !C4974l.m12839a((ImageView) view)) {
            return false;
        }
        switch (motionEvent.getAction()) {
            case 0:
                this.f28113g = motionEvent.getX();
                this.f28114h = motionEvent.getY();
                ViewParent parent = view.getParent();
                m12855q();
                if (parent != null) {
                    parent.requestDisallowInterceptTouchEvent(true);
                }
                z = false;
                break;
            case 1:
            case 3:
                this.f28106a = false;
                if (m12879f() >= this.f28117x) {
                    if (m12879f() > this.f28119z) {
                        RectF b = m12898b();
                        if (b == null) {
                            z = false;
                            break;
                        } else {
                            view.post(new RunnableC4972a(m12879f(), this.f28119z, b.centerX(), b.centerY()));
                            z = true;
                            break;
                        }
                    }
                    z = false;
                    break;
                } else {
                    RectF b2 = m12898b();
                    if (b2 == null) {
                        z = false;
                        break;
                    } else {
                        view.post(new RunnableC4972a(m12879f(), this.f28117x, b2.centerX(), b2.centerY()));
                        z = true;
                        break;
                    }
                }
            case 2:
                float abs = Math.abs(motionEvent.getX() - this.f28113g);
                float abs2 = Math.abs(motionEvent.getY() - this.f28114h);
                if (this.f28104Y) {
                    this.f28111e = abs2 > abs;
                    this.f28112f = abs > abs2 * 2.0f;
                } else {
                    this.f28111e = ((double) m12879f()) != 1.0d && abs2 > abs;
                    this.f28112f = ((double) m12879f()) != 1.0d && abs > abs2 * 2.0f;
                }
                z = false;
                break;
            default:
                z = false;
                break;
        }
        C4957b bVar = this.f28084E;
        if (bVar != null) {
            boolean a = bVar.m12938a();
            boolean b3 = this.f28084E.m12935b();
            z = this.f28084E.m12937a(motionEvent);
            boolean z3 = !a && !this.f28084E.m12938a();
            boolean z4 = !b3 && !this.f28084E.m12935b();
            if (z3 && z4) {
                z2 = true;
            }
            this.f28081B = z2;
        }
        GestureDetector gestureDetector = this.f28083D;
        if (gestureDetector == null || !gestureDetector.onTouchEvent(motionEvent)) {
            return z;
        }
        return true;
    }

    /* renamed from: a */
    public void m12899a(boolean z) {
        this.f28080A = z;
    }

    /* renamed from: d */
    public void m12886d(float f) {
        C4974l.m12842a(f, this.f28118y, this.f28119z);
        this.f28117x = f;
    }

    /* renamed from: e */
    public void m12882e(float f) {
        C4974l.m12842a(this.f28117x, f, this.f28119z);
        this.f28118y = f;
    }

    /* renamed from: f */
    public void m12878f(float f) {
        C4974l.m12842a(this.f28117x, this.f28118y, f);
        this.f28119z = f;
    }

    /* renamed from: a */
    public void m12922a(float f, float f2, float f3) {
        C4974l.m12842a(f, f2, f3);
        this.f28117x = f;
        this.f28118y = f2;
        this.f28119z = f3;
    }

    /* renamed from: a */
    public void m12913a(View.OnLongClickListener onLongClickListener) {
        this.f28095P = onLongClickListener;
    }

    /* renamed from: a */
    public void m12914a(View.OnClickListener onClickListener) {
        this.f28094O = onClickListener;
    }

    /* renamed from: a */
    public void m12909a(AbstractC4960d dVar) {
        this.f28090K = dVar;
    }

    /* renamed from: a */
    public void m12907a(AbstractC4962f fVar) {
        this.f28091L = fVar;
    }

    /* renamed from: a */
    public void m12908a(AbstractC4961e eVar) {
        this.f28092M = eVar;
    }

    /* renamed from: a */
    public void m12903a(AbstractC4966j jVar) {
        this.f28093N = jVar;
    }

    /* renamed from: a */
    public void m12904a(AbstractC4965i iVar) {
        this.f28098S = iVar;
    }

    /* renamed from: g */
    public void m12875g(float f) {
        m12920a(f, false);
    }

    /* renamed from: a */
    public void m12920a(float f, boolean z) {
        m12921a(f, this.f28082C.getRight() / 2, this.f28082C.getBottom() / 2, z);
    }

    /* renamed from: a */
    public void m12921a(float f, float f2, float f3, boolean z) {
        if (z) {
            this.f28082C.post(new RunnableC4972a(m12879f(), f, f2, f3));
            return;
        }
        this.f28087H.setScale(f, f, f2, f3);
        m12859o();
    }

    /* renamed from: a */
    public void m12912a(Interpolator interpolator) {
        this.f28115v = interpolator;
    }

    /* renamed from: a */
    public void m12911a(ImageView.ScaleType scaleType) {
        if (C4974l.m12840a(scaleType) && scaleType != this.f28105Z) {
            this.f28105Z = scaleType;
            m12871i();
        }
    }

    /* renamed from: h */
    public boolean m12873h() {
        return this.f28103X;
    }

    /* renamed from: b */
    public void m12892b(boolean z) {
        this.f28103X = z;
        m12871i();
    }

    /* renamed from: i */
    public void m12871i() {
        if (this.f28103X) {
            m12916a(this.f28082C.getDrawable());
        } else {
            m12861n();
        }
    }

    /* renamed from: b */
    public void m12896b(Matrix matrix) {
        matrix.set(m12863m());
    }

    /* renamed from: c */
    public void m12889c(Matrix matrix) {
        matrix.set(this.f28087H);
    }

    /* renamed from: m */
    private Matrix m12863m() {
        this.f28086G.set(this.f28085F);
        this.f28086G.postConcat(this.f28087H);
        return this.f28086G;
    }

    /* renamed from: j */
    public Matrix m12869j() {
        return this.f28086G;
    }

    /* renamed from: a */
    public void m12919a(int i) {
        this.f28116w = i;
    }

    /* renamed from: a */
    public float m12917a(Matrix matrix, int i) {
        matrix.getValues(this.f28089J);
        return this.f28089J[i];
    }

    /* renamed from: n */
    private void m12861n() {
        this.f28087H.reset();
        m12890c(this.f28102W);
        m12885d(m12863m());
        m12857p();
    }

    /* renamed from: d */
    private void m12885d(Matrix matrix) {
        RectF e;
        this.f28082C.setImageMatrix(matrix);
        if (this.f28090K != null && (e = m12881e(matrix)) != null) {
            this.f28090K.m12931a(e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: o */
    public void m12859o() {
        if (m12857p()) {
            m12885d(m12863m());
        }
    }

    /* renamed from: e */
    private RectF m12881e(Matrix matrix) {
        Drawable drawable = this.f28082C.getDrawable();
        if (drawable == null) {
            return null;
        }
        this.f28088I.set(0.0f, 0.0f, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
        matrix.mapRect(this.f28088I);
        return this.f28088I;
    }

    /* renamed from: a */
    private void m12916a(Drawable drawable) {
        if (drawable != null) {
            float a = m12910a(this.f28082C);
            float b = m12895b(this.f28082C);
            int intrinsicWidth = drawable.getIntrinsicWidth();
            int intrinsicHeight = drawable.getIntrinsicHeight();
            this.f28085F.reset();
            float f = intrinsicWidth;
            float f2 = a / f;
            float f3 = intrinsicHeight;
            float f4 = b / f3;
            if (this.f28105Z != ImageView.ScaleType.CENTER) {
                if (this.f28105Z != ImageView.ScaleType.CENTER_CROP) {
                    if (this.f28105Z != ImageView.ScaleType.CENTER_INSIDE) {
                        RectF rectF = new RectF(0.0f, 0.0f, f, f3);
                        RectF rectF2 = new RectF(0.0f, 0.0f, a, b);
                        if (((int) this.f28102W) % 180 != 0) {
                            rectF = new RectF(0.0f, 0.0f, f3, f);
                        }
                        switch (C49714.f28123a[this.f28105Z.ordinal()]) {
                            case 1:
                                if (f3 > b && (f3 * 1.0f) / f > (b * 1.0f) / a) {
                                    this.f28104Y = true;
                                    this.f28085F.setRectToRect(rectF, new RectF(0.0f, 0.0f, a, f3 * f2), Matrix.ScaleToFit.START);
                                    break;
                                } else {
                                    this.f28085F.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.CENTER);
                                    break;
                                }
                            case 2:
                                this.f28085F.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.START);
                                break;
                            case 3:
                                this.f28085F.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.END);
                                break;
                            case 4:
                                this.f28085F.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.FILL);
                                break;
                        }
                    } else {
                        float min = Math.min(1.0f, Math.min(f2, f4));
                        this.f28085F.postScale(min, min);
                        this.f28085F.postTranslate((a - (f * min)) / 2.0f, (b - (f3 * min)) / 2.0f);
                    }
                } else {
                    float max = Math.max(f2, f4);
                    this.f28085F.postScale(max, max);
                    this.f28085F.postTranslate((a - (f * max)) / 2.0f, (b - (f3 * max)) / 2.0f);
                }
            } else {
                this.f28085F.postTranslate((a - f) / 2.0f, (b - f3) / 2.0f);
            }
            m12861n();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: PhotoViewAttacher.java */
    /* renamed from: com.lxj.xpopup.photoview.k$4 */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class C49714 {

        /* renamed from: a */
        static final /* synthetic */ int[] f28123a = new int[ImageView.ScaleType.values().length];

        static {
            try {
                f28123a[ImageView.ScaleType.FIT_CENTER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f28123a[ImageView.ScaleType.FIT_START.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f28123a[ImageView.ScaleType.FIT_END.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f28123a[ImageView.ScaleType.FIT_XY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* renamed from: p */
    private boolean m12857p() {
        float f;
        RectF e = m12881e(m12863m());
        if (e == null) {
            return false;
        }
        float height = e.height();
        float width = e.width();
        float b = m12895b(this.f28082C);
        float f2 = 0.0f;
        if (height <= b && e.top >= 0.0f) {
            switch (C49714.f28123a[this.f28105Z.ordinal()]) {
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
            this.f28101V = 2;
        } else if (e.top >= 0.0f) {
            this.f28101V = 0;
            f = -e.top;
        } else if (e.bottom <= b) {
            this.f28101V = 1;
            f = b - e.bottom;
        } else {
            this.f28101V = -1;
            f = 0.0f;
        }
        float a = m12910a(this.f28082C);
        if (width <= a && e.left >= 0.0f) {
            switch (C49714.f28123a[this.f28105Z.ordinal()]) {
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
            this.f28100U = 2;
        } else if (e.left >= 0.0f) {
            this.f28100U = 0;
            f2 = -e.left;
        } else if (e.right <= a) {
            f2 = a - e.right;
            this.f28100U = 1;
        } else {
            this.f28100U = -1;
        }
        this.f28087H.postTranslate(f2, f);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public int m12910a(ImageView imageView) {
        return (imageView.getWidth() - imageView.getPaddingLeft()) - imageView.getPaddingRight();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public int m12895b(ImageView imageView) {
        return (imageView.getHeight() - imageView.getPaddingTop()) - imageView.getPaddingBottom();
    }

    /* renamed from: q */
    private void m12855q() {
        RunnableC4973b bVar = this.f28099T;
        if (bVar != null) {
            bVar.m12844a();
            this.f28099T = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: PhotoViewAttacher.java */
    /* renamed from: com.lxj.xpopup.photoview.k$a */
    /* loaded from: classes2.dex */
    public class RunnableC4972a implements Runnable {

        /* renamed from: b */
        private final float f28125b;

        /* renamed from: c */
        private final float f28126c;

        /* renamed from: d */
        private final long f28127d = System.currentTimeMillis();

        /* renamed from: e */
        private final float f28128e;

        /* renamed from: f */
        private final float f28129f;

        public RunnableC4972a(float f, float f2, float f3, float f4) {
            this.f28125b = f3;
            this.f28126c = f4;
            this.f28128e = f;
            this.f28129f = f2;
        }

        @Override // java.lang.Runnable
        public void run() {
            float a = m12845a();
            float f = this.f28128e;
            View$OnLayoutChangeListenerC4967k.this.f28107aa.mo12847a((f + ((this.f28129f - f) * a)) / View$OnLayoutChangeListenerC4967k.this.m12879f(), this.f28125b, this.f28126c);
            if (a < 1.0f) {
                C4956a.m12940a(View$OnLayoutChangeListenerC4967k.this.f28082C, this);
            }
        }

        /* renamed from: a */
        private float m12845a() {
            return View$OnLayoutChangeListenerC4967k.this.f28115v.getInterpolation(Math.min(1.0f, (((float) (System.currentTimeMillis() - this.f28127d)) * 1.0f) / View$OnLayoutChangeListenerC4967k.this.f28116w));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: PhotoViewAttacher.java */
    /* renamed from: com.lxj.xpopup.photoview.k$b */
    /* loaded from: classes2.dex */
    public class RunnableC4973b implements Runnable {

        /* renamed from: b */
        private final OverScroller f28131b;

        /* renamed from: c */
        private int f28132c;

        /* renamed from: d */
        private int f28133d;

        public RunnableC4973b(Context context) {
            this.f28131b = new OverScroller(context);
        }

        /* renamed from: a */
        public void m12844a() {
            this.f28131b.forceFinished(true);
        }

        /* renamed from: a */
        public void m12843a(int i, int i2, int i3, int i4) {
            int i5;
            int i6;
            int i7;
            int i8;
            RectF b = View$OnLayoutChangeListenerC4967k.this.m12898b();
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
                this.f28132c = round;
                this.f28133d = round2;
                if (round != i5 || round2 != i7) {
                    this.f28131b.fling(round, round2, i3, i4, i6, i5, i8, i7, 0, 0);
                }
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            if (!this.f28131b.isFinished() && this.f28131b.computeScrollOffset()) {
                int currX = this.f28131b.getCurrX();
                int currY = this.f28131b.getCurrY();
                View$OnLayoutChangeListenerC4967k.this.f28087H.postTranslate(this.f28132c - currX, this.f28133d - currY);
                View$OnLayoutChangeListenerC4967k.this.m12859o();
                this.f28132c = currX;
                this.f28133d = currY;
                C4956a.m12940a(View$OnLayoutChangeListenerC4967k.this.f28082C, this);
            }
        }
    }
}
