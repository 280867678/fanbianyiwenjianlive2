package com.google.android.material.progressindicator;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.Property;
import android.view.animation.Interpolator;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import androidx.vectordrawable.graphics.drawable.Animatable2Compat;
import androidx.vectordrawable.graphics.drawable.AnimationUtilsCompat;
import com.google.android.material.C3162R;
import com.google.android.material.color.MaterialColors;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class LinearIndeterminateDisjointAnimatorDelegate extends IndeterminateAnimatorDelegate<ObjectAnimator> {

    /* renamed from: d */
    public static final int[] f23274d = {533, 567, 850, 750};

    /* renamed from: e */
    public static final int[] f23275e = {1267, 1000, 333, 0};

    /* renamed from: f */
    public static final Property<LinearIndeterminateDisjointAnimatorDelegate, Float> f23276f = new Property<LinearIndeterminateDisjointAnimatorDelegate, Float>(Float.class, "animationFraction") { // from class: com.google.android.material.progressindicator.LinearIndeterminateDisjointAnimatorDelegate.2
        /* renamed from: a */
        public Float get(LinearIndeterminateDisjointAnimatorDelegate linearIndeterminateDisjointAnimatorDelegate) {
            return Float.valueOf(linearIndeterminateDisjointAnimatorDelegate.m20275f());
        }

        /* renamed from: a */
        public void set(LinearIndeterminateDisjointAnimatorDelegate linearIndeterminateDisjointAnimatorDelegate, Float f) {
            linearIndeterminateDisjointAnimatorDelegate.m20290a(f.floatValue());
        }
    };

    /* renamed from: g */
    public ObjectAnimator f23277g;

    /* renamed from: h */
    public final Interpolator[] f23278h;

    /* renamed from: i */
    public final BaseProgressIndicatorSpec f23279i;

    /* renamed from: k */
    public boolean f23281k;

    /* renamed from: l */
    public float f23282l;

    /* renamed from: m */
    public boolean f23283m;

    /* renamed from: j */
    public int f23280j = 0;

    /* renamed from: n */
    public Animatable2Compat.AnimationCallback f23284n = null;

    public LinearIndeterminateDisjointAnimatorDelegate(@NonNull Context context, @NonNull LinearProgressIndicatorSpec linearProgressIndicatorSpec) {
        super(2);
        this.f23279i = linearProgressIndicatorSpec;
        this.f23278h = new Interpolator[]{AnimationUtilsCompat.m36395a(context, C3162R.animator.linear_indeterminate_line1_head_interpolator), AnimationUtilsCompat.m36395a(context, C3162R.animator.linear_indeterminate_line1_tail_interpolator), AnimationUtilsCompat.m36395a(context, C3162R.animator.linear_indeterminate_line2_head_interpolator), AnimationUtilsCompat.m36395a(context, C3162R.animator.linear_indeterminate_line2_tail_interpolator)};
    }

    /* renamed from: f */
    public final float m20275f() {
        return this.f23282l;
    }

    /* renamed from: g */
    public final void m20274g() {
        if (this.f23277g == null) {
            this.f23277g = ObjectAnimator.ofFloat(this, f23276f, 0.0f, 1.0f);
            this.f23277g.setDuration(1800L);
            this.f23277g.setInterpolator(null);
            this.f23277g.setRepeatCount(-1);
            this.f23277g.addListener(new AnimatorListenerAdapter() { // from class: com.google.android.material.progressindicator.LinearIndeterminateDisjointAnimatorDelegate.1
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    super.onAnimationEnd(animator);
                    if (LinearIndeterminateDisjointAnimatorDelegate.this.f23283m) {
                        LinearIndeterminateDisjointAnimatorDelegate.this.f23277g.setRepeatCount(-1);
                        LinearIndeterminateDisjointAnimatorDelegate linearIndeterminateDisjointAnimatorDelegate = LinearIndeterminateDisjointAnimatorDelegate.this;
                        linearIndeterminateDisjointAnimatorDelegate.f23284n.mo20379a(linearIndeterminateDisjointAnimatorDelegate.f23259a);
                        LinearIndeterminateDisjointAnimatorDelegate.this.f23283m = false;
                    }
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationRepeat(Animator animator) {
                    super.onAnimationRepeat(animator);
                    LinearIndeterminateDisjointAnimatorDelegate linearIndeterminateDisjointAnimatorDelegate = LinearIndeterminateDisjointAnimatorDelegate.this;
                    linearIndeterminateDisjointAnimatorDelegate.f23280j = (linearIndeterminateDisjointAnimatorDelegate.f23280j + 1) % LinearIndeterminateDisjointAnimatorDelegate.this.f23279i.f23211c.length;
                    LinearIndeterminateDisjointAnimatorDelegate.this.f23281k = true;
                }
            });
        }
    }

    /* renamed from: h */
    public final void m20273h() {
        if (this.f23281k) {
            Arrays.fill(this.f23261c, MaterialColors.m21060a(this.f23279i.f23211c[this.f23280j], this.f23259a.getAlpha()));
            this.f23281k = false;
        }
    }

    @VisibleForTesting
    /* renamed from: i */
    public void m20272i() {
        this.f23280j = 0;
        int a = MaterialColors.m21060a(this.f23279i.f23211c[0], this.f23259a.getAlpha());
        int[] iArr = this.f23261c;
        iArr[0] = a;
        iArr[1] = a;
    }

    @Override // com.google.android.material.progressindicator.IndeterminateAnimatorDelegate
    /* renamed from: c */
    public void mo20281c() {
        if (this.f23259a.isVisible()) {
            this.f23283m = true;
            this.f23277g.setRepeatCount(0);
            return;
        }
        mo20291a();
    }

    @Override // com.google.android.material.progressindicator.IndeterminateAnimatorDelegate
    /* renamed from: d */
    public void mo20279d() {
        m20274g();
        m20272i();
        this.f23277g.start();
    }

    @Override // com.google.android.material.progressindicator.IndeterminateAnimatorDelegate
    /* renamed from: e */
    public void mo20277e() {
        this.f23284n = null;
    }

    @Override // com.google.android.material.progressindicator.IndeterminateAnimatorDelegate
    /* renamed from: b */
    public void mo20284b() {
        m20272i();
    }

    @Override // com.google.android.material.progressindicator.IndeterminateAnimatorDelegate
    /* renamed from: a */
    public void mo20291a() {
        ObjectAnimator objectAnimator = this.f23277g;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
    }

    @Override // com.google.android.material.progressindicator.IndeterminateAnimatorDelegate
    /* renamed from: a */
    public void mo20288a(@NonNull Animatable2Compat.AnimationCallback animationCallback) {
        this.f23284n = animationCallback;
    }

    /* renamed from: a */
    public final void m20289a(int i) {
        for (int i2 = 0; i2 < 4; i2++) {
            this.f23260b[i2] = Math.max(0.0f, Math.min(1.0f, this.f23278h[i2].getInterpolation(m20319a(i, f23275e[i2], f23274d[i2]))));
        }
    }

    @VisibleForTesting
    /* renamed from: a */
    public void m20290a(float f) {
        this.f23282l = f;
        m20289a((int) (this.f23282l * 1800.0f));
        m20273h();
        this.f23259a.invalidateSelf();
    }
}
