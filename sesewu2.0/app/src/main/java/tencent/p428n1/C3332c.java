package tencent.p428n1;

import android.animation.Animator;
import tencent.p428n1.C3333d;

/* compiled from: CircularProgressDrawable.java */
/* renamed from: tencent.n1.c */
/* loaded from: classes.dex */
public class C3332c implements Animator.AnimatorListener {

    /* renamed from: a */
    public final /* synthetic */ C3333d.C3334a f14149a;
    public final /* synthetic */ C3333d this$0;

    public C3332c(C3333d dVar, C3333d.C3334a aVar) {
        this.this$0 = dVar;
        this.f14149a = aVar;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animator) {
        this.this$0.m6909a(1.0f, this.f14149a, true);
        C3333d.C3334a aVar = this.f14149a;
        aVar.f14169k = aVar.f14163e;
        aVar.f14170l = aVar.f14164f;
        aVar.f14171m = aVar.f14165g;
        aVar.m6905a((aVar.f14168j + 1) % aVar.f14167i.length);
        C3333d dVar = this.this$0;
        if (dVar.f14158f) {
            dVar.f14158f = false;
            animator.cancel();
            animator.setDuration(1332L);
            animator.start();
            this.f14149a.m6904b(false);
            return;
        }
        dVar.f14157e += 1.0f;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        this.this$0.f14157e = 0.0f;
    }
}
