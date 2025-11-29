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
import com.google.android.material.C4209R;
import com.google.android.material.internal.CircularBorderDrawable;
import com.google.android.material.internal.StateListAnimator;
import com.google.android.material.internal.VisibilityAwareImageButton;
import com.google.android.material.p222a.AnimatorSetCompat;
import com.google.android.material.p222a.C4213a;
import com.google.android.material.p222a.ImageMatrixProperty;
import com.google.android.material.p222a.MatrixEvaluator;
import com.google.android.material.p222a.MotionSpec;
import com.google.android.material.p228g.RippleUtils;
import com.google.android.material.p229h.ShadowDrawableWrapper;
import com.google.android.material.p229h.ShadowViewDelegate;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: com.google.android.material.floatingactionbutton.a */
/* loaded from: classes.dex */
class FloatingActionButtonImpl {

    /* renamed from: C */
    private static final float f24231C = 0.0f;

    /* renamed from: D */
    private static final float f24232D = 0.0f;

    /* renamed from: E */
    private static final float f24233E = 0.0f;

    /* renamed from: F */
    private static final float f24234F = 1.0f;

    /* renamed from: G */
    private static final float f24235G = 1.0f;

    /* renamed from: H */
    private static final float f24236H = 1.0f;

    /* renamed from: b */
    static final long f24238b = 100;

    /* renamed from: c */
    static final long f24239c = 100;

    /* renamed from: d */
    static final int f24240d = 0;

    /* renamed from: e */
    static final int f24241e = 1;

    /* renamed from: f */
    static final int f24242f = 2;

    /* renamed from: A */
    final VisibilityAwareImageButton f24249A;

    /* renamed from: B */
    final ShadowViewDelegate f24250B;
    @Nullable

    /* renamed from: I */
    private MotionSpec f24251I;
    @Nullable

    /* renamed from: J */
    private MotionSpec f24252J;

    /* renamed from: L */
    private float f24254L;

    /* renamed from: M */
    private ArrayList<Animator.AnimatorListener> f24255M;

    /* renamed from: N */
    private ArrayList<Animator.AnimatorListener> f24256N;

    /* renamed from: S */
    private ViewTreeObserver.OnPreDrawListener f24261S;
    @Nullable

    /* renamed from: h */
    Animator f24263h;
    @Nullable

    /* renamed from: i */
    MotionSpec f24264i;
    @Nullable

    /* renamed from: j */
    MotionSpec f24265j;

    /* renamed from: k */
    ShadowDrawableWrapper f24266k;

    /* renamed from: l */
    Drawable f24267l;

    /* renamed from: m */
    Drawable f24268m;

    /* renamed from: n */
    CircularBorderDrawable f24269n;

    /* renamed from: o */
    Drawable f24270o;

    /* renamed from: p */
    float f24271p;

    /* renamed from: q */
    float f24272q;

    /* renamed from: r */
    float f24273r;

    /* renamed from: s */
    int f24274s;

    /* renamed from: a */
    static final TimeInterpolator f24237a = C4213a.f23705c;

    /* renamed from: u */
    static final int[] f24243u = {16842919, 16842910};

    /* renamed from: v */
    static final int[] f24244v = {16843623, 16842908, 16842910};

    /* renamed from: w */
    static final int[] f24245w = {16842908, 16842910};

    /* renamed from: x */
    static final int[] f24246x = {16843623, 16842910};

    /* renamed from: y */
    static final int[] f24247y = {16842910};

    /* renamed from: z */
    static final int[] f24248z = new int[0];

    /* renamed from: g */
    int f24262g = 0;

    /* renamed from: t */
    float f24275t = 1.0f;

    /* renamed from: O */
    private final Rect f24257O = new Rect();

    /* renamed from: P */
    private final RectF f24258P = new RectF();

    /* renamed from: Q */
    private final RectF f24259Q = new RectF();

    /* renamed from: R */
    private final Matrix f24260R = new Matrix();

