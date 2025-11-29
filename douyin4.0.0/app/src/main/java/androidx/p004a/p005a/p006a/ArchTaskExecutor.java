package androidx.p004a.p005a.p006a;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import java.util.concurrent.Executor;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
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
            ArchTaskExecutor.m43877a().mo43871b(runnable);
        }
    };
    @NonNull

    /* renamed from: e */
    private static final Executor f11e = new Executor() { // from class: androidx.a.a.a.a.2
        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            ArchTaskExecutor.m43877a().mo43872a(runnable);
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
    public static ArchTaskExecutor m43877a() {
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
    public void m43876a(@Nullable TaskExecutor cVar) {
        if (cVar == null) {
            cVar = this.f13c;
        }
        this.f12b = cVar;
    }

    @Override // androidx.p004a.p005a.p006a.TaskExecutor
    /* renamed from: a */
    public void mo43872a(Runnable runnable) {
        this.f12b.mo43872a(runnable);
    }

    @Override // androidx.p004a.p005a.p006a.TaskExecutor
    /* renamed from: b */
    public void mo43871b(Runnable runnable) {
        this.f12b.mo43871b(runnable);
    }

    @NonNull
    /* renamed from: b */
    public static Executor m43875b() {
        return f10d;
    }

    @NonNull
    /* renamed from: c */
    public static Executor m43874c() {
        return f11e;
    }

    @Override // androidx.p004a.p005a.p006a.TaskExecutor
    /* renamed from: d */
    public boolean mo43869d() {
        return this.f12b.mo43869d();
    }
}
