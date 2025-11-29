package tencent.p435n8;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* renamed from: tencent.n8.r */
/* loaded from: classes.dex */
public class LinearIndeterminateDisjointAnimatorDelegate extends AnimatorListenerAdapter {
    public final /* synthetic */ C3425s this$0;

    public LinearIndeterminateDisjointAnimatorDelegate(C3425s sVar) {
        this.this$0 = sVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        super.onAnimationEnd(animator);
        C3425s sVar = this.this$0;
        if (sVar.f14740j) {
            sVar.f14734d.setRepeatCount(-1);
            C3425s sVar2 = this.this$0;
            sVar2.f14741k.mo5034a(sVar2.f14716a);
            this.this$0.f14740j = false;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animator) {
        super.onAnimationRepeat(animator);
        C3425s sVar = this.this$0;
        sVar.f14737g = (sVar.f14737g + 1) % sVar.f14736f.f14673c.length;
        sVar.f14738h = true;
    }
}
