package com.google.android.material.progressindicator;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.util.Property;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import androidx.interpolator.view.animation.FastOutSlowInInterpolator;
import androidx.vectordrawable.graphics.drawable.Animatable2Compat;
import com.google.android.material.animation.ArgbEvaluatorCompat;
import com.google.android.material.color.MaterialColors;

/* loaded from: classes.dex */
public final class CircularIndeterminateAnimatorDelegate extends IndeterminateAnimatorDelegate<ObjectAnimator> {

    /* renamed from: d */
    public static final int[] f23219d = {0, 1350, 2700, 4050};

    /* renamed from: e */
    public static final int[] f23220e = {667, 2017, 3367, 4717};

    /* renamed from: f */
    public static final int[] f23221f = {1000, 2350, 3700, 5050};

    /* renamed from: g */
    public static final Property<CircularIndeterminateAnimatorDelegate, Float> f23222g = new Property<CircularIndeterminateAnimatorDelegate, Float>(Float.class, "animationFraction") { // from class: com.google.android.material.progressindicator.CircularIndeterminateAnimatorDelegate.3
        /* renamed from: a */
        public Float get(CircularIndeterminateAnimatorDelegate circularIndeterminateAnimatorDelegate) {
            return Float.valueOf(circularIndeterminateAnimatorDelegate.m20362f());
        }

        /* renamed from: a */
        public void set(CircularIndeterminateAnimatorDelegate circularIndeterminateAnimatorDelegate, Float f) {
            circularIndeterminateAnimatorDelegate.m20372a(f.floatValue());
        }
    };

    /* renamed from: h */
    public static final Property<CircularIndeterminateAnimatorDelegate, Float> f23223h = new Property<CircularIndeterminateAnimatorDelegate, Float>(Float.class, "completeEndFraction") { // from class: com.google.android.material.progressindicator.CircularIndeterminateAnimatorDelegate.4
        /* renamed from: a */
        public Float get(CircularIndeterminateAnimatorDelegate circularIndeterminateAnimatorDelegate) {
            return Float.valueOf(circularIndeterminateAnimatorDelegate.m20361g());
        }

        /* renamed from: a */
        public void set(CircularIndeterminateAnimatorDelegate circularIndeterminateAnimatorDelegate, Float f) {
            circularIndeterminateAnimatorDelegate.m20367b(f.floatValue());
        }
    };

    /* renamed from: i */
    public ObjectAnimator f23224i;

    /* renamed from: j */
    public ObjectAnimator f23225j;

    /* renamed from: l */
    public final BaseProgressIndicatorSpec f23227l;

    /* renamed from: n */
    public float f23229n;

    /* renamed from: o */
    public float f23230o;

    /* renamed from: m */
    public int f23228m = 0;

    /* renamed from: p */
    public Animatable2Compat.AnimationCallback f23231p = null;

    /* renamed from: k */
    public final FastOutSlowInInterpolator f23226k = new FastOutSlowInInterpolator();

    public CircularIndeterminateAnimatorDelegate(@NonNull CircularProgressIndicatorSpec circularProgressIndicatorSpec) {
        super(1);
        this.f23227l = circularProgressIndicatorSpec;
    }

    @Override // com.google.android.material.progressindicator.IndeterminateAnimatorDelegate
    /* renamed from: e */
    public void mo20277e() {
        this.f23231p = null;
    }

    /* renamed from: f */
    public final float m20362f() {
        return this.f23229n;
    }

    /* renamed from: g */
    public final float m20361g() {
        return this.f23230o;
    }

