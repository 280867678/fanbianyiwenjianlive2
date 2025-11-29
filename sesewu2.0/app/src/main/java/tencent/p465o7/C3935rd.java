package tencent.p465o7;

import java.util.List;
import java.util.concurrent.Callable;
import tencent.p681v6.C5817h0;

/* compiled from: com.google.android.gms:play-services-measurement@@20.1.2 */
/* renamed from: tencent.o7.rd */
/* loaded from: classes.dex */
public final class C3935rd extends AbstractC3801j {

    /* renamed from: c */
    public final Callable f16056c;

    public C3935rd(Callable callable) {
        super("internal.appMetadata");
        this.f16056c = callable;
    }

    @Override // tencent.p465o7.AbstractC3801j
    /* renamed from: a */
    public final AbstractC3891p mo5609a(C3806j4 j4Var, List list) {
        try {
            return C5817h0.m2512H0(this.f16056c.call());
        } catch (Exception unused) {
            return AbstractC3891p.f15993G;
        }
    }
}
