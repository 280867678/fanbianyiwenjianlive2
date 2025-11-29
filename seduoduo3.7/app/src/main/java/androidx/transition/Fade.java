package androidx.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.core.content.res.TypedArrayUtils;
import androidx.core.view.ViewCompat;

/* loaded from: classes.dex */
public class Fade extends Visibility {

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class FadeAnimatorListener extends AnimatorListenerAdapter {

        /* renamed from: a */
        public final View f6003a;

        /* renamed from: b */
        public boolean f6004b = false;

        public FadeAnimatorListener(View view) {
            this.f6003a = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            ViewUtils.m36439a(this.f6003a, 1.0f);
            if (this.f6004b) {
                this.f6003a.setLayerType(0, null);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            if (ViewCompat.m39670G(this.f6003a) && this.f6003a.getLayerType() == 0) {
                this.f6004b = true;
                this.f6003a.setLayerType(2, null);
            }
        }
    }

    public Fade(int i) {
        m36413b(i);
    }

    /* renamed from: a */
    public final Animator m36592a(final View view, float f, float f2) {
        if (f == f2) {
            return null;
        }
        ViewUtils.m36439a(view, f);
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, ViewUtils.f6169b, f2);
        ofFloat.addListener(new FadeAnimatorListener(view));
        mo36481a(new TransitionListenerAdapter() { // from class: androidx.transition.Fade.1
            @Override // androidx.transition.TransitionListenerAdapter, androidx.transition.Transition.TransitionListener
            /* renamed from: d */
            public void mo7452d(@NonNull Transition transition) {
                ViewUtils.m36439a(view, 1.0f);
                ViewUtils.m36440a(view);
                transition.mo36476b(this);
            }
        });
        return ofFloat;
    }

    @Override // androidx.transition.Visibility
    /* renamed from: b */
    public Animator mo7453b(ViewGroup viewGroup, View view, TransitionValues transitionValues, TransitionValues transitionValues2) {
        ViewUtils.m36430e(view);
        return m36592a(view, m36591a(transitionValues, 1.0f), 0.0f);
    }

    @Override // androidx.transition.Visibility, androidx.transition.Transition
    /* renamed from: c */
    public void mo7449c(@NonNull TransitionValues transitionValues) {
        super.mo7449c(transitionValues);
        transitionValues.f6135a.put("android:fade:transitionAlpha", Float.valueOf(ViewUtils.m36433c(transitionValues.f6136b)));
    }

    public Fade() {
    }

    @SuppressLint({"RestrictedApi"})
    public Fade(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, Styleable.f6064f);
        m36413b(TypedArrayUtils.m40058b(obtainStyledAttributes, (XmlResourceParser) attributeSet, "fadingMode", 0, m36409s()));
        obtainStyledAttributes.recycle();
    }

    @Override // androidx.transition.Visibility
    /* renamed from: a */
    public Animator mo7454a(ViewGroup viewGroup, View view, TransitionValues transitionValues, TransitionValues transitionValues2) {
        float f = 0.0f;
        float a = m36591a(transitionValues, 0.0f);
        if (a != 1.0f) {
            f = a;
        }
        return m36592a(view, f, 1.0f);
    }

    /* renamed from: a */
    public static float m36591a(TransitionValues transitionValues, float f) {
        Float f2;
        return (transitionValues == null || (f2 = (Float) transitionValues.f6135a.get("android:fade:transitionAlpha")) == null) ? f : f2.floatValue();
    }
}
