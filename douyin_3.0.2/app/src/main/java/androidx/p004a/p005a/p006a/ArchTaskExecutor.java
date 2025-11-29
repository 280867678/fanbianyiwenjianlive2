package androidx.p004a.p005a.p006a;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import java.util.concurrent.Executor;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* renamed from: androidx.a.a.a.a */
/* loaded from: classes.dex */
public class ArchTaskExecutor extends TaskExecutor {

    /* renamed from: a */
    private static volatile ArchTaskExecutor f9a;
    @NonNull

    /* renamed from: d */
    private static final Executor f10d = new Executor() { // from class: androidx.a.a.a.a.1
        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            ArchTaskExecutor.m38943a().mo38938b(runnable);
        }
    };
    @NonNull

    /* renamed from: e */
    private static final Executor f11e = new Executor() { // from class: androidx.a.a.a.a.2
        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            ArchTaskExecutor.m38943a().mo38939a(runnable);
        }
    };
    @NonNull

    /* renamed from: c */
    private TaskExecutor f13c = new DefaultTaskExecutor();
    @NonNull

    /* renamed from: b */
    private TaskExecutor f12b = this.f13c;

    private ArchTaskExecutor() {
    }

    @NonNull
    /* renamed from: a */
    public static ArchTaskExecutor m38943a() {
        if (f9a != null) {
            return f9a;
        }
        synchronized (ArchTaskExecutor.class) {
            if (f9a == null) {
                f9a = new ArchTaskExecutor();
            }
        }
        return f9a;
    }

    /* renamed from: a */
    public void m38942a(@Nullable TaskExecutor cVar) {
        if (cVar == null) {
            cVar = this.f13c;
        }
        this.f12b = cVar;
    }

    @Override // androidx.p004a.p005a.p006a.TaskExecutor
    /* renamed from: a */
    public void mo38939a(Runnable runnable) {
        this.f12b.mo38939a(runnable);
    }

    @Override // androidx.p004a.p005a.p006a.TaskExecutor
    /* renamed from: b */
    public void mo38938b(Runnable runnable) {
        this.f12b.mo38938b(runnable);
    }

    @NonNull
    /* renamed from: b */
    public static Executor m38941b() {
        return f10d;
    }

    @NonNull
    /* renamed from: c */
    public static Executor m38940c() {
        return f11e;
    }

    @Override // androidx.p004a.p005a.p006a.TaskExecutor
    /* renamed from: d */
    public boolean mo38936d() {
        return this.f12b.mo38936d();
    }
}
