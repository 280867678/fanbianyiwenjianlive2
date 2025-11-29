package com.google.android.material.floatingactionbutton;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Matrix;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Build;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.view.ViewCompat;
import com.google.android.material.C3846R;
import com.google.android.material.internal.CircularBorderDrawable;
import com.google.android.material.internal.StateListAnimator;
import com.google.android.material.internal.VisibilityAwareImageButton;
import com.google.android.material.p202a.AnimatorSetCompat;
import com.google.android.material.p202a.C3850a;
import com.google.android.material.p202a.ImageMatrixProperty;
import com.google.android.material.p202a.MatrixEvaluator;
import com.google.android.material.p202a.MotionSpec;
import com.google.android.material.p208g.RippleUtils;
import com.google.android.material.p209h.ShadowDrawableWrapper;
import com.google.android.material.p209h.ShadowViewDelegate;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: com.google.android.material.floatingactionbutton.a */
/* loaded from: classes.dex */
class FloatingActionButtonImpl {

    /* renamed from: C */
    private static final float f22205C = 0.0f;

    /* renamed from: D */
    private static final float f22206D = 0.0f;

    /* renamed from: E */
    private static final float f22207E = 0.0f;

    /* renamed from: F */
    private static final float f22208F = 1.0f;

    /* renamed from: G */
    private static final float f22209G = 1.0f;

    /* renamed from: H */
    private static final float f22210H = 1.0f;

    /* renamed from: b */
    static final long f22212b = 100;

    /* renamed from: c */
    static final long f22213c = 100;

    /* renamed from: d */
    static final int f22214d = 0;

    /* renamed from: e */
    static final int f22215e = 1;

    /* renamed from: f */
    static final int f22216f = 2;

    /* renamed from: A */
    final VisibilityAwareImageButton f22223A;

    /* renamed from: B */
    final ShadowViewDelegate f22224B;
    @Nullable

    /* renamed from: I */
    private MotionSpec f22225I;
    @Nullable

    /* renamed from: J */
    private MotionSpec f22226J;

    /* renamed from: L */
    private float f22228L;

    /* renamed from: M */
    private ArrayList<Animator.AnimatorListener> f22229M;

    /* renamed from: N */
    private ArrayList<Animator.AnimatorListener> f22230N;

    /* renamed from: S */
    private ViewTreeObserver.OnPreDrawListener f22235S;
    @Nullable

    /* renamed from: h */
    Animator f22237h;
    @Nullable

    /* renamed from: i */
    MotionSpec f22238i;
    @Nullable

    /* renamed from: j */
    MotionSpec f22239j;

    /* renamed from: k */
    ShadowDrawableWrapper f22240k;

    /* renamed from: l */
    Drawable f22241l;

    /* renamed from: m */
    Drawable f22242m;

    /* renamed from: n */
    CircularBorderDrawable f22243n;

    /* renamed from: o */
    Drawable f22244o;

    /* renamed from: p */
    float f22245p;

    /* renamed from: q */
    float f22246q;

    /* renamed from: r */
    float f22247r;

    /* renamed from: s */
    int f22248s;

    /* renamed from: a */
    static final TimeInterpolator f22211a = C3850a.f21679c;

    /* renamed from: u */
    static final int[] f22217u = {16842919, 16842910};

    /* renamed from: v */
    static final int[] f22218v = {16843623, 16842908, 16842910};

    /* renamed from: w */
    static final int[] f22219w = {16842908, 16842910};

    /* renamed from: x */
    static final int[] f22220x = {16843623, 16842910};

    /* renamed from: y */
    static final int[] f22221y = {16842910};

    /* renamed from: z */
    static final int[] f22222z = new int[0];

    /* renamed from: g */
    int f22236g = 0;

    /* renamed from: t */
    float f22249t = 1.0f;

    /* renamed from: O */
    private final Rect f22231O = new Rect();

    /* renamed from: P */
    private final RectF f22232P = new RectF();

    /* renamed from: Q */
    private final RectF f22233Q = new RectF();

