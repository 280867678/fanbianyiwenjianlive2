package android.support.design.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.res.ColorStateList;
import android.graphics.Matrix;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.support.design.C0101a;
import android.support.design.p015a.AnimationUtils;
import android.support.design.p015a.AnimatorSetCompat;
import android.support.design.p015a.ImageMatrixProperty;
import android.support.design.p015a.MatrixEvaluator;
import android.support.design.p015a.MotionSpec;
import android.support.design.p021f.RippleUtils;
import android.support.p025v4.graphics.drawable.DrawableCompat;
import android.support.p025v4.view.ViewCompat;
import android.view.View;
import android.view.ViewTreeObserver;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: android.support.design.widget.e */
/* loaded from: classes.dex */
class FloatingActionButtonImpl {

    /* renamed from: a */
    static final TimeInterpolator f1407a = AnimationUtils.f824c;

    /* renamed from: p */
    static final int[] f1408p = {16842919, 16842910};

    /* renamed from: q */
    static final int[] f1409q = {16843623, 16842908, 16842910};

    /* renamed from: r */
    static final int[] f1410r = {16842908, 16842910};

    /* renamed from: s */
    static final int[] f1411s = {16843623, 16842910};

    /* renamed from: t */
    static final int[] f1412t = {16842910};

    /* renamed from: u */
    static final int[] f1413u = new int[0];

    /* renamed from: A */
    private float f1414A;

    /* renamed from: B */
    private ArrayList<Animator.AnimatorListener> f1415B;

    /* renamed from: C */
    private ArrayList<Animator.AnimatorListener> f1416C;

    /* renamed from: H */
    private ViewTreeObserver.OnPreDrawListener f1421H;

    /* renamed from: c */
    Animator f1423c;

    /* renamed from: d */
    MotionSpec f1424d;

    /* renamed from: e */
    MotionSpec f1425e;

    /* renamed from: f */
    ShadowDrawableWrapper f1426f;

    /* renamed from: g */
    Drawable f1427g;

    /* renamed from: h */
    Drawable f1428h;

    /* renamed from: i */
    CircularBorderDrawable f1429i;

    /* renamed from: j */
    Drawable f1430j;

    /* renamed from: k */
    float f1431k;

    /* renamed from: l */
    float f1432l;

    /* renamed from: m */
    float f1433m;

    /* renamed from: n */
    int f1434n;

    /* renamed from: v */
    final VisibilityAwareImageButton f1436v;

    /* renamed from: w */
    final ShadowViewDelegate f1437w;

    /* renamed from: x */
    private MotionSpec f1438x;

    /* renamed from: y */
    private MotionSpec f1439y;

    /* renamed from: b */
    int f1422b = 0;

    /* renamed from: o */
    float f1435o = 1.0f;

    /* renamed from: D */
    private final Rect f1417D = new Rect();

    /* renamed from: E */
    private final RectF f1418E = new RectF();

    /* renamed from: F */
    private final RectF f1419F = new RectF();

    /* renamed from: G */
    private final Matrix f1420G = new Matrix();

    /* renamed from: z */
    private final StateListAnimator f1440z = new StateListAnimator();

    /* compiled from: FloatingActionButtonImpl.java */
    /* renamed from: android.support.design.widget.e$d */
    /* loaded from: classes.dex */
    interface AbstractC0213d {
        /* renamed from: a */
        void mo25018a();

        /* renamed from: b */
        void mo25017b();
    }

