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

@TargetApi(14)
/* loaded from: classes2.dex */
public class Fade extends Visibility {
    static final String t1 = "fade:alpha";
    public static final int u1 = 1;
    public static final int v1 = 2;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class a extends Transition.g {
        final /* synthetic */ View o0;
        final /* synthetic */ float p0;

        a(View view, float f) {
            this.o0 = view;
            this.p0 = f;
        }

        @Override // com.transitionseverywhere.Transition.g, com.transitionseverywhere.Transition.f
        public void b(Transition transition) {
            this.o0.setAlpha(this.p0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public static class b extends AnimatorListenerAdapter {
        private final View o0;
        private float p0;
        private boolean q0 = false;

        public b(View view, float f) {
            this.o0 = view;
            this.p0 = f;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.o0.setAlpha(this.p0);
            if (this.q0) {
                this.o0.setLayerType(0, null);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            if (com.transitionseverywhere.utils.a.a(this.o0) && this.o0.getLayerType() == 0) {
                this.q0 = true;
                this.o0.setLayerType(2, null);
            }
        }
    }

    public Fade() {
    }

    private Animator a(View view, float f, float f2, n nVar) {
        float alpha = view.getAlpha();
        float f3 = f * alpha;
        float f4 = f2 * alpha;
        if (nVar != null && nVar.f9680b.containsKey(t1)) {
            float floatValue = ((Float) nVar.f9680b.get(t1)).floatValue();
            if (floatValue != alpha) {
                f3 = floatValue;
            }
        }
        view.setAlpha(f3);
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, View.ALPHA, f4);
        ofFloat.addListener(new b(view, alpha));
        a(new a(view, alpha));
        return ofFloat;
    }

    @Override // com.transitionseverywhere.Visibility
    public Animator b(ViewGroup viewGroup, View view, n nVar, n nVar2) {
        return a(view, 1.0f, 0.0f, nVar);
    }

    @Override // com.transitionseverywhere.Visibility, com.transitionseverywhere.Transition
    public void c(n nVar) {
        super.c(nVar);
        View view = nVar.f9679a;
        if (view != null) {
            nVar.f9680b.put(t1, Float.valueOf(view.getAlpha()));
        }
    }

    public Fade(int i) {
        c(i);
    }

    public Fade(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.Fade);
        int i = obtainStyledAttributes.getInt(R.styleable.Fade_fadingMode, A());
        obtainStyledAttributes.recycle();
        c(i);
    }

    @Override // com.transitionseverywhere.Visibility
    public Animator a(ViewGroup viewGroup, View view, n nVar, n nVar2) {
        return a(view, 0.0f, 1.0f, nVar);
    }
}
