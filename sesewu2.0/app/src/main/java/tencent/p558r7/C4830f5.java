package tencent.p558r7;

import java.lang.Thread;
import java.util.Objects;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.Semaphore;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@20.1.2 */
/* renamed from: tencent.r7.f5 */
/* loaded from: classes.dex */
public final class C4830f5 extends AbstractC4807d6 {

    /* renamed from: k */
    public static final AtomicLong f18829k = new AtomicLong(Long.MIN_VALUE);

    /* renamed from: c */
    public C4818e5 f18830c;

    /* renamed from: d */
    public C4818e5 f18831d;

    /* renamed from: i */
    public final Object f18836i = new Object();

    /* renamed from: j */
    public final Semaphore f18837j = new Semaphore(2);

    /* renamed from: e */
    public final PriorityBlockingQueue f18832e = new PriorityBlockingQueue();

    /* renamed from: f */
    public final BlockingQueue f18833f = new LinkedBlockingQueue();

    /* renamed from: g */
    public final Thread.UncaughtExceptionHandler f18834g = new C4794c5(this, "Thread death: Uncaught exception on worker thread");

    /* renamed from: h */
    public final Thread.UncaughtExceptionHandler f18835h = new C4794c5(this, "Thread death: Uncaught exception on network thread");

    public C4830f5(C4866i5 i5Var) {
        super(i5Var);
    }

    @Override // tencent.p558r7.C4795c6
    /* renamed from: g */
    public final void mo4267g() {
        if (Thread.currentThread() != this.f18831d) {
            throw new IllegalStateException("Call expected from network thread");
        }
    }

    @Override // tencent.p558r7.C4795c6
    /* renamed from: h */
    public final void mo4266h() {
        if (Thread.currentThread() != this.f18830c) {
            throw new IllegalStateException("Call expected from worker thread");
        }
    }

    @Override // tencent.p558r7.AbstractC4807d6
    /* renamed from: j */
    public final boolean mo3896j() {
        return false;
    }

    /* renamed from: o */
    public final Object m4265o(AtomicReference atomicReference, long j, String str, Runnable runnable) {
        synchronized (atomicReference) {
            this.f18755a.mo4177a().m4262r(runnable);
            try {
                atomicReference.wait(j);
            } catch (InterruptedException unused) {
                C5044x3 x3Var = this.f18755a.mo4174d().f19581i;
                x3Var.m3909a("Interrupted waiting for " + str);
                return null;
            }
        }
        Object obj = atomicReference.get();
        if (obj == null) {
            this.f18755a.mo4174d().f19581i.m3909a("Timed out waiting for ".concat(str));
        }
        return obj;
    }

    /* renamed from: p */
    public final Future m4264p(Callable callable) {
        m4276k();
        C4806d5 d5Var = new C4806d5(this, callable, false);
        if (Thread.currentThread() == this.f18830c) {
            if (!this.f18832e.isEmpty()) {
                this.f18755a.mo4174d().f19581i.m3909a("Callable skipped the worker queue.");
            }
            d5Var.run();
        } else {
            m4259u(d5Var);
        }
        return d5Var;
    }

    /* renamed from: q */
    public final void m4263q(Runnable runnable) {
        m4276k();
        C4806d5 d5Var = new C4806d5(this, runnable, false, "Task exception on network thread");
        synchronized (this.f18836i) {
            this.f18833f.add(d5Var);
            C4818e5 e5Var = this.f18831d;
            if (e5Var == null) {
                C4818e5 e5Var2 = new C4818e5(this, "Measurement Network", this.f18833f);
                this.f18831d = e5Var2;
                e5Var2.setUncaughtExceptionHandler(this.f18835h);
                this.f18831d.start();
            } else {
                synchronized (e5Var.f18808a) {
                    e5Var.f18808a.notifyAll();
                }
            }
        }
    }

    /* renamed from: r */
    public final void m4262r(Runnable runnable) {
        m4276k();
        Objects.requireNonNull(runnable, "null reference");
        m4259u(new C4806d5(this, runnable, false, "Task exception on worker thread"));
    }

    /* renamed from: s */
    public final void m4261s(Runnable runnable) {
        m4276k();
        m4259u(new C4806d5(this, runnable, true, "Task exception on worker thread"));
    }

    /* renamed from: t */
    public final boolean m4260t() {
        return Thread.currentThread() == this.f18830c;
    }

    /* renamed from: u */
    public final void m4259u(C4806d5 d5Var) {
        synchronized (this.f18836i) {
            this.f18832e.add(d5Var);
            C4818e5 e5Var = this.f18830c;
            if (e5Var == null) {
                C4818e5 e5Var2 = new C4818e5(this, "Measurement Worker", this.f18832e);
                this.f18830c = e5Var2;
                e5Var2.setUncaughtExceptionHandler(this.f18834g);
                this.f18830c.start();
            } else {
                synchronized (e5Var.f18808a) {
                    e5Var.f18808a.notifyAll();
                }
            }
        }
    }
}
