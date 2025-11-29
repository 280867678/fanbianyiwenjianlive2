package com.flurry.sdk;

import java.lang.Thread;
import java.util.Collections;
import java.util.Map;

/* loaded from: classes.dex */
public final class ab extends m<aa> implements Thread.UncaughtExceptionHandler {

    /* renamed from: a  reason: collision with root package name */
    public w f1409a = new w();

    /* renamed from: b  reason: collision with root package name */
    public boolean f1410b = false;

    public ab() {
        super("FlurryErrorProvider");
        z a2 = z.a();
        synchronized (a2.f2371b) {
            a2.f2371b.put(this, null);
        }
    }

    public final void a(String str, long j, String str2, String str3, Throwable th, Map<String, String> map, Map<String, String> map2) {
        notifyObservers(new aa(str, j, str2, str3, th, map, map2, Collections.emptyList()));
    }

    @Override // com.flurry.sdk.m
    public final void destroy() {
        super.destroy();
        z.b();
        w wVar = this.f1409a;
        if (wVar != null) {
            wVar.f2362a = null;
            this.f1409a = null;
        }
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public final void uncaughtException(Thread thread, Throwable th) {
        String str;
        th.printStackTrace();
        long currentTimeMillis = System.currentTimeMillis();
        if (this.f1410b) {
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
            notifyObservers(new aa(y.UNCAUGHT_EXCEPTION_ID.f2368c, currentTimeMillis, str, th.getClass().getName(), th, x.a(), null, this.f1409a.a()));
        }
    }
}
