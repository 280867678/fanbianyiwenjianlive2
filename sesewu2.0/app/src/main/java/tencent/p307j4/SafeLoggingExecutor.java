package tencent.p307j4;

import java.util.concurrent.Executor;
import tencent.p676v1.C5708a;

/* renamed from: tencent.j4.o */
/* loaded from: classes.dex */
public class SafeLoggingExecutor implements Executor {

    /* renamed from: a */
    public final Executor f11477a;

    /* compiled from: SafeLoggingExecutor.java */
    /* renamed from: tencent.j4.o$a */
    /* loaded from: classes.dex */
    public static class RunnableC2587a implements Runnable {

        /* renamed from: a */
        public final Runnable f11478a;

        public RunnableC2587a(Runnable runnable) {
            this.f11478a = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.f11478a.run();
            } catch (Exception e) {
                C5708a.m2918P("Executor", "Background execution failure.", e);
            }
        }
    }

    public SafeLoggingExecutor(Executor executor) {
        this.f11477a = executor;
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        this.f11477a.execute(new RunnableC2587a(runnable));
    }
}
