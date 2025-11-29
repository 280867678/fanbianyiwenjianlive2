package f.c.j;

import android.os.Process;
import f.b.c.e;
import f.c.j.d;

/* compiled from: MtopSDKThreadPoolExecutorFactory.java */
/* loaded from: classes.dex */
class c extends Thread {

    /* renamed from: a  reason: collision with root package name */
    private /* synthetic */ d.a f11621a;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(d.a aVar, Runnable runnable, String str) {
        super(runnable, str);
        this.f11621a = aVar;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        try {
            Process.setThreadPriority(this.f11621a.f11627a);
        } catch (Throwable th) {
            e.b("mtopsdk.MtopSDKThreadPoolExecutorFactory", "[run]Thread set thread priority error ---" + th.toString());
        }
        try {
            super.run();
        } catch (Throwable th2) {
            e.b("mtopsdk.MtopSDKThreadPoolExecutorFactory", "[run]Thread run error ---" + th2.toString());
        }
    }
}
