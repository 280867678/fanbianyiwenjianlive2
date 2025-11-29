package androidx.p004a.p005a.p006a;

import android.os.Handler;
import android.os.Looper;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* renamed from: androidx.a.a.a.b */
/* loaded from: classes.dex */
public class DefaultTaskExecutor extends TaskExecutor {

    /* renamed from: a */
    private final Object f14a = new Object();

    /* renamed from: b */
    private final ExecutorService f15b = Executors.newFixedThreadPool(2, new ThreadFactory() { // from class: androidx.a.a.a.b.1

        /* renamed from: b */
        private static final String f17b = "arch_disk_io_%d";

        /* renamed from: c */
        private final AtomicInteger f19c = new AtomicInteger(0);

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Thread thread = new Thread(runnable);
            thread.setName(String.format(f17b, Integer.valueOf(this.f19c.getAndIncrement())));
            return thread;
        }
    });
    @Nullable

    /* renamed from: c */
    private volatile Handler f16c;

    @Override // androidx.p004a.p005a.p006a.TaskExecutor
    /* renamed from: a */
    public void mo38939a(Runnable runnable) {
        this.f15b.execute(runnable);
    }

    @Override // androidx.p004a.p005a.p006a.TaskExecutor
    /* renamed from: b */
    public void mo38938b(Runnable runnable) {
        if (this.f16c == null) {
            synchronized (this.f14a) {
                if (this.f16c == null) {
                    this.f16c = new Handler(Looper.getMainLooper());
                }
            }
        }
        this.f16c.post(runnable);
    }

    @Override // androidx.p004a.p005a.p006a.TaskExecutor
    /* renamed from: d */
    public boolean mo38936d() {
        return Looper.getMainLooper().getThread() == Thread.currentThread();
    }
}
