package com.umeng.analytics.pro;

import com.umeng.analytics.AnalyticsConfig;
import java.lang.Thread;

/* renamed from: com.umeng.analytics.pro.p */
/* loaded from: classes.dex */
public class C6586p implements Thread.UncaughtExceptionHandler {

    /* renamed from: a */
    private Thread.UncaughtExceptionHandler f26790a;

    /* renamed from: b */
    private AbstractC6594t f26791b;

    public C6586p() {
        if (Thread.getDefaultUncaughtExceptionHandler() == this) {
            return;
        }
        this.f26790a = Thread.getDefaultUncaughtExceptionHandler();
        Thread.setDefaultUncaughtExceptionHandler(this);
    }

    /* renamed from: a */
    private void m3544a(Throwable th) {
        if (AnalyticsConfig.CATCH_EXCEPTION) {
            this.f26791b.mo3517a(th);
        } else {
            this.f26791b.mo3517a(null);
        }
    }

    /* renamed from: a */
    public void m3545a(AbstractC6594t abstractC6594t) {
        this.f26791b = abstractC6594t;
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable th) {
        m3544a(th);
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.f26790a;
        if (uncaughtExceptionHandler == null || uncaughtExceptionHandler == Thread.getDefaultUncaughtExceptionHandler()) {
            return;
        }
        this.f26790a.uncaughtException(thread, th);
    }
}
