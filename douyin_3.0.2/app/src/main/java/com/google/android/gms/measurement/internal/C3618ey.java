package com.google.android.gms.measurement.internal;

import android.content.Context;
import com.google.android.gms.common.internal.C2793aa;
import com.google.android.gms.common.util.AbstractC2956f;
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
public final class C3618ey extends AbstractC3643fw {

    /* renamed from: j */
    private static final AtomicLong f20896j = new AtomicLong(Long.MIN_VALUE);

    /* renamed from: a */
    private C3623fc f20897a;

    /* renamed from: b */
    private C3623fc f20898b;

    /* renamed from: i */
    private volatile boolean f20905i;

    /* renamed from: g */
    private final Object f20903g = new Object();

    /* renamed from: h */
    private final Semaphore f20904h = new Semaphore(2);

    /* renamed from: c */
    private final PriorityBlockingQueue<C3619ez<?>> f20899c = new PriorityBlockingQueue<>();

    /* renamed from: d */
    private final BlockingQueue<C3619ez<?>> f20900d = new LinkedBlockingQueue();

    /* renamed from: e */
    private final Thread.UncaughtExceptionHandler f20901e = new C3621fa(this, "Thread death: Uncaught exception on worker thread");

    /* renamed from: f */
    private final Thread.UncaughtExceptionHandler f20902f = new C3621fa(this, "Thread death: Uncaught exception on network thread");

