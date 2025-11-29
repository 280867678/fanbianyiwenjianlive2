package com.google.android.exoplayer2.util;

import com.google.android.exoplayer2.util.C1831rs;

/* loaded from: classes5.dex */
public final class z20 {
    public static final boolean OooO00o;

    static {
        Object obj;
        try {
            C1831rs.OooO00o oooO00o = C1831rs.OooO0Oo;
            obj = Class.forName("android.os.Build");
            C1831rs.OooO00o(obj);
        } catch (Throwable th) {
            C1831rs.OooO00o oooO00o2 = C1831rs.OooO0Oo;
            obj = C1868ss.OooO00o(th);
            C1831rs.OooO00o(obj);
        }
        OooO00o = C1831rs.OooO0Oo(obj);
    }

    public static final boolean OooO00o() {
        return OooO00o;
    }
}
