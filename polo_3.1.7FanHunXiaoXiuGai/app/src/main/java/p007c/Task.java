package p007c;

import bolts.ExecutorException;
import bolts.UnobservedTaskException;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;

/* renamed from: c.g */
/* loaded from: classes.dex */
public class Task<TResult> {

    /* renamed from: i */
    public static final Executor f95i = BoltsExecutors.m21541b();

    /* renamed from: j */
    public static volatile AbstractC0547f f96j;

    /* renamed from: b */
    public boolean f98b;

    /* renamed from: c */
    public boolean f99c;

    /* renamed from: d */
    public TResult f100d;

    /* renamed from: e */
    public Exception f101e;

    /* renamed from: f */
    public boolean f102f;

    /* renamed from: g */
    public UnobservedErrorNotifier f103g;

    /* renamed from: a */
    public final Object f97a = new Object();

    /* renamed from: h */
    public List<Continuation<TResult, Void>> f104h = new ArrayList();

    /* compiled from: Task.java */
    /* renamed from: c.g$a */
    /* loaded from: classes.dex */
    public class C0541a implements Continuation<TResult, Void> {

        /* renamed from: a */
        public final /* synthetic */ TaskCompletionSource f105a;

        /* renamed from: b */
        public final /* synthetic */ Continuation f106b;

        /* renamed from: c */
        public final /* synthetic */ Executor f107c;

        /* renamed from: d */
        public final /* synthetic */ CancellationToken f108d;

        public C0541a(Task gVar, TaskCompletionSource hVar, Continuation fVar, Executor executor, CancellationToken cVar) {
            this.f105a = hVar;
            this.f106b = fVar;
            this.f107c = executor;
            this.f108d = cVar;
        }

        @Override // p007c.Continuation
        /* renamed from: a  reason: avoid collision after fix types in other method */
        public Void mo12402a(Task<TResult> gVar) {
            Task.m21510d(this.f105a, this.f106b, gVar, this.f107c, this.f108d);
            return null;
        }
    }

    /* compiled from: Task.java */
    /* renamed from: c.g$b */
    /* loaded from: classes.dex */
    public class C0542b implements Continuation<TResult, Void> {

        /* renamed from: a */
        public final /* synthetic */ TaskCompletionSource f109a;

        /* renamed from: b */
        public final /* synthetic */ Continuation f110b;

        /* renamed from: c */
        public final /* synthetic */ Executor f111c;

        /* renamed from: d */
        public final /* synthetic */ CancellationToken f112d;

        public C0542b(Task gVar, TaskCompletionSource hVar, Continuation fVar, Executor executor, CancellationToken cVar) {
            this.f109a = hVar;
            this.f110b = fVar;
            this.f111c = executor;
            this.f112d = cVar;
        }

        @Override // p007c.Continuation
        /* renamed from: a  reason: avoid collision after fix types in other method */
        public Void mo12402a(Task<TResult> gVar) {
            Task.m21512c(this.f109a, this.f110b, gVar, this.f111c, this.f112d);
            return null;
        }
    }

    /* compiled from: Task.java */
    /* renamed from: c.g$c */
    /* loaded from: classes.dex */
    public static class RunnableC0543c implements Runnable {

        /* renamed from: b */
        public final /* synthetic */ CancellationToken f113b;

        /* renamed from: c */
        public final /* synthetic */ TaskCompletionSource f114c;

        /* renamed from: d */
        public final /* synthetic */ Continuation f115d;

        /* renamed from: e */
        public final /* synthetic */ Task f116e;

        public RunnableC0543c(CancellationToken cVar, TaskCompletionSource hVar, Continuation fVar, Task gVar) {
            this.f113b = cVar;
            this.f114c = hVar;
            this.f115d = fVar;
            this.f116e = gVar;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Runnable
        public void run() {
            CancellationToken cVar = this.f113b;
            if (cVar == null || !cVar.m21536a()) {
                try {
                    this.f114c.m21502a((TaskCompletionSource) this.f115d.mo12402a(this.f116e));
                } catch (CancellationException unused) {
                    this.f114c.m21501b();
                } catch (Exception e) {
                    this.f114c.m21503a(e);
                }
            } else {
                this.f114c.m21501b();
            }
        }
    }

    /* compiled from: Task.java */
    /* renamed from: c.g$d */
    /* loaded from: classes.dex */
    public static class RunnableC0544d implements Runnable {

        /* renamed from: b */
        public final /* synthetic */ CancellationToken f117b;

        /* renamed from: c */
        public final /* synthetic */ TaskCompletionSource f118c;

        /* renamed from: d */
        public final /* synthetic */ Continuation f119d;

        /* renamed from: e */
        public final /* synthetic */ Task f120e;

