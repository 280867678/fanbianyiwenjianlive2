package tencent.p435n8;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: CircularIndeterminateAnimatorDelegate.java */
/* renamed from: tencent.n8.e */
/* loaded from: classes.dex */
public class C3415e extends AnimatorListenerAdapter {
    public final /* synthetic */ C3416f this$0;

    public C3415e(C3416f fVar) {
        this.this$0 = fVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        super.onAnimationEnd(animator);
        this.this$0.mo6800a();
        C3416f fVar = this.this$0;
        fVar.f14693k.mo5034a(fVar.f14716a);
    }
}
