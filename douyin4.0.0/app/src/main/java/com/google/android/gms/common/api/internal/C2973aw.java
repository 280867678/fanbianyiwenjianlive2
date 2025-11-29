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
import com.google.android.gms.common.C3115d;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.AbstractC2944i;
import com.google.android.gms.common.api.AbstractC3090k;
import com.google.android.gms.common.api.AbstractC3099p;
import com.google.android.gms.common.api.C2917a;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.C3032d;
import com.google.android.gms.common.internal.C3156aa;
import com.google.android.gms.common.internal.C3228f;
import com.google.android.gms.common.internal.C3236l;
import com.google.android.gms.common.internal.p212b.C3186a;
import com.google.android.gms.common.util.C3318e;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.signin.AbstractC4151e;
import com.google.android.gms.signin.C4146a;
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
public final class C2973aw extends AbstractC2944i implements AbstractC2997bt {

    /* renamed from: A */
    private Integer f20998A;

    /* renamed from: B */
    private final C3236l.AbstractC3237a f20999B;

    /* renamed from: e */
    final Map<C2917a.C2920c<?>, C2917a.AbstractC2929f> f21001e;

    /* renamed from: f */
    Set<Scope> f21002f;

    /* renamed from: g */
    Set<C3019cn> f21003g;

    /* renamed from: h */
    final C3022cq f21004h;

    /* renamed from: i */
    private final Lock f21005i;

    /* renamed from: j */
    private boolean f21006j;

    /* renamed from: k */
    private final C3236l f21007k;

    /* renamed from: m */
    private final int f21009m;

    /* renamed from: n */
    private final Context f21010n;

    /* renamed from: o */
    private final Looper f21011o;

    /* renamed from: p */
    private volatile boolean f21012p;

    /* renamed from: q */
    private long f21013q;

    /* renamed from: r */
    private long f21014r;

    /* renamed from: s */
    private final HandlerC2980bc f21015s;

    /* renamed from: t */
    private final C3115d f21016t;
    @VisibleForTesting

    /* renamed from: u */
    private zabq f21017u;

    /* renamed from: v */
    private final C3228f f21018v;

    /* renamed from: w */
    private final Map<C2917a<?>, Boolean> f21019w;

    /* renamed from: x */
    private final C2917a.AbstractC2918a<? extends AbstractC4151e, C4146a> f21020x;

    /* renamed from: y */
    private final C3072m f21021y;

    /* renamed from: z */
    private final ArrayList<C3043dh> f21022z;

    /* renamed from: l */
    private AbstractC2996bs f21008l = null;
    @VisibleForTesting

    /* renamed from: d */
    final Queue<C3032d.AbstractC3033a<?, ?>> f21000d = new LinkedList();

    public C2973aw(Context context, Lock lock, Looper looper, C3228f fVar, C3115d dVar, C2917a.AbstractC2918a<? extends AbstractC4151e, C4146a> aVar, Map<C2917a<?>, Boolean> map, List<AbstractC2944i.AbstractC2946b> list, List<AbstractC2944i.AbstractC2947c> list2, Map<C2917a.C2920c<?>, C2917a.AbstractC2929f> map2, int i, int i2, ArrayList<C3043dh> arrayList, boolean z) {
        Map<C2917a<?>, Boolean> map3;
        this.f21013q = C3318e.m21052a() ? WorkRequest.f10064e : 120000L;
        this.f21014r = DefaultRenderersFactory.f15193a;
        this.f21002f = new HashSet();
        this.f21021y = new C3072m();
        this.f20998A = null;
        this.f21003g = null;
        this.f20999B = new C2974ax(this);
        this.f21010n = context;
        this.f21005i = lock;
        this.f21006j = false;
        this.f21007k = new C3236l(looper, this.f20999B);
        this.f21011o = looper;
        this.f21015s = new HandlerC2980bc(this, looper);
        this.f21016t = dVar;
        this.f21009m = i;
        if (this.f21009m >= 0) {
            this.f20998A = Integer.valueOf(i2);
            map3 = map;
        } else {
            map3 = map;
        }
        this.f21019w = map3;
        this.f21001e = map2;
        this.f21022z = arrayList;
        this.f21004h = new C3022cq(this.f21001e);
        for (AbstractC2944i.AbstractC2946b bVar : list) {
            this.f21007k.m21466a(bVar);
        }
        for (AbstractC2944i.AbstractC2947c cVar : list2) {
            this.f21007k.m21465a(cVar);
        }
        this.f21018v = fVar;
        this.f21020x = aVar;
    }

