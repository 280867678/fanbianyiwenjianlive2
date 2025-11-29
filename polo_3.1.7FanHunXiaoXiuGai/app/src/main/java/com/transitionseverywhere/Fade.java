package com.transitionseverywhere;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.annotation.TargetApi;
import android.view.View;
import android.view.ViewGroup;
import com.transitionseverywhere.Transition;
import p067e.p471v.TransitionValues;
import p067e.p471v.p472g.AnimatorUtils;

@TargetApi(14)
/* loaded from: classes2.dex */
public class Fade extends Visibility {

    /* renamed from: com.transitionseverywhere.Fade$a */
    /* loaded from: classes2.dex */
    public class C3856a extends Transition.C3863e {

        /* renamed from: b */
        public final /* synthetic */ View f11575b;

        /* renamed from: c */
        public final /* synthetic */ float f11576c;

        public C3856a(Fade fade, View view, float f) {
            this.f11575b = view;
            this.f11576c = f;
        }

        @Override // com.transitionseverywhere.Transition.AbstractC3862d
        /* renamed from: a */
        public void mo916a(Transition transition) {
            this.f11575b.setAlpha(this.f11576c);
        }
    }

    /* renamed from: com.transitionseverywhere.Fade$b */
    /* loaded from: classes2.dex */
    public static class C3857b extends AnimatorListenerAdapter {

        /* renamed from: b */
        public final View f11577b;

        /* renamed from: c */
        public float f11578c;

        /* renamed from: d */
        public boolean f11579d = false;

        public C3857b(View view, float f) {
            this.f11577b = view;
            this.f11578c = f;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f11577b.setAlpha(this.f11578c);
            if (this.f11579d) {
                this.f11577b.setLayerType(0, null);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            if (AnimatorUtils.m907a(this.f11577b) && this.f11577b.getLayerType() == 0) {
                this.f11579d = true;
                this.f11577b.setLayerType(2, null);
            }
        }
    }

    public Fade(int i) {
        m11119a(i);
    }

    /* renamed from: a */
    public final Animator m11162a(View view, float f, float f2, TransitionValues eVar) {
        float alpha = view.getAlpha();
        float f3 = f * alpha;
        float f4 = f2 * alpha;
        if (eVar != null && eVar.f20429b.containsKey("fade:alpha")) {
            float floatValue = ((Float) eVar.f20429b.get("fade:alpha")).floatValue();
            if (floatValue != alpha) {
                f3 = floatValue;
            }
        }
        view.setAlpha(f3);
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, View.ALPHA, f4);
        ofFloat.addListener(new C3857b(view, alpha));
        mo11130a(new C3856a(this, view, alpha));
        return ofFloat;
    }

    @Override // com.transitionseverywhere.Visibility
    /* renamed from: b */
    public Animator mo11112b(ViewGroup viewGroup, View view, TransitionValues eVar, TransitionValues eVar2) {
        return m11162a(view, 1.0f, 0.0f, eVar);
    }

    @Override // com.transitionseverywhere.Visibility, com.transitionseverywhere.Transition
    /* renamed from: c */
    public void mo11109c(TransitionValues eVar) {
        super.mo11109c(eVar);
        View view = eVar.f20428a;
        if (view != null) {
            eVar.f20429b.put("fade:alpha", Float.valueOf(view.getAlpha()));
        }
    }

    @Override // com.transitionseverywhere.Visibility
    /* renamed from: a */
    public Animator mo11118a(ViewGroup viewGroup, View view, TransitionValues eVar, TransitionValues eVar2) {
        return m11162a(view, 0.0f, 1.0f, eVar);
    }
}
