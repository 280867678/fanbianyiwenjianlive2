package com.umeng.analytics.pro;

import com.umeng.analytics.AnalyticsConfig;
import java.lang.Thread;

/* renamed from: com.umeng.analytics.pro.p */
/* loaded from: classes.dex */
public class C6559p implements Thread.UncaughtExceptionHandler {

    /* renamed from: a */
    private Thread.UncaughtExceptionHandler f24629a;

    /* renamed from: b */
    private AbstractC6567t f24630b;

    public C6559p() {
        if (Thread.getDefaultUncaughtExceptionHandler() == this) {
            return;
        }
        this.f24629a = Thread.getDefaultUncaughtExceptionHandler();
        Thread.setDefaultUncaughtExceptionHandler(this);
    }

    /* renamed from: a */
    private void m28712a(Throwable th) {
        if (AnalyticsConfig.CATCH_EXCEPTION) {
            this.f24630b.mo23457a(th);
        } else {
            this.f24630b.mo23457a(null);
        }
    }

    /* renamed from: a */
    public void mo23832a(AbstractC6567t abstractC6567t) {
        this.f24630b = abstractC6567t;
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable th) {
        m28712a(th);
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.f24629a;
        if (uncaughtExceptionHandler == null || uncaughtExceptionHandler == Thread.getDefaultUncaughtExceptionHandler()) {
            return;
        }
        this.f24629a.uncaughtException(thread, th);
    }
}
