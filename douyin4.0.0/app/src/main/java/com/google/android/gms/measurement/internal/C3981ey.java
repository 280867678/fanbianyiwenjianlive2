package com.google.android.gms.measurement.internal;

import android.content.Context;
import com.google.android.gms.common.internal.C3156aa;
import com.google.android.gms.common.util.AbstractC3319f;
import java.lang.Thread;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.Semaphore;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.ey */
/* loaded from: classes.dex */
public final class C3981ey extends AbstractC4006fw {

    /* renamed from: j */
    private static final AtomicLong f22922j = new AtomicLong(Long.MIN_VALUE);

    /* renamed from: a */
    private C3986fc f22923a;

    /* renamed from: b */
    private C3986fc f22924b;

    /* renamed from: i */
    private volatile boolean f22931i;

    /* renamed from: g */
    private final Object f22929g = new Object();

    /* renamed from: h */
    private final Semaphore f22930h = new Semaphore(2);

    /* renamed from: c */
    private final PriorityBlockingQueue<C3982ez<?>> f22925c = new PriorityBlockingQueue<>();

    /* renamed from: d */
    private final BlockingQueue<C3982ez<?>> f22926d = new LinkedBlockingQueue();

    /* renamed from: e */
    private final Thread.UncaughtExceptionHandler f22927e = new C3984fa(this, "Thread death: Uncaught exception on worker thread");

    /* renamed from: f */
    private final Thread.UncaughtExceptionHandler f22928f = new C3984fa(this, "Thread death: Uncaught exception on network thread");

