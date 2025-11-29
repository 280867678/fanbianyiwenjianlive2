package com;

import arm.al;
import java.net.Socket;
import java.util.Iterator;

/* compiled from: ۢۖۢۖۖۢۖۖۢۢۢۖۖۢۢۖۖۖۖۖۖۖۖۢۖۢۖۢۖۢ */
/* renamed from: com.ez */
/* loaded from: classes6.dex */
public class C4657ez extends AbstractC4656ey {
    @Override // com.AbstractC4656ey
    /* renamed from: a */
    public void mo55180a(C3965cf cfVar, String str, String str2) {
        cfVar.f11649a.add(str);
        cfVar.f11649a.add(str2.trim());
    }

    @Override // com.AbstractC4656ey
    /* renamed from: a */
    public Socket mo55179a(C8586oT oTVar, C7660iZ iZVar, C4377dQ dQVar) {
        Iterator<al> it2 = oTVar.f27678d.iterator();
        while (it2.hasNext()) {
            C2414ah ahVar = (C2414ah) it2.next();
            if (ahVar.m67768a(iZVar, (C8062lf) null) && ahVar.m67774a() && ahVar != dQVar.m55976b()) {
                if (dQVar.f12833i == null && dQVar.f12831g.f4551n.size() == 1) {
                    Socket a = dQVar.m55977a(true, false, false);
                    dQVar.f12831g = ahVar;
                    ahVar.f4551n.add(dQVar.f12831g.f4551n.get(0));
                    return a;
                }
                throw new IllegalStateException();
            }
        }
        return null;
    }

    @Override // com.AbstractC4656ey
    /* renamed from: a */
    public C2414ah mo55178a(C8586oT oTVar, C7660iZ iZVar, C4377dQ dQVar, C8062lf lfVar) {
        Iterator<al> it2 = oTVar.f27678d.iterator();
        while (it2.hasNext()) {
            C2414ah ahVar = (C2414ah) it2.next();
            if (ahVar.m67768a(iZVar, lfVar)) {
                dQVar.m55981a(ahVar);
                return ahVar;
            }
        }
        return null;
    }
}
