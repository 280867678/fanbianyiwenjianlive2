package tencent.p435n8;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* renamed from: tencent.n8.p */
/* loaded from: classes.dex */
public class LinearIndeterminateContiguousAnimatorDelegate extends AnimatorListenerAdapter {
    public final /* synthetic */ C3423q this$0;

    public LinearIndeterminateContiguousAnimatorDelegate(C3423q qVar) {
        this.this$0 = qVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animator) {
        super.onAnimationRepeat(animator);
        C3423q qVar = this.this$0;
        qVar.f14728g = (qVar.f14728g + 1) % qVar.f14727f.f14673c.length;
        qVar.f14729h = true;
    }
}
