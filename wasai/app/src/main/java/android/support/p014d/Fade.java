package android.support.p014d;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.support.p025v4.view.ViewCompat;
import android.view.View;
import android.view.ViewGroup;

/* renamed from: android.support.d.d */
/* loaded from: classes.dex */
public class Fade extends Visibility {
    public Fade(int i) {
        m25782a(i);
    }

    public Fade() {
    }

    @Override // android.support.p014d.Visibility, android.support.p014d.Transition
    /* renamed from: a */
    public void mo25691a(TransitionValues sVar) {
        super.mo25691a(sVar);
        sVar.f806a.put("android:fade:transitionAlpha", Float.valueOf(ViewUtils.m25801c(sVar.f807b)));
    }

    /* renamed from: a */
    private Animator m25756a(final View view, float f, float f2) {
        if (f == f2) {
            return null;
        }
        ViewUtils.m25807a(view, f);
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, ViewUtils.f646a, f2);
        ofFloat.addListener(new C0083a(view));
        mo25694a(new TransitionListenerAdapter() { // from class: android.support.d.d.1
            @Override // android.support.p014d.TransitionListenerAdapter, android.support.p014d.Transition.AbstractC0095c
            /* renamed from: a */
            public void mo25668a(Transition mVar) {
                ViewUtils.m25807a(view, 1.0f);
                ViewUtils.m25799e(view);
                mVar.mo25685b(this);
            }
        });
        return ofFloat;
    }

    @Override // android.support.p014d.Visibility
    /* renamed from: a */
    public Animator mo25755a(ViewGroup viewGroup, View view, TransitionValues sVar, TransitionValues sVar2) {
        float f = 0.0f;
        float a = m25757a(sVar, 0.0f);
        if (a != 1.0f) {
            f = a;
        }
        return m25756a(view, f, 1.0f);
    }

    @Override // android.support.p014d.Visibility
    /* renamed from: b */
    public Animator mo25754b(ViewGroup viewGroup, View view, TransitionValues sVar, TransitionValues sVar2) {
        ViewUtils.m25800d(view);
        return m25756a(view, m25757a(sVar, 1.0f), 0.0f);
    }

    /* renamed from: a */
    private static float m25757a(TransitionValues sVar, float f) {
        Float f2;
        return (sVar == null || (f2 = (Float) sVar.f806a.get("android:fade:transitionAlpha")) == null) ? f : f2.floatValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Fade.java */
    /* renamed from: android.support.d.d$a */
    /* loaded from: classes.dex */
    public static class C0083a extends AnimatorListenerAdapter {

        /* renamed from: a */
        private final View f719a;

        /* renamed from: b */
        private boolean f720b = false;

        C0083a(View view) {
            this.f719a = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            if (ViewCompat.m23657q(this.f719a) && this.f719a.getLayerType() == 0) {
                this.f720b = true;
                this.f719a.setLayerType(2, null);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            ViewUtils.m25807a(this.f719a, 1.0f);
            if (this.f720b) {
                this.f719a.setLayerType(0, null);
            }
        }
    }
}
