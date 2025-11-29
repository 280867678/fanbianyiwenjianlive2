package tencent.p155e8;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* renamed from: tencent.e8.a */
/* loaded from: classes.dex */
public final class CircularRevealCompat extends AnimatorListenerAdapter {

    /* renamed from: a */
    public final /* synthetic */ CircularRevealWidget f8433a;

    public CircularRevealCompat(CircularRevealWidget cVar) {
        this.f8433a = cVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        this.f8433a.mo8893a();
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        this.f8433a.mo8892d();
    }
}
