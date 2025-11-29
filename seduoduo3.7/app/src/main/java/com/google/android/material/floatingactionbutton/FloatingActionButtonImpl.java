package com.google.android.material.floatingactionbutton;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.FloatEvaluator;
import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.animation.TypeEvaluator;
import android.animation.ValueAnimator;
import android.content.res.ColorStateList;
import android.graphics.Matrix;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Build;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.util.Preconditions;
import androidx.core.view.ViewCompat;
import com.google.android.material.C3162R;
import com.google.android.material.animation.AnimationUtils;
import com.google.android.material.animation.AnimatorSetCompat;
import com.google.android.material.animation.ImageMatrixProperty;
import com.google.android.material.animation.MatrixEvaluator;
import com.google.android.material.animation.MotionSpec;
import com.google.android.material.internal.StateListAnimator;
import com.google.android.material.ripple.RippleDrawableCompat;
import com.google.android.material.ripple.RippleUtils;
import com.google.android.material.shadow.ShadowViewDelegate;
import com.google.android.material.shape.MaterialShapeDrawable;
import com.google.android.material.shape.MaterialShapeUtils;
import com.google.android.material.shape.ShapeAppearanceModel;
import com.google.android.material.shape.Shapeable;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public class FloatingActionButtonImpl {

    /* renamed from: a */
    public static final TimeInterpolator f22879a = AnimationUtils.f22134c;

    /* renamed from: b */
    public static final int[] f22880b = {16842919, 16842910};

    /* renamed from: c */
    public static final int[] f22881c = {16843623, 16842908, 16842910};

    /* renamed from: d */
    public static final int[] f22882d = {16842908, 16842910};

    /* renamed from: e */
    public static final int[] f22883e = {16843623, 16842910};

    /* renamed from: f */
    public static final int[] f22884f = {16842910};

    /* renamed from: g */
    public static final int[] f22885g = new int[0];

    /* renamed from: A */
    public int f22886A;

    /* renamed from: C */
    public ArrayList<Animator.AnimatorListener> f22888C;

    /* renamed from: D */
    public ArrayList<Animator.AnimatorListener> f22889D;

    /* renamed from: E */
    public ArrayList<InternalTransformationCallback> f22890E;

    /* renamed from: F */
    public final FloatingActionButton f22891F;

    /* renamed from: G */
    public final ShadowViewDelegate f22892G;
    @Nullable

    /* renamed from: L */
    public ViewTreeObserver.OnPreDrawListener f22897L;
    @Nullable

    /* renamed from: h */
    public ShapeAppearanceModel f22898h;
    @Nullable

    /* renamed from: i */
    public MaterialShapeDrawable f22899i;
    @Nullable

    /* renamed from: j */
    public Drawable f22900j;
    @Nullable

    /* renamed from: k */
    public BorderDrawable f22901k;
    @Nullable

    /* renamed from: l */
    public Drawable f22902l;

    /* renamed from: m */
    public boolean f22903m;

    /* renamed from: o */
    public float f22905o;

    /* renamed from: p */
    public float f22906p;

    /* renamed from: q */
    public float f22907q;

    /* renamed from: r */
    public int f22908r;
    @Nullable

    /* renamed from: t */
    public MotionSpec f22910t;
    @Nullable

    /* renamed from: u */
    public MotionSpec f22911u;
    @Nullable

    /* renamed from: v */
    public Animator f22912v;
    @Nullable

    /* renamed from: w */
    public MotionSpec f22913w;
    @Nullable

    /* renamed from: x */
    public MotionSpec f22914x;

    /* renamed from: y */
    public float f22915y;

    /* renamed from: n */
    public boolean f22904n = true;

    /* renamed from: z */
    public float f22916z = 1.0f;

    /* renamed from: B */
    public int f22887B = 0;

    /* renamed from: H */
    public final Rect f22893H = new Rect();

    /* renamed from: I */
    public final RectF f22894I = new RectF();

    /* renamed from: J */
    public final RectF f22895J = new RectF();

    /* renamed from: K */
    public final Matrix f22896K = new Matrix();
    @NonNull

    /* renamed from: s */
    public final StateListAnimator f22909s = new StateListAnimator();

    /* loaded from: classes.dex */
    private class DisabledElevationAnimation extends ShadowAnimatorImpl {
        public DisabledElevationAnimation() {
            super();
        }

        @Override // com.google.android.material.floatingactionbutton.FloatingActionButtonImpl.ShadowAnimatorImpl
        /* renamed from: a */
        public float mo20709a() {
            return 0.0f;
        }
    }

    /* loaded from: classes.dex */
    private class ElevateToHoveredFocusedTranslationZAnimation extends ShadowAnimatorImpl {
        public ElevateToHoveredFocusedTranslationZAnimation() {
            super();
        }

        @Override // com.google.android.material.floatingactionbutton.FloatingActionButtonImpl.ShadowAnimatorImpl
        /* renamed from: a */
        public float mo20709a() {
            FloatingActionButtonImpl floatingActionButtonImpl = FloatingActionButtonImpl.this;
            return floatingActionButtonImpl.f22905o + floatingActionButtonImpl.f22906p;
        }
    }

    /* loaded from: classes.dex */
    private class ElevateToPressedTranslationZAnimation extends ShadowAnimatorImpl {
        public ElevateToPressedTranslationZAnimation() {
            super();
        }

        @Override // com.google.android.material.floatingactionbutton.FloatingActionButtonImpl.ShadowAnimatorImpl
        /* renamed from: a */
        public float mo20709a() {
            FloatingActionButtonImpl floatingActionButtonImpl = FloatingActionButtonImpl.this;
            return floatingActionButtonImpl.f22905o + floatingActionButtonImpl.f22907q;
        }
    }

    /* loaded from: classes.dex */
    interface InternalTransformationCallback {
        /* renamed from: a */
        void mo20713a();

        /* renamed from: b */
        void mo20712b();
    }

    /* loaded from: classes.dex */
    interface InternalVisibilityChangedListener {
        /* renamed from: a */
        void mo20711a();

        /* renamed from: b */
        void mo20710b();
    }

    /* loaded from: classes.dex */
    private class ResetElevationAnimation extends ShadowAnimatorImpl {
        public ResetElevationAnimation() {
            super();
        }

        @Override // com.google.android.material.floatingactionbutton.FloatingActionButtonImpl.ShadowAnimatorImpl
        /* renamed from: a */
        public float mo20709a() {
            return FloatingActionButtonImpl.this.f22905o;
        }
    }

    /* loaded from: classes.dex */
    private abstract class ShadowAnimatorImpl extends AnimatorListenerAdapter implements ValueAnimator.AnimatorUpdateListener {

        /* renamed from: a */
        public boolean f22923a;

        /* renamed from: b */
        public float f22924b;

        /* renamed from: c */
        public float f22925c;

        public ShadowAnimatorImpl() {
        }

        /* renamed from: a */
        public abstract float mo20709a();

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            FloatingActionButtonImpl.this.m20732e((int) this.f22925c);
            this.f22923a = false;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(@NonNull ValueAnimator valueAnimator) {
            if (!this.f22923a) {
                MaterialShapeDrawable materialShapeDrawable = FloatingActionButtonImpl.this.f22899i;
                this.f22924b = materialShapeDrawable == null ? 0.0f : materialShapeDrawable.m20165g();
                this.f22925c = mo20709a();
                this.f22923a = true;
            }
            FloatingActionButtonImpl floatingActionButtonImpl = FloatingActionButtonImpl.this;
            float f = this.f22924b;
            floatingActionButtonImpl.m20732e((int) (f + ((this.f22925c - f) * valueAnimator.getAnimatedFraction())));
        }
    }

    public FloatingActionButtonImpl(FloatingActionButton floatingActionButton, ShadowViewDelegate shadowViewDelegate) {
        this.f22891F = floatingActionButton;
        this.f22892G = shadowViewDelegate;
        this.f22909s.m20527a(f22880b, m20750a((ShadowAnimatorImpl) new ElevateToPressedTranslationZAnimation()));
        this.f22909s.m20527a(f22881c, m20750a((ShadowAnimatorImpl) new ElevateToHoveredFocusedTranslationZAnimation()));
        this.f22909s.m20527a(f22882d, m20750a((ShadowAnimatorImpl) new ElevateToHoveredFocusedTranslationZAnimation()));
        this.f22909s.m20527a(f22883e, m20750a((ShadowAnimatorImpl) new ElevateToHoveredFocusedTranslationZAnimation()));
        this.f22909s.m20527a(f22884f, m20750a((ShadowAnimatorImpl) new ResetElevationAnimation()));
        this.f22909s.m20527a(f22885g, m20750a((ShadowAnimatorImpl) new DisabledElevationAnimation()));
        this.f22915y = this.f22891F.getRotation();
    }

    /* renamed from: A */
    public final void m20763A() {
        m20735c(this.f22916z);
    }

    /* renamed from: B */
    public final void m20762B() {
        Rect rect = this.f22893H;
        mo20703a(rect);
        m20740b(rect);
        this.f22892G.mo20217a(rect.left, rect.top, rect.right, rect.bottom);
    }

    /* renamed from: b */
    public void m20742b(int i) {
        this.f22908r = i;
    }

    /* renamed from: c */
    public final void m20735c(float f) {
        this.f22916z = f;
        Matrix matrix = this.f22896K;
        m20760a(f, matrix);
        this.f22891F.setImageMatrix(matrix);
    }

    /* renamed from: d */
    public final void m20733d(float f) {
        if (this.f22907q != f) {
            this.f22907q = f;
            mo20706a(this.f22905o, this.f22906p, this.f22907q);
        }
    }

    /* renamed from: e */
    public float mo20700e() {
        return this.f22905o;
    }

    /* renamed from: f */
    public boolean m20731f() {
        return this.f22903m;
    }

    @Nullable
    /* renamed from: g */
    public final MotionSpec m20730g() {
        return this.f22914x;
    }

    /* renamed from: h */
    public float m20729h() {
        return this.f22906p;
    }

    @NonNull
    /* renamed from: i */
    public final ViewTreeObserver.OnPreDrawListener m20728i() {
        if (this.f22897L == null) {
            this.f22897L = new ViewTreeObserver.OnPreDrawListener() { // from class: com.google.android.material.floatingactionbutton.FloatingActionButtonImpl.5
                @Override // android.view.ViewTreeObserver.OnPreDrawListener
                public boolean onPreDraw() {
                    FloatingActionButtonImpl.this.m20720s();
                    return true;
                }
            };
        }
        return this.f22897L;
    }

    /* renamed from: j */
    public float m20727j() {
        return this.f22907q;
    }

    @Nullable
    /* renamed from: k */
    public final ShapeAppearanceModel m20726k() {
        return this.f22898h;
    }

    @Nullable
    /* renamed from: l */
    public final MotionSpec m20725l() {
        return this.f22913w;
    }

    /* renamed from: m */
    public boolean m20724m() {
        return this.f22891F.getVisibility() == 0 ? this.f22887B == 1 : this.f22887B != 2;
    }

    /* renamed from: n */
    public boolean m20723n() {
        return this.f22891F.getVisibility() != 0 ? this.f22887B == 2 : this.f22887B != 1;
    }

    /* renamed from: o */
    public void mo20699o() {
        this.f22909s.m20526b();
    }

    /* renamed from: p */
    public void m20722p() {
        MaterialShapeDrawable materialShapeDrawable = this.f22899i;
        if (materialShapeDrawable != null) {
            MaterialShapeUtils.m20141a(this.f22891F, materialShapeDrawable);
        }
        if (mo20697v()) {
            this.f22891F.getViewTreeObserver().addOnPreDrawListener(m20728i());
        }
    }

    /* renamed from: q */
    public void mo20698q() {
    }

    /* renamed from: r */
    public void m20721r() {
        ViewTreeObserver viewTreeObserver = this.f22891F.getViewTreeObserver();
        ViewTreeObserver.OnPreDrawListener onPreDrawListener = this.f22897L;
        if (onPreDrawListener != null) {
            viewTreeObserver.removeOnPreDrawListener(onPreDrawListener);
            this.f22897L = null;
        }
    }

    /* renamed from: s */
    public void m20720s() {
        float rotation = this.f22891F.getRotation();
        if (this.f22915y != rotation) {
            this.f22915y = rotation;
            mo20695z();
        }
    }

    /* renamed from: t */
    public void m20719t() {
        ArrayList<InternalTransformationCallback> arrayList = this.f22890E;
        if (arrayList != null) {
            Iterator<InternalTransformationCallback> it = arrayList.iterator();
            while (it.hasNext()) {
                it.next().mo20712b();
            }
        }
    }

    /* renamed from: u */
    public void m20718u() {
        ArrayList<InternalTransformationCallback> arrayList = this.f22890E;
        if (arrayList != null) {
            Iterator<InternalTransformationCallback> it = arrayList.iterator();
            while (it.hasNext()) {
                it.next().mo20713a();
            }
        }
    }

    /* renamed from: v */
    public boolean mo20697v() {
        return true;
    }

    /* renamed from: w */
    public boolean mo20696w() {
        return true;
    }

    /* renamed from: x */
    public final boolean m20717x() {
        return ViewCompat.m39666K(this.f22891F) && !this.f22891F.isInEditMode();
    }

    /* renamed from: y */
    public final boolean m20716y() {
        return !this.f22903m || this.f22891F.getSizeDimension() >= this.f22908r;
    }

    /* renamed from: z */
    public void mo20695z() {
        if (Build.VERSION.SDK_INT == 19) {
            if (this.f22915y % 90.0f != 0.0f) {
                if (this.f22891F.getLayerType() != 1) {
                    this.f22891F.setLayerType(1, null);
                }
            } else if (this.f22891F.getLayerType() != 0) {
                this.f22891F.setLayerType(0, null);
            }
        }
        MaterialShapeDrawable materialShapeDrawable = this.f22899i;
        if (materialShapeDrawable != null) {
            materialShapeDrawable.m20177c((int) this.f22915y);
        }
    }

    /* renamed from: b */
    public void mo20701b(@Nullable ColorStateList colorStateList) {
        Drawable drawable = this.f22900j;
        if (drawable != null) {
            DrawableCompat.m39966a(drawable, RippleUtils.m20228b(colorStateList));
        }
    }

    /* renamed from: e */
    public void m20732e(float f) {
        MaterialShapeDrawable materialShapeDrawable = this.f22899i;
        if (materialShapeDrawable != null) {
            materialShapeDrawable.m20185b(f);
        }
    }

    /* renamed from: a */
    public void mo20704a(ColorStateList colorStateList, @Nullable PorterDuff.Mode mode, ColorStateList colorStateList2, int i) {
        this.f22899i = mo20708a();
        this.f22899i.setTintList(colorStateList);
        if (mode != null) {
            this.f22899i.setTintMode(mode);
        }
        this.f22899i.m20184b(-12303292);
        this.f22899i.m20202a(this.f22891F.getContext());
        RippleDrawableCompat rippleDrawableCompat = new RippleDrawableCompat(this.f22899i.getShapeAppearanceModel());
        rippleDrawableCompat.setTintList(RippleUtils.m20228b(colorStateList2));
        this.f22900j = rippleDrawableCompat;
        MaterialShapeDrawable materialShapeDrawable = this.f22899i;
        Preconditions.m39784a(materialShapeDrawable);
        this.f22902l = new LayerDrawable(new Drawable[]{materialShapeDrawable, rippleDrawableCompat});
    }

    /* renamed from: d */
    public final MotionSpec m20734d() {
        if (this.f22910t == null) {
            this.f22910t = MotionSpec.m21817a(this.f22891F.getContext(), C3162R.animator.design_fab_show_motion_spec);
        }
        MotionSpec motionSpec = this.f22910t;
        Preconditions.m39784a(motionSpec);
        return motionSpec;
    }

    /* renamed from: b */
    public final void m20743b(float f) {
        if (this.f22906p != f) {
            this.f22906p = f;
            mo20706a(this.f22905o, this.f22906p, this.f22907q);
        }
    }

    /* renamed from: c */
    public final MotionSpec m20736c() {
        if (this.f22911u == null) {
            this.f22911u = MotionSpec.m21817a(this.f22891F.getContext(), C3162R.animator.design_fab_hide_motion_spec);
        }
        MotionSpec motionSpec = this.f22911u;
        Preconditions.m39784a(motionSpec);
        return motionSpec;
    }

    /* renamed from: b */
    public final void m20739b(@Nullable MotionSpec motionSpec) {
        this.f22913w = motionSpec;
    }

    /* renamed from: b */
    public void m20737b(boolean z) {
        this.f22904n = z;
        m20762B();
    }

    /* renamed from: b */
    public void m20741b(@NonNull Animator.AnimatorListener animatorListener) {
        if (this.f22888C == null) {
            this.f22888C = new ArrayList<>();
        }
        this.f22888C.add(animatorListener);
    }

    /* renamed from: b */
    public void m20738b(@Nullable final InternalVisibilityChangedListener internalVisibilityChangedListener, final boolean z) {
        if (!m20723n()) {
            Animator animator = this.f22912v;
            if (animator != null) {
                animator.cancel();
            }
            if (m20717x()) {
                if (this.f22891F.getVisibility() != 0) {
                    this.f22891F.setAlpha(0.0f);
                    this.f22891F.setScaleY(0.0f);
                    this.f22891F.setScaleX(0.0f);
                    m20735c(0.0f);
                }
                MotionSpec motionSpec = this.f22913w;
                if (motionSpec == null) {
                    motionSpec = m20734d();
                }
                AnimatorSet a = m20753a(motionSpec, 1.0f, 1.0f, 1.0f);
                a.addListener(new AnimatorListenerAdapter() { // from class: com.google.android.material.floatingactionbutton.FloatingActionButtonImpl.2
                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public void onAnimationEnd(Animator animator2) {
                        FloatingActionButtonImpl.this.f22887B = 0;
                        FloatingActionButtonImpl.this.f22912v = null;
                        InternalVisibilityChangedListener internalVisibilityChangedListener2 = internalVisibilityChangedListener;
                        if (internalVisibilityChangedListener2 != null) {
                            internalVisibilityChangedListener2.mo20711a();
                        }
                    }

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public void onAnimationStart(Animator animator2) {
                        FloatingActionButtonImpl.this.f22891F.m20470a(0, z);
                        FloatingActionButtonImpl.this.f22887B = 2;
                        FloatingActionButtonImpl.this.f22912v = animator2;
                    }
                });
                ArrayList<Animator.AnimatorListener> arrayList = this.f22888C;
                if (arrayList != null) {
                    Iterator<Animator.AnimatorListener> it = arrayList.iterator();
                    while (it.hasNext()) {
                        a.addListener(it.next());
                    }
                }
                a.start();
                return;
            }
            this.f22891F.m20470a(0, z);
            this.f22891F.setAlpha(1.0f);
            this.f22891F.setScaleY(1.0f);
            this.f22891F.setScaleX(1.0f);
            m20735c(1.0f);
            if (internalVisibilityChangedListener != null) {
                internalVisibilityChangedListener.mo20711a();
            }
        }
    }

    /* renamed from: a */
    public void m20756a(@Nullable ColorStateList colorStateList) {
        MaterialShapeDrawable materialShapeDrawable = this.f22899i;
        if (materialShapeDrawable != null) {
            materialShapeDrawable.setTintList(colorStateList);
        }
        BorderDrawable borderDrawable = this.f22901k;
        if (borderDrawable != null) {
            borderDrawable.m20842a(colorStateList);
        }
    }

    /* renamed from: a */
    public void m20755a(@Nullable PorterDuff.Mode mode) {
        MaterialShapeDrawable materialShapeDrawable = this.f22899i;
        if (materialShapeDrawable != null) {
            materialShapeDrawable.setTintMode(mode);
        }
    }

    /* renamed from: a */
    public final void m20761a(float f) {
        if (this.f22905o != f) {
            this.f22905o = f;
            mo20706a(this.f22905o, this.f22906p, this.f22907q);
        }
    }

    /* renamed from: a */
    public final void m20759a(int i) {
        if (this.f22886A != i) {
            this.f22886A = i;
            m20763A();
        }
    }

    /* renamed from: a */
    public final void m20760a(float f, @NonNull Matrix matrix) {
        matrix.reset();
        Drawable drawable = this.f22891F.getDrawable();
        if (drawable != null && this.f22886A != 0) {
            RectF rectF = this.f22894I;
            RectF rectF2 = this.f22895J;
            rectF.set(0.0f, 0.0f, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
            int i = this.f22886A;
            rectF2.set(0.0f, 0.0f, i, i);
            matrix.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.CENTER);
            int i2 = this.f22886A;
            matrix.postScale(f, f, i2 / 2.0f, i2 / 2.0f);
        }
    }

    /* renamed from: a */
    public final void m20746a(@NonNull ShapeAppearanceModel shapeAppearanceModel) {
        this.f22898h = shapeAppearanceModel;
        MaterialShapeDrawable materialShapeDrawable = this.f22899i;
        if (materialShapeDrawable != null) {
            materialShapeDrawable.setShapeAppearanceModel(shapeAppearanceModel);
        }
        Drawable drawable = this.f22900j;
        if (drawable instanceof Shapeable) {
            ((Shapeable) drawable).setShapeAppearanceModel(shapeAppearanceModel);
        }
        BorderDrawable borderDrawable = this.f22901k;
        if (borderDrawable != null) {
            borderDrawable.m20841a(shapeAppearanceModel);
        }
    }

    @Nullable
    /* renamed from: b */
    public final Drawable m20744b() {
        return this.f22902l;
    }

    /* renamed from: b */
    public void m20740b(@NonNull Rect rect) {
        Preconditions.m39783a(this.f22902l, "Didn't initialize content background");
        if (mo20696w()) {
            this.f22892G.mo20216a(new InsetDrawable(this.f22902l, rect.left, rect.top, rect.right, rect.bottom));
            return;
        }
        this.f22892G.mo20216a(this.f22902l);
    }

    /* renamed from: a */
    public final void m20754a(@Nullable MotionSpec motionSpec) {
        this.f22914x = motionSpec;
    }

    /* renamed from: a */
    public void m20745a(boolean z) {
        this.f22903m = z;
    }

    /* renamed from: a */
    public void mo20706a(float f, float f2, float f3) {
        m20762B();
        m20732e(f);
    }

    /* renamed from: a */
    public void mo20702a(int[] iArr) {
        this.f22909s.m20528a(iArr);
    }

    /* renamed from: a */
    public void m20758a(@NonNull Animator.AnimatorListener animatorListener) {
        if (this.f22889D == null) {
            this.f22889D = new ArrayList<>();
        }
        this.f22889D.add(animatorListener);
    }

    /* renamed from: a */
    public void m20751a(@Nullable final InternalVisibilityChangedListener internalVisibilityChangedListener, final boolean z) {
        if (!m20724m()) {
            Animator animator = this.f22912v;
            if (animator != null) {
                animator.cancel();
            }
            if (m20717x()) {
                MotionSpec motionSpec = this.f22914x;
                if (motionSpec == null) {
                    motionSpec = m20736c();
                }
                AnimatorSet a = m20753a(motionSpec, 0.0f, 0.0f, 0.0f);
                a.addListener(new AnimatorListenerAdapter() { // from class: com.google.android.material.floatingactionbutton.FloatingActionButtonImpl.1

                    /* renamed from: a */
                    public boolean f22917a;

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public void onAnimationCancel(Animator animator2) {
                        this.f22917a = true;
                    }

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public void onAnimationEnd(Animator animator2) {
                        FloatingActionButtonImpl.this.f22887B = 0;
                        FloatingActionButtonImpl.this.f22912v = null;
                        if (!this.f22917a) {
                            FloatingActionButtonImpl.this.f22891F.m20470a(z ? 8 : 4, z);
                            InternalVisibilityChangedListener internalVisibilityChangedListener2 = internalVisibilityChangedListener;
                            if (internalVisibilityChangedListener2 != null) {
                                internalVisibilityChangedListener2.mo20710b();
                            }
                        }
                    }

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public void onAnimationStart(Animator animator2) {
                        FloatingActionButtonImpl.this.f22891F.m20470a(0, z);
                        FloatingActionButtonImpl.this.f22887B = 1;
                        FloatingActionButtonImpl.this.f22912v = animator2;
                        this.f22917a = false;
                    }
                });
                ArrayList<Animator.AnimatorListener> arrayList = this.f22889D;
                if (arrayList != null) {
                    Iterator<Animator.AnimatorListener> it = arrayList.iterator();
                    while (it.hasNext()) {
                        a.addListener(it.next());
                    }
                }
                a.start();
                return;
            }
            this.f22891F.m20470a(z ? 8 : 4, z);
            if (internalVisibilityChangedListener != null) {
                internalVisibilityChangedListener.mo20710b();
            }
        }
    }

    @NonNull
    /* renamed from: a */
    public final AnimatorSet m20753a(@NonNull MotionSpec motionSpec, float f, float f2, float f3) {
        ArrayList arrayList = new ArrayList();
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.f22891F, View.ALPHA, f);
        motionSpec.m21808b("opacity").m21804a((Animator) ofFloat);
        arrayList.add(ofFloat);
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this.f22891F, View.SCALE_X, f2);
        motionSpec.m21808b("scale").m21804a((Animator) ofFloat2);
        m20757a(ofFloat2);
        arrayList.add(ofFloat2);
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(this.f22891F, View.SCALE_Y, f2);
        motionSpec.m21808b("scale").m21804a((Animator) ofFloat3);
        m20757a(ofFloat3);
        arrayList.add(ofFloat3);
        m20760a(f3, this.f22896K);
        ObjectAnimator ofObject = ObjectAnimator.ofObject(this.f22891F, new ImageMatrixProperty(), new MatrixEvaluator() { // from class: com.google.android.material.floatingactionbutton.FloatingActionButtonImpl.3
            @Override // com.google.android.material.animation.MatrixEvaluator
            /* renamed from: a */
            public Matrix evaluate(float f4, @NonNull Matrix matrix, @NonNull Matrix matrix2) {
                FloatingActionButtonImpl.this.f22916z = f4;
                return super.evaluate(f4, matrix, matrix2);
            }
        }, new Matrix(this.f22896K));
        motionSpec.m21808b("iconScale").m21804a((Animator) ofObject);
        arrayList.add(ofObject);
        AnimatorSet animatorSet = new AnimatorSet();
        AnimatorSetCompat.m21827a(animatorSet, arrayList);
        return animatorSet;
    }

    /* renamed from: a */
    public final void m20757a(ObjectAnimator objectAnimator) {
        if (Build.VERSION.SDK_INT == 26) {
            objectAnimator.setEvaluator(new TypeEvaluator<Float>() { // from class: com.google.android.material.floatingactionbutton.FloatingActionButtonImpl.4

                /* renamed from: a */
                public FloatEvaluator f22922a = new FloatEvaluator();

                /* renamed from: a */
                public Float evaluate(float f, Float f2, Float f3) {
                    float floatValue = this.f22922a.evaluate(f, (Number) f2, (Number) f3).floatValue();
                    if (floatValue < 0.1f) {
                        floatValue = 0.0f;
                    }
                    return Float.valueOf(floatValue);
                }
            });
        }
    }

    /* renamed from: a */
    public void m20752a(@NonNull InternalTransformationCallback internalTransformationCallback) {
        if (this.f22890E == null) {
            this.f22890E = new ArrayList<>();
        }
        this.f22890E.add(internalTransformationCallback);
    }

    /* renamed from: a */
    public void mo20703a(@NonNull Rect rect) {
        int sizeDimension = this.f22903m ? (this.f22908r - this.f22891F.getSizeDimension()) / 2 : 0;
        float e = this.f22904n ? mo20700e() + this.f22907q : 0.0f;
        int max = Math.max(sizeDimension, (int) Math.ceil(e));
        int max2 = Math.max(sizeDimension, (int) Math.ceil(e * 1.5f));
        rect.set(max, max2, max, max2);
    }

    /* renamed from: a */
    public MaterialShapeDrawable mo20708a() {
        ShapeAppearanceModel shapeAppearanceModel = this.f22898h;
        Preconditions.m39784a(shapeAppearanceModel);
        return new MaterialShapeDrawable(shapeAppearanceModel);
    }

    @NonNull
    /* renamed from: a */
    public final ValueAnimator m20750a(@NonNull ShadowAnimatorImpl shadowAnimatorImpl) {
        ValueAnimator valueAnimator = new ValueAnimator();
        valueAnimator.setInterpolator(f22879a);
        valueAnimator.setDuration(100L);
        valueAnimator.addListener(shadowAnimatorImpl);
        valueAnimator.addUpdateListener(shadowAnimatorImpl);
        valueAnimator.setFloatValues(0.0f, 1.0f);
        return valueAnimator;
    }
}
