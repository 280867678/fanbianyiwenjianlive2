package tencent.p435n8;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* renamed from: tencent.n8.d */
/* loaded from: classes.dex */
public class CircularIndeterminateAnimatorDelegate extends AnimatorListenerAdapter {
    public final /* synthetic */ C3416f this$0;

    public CircularIndeterminateAnimatorDelegate(C3416f fVar) {
        this.this$0 = fVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animator) {
        super.onAnimationRepeat(animator);
        C3416f fVar = this.this$0;
        fVar.f14690h = (fVar.f14690h + 4) % fVar.f14689g.f14673c.length;
    }
}
