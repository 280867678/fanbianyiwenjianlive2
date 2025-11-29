package tencent.p365l0;

import tencent.p210g0.ResourcesCompat;
import tencent.p241h0.TypefaceCompat;

/* compiled from: CallbackWithHandler.java */
/* renamed from: tencent.l0.b */
/* loaded from: classes.dex */
public class RunnableC3003b implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ C3012m f12989a;

    /* renamed from: b */
    public final /* synthetic */ int f12990b;

    public RunnableC3003b(C3004c cVar, C3012m mVar, int i) {
        this.f12989a = mVar;
        this.f12990b = i;
    }

    @Override // java.lang.Runnable
    public void run() {
        C3012m mVar = this.f12989a;
        int i = this.f12990b;
        ResourcesCompat eVar = ((TypefaceCompat.C2219a) mVar).f10036a;
        if (eVar != null) {
            eVar.mo5133d(i);
        }
    }
}
