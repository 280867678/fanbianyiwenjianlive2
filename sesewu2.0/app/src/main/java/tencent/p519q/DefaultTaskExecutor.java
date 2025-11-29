package tencent.p519q;

import android.os.Looper;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: tencent.q.b */
/* loaded from: classes.dex */
public class DefaultTaskExecutor extends TaskExecutor {

    /* renamed from: a */
    public final Object f17536a = new Object();

    /* renamed from: b */
    public final ExecutorService f17537b = Executors.newFixedThreadPool(4, new ThreadFactoryC4422a(this));

    /* compiled from: DefaultTaskExecutor.java */
    /* renamed from: tencent.q.b$a */
    /* loaded from: classes.dex */
    public class ThreadFactoryC4422a implements ThreadFactory {

        /* renamed from: a */
        public final AtomicInteger f17538a = new AtomicInteger(0);

        public ThreadFactoryC4422a(DefaultTaskExecutor bVar) {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Thread thread = new Thread(runnable);
            thread.setName(String.format("arch_disk_io_%d", Integer.valueOf(this.f17538a.getAndIncrement())));
            return thread;
        }
    }

    @Override // tencent.p519q.TaskExecutor
    /* renamed from: a */
    public void mo4812a(Runnable runnable) {
        this.f17537b.execute(runnable);
    }

    @Override // tencent.p519q.TaskExecutor
    /* renamed from: b */
    public boolean mo4811b() {
        return Looper.getMainLooper().getThread() == Thread.currentThread();
    }
}
