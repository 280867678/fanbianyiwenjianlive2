package com.umeng.analytics.pro;

import com.umeng.analytics.AnalyticsConfig;
import java.lang.Thread;

/* renamed from: com.umeng.analytics.pro.l */
/* loaded from: classes.dex */
public class CrashHandler implements Thread.UncaughtExceptionHandler {

    /* renamed from: a */
    private Thread.UncaughtExceptionHandler f3811a;

    /* renamed from: b */
    private OnAppCrashHandler f3812b;

    public CrashHandler() {
        if (Thread.getDefaultUncaughtExceptionHandler() != this) {
            this.f3811a = Thread.getDefaultUncaughtExceptionHandler();
            Thread.setDefaultUncaughtExceptionHandler(this);
        }
    }

    /* renamed from: a */
    public void m11123a(OnAppCrashHandler pVar) {
        this.f3812b = pVar;
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable th) {
        m11122a(th);
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.f3811a;
        if (uncaughtExceptionHandler != null && uncaughtExceptionHandler != Thread.getDefaultUncaughtExceptionHandler()) {
            this.f3811a.uncaughtException(thread, th);
        }
    }

    /* renamed from: a */
    private void m11122a(Throwable th) {
        if (AnalyticsConfig.CATCH_EXCEPTION) {
            this.f3812b.mo11095a(th);
        } else {
            this.f3812b.mo11095a(null);
        }
    }
}
