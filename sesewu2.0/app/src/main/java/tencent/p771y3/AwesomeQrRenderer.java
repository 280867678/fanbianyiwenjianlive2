package tencent.p771y3;

import tencent.p455ns.Unit;
import tencent.p672us.AbstractC5675l;
import tencent.p703vs.C5964j;
import tencent.p771y3.RenderResult;
import tencent.p802z3.RenderOption;

/* renamed from: tencent.y3.a */
/* loaded from: classes.dex */
public final class AwesomeQrRenderer implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ RenderOption f26262a;

    /* renamed from: b */
    public final /* synthetic */ AbstractC5675l f26263b;

    /* renamed from: c */
    public final /* synthetic */ AbstractC5675l f26264c;

    public AwesomeQrRenderer(RenderOption aVar, AbstractC5675l lVar, AbstractC5675l lVar2) {
        this.f26262a = aVar;
        this.f26263b = lVar;
        this.f26264c = lVar2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            RenderOption aVar = this.f26262a;
            C5964j.m2152f(aVar, "renderOptions");
            RenderResult cVar = new RenderResult(C6937b.m754c(aVar, null), null, RenderResult.EnumC6938a.Still);
            AbstractC5675l lVar = this.f26263b;
            if (lVar != null) {
                Unit mVar = (Unit) lVar.mo49a(cVar);
            }
        } catch (Exception e) {
            AbstractC5675l lVar2 = this.f26264c;
            if (lVar2 != null) {
                Unit mVar2 = (Unit) lVar2.mo49a(e);
            }
        }
    }
}
