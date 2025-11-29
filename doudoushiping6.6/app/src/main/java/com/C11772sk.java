package com;

import arm.eh;
import java.math.BigDecimal;

/* compiled from: ۢۖۢۢۢۖۖۖۢۖۢۢۢۖۢۢۢۖۖۢۢۖۢۢۢۖۢۖۖۢ */
/* renamed from: com.sk */
/* loaded from: classes6.dex */
public class C11772sk extends eh<BigDecimal> {
    /* renamed from: a */
    public Object m32896a(C4682fX fXVar) {
        if (fXVar.mo43601A() == EnumC5175gF.NULL) {
            fXVar.mo43583x();
            return null;
        }
        try {
            return new BigDecimal(fXVar.mo43582y());
        } catch (NumberFormatException e) {
            throw new C2403aW(e);
        }
    }

    /* renamed from: a */
    public void m32895a(C7606hq hqVar, Object obj) {
        hqVar.mo43530a((BigDecimal) obj);
    }
}
