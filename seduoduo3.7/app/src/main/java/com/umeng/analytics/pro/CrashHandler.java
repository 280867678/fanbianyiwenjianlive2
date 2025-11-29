package com.umeng.analytics.pro;

import com.umeng.analytics.AnalyticsConfig;
import java.lang.Thread;

/* renamed from: com.umeng.analytics.pro.l */
/* loaded from: classes2.dex */
public class CrashHandler implements Thread.UncaughtExceptionHandler {

    /* renamed from: a */
    public Thread.UncaughtExceptionHandler f34231a;

    /* renamed from: b */
    public OnAppCrashHandler f34232b;

    public CrashHandler() {
        if (Thread.getDefaultUncaughtExceptionHandler() != this) {
            this.f34231a = Thread.getDefaultUncaughtExceptionHandler();
            Thread.setDefaultUncaughtExceptionHandler(this);
        }
    }

    /* renamed from: a */
    public void m7247a(OnAppCrashHandler pVar) {
        this.f34232b = pVar;
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable th) {
        m7246a(th);
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.f34231a;
        if (uncaughtExceptionHandler != null && uncaughtExceptionHandler != Thread.getDefaultUncaughtExceptionHandler()) {
            this.f34231a.uncaughtException(thread, th);
        }
    }

    /* renamed from: a */
    public final void m7246a(Throwable th) {
        if (AnalyticsConfig.f34021g) {
            this.f34232b.mo7230a(th);
        } else {
            this.f34232b.mo7230a(null);
        }
    }
}
