package p006b.p015b.p016a.p017a;

import java.util.concurrent.Executor;

/* renamed from: b.b.a.a.a */
/* loaded from: classes.dex */
public class C0907a extends AbstractC0912c {

    /* renamed from: a */
    private static volatile C0907a f4843a;

    /* renamed from: b */
    private static final Executor f4844b = new ExecutorC0908a();

    /* renamed from: c */
    private static final Executor f4845c = new ExecutorC0909b();

    /* renamed from: d */
    private AbstractC0912c f4846d;

    /* renamed from: e */
    private AbstractC0912c f4847e;

    /* renamed from: b.b.a.a.a$a */
    /* loaded from: classes.dex */
    static class ExecutorC0908a implements Executor {
        ExecutorC0908a() {
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            C0907a.m22611d().mo22607c(runnable);
        }
    }

    /* renamed from: b.b.a.a.a$b */
    /* loaded from: classes.dex */
    static class ExecutorC0909b implements Executor {
        ExecutorC0909b() {
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            C0907a.m22611d().mo22609a(runnable);
        }
    }

    private C0907a() {
        C0910b c0910b = new C0910b();
        this.f4847e = c0910b;
        this.f4846d = c0910b;
    }

    /* renamed from: d */
    public static C0907a m22611d() {
        if (f4843a != null) {
            return f4843a;
        }
        synchronized (C0907a.class) {
            if (f4843a == null) {
                f4843a = new C0907a();
            }
        }
        return f4843a;
    }

    @Override // p006b.p015b.p016a.p017a.AbstractC0912c
    /* renamed from: a */
    public void mo22609a(Runnable runnable) {
        this.f4846d.mo22609a(runnable);
    }

    @Override // p006b.p015b.p016a.p017a.AbstractC0912c
    /* renamed from: b */
    public boolean mo22608b() {
        return this.f4846d.mo22608b();
    }

    @Override // p006b.p015b.p016a.p017a.AbstractC0912c
    /* renamed from: c */
    public void mo22607c(Runnable runnable) {
        this.f4846d.mo22607c(runnable);
    }
}
