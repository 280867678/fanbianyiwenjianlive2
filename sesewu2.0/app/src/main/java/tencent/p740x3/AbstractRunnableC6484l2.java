package tencent.p740x3;

import android.util.Log;

/* renamed from: tencent.x3.l2 */
/* loaded from: classes.dex */
public abstract class AbstractRunnableC6484l2 implements Runnable {
    /* renamed from: a */
    public abstract void mo1479a();

    @Override // java.lang.Runnable
    public final void run() {
        try {
            mo1479a();
        } catch (Throwable th) {
            th.printStackTrace();
            Log.getStackTraceString(th);
            C6537p0.m1545a();
            C6537p0.m1544b("SafeRunnableException", "Exception caught by SafeRunnable", th);
        }
    }
}