    /* renamed from: K */
    private final StateListAnimator f24253K = new StateListAnimator();

    /* compiled from: FloatingActionButtonImpl.java */
    /* renamed from: com.google.android.material.floatingactionbutton.a$d */
    /* loaded from: classes.dex */
    interface AbstractC4280d {
        /* renamed from: a */
        void mo17465a();

        /* renamed from: b */
        void mo17464b();
    }

    /* renamed from: b */
    void mo17455b(Rect rect) {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: i */
    public void mo17453i() {
    }

    /* renamed from: m */
    boolean mo17452m() {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public FloatingActionButtonImpl(VisibilityAwareImageButton visibilityAwareImageButton, ShadowViewDelegate bVar) {
        this.f24249A = visibilityAwareImageButton;
        this.f24250B = bVar;
        this.f24253K.m17228a(f24243u, m17492a((AbstractC4282f) new C4279c()));
        this.f24253K.m17228a(f24244v, m17492a((AbstractC4282f) new C4278b()));
        this.f24253K.m17228a(f24245w, m17492a((AbstractC4282f) new C4278b()));
        this.f24253K.m17228a(f24246x, m17492a((AbstractC4282f) new C4278b()));
        this.f24253K.m17228a(f24247y, m17492a((AbstractC4282f) new C4281e()));
        this.f24253K.m17228a(f24248z, m17492a((AbstractC4282f) new C4277a()));
        this.f24254L = this.f24249A.getRotation();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void mo17459a(ColorStateList colorStateList, PorterDuff.Mode mode, ColorStateList colorStateList2, int i) {
        Drawable[] drawableArr;
        this.f24267l = DrawableCompat.m39476g(m17473p());
        DrawableCompat.m39487a(this.f24267l, colorStateList);
        if (mode != null) {
            DrawableCompat.m39484a(this.f24267l, mode);
        }
        this.f24268m = DrawableCompat.m39476g(m17473p());
        DrawableCompat.m39487a(this.f24268m, RippleUtils.m17448a(colorStateList2));
        if (i > 0) {
            this.f24269n = m17499a(i, colorStateList);
            drawableArr = new Drawable[]{this.f24269n, this.f24267l, this.f24268m};
        } else {
            this.f24269n = null;
            drawableArr = new Drawable[]{this.f24267l, this.f24268m};
        }
        this.f24270o = new LayerDrawable(drawableArr);
        Context context = this.f24249A.getContext();
        Drawable drawable = this.f24270o;
        float a = this.f24250B.mo17429a();
        float f = this.f24271p;
        this.f24266k = new ShadowDrawableWrapper(context, drawable, a, f, f + this.f24273r);
        this.f24266k.m17441a(false);
        this.f24250B.mo17427a(this.f24266k);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m17497a(ColorStateList colorStateList) {
        Drawable drawable = this.f24267l;
        if (drawable != null) {
            DrawableCompat.m39487a(drawable, colorStateList);
        }
        CircularBorderDrawable aVar = this.f24269n;
        if (aVar != null) {
            aVar.m17338a(colorStateList);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m17496a(PorterDuff.Mode mode) {
        Drawable drawable = this.f24267l;
        if (drawable != null) {
            DrawableCompat.m39484a(drawable, mode);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void mo17456b(ColorStateList colorStateList) {
        Drawable drawable = this.f24268m;
        if (drawable != null) {
            DrawableCompat.m39487a(drawable, RippleUtils.m17448a(colorStateList));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final void m17502a(float f) {
        if (this.f24271p != f) {
            this.f24271p = f;
            mo17460a(this.f24271p, this.f24272q, this.f24273r);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public float mo17462a() {
        return this.f24271p;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public float m17491b() {
        return this.f24272q;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public float m17486c() {
        return this.f24273r;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public final void m17490b(float f) {
        if (this.f24272q != f) {
            this.f24272q = f;
            mo17460a(this.f24271p, this.f24272q, this.f24273r);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public final void m17485c(float f) {
        if (this.f24273r != f) {
            this.f24273r = f;
            mo17460a(this.f24271p, this.f24272q, this.f24273r);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final void m17500a(int i) {
        if (this.f24274s != i) {
            this.f24274s = i;
            m17483d();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public final void m17483d() {
        m17482d(this.f24275t);
    }

    /* renamed from: d */
    final void m17482d(float f) {
        this.f24275t = f;
        Matrix matrix = this.f24260R;
        m17501a(f, matrix);
        this.f24249A.setImageMatrix(matrix);
    }

    /* renamed from: a */
    private void m17501a(float f, Matrix matrix) {
        matrix.reset();
        Drawable drawable = this.f24249A.getDrawable();
        if (drawable != null && this.f24274s != 0) {
            RectF rectF = this.f24258P;
            RectF rectF2 = this.f24259Q;
            rectF.set(0.0f, 0.0f, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
            int i = this.f24274s;
            rectF2.set(0.0f, 0.0f, i, i);
            matrix.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.CENTER);
            int i2 = this.f24274s;
            matrix.postScale(f, f, i2 / 2.0f, i2 / 2.0f);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Nullable
    /* renamed from: e */
    public final MotionSpec m17480e() {
        return this.f24264i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final void m17495a(@Nullable MotionSpec hVar) {
        this.f24264i = hVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Nullable
    /* renamed from: f */
    public final MotionSpec m17479f() {
        return this.f24265j;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public final void m17488b(@Nullable MotionSpec hVar) {
        this.f24265j = hVar;
    }

    /* renamed from: a */
    void mo17460a(float f, float f2, float f3) {
        ShadowDrawableWrapper aVar = this.f24266k;
        if (aVar != null) {
            aVar.m17445a(f, this.f24273r + f);
            m17477j();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void mo17457a(int[] iArr) {
        this.f24253K.m17229a(iArr);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: g */
    public void mo17454g() {
        this.f24253K.m17231a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m17498a(@NonNull Animator.AnimatorListener animatorListener) {
        if (this.f24255M == null) {
            this.f24255M = new ArrayList<>();
        }
        this.f24255M.add(animatorListener);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void m17489b(@NonNull Animator.AnimatorListener animatorListener) {
        ArrayList<Animator.AnimatorListener> arrayList = this.f24255M;
        if (arrayList != null) {
            arrayList.remove(animatorListener);
        }
    }

    /* renamed from: c */
    public void m17484c(@NonNull Animator.AnimatorListener animatorListener) {
        if (this.f24256N == null) {
            this.f24256N = new ArrayList<>();
        }
        this.f24256N.add(animatorListener);
    }

    /* renamed from: d */
    public void m17481d(@NonNull Animator.AnimatorListener animatorListener) {
        ArrayList<Animator.AnimatorListener> arrayList = this.f24256N;
        if (arrayList != null) {
            arrayList.remove(animatorListener);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m17493a(@Nullable final AbstractC4280d dVar, final boolean z) {
        if (!m17471s()) {
            Animator animator = this.f24263h;
            if (animator != null) {
                animator.cancel();
            }
            if (m17467w()) {
                MotionSpec hVar = this.f24265j;
                if (hVar == null) {
                    hVar = m17469u();
                }
                AnimatorSet a = m17494a(hVar, 0.0f, 0.0f, 0.0f);
                a.addListener(new AnimatorListenerAdapter() { // from class: com.google.android.material.floatingactionbutton.a.1

                    /* renamed from: d */
                    private boolean f24279d;

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public void onAnimationStart(Animator animator2) {
                        FloatingActionButtonImpl.this.f24249A.m17342a(0, z);
                        FloatingActionButtonImpl aVar = FloatingActionButtonImpl.this;
                        aVar.f24262g = 1;
                        aVar.f24263h = animator2;
                        this.f24279d = false;
                    }

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public void onAnimationCancel(Animator animator2) {
                        this.f24279d = true;
                    }

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public void onAnimationEnd(Animator animator2) {
                        FloatingActionButtonImpl aVar = FloatingActionButtonImpl.this;
                        aVar.f24262g = 0;
                        aVar.f24263h = null;
                        if (!this.f24279d) {
                            aVar.f24249A.m17342a(z ? 8 : 4, z);
                            AbstractC4280d dVar2 = dVar;
                            if (dVar2 != null) {
                                dVar2.mo17464b();
                            }
                        }
                    }
                });
                ArrayList<Animator.AnimatorListener> arrayList = this.f24256N;
                if (arrayList != null) {
                    Iterator<Animator.AnimatorListener> it = arrayList.iterator();
                    while (it.hasNext()) {
                        a.addListener(it.next());
                    }
                }
                a.start();
                return;
            }
            this.f24249A.m17342a(z ? 8 : 4, z);
            if (dVar != null) {
                dVar.mo17464b();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void m17487b(@Nullable final AbstractC4280d dVar, final boolean z) {
        if (!m17472r()) {
            Animator animator = this.f24263h;
            if (animator != null) {
                animator.cancel();
            }
            if (m17467w()) {
                if (this.f24249A.getVisibility() != 0) {
                    this.f24249A.setAlpha(0.0f);
                    this.f24249A.setScaleY(0.0f);
                    this.f24249A.setScaleX(0.0f);
                    m17482d(0.0f);
                }
                MotionSpec hVar = this.f24264i;
                if (hVar == null) {
                    hVar = m17470t();
                }
                AnimatorSet a = m17494a(hVar, 1.0f, 1.0f, 1.0f);
                a.addListener(new AnimatorListenerAdapter() { // from class: com.google.android.material.floatingactionbutton.a.2
                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public void onAnimationStart(Animator animator2) {
                        FloatingActionButtonImpl.this.f24249A.m17342a(0, z);
                        FloatingActionButtonImpl aVar = FloatingActionButtonImpl.this;
                        aVar.f24262g = 2;
                        aVar.f24263h = animator2;
                    }

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public void onAnimationEnd(Animator animator2) {
                        FloatingActionButtonImpl aVar = FloatingActionButtonImpl.this;
                        aVar.f24262g = 0;
                        aVar.f24263h = null;
                        AbstractC4280d dVar2 = dVar;
                        if (dVar2 != null) {
                            dVar2.mo17465a();
                        }
                    }
                });
                ArrayList<Animator.AnimatorListener> arrayList = this.f24255M;
                if (arrayList != null) {
                    Iterator<Animator.AnimatorListener> it = arrayList.iterator();
                    while (it.hasNext()) {
                        a.addListener(it.next());
                    }
                }
                a.start();
                return;
            }
            this.f24249A.m17342a(0, z);
            this.f24249A.setAlpha(1.0f);
            this.f24249A.setScaleY(1.0f);
            this.f24249A.setScaleX(1.0f);
            m17482d(1.0f);
            if (dVar != null) {
                dVar.mo17465a();
            }
        }
    }

    /* renamed from: t */
    private MotionSpec m17470t() {
        if (this.f24251I == null) {
            this.f24251I = MotionSpec.m18097a(this.f24249A.getContext(), C4209R.animator.design_fab_show_motion_spec);
        }
        return this.f24251I;
    }

    /* renamed from: u */
    private MotionSpec m17469u() {
        if (this.f24252J == null) {
            this.f24252J = MotionSpec.m18097a(this.f24249A.getContext(), C4209R.animator.design_fab_hide_motion_spec);
        }
        return this.f24252J;
    }

    @NonNull
    /* renamed from: a */
    private AnimatorSet m17494a(@NonNull MotionSpec hVar, float f, float f2, float f3) {
        ArrayList arrayList = new ArrayList();
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.f24249A, View.ALPHA, f);
        hVar.m18091b("opacity").m18089a((Animator) ofFloat);
        arrayList.add(ofFloat);
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this.f24249A, View.SCALE_X, f2);
        hVar.m18091b("scale").m18089a((Animator) ofFloat2);
        arrayList.add(ofFloat2);
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(this.f24249A, View.SCALE_Y, f2);
        hVar.m18091b("scale").m18089a((Animator) ofFloat3);
        arrayList.add(ofFloat3);
        m17501a(f3, this.f24260R);
        ObjectAnimator ofObject = ObjectAnimator.ofObject(this.f24249A, new ImageMatrixProperty(), new MatrixEvaluator(), new Matrix(this.f24260R));
        hVar.m18091b("iconScale").m18089a((Animator) ofObject);
        arrayList.add(ofObject);
        AnimatorSet animatorSet = new AnimatorSet();
        AnimatorSetCompat.m18108a(animatorSet, arrayList);
        return animatorSet;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: h */
    public final Drawable m17478h() {
        return this.f24270o;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: j */
    public final void m17477j() {
        Rect rect = this.f24257O;
        mo17458a(rect);
        mo17455b(rect);
        this.f24250B.mo17428a(rect.left, rect.top, rect.right, rect.bottom);
    }

    /* renamed from: a */
    void mo17458a(Rect rect) {
        this.f24266k.getPadding(rect);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: k */
    public void m17476k() {
        if (mo17452m()) {
            m17468v();
            this.f24249A.getViewTreeObserver().addOnPreDrawListener(this.f24261S);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: l */
    public void m17475l() {
        if (this.f24261S != null) {
            this.f24249A.getViewTreeObserver().removeOnPreDrawListener(this.f24261S);
            this.f24261S = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public CircularBorderDrawable m17499a(int i, ColorStateList colorStateList) {
        Context context = this.f24249A.getContext();
        CircularBorderDrawable n = mo17451n();
        n.m17339a(ContextCompat.m39724c(context, C4209R.color.design_fab_stroke_top_outer_color), ContextCompat.m39724c(context, C4209R.color.design_fab_stroke_top_inner_color), ContextCompat.m39724c(context, C4209R.color.design_fab_stroke_end_inner_color), ContextCompat.m39724c(context, C4209R.color.design_fab_stroke_end_outer_color));
        n.m17340a(i);
        n.m17338a(colorStateList);
        return n;
    }

    /* renamed from: n */
    CircularBorderDrawable mo17451n() {
        return new CircularBorderDrawable();
    }

    /* renamed from: o */
    void m17474o() {
        float rotation = this.f24249A.getRotation();
        if (this.f24254L != rotation) {
            this.f24254L = rotation;
            m17466x();
        }
    }

    /* renamed from: v */
    private void m17468v() {
        if (this.f24261S == null) {
            this.f24261S = new ViewTreeObserver.OnPreDrawListener() { // from class: com.google.android.material.floatingactionbutton.a.3
                @Override // android.view.ViewTreeObserver.OnPreDrawListener
                public boolean onPreDraw() {
                    FloatingActionButtonImpl.this.m17474o();
                    return true;
                }
            };
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: p */
    public GradientDrawable m17473p() {
        GradientDrawable q = mo17450q();
        q.setShape(1);
        q.setColor(-1);
        return q;
    }

    /* renamed from: q */
    GradientDrawable mo17450q() {
        return new GradientDrawable();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: r */
    public boolean m17472r() {
        return this.f24249A.getVisibility() != 0 ? this.f24262g == 2 : this.f24262g != 1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: s */
    public boolean m17471s() {
        return this.f24249A.getVisibility() == 0 ? this.f24262g == 1 : this.f24262g != 2;
    }

    /* renamed from: a */
    private ValueAnimator m17492a(@NonNull AbstractC4282f fVar) {
        ValueAnimator valueAnimator = new ValueAnimator();
        valueAnimator.setInterpolator(f24237a);
        valueAnimator.setDuration(100L);
        valueAnimator.addListener(fVar);
        valueAnimator.addUpdateListener(fVar);
        valueAnimator.setFloatValues(0.0f, 1.0f);
        return valueAnimator;
    }

    /* compiled from: FloatingActionButtonImpl.java */
    /* renamed from: com.google.android.material.floatingactionbutton.a$f */
    /* loaded from: classes.dex */
    private abstract class AbstractC4282f extends AnimatorListenerAdapter implements ValueAnimator.AnimatorUpdateListener {

        /* renamed from: a */
        private boolean f24288a;

        /* renamed from: c */
        private float f24290c;

        /* renamed from: d */
        private float f24291d;

        /* renamed from: a */
        protected abstract float mo17463a();

        private AbstractC4282f() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            if (!this.f24288a) {
                this.f24290c = FloatingActionButtonImpl.this.f24266k.m17440b();
                this.f24291d = mo17463a();
                this.f24288a = true;
            }
            ShadowDrawableWrapper aVar = FloatingActionButtonImpl.this.f24266k;
            float f = this.f24290c;
            aVar.m17446a(f + ((this.f24291d - f) * valueAnimator.getAnimatedFraction()));
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            FloatingActionButtonImpl.this.f24266k.m17446a(this.f24291d);
            this.f24288a = false;
        }
    }

    /* compiled from: FloatingActionButtonImpl.java */
    /* renamed from: com.google.android.material.floatingactionbutton.a$e */
    /* loaded from: classes.dex */
    private class C4281e extends AbstractC4282f {
        C4281e() {
            super();
        }

        @Override // com.google.android.material.floatingactionbutton.FloatingActionButtonImpl.AbstractC4282f
        /* renamed from: a */
        protected float mo17463a() {
            return FloatingActionButtonImpl.this.f24271p;
        }
    }

    /* compiled from: FloatingActionButtonImpl.java */
    /* renamed from: com.google.android.material.floatingactionbutton.a$b */
    /* loaded from: classes.dex */
    private class C4278b extends AbstractC4282f {
        C4278b() {
            super();
        }

        @Override // com.google.android.material.floatingactionbutton.FloatingActionButtonImpl.AbstractC4282f
        /* renamed from: a */
        protected float mo17463a() {
            return FloatingActionButtonImpl.this.f24271p + FloatingActionButtonImpl.this.f24272q;
        }
    }

    /* compiled from: FloatingActionButtonImpl.java */
    /* renamed from: com.google.android.material.floatingactionbutton.a$c */
    /* loaded from: classes.dex */
    private class C4279c extends AbstractC4282f {
        C4279c() {
            super();
        }

        @Override // com.google.android.material.floatingactionbutton.FloatingActionButtonImpl.AbstractC4282f
        /* renamed from: a */
        protected float mo17463a() {
            return FloatingActionButtonImpl.this.f24271p + FloatingActionButtonImpl.this.f24273r;
        }
    }

    /* compiled from: FloatingActionButtonImpl.java */
    /* renamed from: com.google.android.material.floatingactionbutton.a$a */
    /* loaded from: classes.dex */
    private class C4277a extends AbstractC4282f {
        @Override // com.google.android.material.floatingactionbutton.FloatingActionButtonImpl.AbstractC4282f
        /* renamed from: a */
        protected float mo17463a() {
            return 0.0f;
        }

        C4277a() {
            super();
        }
    }

    /* renamed from: w */
    private boolean m17467w() {
        return ViewCompat.m39035ag(this.f24249A) && !this.f24249A.isInEditMode();
    }

    /* renamed from: x */
    private void m17466x() {
        if (Build.VERSION.SDK_INT == 19) {
            if (this.f24254L % 90.0f != 0.0f) {
                if (this.f24249A.getLayerType() != 1) {
                    this.f24249A.setLayerType(1, null);
                }
            } else if (this.f24249A.getLayerType() != 0) {
                this.f24249A.setLayerType(0, null);
            }
        }
        ShadowDrawableWrapper aVar = this.f24266k;
        if (aVar != null) {
            aVar.m17436c(-this.f24254L);
        }
        CircularBorderDrawable aVar2 = this.f24269n;
        if (aVar2 != null) {
            aVar2.m17337b(-this.f24254L);
        }
    }
}
