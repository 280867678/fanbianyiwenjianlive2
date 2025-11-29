package tencent.p459o1;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: Transition.java */
/* renamed from: tencent.o1.j */
/* loaded from: classes.dex */
public class C3634j extends AnimatorListenerAdapter {
    public final /* synthetic */ AbstractC3628h this$0;

    public C3634j(AbstractC3628h hVar) {
        this.this$0 = hVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        this.this$0.m6485m();
        animator.removeListener(this);
    }
}
