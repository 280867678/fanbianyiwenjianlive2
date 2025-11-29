package com.google.android.material.behavior;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import androidx.annotation.Dimension;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.animation.AnimationUtils;

/* loaded from: classes.dex */
public class HideBottomViewOnScrollBehavior<V extends View> extends CoordinatorLayout.Behavior<V> {

    /* renamed from: a */
    public int f22294a = 0;

    /* renamed from: b */
    public int f22295b = 2;

    /* renamed from: c */
    public int f22296c = 0;
    @Nullable

    /* renamed from: d */
    public ViewPropertyAnimator f22297d;

    public HideBottomViewOnScrollBehavior() {
    }

    /* renamed from: b */
    public void m21609b(@NonNull V v) {
        if (this.f22295b != 2) {
            ViewPropertyAnimator viewPropertyAnimator = this.f22297d;
            if (viewPropertyAnimator != null) {
                viewPropertyAnimator.cancel();
                v.clearAnimation();
            }
            this.f22295b = 2;
            m21611a((HideBottomViewOnScrollBehavior<V>) v, 0, 225L, AnimationUtils.f22135d);
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    /* renamed from: b */
    public boolean mo21490b(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v, @NonNull View view, @NonNull View view2, int i, int i2) {
        return i == 2;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    /* renamed from: a */
    public boolean mo19398a(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v, int i) {
        this.f22294a = v.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) v.getLayoutParams()).bottomMargin;
        return super.mo19398a(coordinatorLayout, (CoordinatorLayout) v, i);
    }

    public HideBottomViewOnScrollBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    /* renamed from: a */
    public void m21612a(@NonNull V v, @Dimension int i) {
        this.f22296c = i;
        if (this.f22295b == 1) {
            v.setTranslationY(this.f22294a + this.f22296c);
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    /* renamed from: a */
    public void mo21501a(CoordinatorLayout coordinatorLayout, @NonNull V v, @NonNull View view, int i, int i2, int i3, int i4, int i5, @NonNull int[] iArr) {
        if (i2 > 0) {
            m21613a((HideBottomViewOnScrollBehavior<V>) v);
        } else if (i2 < 0) {
            m21609b(v);
        }
    }

    /* renamed from: a */
    public void m21613a(@NonNull V v) {
        if (this.f22295b != 1) {
            ViewPropertyAnimator viewPropertyAnimator = this.f22297d;
            if (viewPropertyAnimator != null) {
                viewPropertyAnimator.cancel();
                v.clearAnimation();
            }
            this.f22295b = 1;
            m21611a((HideBottomViewOnScrollBehavior<V>) v, this.f22294a + this.f22296c, 175L, AnimationUtils.f22134c);
        }
    }

    /* renamed from: a */
    public final void m21611a(@NonNull V v, int i, long j, TimeInterpolator timeInterpolator) {
        this.f22297d = v.animate().translationY(i).setInterpolator(timeInterpolator).setDuration(j).setListener(new AnimatorListenerAdapter() { // from class: com.google.android.material.behavior.HideBottomViewOnScrollBehavior.1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                HideBottomViewOnScrollBehavior.this.f22297d = null;
            }
        });
    }
}
