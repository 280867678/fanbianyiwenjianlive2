package com.google.android.gms.common.api.internal;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.fragment.app.FragmentActivity;
import androidx.work.WorkRequest;
import com.google.android.exoplayer2.DefaultRenderersFactory;
import com.google.android.gms.common.C2752d;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.AbstractC2581i;
import com.google.android.gms.common.api.AbstractC2727k;
import com.google.android.gms.common.api.AbstractC2736p;
import com.google.android.gms.common.api.C2554a;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.C2669d;
import com.google.android.gms.common.internal.C2793aa;
import com.google.android.gms.common.internal.C2865f;
import com.google.android.gms.common.internal.C2873l;
import com.google.android.gms.common.internal.p192b.C2823a;
import com.google.android.gms.common.util.C2955e;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.signin.AbstractC3788e;
import com.google.android.gms.signin.C3783a;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.Lock;
import javax.annotation.concurrent.GuardedBy;

/* renamed from: com.google.android.gms.common.api.internal.aw */
/* loaded from: classes.dex */
public final class C2610aw extends AbstractC2581i implements AbstractC2634bt {

    /* renamed from: A */
    private Integer f18972A;

    /* renamed from: B */
    private final C2873l.AbstractC2874a f18973B;

    /* renamed from: e */
    final Map<C2554a.C2557c<?>, C2554a.AbstractC2566f> f18975e;

    /* renamed from: f */
    Set<Scope> f18976f;

    /* renamed from: g */
    Set<C2656cn> f18977g;

    /* renamed from: h */
    final C2659cq f18978h;

    /* renamed from: i */
    private final Lock f18979i;

    /* renamed from: j */
    private boolean f18980j;

    /* renamed from: k */
    private final C2873l f18981k;

    /* renamed from: m */
    private final int f18983m;

    /* renamed from: n */
    private final Context f18984n;

    /* renamed from: o */
    private final Looper f18985o;

    /* renamed from: p */
    private volatile boolean f18986p;

    /* renamed from: q */
    private long f18987q;

    /* renamed from: r */
    private long f18988r;

    /* renamed from: s */
    private final HandlerC2617bc f18989s;

    /* renamed from: t */
    private final C2752d f18990t;
    @VisibleForTesting

    /* renamed from: u */
    private zabq f18991u;

    /* renamed from: v */
    private final C2865f f18992v;

    /* renamed from: w */
    private final Map<C2554a<?>, Boolean> f18993w;

    /* renamed from: x */
    private final C2554a.AbstractC2555a<? extends AbstractC3788e, C3783a> f18994x;

    /* renamed from: y */
    private final C2709m f18995y;

    /* renamed from: z */
    private final ArrayList<C2680dh> f18996z;

    /* renamed from: l */
    private AbstractC2633bs f18982l = null;
    @VisibleForTesting

    /* renamed from: d */
    final Queue<C2669d.AbstractC2670a<?, ?>> f18974d = new LinkedList();

    public C2610aw(Context context, Lock lock, Looper looper, C2865f fVar, C2752d dVar, C2554a.AbstractC2555a<? extends AbstractC3788e, C3783a> aVar, Map<C2554a<?>, Boolean> map, List<AbstractC2581i.AbstractC2583b> list, List<AbstractC2581i.AbstractC2584c> list2, Map<C2554a.C2557c<?>, C2554a.AbstractC2566f> map2, int i, int i2, ArrayList<C2680dh> arrayList, boolean z) {
        Map<C2554a<?>, Boolean> map3;
        this.f18987q = C2955e.m18467a() ? WorkRequest.f8541e : 120000L;
        this.f18988r = DefaultRenderersFactory.f13167a;
        this.f18976f = new HashSet();
        this.f18995y = new C2709m();
        this.f18972A = null;
        this.f18977g = null;
        this.f18973B = new C2611ax(this);
        this.f18984n = context;
        this.f18979i = lock;
        this.f18980j = false;
        this.f18981k = new C2873l(looper, this.f18973B);
        this.f18985o = looper;
        this.f18989s = new HandlerC2617bc(this, looper);
        this.f18990t = dVar;
        this.f18983m = i;
        if (this.f18983m >= 0) {
            this.f18972A = Integer.valueOf(i2);
            map3 = map;
        } else {
            map3 = map;
        }
        this.f18993w = map3;
        this.f18975e = map2;
        this.f18996z = arrayList;
        this.f18978h = new C2659cq(this.f18975e);
        for (AbstractC2581i.AbstractC2583b bVar : list) {
            this.f18981k.m18881a(bVar);
        }
        for (AbstractC2581i.AbstractC2584c cVar : list2) {
            this.f18981k.m18880a(cVar);
        }
        this.f18992v = fVar;
        this.f18994x = aVar;
    }

