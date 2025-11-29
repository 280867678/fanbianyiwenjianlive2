package a.a.a.b;

import a.b.a.g0;
import a.b.a.h0;
import a.b.a.o0;
import java.util.concurrent.Executor;

/* compiled from: ArchTaskExecutor.java */
@o0({o0.a.LIBRARY_GROUP})
/* loaded from: classes.dex */
public class a extends c {

    /* renamed from: c  reason: collision with root package name */
    private static volatile a f88c;
    @g0

    /* renamed from: d  reason: collision with root package name */
    private static final Executor f89d = new ExecutorC0000a();
    @g0

    /* renamed from: e  reason: collision with root package name */
    private static final Executor f90e = new b();
    @g0

    /* renamed from: b  reason: collision with root package name */
    private c f92b = new a.a.a.b.b();
    @g0

    /* renamed from: a  reason: collision with root package name */
    private c f91a = this.f92b;

    /* compiled from: ArchTaskExecutor.java */
    /* renamed from: a.a.a.b.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    static class ExecutorC0000a implements Executor {
        ExecutorC0000a() {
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

    @g0
    public static Executor b() {
        return f90e;
    }

    @g0
    public static a c() {
        if (f88c != null) {
            return f88c;
        }
        synchronized (a.class) {
            if (f88c == null) {
                f88c = new a();
            }
        }
        return f88c;
    }

    @g0
    public static Executor d() {
        return f89d;
    }

    public void a(@h0 c cVar) {
        if (cVar == null) {
            cVar = this.f92b;
        }
        this.f91a = cVar;
    }

    @Override // a.a.a.b.c
    public void a(Runnable runnable) {
        this.f91a.a(runnable);
    }

    @Override // a.a.a.b.c
    public boolean a() {
        return this.f91a.a();
    }

    @Override // a.a.a.b.c
    public void c(Runnable runnable) {
        this.f91a.c(runnable);
    }
}
