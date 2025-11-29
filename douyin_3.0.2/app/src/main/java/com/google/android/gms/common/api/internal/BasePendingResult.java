package com.google.android.gms.common.api.internal;

import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import android.util.Log;
import android.util.Pair;
import androidx.annotation.NonNull;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.annotation.KeepName;
import com.google.android.gms.common.api.AbstractC2581i;
import com.google.android.gms.common.api.AbstractC2727k;
import com.google.android.gms.common.api.AbstractC2733m;
import com.google.android.gms.common.api.AbstractC2736p;
import com.google.android.gms.common.api.AbstractC2737q;
import com.google.android.gms.common.api.AbstractC2739s;
import com.google.android.gms.common.api.AbstractC2740t;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.AbstractC2882q;
import com.google.android.gms.common.internal.C2793aa;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.internal.base.HandlerC3051o;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

@KeepForSdk
@KeepName
/* loaded from: classes.dex */
public abstract class BasePendingResult<R extends AbstractC2736p> extends AbstractC2727k<R> {

    /* renamed from: a */
    static final ThreadLocal<Boolean> f18899a = new C2679dg();

    /* renamed from: b */
    private final Object f18900b;

    /* renamed from: c */
    private final HandlerC2585a<R> f18901c;

    /* renamed from: d */
    private final WeakReference<AbstractC2581i> f18902d;

    /* renamed from: e */
    private final CountDownLatch f18903e;

    /* renamed from: f */
    private final ArrayList<AbstractC2727k.AbstractC2728a> f18904f;

    /* renamed from: g */
    private AbstractC2737q<? super R> f18905g;

    /* renamed from: h */
    private final AtomicReference<AbstractC2662ct> f18906h;

    /* renamed from: i */
    private R f18907i;

    /* renamed from: j */
    private Status f18908j;

    /* renamed from: k */
    private volatile boolean f18909k;

    /* renamed from: l */
    private boolean f18910l;

    /* renamed from: m */
    private boolean f18911m;
    @KeepName
    private C2586b mResultGuardian;

    /* renamed from: n */
    private AbstractC2882q f18912n;

    /* renamed from: o */
    private volatile C2656cn<R> f18913o;

    /* renamed from: p */
    private boolean f18914p;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.gms.common.api.internal.BasePendingResult$b */
    /* loaded from: classes.dex */
    public final class C2586b {
        private C2586b() {
        }

        protected final void finalize() throws Throwable {
            BasePendingResult.m19766c(BasePendingResult.this.f18907i);
            super.finalize();
        }

        /* synthetic */ C2586b(BasePendingResult basePendingResult, C2679dg dgVar) {
            this();
        }
    }