    /* renamed from: c */
    private static String m19688c(int i) {
        switch (i) {
            case 1:
                return "SIGN_IN_MODE_REQUIRED";
            case 2:
                return "SIGN_IN_MODE_OPTIONAL";
            case 3:
                return "SIGN_IN_MODE_NONE";
            default:
                return "UNKNOWN";
        }
    }

    @Override // com.google.android.gms.common.api.AbstractC2581i
    /* renamed from: a */
    public final <A extends C2554a.AbstractC2556b, R extends AbstractC2736p, T extends C2669d.AbstractC2670a<R, A>> T mo19648a(@NonNull T t) {
        C2793aa.m19041b(t.m19594b() != null, "This task can not be enqueued (it's probably a Batch or malformed)");
        boolean containsKey = this.f18975e.containsKey(t.m19594b());
        String d = t.m19593c() != null ? t.m19593c().m19856d() : "the API";
        StringBuilder sb = new StringBuilder(String.valueOf(d).length() + 65);
        sb.append("GoogleApiClient is not configured to use ");
        sb.append(d);
        sb.append(" required for this call.");
        C2793aa.m19041b(containsKey, sb.toString());
        this.f18979i.lock();
        try {
            if (this.f18982l != null) {
                return (T) this.f18982l.mo19537a((AbstractC2633bs) t);
            }
            this.f18974d.add(t);
            return t;
        } finally {
            this.f18979i.unlock();
        }
    }

    @Override // com.google.android.gms.common.api.AbstractC2581i
    /* renamed from: b */
    public final <A extends C2554a.AbstractC2556b, T extends C2669d.AbstractC2670a<? extends AbstractC2736p, A>> T mo19645b(@NonNull T t) {
        C2793aa.m19041b(t.m19594b() != null, "This task can not be executed (it's probably a Batch or malformed)");
        boolean containsKey = this.f18975e.containsKey(t.m19594b());
        String d = t.m19593c() != null ? t.m19593c().m19856d() : "the API";
        StringBuilder sb = new StringBuilder(String.valueOf(d).length() + 65);
        sb.append("GoogleApiClient is not configured to use ");
        sb.append(d);
        sb.append(" required for this call.");
        C2793aa.m19041b(containsKey, sb.toString());
        this.f18979i.lock();
        try {
            if (this.f18982l == null) {
                throw new IllegalStateException("GoogleApiClient is not connected yet.");
            } else if (!this.f18986p) {
                return (T) this.f18982l.mo19527b(t);
            } else {
                this.f18974d.add(t);
                while (!this.f18974d.isEmpty()) {
                    C2669d.AbstractC2670a<?, ?> remove = this.f18974d.remove();
                    this.f18978h.m19611a(remove);
                    remove.mo19592a(Status.f18815c);
                }
                return t;
            }
        } finally {
            this.f18979i.unlock();
        }
    }

