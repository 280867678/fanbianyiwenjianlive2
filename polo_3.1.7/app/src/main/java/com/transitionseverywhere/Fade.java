package com.transitionseverywhere;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.annotation.TargetApi;
import android.view.View;
import android.view.ViewGroup;
import com.transitionseverywhere.Transition;
import e.v.e;

@TargetApi(14)
/* loaded from: classes2.dex */
public class Fade extends Visibility {

    /* loaded from: classes2.dex */
    public class a extends Transition.e {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ View f7421b;

        /* renamed from: c  reason: collision with root package name */
        public final /* synthetic */ float f7422c;

        public a(Fade fade, View view, float f2) {
            this.f7421b = view;
            this.f7422c = f2;
        }

        @Override // com.transitionseverywhere.Transition.d
        public void a(Transition transition) {
            this.f7421b.setAlpha(this.f7422c);
        }
    }

    /* loaded from: classes2.dex */
    public static class b extends AnimatorListenerAdapter {

        /* renamed from: b  reason: collision with root package name */
        public final View f7423b;

        /* renamed from: c  reason: collision with root package name */
        public float f7424c;

        /* renamed from: d  reason: collision with root package name */
        public boolean f7425d = false;

        public b(View view, float f2) {
            this.f7423b = view;
            this.f7424c = f2;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f7423b.setAlpha(this.f7424c);
            if (this.f7425d) {
                this.f7423b.setLayerType(0, null);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            if (e.v.g.a.a(this.f7423b) && this.f7423b.getLayerType() == 0) {
                this.f7425d = true;
                this.f7423b.setLayerType(2, null);
            }
        }
    }

    public Fade(int i2) {
        a(i2);
    }

    public final Animator a(View view, float f2, float f3, e eVar) {
        float alpha = view.getAlpha();
        float f4 = f2 * alpha;
        float f5 = f3 * alpha;
        if (eVar != null && eVar.f14166b.containsKey("fade:alpha")) {
            float floatValue = ((Float) eVar.f14166b.get("fade:alpha")).floatValue();
            if (floatValue != alpha) {
                f4 = floatValue;
            }
        }
        view.setAlpha(f4);
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, View.ALPHA, f5);
        ofFloat.addListener(new b(view, alpha));
        a(new a(this, view, alpha));
        return ofFloat;
    }

    @Override // com.transitionseverywhere.Visibility
    public Animator b(ViewGroup viewGroup, View view, e eVar, e eVar2) {
        return a(view, 1.0f, 0.0f, eVar);
    }

    @Override // com.transitionseverywhere.Visibility, com.transitionseverywhere.Transition
    public void c(e eVar) {
        super.c(eVar);
        View view = eVar.f14165a;
        if (view != null) {
            eVar.f14166b.put("fade:alpha", Float.valueOf(view.getAlpha()));
        }
    }

    @Override // com.transitionseverywhere.Visibility
    public Animator a(ViewGroup viewGroup, View view, e eVar, e eVar2) {
        return a(view, 0.0f, 1.0f, eVar);
    }
}
