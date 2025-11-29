package com.google.android.gms.common.api.internal;

import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import android.util.Log;
import android.util.Pair;
import androidx.annotation.NonNull;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.annotation.KeepName;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.i;
import com.google.android.gms.common.api.k;
import com.google.android.gms.common.api.m;
import com.google.android.gms.common.api.p;
import com.google.android.gms.common.api.q;
import com.google.android.gms.common.api.s;
import com.google.android.gms.common.api.t;
import com.google.android.gms.common.internal.a0;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.internal.base.o;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

@KeepForSdk
@KeepName
/* loaded from: classes.dex */
public abstract class BasePendingResult<R extends p> extends k<R> {
    static final ThreadLocal<Boolean> p = new g3();

    /* renamed from: a  reason: collision with root package name */
    private final Object f5771a;

    /* renamed from: b  reason: collision with root package name */
    private final a<R> f5772b;

    /* renamed from: c  reason: collision with root package name */
    private final WeakReference<i> f5773c;

    /* renamed from: d  reason: collision with root package name */
    private final CountDownLatch f5774d;
    private final ArrayList<k.a> e;
    private q<? super R> f;
    private final AtomicReference<t2> g;
    private R h;
    private Status i;
    private volatile boolean j;
    private boolean k;
    private boolean l;
    private com.google.android.gms.common.internal.q m;
    @KeepName
    private b mResultGuardian;
    private volatile n2<R> n;
    private boolean o;

    @VisibleForTesting
    /* loaded from: classes.dex */
    public static class a<R extends p> extends o {
        public a() {
            this(Looper.getMainLooper());
        }

        public final void a(q<? super R> qVar, R r) {
            sendMessage(obtainMessage(1, new Pair(qVar, r)));
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            int i = message.what;
            if (i == 1) {
                Pair pair = (Pair) message.obj;
                q qVar = (q) pair.first;
                p pVar = (p) pair.second;
                try {
                    qVar.a(pVar);
                } catch (RuntimeException e) {
                    BasePendingResult.c(pVar);
                    throw e;
                }
            } else if (i != 2) {
                StringBuilder sb = new StringBuilder(45);
                sb.append("Don't know how to handle message: ");
                sb.append(i);
                Log.wtf("BasePendingResult", sb.toString(), new Exception());
            } else {
                ((BasePendingResult) message.obj).c(Status.v0);
            }
        }

