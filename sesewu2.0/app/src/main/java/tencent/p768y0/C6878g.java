package tencent.p768y0;

import android.view.View;
import android.view.ViewGroup;
import tencent.p334k0.CancellationSignal;
import tencent.p768y0.DefaultSpecialEffectsController;

/* compiled from: DefaultSpecialEffectsController.java */
/* renamed from: tencent.y0.g */
/* loaded from: classes.dex */
public class C6878g implements CancellationSignal.AbstractC2811a {

    /* renamed from: a */
    public final /* synthetic */ View f25910a;

    /* renamed from: b */
    public final /* synthetic */ ViewGroup f25911b;

    /* renamed from: c */
    public final /* synthetic */ DefaultSpecialEffectsController.C6869b f25912c;

    public C6878g(DefaultSpecialEffectsController cVar, View view, ViewGroup viewGroup, DefaultSpecialEffectsController.C6869b bVar) {
        this.f25910a = view;
        this.f25911b = viewGroup;
        this.f25912c = bVar;
    }

    @Override // tencent.p334k0.CancellationSignal.AbstractC2811a
    /* renamed from: a */
    public void mo818a() {
        this.f25910a.clearAnimation();
        this.f25911b.endViewTransition(this.f25910a);
        this.f25912c.m1015a();
    }
}