    /* renamed from: b */
    void mo25009b(Rect rect) {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: i */
    public void mo25007i() {
    }

    /* renamed from: m */
    boolean mo25006m() {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public FloatingActionButtonImpl(VisibilityAwareImageButton rVar, ShadowViewDelegate kVar) {
        this.f1436v = rVar;
        this.f1437w = kVar;
        this.f1440z.m24946a(f1408p, m25044a((AbstractC0215f) new C0212c()));
        this.f1440z.m24946a(f1409q, m25044a((AbstractC0215f) new C0211b()));
        this.f1440z.m24946a(f1410r, m25044a((AbstractC0215f) new C0211b()));
        this.f1440z.m24946a(f1411s, m25044a((AbstractC0215f) new C0211b()));
        this.f1440z.m24946a(f1412t, m25044a((AbstractC0215f) new C0214e()));
        this.f1440z.m24946a(f1413u, m25044a((AbstractC0215f) new C0210a()));
        this.f1414A = this.f1436v.getRotation();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m25049a(ColorStateList colorStateList) {
        Drawable drawable = this.f1427g;
        if (drawable != null) {
            DrawableCompat.m24199a(drawable, colorStateList);
        }
        CircularBorderDrawable bVar = this.f1429i;
        if (bVar != null) {
            bVar.m25095a(colorStateList);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m25048a(PorterDuff.Mode mode) {
        Drawable drawable = this.f1427g;
        if (drawable != null) {
            DrawableCompat.m24196a(drawable, mode);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void mo25010b(ColorStateList colorStateList) {
        Drawable drawable = this.f1428h;
        if (drawable != null) {
            DrawableCompat.m24199a(drawable, RippleUtils.m25511a(colorStateList));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final void m25052a(float f) {
        if (this.f1431k != f) {
            this.f1431k = f;
            mo25013a(this.f1431k, this.f1432l, this.f1433m);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public float mo25015a() {
        return this.f1431k;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public float m25043b() {
        return this.f1432l;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public float m25038c() {
        return this.f1433m;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public final void m25042b(float f) {
        if (this.f1432l != f) {
            this.f1432l = f;
            mo25013a(this.f1431k, this.f1432l, this.f1433m);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public final void m25037c(float f) {
        if (this.f1433m != f) {
            this.f1433m = f;
            mo25013a(this.f1431k, this.f1432l, this.f1433m);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public final void m25035d() {
        m25034d(this.f1435o);
    }

    /* renamed from: d */
    final void m25034d(float f) {
        this.f1435o = f;
        Matrix matrix = this.f1420G;
        m25051a(f, matrix);
        this.f1436v.setImageMatrix(matrix);
    }

    /* renamed from: a */
    private void m25051a(float f, Matrix matrix) {
        matrix.reset();
        Drawable drawable = this.f1436v.getDrawable();
        if (drawable != null && this.f1434n != 0) {
            RectF rectF = this.f1418E;
            RectF rectF2 = this.f1419F;
            rectF.set(0.0f, 0.0f, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
            int i = this.f1434n;
            rectF2.set(0.0f, 0.0f, i, i);
            matrix.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.CENTER);
            int i2 = this.f1434n;
            matrix.postScale(f, f, i2 / 2.0f, i2 / 2.0f);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public final MotionSpec m25032e() {
        return this.f1424d;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final void m25047a(MotionSpec hVar) {
        this.f1424d = hVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: f */
    public final MotionSpec m25031f() {
        return this.f1425e;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public final void m25040b(MotionSpec hVar) {
        this.f1425e = hVar;
    }

    /* renamed from: a */
    void mo25013a(float f, float f2, float f3) {
        ShadowDrawableWrapper jVar = this.f1426f;
        if (jVar != null) {
            jVar.m24977a(f, this.f1433m + f);
            m25029j();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void mo25011a(int[] iArr) {
        this.f1440z.m24947a(iArr);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: g */
    public void mo25008g() {
        this.f1440z.m24949a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m25050a(Animator.AnimatorListener animatorListener) {
        if (this.f1415B == null) {
            this.f1415B = new ArrayList<>();
        }
        this.f1415B.add(animatorListener);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void m25041b(Animator.AnimatorListener animatorListener) {
        ArrayList<Animator.AnimatorListener> arrayList = this.f1415B;
        if (arrayList != null) {
            arrayList.remove(animatorListener);
        }
    }

    /* renamed from: c */
    public void m25036c(Animator.AnimatorListener animatorListener) {
        if (this.f1416C == null) {
            this.f1416C = new ArrayList<>();
        }
        this.f1416C.add(animatorListener);
    }

    /* renamed from: d */
    public void m25033d(Animator.AnimatorListener animatorListener) {
        ArrayList<Animator.AnimatorListener> arrayList = this.f1416C;
        if (arrayList != null) {
            arrayList.remove(animatorListener);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m25045a(final AbstractC0213d dVar, final boolean z) {
        if (!m25024p()) {
            Animator animator = this.f1423c;
            if (animator != null) {
                animator.cancel();
            }
            if (m25020t()) {
                MotionSpec hVar = this.f1425e;
                if (hVar == null) {
                    hVar = m25022r();
                }
                AnimatorSet a = m25046a(hVar, 0.0f, 0.0f, 0.0f);
                a.addListener(new AnimatorListenerAdapter() { // from class: android.support.design.widget.e.1

                    /* renamed from: d */
                    private boolean f1444d;

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public void onAnimationStart(Animator animator2) {
                        FloatingActionButtonImpl.this.f1436v.m24931a(0, z);
                        FloatingActionButtonImpl eVar = FloatingActionButtonImpl.this;
                        eVar.f1422b = 1;
                        eVar.f1423c = animator2;
                        this.f1444d = false;
                    }

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public void onAnimationCancel(Animator animator2) {
                        this.f1444d = true;
                    }

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public void onAnimationEnd(Animator animator2) {
                        FloatingActionButtonImpl eVar = FloatingActionButtonImpl.this;
                        eVar.f1422b = 0;
                        eVar.f1423c = null;
                        if (!this.f1444d) {
                            eVar.f1436v.m24931a(z ? 8 : 4, z);
                            AbstractC0213d dVar2 = dVar;
                            if (dVar2 != null) {
                                dVar2.mo25017b();
                            }
                        }
                    }
                });
                ArrayList<Animator.AnimatorListener> arrayList = this.f1416C;
                if (arrayList != null) {
                    Iterator<Animator.AnimatorListener> it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        a.addListener(it2.next());
                    }
                }
                a.start();
                return;
            }
            this.f1436v.m24931a(z ? 8 : 4, z);
            if (dVar != null) {
                dVar.mo25017b();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void m25039b(final AbstractC0213d dVar, final boolean z) {
        if (!m25025o()) {
            Animator animator = this.f1423c;
            if (animator != null) {
                animator.cancel();
            }
            if (m25020t()) {
                if (this.f1436v.getVisibility() != 0) {
                    this.f1436v.setAlpha(0.0f);
                    this.f1436v.setScaleY(0.0f);
                    this.f1436v.setScaleX(0.0f);
                    m25034d(0.0f);
                }
                MotionSpec hVar = this.f1424d;
                if (hVar == null) {
                    hVar = m25023q();
                }
                AnimatorSet a = m25046a(hVar, 1.0f, 1.0f, 1.0f);
                a.addListener(new AnimatorListenerAdapter() { // from class: android.support.design.widget.e.2
                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public void onAnimationStart(Animator animator2) {
                        FloatingActionButtonImpl.this.f1436v.m24931a(0, z);
                        FloatingActionButtonImpl eVar = FloatingActionButtonImpl.this;
                        eVar.f1422b = 2;
                        eVar.f1423c = animator2;
                    }

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public void onAnimationEnd(Animator animator2) {
                        FloatingActionButtonImpl eVar = FloatingActionButtonImpl.this;
                        eVar.f1422b = 0;
                        eVar.f1423c = null;
                        AbstractC0213d dVar2 = dVar;
                        if (dVar2 != null) {
                            dVar2.mo25018a();
                        }
                    }
                });
                ArrayList<Animator.AnimatorListener> arrayList = this.f1415B;
                if (arrayList != null) {
                    Iterator<Animator.AnimatorListener> it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        a.addListener(it2.next());
                    }
                }
                a.start();
                return;
            }
            this.f1436v.m24931a(0, z);
            this.f1436v.setAlpha(1.0f);
            this.f1436v.setScaleY(1.0f);
            this.f1436v.setScaleX(1.0f);
            m25034d(1.0f);
            if (dVar != null) {
                dVar.mo25018a();
            }
        }
    }

    /* renamed from: q */
    private MotionSpec m25023q() {
        if (this.f1438x == null) {
            this.f1438x = MotionSpec.m25639a(this.f1436v.getContext(), C0101a.C0102a.design_fab_show_motion_spec);
        }
        return this.f1438x;
    }

    /* renamed from: r */
    private MotionSpec m25022r() {
        if (this.f1439y == null) {
            this.f1439y = MotionSpec.m25639a(this.f1436v.getContext(), C0101a.C0102a.design_fab_hide_motion_spec);
        }
        return this.f1439y;
    }

    /* renamed from: a */
    private AnimatorSet m25046a(MotionSpec hVar, float f, float f2, float f3) {
        ArrayList arrayList = new ArrayList();
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.f1436v, View.ALPHA, f);
        hVar.m25634b("opacity").m25632a((Animator) ofFloat);
        arrayList.add(ofFloat);
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this.f1436v, View.SCALE_X, f2);
        hVar.m25634b("scale").m25632a((Animator) ofFloat2);
        arrayList.add(ofFloat2);
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(this.f1436v, View.SCALE_Y, f2);
        hVar.m25634b("scale").m25632a((Animator) ofFloat3);
        arrayList.add(ofFloat3);
        m25051a(f3, this.f1420G);
        ObjectAnimator ofObject = ObjectAnimator.ofObject(this.f1436v, new ImageMatrixProperty(), new MatrixEvaluator(), new Matrix(this.f1420G));
        hVar.m25634b("iconScale").m25632a((Animator) ofObject);
        arrayList.add(ofObject);
        AnimatorSet animatorSet = new AnimatorSet();
        AnimatorSetCompat.m25650a(animatorSet, arrayList);
        return animatorSet;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: h */
    public final Drawable m25030h() {
        return this.f1430j;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: j */
    public final void m25029j() {
        Rect rect = this.f1417D;
        mo25012a(rect);
        mo25009b(rect);
        this.f1437w.mo24968a(rect.left, rect.top, rect.right, rect.bottom);
    }

    /* renamed from: a */
    void mo25012a(Rect rect) {
        this.f1426f.getPadding(rect);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: k */
    public void m25028k() {
        if (mo25006m()) {
            m25021s();
            this.f1436v.getViewTreeObserver().addOnPreDrawListener(this.f1421H);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: l */
    public void m25027l() {
        if (this.f1421H != null) {
            this.f1436v.getViewTreeObserver().removeOnPreDrawListener(this.f1421H);
            this.f1421H = null;
        }
    }

    /* renamed from: n */
    void m25026n() {
        float rotation = this.f1436v.getRotation();
        if (this.f1414A != rotation) {
            this.f1414A = rotation;
            m25019u();
        }
    }

    /* renamed from: s */
    private void m25021s() {
        if (this.f1421H == null) {
            this.f1421H = new ViewTreeObserver.OnPreDrawListener() { // from class: android.support.design.widget.e.3
                @Override // android.view.ViewTreeObserver.OnPreDrawListener
                public boolean onPreDraw() {
                    FloatingActionButtonImpl.this.m25026n();
                    return true;
                }
            };
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: o */
    public boolean m25025o() {
        return this.f1436v.getVisibility() != 0 ? this.f1422b == 2 : this.f1422b != 1;
    }

    /* renamed from: p */
    boolean m25024p() {
        return this.f1436v.getVisibility() == 0 ? this.f1422b == 1 : this.f1422b != 2;
    }

    /* renamed from: a */
    private ValueAnimator m25044a(AbstractC0215f fVar) {
        ValueAnimator valueAnimator = new ValueAnimator();
        valueAnimator.setInterpolator(f1407a);
        valueAnimator.setDuration(100L);
        valueAnimator.addListener(fVar);
        valueAnimator.addUpdateListener(fVar);
        valueAnimator.setFloatValues(0.0f, 1.0f);
        return valueAnimator;
    }

    /* compiled from: FloatingActionButtonImpl.java */
    /* renamed from: android.support.design.widget.e$f */
    /* loaded from: classes.dex */
    private abstract class AbstractC0215f extends AnimatorListenerAdapter implements ValueAnimator.AnimatorUpdateListener {

        /* renamed from: a */
        private boolean f1453a;

        /* renamed from: c */
        private float f1455c;

        /* renamed from: d */
        private float f1456d;

        /* renamed from: a */
        protected abstract float mo25016a();

        private AbstractC0215f() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            if (!this.f1453a) {
                this.f1455c = FloatingActionButtonImpl.this.f1426f.m24979a();
                this.f1456d = mo25016a();
                this.f1453a = true;
            }
            ShadowDrawableWrapper jVar = FloatingActionButtonImpl.this.f1426f;
            float f = this.f1455c;
            jVar.m24978a(f + ((this.f1456d - f) * valueAnimator.getAnimatedFraction()));
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            FloatingActionButtonImpl.this.f1426f.m24978a(this.f1456d);
            this.f1453a = false;
        }
    }

    /* compiled from: FloatingActionButtonImpl.java */
    /* renamed from: android.support.design.widget.e$e */
    /* loaded from: classes.dex */
    private class C0214e extends AbstractC0215f {
        C0214e() {
            super();
        }

        @Override // android.support.design.widget.FloatingActionButtonImpl.AbstractC0215f
        /* renamed from: a */
        protected float mo25016a() {
            return FloatingActionButtonImpl.this.f1431k;
        }
    }

    /* compiled from: FloatingActionButtonImpl.java */
    /* renamed from: android.support.design.widget.e$b */
    /* loaded from: classes.dex */
    private class C0211b extends AbstractC0215f {
        C0211b() {
            super();
        }

        @Override // android.support.design.widget.FloatingActionButtonImpl.AbstractC0215f
        /* renamed from: a */
        protected float mo25016a() {
            return FloatingActionButtonImpl.this.f1431k + FloatingActionButtonImpl.this.f1432l;
        }
    }

    /* compiled from: FloatingActionButtonImpl.java */
    /* renamed from: android.support.design.widget.e$c */
    /* loaded from: classes.dex */
    private class C0212c extends AbstractC0215f {
        C0212c() {
            super();
        }

        @Override // android.support.design.widget.FloatingActionButtonImpl.AbstractC0215f
        /* renamed from: a */
        protected float mo25016a() {
            return FloatingActionButtonImpl.this.f1431k + FloatingActionButtonImpl.this.f1433m;
        }
    }

    /* compiled from: FloatingActionButtonImpl.java */
    /* renamed from: android.support.design.widget.e$a */
    /* loaded from: classes.dex */
    private class C0210a extends AbstractC0215f {
        @Override // android.support.design.widget.FloatingActionButtonImpl.AbstractC0215f
        /* renamed from: a */
        protected float mo25016a() {
            return 0.0f;
        }

        C0210a() {
            super();
        }
    }

    /* renamed from: t */
    private boolean m25020t() {
        return ViewCompat.m23651w(this.f1436v) && !this.f1436v.isInEditMode();
    }

    /* renamed from: u */
    private void m25019u() {
        if (Build.VERSION.SDK_INT == 19) {
            if (this.f1414A % 90.0f != 0.0f) {
                if (this.f1436v.getLayerType() != 1) {
                    this.f1436v.setLayerType(1, null);
                }
            } else if (this.f1436v.getLayerType() != 0) {
                this.f1436v.setLayerType(0, null);
            }
        }
        ShadowDrawableWrapper jVar = this.f1426f;
        if (jVar != null) {
            jVar.m24973b(-this.f1414A);
        }
        CircularBorderDrawable bVar = this.f1429i;
        if (bVar != null) {
            bVar.m25096a(-this.f1414A);
        }
    }
}
