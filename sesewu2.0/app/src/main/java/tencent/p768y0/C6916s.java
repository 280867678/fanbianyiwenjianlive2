package tencent.p768y0;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewGroup;
import tencent.p334k0.CancellationSignal;
import tencent.p768y0.C6906q0;
import tencent.p768y0.Fragment;
import tencent.p768y0.FragmentManager;

/* compiled from: FragmentAnim.java */
/* renamed from: tencent.y0.s */
/* loaded from: classes.dex */
public class C6916s extends AnimatorListenerAdapter {

    /* renamed from: a */
    public final /* synthetic */ ViewGroup f26112a;

    /* renamed from: b */
    public final /* synthetic */ View f26113b;

    /* renamed from: c */
    public final /* synthetic */ Fragment f26114c;

    /* renamed from: d */
    public final /* synthetic */ C6906q0.AbstractC6907a f26115d;

    /* renamed from: e */
    public final /* synthetic */ CancellationSignal f26116e;

    public C6916s(ViewGroup viewGroup, View view, Fragment mVar, C6906q0.AbstractC6907a aVar, CancellationSignal aVar2) {
        this.f26112a = viewGroup;
        this.f26113b = view;
        this.f26114c = mVar;
        this.f26115d = aVar;
        this.f26116e = aVar2;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        this.f26112a.endViewTransition(this.f26113b);
        Fragment mVar = this.f26114c;
        Fragment.C6893b bVar = mVar.f25997S;
        Animator animator2 = bVar == null ? null : bVar.f26035b;
        mVar.m938Q0(null);
        if (animator2 != null && this.f26112a.indexOfChild(this.f26113b) < 0) {
            ((FragmentManager.C6855d) this.f26115d).m1026a(this.f26114c, this.f26116e);
        }
    }
}
