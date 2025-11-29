package tencent.p467o9;

import android.util.Log;
import java.lang.Thread;
import java.util.concurrent.atomic.AtomicBoolean;
import tencent.p374l9.CrashlyticsNativeComponent;
import tencent.p374l9.Logger;
import tencent.p684v9.SettingsDataProvider;

/* renamed from: tencent.o9.f0 */
/* loaded from: classes.dex */
public class CrashlyticsUncaughtExceptionHandler implements Thread.UncaughtExceptionHandler {

    /* renamed from: a */
    public final AbstractC4065a f16234a;

    /* renamed from: b */
    public final SettingsDataProvider f16235b;

    /* renamed from: c */
    public final Thread.UncaughtExceptionHandler f16236c;

    /* renamed from: d */
    public final CrashlyticsNativeComponent f16237d;

    /* renamed from: e */
    public final AtomicBoolean f16238e = new AtomicBoolean(false);

    /* compiled from: CrashlyticsUncaughtExceptionHandler.java */
    /* renamed from: tencent.o9.f0$a */
    /* loaded from: classes.dex */
    public interface AbstractC4065a {
    }

    public CrashlyticsUncaughtExceptionHandler(AbstractC4065a aVar, SettingsDataProvider fVar, Thread.UncaughtExceptionHandler uncaughtExceptionHandler, CrashlyticsNativeComponent cVar) {
        this.f16234a = aVar;
        this.f16235b = fVar;
        this.f16236c = uncaughtExceptionHandler;
        this.f16237d = cVar;
    }

    /* renamed from: a */
    public final boolean m5420a(Thread thread, Throwable th) {
        if (thread == null) {
            Logger.f13258a.m7186c("Crashlytics will not record uncaught exception; null thread");
            return false;
        } else if (th == null) {
            Logger.f13258a.m7186c("Crashlytics will not record uncaught exception; null throwable");
            return false;
        } else if (!this.f16237d.mo7191b()) {
            return true;
        } else {
            Logger.f13258a.m7187b("Crashlytics will not record uncaught exception; native crash exists for session.");
            return false;
        }
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable th) {
        this.f16238e.set(true);
        try {
            try {
                if (m5420a(thread, th)) {
                    ((CrashlyticsController) this.f16234a).m5385a(this.f16235b, thread, th);
                } else {
                    Logger.f13258a.m7187b("Uncaught exception will not be recorded by Crashlytics.");
                }
                Logger.f13258a.m7187b("Completed exception processing. Invoking default exception handler.");
            } catch (Exception e) {
                Logger fVar = Logger.f13258a;
                if (fVar.m7188a(6)) {
                    Log.e("FirebaseCrashlytics", "An error occurred in the uncaught exception handler", e);
                }
                fVar.m7187b("Completed exception processing. Invoking default exception handler.");
            }
            this.f16236c.uncaughtException(thread, th);
            this.f16238e.set(false);
        } catch (Throwable th2) {
            Logger.f13258a.m7187b("Completed exception processing. Invoking default exception handler.");
            this.f16236c.uncaughtException(thread, th);
            this.f16238e.set(false);
            throw th2;
        }
    }
}
