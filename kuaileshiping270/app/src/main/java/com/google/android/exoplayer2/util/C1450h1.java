package com.google.android.exoplayer2.util;

import com.tencent.mmkv.MMKV;

/* renamed from: com.google.android.exoplayer2.util.h1 */
/* loaded from: classes3.dex */
public final class C1450h1 {
    public static final C1450h1 OooO0O0 = new C1450h1();
    public static MMKV OooO00o = MMKV.OooO0oo();

    public static /* synthetic */ String OooO0Oo(C1450h1 h1Var, String str, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = "";
        }
        return h1Var.OooO0OO(str, str2);
    }

    public final int OooO00o(String str) {
        C1907tw.OooO0o0(str, "key");
        MMKV mmkv = OooO00o;
        if (mmkv != null) {
            return mmkv.OooO0OO(str, 0);
        }
        return 0;
    }

    public final long OooO0O0(String str) {
        C1907tw.OooO0o0(str, "key");
        MMKV mmkv = OooO00o;
        if (mmkv != null) {
            return mmkv.OooO0Oo(str, 0L);
        }
        return 0L;
    }

    public final String OooO0OO(String str, String str2) {
        String OooO0o0;
        C1907tw.OooO0o0(str, "key");
        C1907tw.OooO0o0(str2, "dv");
        MMKV mmkv = OooO00o;
        return (mmkv == null || (OooO0o0 = mmkv.OooO0o0(str, str2)) == null) ? "" : OooO0o0;
    }

    public final void OooO0o0(String str, Object obj) {
        C1907tw.OooO0o0(str, "key");
        if (obj instanceof String) {
            MMKV mmkv = OooO00o;
            if (mmkv != null) {
                mmkv.OooOOOo(str, (String) obj);
            }
        } else if (obj instanceof Float) {
            MMKV mmkv2 = OooO00o;
            if (mmkv2 != null) {
                mmkv2.OooOOO0(str, ((Number) obj).floatValue());
            }
        } else if (obj instanceof Boolean) {
            MMKV mmkv3 = OooO00o;
            if (mmkv3 != null) {
                mmkv3.OooOOo(str, ((Boolean) obj).booleanValue());
            }
        } else if (obj instanceof Integer) {
            MMKV mmkv4 = OooO00o;
            if (mmkv4 != null) {
                mmkv4.OooOOO(str, ((Number) obj).intValue());
            }
        } else if (obj instanceof Long) {
            MMKV mmkv5 = OooO00o;
            if (mmkv5 != null) {
                mmkv5.OooOOOO(str, ((Number) obj).longValue());
            }
        } else if (obj instanceof Double) {
            MMKV mmkv6 = OooO00o;
            if (mmkv6 != null) {
                mmkv6.OooOO0o(str, ((Number) obj).doubleValue());
            }
        } else if (obj instanceof byte[]) {
            MMKV mmkv7 = OooO00o;
            if (mmkv7 != null) {
                mmkv7.OooOOoo(str, (byte[]) obj);
            }
        } else {
            if (obj instanceof Void) {
            }
        }
    }
}
