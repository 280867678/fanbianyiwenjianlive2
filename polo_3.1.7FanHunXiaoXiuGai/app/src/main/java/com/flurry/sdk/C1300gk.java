package com.flurry.sdk;

import com.flurry.android.FlurryEventRecordStatus;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: com.flurry.sdk.gk */
/* loaded from: classes.dex */
public final class C1300gk extends AbstractC1394jn {

    /* renamed from: a */
    public static final AtomicInteger f2945a = new AtomicInteger(0);

    /* renamed from: com.flurry.sdk.gk$a */
    /* loaded from: classes.dex */
    public enum EnumC1301a {
        RECOVERABLE_ERROR(1),
        CAUGHT_EXCEPTION(2),
        UNRECOVERABLE_CRASH(3);
        

        /* renamed from: d */
        public int f2950d;

        EnumC1301a(int i) {
            this.f2950d = i;
        }
    }

    /* renamed from: com.flurry.sdk.gk$b */
    /* loaded from: classes.dex */
    public enum EnumC1302b {
        NO_LOG(0),
        ANDROID_LOG_ATTACHED(2),
        NATIVE_CRASH_ATTACHED(3);
        

        /* renamed from: d */
        public int f2955d;

        EnumC1302b(int i) {
            this.f2955d = i;
        }
    }

    public C1300gk(AbstractC1396jp jpVar) {
        super(jpVar);
    }

    /* renamed from: b */
    public static AtomicInteger m19364b() {
        return f2945a;
    }

    @Override // com.flurry.sdk.AbstractC1397jq
    /* renamed from: a */
    public final EnumC1395jo mo19325a() {
        return EnumC1395jo.ANALYTICS_ERROR;
    }

    /* renamed from: a */
    public static FlurryEventRecordStatus m19367a(C0977aa aaVar) {
        int i;
        int i2;
        if (aaVar == null) {
            C1150cy.m19595d("StreamingErrorFrame", "Error is null, do not send the frame.");
            return FlurryEventRecordStatus.kFlurryEventFailed;
        }
        boolean equals = EnumC1430y.UNCAUGHT_EXCEPTION_ID.f3236c.equals(aaVar.f2158a);
        List<C1427v> list = equals ? aaVar.f2165h : null;
        int incrementAndGet = f2945a.incrementAndGet();
        String str = aaVar.f2158a;
        long j = aaVar.f2159b;
        String str2 = aaVar.f2160c;
        String str3 = aaVar.f2161d;
        String a = m19365a(aaVar.f2162e);
        String str4 = aaVar.f2158a;
        if (aaVar.f2162e != null) {
            if (EnumC1430y.UNCAUGHT_EXCEPTION_ID.f3236c.equals(str4)) {
                i = EnumC1301a.UNRECOVERABLE_CRASH.f2950d;
            } else {
                i = EnumC1301a.CAUGHT_EXCEPTION.f2950d;
            }
        } else if (EnumC1430y.NATIVE_CRASH.f3236c.equals(str4)) {
            i = EnumC1301a.UNRECOVERABLE_CRASH.f2950d;
        } else {
            i = EnumC1301a.RECOVERABLE_ERROR.f2950d;
        }
        if (aaVar.f2162e == null) {
            i2 = EnumC1302b.NO_LOG.f2955d;
        } else {
            i2 = EnumC1302b.ANDROID_LOG_ATTACHED.f2955d;
        }
        C1300gk gkVar = new C1300gk(new C1303gl(incrementAndGet, str, j, str2, str3, a, i, i2, aaVar.f2163f, aaVar.f2164g, C1428w.m19287b(), list, "", ""));
        if (equals) {
            C1237fb.m19463a().f2808b.f2822a.m19424b(gkVar);
        } else {
            C1237fb.m19463a().m19462a(gkVar);
        }
        return FlurryEventRecordStatus.kFlurryEventRecorded;
    }

    /* renamed from: a */
    public static C1300gk m19366a(C1303gl glVar) {
        return new C1300gk(glVar);
    }

    /* renamed from: a */
    public static String m19365a(Throwable th) {
        if (th == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        for (StackTraceElement stackTraceElement : th.getStackTrace()) {
            sb.append(stackTraceElement);
            sb.append(C1238fc.f2811a);
        }
        if (th.getCause() != null) {
            sb.append(C1238fc.f2811a);
            sb.append("Caused by: ");
            for (StackTraceElement stackTraceElement2 : th.getCause().getStackTrace()) {
                sb.append(stackTraceElement2);
                sb.append(C1238fc.f2811a);
            }
        }
        return sb.toString();
    }
}
