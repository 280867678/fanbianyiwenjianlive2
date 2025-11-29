package com.transitionseverywhere;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import com.transitionseverywhere.Transition;
import com.transitionseverywhere.utils.C5817a;

@TargetApi(14)
/* loaded from: classes2.dex */
public class Fade extends Visibility {

    /* renamed from: a */
    static final String f30866a = "fade:alpha";

    /* renamed from: b */
    public static final int f30867b = 1;

    /* renamed from: c */
    public static final int f30868c = 2;

    public Fade() {
    }

    public Fade(int i) {
        m4686b(i);
    }

    public Fade(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C5761R.styleable.Fade);
        int i = obtainStyledAttributes.getInt(C5761R.styleable.Fade_fadingMode, m4683c());
        obtainStyledAttributes.recycle();
        m4686b(i);
    }

    @Override // com.transitionseverywhere.Visibility, com.transitionseverywhere.Transition
    /* renamed from: a */
    public void mo4638a(C5811n nVar) {
        super.mo4638a(nVar);
        if (nVar.f31093a != null) {
            nVar.f31094b.put(f30866a, Float.valueOf(nVar.f31093a.getAlpha()));
        }
    }

    /* renamed from: a */
    private Animator m4806a(final View view, float f, float f2, C5811n nVar) {
        final float alpha = view.getAlpha();
        float f3 = f * alpha;
        float f4 = f2 * alpha;
        if (nVar != null && nVar.f31094b.containsKey(f30866a)) {
            float floatValue = ((Float) nVar.f31094b.get(f30866a)).floatValue();
            if (floatValue != alpha) {
                f3 = floatValue;
            }
        }
        view.setAlpha(f3);
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, View.ALPHA, f4);
        ofFloat.addListener(new C5759a(view, alpha));
        mo4736a(new Transition.C5780e() { // from class: com.transitionseverywhere.Fade.1
            @Override // com.transitionseverywhere.Transition.C5780e, com.transitionseverywhere.Transition.AbstractC5779d
            /* renamed from: b */
            public void mo4583b(Transition transition) {
                view.setAlpha(alpha);
            }
        });
        return ofFloat;
    }

    @Override // com.transitionseverywhere.Visibility
    /* renamed from: a */
    public Animator mo4661a(ViewGroup viewGroup, View view, C5811n nVar, C5811n nVar2) {
        return m4806a(view, 0.0f, 1.0f, nVar);
    }

    @Override // com.transitionseverywhere.Visibility
    /* renamed from: b */
    public Animator mo4660b(ViewGroup viewGroup, View view, C5811n nVar, C5811n nVar2) {
        return m4806a(view, 1.0f, 0.0f, nVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.transitionseverywhere.Fade$a */
    /* loaded from: classes2.dex */
    public static class C5759a extends AnimatorListenerAdapter {

        /* renamed from: a */
        private final View f30872a;

        /* renamed from: b */
        private float f30873b;

        /* renamed from: c */
        private boolean f30874c = false;

        public C5759a(View view, float f) {
            this.f30872a = view;
            this.f30873b = f;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            if (C5817a.m4565a(this.f30872a) && this.f30872a.getLayerType() == 0) {
                this.f30874c = true;
                this.f30872a.setLayerType(2, null);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f30872a.setAlpha(this.f30873b);
            if (this.f30874c) {
                this.f30872a.setLayerType(0, null);
            }
        }
    }
}
