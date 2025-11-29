package b.b.a.a.d0;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import b.b.a.a.m.d;
import com.google.android.material.transformation.FabTransformationBehavior;

/* loaded from: classes.dex */
public class c extends AnimatorListenerAdapter {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ d f2086a;

    public c(FabTransformationBehavior fabTransformationBehavior, d dVar) {
        this.f2086a = dVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        d.e revealInfo = this.f2086a.getRevealInfo();
        revealInfo.f2140c = Float.MAX_VALUE;
        this.f2086a.setRevealInfo(revealInfo);
    }
}