    @Override // com.google.android.gms.common.api.AbstractC2581i
    /* renamed from: a */
    public final <L> C2705l<L> mo19695a(@NonNull L l) {
        this.f18979i.lock();
        try {
            return this.f18995y.m19396a(l, this.f18985o, "NO_TYPE");
        } finally {
            this.f18979i.unlock();
        }
    }

    @Override // com.google.android.gms.common.api.AbstractC2581i
    @NonNull
    /* renamed from: a */
    public final <C extends C2554a.AbstractC2566f> C mo19704a(@NonNull C2554a.C2557c<C> cVar) {
        C c = (C) this.f18975e.get(cVar);
        C2793aa.m19049a(c, "Appropriate Api was not requested.");
        return c;
    }

    @Override // com.google.android.gms.common.api.AbstractC2581i
    /* renamed from: a */
    public final boolean mo19703a(@NonNull C2554a<?> aVar) {
        return this.f18975e.containsKey(aVar.m19857c());
    }

    @Override // com.google.android.gms.common.api.AbstractC2581i
    /* renamed from: b */
    public final boolean mo19693b(@NonNull C2554a<?> aVar) {
        C2554a.AbstractC2566f fVar;
        return mo19677j() && (fVar = this.f18975e.get(aVar.m19857c())) != null && fVar.m19847b();
    }

    @Override // com.google.android.gms.common.api.AbstractC2581i
    @NonNull
    /* renamed from: c */
    public final ConnectionResult mo19687c(@NonNull C2554a<?> aVar) {
        this.f18979i.lock();
        try {
            if (!mo19677j() && !this.f18986p) {
                throw new IllegalStateException("Cannot invoke getConnectionResult unless GoogleApiClient is connected");
            }
            if (this.f18975e.containsKey(aVar.m19857c())) {
                ConnectionResult a = this.f18982l.mo19538a(aVar);
                if (a != null) {
                    return a;
                }
                if (this.f18986p) {
                    return ConnectionResult.f18781w;
                }
                Log.w("GoogleApiClientImpl", m19673o());
                Log.wtf("GoogleApiClientImpl", String.valueOf(aVar.m19856d()).concat(" requested in getConnectionResult is not connected but is not present in the failed  connections map"), new Exception());
                return new ConnectionResult(8, null);
            }
            throw new IllegalArgumentException(String.valueOf(aVar.m19856d()).concat(" was never registered with GoogleApiClient"));
        } finally {
            this.f18979i.unlock();
        }
    }

    @Override // com.google.android.gms.common.api.AbstractC2581i
    /* renamed from: e */
    public final void mo19682e() {
        this.f18979i.lock();
        try {
            boolean z = false;
            if (this.f18983m >= 0) {
                if (this.f18972A != null) {
                    z = true;
                }
                C2793aa.m19045a(z, "Sign-in mode should have been set explicitly by auto-manage.");
            } else if (this.f18972A == null) {
                this.f18972A = Integer.valueOf(m19696a((Iterable<C2554a.AbstractC2566f>) this.f18975e.values(), false));
            } else if (this.f18972A.intValue() == 2) {
                throw new IllegalStateException("Cannot call connect() when SignInMode is set to SIGN_IN_MODE_OPTIONAL. Call connect(SIGN_IN_MODE_OPTIONAL) instead.");
            }
            mo19707a(this.f18972A.intValue());
        } finally {
            this.f18979i.unlock();
        }
    }

    @Override // com.google.android.gms.common.api.AbstractC2581i
    /* renamed from: a */
    public final void mo19707a(int i) {
        this.f18979i.lock();
        boolean z = true;
        if (!(i == 3 || i == 1 || i == 2)) {
            z = false;
        }
        try {
            StringBuilder sb = new StringBuilder(33);
            sb.append("Illegal sign-in mode: ");
            sb.append(i);
            C2793aa.m19041b(z, sb.toString());
            m19694b(i);
            m19672p();
        } finally {
            this.f18979i.unlock();
        }
    }

