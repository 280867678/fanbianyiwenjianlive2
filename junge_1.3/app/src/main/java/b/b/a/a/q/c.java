package b.b.a.a.q;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import b.b.a.a.q.d;

/* loaded from: classes.dex */
public class c extends AnimatorListenerAdapter {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ boolean f2216a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ d.f f2217b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ d f2218c;

    public c(d dVar, boolean z, d.f fVar) {
        this.f2218c = dVar;
        this.f2216a = z;
        this.f2217b = fVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        d dVar = this.f2218c;
        dVar.o = 0;
        dVar.j = null;
        d.f fVar = this.f2217b;
        if (fVar != null) {
            a aVar = (a) fVar;
            aVar.f2210a.b(aVar.f2211b);
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        this.f2218c.s.b(0, this.f2216a);
        d dVar = this.f2218c;
        dVar.o = 2;
        dVar.j = animator;
    }
}
