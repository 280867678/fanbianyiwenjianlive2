package tencent.p467o9;

import android.util.Log;
import tencent.p374l9.Logger;
import tencent.p467o9.CrashlyticsUncaughtExceptionHandler;
import tencent.p684v9.SettingsDataProvider;

/* renamed from: tencent.o9.p */
/* loaded from: classes.dex */
public class CrashlyticsController implements CrashlyticsUncaughtExceptionHandler.AbstractC4065a {
    public final /* synthetic */ C4082v this$0;

    public CrashlyticsController(C4082v vVar) {
        this.this$0 = vVar;
    }

    /* renamed from: a */
    public void m5385a(SettingsDataProvider fVar, Thread thread, Throwable th) {
        C4082v vVar = this.this$0;
        synchronized (vVar) {
            Logger fVar2 = Logger.f13258a;
            fVar2.m7187b("Handling uncaught exception \"" + th + "\" from thread " + thread.getName());
            try {
                C4077q0.m5384a(vVar.f16319d.m5392c(new CallableC4078r(vVar, System.currentTimeMillis(), th, thread, fVar)));
            } catch (Exception e) {
                if (Logger.f13258a.m7188a(6)) {
                    Log.e("FirebaseCrashlytics", "Error handling uncaught exception", e);
                }
            }
        }
    }
}