    @Override // com.google.android.gms.common.api.AbstractC2581i
    /* renamed from: f */
    public final ConnectionResult mo19681f() {
        boolean z = true;
        C2793aa.m19045a(Looper.myLooper() != Looper.getMainLooper(), "blockingConnect must not be called on the UI thread");
        this.f18979i.lock();
        try {
            if (this.f18983m >= 0) {
                if (this.f18972A == null) {
                    z = false;
                }
                C2793aa.m19045a(z, "Sign-in mode should have been set explicitly by auto-manage.");
            } else if (this.f18972A == null) {
                this.f18972A = Integer.valueOf(m19696a((Iterable<C2554a.AbstractC2566f>) this.f18975e.values(), false));
            } else if (this.f18972A.intValue() == 2) {
                throw new IllegalStateException("Cannot call blockingConnect() when sign-in mode is set to SIGN_IN_MODE_OPTIONAL. Call connect(SIGN_IN_MODE_OPTIONAL) instead.");
            }
            m19694b(this.f18972A.intValue());
            this.f18981k.m18879b();
            return this.f18982l.mo19528b();
        } finally {
            this.f18979i.unlock();
        }
    }

    @Override // com.google.android.gms.common.api.AbstractC2581i
    /* renamed from: a */
    public final ConnectionResult mo19706a(long j, @NonNull TimeUnit timeUnit) {
        C2793aa.m19045a(Looper.myLooper() != Looper.getMainLooper(), "blockingConnect must not be called on the UI thread");
        C2793aa.m19049a(timeUnit, "TimeUnit must not be null");
        this.f18979i.lock();
        try {
            if (this.f18972A == null) {
                this.f18972A = Integer.valueOf(m19696a((Iterable<C2554a.AbstractC2566f>) this.f18975e.values(), false));
            } else if (this.f18972A.intValue() == 2) {
                throw new IllegalStateException("Cannot call blockingConnect() when sign-in mode is set to SIGN_IN_MODE_OPTIONAL. Call connect(SIGN_IN_MODE_OPTIONAL) instead.");
            }
            m19694b(this.f18972A.intValue());
            this.f18981k.m18879b();
            return this.f18982l.mo19540a(j, timeUnit);
        } finally {
            this.f18979i.unlock();
        }
    }

    @Override // com.google.android.gms.common.api.AbstractC2581i
    /* renamed from: g */
    public final void mo19680g() {
        this.f18979i.lock();
        try {
            this.f18978h.m19612a();
            if (this.f18982l != null) {
                this.f18982l.mo19524c();
            }
            this.f18995y.m19397a();
            for (C2669d.AbstractC2670a<?, ?> aVar : this.f18974d) {
                aVar.m19772a((AbstractC2662ct) null);
                aVar.mo19341a();
            }
            this.f18974d.clear();
            if (this.f18982l != null) {
                m19675m();
                this.f18981k.m18885a();
            }
        } finally {
            this.f18979i.unlock();
        }
    }

    @Override // com.google.android.gms.common.api.AbstractC2581i
    /* renamed from: h */
    public final void mo19679h() {
        mo19680g();
        mo19682e();
    }

