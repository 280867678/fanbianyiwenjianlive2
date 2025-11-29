package com.google.android.exoplayer2.util;

import android.content.Context;

/* renamed from: com.google.android.exoplayer2.util.cc */
/* loaded from: classes6.dex */
public final class C1281cc {
    public static boolean OooO00o(String str) {
        Context OooO00o = C1742p9.OooO00o();
        if (OooO00o != null) {
            return OooO00o.checkCallingOrSelfPermission(str) == 0;
        }
        C1779qa.OooO0OO(6, "PermissionUtil", "Context is null when checking permission.");
        return false;
    }
}
