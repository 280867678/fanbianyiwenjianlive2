package tencent.p467o9;

import java.util.Locale;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import tencent.p374l9.Logger;

/* compiled from: ExecutorUtils.java */
/* renamed from: tencent.o9.j0 */
/* loaded from: classes.dex */
public class C4068j0 extends BackgroundPriorityRunnable {

    /* renamed from: a */
    public final /* synthetic */ String f16266a;

    /* renamed from: b */
    public final /* synthetic */ ExecutorService f16267b;

    /* renamed from: c */
    public final /* synthetic */ long f16268c;

    /* renamed from: d */
    public final /* synthetic */ TimeUnit f16269d;

    public C4068j0(String str, ExecutorService executorService, long j, TimeUnit timeUnit) {
        this.f16266a = str;
        this.f16267b = executorService;
        this.f16268c = j;
        this.f16269d = timeUnit;
    }

    @Override // tencent.p467o9.BackgroundPriorityRunnable
    /* renamed from: a */
    public void mo5414a() {
        try {
            Logger fVar = Logger.f13258a;
            fVar.m7187b("Executing shutdown hook for " + this.f16266a);
            this.f16267b.shutdown();
            if (!this.f16267b.awaitTermination(this.f16268c, this.f16269d)) {
                fVar.m7187b(this.f16266a + " did not shut down in the allocated time. Requesting immediate shutdown.");
                this.f16267b.shutdownNow();
            }
        } catch (InterruptedException unused) {
            Logger.f13258a.m7187b(String.format(Locale.US, "Interrupted while waiting for %s to shut down. Requesting immediate shutdown.", this.f16266a));
            this.f16267b.shutdownNow();
        }
    }
}
