package tencent.p740x3;

import tencent.p740x3.C6572r2;

/* renamed from: tencent.x3.c5 */
/* loaded from: classes.dex */
public final class C6369c5 implements AbstractC6480k7<C6389e> {
    @Override // tencent.p740x3.AbstractC6480k7
    /* renamed from: a */
    public final void mo1472a(C6389e eVar) {
        C6389e eVar2 = eVar;
        if (eVar2 != null) {
            C6633w0.m1499a();
            int i = C6572r2.EnumC6573a.AGENT_REPORT_TYPE_MAIN_DEVICE.f24607d;
            C6503n nVar = eVar2.f24199d;
            if (nVar != null && nVar.f24430a) {
                i = C6572r2.EnumC6573a.AGENT_REPORT_TYPE_INSTANT_APP.f24607d;
            }
            C6555q2.m1529a().m1528b(new C6549p6(new C6560q6(eVar2.f24196a, i, eVar2.f24197b, eVar2.f24198c)));
        }
        "SessionInfoData".concat(String.valueOf(eVar2));
    }
}
