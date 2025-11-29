package tencent.p768y0;

import tencent.p643u.ArrayMap;
import tencent.p768y0.SpecialEffectsController;

/* compiled from: DefaultSpecialEffectsController.java */
/* renamed from: tencent.y0.h */
/* loaded from: classes.dex */
public class RunnableC6880h implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ SpecialEffectsController.C6925d f25926a;

    /* renamed from: b */
    public final /* synthetic */ SpecialEffectsController.C6925d f25927b;

    /* renamed from: c */
    public final /* synthetic */ boolean f25928c;

    /* renamed from: d */
    public final /* synthetic */ ArrayMap f25929d;

    public RunnableC6880h(DefaultSpecialEffectsController cVar, SpecialEffectsController.C6925d dVar, SpecialEffectsController.C6925d dVar2, boolean z, ArrayMap aVar) {
        this.f25926a = dVar;
        this.f25927b = dVar2;
        this.f25928c = z;
        this.f25929d = aVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        C6906q0.m883c(this.f25926a.f26150c, this.f25927b.f26150c, this.f25928c, this.f25929d, false);
    }
}