    /* JADX INFO: Access modifiers changed from: package-private */
    public C3618ey(C3622fb fbVar) {
        super(fbVar);
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC3643fw
    /* renamed from: a */
    protected final boolean mo15925a() {
        return false;
    }

    @Override // com.google.android.gms.measurement.internal.C3644fx
    /* renamed from: j */
    public final void mo15665j() {
        if (Thread.currentThread() != this.f20897a) {
            throw new IllegalStateException("Call expected from worker thread");
        }
    }

    @Override // com.google.android.gms.measurement.internal.C3644fx
    /* renamed from: i */
    public final void mo15666i() {
        if (Thread.currentThread() != this.f20898b) {
            throw new IllegalStateException("Call expected from network thread");
        }
    }

    /* renamed from: c */
    public final boolean m16354c() {
        return Thread.currentThread() == this.f20897a;
    }

    /* renamed from: a */
    public final <V> Future<V> m16360a(Callable<V> callable) throws IllegalStateException {
        m16219A();
        C2793aa.m19050a(callable);
        C3619ez<?> ezVar = new C3619ez<>(this, (Callable<?>) callable, false, "Task exception on worker thread");
        if (Thread.currentThread() == this.f20897a) {
            if (!this.f20899c.isEmpty()) {
                mo15690D_().m16436e().m16429a("Callable skipped the worker queue.");
            }
            ezVar.run();
        } else {
            m16362a(ezVar);
        }
        return ezVar;
    }

    /* renamed from: b */
    public final <V> Future<V> m16355b(Callable<V> callable) throws IllegalStateException {
        m16219A();
        C2793aa.m19050a(callable);
        C3619ez<?> ezVar = new C3619ez<>(this, (Callable<?>) callable, true, "Task exception on worker thread");
        if (Thread.currentThread() == this.f20897a) {
            ezVar.run();
        } else {
            m16362a(ezVar);
        }
        return ezVar;
    }

    /* renamed from: a */
    public final void m16361a(Runnable runnable) throws IllegalStateException {
        m16219A();
        C2793aa.m19050a(runnable);
        m16362a(new C3619ez<>(this, runnable, false, "Task exception on worker thread"));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final <T> T m16359a(AtomicReference<T> atomicReference, long j, String str, Runnable runnable) {
        synchronized (atomicReference) {
            mo15689E_().m16361a(runnable);
            try {
                atomicReference.wait(15000L);
            } catch (InterruptedException unused) {
                C3591dy e = mo15690D_().m16436e();
                String valueOf = String.valueOf(str);
                e.m16429a(valueOf.length() != 0 ? "Interrupted waiting for ".concat(valueOf) : new String("Interrupted waiting for "));
                return null;
            }
        }
        T t = atomicReference.get();
        if (t == null) {
            C3591dy e2 = mo15690D_().m16436e();
            String valueOf2 = String.valueOf(str);
            e2.m16429a(valueOf2.length() != 0 ? "Timed out waiting for ".concat(valueOf2) : new String("Timed out waiting for "));
        }
        return t;
    }

    /* renamed from: a */
    private final void m16362a(C3619ez<?> ezVar) {
        synchronized (this.f20903g) {
            this.f20899c.add(ezVar);
            if (this.f20897a == null) {
                this.f20897a = new C3623fc(this, "Measurement Worker", this.f20899c);
                this.f20897a.setUncaughtExceptionHandler(this.f20901e);
                this.f20897a.start();
            } else {
                this.f20897a.m16307a();
            }
        }
    }

    /* renamed from: b */
    public final void m16356b(Runnable runnable) throws IllegalStateException {
        m16219A();
        C2793aa.m19050a(runnable);
        C3619ez<?> ezVar = new C3619ez<>(this, runnable, false, "Task exception on network thread");
        synchronized (this.f20903g) {
            this.f20900d.add(ezVar);
            if (this.f20898b == null) {
                this.f20898b = new C3623fc(this, "Measurement Network", this.f20900d);
                this.f20898b.setUncaughtExceptionHandler(this.f20902f);
                this.f20898b.start();
            } else {
                this.f20898b.m16307a();
            }
        }
    }

    @Override // com.google.android.gms.measurement.internal.C3644fx
    /* renamed from: g */
    public final /* bridge */ /* synthetic */ void mo15668g() {
        super.mo15668g();
    }

    @Override // com.google.android.gms.measurement.internal.C3644fx
    /* renamed from: h */
    public final /* bridge */ /* synthetic */ void mo15667h() {
        super.mo15667h();
    }

    @Override // com.google.android.gms.measurement.internal.C3644fx
    /* renamed from: k */
    public final /* bridge */ /* synthetic */ C3701i mo15664k() {
        return super.mo15664k();
    }

    @Override // com.google.android.gms.measurement.internal.C3644fx, com.google.android.gms.measurement.internal.AbstractC3646fz
    /* renamed from: l */
    public final /* bridge */ /* synthetic */ AbstractC2956f mo15663l() {
        return super.mo15663l();
    }

    @Override // com.google.android.gms.measurement.internal.C3644fx, com.google.android.gms.measurement.internal.AbstractC3646fz
    /* renamed from: H_ */
    public final /* bridge */ /* synthetic */ Context mo15686H_() {
        return super.mo15686H_();
    }

    @Override // com.google.android.gms.measurement.internal.C3644fx
    /* renamed from: G_ */
    public final /* bridge */ /* synthetic */ C3587du mo15687G_() {
        return super.mo15687G_();
    }

    @Override // com.google.android.gms.measurement.internal.C3644fx
    /* renamed from: F_ */
    public final /* bridge */ /* synthetic */ C3748js mo15688F_() {
        return super.mo15688F_();
    }

    @Override // com.google.android.gms.measurement.internal.C3644fx, com.google.android.gms.measurement.internal.AbstractC3646fz
    /* renamed from: E_ */
    public final /* bridge */ /* synthetic */ C3618ey mo15689E_() {
        return super.mo15689E_();
    }

    @Override // com.google.android.gms.measurement.internal.C3644fx, com.google.android.gms.measurement.internal.AbstractC3646fz
    /* renamed from: D_ */
    public final /* bridge */ /* synthetic */ C3589dw mo15690D_() {
        return super.mo15690D_();
    }

    @Override // com.google.android.gms.measurement.internal.C3644fx
    /* renamed from: C_ */
    public final /* bridge */ /* synthetic */ C3604ek mo15691C_() {
        return super.mo15691C_();
    }

    @Override // com.google.android.gms.measurement.internal.C3644fx
    /* renamed from: B_ */
    public final /* bridge */ /* synthetic */ C3763kg mo15692B_() {
        return super.mo15692B_();
    }

    @Override // com.google.android.gms.measurement.internal.C3644fx, com.google.android.gms.measurement.internal.AbstractC3646fz
    /* renamed from: A_ */
    public final /* bridge */ /* synthetic */ C3762kf mo15693A_() {
        return super.mo15693A_();
    }
}
