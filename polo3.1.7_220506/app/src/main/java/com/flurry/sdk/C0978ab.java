package com.flurry.sdk;

import java.lang.Thread;
import java.util.Collections;
import java.util.Map;

/* renamed from: com.flurry.sdk.ab */
/* loaded from: classes.dex */
public final class C0978ab extends C1409m<C0977aa> implements Thread.UncaughtExceptionHandler {

    /* renamed from: a */
    public C1428w f2166a = new C1428w();

    /* renamed from: b */
    public boolean f2167b = false;

    public C0978ab() {
        super("FlurryErrorProvider");
        C1431z a = C1431z.m19277a();
        synchronized (a.f3239b) {
            a.f3239b.put(this, null);
        }
    }

    /* renamed from: a */
    public final void m19896a(String str, long j, String str2, String str3, Throwable th, Map<String, String> map, Map<String, String> map2) {
        notifyObservers(new C0977aa(str, j, str2, str3, th, map, map2, Collections.emptyList()));
    }

    @Override // com.flurry.sdk.C1409m
    public final void destroy() {
        super.destroy();
        C1431z.m19276b();
        C1428w wVar = this.f2166a;
        if (wVar != null) {
            wVar.f3230a = null;
            this.f2166a = null;
        }
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public final void uncaughtException(Thread thread, Throwable th) {
        String str;
        th.printStackTrace();
        long currentTimeMillis = System.currentTimeMillis();
        if (this.f2167b) {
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
            notifyObservers(new C0977aa(EnumC1430y.UNCAUGHT_EXCEPTION_ID.f3236c, currentTimeMillis, str, th.getClass().getName(), th, C1429x.m19286a(), null, this.f2166a.m19290a()));
        }
    }
}
