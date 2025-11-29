package tencent.p519q;

import java.util.concurrent.Executor;

/* renamed from: tencent.q.a */
/* loaded from: classes.dex */
public class ArchTaskExecutor extends TaskExecutor {

    /* renamed from: c */
    public static volatile ArchTaskExecutor f17532c;

    /* renamed from: d */
    public static final Executor f17533d = new ExecutorC4421a();

    /* renamed from: a */
    public TaskExecutor f17534a;

    /* renamed from: b */
    public TaskExecutor f17535b;

    /* compiled from: ArchTaskExecutor.java */
    /* renamed from: tencent.q.a$a */
    /* loaded from: classes.dex */
    public static class ExecutorC4421a implements Executor {
        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            ArchTaskExecutor.m4813c().f17534a.mo4812a(runnable);
        }
    }

    public ArchTaskExecutor() {
        DefaultTaskExecutor bVar = new DefaultTaskExecutor();
        this.f17535b = bVar;
        this.f17534a = bVar;
    }

    /* renamed from: c */
    public static ArchTaskExecutor m4813c() {
        if (f17532c != null) {
            return f17532c;
        }
        synchronized (ArchTaskExecutor.class) {
            if (f17532c == null) {
                f17532c = new ArchTaskExecutor();
            }
        }
        return f17532c;
    }

    @Override // tencent.p519q.TaskExecutor
    /* renamed from: a */
    public void mo4812a(Runnable runnable) {
        this.f17534a.mo4812a(runnable);
    }

    @Override // tencent.p519q.TaskExecutor
    /* renamed from: b */
    public boolean mo4811b() {
        return this.f17534a.mo4811b();
    }
}