    /* JADX INFO: Access modifiers changed from: package-private */
    public C3981ey(C3985fb fbVar) {
        super(fbVar);
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC4006fw
    /* renamed from: a */
    protected final boolean mo18510a() {
        return false;
    }

    @Override // com.google.android.gms.measurement.internal.C4007fx
    /* renamed from: j */
    public final void mo18251j() {
        if (Thread.currentThread() != this.f22923a) {
            throw new IllegalStateException("Call expected from worker thread");
        }
    }

    @Override // com.google.android.gms.measurement.internal.C4007fx
    /* renamed from: i */
    public final void mo18252i() {
        if (Thread.currentThread() != this.f22924b) {
            throw new IllegalStateException("Call expected from network thread");
        }
    }

    /* renamed from: c */
    public final boolean m18939c() {
        return Thread.currentThread() == this.f22923a;
    }

    /* renamed from: a */
    public final <V> Future<V> m18945a(Callable<V> callable) throws IllegalStateException {
        m18804A();
        C3156aa.m21635a(callable);
        C3982ez<?> ezVar = new C3982ez<>(this, (Callable<?>) callable, false, "Task exception on worker thread");
        if (Thread.currentThread() == this.f22923a) {
            if (!this.f22925c.isEmpty()) {
                mo18276C_().m19021e().m19014a("Callable skipped the worker queue.");
            }
            ezVar.run();
        } else {
            m18947a(ezVar);
        }
        return ezVar;
    }

    /* renamed from: b */
    public final <V> Future<V> m18940b(Callable<V> callable) throws IllegalStateException {
        m18804A();
        C3156aa.m21635a(callable);
        C3982ez<?> ezVar = new C3982ez<>(this, (Callable<?>) callable, true, "Task exception on worker thread");
        if (Thread.currentThread() == this.f22923a) {
            ezVar.run();
        } else {
            m18947a(ezVar);
        }
        return ezVar;
    }

    /* renamed from: a */
    public final void m18946a(Runnable runnable) throws IllegalStateException {
        m18804A();
        C3156aa.m21635a(runnable);
        m18947a(new C3982ez<>(this, runnable, false, "Task exception on worker thread"));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final <T> T m18944a(AtomicReference<T> atomicReference, long j, String str, Runnable runnable) {
        synchronized (atomicReference) {
            mo18275D_().m18946a(runnable);
            try {
                atomicReference.wait(15000L);
            } catch (InterruptedException unused) {
                C3954dy e = mo18276C_().m19021e();
                String valueOf = String.valueOf(str);
                e.m19014a(valueOf.length() != 0 ? "Interrupted waiting for ".concat(valueOf) : new String("Interrupted waiting for "));
                return null;
            }
        }
        T t = atomicReference.get();
        if (t == null) {
            C3954dy e2 = mo18276C_().m19021e();
            String valueOf2 = String.valueOf(str);
            e2.m19014a(valueOf2.length() != 0 ? "Timed out waiting for ".concat(valueOf2) : new String("Timed out waiting for "));
        }
        return t;
    }

    /* renamed from: a */
    private final void m18947a(C3982ez<?> ezVar) {
        synchronized (this.f22929g) {
            this.f22925c.add(ezVar);
            if (this.f22923a == null) {
                this.f22923a = new C3986fc(this, "Measurement Worker", this.f22925c);
                this.f22923a.setUncaughtExceptionHandler(this.f22927e);
                this.f22923a.start();
            } else {
                this.f22923a.m18892a();
            }
        }
    }

    /* renamed from: b */
    public final void m18941b(Runnable runnable) throws IllegalStateException {
        m18804A();
        C3156aa.m21635a(runnable);
        C3982ez<?> ezVar = new C3982ez<>(this, runnable, false, "Task exception on network thread");
        synchronized (this.f22929g) {
            this.f22926d.add(ezVar);
            if (this.f22924b == null) {
                this.f22924b = new C3986fc(this, "Measurement Network", this.f22926d);
                this.f22924b.setUncaughtExceptionHandler(this.f22928f);
                this.f22924b.start();
            } else {
                this.f22924b.m18892a();
            }
        }
    }

    @Override // com.google.android.gms.measurement.internal.C4007fx
    /* renamed from: g */
    public final /* bridge */ /* synthetic */ void mo18254g() {
        super.mo18254g();
    }

    @Override // com.google.android.gms.measurement.internal.C4007fx
    /* renamed from: h */
    public final /* bridge */ /* synthetic */ void mo18253h() {
        super.mo18253h();
    }

    @Override // com.google.android.gms.measurement.internal.C4007fx
    /* renamed from: k */
    public final /* bridge */ /* synthetic */ C4064i mo18250k() {
        return super.mo18250k();
    }

    @Override // com.google.android.gms.measurement.internal.C4007fx, com.google.android.gms.measurement.internal.AbstractC4009fz
    /* renamed from: l */
    public final /* bridge */ /* synthetic */ AbstractC3319f mo18249l() {
        return super.mo18249l();
    }

    @Override // com.google.android.gms.measurement.internal.C4007fx, com.google.android.gms.measurement.internal.AbstractC4009fz
    /* renamed from: G_ */
    public final /* bridge */ /* synthetic */ Context mo18272G_() {
        return super.mo18272G_();
    }

    @Override // com.google.android.gms.measurement.internal.C4007fx
    /* renamed from: F_ */
    public final /* bridge */ /* synthetic */ C3950du mo18273F_() {
        return super.mo18273F_();
    }

    @Override // com.google.android.gms.measurement.internal.C4007fx
    /* renamed from: E_ */
    public final /* bridge */ /* synthetic */ C4111js mo18274E_() {
        return super.mo18274E_();
    }

    @Override // com.google.android.gms.measurement.internal.C4007fx, com.google.android.gms.measurement.internal.AbstractC4009fz
    /* renamed from: D_ */
    public final /* bridge */ /* synthetic */ C3981ey mo18275D_() {
        return super.mo18275D_();
    }

    @Override // com.google.android.gms.measurement.internal.C4007fx, com.google.android.gms.measurement.internal.AbstractC4009fz
    /* renamed from: C_ */
    public final /* bridge */ /* synthetic */ C3952dw mo18276C_() {
        return super.mo18276C_();
    }

    @Override // com.google.android.gms.measurement.internal.C4007fx
    /* renamed from: B_ */
    public final /* bridge */ /* synthetic */ C3967ek mo18277B_() {
        return super.mo18277B_();
    }

    @Override // com.google.android.gms.measurement.internal.C4007fx
    /* renamed from: A_ */
    public final /* bridge */ /* synthetic */ C4126kg mo18278A_() {
        return super.mo18278A_();
    }

    @Override // com.google.android.gms.measurement.internal.C4007fx, com.google.android.gms.measurement.internal.AbstractC4009fz
    /* renamed from: z_ */
    public final /* bridge */ /* synthetic */ C4125kf mo18247z_() {
        return super.mo18247z_();
    }
}
