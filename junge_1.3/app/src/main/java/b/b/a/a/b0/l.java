package b.b.a.a.b0;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* loaded from: classes.dex */
public class l extends AnimatorListenerAdapter {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ h f2002a;

    public l(h hVar) {
        this.f2002a = hVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        h hVar = this.f2002a;
        hVar.f2005c.setChecked(hVar.j);
        this.f2002a.p.start();
    }
}
