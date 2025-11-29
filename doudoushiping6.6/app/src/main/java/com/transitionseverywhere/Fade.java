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
import com.transitionseverywhere.utils.C15897a;

@TargetApi(14)
/* loaded from: classes5.dex */
public class Fade extends Visibility {

    /* renamed from: a */
    static final String f49170a = "fade:alpha";

    /* renamed from: b */
    public static final int f49171b = 1;

    /* renamed from: c */
    public static final int f49172c = 2;

    public Fade() {
    }

    public Fade(int i) {
        m25004b(i);
    }

    public Fade(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C15837R.styleable.Fade);
        int i = obtainStyledAttributes.getInt(C15837R.styleable.Fade_fadingMode, m25001c());
        obtainStyledAttributes.recycle();
        m25004b(i);
    }

    @Override // com.transitionseverywhere.Visibility, com.transitionseverywhere.Transition
    /* renamed from: a */
    public void mo24956a(C15891n nVar) {
        super.mo24956a(nVar);
        if (nVar.f49397a != null) {
            nVar.f49398b.put(f49170a, Float.valueOf(nVar.f49397a.getAlpha()));
        }
    }

    /* renamed from: a */
    private Animator m25123a(final View view, float f, float f2, C15891n nVar) {
        final float alpha = view.getAlpha();
        float f3 = f * alpha;
        float f4 = f2 * alpha;
        if (nVar != null && nVar.f49398b.containsKey(f49170a)) {
            float floatValue = ((Float) nVar.f49398b.get(f49170a)).floatValue();
            if (floatValue != alpha) {
                f3 = floatValue;
            }
        }
        view.setAlpha(f3);
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, View.ALPHA, f4);
        ofFloat.addListener(new C15835a(view, alpha));
        mo25053a(new Transition.C15857e() { // from class: com.transitionseverywhere.Fade.1
            @Override // com.transitionseverywhere.Transition.C15857e, com.transitionseverywhere.Transition.AbstractC15856d
            /* renamed from: b */
            public void mo24901b(Transition transition) {
                view.setAlpha(alpha);
            }
        });
        return ofFloat;
    }

    @Override // com.transitionseverywhere.Visibility
    /* renamed from: a */
    public Animator mo24979a(ViewGroup viewGroup, View view, C15891n nVar, C15891n nVar2) {
        return m25123a(view, 0.0f, 1.0f, nVar);
    }

    @Override // com.transitionseverywhere.Visibility
    /* renamed from: b */
    public Animator mo24978b(ViewGroup viewGroup, View view, C15891n nVar, C15891n nVar2) {
        return m25123a(view, 1.0f, 0.0f, nVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.transitionseverywhere.Fade$a */
    /* loaded from: classes5.dex */
    public static class C15835a extends AnimatorListenerAdapter {

        /* renamed from: a */
        private final View f49176a;

        /* renamed from: b */
        private float f49177b;

        /* renamed from: c */
        private boolean f49178c = false;

        public C15835a(View view, float f) {
            this.f49176a = view;
            this.f49177b = f;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            if (C15897a.m24883a(this.f49176a) && this.f49176a.getLayerType() == 0) {
                this.f49178c = true;
                this.f49176a.setLayerType(2, null);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f49176a.setAlpha(this.f49177b);
            if (this.f49178c) {
                this.f49176a.setLayerType(0, null);
            }
        }
    }
}
