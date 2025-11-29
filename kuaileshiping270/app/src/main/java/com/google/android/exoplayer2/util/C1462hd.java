package com.google.android.exoplayer2.util;

import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: com.google.android.exoplayer2.util.hd */
/* loaded from: classes6.dex */
public final class C1462hd extends AbstractC1395fg {
    public static final AtomicInteger OooO0o0 = new AtomicInteger(0);

    /* renamed from: com.google.android.exoplayer2.util.hd$OooO00o */
    /* loaded from: classes6.dex */
    public enum OooO00o {
        RECOVERABLE_ERROR(1),
        CAUGHT_EXCEPTION(2),
        UNRECOVERABLE_CRASH(3);
        
        public int OooO0Oo;

        OooO00o(int i) {
            this.OooO0Oo = i;
        }
    }

    /* renamed from: com.google.android.exoplayer2.util.hd$OooO0O0 */
    /* loaded from: classes6.dex */
    public enum OooO0O0 {
        NO_LOG(0),
        ANDROID_LOG_ATTACHED(2),
        NATIVE_CRASH_ATTACHED(3);
        
        public int OooO0Oo;

        OooO0O0(int i) {
            this.OooO0Oo = i;
        }
    }

    public C1462hd(AbstractC1465hg hgVar) {
        super(hgVar);
    }

    public static C1462hd OooO0o(C1496id idVar) {
        return new C1462hd(idVar);
    }

    public static EnumC1597l8 OooO0o0(C1741p8 p8Var) {
        int i;
        int i2;
        if (p8Var == null) {
            C1779qa.OooOOO("StreamingErrorFrame", "Error is null, do not send the frame.");
            return EnumC1597l8.kFlurryEventFailed;
        }
        boolean equals = EnumC1323dh.UNCAUGHT_EXCEPTION_ID.OooO0Oo.equals(p8Var.OooO00o);
        List<C1213ah> list = equals ? p8Var.OooO0oo : null;
        int incrementAndGet = OooO0o0.incrementAndGet();
        String str = p8Var.OooO00o;
        long j = p8Var.OooO0O0;
        String str2 = p8Var.OooO0OO;
        String str3 = p8Var.OooO0Oo;
        String OooO0oO = OooO0oO(p8Var.OooO0o0);
        String str4 = p8Var.OooO00o;
        if (p8Var.OooO0o0 != null) {
            if (EnumC1323dh.UNCAUGHT_EXCEPTION_ID.OooO0Oo.equals(str4)) {
                i = OooO00o.UNRECOVERABLE_CRASH.OooO0Oo;
            } else {
                i = OooO00o.CAUGHT_EXCEPTION.OooO0Oo;
            }
        } else if (EnumC1323dh.NATIVE_CRASH.OooO0Oo.equals(str4)) {
            i = OooO00o.UNRECOVERABLE_CRASH.OooO0Oo;
        } else {
            i = OooO00o.RECOVERABLE_ERROR.OooO0Oo;
        }
        int i3 = i;
        if (p8Var.OooO0o0 == null) {
            i2 = OooO0O0.NO_LOG.OooO0Oo;
        } else {
            i2 = OooO0O0.ANDROID_LOG_ATTACHED.OooO0Oo;
        }
        C1462hd hdVar = new C1462hd(new C1496id(incrementAndGet, str, j, str2, str3, OooO0oO, i3, i2, p8Var.OooO0o, p8Var.OooO0oO, C1249bh.OooO0OO(), list, "", ""));
        if (equals) {
            C1208ac.OooO00o().OooO00o.OooO00o.OooO0OO(hdVar);
        } else {
            C1208ac.OooO00o().OooO0O0(hdVar);
        }
        return EnumC1597l8.kFlurryEventRecorded;
    }

    public static String OooO0oO(Throwable th) {
        if (th == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        for (StackTraceElement stackTraceElement : th.getStackTrace()) {
            sb.append(stackTraceElement);
            sb.append(C1244bc.OooO00o);
        }
        if (th.getCause() != null) {
            sb.append(C1244bc.OooO00o);
            sb.append("Caused by: ");
            for (StackTraceElement stackTraceElement2 : th.getCause().getStackTrace()) {
                sb.append(stackTraceElement2);
                sb.append(C1244bc.OooO00o);
            }
        }
        return sb.toString();
    }

    public static AtomicInteger OooO0oo() {
        return OooO0o0;
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1499ig
    /* renamed from: a */
    public final EnumC1430gg mo938a() {
        return EnumC1430gg.ANALYTICS_ERROR;
    }
}
