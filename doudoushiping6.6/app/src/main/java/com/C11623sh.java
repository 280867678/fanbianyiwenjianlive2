package com;

import arm.eh;

/* compiled from: ۖۖۢۖۖۢۢۖۢۢۢۢۢۖۖۖۖۢۖۖۢۢۢۖۖۖۢۢۖۖ */
/* renamed from: com.sh */
/* loaded from: classes6.dex */
public class C11623sh extends eh<Number> {
    /* renamed from: a */
    public Object m33161a(C4682fX fXVar) {
        EnumC5175gF A = fXVar.mo43601A();
        int ordinal = A.ordinal();
        if (ordinal == 5 || ordinal == 6) {
            return new C2404aX(fXVar.mo43582y());
        }
        if (ordinal == 8) {
            fXVar.mo43583x();
            return null;
        }
        throw new C2403aW("Expecting number, got: " + A);
    }

    /* renamed from: a */
    public void m33160a(C7606hq hqVar, Object obj) {
        hqVar.mo43530a((Number) obj);
    }
}
