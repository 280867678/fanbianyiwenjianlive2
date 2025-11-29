package tencent.p467o9;

import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicLong;

/* renamed from: tencent.o9.i0 */
/* loaded from: classes.dex */
public class ExecutorUtils implements ThreadFactory {

    /* renamed from: a */
    public final /* synthetic */ String f16263a;

    /* renamed from: b */
    public final /* synthetic */ AtomicLong f16264b;

    /* compiled from: ExecutorUtils.java */
    /* renamed from: tencent.o9.i0$a */
    /* loaded from: classes.dex */
    public class C4067a extends BackgroundPriorityRunnable {

        /* renamed from: a */
        public final /* synthetic */ Runnable f16265a;

        public C4067a(ExecutorUtils i0Var, Runnable runnable) {
            this.f16265a = runnable;
        }

        @Override // tencent.p467o9.BackgroundPriorityRunnable
        /* renamed from: a */
        public void mo5414a() {
            this.f16265a.run();
        }
    }

    public ExecutorUtils(String str, AtomicLong atomicLong) {
        this.f16263a = str;
        this.f16264b = atomicLong;
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(Runnable runnable) {
        Thread newThread = Executors.defaultThreadFactory().newThread(new C4067a(this, runnable));
        newThread.setName(this.f16263a + this.f16264b.getAndIncrement());
        return newThread;
    }
}
