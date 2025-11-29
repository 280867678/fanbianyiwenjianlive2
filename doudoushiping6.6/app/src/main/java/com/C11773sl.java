package com;

import arm.eh;
import java.math.BigInteger;

/* compiled from: ۢۖۖۢۖۢۖۢۢۖۖۖۢۖۢۢۢۢۖۢۢۖۖۖۖۖۖۖۖۖ */
/* renamed from: com.sl */
/* loaded from: classes6.dex */
public class C11773sl extends eh<BigInteger> {
    /* renamed from: a */
    public Object m32894a(C4682fX fXVar) {
        if (fXVar.mo43601A() == EnumC5175gF.NULL) {
            fXVar.mo43583x();
            return null;
        }
        try {
            return new BigInteger(fXVar.mo43582y());
        } catch (NumberFormatException e) {
            throw new C2403aW(e);
        }
    }

    /* renamed from: a */
    public void m32893a(C7606hq hqVar, Object obj) {
        hqVar.mo43530a((BigInteger) obj);
    }
}
