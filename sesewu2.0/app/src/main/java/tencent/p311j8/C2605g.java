package tencent.p311j8;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import tencent.p311j8.C2606h;

/* compiled from: FloatingActionButtonImpl.java */
/* renamed from: tencent.j8.g */
/* loaded from: classes.dex */
public class C2605g extends AnimatorListenerAdapter {

    /* renamed from: a */
    public final /* synthetic */ boolean f11628a;

    /* renamed from: b */
    public final /* synthetic */ C2606h.AbstractC2612f f11629b;
    public final /* synthetic */ C2606h this$0;

    public C2605g(C2606h hVar, boolean z, C2606h.AbstractC2612f fVar) {
        this.this$0 = hVar;
        this.f11628a = z;
        this.f11629b = fVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        C2606h hVar = this.this$0;
        hVar.f11662u = 0;
        hVar.f11656o = null;
        C2606h.AbstractC2612f fVar = this.f11629b;
        if (fVar != null) {
            FloatingActionButton eVar = (FloatingActionButton) fVar;
            eVar.f11624a.mo117b(eVar.this$0);
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        this.this$0.f11666y.m11753b(0, this.f11628a);
        C2606h hVar = this.this$0;
        hVar.f11662u = 2;
        hVar.f11656o = animator;
    }
}
