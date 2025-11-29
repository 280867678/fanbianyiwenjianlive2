package tencent.p467o9;

import android.app.ActivityManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import tencent.p374l9.Logger;
import tencent.p529q9.AutoValue_CrashlyticsReport_Session_Event;
import tencent.p529q9.AutoValue_CrashlyticsReport_Session_Event_Application;
import tencent.p529q9.AutoValue_CrashlyticsReport_Session_Event_Application_Execution;
import tencent.p529q9.C4532b0;
import tencent.p583s1.outline;
import tencent.p620t7.AbstractC5415h;
import tencent.p681v6.C5817h0;
import tencent.p684v9.C5853e;
import tencent.p684v9.SettingsDataProvider;
import tencent.p777y9.TrimmedThrowableData;

/* compiled from: CrashlyticsController.java */
/* renamed from: tencent.o9.r */
/* loaded from: classes.dex */
public class CallableC4078r implements Callable<AbstractC5415h<Void>> {

    /* renamed from: a */
    public final /* synthetic */ long f16309a;

    /* renamed from: b */
    public final /* synthetic */ Throwable f16310b;

    /* renamed from: c */
    public final /* synthetic */ Thread f16311c;

    /* renamed from: d */
    public final /* synthetic */ SettingsDataProvider f16312d;
    public final /* synthetic */ C4082v this$0;

    public CallableC4078r(C4082v vVar, long j, Throwable th, Thread thread, SettingsDataProvider fVar) {
        this.this$0 = vVar;
        this.f16309a = j;
        this.f16310b = th;
        this.f16311c = thread;
        this.f16312d = fVar;
    }

    @Override // java.util.concurrent.Callable
    public AbstractC5415h<Void> call() {
        ActivityManager.RunningAppProcessInfo runningAppProcessInfo;
        long j = this.f16309a / 1000;
        String f = this.this$0.m5378f();
        Boolean bool = null;
        if (f == null) {
            Logger.f13258a.m7186c("Tried to write a fatal exception while no session was open.");
            return C5817h0.m2513H(null);
        }
        this.this$0.f16318c.m5428a();
        SessionReportingCoordinator n0Var = this.this$0.f16326k;
        Throwable th = this.f16310b;
        Thread thread = this.f16311c;
        Objects.requireNonNull(n0Var);
        Logger.f13258a.m7184e("Persisting fatal event for session " + f);
        CrashlyticsReportDataCapture d0Var = n0Var.f16300a;
        int i = d0Var.f16228a.getResources().getConfiguration().orientation;
        TrimmedThrowableData eVar = new TrimmedThrowableData(th, d0Var.f16231d);
        AutoValue_CrashlyticsReport_Session_Event.C4547b bVar = new AutoValue_CrashlyticsReport_Session_Event.C4547b();
        bVar.m4640e("crash");
        bVar.f17977a = Long.valueOf(j);
        String str = d0Var.f16230c.f16250d;
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = ((ActivityManager) d0Var.f16228a.getSystemService("activity")).getRunningAppProcesses();
        if (runningAppProcesses != null) {
            Iterator<ActivityManager.RunningAppProcessInfo> it = runningAppProcesses.iterator();
            while (it.hasNext()) {
                runningAppProcessInfo = it.next();
                if (runningAppProcessInfo.processName.equals(str)) {
                    break;
                }
            }
        }
        runningAppProcessInfo = null;
        if (runningAppProcessInfo != null) {
            bool = Boolean.valueOf(runningAppProcessInfo.importance != 100);
        }
        Boolean bool2 = bool;
        Integer valueOf = Integer.valueOf(i);
        ArrayList arrayList = new ArrayList();
        arrayList.add(d0Var.m5421f(thread, eVar.f26431c, 4));
        for (Map.Entry<Thread, StackTraceElement[]> entry : Thread.getAllStackTraces().entrySet()) {
            Thread key = entry.getKey();
            if (!key.equals(thread)) {
                arrayList.add(d0Var.m5421f(key, d0Var.f16231d.mo554a(entry.getValue()), 0));
            }
        }
        AutoValue_CrashlyticsReport_Session_Event_Application_Execution mVar = new AutoValue_CrashlyticsReport_Session_Event_Application_Execution(new C4532b0(arrayList), d0Var.m5424c(eVar, 4, 8, 0), null, d0Var.m5422e(), d0Var.m5426a(), null);
        String str2 = valueOf == null ? " uiOrientation" : "";
        if (str2.isEmpty()) {
            bVar.mo4643b(new AutoValue_CrashlyticsReport_Session_Event_Application(mVar, null, null, bool2, valueOf.intValue(), null));
            bVar.m4642c(d0Var.m5425b(i));
            n0Var.f16301b.m3357d(n0Var.m5391a(bVar.mo4644a(), n0Var.f16303d, n0Var.f16304e), f, true);
            this.this$0.m5380d(this.f16309a);
            this.this$0.m5381c(false, this.f16312d);
            C4082v vVar = this.this$0;
            new CLSUUID(this.this$0.f16320e);
            C4082v.m5383a(vVar, CLSUUID.f16271b);
            if (!this.this$0.f16317b.m5419a()) {
                return C5817h0.m2513H(null);
            }
            Executor executor = this.this$0.f16319d.f16294a;
            return ((C5853e) this.f16312d).f22514i.get().f20533a.mo3369l(executor, new C4076q(this, executor));
        }
        throw new IllegalStateException(outline.m3662D("Missing required properties:", str2));
    }
}
