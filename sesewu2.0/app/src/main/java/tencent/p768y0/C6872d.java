package tencent.p768y0;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewGroup;
import tencent.p768y0.DefaultSpecialEffectsController;
import tencent.p768y0.SpecialEffectsController;

/* compiled from: DefaultSpecialEffectsController.java */
/* renamed from: tencent.y0.d */
/* loaded from: classes.dex */
public class C6872d extends AnimatorListenerAdapter {

    /* renamed from: a */
    public final /* synthetic */ ViewGroup f25886a;

    /* renamed from: b */
    public final /* synthetic */ View f25887b;

    /* renamed from: c */
    public final /* synthetic */ boolean f25888c;

    /* renamed from: d */
    public final /* synthetic */ SpecialEffectsController.C6925d f25889d;

    /* renamed from: e */
    public final /* synthetic */ DefaultSpecialEffectsController.C6869b f25890e;

    public C6872d(DefaultSpecialEffectsController cVar, ViewGroup viewGroup, View view, boolean z, SpecialEffectsController.C6925d dVar, DefaultSpecialEffectsController.C6869b bVar) {
        this.f25886a = viewGroup;
        this.f25887b = view;
        this.f25888c = z;
        this.f25889d = dVar;
        this.f25890e = bVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        this.f25886a.endViewTransition(this.f25887b);
        if (this.f25888c) {
            this.f25889d.f26148a.m817a(this.f25887b);
        }
        this.f25890e.m1015a();
    }
}
