package com.umeng.analytics.pro;

import com.umeng.analytics.AnalyticsConfig;
import java.lang.Thread;

/* renamed from: com.umeng.analytics.pro.p */
/* loaded from: classes2.dex */
public class C6928p implements Thread.UncaughtExceptionHandler {

    /* renamed from: a */
    private Thread.UncaughtExceptionHandler f27548a;

    /* renamed from: b */
    private AbstractC6936t f27549b;

    public C6928p() {
        if (Thread.getDefaultUncaughtExceptionHandler() == this) {
            return;
        }
        this.f27548a = Thread.getDefaultUncaughtExceptionHandler();
        Thread.setDefaultUncaughtExceptionHandler(this);
    }

    /* renamed from: a */
    private void m3673a(Throwable th) {
        if (AnalyticsConfig.CATCH_EXCEPTION) {
            this.f27549b.mo3646a(th);
        } else {
            this.f27549b.mo3646a(null);
        }
    }

    /* renamed from: a */
    public void m3674a(AbstractC6936t abstractC6936t) {
        this.f27549b = abstractC6936t;
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable th) {
        m3673a(th);
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.f27548a;
        if (uncaughtExceptionHandler == null || uncaughtExceptionHandler == Thread.getDefaultUncaughtExceptionHandler()) {
            return;
        }
        this.f27548a.uncaughtException(thread, th);
    }
}
