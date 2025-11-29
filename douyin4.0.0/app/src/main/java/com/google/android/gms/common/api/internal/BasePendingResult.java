package com.google.android.gms.common.api.internal;

import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import android.util.Log;
import android.util.Pair;
import androidx.annotation.NonNull;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.annotation.KeepName;
import com.google.android.gms.common.api.AbstractC2944i;
import com.google.android.gms.common.api.AbstractC3090k;
import com.google.android.gms.common.api.AbstractC3096m;
import com.google.android.gms.common.api.AbstractC3099p;
import com.google.android.gms.common.api.AbstractC3100q;
import com.google.android.gms.common.api.AbstractC3102s;
import com.google.android.gms.common.api.AbstractC3103t;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.AbstractC3245q;
import com.google.android.gms.common.internal.C3156aa;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.internal.base.HandlerC3414o;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

@KeepForSdk
@KeepName
/* loaded from: classes.dex */
public abstract class BasePendingResult<R extends AbstractC3099p> extends AbstractC3090k<R> {

    /* renamed from: a */
    static final ThreadLocal<Boolean> f20925a = new C3042dg();

    /* renamed from: b */
    private final Object f20926b;

    /* renamed from: c */
    private final HandlerC2948a<R> f20927c;

    /* renamed from: d */
    private final WeakReference<AbstractC2944i> f20928d;

    /* renamed from: e */
    private final CountDownLatch f20929e;

    /* renamed from: f */
    private final ArrayList<AbstractC3090k.AbstractC3091a> f20930f;

    /* renamed from: g */
    private AbstractC3100q<? super R> f20931g;

    /* renamed from: h */
    private final AtomicReference<AbstractC3025ct> f20932h;

    /* renamed from: i */
    private R f20933i;

    /* renamed from: j */
    private Status f20934j;

    /* renamed from: k */
    private volatile boolean f20935k;

    /* renamed from: l */
    private boolean f20936l;

    /* renamed from: m */
    private boolean f20937m;
    @KeepName
    private C2949b mResultGuardian;

    /* renamed from: n */
    private AbstractC3245q f20938n;

    /* renamed from: o */
    private volatile C3019cn<R> f20939o;

    /* renamed from: p */
    private boolean f20940p;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.gms.common.api.internal.BasePendingResult$b */
    /* loaded from: classes.dex */
    public final class C2949b {
        private C2949b() {
        }

        protected final void finalize() throws Throwable {
            BasePendingResult.m22351c(BasePendingResult.this.f20933i);
            super.finalize();
        }

        /* synthetic */ C2949b(BasePendingResult basePendingResult, C3042dg dgVar) {
            this();
        }
    }

