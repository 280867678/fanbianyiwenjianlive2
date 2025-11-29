package com.google.android.material.progressindicator;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.Property;
import androidx.annotation.FloatRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.vectordrawable.graphics.drawable.Animatable2Compat;
import com.google.android.material.animation.AnimationUtils;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public abstract class DrawableWithAnimatedVisibilityChange extends Drawable implements Animatable2Compat {

    /* renamed from: a */
    public static final Property<DrawableWithAnimatedVisibilityChange, Float> f23242a = new Property<DrawableWithAnimatedVisibilityChange, Float>(Float.class, "growFraction") { // from class: com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange.3
        /* renamed from: a */
        public Float get(DrawableWithAnimatedVisibilityChange drawableWithAnimatedVisibilityChange) {
            return Float.valueOf(drawableWithAnimatedVisibilityChange.m20328c());
        }

        /* renamed from: a */
        public void set(DrawableWithAnimatedVisibilityChange drawableWithAnimatedVisibilityChange, Float f) {
            drawableWithAnimatedVisibilityChange.m20339a(f.floatValue());
        }
    };

    /* renamed from: b */
    public final Context f23243b;

    /* renamed from: c */
    public final BaseProgressIndicatorSpec f23244c;

    /* renamed from: e */
    public ValueAnimator f23246e;

    /* renamed from: f */
    public ValueAnimator f23247f;

    /* renamed from: g */
    public boolean f23248g;

    /* renamed from: h */
    public boolean f23249h;

    /* renamed from: i */
    public float f23250i;

    /* renamed from: j */
    public List<Animatable2Compat.AnimationCallback> f23251j;

    /* renamed from: k */
    public Animatable2Compat.AnimationCallback f23252k;

    /* renamed from: l */
    public boolean f23253l;

    /* renamed from: m */
    public float f23254m;

    /* renamed from: o */
    public int f23256o;

    /* renamed from: n */
    public final Paint f23255n = new Paint();

    /* renamed from: d */
    public AnimatorDurationScaleProvider f23245d = new AnimatorDurationScaleProvider();

    public DrawableWithAnimatedVisibilityChange(@NonNull Context context, @NonNull BaseProgressIndicatorSpec baseProgressIndicatorSpec) {
        this.f23243b = context;
        this.f23244c = baseProgressIndicatorSpec;
        setAlpha(255);
    }

    /* renamed from: c */
    public float m20328c() {
        if (!this.f23244c.m20376b() && !this.f23244c.m20378a()) {
            return 1.0f;
        }
        if (this.f23249h || this.f23248g) {
            return this.f23250i;
        }
        return this.f23254m;
    }

    /* renamed from: d */
    public boolean m20327d() {
        return m20334a(false, false, false);
    }

    /* renamed from: e */
    public boolean m20326e() {
        ValueAnimator valueAnimator = this.f23247f;
        return (valueAnimator != null && valueAnimator.isRunning()) || this.f23249h;
    }

    /* renamed from: f */
    public boolean m20325f() {
        ValueAnimator valueAnimator = this.f23246e;
        return (valueAnimator != null && valueAnimator.isRunning()) || this.f23248g;
    }

    /* renamed from: g */
    public final void m20324g() {
        if (this.f23246e == null) {
            this.f23246e = ObjectAnimator.ofFloat(this, f23242a, 0.0f, 1.0f);
            this.f23246e.setDuration(500L);
            this.f23246e.setInterpolator(AnimationUtils.f22133b);
            m20331b(this.f23246e);
        }
        if (this.f23247f == null) {
            this.f23247f = ObjectAnimator.ofFloat(this, f23242a, 1.0f, 0.0f);
            this.f23247f.setDuration(500L);
            this.f23247f.setInterpolator(AnimationUtils.f22133b);
            m20338a(this.f23247f);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f23256o;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return m20325f() || m20326e();
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.f23256o = i;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(@Nullable ColorFilter colorFilter) {
        this.f23255n.setColorFilter(colorFilter);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z, boolean z2) {
        return m20334a(z, z2, true);
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        mo20313b(true, true, false);
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        mo20313b(false, true, false);
    }

    /* renamed from: b */
    public boolean m20330b(@NonNull Animatable2Compat.AnimationCallback animationCallback) {
        List<Animatable2Compat.AnimationCallback> list = this.f23251j;
        if (list == null || !list.contains(animationCallback)) {
            return false;
        }
        this.f23251j.remove(animationCallback);
        if (!this.f23251j.isEmpty()) {
            return true;
        }
        this.f23251j = null;
        return true;
    }

    /* renamed from: a */
    public void m20337a(@NonNull Animatable2Compat.AnimationCallback animationCallback) {
        if (this.f23251j == null) {
            this.f23251j = new ArrayList();
        }
        if (!this.f23251j.contains(animationCallback)) {
            this.f23251j.add(animationCallback);
        }
    }

    /* renamed from: b */
    public final void m20332b() {
        Animatable2Compat.AnimationCallback animationCallback = this.f23252k;
        if (animationCallback != null) {
            animationCallback.m36400b(this);
        }
        List<Animatable2Compat.AnimationCallback> list = this.f23251j;
        if (!(list == null || this.f23253l)) {
            for (Animatable2Compat.AnimationCallback animationCallback2 : list) {
                animationCallback2.m36400b(this);
            }
        }
    }

    /* renamed from: a */
    public final void m20340a() {
        Animatable2Compat.AnimationCallback animationCallback = this.f23252k;
        if (animationCallback != null) {
            animationCallback.mo20379a(this);
        }
        List<Animatable2Compat.AnimationCallback> list = this.f23251j;
        if (!(list == null || this.f23253l)) {
            for (Animatable2Compat.AnimationCallback animationCallback2 : list) {
                animationCallback2.mo20379a(this);
            }
        }
    }

    /* renamed from: b */
    public boolean mo20313b(boolean z, boolean z2, boolean z3) {
        m20324g();
        if (!isVisible() && !z) {
            return false;
        }
        ValueAnimator valueAnimator = z ? this.f23246e : this.f23247f;
        if (!z3) {
            if (valueAnimator.isRunning()) {
                valueAnimator.end();
            } else {
                m20333a(valueAnimator);
            }
            return super.setVisible(z, false);
        } else if (z3 && valueAnimator.isRunning()) {
            return false;
        } else {
            boolean z4 = !z || super.setVisible(z, false);
            if (!(z ? this.f23244c.m20376b() : this.f23244c.m20378a())) {
                m20333a(valueAnimator);
                return z4;
            }
            if (z2 || Build.VERSION.SDK_INT < 19 || !valueAnimator.isPaused()) {
                valueAnimator.start();
            } else {
                valueAnimator.resume();
            }
            return z4;
        }
    }

    /* renamed from: a */
    public boolean m20334a(boolean z, boolean z2, boolean z3) {
        return mo20313b(z, z2, z3 && this.f23245d.m20395a(this.f23243b.getContentResolver()) > 0.0f);
    }

    /* renamed from: a */
    public final void m20333a(@NonNull ValueAnimator... valueAnimatorArr) {
        boolean z = this.f23253l;
        this.f23253l = true;
        for (ValueAnimator valueAnimator : valueAnimatorArr) {
            valueAnimator.end();
        }
        this.f23253l = z;
    }

    /* renamed from: a */
    public final void m20338a(@NonNull ValueAnimator valueAnimator) {
        ValueAnimator valueAnimator2 = this.f23247f;
        if (valueAnimator2 == null || !valueAnimator2.isRunning()) {
            this.f23247f = valueAnimator;
            valueAnimator.addListener(new AnimatorListenerAdapter() { // from class: com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange.2
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    super.onAnimationEnd(animator);
                    DrawableWithAnimatedVisibilityChange.super.setVisible(false, false);
                    DrawableWithAnimatedVisibilityChange.this.m20340a();
                }
            });
            return;
        }
        throw new IllegalArgumentException("Cannot set hideAnimator while the current hideAnimator is running.");
    }

    /* renamed from: a */
    public void m20339a(@FloatRange(from = 0.0d, to = 1.0d) float f) {
        if (this.f23254m != f) {
            this.f23254m = f;
            invalidateSelf();
        }
    }

    /* renamed from: b */
    public final void m20331b(@NonNull ValueAnimator valueAnimator) {
        ValueAnimator valueAnimator2 = this.f23246e;
        if (valueAnimator2 == null || !valueAnimator2.isRunning()) {
            this.f23246e = valueAnimator;
            valueAnimator.addListener(new AnimatorListenerAdapter() { // from class: com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange.1
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationStart(Animator animator) {
                    super.onAnimationStart(animator);
                    DrawableWithAnimatedVisibilityChange.this.m20332b();
                }
            });
            return;
        }
        throw new IllegalArgumentException("Cannot set showAnimator while the current showAnimator is running.");
    }
}
