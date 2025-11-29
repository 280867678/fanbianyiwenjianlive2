package android.arch.p005a.p006a;

import java.util.concurrent.Executor;

/* renamed from: android.arch.a.a.a */
/* loaded from: classes.dex */
public class ArchTaskExecutor extends TaskExecutor {

    /* renamed from: a */
    private static volatile ArchTaskExecutor f4a;

    /* renamed from: d */
    private static final Executor f5d = new Executor() { // from class: android.arch.a.a.a.1
        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            ArchTaskExecutor.m26283a().mo26280b(runnable);
        }
    };

    /* renamed from: e */
    private static final Executor f6e = new Executor() { // from class: android.arch.a.a.a.2
        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            ArchTaskExecutor.m26283a().mo26282a(runnable);
        }
    };

    /* renamed from: c */
    private TaskExecutor f8c = new DefaultTaskExecutor();

    /* renamed from: b */
    private TaskExecutor f7b = this.f8c;

    private ArchTaskExecutor() {
    }

    /* renamed from: a */
    public static ArchTaskExecutor m26283a() {
        if (f4a != null) {
            return f4a;
        }
        synchronized (ArchTaskExecutor.class) {
            if (f4a == null) {
                f4a = new ArchTaskExecutor();
            }
        }
        return f4a;
    }

    @Override // android.arch.p005a.p006a.TaskExecutor
    /* renamed from: a */
    public void mo26282a(Runnable runnable) {
        this.f7b.mo26282a(runnable);
    }

    @Override // android.arch.p005a.p006a.TaskExecutor
    /* renamed from: b */
    public void mo26280b(Runnable runnable) {
        this.f7b.mo26280b(runnable);
    }

    @Override // android.arch.p005a.p006a.TaskExecutor
    /* renamed from: b */
    public boolean mo26281b() {
        return this.f7b.mo26281b();
    }
}
