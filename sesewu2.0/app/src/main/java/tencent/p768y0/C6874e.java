package tencent.p768y0;

import android.animation.Animator;
import tencent.p334k0.CancellationSignal;

/* compiled from: DefaultSpecialEffectsController.java */
/* renamed from: tencent.y0.e */
/* loaded from: classes.dex */
public class C6874e implements CancellationSignal.AbstractC2811a {

    /* renamed from: a */
    public final /* synthetic */ Animator f25899a;

    public C6874e(DefaultSpecialEffectsController cVar, Animator animator) {
        this.f25899a = animator;
    }

    @Override // tencent.p334k0.CancellationSignal.AbstractC2811a
    /* renamed from: a */
    public void mo818a() {
        this.f25899a.end();
    }
}
