package com.google.android.material.progressindicator;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.util.Property;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.interpolator.view.animation.FastOutSlowInInterpolator;
import androidx.vectordrawable.graphics.drawable.Animatable2Compat;
import com.google.android.material.color.MaterialColors;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class LinearIndeterminateContiguousAnimatorDelegate extends IndeterminateAnimatorDelegate<ObjectAnimator> {

    /* renamed from: d */
    public static final Property<LinearIndeterminateContiguousAnimatorDelegate, Float> f23267d = new Property<LinearIndeterminateContiguousAnimatorDelegate, Float>(Float.class, "animationFraction") { // from class: com.google.android.material.progressindicator.LinearIndeterminateContiguousAnimatorDelegate.2
        /* renamed from: a */
        public Float get(LinearIndeterminateContiguousAnimatorDelegate linearIndeterminateContiguousAnimatorDelegate) {
            return Float.valueOf(linearIndeterminateContiguousAnimatorDelegate.m20297f());
        }

        /* renamed from: a */
        public void set(LinearIndeterminateContiguousAnimatorDelegate linearIndeterminateContiguousAnimatorDelegate, Float f) {
            linearIndeterminateContiguousAnimatorDelegate.m20304a(f.floatValue());
        }
    };

    /* renamed from: e */
    public ObjectAnimator f23268e;

    /* renamed from: g */
    public final BaseProgressIndicatorSpec f23270g;

    /* renamed from: i */
    public boolean f23272i;

    /* renamed from: j */
    public float f23273j;

    /* renamed from: h */
    public int f23271h = 1;

    /* renamed from: f */
    public FastOutSlowInInterpolator f23269f = new FastOutSlowInInterpolator();

    public LinearIndeterminateContiguousAnimatorDelegate(@NonNull LinearProgressIndicatorSpec linearProgressIndicatorSpec) {
        super(3);
        this.f23270g = linearProgressIndicatorSpec;
    }

    @Override // com.google.android.material.progressindicator.IndeterminateAnimatorDelegate
    /* renamed from: a */
    public void mo20288a(@Nullable Animatable2Compat.AnimationCallback animationCallback) {
    }

    @Override // com.google.android.material.progressindicator.IndeterminateAnimatorDelegate
    /* renamed from: c */
    public void mo20281c() {
    }

    @Override // com.google.android.material.progressindicator.IndeterminateAnimatorDelegate
    /* renamed from: d */
    public void mo20279d() {
        m20296g();
        m20294i();
        this.f23268e.start();
    }

    @Override // com.google.android.material.progressindicator.IndeterminateAnimatorDelegate
    /* renamed from: e */
    public void mo20277e() {
    }

    /* renamed from: f */
    public final float m20297f() {
        return this.f23273j;
    }

    /* renamed from: g */
    public final void m20296g() {
        if (this.f23268e == null) {
            this.f23268e = ObjectAnimator.ofFloat(this, f23267d, 0.0f, 1.0f);
            this.f23268e.setDuration(333L);
            this.f23268e.setInterpolator(null);
            this.f23268e.setRepeatCount(-1);
            this.f23268e.addListener(new AnimatorListenerAdapter() { // from class: com.google.android.material.progressindicator.LinearIndeterminateContiguousAnimatorDelegate.1
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationRepeat(Animator animator) {
                    super.onAnimationRepeat(animator);
                    LinearIndeterminateContiguousAnimatorDelegate linearIndeterminateContiguousAnimatorDelegate = LinearIndeterminateContiguousAnimatorDelegate.this;
                    linearIndeterminateContiguousAnimatorDelegate.f23271h = (linearIndeterminateContiguousAnimatorDelegate.f23271h + 1) % LinearIndeterminateContiguousAnimatorDelegate.this.f23270g.f23211c.length;
                    LinearIndeterminateContiguousAnimatorDelegate.this.f23272i = true;
                }
            });
        }
    }

    /* renamed from: h */
    public final void m20295h() {
        if (this.f23272i && this.f23260b[3] < 1.0f) {
            int[] iArr = this.f23261c;
            iArr[2] = iArr[1];
            iArr[1] = iArr[0];
            iArr[0] = MaterialColors.m21060a(this.f23270g.f23211c[this.f23271h], this.f23259a.getAlpha());
            this.f23272i = false;
        }
    }

    @VisibleForTesting
    /* renamed from: i */
    public void m20294i() {
        this.f23272i = true;
        this.f23271h = 1;
        Arrays.fill(this.f23261c, MaterialColors.m21060a(this.f23270g.f23211c[0], this.f23259a.getAlpha()));
    }

    @Override // com.google.android.material.progressindicator.IndeterminateAnimatorDelegate
    /* renamed from: b */
    public void mo20284b() {
        m20294i();
    }

    @Override // com.google.android.material.progressindicator.IndeterminateAnimatorDelegate
    /* renamed from: a */
    public void mo20291a() {
        ObjectAnimator objectAnimator = this.f23268e;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
    }

    /* renamed from: a */
    public final void m20303a(int i) {
        this.f23260b[0] = 0.0f;
        float a = m20319a(i, 0, 667);
        float[] fArr = this.f23260b;
        float interpolation = this.f23269f.getInterpolation(a);
        fArr[2] = interpolation;
        fArr[1] = interpolation;
        float[] fArr2 = this.f23260b;
        float interpolation2 = this.f23269f.getInterpolation(a + 0.49925038f);
        fArr2[4] = interpolation2;
        fArr2[3] = interpolation2;
        this.f23260b[5] = 1.0f;
    }

    @VisibleForTesting
    /* renamed from: a */
    public void m20304a(float f) {
        this.f23273j = f;
        m20303a((int) (this.f23273j * 333.0f));
        m20295h();
        this.f23259a.invalidateSelf();
    }
}
