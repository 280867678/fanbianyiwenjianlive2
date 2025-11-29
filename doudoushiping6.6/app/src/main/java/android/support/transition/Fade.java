package android.support.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.support.annotation.AbstractC0208af;
import android.support.p019v4.content.res.TypedArrayUtils;
import android.support.p019v4.view.ViewCompat;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;

/* loaded from: classes2.dex */
public class Fade extends Visibility {

    /* renamed from: a */
    public static final int f2448a = 1;

    /* renamed from: b */
    public static final int f2449b = 2;

    /* renamed from: q */
    private static final String f2450q = "android:fade:transitionAlpha";

    /* renamed from: r */
    private static final String f2451r = "Fade";

    public Fade(int i) {
        m70670d(i);
    }

    public Fade() {
    }

    public Fade(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0598ab.f2595f);
        m70670d(TypedArrayUtils.getNamedInt(obtainStyledAttributes, (XmlResourceParser) attributeSet, "fadingMode", 0, m70671c()));
        obtainStyledAttributes.recycle();
    }

    @Override // android.support.transition.Visibility, android.support.transition.Transition
    /* renamed from: a */
    public void mo70680a(@AbstractC0208af C0618ah ahVar) {
        super.mo70680a(ahVar);
        ahVar.f2642a.put(f2450q, Float.valueOf(C0633at.m70605c(ahVar.f2643b)));
    }

    /* renamed from: a */
    private Animator m70810a(final View view, float f, float f2) {
        if (f == f2) {
            return null;
        }
        C0633at.m70611a(view, f);
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, C0633at.f2672a, f2);
        ofFloat.addListener(new C0561a(view));
        mo70743a(new C0611ad() { // from class: android.support.transition.Fade.1
            @Override // android.support.transition.C0611ad, android.support.transition.Transition.AbstractC0589e
            /* renamed from: b */
            public void mo70631b(@AbstractC0208af Transition transition) {
                C0633at.m70611a(view, 1.0f);
                C0633at.m70602e(view);
                transition.mo70728b(this);
            }
        });
        return ofFloat;
    }

    @Override // android.support.transition.Visibility
    /* renamed from: a */
    public Animator mo70676a(ViewGroup viewGroup, View view, C0618ah ahVar, C0618ah ahVar2) {
        float f = 0.0f;
        float a = m70811a(ahVar, 0.0f);
        if (a != 1.0f) {
            f = a;
        }
        return m70810a(view, f, 1.0f);
    }

    @Override // android.support.transition.Visibility
    /* renamed from: b */
    public Animator mo70672b(ViewGroup viewGroup, View view, C0618ah ahVar, C0618ah ahVar2) {
        C0633at.m70603d(view);
        return m70810a(view, m70811a(ahVar, 1.0f), 0.0f);
    }

    /* renamed from: a */
    private static float m70811a(C0618ah ahVar, float f) {
        Float f2;
        return (ahVar == null || (f2 = (Float) ahVar.f2642a.get(f2450q)) == null) ? f : f2.floatValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: android.support.transition.Fade$a */
    /* loaded from: classes3.dex */
    public static class C0561a extends AnimatorListenerAdapter {

        /* renamed from: a */
        private final View f2454a;

        /* renamed from: b */
        private boolean f2455b = false;

        C0561a(View view) {
            this.f2454a = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            if (ViewCompat.hasOverlappingRendering(this.f2454a) && this.f2454a.getLayerType() == 0) {
                this.f2455b = true;
                this.f2454a.setLayerType(2, null);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            C0633at.m70611a(this.f2454a, 1.0f);
            if (this.f2455b) {
                this.f2454a.setLayerType(0, null);
            }
        }
    }
}