        public a(Looper looper) {
            super(looper);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public final class b {
        private b() {
        }

        protected final void finalize() throws Throwable {
            BasePendingResult.c(BasePendingResult.this.h);
            super.finalize();
        }

        /* synthetic */ b(BasePendingResult basePendingResult, g3 g3Var) {
            this();
        }
    }

    @Deprecated
    BasePendingResult() {
        this.f5771a = new Object();
        this.f5774d = new CountDownLatch(1);
        this.e = new ArrayList<>();
        this.g = new AtomicReference<>();
        this.o = false;
        this.f5772b = new a<>(Looper.getMainLooper());
        this.f5773c = new WeakReference<>(null);
    }

    private final R h() {
        R r;
        synchronized (this.f5771a) {
            a0.b(!this.j, "Result has already been consumed.");
            a0.b(e(), "Result is not ready.");
            r = this.h;
            this.h = null;
            this.f = null;
            this.j = true;
        }
        t2 andSet = this.g.getAndSet(null);
        if (andSet != null) {
            andSet.a(this);
        }
        return r;
    }

    @Override // com.google.android.gms.common.api.k
    public final R a() {
        a0.c("await must not be called on the UI thread");
        boolean z = true;
        a0.b(!this.j, "Result has already been consumed");
        if (this.n != null) {
            z = false;
        }
        a0.b(z, "Cannot await if then() has been called.");
        try {
            this.f5774d.await();
        } catch (InterruptedException unused) {
            c(Status.t0);
        }
        a0.b(e(), "Result is not ready.");
        return h();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @NonNull
    @KeepForSdk
    public abstract R b(Status status);

    @Override // com.google.android.gms.common.api.k
    @KeepForSdk
    public void b() {
        synchronized (this.f5771a) {
            if (!this.k && !this.j) {
                if (this.m != null) {
                    try {
                        this.m.cancel();
                    } catch (RemoteException unused) {
                    }
                }
                c(this.h);
                this.k = true;
                b((BasePendingResult<R>) b(Status.w0));
            }
        }
    }

    @Override // com.google.android.gms.common.api.k
    public boolean c() {
        boolean z;
        synchronized (this.f5771a) {
            z = this.k;
        }
        return z;
    }

    @Override // com.google.android.gms.common.api.k
    public final Integer d() {
        return null;
    }

    @KeepForSdk
    public final boolean e() {
        return this.f5774d.getCount() == 0;
    }

    public final boolean f() {
        boolean c2;
        synchronized (this.f5771a) {
            if (this.f5773c.get() == null || !this.o) {
                b();
            }
            c2 = c();
        }
        return c2;
    }

    public final void g() {
        this.o = this.o || p.get().booleanValue();
    }

    public final void c(Status status) {
        synchronized (this.f5771a) {
            if (!e()) {
                a((BasePendingResult<R>) b(status));
                this.l = true;
            }
        }
    }

    @Override // com.google.android.gms.common.api.k
    public final R a(long j, TimeUnit timeUnit) {
        if (j > 0) {
            a0.c("await must not be called on the UI thread when time is greater than zero.");
        }
        boolean z = true;
        a0.b(!this.j, "Result has already been consumed.");
        if (this.n != null) {
            z = false;
        }
        a0.b(z, "Cannot await if then() has been called.");
        try {
            if (!this.f5774d.await(j, timeUnit)) {
                c(Status.v0);
            }
        } catch (InterruptedException unused) {
            c(Status.t0);
        }
        a0.b(e(), "Result is not ready.");
        return h();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @KeepForSdk
    public BasePendingResult(i iVar) {
        this.f5771a = new Object();
        this.f5774d = new CountDownLatch(1);
        this.e = new ArrayList<>();
        this.g = new AtomicReference<>();
        this.o = false;
        this.f5772b = new a<>(iVar != null ? iVar.f() : Looper.getMainLooper());
        this.f5773c = new WeakReference<>(iVar);
    }

    public static void c(p pVar) {
        if (pVar instanceof m) {
            try {
                ((m) pVar).release();
            } catch (RuntimeException e) {
                String valueOf = String.valueOf(pVar);
                StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 18);
                sb.append("Unable to release ");
                sb.append(valueOf);
                Log.w("BasePendingResult", sb.toString(), e);
            }
        }
    }

    private final void b(R r) {
        this.h = r;
        this.m = null;
        this.f5774d.countDown();
        this.i = this.h.U();
        if (this.k) {
            this.f = null;
        } else if (this.f != null) {
            this.f5772b.removeMessages(2);
            this.f5772b.a(this.f, h());
        } else if (this.h instanceof m) {
            this.mResultGuardian = new b(this, null);
        }
        ArrayList<k.a> arrayList = this.e;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            k.a aVar = arrayList.get(i);
            i++;
            aVar.a(this.i);
        }
        this.e.clear();
    }

    @Override // com.google.android.gms.common.api.k
    @KeepForSdk
    public final void a(q<? super R> qVar) {
        synchronized (this.f5771a) {
            if (qVar == null) {
                this.f = null;
                return;
            }
            boolean z = true;
            a0.b(!this.j, "Result has already been consumed.");
            if (this.n != null) {
                z = false;
            }
            a0.b(z, "Cannot set callbacks if then() has been called.");
            if (!c()) {
                if (e()) {
                    this.f5772b.a(qVar, h());
                } else {
                    this.f = qVar;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @KeepForSdk
    @Deprecated
    public BasePendingResult(Looper looper) {
        this.f5771a = new Object();
        this.f5774d = new CountDownLatch(1);
        this.e = new ArrayList<>();
        this.g = new AtomicReference<>();
        this.o = false;
        this.f5772b = new a<>(looper);
        this.f5773c = new WeakReference<>(null);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @VisibleForTesting
    @KeepForSdk
    public BasePendingResult(@NonNull a<R> aVar) {
        this.f5771a = new Object();
        this.f5774d = new CountDownLatch(1);
        this.e = new ArrayList<>();
        this.g = new AtomicReference<>();
        this.o = false;
        this.f5772b = (a) a0.a(aVar, (Object) "CallbackHandler must not be null");
        this.f5773c = new WeakReference<>(null);
    }

    @Override // com.google.android.gms.common.api.k
    @KeepForSdk
    public final void a(q<? super R> qVar, long j, TimeUnit timeUnit) {
        synchronized (this.f5771a) {
            if (qVar == null) {
                this.f = null;
                return;
            }
            boolean z = true;
            a0.b(!this.j, "Result has already been consumed.");
            if (this.n != null) {
                z = false;
            }
            a0.b(z, "Cannot set callbacks if then() has been called.");
            if (!c()) {
                if (e()) {
                    this.f5772b.a(qVar, h());
                } else {
                    this.f = qVar;
                    a<R> aVar = this.f5772b;
                    aVar.sendMessageDelayed(aVar.obtainMessage(2, this), timeUnit.toMillis(j));
                }
            }
        }
    }

    @Override // com.google.android.gms.common.api.k
    public final void a(k.a aVar) {
        a0.a(aVar != null, "Callback cannot be null.");
        synchronized (this.f5771a) {
            if (e()) {
                aVar.a(this.i);
            } else {
                this.e.add(aVar);
            }
        }
    }

    @Override // com.google.android.gms.common.api.k
    public <S extends p> t<S> a(s<? super R, ? extends S> sVar) {
        t<S> a2;
        a0.b(!this.j, "Result has already been consumed.");
        synchronized (this.f5771a) {
            boolean z = false;
            a0.b(this.n == null, "Cannot call then() twice.");
            a0.b(this.f == null, "Cannot call then() if callbacks are set.");
            if (!this.k) {
                z = true;
            }
            a0.b(z, "Cannot call then() if result was canceled.");
            this.o = true;
            this.n = new n2<>(this.f5773c);
            a2 = this.n.a(sVar);
            if (e()) {
                this.f5772b.a(this.n, h());
            } else {
                this.f = this.n;
            }
        }
        return a2;
    }

    @KeepForSdk
    public final void a(R r) {
        synchronized (this.f5771a) {
            if (this.l || this.k) {
                c(r);
                return;
            }
            e();
            boolean z = true;
            a0.b(!e(), "Results have already been set");
            if (this.j) {
                z = false;
            }
            a0.b(z, "Result has already been consumed");
            b((BasePendingResult<R>) r);
        }
    }

    public final void a(t2 t2Var) {
        this.g.set(t2Var);
    }

    @KeepForSdk
    protected final void a(com.google.android.gms.common.internal.q qVar) {
        synchronized (this.f5771a) {
            this.m = qVar;
        }
    }
}
