package tencent.p459o1;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.view.View;
import android.view.ViewGroup;
import java.util.concurrent.atomic.AtomicInteger;
import tencent.p458o0.ViewCompat;

/* renamed from: tencent.o1.c */
/* loaded from: classes.dex */
public class Fade extends Visibility {

    /* compiled from: Fade.java */
    /* renamed from: tencent.o1.c$a */
    /* loaded from: classes.dex */
    public class C3622a extends TransitionListenerAdapter {

        /* renamed from: a */
        public final /* synthetic */ View f15341a;

        public C3622a(Fade cVar, View view) {
            this.f15341a = view;
        }

        @Override // tencent.p459o1.AbstractC3628h.AbstractC3632d
        /* renamed from: e */
        public void mo6435e(AbstractC3628h hVar) {
            View view = this.f15341a;
            ViewUtilsBase yVar = C3640s.f15405a;
            yVar.mo6441e(view, 1.0f);
            yVar.mo6445a(this.f15341a);
            hVar.mo6454v(this);
        }
    }

    /* compiled from: Fade.java */
    /* renamed from: tencent.o1.c$b */
    /* loaded from: classes.dex */
    public static class C3623b extends AnimatorListenerAdapter {

        /* renamed from: a */
        public final View f15342a;

        /* renamed from: b */
        public boolean f15343b = false;

        public C3623b(View view) {
            this.f15342a = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            C3640s.f15405a.mo6441e(this.f15342a, 1.0f);
            if (this.f15343b) {
                this.f15342a.setLayerType(0, null);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            View view = this.f15342a;
            AtomicInteger atomicInteger = ViewCompat.f15283a;
            if (view.hasOverlappingRendering() && this.f15342a.getLayerType() == 0) {
                this.f15343b = true;
                this.f15342a.setLayerType(2, null);
            }
        }
    }

    public Fade(int i) {
        if ((i & (-4)) == 0) {
            this.f15307x = i;
            return;
        }
        throw new IllegalArgumentException("Only MODE_IN and MODE_OUT flags are allowed");
    }

    @Override // tencent.p459o1.Visibility
    /* renamed from: J */
    public Animator mo6494J(ViewGroup viewGroup, View view, TransitionValues pVar, TransitionValues pVar2) {
        C3640s.f15405a.mo6443c(view);
        Float f = (Float) pVar.f15397a.get("android:fade:transitionAlpha");
        return m6493K(view, f != null ? f.floatValue() : 1.0f, 0.0f);
    }

    /* renamed from: K */
    public final Animator m6493K(View view, float f, float f2) {
        if (f == f2) {
            return null;
        }
        C3640s.f15405a.mo6441e(view, f);
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, C3640s.f15406b, f2);
        ofFloat.addListener(new C3623b(view));
        mo6462a(new C3622a(this, view));
        return ofFloat;
    }

    @Override // tencent.p459o1.AbstractC3628h
    /* renamed from: g */
    public void mo6458g(TransitionValues pVar) {
        m6499H(pVar);
        pVar.f15397a.put("android:fade:transitionAlpha", Float.valueOf(C3640s.m6447a(pVar.f15398b)));
    }
}
