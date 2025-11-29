package android.arch.p005a.p006a;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* renamed from: android.arch.a.a.b */
/* loaded from: classes.dex */
public class DefaultTaskExecutor extends TaskExecutor {

    /* renamed from: a */
    private final Object f9a = new Object();

    /* renamed from: b */
    private ExecutorService f10b = Executors.newFixedThreadPool(2);

    /* renamed from: c */
    private volatile Handler f11c;

    @Override // android.arch.p005a.p006a.TaskExecutor
    /* renamed from: a */
    public void mo26282a(Runnable runnable) {
        this.f10b.execute(runnable);
    }

    @Override // android.arch.p005a.p006a.TaskExecutor
    /* renamed from: b */
    public void mo26280b(Runnable runnable) {
        if (this.f11c == null) {
            synchronized (this.f9a) {
                if (this.f11c == null) {
                    this.f11c = new Handler(Looper.getMainLooper());
                }
            }
        }
        this.f11c.post(runnable);
    }

    @Override // android.arch.p005a.p006a.TaskExecutor
    /* renamed from: b */
    public boolean mo26281b() {
        return Looper.getMainLooper().getThread() == Thread.currentThread();
    }
}
