package com;

import arm.eh;

/* compiled from: ۖۢۢۢۖۢۖۖۢۢۢۢۢۖۖۢۢۢۖۖۖۢۢۢۢۢۖۖۖۢ */
/* renamed from: com.si */
/* loaded from: classes6.dex */
public class C11764si extends eh<Character> {
    /* renamed from: a */
    public Object m32900a(C4682fX fXVar) {
        if (fXVar.mo43601A() == EnumC5175gF.NULL) {
            fXVar.mo43583x();
            return null;
        }
        String y = fXVar.mo43582y();
        if (y.length() == 1) {
            return Character.valueOf(y.charAt(0));
        }
        throw new C2403aW(C7565hQ.m44560a("Expecting character, got: ", y));
    }

    /* renamed from: a */
    public void m32899a(C7606hq hqVar, Object obj) {
        Character ch = (Character) obj;
        hqVar.mo43527d(ch == null ? null : String.valueOf(ch));
    }
}
