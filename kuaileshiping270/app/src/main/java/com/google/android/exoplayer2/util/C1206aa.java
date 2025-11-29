package com.google.android.exoplayer2.util;

/* renamed from: com.google.android.exoplayer2.util.aa */
/* loaded from: classes6.dex */
public final class C1206aa {
    public static C1206aa OooO00o;

    public static synchronized C1206aa OooO00o() {
        C1206aa aaVar;
        synchronized (C1206aa.class) {
            if (OooO00o == null) {
                OooO00o = new C1206aa();
            }
            aaVar = OooO00o;
        }
        return aaVar;
    }
}
