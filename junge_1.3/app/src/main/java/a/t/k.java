package a.t;

import a.e.a;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* loaded from: classes.dex */
public class k extends AnimatorListenerAdapter {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ a f1437a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ j f1438b;

    public k(j jVar, a aVar) {
        this.f1438b = jVar;
        this.f1437a = aVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        this.f1437a.remove(animator);
        this.f1438b.n.remove(animator);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        this.f1438b.n.add(animator);
    }
}
