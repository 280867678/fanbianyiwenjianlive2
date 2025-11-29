package com.google.android.material.transition;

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
    public float f24156a;

    /* renamed from: b */
    public float f24157b;

    /* renamed from: c */
    public float f24158c;

    /* renamed from: d */
    public float f24159d;

    /* renamed from: e */
    public boolean f24160e;

    /* renamed from: f */
    public boolean f24161f;

    public ScaleProvider() {
        this(true);
    }

    /* renamed from: a */
    public void m19297a(boolean z) {
        this.f24161f = z;
    }

    @Override // com.google.android.material.transition.VisibilityAnimatorProvider
    @Nullable
    /* renamed from: b */
    public Animator mo19260b(@NonNull ViewGroup viewGroup, @NonNull View view) {
        if (this.f24160e) {
            return m19298a(view, this.f24158c, this.f24159d);
        }
        return m19298a(view, this.f24157b, this.f24156a);
    }

    public ScaleProvider(boolean z) {
        this.f24156a = 1.0f;
        this.f24157b = 1.1f;
        this.f24158c = 0.8f;
        this.f24159d = 1.0f;
        this.f24161f = true;
        this.f24160e = z;
    }

    /* renamed from: a */
    public void m19299a(float f) {
        this.f24158c = f;
    }

    @Override // com.google.android.material.transition.VisibilityAnimatorProvider
    @Nullable
    /* renamed from: a */
    public Animator mo19261a(@NonNull ViewGroup viewGroup, @NonNull View view) {
        if (!this.f24161f) {
            return null;
        }
        if (this.f24160e) {
            return m19298a(view, this.f24156a, this.f24157b);
        }
        return m19298a(view, this.f24159d, this.f24158c);
    }

    /* renamed from: a */
    public static Animator m19298a(final View view, float f, float f2) {
        final float scaleX = view.getScaleX();
        final float scaleY = view.getScaleY();
        ObjectAnimator ofPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(view, PropertyValuesHolder.ofFloat(View.SCALE_X, scaleX * f, scaleX * f2), PropertyValuesHolder.ofFloat(View.SCALE_Y, f * scaleY, f2 * scaleY));
        ofPropertyValuesHolder.addListener(new AnimatorListenerAdapter() { // from class: com.google.android.material.transition.ScaleProvider.1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                view.setScaleX(scaleX);
                view.setScaleY(scaleY);
            }
        });
        return ofPropertyValuesHolder;
    }
}
