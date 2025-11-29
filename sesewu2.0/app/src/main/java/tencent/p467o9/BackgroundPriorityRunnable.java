package tencent.p467o9;

import android.os.Process;

/* renamed from: tencent.o9.j */
/* loaded from: classes.dex */
public abstract class BackgroundPriorityRunnable implements Runnable {
    /* renamed from: a */
    public abstract void mo5414a();

    @Override // java.lang.Runnable
    public final void run() {
        Process.setThreadPriority(10);
        mo5414a();
    }
}
