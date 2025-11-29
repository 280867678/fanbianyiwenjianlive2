package com.google.android.exoplayer2.util;

/* renamed from: com.google.android.exoplayer2.util.xw */
/* loaded from: classes5.dex */
public class C2053xw {
    public AbstractC1729ox OooO00o(C1799qw qwVar) {
        return qwVar;
    }

    public AbstractC1656mx OooO0O0(Class cls) {
        return new C1655mw(cls);
    }

    public AbstractC1692nx OooO0OO(Class cls, String str) {
        return new C1980vw(cls, str);
    }

    public String OooO0Oo(AbstractC1764pw pwVar) {
        String obj = pwVar.getClass().getGenericInterfaces()[0].toString();
        return obj.startsWith("kotlin.jvm.functions.") ? obj.substring(21) : obj;
    }

    public String OooO0o0(AbstractC1943uw uwVar) {
        return OooO0Oo(uwVar);
    }
}