    @Deprecated
    BasePendingResult() {
        this.f20926b = new Object();
        this.f20929e = new CountDownLatch(1);
        this.f20930f = new ArrayList<>();
        this.f20932h = new AtomicReference<>();
        this.f20940p = false;
        this.f20927c = new HandlerC2948a<>(Looper.getMainLooper());
        this.f20928d = new WeakReference<>(null);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @NonNull
    @KeepForSdk
    /* renamed from: b */
    public abstract R mo21609b(Status status);

    @Override // com.google.android.gms.common.api.AbstractC3090k
    /* renamed from: f */
    public final Integer mo21918f() {
        return null;
    }

    @VisibleForTesting
    /* renamed from: com.google.android.gms.common.api.internal.BasePendingResult$a */
    /* loaded from: classes.dex */
    public static class HandlerC2948a<R extends AbstractC3099p> extends HandlerC3414o {
        public HandlerC2948a() {
            this(Looper.getMainLooper());
        }

        public HandlerC2948a(Looper looper) {
            super(looper);
        }

        /* renamed from: a */
        public final void m22347a(AbstractC3100q<? super R> qVar, R r) {
            sendMessage(obtainMessage(1, new Pair(qVar, r)));
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            switch (message.what) {
                case 1:
                    Pair pair = (Pair) message.obj;
                    AbstractC3100q qVar = (AbstractC3100q) pair.first;
                    AbstractC3099p pVar = (AbstractC3099p) pair.second;
                    try {
                        qVar.mo21905b(pVar);
                        return;
                    } catch (RuntimeException e) {
                        BasePendingResult.m22351c(pVar);
                        throw e;
                    }
                case 2:
                    ((BasePendingResult) message.obj).m22352c(Status.f20842d);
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
    public BasePendingResult(AbstractC2944i iVar) {
        this.f20926b = new Object();
        this.f20929e = new CountDownLatch(1);
        this.f20930f = new ArrayList<>();
        this.f20932h = new AtomicReference<>();
        this.f20940p = false;
        this.f20927c = new HandlerC2948a<>(iVar != null ? iVar.mo22229c() : Looper.getMainLooper());
        this.f20928d = new WeakReference<>(iVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @KeepForSdk
    @Deprecated
    public BasePendingResult(Looper looper) {
        this.f20926b = new Object();
        this.f20929e = new CountDownLatch(1);
        this.f20930f = new ArrayList<>();
        this.f20932h = new AtomicReference<>();
        this.f20940p = false;
        this.f20927c = new HandlerC2948a<>(looper);
        this.f20928d = new WeakReference<>(null);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @VisibleForTesting
    @KeepForSdk
    public BasePendingResult(@NonNull HandlerC2948a<R> aVar) {
        this.f20926b = new Object();
        this.f20929e = new CountDownLatch(1);
        this.f20930f = new ArrayList<>();
        this.f20932h = new AtomicReference<>();
        this.f20940p = false;
        this.f20927c = (HandlerC2948a) C3156aa.m21634a(aVar, (Object) "CallbackHandler must not be null");
        this.f20928d = new WeakReference<>(null);
    }

    @KeepForSdk
    /* renamed from: g */
    public final boolean m22350g() {
        return this.f20929e.getCount() == 0;
    }

    @Override // com.google.android.gms.common.api.AbstractC3090k
    /* renamed from: d */
    public final R mo21920d() {
        C3156aa.m21624c("await must not be called on the UI thread");
        boolean z = true;
        C3156aa.m21630a(!this.f20935k, "Result has already been consumed");
        if (this.f20939o != null) {
            z = false;
        }
        C3156aa.m21630a(z, "Cannot await if then() has been called.");
        try {
            this.f20929e.await();
        } catch (InterruptedException unused) {
            m22352c(Status.f20840b);
        }
        C3156aa.m21630a(m22350g(), "Result is not ready.");
        return m22354b();
    }

    @Override // com.google.android.gms.common.api.AbstractC3090k
    /* renamed from: a */
    public final R mo21925a(long j, TimeUnit timeUnit) {
        if (j > 0) {
            C3156aa.m21624c("await must not be called on the UI thread when time is greater than zero.");
        }
        boolean z = true;
        C3156aa.m21630a(!this.f20935k, "Result has already been consumed.");
        if (this.f20939o != null) {
            z = false;
        }
        C3156aa.m21630a(z, "Cannot await if then() has been called.");
        try {
            if (!this.f20929e.await(j, timeUnit)) {
                m22352c(Status.f20842d);
            }
        } catch (InterruptedException unused) {
            m22352c(Status.f20840b);
        }
        C3156aa.m21630a(m22350g(), "Result is not ready.");
        return m22354b();
    }

    @Override // com.google.android.gms.common.api.AbstractC3090k
    @KeepForSdk
    /* renamed from: a */
    public final void mo21923a(AbstractC3100q<? super R> qVar) {
        synchronized (this.f20926b) {
            if (qVar == null) {
                this.f20931g = null;
                return;
            }
            boolean z = true;
            C3156aa.m21630a(!this.f20935k, "Result has already been consumed.");
            if (this.f20939o != null) {
                z = false;
            }
            C3156aa.m21630a(z, "Cannot set callbacks if then() has been called.");
            if (!mo21919e()) {
                if (m22350g()) {
                    this.f20927c.m22347a(qVar, m22354b());
                } else {
                    this.f20931g = qVar;
                }
            }
        }
    }

    @Override // com.google.android.gms.common.api.AbstractC3090k
    @KeepForSdk
    /* renamed from: a */
    public final void mo21922a(AbstractC3100q<? super R> qVar, long j, TimeUnit timeUnit) {
        synchronized (this.f20926b) {
            if (qVar == null) {
                this.f20931g = null;
                return;
            }
            boolean z = true;
            C3156aa.m21630a(!this.f20935k, "Result has already been consumed.");
            if (this.f20939o != null) {
                z = false;
            }
            C3156aa.m21630a(z, "Cannot set callbacks if then() has been called.");
            if (!mo21919e()) {
                if (m22350g()) {
                    this.f20927c.m22347a(qVar, m22354b());
                } else {
                    this.f20931g = qVar;
                    HandlerC2948a<R> aVar = this.f20927c;
                    aVar.sendMessageDelayed(aVar.obtainMessage(2, this), timeUnit.toMillis(j));
                }
            }
        }
    }

    @Override // com.google.android.gms.common.api.AbstractC3090k
    /* renamed from: a */
    public final void mo21924a(AbstractC3090k.AbstractC3091a aVar) {
        C3156aa.m21626b(aVar != null, "Callback cannot be null.");
        synchronized (this.f20926b) {
            if (m22350g()) {
                aVar.mo21617a(this.f20934j);
            } else {
                this.f20930f.add(aVar);
            }
        }
    }

    @Override // com.google.android.gms.common.api.AbstractC3090k
    @KeepForSdk
    /* renamed from: a */
    public void mo21926a() {
        synchronized (this.f20926b) {
            if (!this.f20936l && !this.f20935k) {
                if (this.f20938n != null) {
                    try {
                        this.f20938n.mo21419a();
                    } catch (RemoteException unused) {
                    }
                }
                m22351c(this.f20933i);
                this.f20936l = true;
                m22356a((BasePendingResult<R>) mo21609b(Status.f20843e));
            }
        }
    }

    /* renamed from: h */
    public final boolean m22349h() {
        boolean e;
        synchronized (this.f20926b) {
            if (this.f20928d.get() == null || !this.f20940p) {
                mo21926a();
            }
            e = mo21919e();
        }
        return e;
    }

    @Override // com.google.android.gms.common.api.AbstractC3090k
    /* renamed from: e */
    public boolean mo21919e() {
        boolean z;
        synchronized (this.f20926b) {
            z = this.f20936l;
        }
        return z;
    }

    @Override // com.google.android.gms.common.api.AbstractC3090k
    /* renamed from: a */
    public <S extends AbstractC3099p> AbstractC3103t<S> mo21921a(AbstractC3102s<? super R, ? extends S> sVar) {
        AbstractC3103t<S> a;
        C3156aa.m21630a(!this.f20935k, "Result has already been consumed.");
        synchronized (this.f20926b) {
            boolean z = false;
            C3156aa.m21630a(this.f20939o == null, "Cannot call then() twice.");
            C3156aa.m21630a(this.f20931g == null, "Cannot call then() if callbacks are set.");
            if (!this.f20936l) {
                z = true;
            }
            C3156aa.m21630a(z, "Cannot call then() if result was canceled.");
            this.f20940p = true;
            this.f20939o = new C3019cn<>(this.f20928d);
            a = this.f20939o.mo21900a(sVar);
            if (m22350g()) {
                this.f20927c.m22347a(this.f20939o, m22354b());
            } else {
                this.f20931g = this.f20939o;
            }
        }
        return a;
    }

    @KeepForSdk
    /* renamed from: b */
    public final void m22353b(R r) {
        synchronized (this.f20926b) {
            if (this.f20937m || this.f20936l) {
                m22351c(r);
                return;
            }
            m22350g();
            boolean z = true;
            C3156aa.m21630a(!m22350g(), "Results have already been set");
            if (this.f20935k) {
                z = false;
            }
            C3156aa.m21630a(z, "Result has already been consumed");
            m22356a((BasePendingResult<R>) r);
        }
    }

    /* renamed from: c */
    public final void m22352c(Status status) {
        synchronized (this.f20926b) {
            if (!m22350g()) {
                m22353b((BasePendingResult<R>) mo21609b(status));
                this.f20937m = true;
            }
        }
    }

    /* renamed from: a */
    public final void m22357a(AbstractC3025ct ctVar) {
        this.f20932h.set(ctVar);
    }

    @KeepForSdk
    /* renamed from: a */
    protected final void m22355a(AbstractC3245q qVar) {
        synchronized (this.f20926b) {
            this.f20938n = qVar;
        }
    }

    /* renamed from: i */
    public final void m22348i() {
        this.f20940p = this.f20940p || f20925a.get().booleanValue();
    }

    /* renamed from: b */
    private final R m22354b() {
        R r;
        synchronized (this.f20926b) {
            C3156aa.m21630a(!this.f20935k, "Result has already been consumed.");
            C3156aa.m21630a(m22350g(), "Result is not ready.");
            r = this.f20933i;
            this.f20933i = null;
            this.f20931g = null;
            this.f20935k = true;
        }
        AbstractC3025ct andSet = this.f20932h.getAndSet(null);
        if (andSet != null) {
            andSet.mo22193a(this);
        }
        return r;
    }

    /* renamed from: a */
    private final void m22356a(R r) {
        this.f20933i = r;
        this.f20938n = null;
        this.f20929e.countDown();
        this.f20934j = this.f20933i.mo18209a();
        if (this.f20936l) {
            this.f20931g = null;
        } else if (this.f20931g != null) {
            this.f20927c.removeMessages(2);
            this.f20927c.m22347a(this.f20931g, m22354b());
        } else if (this.f20933i instanceof AbstractC3096m) {
            this.mResultGuardian = new C2949b(this, null);
        }
        ArrayList<AbstractC3090k.AbstractC3091a> arrayList = this.f20930f;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            AbstractC3090k.AbstractC3091a aVar = arrayList.get(i);
            i++;
            aVar.mo21617a(this.f20934j);
        }
        this.f20930f.clear();
    }

    /* renamed from: c */
    public static void m22351c(AbstractC3099p pVar) {
        if (pVar instanceof AbstractC3096m) {
            try {
                ((AbstractC3096m) pVar).mo21829f();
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
