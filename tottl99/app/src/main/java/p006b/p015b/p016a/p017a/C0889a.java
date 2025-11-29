package p006b.p015b.p016a.p017a;

import java.util.concurrent.Executor;

/* renamed from: b.b.a.a.a */
/* loaded from: classes.dex */
public class C0889a extends AbstractC0894c {

    /* renamed from: a */
    private static volatile C0889a f4837a;

    /* renamed from: b */
    private static final Executor f4838b = new ExecutorC0890a();

    /* renamed from: c */
    private static final Executor f4839c = new ExecutorC0891b();

    /* renamed from: d */
    private AbstractC0894c f4840d;

    /* renamed from: e */
    private AbstractC0894c f4841e;

    /* renamed from: b.b.a.a.a$a */
    /* loaded from: classes.dex */
    static class ExecutorC0890a implements Executor {
        ExecutorC0890a() {
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            C0889a.m5027d().mo5221c(runnable);
        }
    }

    /* renamed from: b.b.a.a.a$b */
    /* loaded from: classes.dex */
    static class ExecutorC0891b implements Executor {
        ExecutorC0891b() {
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            C0889a.m5027d().mo5219a(runnable);
        }
    }

    private C0889a() {
        C0892b c0892b = new C0892b();
        this.f4841e = c0892b;
        this.f4840d = c0892b;
    }

    /* renamed from: d */
    public static C0889a m5027d() {
        if (f4837a != null) {
            return f4837a;
        }
        synchronized (C0889a.class) {
            if (f4837a == null) {
                f4837a = new C0889a();
            }
        }
        return f4837a;
    }

    @Override // p006b.p015b.p016a.p017a.AbstractC0894c
    /* renamed from: a */
    public void mo5219a(Runnable runnable) {
        this.f4840d.mo5219a(runnable);
    }

    @Override // p006b.p015b.p016a.p017a.AbstractC0894c
    /* renamed from: b */
    public boolean mo5220b() {
        return this.f4840d.mo5220b();
    }

    @Override // p006b.p015b.p016a.p017a.AbstractC0894c
    /* renamed from: c */
    public void mo5221c(Runnable runnable) {
        this.f4840d.mo5221c(runnable);
    }
}