        /* compiled from: Task.java */
        /* renamed from: c.g$d$a */
        /* loaded from: classes.dex */
        public class C0545a implements Continuation<TContinuationResult, Void> {
            public C0545a() {
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // p007c.Continuation
            /* renamed from: a  reason: avoid collision after fix types in other method */
            public Void mo12402a(Task<TContinuationResult> gVar) {
                CancellationToken cVar = RunnableC0544d.this.f117b;
                if (cVar == null || !cVar.m21536a()) {
                    if (gVar.m21513c()) {
                        RunnableC0544d.this.f118c.m21501b();
                    } else if (gVar.m21509e()) {
                        RunnableC0544d.this.f118c.m21503a(gVar.m21526a());
                    } else {
                        RunnableC0544d.this.f118c.m21502a((TaskCompletionSource) gVar.m21517b());
                    }
                    return null;
                }
                RunnableC0544d.this.f118c.m21501b();
                return null;
            }
        }

        public RunnableC0544d(CancellationToken cVar, TaskCompletionSource hVar, Continuation fVar, Task gVar) {
            this.f117b = cVar;
            this.f118c = hVar;
            this.f119d = fVar;
            this.f120e = gVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            CancellationToken cVar = this.f117b;
            if (cVar == null || !cVar.m21536a()) {
                try {
                    Task gVar = (Task) this.f119d.mo12402a(this.f120e);
                    if (gVar == null) {
                        this.f118c.m21502a((TaskCompletionSource) null);
                    } else {
                        gVar.m21525a((Continuation) new C0545a());
                    }
                } catch (CancellationException unused) {
                    this.f118c.m21501b();
                } catch (Exception e) {
                    this.f118c.m21503a(e);
                }
            } else {
                this.f118c.m21501b();
            }
        }
    }

    /* compiled from: Task.java */
    /* renamed from: c.g$e */
    /* loaded from: classes.dex */
    public static class RunnableC0546e implements Runnable {

        /* renamed from: b */
        public final /* synthetic */ CancellationToken f122b;

        /* renamed from: c */
        public final /* synthetic */ TaskCompletionSource f123c;

        /* renamed from: d */
        public final /* synthetic */ Callable f124d;

        public RunnableC0546e(CancellationToken cVar, TaskCompletionSource hVar, Callable callable) {
            this.f122b = cVar;
            this.f123c = hVar;
            this.f124d = callable;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Runnable
        public void run() {
            CancellationToken cVar = this.f122b;
            if (cVar == null || !cVar.m21536a()) {
                try {
                    this.f123c.m21502a((TaskCompletionSource) this.f124d.call());
                } catch (CancellationException unused) {
                    this.f123c.m21501b();
                } catch (Exception e) {
                    this.f123c.m21503a(e);
                }
            } else {
                this.f123c.m21501b();
            }
        }
    }

    /* compiled from: Task.java */
    /* renamed from: c.g$f */
    /* loaded from: classes.dex */
    public interface AbstractC0547f {
        /* renamed from: a */
        void m21505a(Task<?> gVar, UnobservedTaskException unobservedTaskException);
    }

    static {
        BoltsExecutors.m21542a();
        AndroidExecutors.m21543b();
        new Task((Object) null);
        new Task(true);
        new Task(false);
        new Task(true);
    }

    public Task() {
    }

    /* renamed from: h */
    public static AbstractC0547f m21506h() {
        return f96j;
    }

    /* renamed from: c */
    public boolean m21513c() {
        boolean z;
        synchronized (this.f97a) {
            z = this.f99c;
        }
        return z;
    }

    /* renamed from: d */
    public boolean m21511d() {
        boolean z;
        synchronized (this.f97a) {
            z = this.f98b;
        }
        return z;
    }

    /* renamed from: e */
    public boolean m21509e() {
        boolean z;
        synchronized (this.f97a) {
            z = m21526a() != null;
        }
        return z;
    }

    /* renamed from: f */
    public final void m21508f() {
        synchronized (this.f97a) {
            for (Continuation<TResult, Void> fVar : this.f104h) {
                try {
                    fVar.mo12402a(this);
                } catch (RuntimeException e) {
                    throw e;
                } catch (Exception e2) {
                    throw new RuntimeException(e2);
                }
            }
            this.f104h = null;
        }
    }

    /* renamed from: g */
    public boolean m21507g() {
        synchronized (this.f97a) {
            if (this.f98b) {
                return false;
            }
            this.f98b = true;
            this.f99c = true;
            this.f97a.notifyAll();
            m21508f();
            return true;
        }
    }

