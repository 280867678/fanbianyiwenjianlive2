package com.google.android.material.transition.platform;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* loaded from: classes.dex */
public final class ScaleProvider implements VisibilityAnimatorProvider {

    /* renamed from: a */
    public float f24313a;

    /* renamed from: b */
    public float f24314b;

    /* renamed from: c */
    public float f24315c;

    /* renamed from: d */
    public float f24316d;

    /* renamed from: e */
    public boolean f24317e;

    /* renamed from: f */
    public boolean f24318f;

    public ScaleProvider() {
        this(true);
    }

    /* renamed from: a */
    public void m19184a(boolean z) {
        this.f24318f = z;
    }

    @Override // com.google.android.material.transition.platform.VisibilityAnimatorProvider
    @Nullable
    /* renamed from: b */
    public Animator mo19147b(@NonNull ViewGroup viewGroup, @NonNull View view) {
        if (this.f24317e) {
            return m19185a(view, this.f24315c, this.f24316d);
        }
        return m19185a(view, this.f24314b, this.f24313a);
    }

    public ScaleProvider(boolean z) {
        this.f24313a = 1.0f;
        this.f24314b = 1.1f;
        this.f24315c = 0.8f;
        this.f24316d = 1.0f;
        this.f24318f = true;
        this.f24317e = z;
    }

    /* renamed from: a */
    public void m19186a(float f) {
        this.f24315c = f;
    }

    @Override // com.google.android.material.transition.platform.VisibilityAnimatorProvider
    @Nullable
    /* renamed from: a */
    public Animator mo19148a(@NonNull ViewGroup viewGroup, @NonNull View view) {
        if (!this.f24318f) {
            return null;
        }
        if (this.f24317e) {
            return m19185a(view, this.f24313a, this.f24314b);
        }
        return m19185a(view, this.f24316d, this.f24315c);
    }

    /* renamed from: a */
    public static Animator m19185a(final View view, float f, float f2) {
        final float scaleX = view.getScaleX();
        final float scaleY = view.getScaleY();
        ObjectAnimator ofPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(view, PropertyValuesHolder.ofFloat(View.SCALE_X, scaleX * f, scaleX * f2), PropertyValuesHolder.ofFloat(View.SCALE_Y, f * scaleY, f2 * scaleY));
        ofPropertyValuesHolder.addListener(new AnimatorListenerAdapter() { // from class: com.google.android.material.transition.platform.ScaleProvider.1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                view.setScaleX(scaleX);
                view.setScaleY(scaleY);
            }
        });
        return ofPropertyValuesHolder;
    }
}
