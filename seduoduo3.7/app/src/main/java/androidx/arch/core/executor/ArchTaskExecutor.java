package androidx.arch.core.executor;

import androidx.annotation.NonNull;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public class ArchTaskExecutor extends TaskExecutor {

    /* renamed from: a */
    public static volatile ArchTaskExecutor f1448a;
    @NonNull

    /* renamed from: b */
    public static final Executor f1449b = new Executor() { // from class: androidx.arch.core.executor.ArchTaskExecutor.1
        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            ArchTaskExecutor.m41565c().mo41560c(runnable);
        }
    };
    @NonNull

    /* renamed from: c */
    public static final Executor f1450c = new Executor() { // from class: androidx.arch.core.executor.ArchTaskExecutor.2
        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            ArchTaskExecutor.m41565c().mo41562a(runnable);
        }
    };
    @NonNull

    /* renamed from: e */
    public TaskExecutor f1452e = new DefaultTaskExecutor();
    @NonNull

    /* renamed from: d */
    public TaskExecutor f1451d = this.f1452e;

    @NonNull
    /* renamed from: b */
    public static Executor m41566b() {
        return f1450c;
    }

    @NonNull
    /* renamed from: c */
    public static ArchTaskExecutor m41565c() {
        if (f1448a != null) {
            return f1448a;
        }
        synchronized (ArchTaskExecutor.class) {
            if (f1448a == null) {
                f1448a = new ArchTaskExecutor();
            }
        }
        return f1448a;
    }

    @Override // androidx.arch.core.executor.TaskExecutor
    /* renamed from: a */
    public void mo41562a(Runnable runnable) {
        this.f1451d.mo41562a(runnable);
    }

    @Override // androidx.arch.core.executor.TaskExecutor
    /* renamed from: a */
    public boolean mo41563a() {
        return this.f1451d.mo41563a();
    }

    @Override // androidx.arch.core.executor.TaskExecutor
    /* renamed from: c */
    public void mo41560c(Runnable runnable) {
        this.f1451d.mo41560c(runnable);
    }
}