    /* renamed from: R */
    private final Matrix f22234R = new Matrix();

    /* renamed from: K */
    private final StateListAnimator f22227K = new StateListAnimator();

    /* compiled from: FloatingActionButtonImpl.java */
    /* renamed from: com.google.android.material.floatingactionbutton.a$d */
    /* loaded from: classes.dex */
    interface AbstractC3917d {
        /* renamed from: a */
        void mo14880a();

        /* renamed from: b */
        void mo14879b();
    }

    /* renamed from: b */
    void mo14870b(Rect rect) {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: i */
    public void mo14868i() {
    }

    /* renamed from: m */
    boolean mo14867m() {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public FloatingActionButtonImpl(VisibilityAwareImageButton visibilityAwareImageButton, ShadowViewDelegate bVar) {
        this.f22223A = visibilityAwareImageButton;
        this.f22224B = bVar;
        this.f22227K.m14643a(f22217u, m14907a((AbstractC3919f) new C3916c()));
        this.f22227K.m14643a(f22218v, m14907a((AbstractC3919f) new C3915b()));
        this.f22227K.m14643a(f22219w, m14907a((AbstractC3919f) new C3915b()));
        this.f22227K.m14643a(f22220x, m14907a((AbstractC3919f) new C3915b()));
        this.f22227K.m14643a(f22221y, m14907a((AbstractC3919f) new C3918e()));
        this.f22227K.m14643a(f22222z, m14907a((AbstractC3919f) new C3914a()));
        this.f22228L = this.f22223A.getRotation();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void mo14874a(ColorStateList colorStateList, PorterDuff.Mode mode, ColorStateList colorStateList2, int i) {
        Drawable[] drawableArr;
        this.f22241l = DrawableCompat.m35677g(m14888p());
        DrawableCompat.m35688a(this.f22241l, colorStateList);
        if (mode != null) {
            DrawableCompat.m35685a(this.f22241l, mode);
        }
        this.f22242m = DrawableCompat.m35677g(m14888p());
        DrawableCompat.m35688a(this.f22242m, RippleUtils.m14863a(colorStateList2));
        if (i > 0) {
            this.f22243n = m14914a(i, colorStateList);
            drawableArr = new Drawable[]{this.f22243n, this.f22241l, this.f22242m};
        } else {
            this.f22243n = null;
            drawableArr = new Drawable[]{this.f22241l, this.f22242m};
        }
        this.f22244o = new LayerDrawable(drawableArr);
        Context context = this.f22223A.getContext();
        Drawable drawable = this.f22244o;
        float a = this.f22224B.mo14844a();
        float f = this.f22245p;
        this.f22240k = new ShadowDrawableWrapper(context, drawable, a, f, f + this.f22247r);
        this.f22240k.m14856a(false);
        this.f22224B.mo14842a(this.f22240k);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m14912a(ColorStateList colorStateList) {
        Drawable drawable = this.f22241l;
        if (drawable != null) {
            DrawableCompat.m35688a(drawable, colorStateList);
        }
        CircularBorderDrawable aVar = this.f22243n;
        if (aVar != null) {
            aVar.m14753a(colorStateList);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m14911a(PorterDuff.Mode mode) {
        Drawable drawable = this.f22241l;
        if (drawable != null) {
            DrawableCompat.m35685a(drawable, mode);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void mo14871b(ColorStateList colorStateList) {
        Drawable drawable = this.f22242m;
        if (drawable != null) {
            DrawableCompat.m35688a(drawable, RippleUtils.m14863a(colorStateList));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final void m14917a(float f) {
        if (this.f22245p != f) {
            this.f22245p = f;
            mo14875a(this.f22245p, this.f22246q, this.f22247r);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public float mo14877a() {
        return this.f22245p;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public float m14906b() {
        return this.f22246q;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public float m14901c() {
        return this.f22247r;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public final void m14905b(float f) {
        if (this.f22246q != f) {
            this.f22246q = f;
            mo14875a(this.f22245p, this.f22246q, this.f22247r);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public final void m14900c(float f) {
        if (this.f22247r != f) {
            this.f22247r = f;
            mo14875a(this.f22245p, this.f22246q, this.f22247r);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final void m14915a(int i) {
        if (this.f22248s != i) {
            this.f22248s = i;
            m14898d();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public final void m14898d() {
        m14897d(this.f22249t);
    }

    /* renamed from: d */
    final void m14897d(float f) {
        this.f22249t = f;
        Matrix matrix = this.f22234R;
        m14916a(f, matrix);
        this.f22223A.setImageMatrix(matrix);
    }

    /* renamed from: a */
    private void m14916a(float f, Matrix matrix) {
        matrix.reset();
        Drawable drawable = this.f22223A.getDrawable();
        if (drawable != null && this.f22248s != 0) {
            RectF rectF = this.f22232P;
            RectF rectF2 = this.f22233Q;
            rectF.set(0.0f, 0.0f, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
            int i = this.f22248s;
            rectF2.set(0.0f, 0.0f, i, i);
            matrix.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.CENTER);
            int i2 = this.f22248s;
            matrix.postScale(f, f, i2 / 2.0f, i2 / 2.0f);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Nullable
    /* renamed from: e */
    public final MotionSpec m14895e() {
        return this.f22238i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final void m14910a(@Nullable MotionSpec hVar) {
        this.f22238i = hVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Nullable
    /* renamed from: f */
    public final MotionSpec m14894f() {
        return this.f22239j;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public final void m14903b(@Nullable MotionSpec hVar) {
        this.f22239j = hVar;
    }

    /* renamed from: a */
    void mo14875a(float f, float f2, float f3) {
        ShadowDrawableWrapper aVar = this.f22240k;
        if (aVar != null) {
            aVar.m14860a(f, this.f22247r + f);
            m14892j();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void mo14872a(int[] iArr) {
        this.f22227K.m14644a(iArr);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: g */
    public void mo14869g() {
        this.f22227K.m14646a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m14913a(@NonNull Animator.AnimatorListener animatorListener) {
        if (this.f22229M == null) {
            this.f22229M = new ArrayList<>();
        }
        this.f22229M.add(animatorListener);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void m14904b(@NonNull Animator.AnimatorListener animatorListener) {
        ArrayList<Animator.AnimatorListener> arrayList = this.f22229M;
        if (arrayList != null) {
            arrayList.remove(animatorListener);
        }
    }

    /* renamed from: c */
    public void m14899c(@NonNull Animator.AnimatorListener animatorListener) {
        if (this.f22230N == null) {
            this.f22230N = new ArrayList<>();
        }
        this.f22230N.add(animatorListener);
    }

    /* renamed from: d */
    public void m14896d(@NonNull Animator.AnimatorListener animatorListener) {
        ArrayList<Animator.AnimatorListener> arrayList = this.f22230N;
        if (arrayList != null) {
            arrayList.remove(animatorListener);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m14908a(@Nullable final AbstractC3917d dVar, final boolean z) {
        if (!m14886s()) {
            Animator animator = this.f22237h;
            if (animator != null) {
                animator.cancel();
            }
            if (m14882w()) {
                MotionSpec hVar = this.f22239j;
                if (hVar == null) {
                    hVar = m14884u();
                }
                AnimatorSet a = m14909a(hVar, 0.0f, 0.0f, 0.0f);
                a.addListener(new AnimatorListenerAdapter() { // from class: com.google.android.material.floatingactionbutton.a.1

                    /* renamed from: d */
                    private boolean f22253d;

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public void onAnimationStart(Animator animator2) {
                        FloatingActionButtonImpl.this.f22223A.m14757a(0, z);
                        FloatingActionButtonImpl aVar = FloatingActionButtonImpl.this;
                        aVar.f22236g = 1;
                        aVar.f22237h = animator2;
                        this.f22253d = false;
                    }

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public void onAnimationCancel(Animator animator2) {
                        this.f22253d = true;
                    }

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public void onAnimationEnd(Animator animator2) {
                        FloatingActionButtonImpl aVar = FloatingActionButtonImpl.this;
                        aVar.f22236g = 0;
                        aVar.f22237h = null;
                        if (!this.f22253d) {
                            aVar.f22223A.m14757a(z ? 8 : 4, z);
                            AbstractC3917d dVar2 = dVar;
                            if (dVar2 != null) {
                                dVar2.mo14879b();
                            }
                        }
                    }
                });
                ArrayList<Animator.AnimatorListener> arrayList = this.f22230N;
                if (arrayList != null) {
                    Iterator<Animator.AnimatorListener> it = arrayList.iterator();
                    while (it.hasNext()) {
                        a.addListener(it.next());
                    }
                }
                a.start();
                return;
            }
            this.f22223A.m14757a(z ? 8 : 4, z);
            if (dVar != null) {
                dVar.mo14879b();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void m14902b(@Nullable final AbstractC3917d dVar, final boolean z) {
        if (!m14887r()) {
            Animator animator = this.f22237h;
            if (animator != null) {
                animator.cancel();
            }
            if (m14882w()) {
                if (this.f22223A.getVisibility() != 0) {
                    this.f22223A.setAlpha(0.0f);
                    this.f22223A.setScaleY(0.0f);
                    this.f22223A.setScaleX(0.0f);
                    m14897d(0.0f);
                }
                MotionSpec hVar = this.f22238i;
                if (hVar == null) {
                    hVar = m14885t();
                }
                AnimatorSet a = m14909a(hVar, 1.0f, 1.0f, 1.0f);
                a.addListener(new AnimatorListenerAdapter() { // from class: com.google.android.material.floatingactionbutton.a.2
                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public void onAnimationStart(Animator animator2) {
                        FloatingActionButtonImpl.this.f22223A.m14757a(0, z);
                        FloatingActionButtonImpl aVar = FloatingActionButtonImpl.this;
                        aVar.f22236g = 2;
                        aVar.f22237h = animator2;
                    }

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public void onAnimationEnd(Animator animator2) {
                        FloatingActionButtonImpl aVar = FloatingActionButtonImpl.this;
                        aVar.f22236g = 0;
                        aVar.f22237h = null;
                        AbstractC3917d dVar2 = dVar;
                        if (dVar2 != null) {
                            dVar2.mo14880a();
                        }
                    }
                });
                ArrayList<Animator.AnimatorListener> arrayList = this.f22229M;
                if (arrayList != null) {
                    Iterator<Animator.AnimatorListener> it = arrayList.iterator();
                    while (it.hasNext()) {
                        a.addListener(it.next());
                    }
                }
                a.start();
                return;
            }
            this.f22223A.m14757a(0, z);
            this.f22223A.setAlpha(1.0f);
            this.f22223A.setScaleY(1.0f);
            this.f22223A.setScaleX(1.0f);
            m14897d(1.0f);
            if (dVar != null) {
                dVar.mo14880a();
            }
        }
    }

    /* renamed from: t */
    private MotionSpec m14885t() {
        if (this.f22225I == null) {
            this.f22225I = MotionSpec.m15512a(this.f22223A.getContext(), C3846R.animator.design_fab_show_motion_spec);
        }
        return this.f22225I;
    }

    /* renamed from: u */
    private MotionSpec m14884u() {
        if (this.f22226J == null) {
            this.f22226J = MotionSpec.m15512a(this.f22223A.getContext(), C3846R.animator.design_fab_hide_motion_spec);
        }
        return this.f22226J;
    }

    @NonNull
    /* renamed from: a */
    private AnimatorSet m14909a(@NonNull MotionSpec hVar, float f, float f2, float f3) {
        ArrayList arrayList = new ArrayList();
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.f22223A, View.ALPHA, f);
        hVar.m15506b("opacity").m15504a((Animator) ofFloat);
        arrayList.add(ofFloat);
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this.f22223A, View.SCALE_X, f2);
        hVar.m15506b("scale").m15504a((Animator) ofFloat2);
        arrayList.add(ofFloat2);
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(this.f22223A, View.SCALE_Y, f2);
        hVar.m15506b("scale").m15504a((Animator) ofFloat3);
        arrayList.add(ofFloat3);
        m14916a(f3, this.f22234R);
        ObjectAnimator ofObject = ObjectAnimator.ofObject(this.f22223A, new ImageMatrixProperty(), new MatrixEvaluator(), new Matrix(this.f22234R));
        hVar.m15506b("iconScale").m15504a((Animator) ofObject);
        arrayList.add(ofObject);
        AnimatorSet animatorSet = new AnimatorSet();
        AnimatorSetCompat.m15523a(animatorSet, arrayList);
        return animatorSet;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: h */
    public final Drawable m14893h() {
        return this.f22244o;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: j */
    public final void m14892j() {
        Rect rect = this.f22231O;
        mo14873a(rect);
        mo14870b(rect);
        this.f22224B.mo14843a(rect.left, rect.top, rect.right, rect.bottom);
    }

    /* renamed from: a */
    void mo14873a(Rect rect) {
        this.f22240k.getPadding(rect);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: k */
    public void m14891k() {
        if (mo14867m()) {
            m14883v();
            this.f22223A.getViewTreeObserver().addOnPreDrawListener(this.f22235S);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: l */
    public void m14890l() {
        if (this.f22235S != null) {
            this.f22223A.getViewTreeObserver().removeOnPreDrawListener(this.f22235S);
            this.f22235S = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public CircularBorderDrawable m14914a(int i, ColorStateList colorStateList) {
        Context context = this.f22223A.getContext();
        CircularBorderDrawable n = mo14866n();
        n.m14754a(ContextCompat.m35928c(context, C3846R.color.design_fab_stroke_top_outer_color), ContextCompat.m35928c(context, C3846R.color.design_fab_stroke_top_inner_color), ContextCompat.m35928c(context, C3846R.color.design_fab_stroke_end_inner_color), ContextCompat.m35928c(context, C3846R.color.design_fab_stroke_end_outer_color));
        n.m14755a(i);
        n.m14753a(colorStateList);
        return n;
    }

    /* renamed from: n */
    CircularBorderDrawable mo14866n() {
        return new CircularBorderDrawable();
    }

    /* renamed from: o */
    void m14889o() {
        float rotation = this.f22223A.getRotation();
        if (this.f22228L != rotation) {
            this.f22228L = rotation;
            m14881x();
        }
    }

    /* renamed from: v */
    private void m14883v() {
        if (this.f22235S == null) {
            this.f22235S = new ViewTreeObserver.OnPreDrawListener() { // from class: com.google.android.material.floatingactionbutton.a.3
                @Override // android.view.ViewTreeObserver.OnPreDrawListener
                public boolean onPreDraw() {
                    FloatingActionButtonImpl.this.m14889o();
                    return true;
                }
            };
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: p */
    public GradientDrawable m14888p() {
        GradientDrawable q = mo14865q();
        q.setShape(1);
        q.setColor(-1);
        return q;
    }

    /* renamed from: q */
    GradientDrawable mo14865q() {
        return new GradientDrawable();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: r */
    public boolean m14887r() {
        return this.f22223A.getVisibility() != 0 ? this.f22236g == 2 : this.f22236g != 1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: s */
    public boolean m14886s() {
        return this.f22223A.getVisibility() == 0 ? this.f22236g == 1 : this.f22236g != 2;
    }

    /* renamed from: a */
    private ValueAnimator m14907a(@NonNull AbstractC3919f fVar) {
        ValueAnimator valueAnimator = new ValueAnimator();
        valueAnimator.setInterpolator(f22211a);
        valueAnimator.setDuration(100L);
        valueAnimator.addListener(fVar);
        valueAnimator.addUpdateListener(fVar);
        valueAnimator.setFloatValues(0.0f, 1.0f);
        return valueAnimator;
    }

    /* compiled from: FloatingActionButtonImpl.java */
    /* renamed from: com.google.android.material.floatingactionbutton.a$f */
    /* loaded from: classes.dex */
    private abstract class AbstractC3919f extends AnimatorListenerAdapter implements ValueAnimator.AnimatorUpdateListener {

        /* renamed from: a */
        private boolean f22262a;

        /* renamed from: c */
        private float f22264c;

        /* renamed from: d */
        private float f22265d;

        /* renamed from: a */
        protected abstract float mo14878a();

        private AbstractC3919f() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            if (!this.f22262a) {
                this.f22264c = FloatingActionButtonImpl.this.f22240k.m14855b();
                this.f22265d = mo14878a();
                this.f22262a = true;
            }
            ShadowDrawableWrapper aVar = FloatingActionButtonImpl.this.f22240k;
            float f = this.f22264c;
            aVar.m14861a(f + ((this.f22265d - f) * valueAnimator.getAnimatedFraction()));
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            FloatingActionButtonImpl.this.f22240k.m14861a(this.f22265d);
            this.f22262a = false;
        }
    }

    /* compiled from: FloatingActionButtonImpl.java */
    /* renamed from: com.google.android.material.floatingactionbutton.a$e */
    /* loaded from: classes.dex */
    private class C3918e extends AbstractC3919f {
        C3918e() {
            super();
        }

        @Override // com.google.android.material.floatingactionbutton.FloatingActionButtonImpl.AbstractC3919f
        /* renamed from: a */
        protected float mo14878a() {
            return FloatingActionButtonImpl.this.f22245p;
        }
    }

    /* compiled from: FloatingActionButtonImpl.java */
    /* renamed from: com.google.android.material.floatingactionbutton.a$b */
    /* loaded from: classes.dex */
    private class C3915b extends AbstractC3919f {
        C3915b() {
            super();
        }

        @Override // com.google.android.material.floatingactionbutton.FloatingActionButtonImpl.AbstractC3919f
        /* renamed from: a */
        protected float mo14878a() {
            return FloatingActionButtonImpl.this.f22245p + FloatingActionButtonImpl.this.f22246q;
        }
    }

    /* compiled from: FloatingActionButtonImpl.java */
    /* renamed from: com.google.android.material.floatingactionbutton.a$c */
    /* loaded from: classes.dex */
    private class C3916c extends AbstractC3919f {
        C3916c() {
            super();
        }

        @Override // com.google.android.material.floatingactionbutton.FloatingActionButtonImpl.AbstractC3919f
        /* renamed from: a */
        protected float mo14878a() {
            return FloatingActionButtonImpl.this.f22245p + FloatingActionButtonImpl.this.f22247r;
        }
    }

    /* compiled from: FloatingActionButtonImpl.java */
    /* renamed from: com.google.android.material.floatingactionbutton.a$a */
    /* loaded from: classes.dex */
    private class C3914a extends AbstractC3919f {
        @Override // com.google.android.material.floatingactionbutton.FloatingActionButtonImpl.AbstractC3919f
        /* renamed from: a */
        protected float mo14878a() {
            return 0.0f;
        }

        C3914a() {
            super();
        }
    }

    /* renamed from: w */
    private boolean m14882w() {
        return ViewCompat.m35274ae(this.f22223A) && !this.f22223A.isInEditMode();
    }

    /* renamed from: x */
    private void m14881x() {
        if (Build.VERSION.SDK_INT == 19) {
            if (this.f22228L % 90.0f != 0.0f) {
                if (this.f22223A.getLayerType() != 1) {
                    this.f22223A.setLayerType(1, null);
                }
            } else if (this.f22223A.getLayerType() != 0) {
                this.f22223A.setLayerType(0, null);
            }
        }
        ShadowDrawableWrapper aVar = this.f22240k;
        if (aVar != null) {
            aVar.m14851c(-this.f22228L);
        }
        CircularBorderDrawable aVar2 = this.f22243n;
        if (aVar2 != null) {
            aVar2.m14752b(-this.f22228L);
        }
    }
}
