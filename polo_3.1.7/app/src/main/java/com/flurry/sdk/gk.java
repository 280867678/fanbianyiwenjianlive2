package com.flurry.sdk;

import com.flurry.android.FlurryEventRecordStatus;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes.dex */
public final class gk extends jn {

    /* renamed from: a  reason: collision with root package name */
    public static final AtomicInteger f2131a = new AtomicInteger(0);

    /* loaded from: classes.dex */
    public enum a {
        RECOVERABLE_ERROR(1),
        CAUGHT_EXCEPTION(2),
        UNRECOVERABLE_CRASH(3);
        

        /* renamed from: d  reason: collision with root package name */
        public int f2136d;

        a(int i2) {
            this.f2136d = i2;
        }
    }

    /* loaded from: classes.dex */
    public enum b {
        NO_LOG(0),
        ANDROID_LOG_ATTACHED(2),
        NATIVE_CRASH_ATTACHED(3);
        

        /* renamed from: d  reason: collision with root package name */
        public int f2141d;

        b(int i2) {
            this.f2141d = i2;
        }
    }

    public gk(jp jpVar) {
        super(jpVar);
    }

    public static AtomicInteger b() {
        return f2131a;
    }

    @Override // com.flurry.sdk.jq
    public final jo a() {
        return jo.ANALYTICS_ERROR;
    }

    public static FlurryEventRecordStatus a(aa aaVar) {
        int i2;
        int i3;
        if (aaVar == null) {
            cy.d("StreamingErrorFrame", "Error is null, do not send the frame.");
            return FlurryEventRecordStatus.kFlurryEventFailed;
        }
        boolean equals = y.UNCAUGHT_EXCEPTION_ID.f2368c.equals(aaVar.f1401a);
        List<v> list = equals ? aaVar.f1408h : null;
        int incrementAndGet = f2131a.incrementAndGet();
        String str = aaVar.f1401a;
        long j = aaVar.f1402b;
        String str2 = aaVar.f1403c;
        String str3 = aaVar.f1404d;
        String a2 = a(aaVar.f1405e);
        String str4 = aaVar.f1401a;
        if (aaVar.f1405e != null) {
            if (y.UNCAUGHT_EXCEPTION_ID.f2368c.equals(str4)) {
                i2 = a.UNRECOVERABLE_CRASH.f2136d;
            } else {
                i2 = a.CAUGHT_EXCEPTION.f2136d;
            }
        } else if (y.NATIVE_CRASH.f2368c.equals(str4)) {
            i2 = a.UNRECOVERABLE_CRASH.f2136d;
        } else {
            i2 = a.RECOVERABLE_ERROR.f2136d;
        }
        if (aaVar.f1405e == null) {
            i3 = b.NO_LOG.f2141d;
        } else {
            i3 = b.ANDROID_LOG_ATTACHED.f2141d;
        }
        gk gkVar = new gk(new gl(incrementAndGet, str, j, str2, str3, a2, i2, i3, aaVar.f1406f, aaVar.f1407g, w.b(), list, "", ""));
        if (equals) {
            fb.a().f2006b.f2020a.b(gkVar);
        } else {
            fb.a().a(gkVar);
        }
        return FlurryEventRecordStatus.kFlurryEventRecorded;
    }

    public static gk a(gl glVar) {
        return new gk(glVar);
    }

    public static String a(Throwable th) {
        if (th == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        for (StackTraceElement stackTraceElement : th.getStackTrace()) {
            sb.append(stackTraceElement);
            sb.append(fc.f2009a);
        }
        if (th.getCause() != null) {
            sb.append(fc.f2009a);
            sb.append("Caused by: ");
            for (StackTraceElement stackTraceElement2 : th.getCause().getStackTrace()) {
                sb.append(stackTraceElement2);
                sb.append(fc.f2009a);
            }
        }
        return sb.toString();
    }
}
