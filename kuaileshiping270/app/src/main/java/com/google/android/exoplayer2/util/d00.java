package com.google.android.exoplayer2.util;

import com.google.android.exoplayer2.util.C1831rs;

/* loaded from: classes5.dex */
public final class d00 {
    public static final String OooO00o(Object obj) {
        return obj.getClass().getSimpleName();
    }

    public static final String OooO0O0(Object obj) {
        return Integer.toHexString(System.identityHashCode(obj));
    }

    public static final String OooO0OO(AbstractC1476hu<?> huVar) {
        String str;
        if (huVar instanceof v20) {
            return huVar.toString();
        }
        try {
            C1831rs.OooO00o oooO00o = C1831rs.OooO0Oo;
            String str2 = huVar + '@' + OooO0O0(huVar);
            C1831rs.OooO00o(str2);
            str = str2;
        } catch (Throwable th) {
            C1831rs.OooO00o oooO00o2 = C1831rs.OooO0Oo;
            Object OooO00o = C1868ss.OooO00o(th);
            C1831rs.OooO00o(OooO00o);
            str = OooO00o;
        }
        Throwable OooO0O0 = C1831rs.OooO0O0(str);
        String str3 = str;
        if (OooO0O0 != null) {
            str3 = huVar.getClass().getName() + '@' + OooO0O0(huVar);
        }
        return (String) str3;
    }
}
