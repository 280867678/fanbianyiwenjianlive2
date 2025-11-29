package com.google.android.exoplayer2.util;

import java.lang.Thread;
import java.util.Collections;
import java.util.Map;

/* renamed from: com.google.android.exoplayer2.util.q8 */
/* loaded from: classes6.dex */
public final class C1777q8 extends C1820rg<C1741p8> implements Thread.UncaughtExceptionHandler {
    public C1249bh OooOOO0 = new C1249bh();
    public boolean OooOOO = false;

    public C1777q8() {
        super("FlurryErrorProvider");
        C1359eh OooO00o = C1359eh.OooO00o();
        synchronized (OooO00o.OooO0O0) {
            OooO00o.OooO0O0.put(this, null);
        }
    }

    public final void OooOo0O(String str, long j, String str2, String str3, Throwable th, Map<String, String> map, Map<String, String> map2) {
        OooOOo(new C1741p8(str, j, str2, str3, th, map, map2, Collections.emptyList()));
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public final void uncaughtException(Thread thread, Throwable th) {
        String str;
        th.printStackTrace();
        long currentTimeMillis = System.currentTimeMillis();
        if (this.OooOOO) {
            StackTraceElement[] stackTrace = th.getStackTrace();
            if (stackTrace == null || stackTrace.length <= 0) {
                str = th.getMessage() != null ? th.getMessage() : "";
            } else {
                StringBuilder sb = new StringBuilder();
                if (th.getMessage() != null) {
                    sb.append(" (");
                    sb.append(th.getMessage());
                    sb.append(")\n");
                }
                str = sb.toString();
            }
            OooOOo(new C1741p8(EnumC1323dh.UNCAUGHT_EXCEPTION_ID.OooO0Oo, currentTimeMillis, str, th.getClass().getName(), th, C1286ch.OooO00o(), null, this.OooOOO0.OooO0O0()));
        }
    }
}
