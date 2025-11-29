package p006b.p015b.p016a.p017a;

import java.util.concurrent.Executor;

/* renamed from: b.b.a.a.a */
/* loaded from: classes.dex */
public class C0915a extends AbstractC0920c {

    /* renamed from: a */
    private static volatile C0915a f4828a;

    /* renamed from: b */
    private static final Executor f4829b = new ExecutorC0916a();

    /* renamed from: c */
    private static final Executor f4830c = new ExecutorC0917b();

    /* renamed from: d */
    private AbstractC0920c f4831d;

    /* renamed from: e */
    private AbstractC0920c f4832e;

    /* renamed from: b.b.a.a.a$a */
    /* loaded from: classes.dex */
    static class ExecutorC0916a implements Executor {
        ExecutorC0916a() {
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            C0915a.m23656d().mo23652c(runnable);
        }
    }

    /* renamed from: b.b.a.a.a$b */
    /* loaded from: classes.dex */
    static class ExecutorC0917b implements Executor {
        ExecutorC0917b() {
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            C0915a.m23656d().mo23654a(runnable);
        }
    }

    private C0915a() {
        C0918b c0918b = new C0918b();
        this.f4832e = c0918b;
        this.f4831d = c0918b;
    }

    /* renamed from: d */
    public static C0915a m23656d() {
        if (f4828a != null) {
            return f4828a;
        }
        synchronized (C0915a.class) {
            if (f4828a == null) {
                f4828a = new C0915a();
            }
        }
        return f4828a;
    }

    @Override // p006b.p015b.p016a.p017a.AbstractC0920c
    /* renamed from: a */
    public void mo23654a(Runnable runnable) {
        this.f4831d.mo23654a(runnable);
    }

    @Override // p006b.p015b.p016a.p017a.AbstractC0920c
    /* renamed from: b */
    public boolean mo23653b() {
        return this.f4831d.mo23653b();
    }

    @Override // p006b.p015b.p016a.p017a.AbstractC0920c
    /* renamed from: c */
    public void mo23652c(Runnable runnable) {
        this.f4831d.mo23652c(runnable);
    }
}