    /* renamed from: h */
    public final void m20360h() {
        if (this.f23224i == null) {
            this.f23224i = ObjectAnimator.ofFloat(this, f23222g, 0.0f, 1.0f);
            this.f23224i.setDuration(5400L);
            this.f23224i.setInterpolator(null);
            this.f23224i.setRepeatCount(-1);
            this.f23224i.addListener(new AnimatorListenerAdapter() { // from class: com.google.android.material.progressindicator.CircularIndeterminateAnimatorDelegate.1
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationRepeat(Animator animator) {
                    super.onAnimationRepeat(animator);
                    CircularIndeterminateAnimatorDelegate circularIndeterminateAnimatorDelegate = CircularIndeterminateAnimatorDelegate.this;
                    circularIndeterminateAnimatorDelegate.f23228m = (circularIndeterminateAnimatorDelegate.f23228m + 4) % CircularIndeterminateAnimatorDelegate.this.f23227l.f23211c.length;
                }
            });
        }
        if (this.f23225j == null) {
            this.f23225j = ObjectAnimator.ofFloat(this, f23223h, 0.0f, 1.0f);
            this.f23225j.setDuration(333L);
            this.f23225j.setInterpolator(this.f23226k);
            this.f23225j.addListener(new AnimatorListenerAdapter() { // from class: com.google.android.material.progressindicator.CircularIndeterminateAnimatorDelegate.2
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    super.onAnimationEnd(animator);
                    CircularIndeterminateAnimatorDelegate.this.mo20291a();
                    CircularIndeterminateAnimatorDelegate circularIndeterminateAnimatorDelegate = CircularIndeterminateAnimatorDelegate.this;
                    circularIndeterminateAnimatorDelegate.f23231p.mo20379a(circularIndeterminateAnimatorDelegate.f23259a);
                }
            });
        }
    }

    @VisibleForTesting
    /* renamed from: i */
    public void m20359i() {
        this.f23228m = 0;
        this.f23261c[0] = MaterialColors.m21060a(this.f23227l.f23211c[0], this.f23259a.getAlpha());
        this.f23230o = 0.0f;
    }

    @Override // com.google.android.material.progressindicator.IndeterminateAnimatorDelegate
    /* renamed from: b */
    public void mo20284b() {
        m20359i();
    }

    @Override // com.google.android.material.progressindicator.IndeterminateAnimatorDelegate
    /* renamed from: c */
    public void mo20281c() {
        if (!this.f23225j.isRunning()) {
            if (this.f23259a.isVisible()) {
                this.f23225j.start();
            } else {
                mo20291a();
            }
        }
    }

    @Override // com.google.android.material.progressindicator.IndeterminateAnimatorDelegate
    /* renamed from: d */
    public void mo20279d() {
        m20360h();
        m20359i();
        this.f23224i.start();
    }

    /* renamed from: b */
    public final void m20366b(int i) {
        float[] fArr = this.f23260b;
        float f = this.f23229n;
        fArr[0] = (f * 1520.0f) - 20.0f;
        fArr[1] = f * 1520.0f;
        for (int i2 = 0; i2 < 4; i2++) {
            float a = m20319a(i, f23219d[i2], 667);
            float[] fArr2 = this.f23260b;
            fArr2[1] = fArr2[1] + (this.f23226k.getInterpolation(a) * 250.0f);
            float a2 = m20319a(i, f23220e[i2], 667);
            float[] fArr3 = this.f23260b;
            fArr3[0] = fArr3[0] + (this.f23226k.getInterpolation(a2) * 250.0f);
        }
        float[] fArr4 = this.f23260b;
        fArr4[0] = fArr4[0] + ((fArr4[1] - fArr4[0]) * this.f23230o);
        fArr4[0] = fArr4[0] / 360.0f;
        fArr4[1] = fArr4[1] / 360.0f;
    }

    @Override // com.google.android.material.progressindicator.IndeterminateAnimatorDelegate
    /* renamed from: a */
    public void mo20291a() {
        ObjectAnimator objectAnimator = this.f23224i;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
    }

    @Override // com.google.android.material.progressindicator.IndeterminateAnimatorDelegate
    /* renamed from: a */
    public void mo20288a(@NonNull Animatable2Compat.AnimationCallback animationCallback) {
        this.f23231p = animationCallback;
    }

    /* renamed from: a */
    public final void m20371a(int i) {
        for (int i2 = 0; i2 < 4; i2++) {
            float a = m20319a(i, f23221f[i2], 333);
            if (a >= 0.0f && a <= 1.0f) {
                int i3 = i2 + this.f23228m;
                int[] iArr = this.f23227l.f23211c;
                int length = i3 % iArr.length;
                int a2 = MaterialColors.m21060a(iArr[length], this.f23259a.getAlpha());
                int a3 = MaterialColors.m21060a(this.f23227l.f23211c[(length + 1) % iArr.length], this.f23259a.getAlpha());
                this.f23261c[0] = ArgbEvaluatorCompat.m21826a().evaluate(this.f23226k.getInterpolation(a), Integer.valueOf(a2), Integer.valueOf(a3)).intValue();
                return;
            }
        }
    }

    /* renamed from: b */
    public final void m20367b(float f) {
        this.f23230o = f;
    }

    @VisibleForTesting
    /* renamed from: a */
    public void m20372a(float f) {
        this.f23229n = f;
        int i = (int) (this.f23229n * 5400.0f);
        m20366b(i);
        m20371a(i);
        this.f23259a.invalidateSelf();
    }
}
