package com;

import arm.ci;
import arm.eh;
import arm.tg;
import java.util.Iterator;
import java.util.Map;

/* compiled from: ۖۢۖۖۢۖۖۢۖۢۢۖۢۖۢۢۢۖۖۢۢۢۢۖۖۢۢۖۖۢ */
/* renamed from: com.sy */
/* loaded from: classes6.dex */
public class C12055sy extends eh<tg> {
    /* renamed from: a */
    public AbstractC8512mz m31505a(C4682fX fXVar) {
        int ordinal = fXVar.mo43601A().ordinal();
        if (ordinal == 0) {
            C8084mA mAVar = new C8084mA();
            fXVar.mo43595j();
            while (fXVar.mo43590q()) {
                tg a = m31505a(fXVar);
                if (a == null) {
                    a = C11372qE.f38928a;
                }
                mAVar.f26295a.add(a);
            }
            fXVar.mo43593n();
            return mAVar;
        } else if (ordinal == 2) {
            C11464rr rrVar = new C11464rr();
            fXVar.mo43594k();
            while (fXVar.mo43590q()) {
                String w = fXVar.mo43584w();
                AbstractC8512mz a2 = m31505a(fXVar);
                ci<String, tg> ciVar = rrVar.f39215a;
                if (a2 == null) {
                    a2 = C11372qE.f38928a;
                }
                ciVar.put(w, a2);
            }
            fXVar.mo43592o();
            return rrVar;
        } else if (ordinal == 5) {
            return new C11496sW(fXVar.mo43582y());
        } else {
            if (ordinal == 6) {
                return new C11496sW(new C2404aX(fXVar.mo43582y()));
            }
            if (ordinal == 7) {
                return new C11496sW(Boolean.valueOf(fXVar.mo43588s()));
            }
            if (ordinal == 8) {
                fXVar.mo43583x();
                return C11372qE.f38928a;
            }
            throw new IllegalArgumentException();
        }
    }

    /* renamed from: a */
    public void m31503a(C7606hq hqVar, AbstractC8512mz mzVar) {
        if (mzVar == null || (mzVar instanceof C11372qE)) {
            hqVar.mo43521o();
        } else if (mzVar instanceof C11496sW) {
            C11496sW a = mzVar.m42205a();
            Object obj = a.f39329a;
            if (obj instanceof Number) {
                hqVar.mo43530a(a.m33434c());
            } else if (obj instanceof Boolean) {
                hqVar.mo43529a(a.m33435b());
            } else {
                hqVar.mo43527d(a.m33433d());
            }
        } else {
            boolean z = mzVar instanceof C8084mA;
            if (z) {
                hqVar.mo43525k();
                if (z) {
                    Iterator<tg> it2 = ((C8084mA) mzVar).iterator();
                    while (it2.hasNext()) {
                        m31503a(hqVar, (AbstractC8512mz) it2.next());
                    }
                    hqVar.mo43523m();
                    return;
                }
                throw new IllegalStateException("Not a JSON Array: " + mzVar);
            }
            boolean z2 = mzVar instanceof C11464rr;
            if (z2) {
                hqVar.mo43524l();
                if (z2) {
                    for (Map.Entry entry : ((C11464rr) mzVar).f39215a.entrySet()) {
                        hqVar.mo43528b((String) entry.getKey());
                        m31503a(hqVar, (AbstractC8512mz) entry.getValue());
                    }
                    hqVar.mo43522n();
                    return;
                }
                throw new IllegalStateException("Not a JSON Object: " + mzVar);
            }
            StringBuilder a2 = C7565hQ.m44562a("Couldn't write ");
            a2.append(mzVar.getClass());
            throw new IllegalArgumentException(a2.toString());
        }
    }
}
