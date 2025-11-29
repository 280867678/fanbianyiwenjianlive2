package b.a.a.b;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import java.util.concurrent.Executor;

/* compiled from: ArchTaskExecutor.java */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
/* loaded from: classes.dex */
public class a extends c {

    /* renamed from: c  reason: collision with root package name */
    private static volatile a f2424c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    private static final Executor f2425d = new ExecutorC0076a();
    @NonNull
    private static final Executor e = new b();
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    private c f2427b = new b.a.a.b.b();
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private c f2426a = this.f2427b;

    /* compiled from: ArchTaskExecutor.java */
    /* renamed from: b.a.a.b.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    static class ExecutorC0076a implements Executor {
        ExecutorC0076a() {
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            a.c().c(runnable);
        }
    }

    /* compiled from: ArchTaskExecutor.java */
    /* loaded from: classes.dex */
    static class b implements Executor {
        b() {
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            a.c().a(runnable);
        }
    }

    private a() {
    }

    @NonNull
    public static Executor b() {
        return e;
    }

    @NonNull
    public static a c() {
        if (f2424c != null) {
            return f2424c;
        }
        synchronized (a.class) {
            if (f2424c == null) {
                f2424c = new a();
            }
        }
        return f2424c;
    }

    @NonNull
    public static Executor d() {
        return f2425d;
    }

    public void a(@Nullable c cVar) {
        if (cVar == null) {
            cVar = this.f2427b;
        }
        this.f2426a = cVar;
    }

    @Override // b.a.a.b.c
    public void a(Runnable runnable) {
        this.f2426a.a(runnable);
    }

    @Override // b.a.a.b.c
    public boolean a() {
        return this.f2426a.a();
    }

    @Override // b.a.a.b.c
    public void c(Runnable runnable) {
        this.f2426a.c(runnable);
    }
}