    @Override // com.google.android.gms.common.api.AbstractC2581i
    /* renamed from: i */
    public final AbstractC2727k<Status> mo19678i() {
        C2793aa.m19045a(mo19677j(), "GoogleApiClient is not connected yet.");
        C2793aa.m19045a(this.f18972A.intValue() != 2, "Cannot use clearDefaultAccountAndReconnect with GOOGLE_SIGN_IN_API");
        C2719v vVar = new C2719v(this);
        if (this.f18975e.containsKey(C2823a.f19463a)) {
            m19700a(this, vVar, false);
        } else {
            AtomicReference atomicReference = new AtomicReference();
            AbstractC2581i c = new AbstractC2581i.C2582a(this.f18984n).m19784a(C2823a.f19464b).m19779a(new C2612ay(this, atomicReference, vVar)).m19778a(new C2613az(this, vVar)).m19789a(this.f18989s).m19774c();
            atomicReference.set(c);
            c.mo19682e();
        }
        return vVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public final void m19700a(AbstractC2581i iVar, C2719v vVar, boolean z) {
        C2823a.f19465c.mo19026a(iVar).mo19338a(new C2616bb(this, vVar, z, iVar));
    }

    @Override // com.google.android.gms.common.api.AbstractC2581i
    /* renamed from: a */
    public final void mo19705a(@NonNull FragmentActivity fragmentActivity) {
        C2703j jVar = new C2703j((Activity) fragmentActivity);
        if (this.f18983m >= 0) {
            C2672da.m19586b(jVar).m19590a(this.f18983m);
            return;
        }
        throw new IllegalStateException("Called stopAutoManage but automatic lifecycle management is not enabled.");
    }

    @Override // com.google.android.gms.common.api.AbstractC2581i
    /* renamed from: j */
    public final boolean mo19677j() {
        AbstractC2633bs bsVar = this.f18982l;
        return bsVar != null && bsVar.mo19517f();
    }

    @Override // com.google.android.gms.common.api.AbstractC2581i
    /* renamed from: k */
    public final boolean mo19676k() {
        AbstractC2633bs bsVar = this.f18982l;
        return bsVar != null && bsVar.mo19515g();
    }

    /* renamed from: b */
    private final void m19694b(int i) {
        Integer num = this.f18972A;
        if (num == null) {
            this.f18972A = Integer.valueOf(i);
        } else if (num.intValue() != i) {
            String c = m19688c(i);
            String c2 = m19688c(this.f18972A.intValue());
            StringBuilder sb = new StringBuilder(String.valueOf(c).length() + 51 + String.valueOf(c2).length());
            sb.append("Cannot use sign-in mode: ");
            sb.append(c);
            sb.append(". Mode was already set to ");
            sb.append(c2);
            throw new IllegalStateException(sb.toString());
        }
        if (this.f18982l == null) {
            boolean z = false;
            boolean z2 = false;
            for (C2554a.AbstractC2566f fVar : this.f18975e.values()) {
                if (fVar.mo15638d()) {
                    z = true;
                }
                if (fVar.m19843g()) {
                    z2 = true;
                }
            }
            switch (this.f18972A.intValue()) {
                case 1:
                    if (!z) {
                        throw new IllegalStateException("SIGN_IN_MODE_REQUIRED cannot be used on a GoogleApiClient that does not contain any authenticated APIs. Use connect() instead.");
                    } else if (z2) {
                        throw new IllegalStateException("Cannot use SIGN_IN_MODE_REQUIRED with GOOGLE_SIGN_IN_API. Use connect(SIGN_IN_MODE_OPTIONAL) instead.");
                    }
                    break;
                case 2:
                    if (z) {
                        if (this.f18980j) {
                            this.f18982l = new C2687do(this.f18984n, this.f18979i, this.f18985o, this.f18990t, this.f18975e, this.f18992v, this.f18993w, this.f18994x, this.f18996z, this, true);
                            return;
                        } else {
                            this.f18982l = C2682dj.m19567a(this.f18984n, this, this.f18979i, this.f18985o, this.f18990t, this.f18975e, this.f18992v, this.f18993w, this.f18994x, this.f18996z);
                            return;
                        }
                    }
                    break;
            }
            if (!this.f18980j || z2) {
                this.f18982l = new C2620bf(this.f18984n, this, this.f18979i, this.f18985o, this.f18990t, this.f18975e, this.f18992v, this.f18993w, this.f18994x, this.f18996z, this);
            } else {
                this.f18982l = new C2687do(this.f18984n, this.f18979i, this.f18985o, this.f18990t, this.f18975e, this.f18992v, this.f18993w, this.f18994x, this.f18996z, this, false);
            }
        }
    }

    @GuardedBy("mLock")
    /* renamed from: p */
    private final void m19672p() {
        this.f18981k.m18879b();
        this.f18982l.mo19541a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: q */
    public final void m19671q() {
        this.f18979i.lock();
        try {
            if (this.f18986p) {
                m19672p();
            }
        } finally {
            this.f18979i.unlock();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: r */
    public final void m19670r() {
        this.f18979i.lock();
        try {
            if (m19675m()) {
                m19672p();
            }
        } finally {
            this.f18979i.unlock();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @GuardedBy("mLock")
    /* renamed from: m */
    public final boolean m19675m() {
        if (!this.f18986p) {
            return false;
        }
        this.f18986p = false;
        this.f18989s.removeMessages(2);
        this.f18989s.removeMessages(1);
        zabq zabqVar = this.f18991u;
        if (zabqVar != null) {
            zabqVar.m19353a();
            this.f18991u = null;
        }
        return true;
    }

    @Override // com.google.android.gms.common.api.AbstractC2581i
    /* renamed from: a */
    public final void mo19702a(@NonNull AbstractC2581i.AbstractC2583b bVar) {
        this.f18981k.m18881a(bVar);
    }

    @Override // com.google.android.gms.common.api.AbstractC2581i
    /* renamed from: b */
    public final boolean mo19692b(@NonNull AbstractC2581i.AbstractC2583b bVar) {
        return this.f18981k.m18878b(bVar);
    }

    @Override // com.google.android.gms.common.api.AbstractC2581i
    /* renamed from: c */
    public final void mo19686c(@NonNull AbstractC2581i.AbstractC2583b bVar) {
        this.f18981k.m18875c(bVar);
    }

    @Override // com.google.android.gms.common.api.AbstractC2581i
    /* renamed from: a */
    public final void mo19701a(@NonNull AbstractC2581i.AbstractC2584c cVar) {
        this.f18981k.m18880a(cVar);
    }

    @Override // com.google.android.gms.common.api.AbstractC2581i
    /* renamed from: b */
    public final boolean mo19691b(@NonNull AbstractC2581i.AbstractC2584c cVar) {
        return this.f18981k.m18877b(cVar);
    }

    @Override // com.google.android.gms.common.api.AbstractC2581i
    /* renamed from: c */
    public final void mo19685c(@NonNull AbstractC2581i.AbstractC2584c cVar) {
        this.f18981k.m18874c(cVar);
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC2634bt
    @GuardedBy("mLock")
    /* renamed from: a */
    public final void mo19546a(Bundle bundle) {
        while (!this.f18974d.isEmpty()) {
            mo19645b((C2610aw) this.f18974d.remove());
        }
        this.f18981k.m18883a(bundle);
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC2634bt
    @GuardedBy("mLock")
    /* renamed from: a */
    public final void mo19545a(ConnectionResult connectionResult) {
        if (!this.f18990t.m19185d(this.f18984n, connectionResult.m19898c())) {
            m19675m();
        }
        if (!this.f18986p) {
            this.f18981k.m18882a(connectionResult);
            this.f18981k.m18885a();
        }
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC2634bt
    @GuardedBy("mLock")
    /* renamed from: a */
    public final void mo19547a(int i, boolean z) {
        if (i == 1 && !z && !this.f18986p) {
            this.f18986p = true;
            if (this.f18991u == null && !C2955e.m18467a()) {
                this.f18991u = this.f18990t.m19287a(this.f18984n.getApplicationContext(), new C2618bd(this));
            }
            HandlerC2617bc bcVar = this.f18989s;
            bcVar.sendMessageDelayed(bcVar.obtainMessage(1), this.f18987q);
            HandlerC2617bc bcVar2 = this.f18989s;
            bcVar2.sendMessageDelayed(bcVar2.obtainMessage(2), this.f18988r);
        }
        this.f18978h.m19610b();
        this.f18981k.m18884a(i);
        this.f18981k.m18885a();
        if (i == 2) {
            m19672p();
        }
    }

    @Override // com.google.android.gms.common.api.AbstractC2581i
    /* renamed from: b */
    public final Context mo19647b() {
        return this.f18984n;
    }

    @Override // com.google.android.gms.common.api.AbstractC2581i
    /* renamed from: c */
    public final Looper mo19644c() {
        return this.f18985o;
    }

    @Override // com.google.android.gms.common.api.AbstractC2581i
    /* renamed from: a */
    public final boolean mo19697a(AbstractC2716s sVar) {
        AbstractC2633bs bsVar = this.f18982l;
        return bsVar != null && bsVar.mo19530a(sVar);
    }

    @Override // com.google.android.gms.common.api.AbstractC2581i
    /* renamed from: d */
    public final void mo19683d() {
        AbstractC2633bs bsVar = this.f18982l;
        if (bsVar != null) {
            bsVar.mo19513h();
        }
    }

    @Override // com.google.android.gms.common.api.AbstractC2581i
    /* renamed from: a */
    public final void mo19649a(C2656cn cnVar) {
        this.f18979i.lock();
        try {
            if (this.f18977g == null) {
                this.f18977g = new HashSet();
            }
            this.f18977g.add(cnVar);
        } finally {
            this.f18979i.unlock();
        }
    }

    @Override // com.google.android.gms.common.api.AbstractC2581i
    /* renamed from: b */
    public final void mo19646b(C2656cn cnVar) {
        this.f18979i.lock();
        try {
            if (this.f18977g == null) {
                Log.wtf("GoogleApiClientImpl", "Attempted to remove pending transform when no transforms are registered.", new Exception());
            } else if (!this.f18977g.remove(cnVar)) {
                Log.wtf("GoogleApiClientImpl", "Failed to remove pending transform - this may lead to memory leaks!", new Exception());
            } else if (!m19674n()) {
                this.f18982l.mo19511i();
            }
        } finally {
            this.f18979i.unlock();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Finally extract failed */
    /* renamed from: n */
    public final boolean m19674n() {
        this.f18979i.lock();
        try {
            if (this.f18977g == null) {
                this.f18979i.unlock();
                return false;
            }
            boolean z = !this.f18977g.isEmpty();
            this.f18979i.unlock();
            return z;
        } catch (Throwable th) {
            this.f18979i.unlock();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: o */
    public final String m19673o() {
        StringWriter stringWriter = new StringWriter();
        mo19689b("", null, new PrintWriter(stringWriter), null);
        return stringWriter.toString();
    }

    @Override // com.google.android.gms.common.api.AbstractC2581i
    /* renamed from: b */
    public final void mo19689b(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        printWriter.append((CharSequence) str).append("mContext=").println(this.f18984n);
        printWriter.append((CharSequence) str).append("mResuming=").print(this.f18986p);
        printWriter.append(" mWorkQueue.size()=").print(this.f18974d.size());
        printWriter.append(" mUnconsumedApiCalls.size()=").println(this.f18978h.f19081b.size());
        AbstractC2633bs bsVar = this.f18982l;
        if (bsVar != null) {
            bsVar.mo19529a(str, fileDescriptor, printWriter, strArr);
        }
    }

    /* renamed from: a */
    public static int m19696a(Iterable<C2554a.AbstractC2566f> iterable, boolean z) {
        boolean z2 = false;
        boolean z3 = false;
        for (C2554a.AbstractC2566f fVar : iterable) {
            if (fVar.mo15638d()) {
                z2 = true;
            }
            if (fVar.m19843g()) {
                z3 = true;
            }
        }
        if (z2) {
            return (!z3 || !z) ? 1 : 2;
        }
        return 3;
    }
}