    /* renamed from: a */
    public Exception m21526a() {
        Exception exc;
        synchronized (this.f97a) {
            if (this.f101e != null) {
                this.f102f = true;
                if (this.f103g != null) {
                    this.f103g.m21497a();
                    this.f103g = null;
                }
            }
            exc = this.f101e;
        }
        return exc;
    }

    /* renamed from: b */
    public TResult m21517b() {
        TResult tresult;
        synchronized (this.f97a) {
            tresult = this.f100d;
        }
        return tresult;
    }

    public Task(TResult tresult) {
        m21521a((Task<TResult>) tresult);
    }

    /* renamed from: c */
    public static <TContinuationResult, TResult> void m21512c(TaskCompletionSource<TContinuationResult> hVar, Continuation<TResult, Task<TContinuationResult>> fVar, Task<TResult> gVar, Executor executor, CancellationToken cVar) {
        try {
            executor.execute(new RunnableC0544d(cVar, hVar, fVar, gVar));
        } catch (Exception e) {
            hVar.m21503a(new ExecutorException(e));
        }
    }

    /* renamed from: d */
    public static <TContinuationResult, TResult> void m21510d(TaskCompletionSource<TContinuationResult> hVar, Continuation<TResult, TContinuationResult> fVar, Task<TResult> gVar, Executor executor, CancellationToken cVar) {
        try {
            executor.execute(new RunnableC0543c(cVar, hVar, fVar, gVar));
        } catch (Exception e) {
            hVar.m21503a(new ExecutorException(e));
        }
    }

    /* renamed from: b */
    public <TContinuationResult> Task<TContinuationResult> m21515b(Continuation<TResult, Task<TContinuationResult>> fVar, Executor executor, CancellationToken cVar) {
        boolean d;
        TaskCompletionSource hVar = new TaskCompletionSource();
        synchronized (this.f97a) {
            d = m21511d();
            if (!d) {
                this.f104h.add(new C0542b(this, hVar, fVar, executor, cVar));
            }
        }
        if (d) {
            m21512c(hVar, fVar, this, executor, cVar);
        }
        return hVar.m21504a();
    }

    public Task(boolean z) {
        if (z) {
            m21507g();
        } else {
            m21521a((Task<TResult>) null);
        }
    }

    /* renamed from: a */
    public static <TResult> Task<TResult> m21519a(Callable<TResult> callable, Executor executor) {
        return m21518a(callable, executor, (CancellationToken) null);
    }

    /* renamed from: a */
    public static <TResult> Task<TResult> m21518a(Callable<TResult> callable, Executor executor, CancellationToken cVar) {
        TaskCompletionSource hVar = new TaskCompletionSource();
        try {
            executor.execute(new RunnableC0546e(cVar, hVar, callable));
        } catch (Exception e) {
            hVar.m21503a((Exception) new ExecutorException(e));
        }
        return hVar.m21504a();
    }

    /* renamed from: b */
    public <TContinuationResult> Task<TContinuationResult> m21516b(Continuation<TResult, Task<TContinuationResult>> fVar) {
        return m21515b(fVar, f95i, null);
    }

    /* renamed from: a */
    public static <TResult> Task<TResult> m21520a(Callable<TResult> callable) {
        return m21518a(callable, f95i, (CancellationToken) null);
    }

    /* renamed from: a */
    public <TContinuationResult> Task<TContinuationResult> m21524a(Continuation<TResult, TContinuationResult> fVar, Executor executor, CancellationToken cVar) {
        boolean d;
        TaskCompletionSource hVar = new TaskCompletionSource();
        synchronized (this.f97a) {
            d = m21511d();
            if (!d) {
                this.f104h.add(new C0541a(this, hVar, fVar, executor, cVar));
            }
        }
        if (d) {
            m21510d(hVar, fVar, this, executor, cVar);
        }
        return hVar.m21504a();
    }

    /* renamed from: a */
    public <TContinuationResult> Task<TContinuationResult> m21525a(Continuation<TResult, TContinuationResult> fVar) {
        return m21524a(fVar, f95i, (CancellationToken) null);
    }

    /* renamed from: a */
    public boolean m21521a(TResult tresult) {
        synchronized (this.f97a) {
            if (this.f98b) {
                return false;
            }
            this.f98b = true;
            this.f100d = tresult;
            this.f97a.notifyAll();
            m21508f();
            return true;
        }
    }

    /* renamed from: a */
    public boolean m21522a(Exception exc) {
        synchronized (this.f97a) {
            if (this.f98b) {
                return false;
            }
            this.f98b = true;
            this.f101e = exc;
            this.f102f = false;
            this.f97a.notifyAll();
            m21508f();
            if (!this.f102f && m21506h() != null) {
                this.f103g = new UnobservedErrorNotifier(this);
            }
            return true;
        }
    }
}