    /* renamed from: c */
    private static String m22273c(int i) {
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

    @Override // com.google.android.gms.common.api.AbstractC2944i
    /* renamed from: a */
    public final <A extends C2917a.AbstractC2919b, R extends AbstractC3099p, T extends C3032d.AbstractC3033a<R, A>> T mo22233a(@NonNull T t) {
        C3156aa.m21626b(t.m22179b() != null, "This task can not be enqueued (it's probably a Batch or malformed)");
        boolean containsKey = this.f21001e.containsKey(t.m22179b());
        String d = t.m22178c() != null ? t.m22178c().m22441d() : "the API";
        StringBuilder sb = new StringBuilder(String.valueOf(d).length() + 65);
        sb.append("GoogleApiClient is not configured to use ");
        sb.append(d);
        sb.append(" required for this call.");
        C3156aa.m21626b(containsKey, sb.toString());
        this.f21005i.lock();
        try {
            if (this.f21008l != null) {
                return (T) this.f21008l.mo22122a((AbstractC2996bs) t);
            }
            this.f21000d.add(t);
            return t;
        } finally {
            this.f21005i.unlock();
        }
    }

    @Override // com.google.android.gms.common.api.AbstractC2944i
    /* renamed from: b */
    public final <A extends C2917a.AbstractC2919b, T extends C3032d.AbstractC3033a<? extends AbstractC3099p, A>> T mo22230b(@NonNull T t) {
        C3156aa.m21626b(t.m22179b() != null, "This task can not be executed (it's probably a Batch or malformed)");
        boolean containsKey = this.f21001e.containsKey(t.m22179b());
        String d = t.m22178c() != null ? t.m22178c().m22441d() : "the API";
        StringBuilder sb = new StringBuilder(String.valueOf(d).length() + 65);
        sb.append("GoogleApiClient is not configured to use ");
        sb.append(d);
        sb.append(" required for this call.");
        C3156aa.m21626b(containsKey, sb.toString());
        this.f21005i.lock();
        try {
            if (this.f21008l == null) {
                throw new IllegalStateException("GoogleApiClient is not connected yet.");
            } else if (!this.f21012p) {
                return (T) this.f21008l.mo22112b(t);
            } else {
                this.f21000d.add(t);
                while (!this.f21000d.isEmpty()) {
                    C3032d.AbstractC3033a<?, ?> remove = this.f21000d.remove();
                    this.f21004h.m22196a(remove);
                    remove.mo22177a(Status.f20841c);
                }
                return t;
            }
        } finally {
            this.f21005i.unlock();
        }
    }

    @Override // com.google.android.gms.common.api.AbstractC2944i
    /* renamed from: a */
    public final <L> C3068l<L> mo22280a(@NonNull L l) {
        this.f21005i.lock();
        try {
            return this.f21021y.m21981a(l, this.f21011o, "NO_TYPE");
        } finally {
            this.f21005i.unlock();
        }
    }

    @Override // com.google.android.gms.common.api.AbstractC2944i
    @NonNull
    /* renamed from: a */
    public final <C extends C2917a.AbstractC2929f> C mo22289a(@NonNull C2917a.C2920c<C> cVar) {
        C c = (C) this.f21001e.get(cVar);
        C3156aa.m21634a(c, "Appropriate Api was not requested.");
        return c;
    }

    @Override // com.google.android.gms.common.api.AbstractC2944i
    /* renamed from: a */
    public final boolean mo22288a(@NonNull C2917a<?> aVar) {
        return this.f21001e.containsKey(aVar.m22442c());
    }

    @Override // com.google.android.gms.common.api.AbstractC2944i
    /* renamed from: b */
    public final boolean mo22278b(@NonNull C2917a<?> aVar) {
        C2917a.AbstractC2929f fVar;
        return mo22262j() && (fVar = this.f21001e.get(aVar.m22442c())) != null && fVar.m22432b();
    }

    @Override // com.google.android.gms.common.api.AbstractC2944i
    @NonNull
    /* renamed from: c */
    public final ConnectionResult mo22272c(@NonNull C2917a<?> aVar) {
        this.f21005i.lock();
        try {
            if (!mo22262j() && !this.f21012p) {
                throw new IllegalStateException("Cannot invoke getConnectionResult unless GoogleApiClient is connected");
            }
            if (this.f21001e.containsKey(aVar.m22442c())) {
                ConnectionResult a = this.f21008l.mo22123a(aVar);
                if (a != null) {
                    return a;
                }
                if (this.f21012p) {
                    return ConnectionResult.f20807w;
                }
                Log.w("GoogleApiClientImpl", m22258o());
                Log.wtf("GoogleApiClientImpl", String.valueOf(aVar.m22441d()).concat(" requested in getConnectionResult is not connected but is not present in the failed  connections map"), new Exception());
                return new ConnectionResult(8, null);
            }
            throw new IllegalArgumentException(String.valueOf(aVar.m22441d()).concat(" was never registered with GoogleApiClient"));
        } finally {
            this.f21005i.unlock();
        }
    }

    @Override // com.google.android.gms.common.api.AbstractC2944i
    /* renamed from: e */
    public final void mo22267e() {
        this.f21005i.lock();
        try {
            boolean z = false;
            if (this.f21009m >= 0) {
                if (this.f20998A != null) {
                    z = true;
                }
                C3156aa.m21630a(z, "Sign-in mode should have been set explicitly by auto-manage.");
            } else if (this.f20998A == null) {
                this.f20998A = Integer.valueOf(m22281a((Iterable<C2917a.AbstractC2929f>) this.f21001e.values(), false));
            } else if (this.f20998A.intValue() == 2) {
                throw new IllegalStateException("Cannot call connect() when SignInMode is set to SIGN_IN_MODE_OPTIONAL. Call connect(SIGN_IN_MODE_OPTIONAL) instead.");
            }
            mo22292a(this.f20998A.intValue());
        } finally {
            this.f21005i.unlock();
        }
    }

    @Override // com.google.android.gms.common.api.AbstractC2944i
    /* renamed from: a */
    public final void mo22292a(int i) {
        this.f21005i.lock();
        boolean z = true;
        if (!(i == 3 || i == 1 || i == 2)) {
            z = false;
        }
        try {
            StringBuilder sb = new StringBuilder(33);
            sb.append("Illegal sign-in mode: ");
            sb.append(i);
            C3156aa.m21626b(z, sb.toString());
            m22279b(i);
            m22257p();
        } finally {
            this.f21005i.unlock();
        }
    }

    @Override // com.google.android.gms.common.api.AbstractC2944i
    /* renamed from: f */
    public final ConnectionResult mo22266f() {
        boolean z = true;
        C3156aa.m21630a(Looper.myLooper() != Looper.getMainLooper(), "blockingConnect must not be called on the UI thread");
        this.f21005i.lock();
        try {
            if (this.f21009m >= 0) {
                if (this.f20998A == null) {
                    z = false;
                }
                C3156aa.m21630a(z, "Sign-in mode should have been set explicitly by auto-manage.");
            } else if (this.f20998A == null) {
                this.f20998A = Integer.valueOf(m22281a((Iterable<C2917a.AbstractC2929f>) this.f21001e.values(), false));
            } else if (this.f20998A.intValue() == 2) {
                throw new IllegalStateException("Cannot call blockingConnect() when sign-in mode is set to SIGN_IN_MODE_OPTIONAL. Call connect(SIGN_IN_MODE_OPTIONAL) instead.");
            }
            m22279b(this.f20998A.intValue());
            this.f21007k.m21464b();
            return this.f21008l.mo22113b();
        } finally {
            this.f21005i.unlock();
        }
    }

    @Override // com.google.android.gms.common.api.AbstractC2944i
    /* renamed from: a */
    public final ConnectionResult mo22291a(long j, @NonNull TimeUnit timeUnit) {
        C3156aa.m21630a(Looper.myLooper() != Looper.getMainLooper(), "blockingConnect must not be called on the UI thread");
        C3156aa.m21634a(timeUnit, "TimeUnit must not be null");
        this.f21005i.lock();
        try {
            if (this.f20998A == null) {
                this.f20998A = Integer.valueOf(m22281a((Iterable<C2917a.AbstractC2929f>) this.f21001e.values(), false));
            } else if (this.f20998A.intValue() == 2) {
                throw new IllegalStateException("Cannot call blockingConnect() when sign-in mode is set to SIGN_IN_MODE_OPTIONAL. Call connect(SIGN_IN_MODE_OPTIONAL) instead.");
            }
            m22279b(this.f20998A.intValue());
            this.f21007k.m21464b();
            return this.f21008l.mo22125a(j, timeUnit);
        } finally {
            this.f21005i.unlock();
        }
    }

    @Override // com.google.android.gms.common.api.AbstractC2944i
    /* renamed from: g */
    public final void mo22265g() {
        this.f21005i.lock();
        try {
            this.f21004h.m22197a();
            if (this.f21008l != null) {
                this.f21008l.mo22109c();
            }
            this.f21021y.m21982a();
            for (C3032d.AbstractC3033a<?, ?> aVar : this.f21000d) {
                aVar.m22357a((AbstractC3025ct) null);
                aVar.mo21926a();
            }
            this.f21000d.clear();
            if (this.f21008l != null) {
                m22260m();
                this.f21007k.m21470a();
            }
        } finally {
            this.f21005i.unlock();
        }
    }

    @Override // com.google.android.gms.common.api.AbstractC2944i
    /* renamed from: h */
    public final void mo22264h() {
        mo22265g();
        mo22267e();
    }

    @Override // com.google.android.gms.common.api.AbstractC2944i
    /* renamed from: i */
    public final AbstractC3090k<Status> mo22263i() {
        C3156aa.m21630a(mo22262j(), "GoogleApiClient is not connected yet.");
        C3156aa.m21630a(this.f20998A.intValue() != 2, "Cannot use clearDefaultAccountAndReconnect with GOOGLE_SIGN_IN_API");
        C3082v vVar = new C3082v(this);
        if (this.f21001e.containsKey(C3186a.f21489a)) {
            m22285a(this, vVar, false);
        } else {
            AtomicReference atomicReference = new AtomicReference();
            AbstractC2944i c = new AbstractC2944i.C2945a(this.f21010n).m22369a(C3186a.f21490b).m22364a(new C2975ay(this, atomicReference, vVar)).m22363a(new C2976az(this, vVar)).m22374a(this.f21015s).m22359c();
            atomicReference.set(c);
            c.mo22267e();
        }
        return vVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public final void m22285a(AbstractC2944i iVar, C3082v vVar, boolean z) {
        C3186a.f21491c.mo21611a(iVar).mo21923a(new C2979bb(this, vVar, z, iVar));
    }

    @Override // com.google.android.gms.common.api.AbstractC2944i
    /* renamed from: a */
    public final void mo22290a(@NonNull FragmentActivity fragmentActivity) {
        C3066j jVar = new C3066j((Activity) fragmentActivity);
        if (this.f21009m >= 0) {
            C3035da.m22171b(jVar).m22175a(this.f21009m);
            return;
        }
        throw new IllegalStateException("Called stopAutoManage but automatic lifecycle management is not enabled.");
    }

    @Override // com.google.android.gms.common.api.AbstractC2944i
    /* renamed from: j */
    public final boolean mo22262j() {
        AbstractC2996bs bsVar = this.f21008l;
        return bsVar != null && bsVar.mo22102f();
    }

    @Override // com.google.android.gms.common.api.AbstractC2944i
    /* renamed from: k */
    public final boolean mo22261k() {
        AbstractC2996bs bsVar = this.f21008l;
        return bsVar != null && bsVar.mo22100g();
    }

    /* renamed from: b */
    private final void m22279b(int i) {
        Integer num = this.f20998A;
        if (num == null) {
            this.f20998A = Integer.valueOf(i);
        } else if (num.intValue() != i) {
            String c = m22273c(i);
            String c2 = m22273c(this.f20998A.intValue());
            StringBuilder sb = new StringBuilder(String.valueOf(c).length() + 51 + String.valueOf(c2).length());
            sb.append("Cannot use sign-in mode: ");
            sb.append(c);
            sb.append(". Mode was already set to ");
            sb.append(c2);
            throw new IllegalStateException(sb.toString());
        }
        if (this.f21008l == null) {
            boolean z = false;
            boolean z2 = false;
            for (C2917a.AbstractC2929f fVar : this.f21001e.values()) {
                if (fVar.mo18223d()) {
                    z = true;
                }
                if (fVar.m22428g()) {
                    z2 = true;
                }
            }
            switch (this.f20998A.intValue()) {
                case 1:
                    if (!z) {
                        throw new IllegalStateException("SIGN_IN_MODE_REQUIRED cannot be used on a GoogleApiClient that does not contain any authenticated APIs. Use connect() instead.");
                    } else if (z2) {
                        throw new IllegalStateException("Cannot use SIGN_IN_MODE_REQUIRED with GOOGLE_SIGN_IN_API. Use connect(SIGN_IN_MODE_OPTIONAL) instead.");
                    }
                    break;
                case 2:
                    if (z) {
                        if (this.f21006j) {
                            this.f21008l = new C3050do(this.f21010n, this.f21005i, this.f21011o, this.f21016t, this.f21001e, this.f21018v, this.f21019w, this.f21020x, this.f21022z, this, true);
                            return;
                        } else {
                            this.f21008l = C3045dj.m22152a(this.f21010n, this, this.f21005i, this.f21011o, this.f21016t, this.f21001e, this.f21018v, this.f21019w, this.f21020x, this.f21022z);
                            return;
                        }
                    }
                    break;
            }
            if (!this.f21006j || z2) {
                this.f21008l = new C2983bf(this.f21010n, this, this.f21005i, this.f21011o, this.f21016t, this.f21001e, this.f21018v, this.f21019w, this.f21020x, this.f21022z, this);
            } else {
                this.f21008l = new C3050do(this.f21010n, this.f21005i, this.f21011o, this.f21016t, this.f21001e, this.f21018v, this.f21019w, this.f21020x, this.f21022z, this, false);
            }
        }
    }

    @GuardedBy("mLock")
    /* renamed from: p */
    private final void m22257p() {
        this.f21007k.m21464b();
        this.f21008l.mo22126a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: q */
    public final void m22256q() {
        this.f21005i.lock();
        try {
            if (this.f21012p) {
                m22257p();
            }
        } finally {
            this.f21005i.unlock();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: r */
    public final void m22255r() {
        this.f21005i.lock();
        try {
            if (m22260m()) {
                m22257p();
            }
        } finally {
            this.f21005i.unlock();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @GuardedBy("mLock")
    /* renamed from: m */
    public final boolean m22260m() {
        if (!this.f21012p) {
            return false;
        }
        this.f21012p = false;
        this.f21015s.removeMessages(2);
        this.f21015s.removeMessages(1);
        zabq zabqVar = this.f21017u;
        if (zabqVar != null) {
            zabqVar.m21938a();
            this.f21017u = null;
        }
        return true;
    }

    @Override // com.google.android.gms.common.api.AbstractC2944i
    /* renamed from: a */
    public final void mo22287a(@NonNull AbstractC2944i.AbstractC2946b bVar) {
        this.f21007k.m21466a(bVar);
    }

    @Override // com.google.android.gms.common.api.AbstractC2944i
    /* renamed from: b */
    public final boolean mo22277b(@NonNull AbstractC2944i.AbstractC2946b bVar) {
        return this.f21007k.m21463b(bVar);
    }

    @Override // com.google.android.gms.common.api.AbstractC2944i
    /* renamed from: c */
    public final void mo22271c(@NonNull AbstractC2944i.AbstractC2946b bVar) {
        this.f21007k.m21460c(bVar);
    }

    @Override // com.google.android.gms.common.api.AbstractC2944i
    /* renamed from: a */
    public final void mo22286a(@NonNull AbstractC2944i.AbstractC2947c cVar) {
        this.f21007k.m21465a(cVar);
    }

    @Override // com.google.android.gms.common.api.AbstractC2944i
    /* renamed from: b */
    public final boolean mo22276b(@NonNull AbstractC2944i.AbstractC2947c cVar) {
        return this.f21007k.m21462b(cVar);
    }

    @Override // com.google.android.gms.common.api.AbstractC2944i
    /* renamed from: c */
    public final void mo22270c(@NonNull AbstractC2944i.AbstractC2947c cVar) {
        this.f21007k.m21459c(cVar);
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC2997bt
    @GuardedBy("mLock")
    /* renamed from: a */
    public final void mo22131a(Bundle bundle) {
        while (!this.f21000d.isEmpty()) {
            mo22230b((C2973aw) this.f21000d.remove());
        }
        this.f21007k.m21468a(bundle);
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC2997bt
    @GuardedBy("mLock")
    /* renamed from: a */
    public final void mo22130a(ConnectionResult connectionResult) {
        if (!this.f21016t.m21770d(this.f21010n, connectionResult.m22483c())) {
            m22260m();
        }
        if (!this.f21012p) {
            this.f21007k.m21467a(connectionResult);
            this.f21007k.m21470a();
        }
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC2997bt
    @GuardedBy("mLock")
    /* renamed from: a */
    public final void mo22132a(int i, boolean z) {
        if (i == 1 && !z && !this.f21012p) {
            this.f21012p = true;
            if (this.f21017u == null && !C3318e.m21052a()) {
                this.f21017u = this.f21016t.m21872a(this.f21010n.getApplicationContext(), new C2981bd(this));
            }
            HandlerC2980bc bcVar = this.f21015s;
            bcVar.sendMessageDelayed(bcVar.obtainMessage(1), this.f21013q);
            HandlerC2980bc bcVar2 = this.f21015s;
            bcVar2.sendMessageDelayed(bcVar2.obtainMessage(2), this.f21014r);
        }
        this.f21004h.m22195b();
        this.f21007k.m21469a(i);
        this.f21007k.m21470a();
        if (i == 2) {
            m22257p();
        }
    }

    @Override // com.google.android.gms.common.api.AbstractC2944i
    /* renamed from: b */
    public final Context mo22232b() {
        return this.f21010n;
    }

    @Override // com.google.android.gms.common.api.AbstractC2944i
    /* renamed from: c */
    public final Looper mo22229c() {
        return this.f21011o;
    }

    @Override // com.google.android.gms.common.api.AbstractC2944i
    /* renamed from: a */
    public final boolean mo22282a(AbstractC3079s sVar) {
        AbstractC2996bs bsVar = this.f21008l;
        return bsVar != null && bsVar.mo22115a(sVar);
    }

    @Override // com.google.android.gms.common.api.AbstractC2944i
    /* renamed from: d */
    public final void mo22268d() {
        AbstractC2996bs bsVar = this.f21008l;
        if (bsVar != null) {
            bsVar.mo22098h();
        }
    }

    @Override // com.google.android.gms.common.api.AbstractC2944i
    /* renamed from: a */
    public final void mo22234a(C3019cn cnVar) {
        this.f21005i.lock();
        try {
            if (this.f21003g == null) {
                this.f21003g = new HashSet();
            }
            this.f21003g.add(cnVar);
        } finally {
            this.f21005i.unlock();
        }
    }

    @Override // com.google.android.gms.common.api.AbstractC2944i
    /* renamed from: b */
    public final void mo22231b(C3019cn cnVar) {
        this.f21005i.lock();
        try {
            if (this.f21003g == null) {
                Log.wtf("GoogleApiClientImpl", "Attempted to remove pending transform when no transforms are registered.", new Exception());
            } else if (!this.f21003g.remove(cnVar)) {
                Log.wtf("GoogleApiClientImpl", "Failed to remove pending transform - this may lead to memory leaks!", new Exception());
            } else if (!m22259n()) {
                this.f21008l.mo22096i();
            }
        } finally {
            this.f21005i.unlock();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Finally extract failed */
    /* renamed from: n */
    public final boolean m22259n() {
        this.f21005i.lock();
        try {
            if (this.f21003g == null) {
                this.f21005i.unlock();
                return false;
            }
            boolean z = !this.f21003g.isEmpty();
            this.f21005i.unlock();
            return z;
        } catch (Throwable th) {
            this.f21005i.unlock();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: o */
    public final String m22258o() {
        StringWriter stringWriter = new StringWriter();
        mo22274b("", null, new PrintWriter(stringWriter), null);
        return stringWriter.toString();
    }

    @Override // com.google.android.gms.common.api.AbstractC2944i
    /* renamed from: b */
    public final void mo22274b(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        printWriter.append((CharSequence) str).append("mContext=").println(this.f21010n);
        printWriter.append((CharSequence) str).append("mResuming=").print(this.f21012p);
        printWriter.append(" mWorkQueue.size()=").print(this.f21000d.size());
        printWriter.append(" mUnconsumedApiCalls.size()=").println(this.f21004h.f21107b.size());
        AbstractC2996bs bsVar = this.f21008l;
        if (bsVar != null) {
            bsVar.mo22114a(str, fileDescriptor, printWriter, strArr);
        }
    }

    /* renamed from: a */
    public static int m22281a(Iterable<C2917a.AbstractC2929f> iterable, boolean z) {
        boolean z2 = false;
        boolean z3 = false;
        for (C2917a.AbstractC2929f fVar : iterable) {
            if (fVar.mo18223d()) {
                z2 = true;
            }
            if (fVar.m22428g()) {
                z3 = true;
            }
        }
        if (z2) {
            return (!z3 || !z) ? 1 : 2;
        }
        return 3;
    }
}
