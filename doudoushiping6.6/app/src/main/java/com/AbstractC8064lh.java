package com;

/* compiled from: ۢۢۖۢۖۖۖۖۢۖۢۢۖۖۖۖۢۢۢۢۢۢۖۖۖۢۖۖۖۢ */
/* renamed from: com.lh */
/* loaded from: classes6.dex */
public abstract class AbstractC8064lh implements AbstractC2608ak {

    /* renamed from: a */
    public final C4493dg f26231a;

    /* renamed from: b */
    public boolean f26232b;

    /* renamed from: c */
    public final /* synthetic */ C8070ln f26233c;

    public /* synthetic */ AbstractC8064lh(C8070ln lnVar, C8063lg lgVar) {
        this.f26233c = lnVar;
        this.f26231a = new C4493dg(this.f26233c.f26251c.mo26143b());
    }

    /* renamed from: a */
    public final void m43518a(boolean z) {
        C8070ln lnVar = this.f26233c;
        int i = lnVar.f26253e;
        if (i != 6) {
            if (i == 5) {
                lnVar.m43515a(this.f26231a);
                C8070ln lnVar2 = this.f26233c;
                lnVar2.f26253e = 6;
                C4377dQ dQVar = lnVar2.f26250b;
                if (dQVar != null) {
                    dQVar.m55978a(!z, lnVar2);
                    return;
                }
                return;
            }
            StringBuilder a = C7565hQ.m44562a("state: ");
            a.append(this.f26233c.f26253e);
            throw new IllegalStateException(a.toString());
        }
    }

    @Override // com.AbstractC2608ak
    /* renamed from: b */
    public C3991cl mo26143b() {
        return this.f26231a;
    }
}