    @Deprecated
    BasePendingResult() {
        this.f18900b = new Object();
        this.f18903e = new CountDownLatch(1);
        this.f18904f = new ArrayList<>();
        this.f18906h = new AtomicReference<>();
        this.f18914p = false;
        this.f18901c = new HandlerC2585a<>(Looper.getMainLooper());
        this.f18902d = new WeakReference<>(null);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @NonNull
    @KeepForSdk
    /* renamed from: b */
    public abstract R mo19024b(Status status);

    @Override // com.google.android.gms.common.api.AbstractC2727k
    /* renamed from: f */
    public final Integer mo19333f() {
        return null;
    }

    @VisibleForTesting
    /* renamed from: com.google.android.gms.common.api.internal.BasePendingResult$a */
    /* loaded from: classes.dex */
    public static class HandlerC2585a<R extends AbstractC2736p> extends HandlerC3051o {
        public HandlerC2585a() {
            this(Looper.getMainLooper());
        }

        public HandlerC2585a(Looper looper) {
            super(looper);
        }

        /* renamed from: a */
        public final void m19762a(AbstractC2737q<? super R> qVar, R r) {
            sendMessage(obtainMessage(1, new Pair(qVar, r)));
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            switch (message.what) {
                case 1:
                    Pair pair = (Pair) message.obj;
                    AbstractC2737q qVar = (AbstractC2737q) pair.first;
                    AbstractC2736p pVar = (AbstractC2736p) pair.second;
                    try {
                        qVar.mo19320b(pVar);
                        return;
                    } catch (RuntimeException e) {
                        BasePendingResult.m19766c(pVar);
                        throw e;
                    }
                case 2:
                    ((BasePendingResult) message.obj).m19767c(Status.f18816d);
                    return;
                default:
                    int i = message.what;
                    StringBuilder sb = new StringBuilder(45);
                    sb.append("Don't know how to handle message: ");
                    sb.append(i);
                    Log.wtf("BasePendingResult", sb.toString(), new Exception());
                    return;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @KeepForSdk
    public BasePendingResult(AbstractC2581i iVar) {
        this.f18900b = new Object();
        this.f18903e = new CountDownLatch(1);
        this.f18904f = new ArrayList<>();
        this.f18906h = new AtomicReference<>();
        this.f18914p = false;
        this.f18901c = new HandlerC2585a<>(iVar != null ? iVar.mo19644c() : Looper.getMainLooper());
        this.f18902d = new WeakReference<>(iVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @KeepForSdk
    @Deprecated
    public BasePendingResult(Looper looper) {
        this.f18900b = new Object();
        this.f18903e = new CountDownLatch(1);
        this.f18904f = new ArrayList<>();
        this.f18906h = new AtomicReference<>();
        this.f18914p = false;
        this.f18901c = new HandlerC2585a<>(looper);
        this.f18902d = new WeakReference<>(null);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @VisibleForTesting
    @KeepForSdk
    public BasePendingResult(@NonNull HandlerC2585a<R> aVar) {
        this.f18900b = new Object();
        this.f18903e = new CountDownLatch(1);
        this.f18904f = new ArrayList<>();
        this.f18906h = new AtomicReference<>();
        this.f18914p = false;
        this.f18901c = (HandlerC2585a) C2793aa.m19049a(aVar, (Object) "CallbackHandler must not be null");
        this.f18902d = new WeakReference<>(null);
    }

    @KeepForSdk
    /* renamed from: g */
    public final boolean m19765g() {
        return this.f18903e.getCount() == 0;
    }

    @Override // com.google.android.gms.common.api.AbstractC2727k
    /* renamed from: d */
    public final R mo19335d() {
        C2793aa.m19039c("await must not be called on the UI thread");
        boolean z = true;
        C2793aa.m19045a(!this.f18909k, "Result has already been consumed");
        if (this.f18913o != null) {
            z = false;
        }
        C2793aa.m19045a(z, "Cannot await if then() has been called.");
        try {
            this.f18903e.await();
        } catch (InterruptedException unused) {
            m19767c(Status.f18814b);
        }
        C2793aa.m19045a(m19765g(), "Result is not ready.");
        return m19769b();
    }

    @Override // com.google.android.gms.common.api.AbstractC2727k
    /* renamed from: a */
    public final R mo19340a(long j, TimeUnit timeUnit) {
        if (j > 0) {
            C2793aa.m19039c("await must not be called on the UI thread when time is greater than zero.");
        }
        boolean z = true;
        C2793aa.m19045a(!this.f18909k, "Result has already been consumed.");
        if (this.f18913o != null) {
            z = false;
        }
        C2793aa.m19045a(z, "Cannot await if then() has been called.");
        try {
            if (!this.f18903e.await(j, timeUnit)) {
                m19767c(Status.f18816d);
            }
        } catch (InterruptedException unused) {
            m19767c(Status.f18814b);
        }
        C2793aa.m19045a(m19765g(), "Result is not ready.");
        return m19769b();
    }

    @Override // com.google.android.gms.common.api.AbstractC2727k
    @KeepForSdk
    /* renamed from: a */
    public final void mo19338a(AbstractC2737q<? super R> qVar) {
        synchronized (this.f18900b) {
            if (qVar == null) {
                this.f18905g = null;
                return;
            }
            boolean z = true;
            C2793aa.m19045a(!this.f18909k, "Result has already been consumed.");
            if (this.f18913o != null) {
                z = false;
            }
            C2793aa.m19045a(z, "Cannot set callbacks if then() has been called.");
            if (!mo19334e()) {
                if (m19765g()) {
                    this.f18901c.m19762a(qVar, m19769b());
                } else {
                    this.f18905g = qVar;
                }
            }
        }
    }

    @Override // com.google.android.gms.common.api.AbstractC2727k
    @KeepForSdk
    /* renamed from: a */
    public final void mo19337a(AbstractC2737q<? super R> qVar, long j, TimeUnit timeUnit) {
        synchronized (this.f18900b) {
            if (qVar == null) {
                this.f18905g = null;
                return;
            }
            boolean z = true;
            C2793aa.m19045a(!this.f18909k, "Result has already been consumed.");
            if (this.f18913o != null) {
                z = false;
            }
            C2793aa.m19045a(z, "Cannot set callbacks if then() has been called.");
            if (!mo19334e()) {
                if (m19765g()) {
                    this.f18901c.m19762a(qVar, m19769b());
                } else {
                    this.f18905g = qVar;
                    HandlerC2585a<R> aVar = this.f18901c;
                    aVar.sendMessageDelayed(aVar.obtainMessage(2, this), timeUnit.toMillis(j));
                }
            }
        }
    }

    @Override // com.google.android.gms.common.api.AbstractC2727k
    /* renamed from: a */
    public final void mo19339a(AbstractC2727k.AbstractC2728a aVar) {
        C2793aa.m19041b(aVar != null, "Callback cannot be null.");
        synchronized (this.f18900b) {
            if (m19765g()) {
                aVar.mo19032a(this.f18908j);
            } else {
                this.f18904f.add(aVar);
            }
        }
    }

    @Override // com.google.android.gms.common.api.AbstractC2727k
    @KeepForSdk
    /* renamed from: a */
    public void mo19341a() {
        synchronized (this.f18900b) {
            if (!this.f18910l && !this.f18909k) {
                if (this.f18912n != null) {
                    try {
                        this.f18912n.mo18834a();
                    } catch (RemoteException unused) {
                    }
                }
                m19766c(this.f18907i);
                this.f18910l = true;
                m19771a((BasePendingResult<R>) mo19024b(Status.f18817e));
            }
        }
    }

    /* renamed from: h */
    public final boolean m19764h() {
        boolean e;
        synchronized (this.f18900b) {
            if (this.f18902d.get() == null || !this.f18914p) {
                mo19341a();
            }
            e = mo19334e();
        }
        return e;
    }

    @Override // com.google.android.gms.common.api.AbstractC2727k
    /* renamed from: e */
    public boolean mo19334e() {
        boolean z;
        synchronized (this.f18900b) {
            z = this.f18910l;
        }
        return z;
    }

    @Override // com.google.android.gms.common.api.AbstractC2727k
    /* renamed from: a */
    public <S extends AbstractC2736p> AbstractC2740t<S> mo19336a(AbstractC2739s<? super R, ? extends S> sVar) {
        AbstractC2740t<S> a;
        C2793aa.m19045a(!this.f18909k, "Result has already been consumed.");
        synchronized (this.f18900b) {
            boolean z = false;
            C2793aa.m19045a(this.f18913o == null, "Cannot call then() twice.");
            C2793aa.m19045a(this.f18905g == null, "Cannot call then() if callbacks are set.");
            if (!this.f18910l) {
                z = true;
            }
            C2793aa.m19045a(z, "Cannot call then() if result was canceled.");
            this.f18914p = true;
            this.f18913o = new C2656cn<>(this.f18902d);
            a = this.f18913o.mo19315a(sVar);
            if (m19765g()) {
                this.f18901c.m19762a(this.f18913o, m19769b());
            } else {
                this.f18905g = this.f18913o;
            }
        }
        return a;
    }

    @KeepForSdk
    /* renamed from: b */
    public final void m19768b(R r) {
        synchronized (this.f18900b) {
            if (this.f18911m || this.f18910l) {
                m19766c(r);
                return;
            }
            m19765g();
            boolean z = true;
            C2793aa.m19045a(!m19765g(), "Results have already been set");
            if (this.f18909k) {
                z = false;
            }
            C2793aa.m19045a(z, "Result has already been consumed");
            m19771a((BasePendingResult<R>) r);
        }
    }

    /* renamed from: c */
    public final void m19767c(Status status) {
        synchronized (this.f18900b) {
            if (!m19765g()) {
                m19768b((BasePendingResult<R>) mo19024b(status));
                this.f18911m = true;
            }
        }
    }

    /* renamed from: a */
    public final void m19772a(AbstractC2662ct ctVar) {
        this.f18906h.set(ctVar);
    }

    @KeepForSdk
    /* renamed from: a */
    protected final void m19770a(AbstractC2882q qVar) {
        synchronized (this.f18900b) {
            this.f18912n = qVar;
        }
    }

    /* renamed from: i */
    public final void m19763i() {
        this.f18914p = this.f18914p || f18899a.get().booleanValue();
    }

    /* renamed from: b */
    private final R m19769b() {
        R r;
        synchronized (this.f18900b) {
            C2793aa.m19045a(!this.f18909k, "Result has already been consumed.");
            C2793aa.m19045a(m19765g(), "Result is not ready.");
            r = this.f18907i;
            this.f18907i = null;
            this.f18905g = null;
            this.f18909k = true;
        }
        AbstractC2662ct andSet = this.f18906h.getAndSet(null);
        if (andSet != null) {
            andSet.mo19608a(this);
        }
        return r;
    }

    /* renamed from: a */
    private final void m19771a(R r) {
        this.f18907i = r;
        this.f18912n = null;
        this.f18903e.countDown();
        this.f18908j = this.f18907i.mo15624a();
        if (this.f18910l) {
            this.f18905g = null;
        } else if (this.f18905g != null) {
            this.f18901c.removeMessages(2);
            this.f18901c.m19762a(this.f18905g, m19769b());
        } else if (this.f18907i instanceof AbstractC2733m) {
            this.mResultGuardian = new C2586b(this, null);
        }
        ArrayList<AbstractC2727k.AbstractC2728a> arrayList = this.f18904f;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            AbstractC2727k.AbstractC2728a aVar = arrayList.get(i);
            i++;
            aVar.mo19032a(this.f18908j);
        }
        this.f18904f.clear();
    }

    /* renamed from: c */
    public static void m19766c(AbstractC2736p pVar) {
        if (pVar instanceof AbstractC2733m) {
            try {
                ((AbstractC2733m) pVar).mo19244f();
            } catch (RuntimeException e) {
                String valueOf = String.valueOf(pVar);
                StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 18);
                sb.append("Unable to release ");
                sb.append(valueOf);
                Log.w("BasePendingResult", sb.toString(), e);
            }
        }
    }
}
