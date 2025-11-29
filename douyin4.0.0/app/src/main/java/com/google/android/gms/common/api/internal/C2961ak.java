package com.google.android.gms.common.api.internal;

import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import android.util.Log;
import com.google.android.gms.common.C3135e;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.AbstractC3099p;
import com.google.android.gms.common.api.C2917a;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.api.internal.C3032d;
import com.google.android.gms.common.internal.AbstractC3242p;
import com.google.android.gms.common.internal.C3228f;
import com.google.android.gms.common.internal.ResolveAccountResponse;
import com.google.android.gms.signin.AbstractC4151e;
import com.google.android.gms.signin.C4146a;
import com.google.android.gms.signin.internal.zaj;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Future;
import java.util.concurrent.locks.Lock;
import javax.annotation.concurrent.GuardedBy;

/* renamed from: com.google.android.gms.common.api.internal.ak */
/* loaded from: classes.dex */
public final class C2961ak implements AbstractC2982be {

    /* renamed from: a */
    private final C2983bf f20960a;

    /* renamed from: b */
    private final Lock f20961b;

    /* renamed from: c */
    private final Context f20962c;

    /* renamed from: d */
    private final C3135e f20963d;

    /* renamed from: e */
    private ConnectionResult f20964e;

    /* renamed from: f */
    private int f20965f;

    /* renamed from: h */
    private int f20967h;

    /* renamed from: k */
    private AbstractC4151e f20970k;

    /* renamed from: l */
    private boolean f20971l;

    /* renamed from: m */
    private boolean f20972m;

    /* renamed from: n */
    private boolean f20973n;

    /* renamed from: o */
    private AbstractC3242p f20974o;

    /* renamed from: p */
    private boolean f20975p;

    /* renamed from: q */
    private boolean f20976q;

    /* renamed from: r */
    private final C3228f f20977r;

    /* renamed from: s */
    private final Map<C2917a<?>, Boolean> f20978s;

    /* renamed from: t */
    private final C2917a.AbstractC2918a<? extends AbstractC4151e, C4146a> f20979t;

    /* renamed from: g */
    private int f20966g = 0;

    /* renamed from: i */
    private final Bundle f20968i = new Bundle();

    /* renamed from: j */
    private final Set<C2917a.C2920c> f20969j = new HashSet();

    /* renamed from: u */
    private ArrayList<Future<?>> f20980u = new ArrayList<>();

    public C2961ak(C2983bf bfVar, C3228f fVar, Map<C2917a<?>, Boolean> map, C3135e eVar, C2917a.AbstractC2918a<? extends AbstractC4151e, C4146a> aVar, Lock lock, Context context) {
        this.f20960a = bfVar;
        this.f20977r = fVar;
        this.f20978s = map;
        this.f20963d = eVar;
        this.f20979t = aVar;
        this.f20961b = lock;
        this.f20962c = context;
    }

    /* renamed from: c */
    private static String m22311c(int i) {
        switch (i) {
            case 0:
                return "STEP_SERVICE_BINDINGS_AND_SIGN_IN";
            case 1:
                return "STEP_GETTING_REMOTE_SERVICE";
            default:
                return "UNKNOWN";
        }
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC2982be
    /* renamed from: c */
    public final void mo22245c() {
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC2982be
    @GuardedBy("mLock")
    /* renamed from: a */
    public final void mo22252a() {
        this.f20960a.f21036d.clear();
        this.f20972m = false;
        this.f20964e = null;
        this.f20966g = 0;
        this.f20971l = true;
        this.f20973n = false;
        this.f20975p = false;
        HashMap hashMap = new HashMap();
        boolean z = false;
        for (C2917a<?> aVar : this.f20978s.keySet()) {
            C2917a.AbstractC2929f fVar = this.f20960a.f21035c.get(aVar.m22442c());
            z |= aVar.m22444a().m22438a() == 1;
            boolean booleanValue = this.f20978s.get(aVar).booleanValue();
            if (fVar.mo18223d()) {
                this.f20972m = true;
                if (booleanValue) {
                    this.f20969j.add(aVar.m22442c());
                } else {
                    this.f20971l = false;
                }
            }
            hashMap.put(fVar, new C2963am(this, aVar, booleanValue));
        }
        if (z) {
            this.f20972m = false;
        }
        if (this.f20972m) {
            this.f20977r.m21515a(Integer.valueOf(System.identityHashCode(this.f20960a.f21038f)));
            C2970at atVar = new C2970at(this, null);
            C2917a.AbstractC2918a<? extends AbstractC4151e, C4146a> aVar2 = this.f20979t;
            Context context = this.f20962c;
            Looper c = this.f20960a.f21038f.mo22229c();
            C3228f fVar2 = this.f20977r;
            this.f20970k = (AbstractC4151e) aVar2.mo18230a(context, c, fVar2, fVar2.m21505k(), atVar, atVar);
        }
        this.f20967h = this.f20960a.f21035c.size();
        this.f20980u.add(C2986bi.m22235a().submit(new C2964an(this, hashMap)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    @GuardedBy("mLock")
    /* renamed from: d */
    public final boolean m22309d() {
        this.f20967h--;
        int i = this.f20967h;
        if (i > 0) {
            return false;
        }
        if (i < 0) {
            Log.w("GoogleApiClientConnecting", this.f20960a.f21038f.m22258o());
            Log.wtf("GoogleApiClientConnecting", "GoogleApiClient received too many callbacks for the given step. Clients may be in an unexpected state; GoogleApiClient will now disconnect.", new Exception());
            m22315b(new ConnectionResult(8, null));
            return false;
        }
        ConnectionResult connectionResult = this.f20964e;
        if (connectionResult == null) {
            return true;
        }
        this.f20960a.f21037e = this.f20965f;
        m22315b(connectionResult);
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @GuardedBy("mLock")
    /* renamed from: a */
    public final void m22318a(zaj zajVar) {
        if (m22316b(0)) {
            ConnectionResult a = zajVar.m18208a();
            if (a.m22484b()) {
                ResolveAccountResponse b = zajVar.m18207b();
                ConnectionResult b2 = b.m21653b();
                if (!b2.m22484b()) {
                    String valueOf = String.valueOf(b2);
                    StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 48);
                    sb.append("Sign-in succeeded with resolve account failure: ");
                    sb.append(valueOf);
                    Log.wtf("GoogleApiClientConnecting", sb.toString(), new Exception());
                    m22315b(b2);
                    return;
                }
                this.f20973n = true;
                this.f20974o = b.m21656a();
                this.f20975p = b.m21651c();
                this.f20976q = b.m21650d();
                m22307e();
            } else if (m22324a(a)) {
                m22303g();
                m22307e();
            } else {
                m22315b(a);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @GuardedBy("mLock")
    /* renamed from: e */
    public final void m22307e() {
        if (this.f20967h == 0) {
            if (!this.f20972m || this.f20973n) {
                ArrayList arrayList = new ArrayList();
                this.f20966g = 1;
                this.f20967h = this.f20960a.f21035c.size();
                for (C2917a.C2920c<?> cVar : this.f20960a.f21035c.keySet()) {
                    if (!this.f20960a.f21036d.containsKey(cVar)) {
                        arrayList.add(this.f20960a.f21035c.get(cVar));
                    } else if (m22309d()) {
                        m22305f();
                    }
                }
                if (!arrayList.isEmpty()) {
                    this.f20980u.add(C2986bi.m22235a().submit(new C2967aq(this, arrayList)));
                }
            }
        }
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC2982be
    @GuardedBy("mLock")
    /* renamed from: a */
    public final void mo22250a(Bundle bundle) {
        if (m22316b(1)) {
            if (bundle != null) {
                this.f20968i.putAll(bundle);
            }
            if (m22309d()) {
                m22305f();
            }
        }
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC2982be
    @GuardedBy("mLock")
    /* renamed from: a */
    public final void mo22249a(ConnectionResult connectionResult, C2917a<?> aVar, boolean z) {
        if (m22316b(1)) {
            m22314b(connectionResult, aVar, z);
            if (m22309d()) {
                m22305f();
            }
        }
    }

    @GuardedBy("mLock")
    /* renamed from: f */
    private final void m22305f() {
        this.f20960a.m22238e();
        C2986bi.m22235a().execute(new RunnableC2962al(this));
        AbstractC4151e eVar = this.f20970k;
        if (eVar != null) {
            if (this.f20975p) {
                eVar.mo18225a(this.f20974o, this.f20976q);
            }
            m22317a(false);
        }
        for (C2917a.C2920c<?> cVar : this.f20960a.f21036d.keySet()) {
            this.f20960a.f21035c.get(cVar).mo21275a();
        }
        this.f20960a.f21039g.mo22131a(this.f20968i.isEmpty() ? null : this.f20968i);
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC2982be
    /* renamed from: a */
    public final <A extends C2917a.AbstractC2919b, R extends AbstractC3099p, T extends C3032d.AbstractC3033a<R, A>> T mo22248a(T t) {
        this.f20960a.f21038f.f21000d.add(t);
        return t;
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC2982be
    /* renamed from: b */
    public final <A extends C2917a.AbstractC2919b, T extends C3032d.AbstractC3033a<? extends AbstractC3099p, A>> T mo22246b(T t) {
        throw new IllegalStateException("GoogleApiClient is not connected yet.");
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC2982be
    @GuardedBy("mLock")
    /* renamed from: b */
    public final boolean mo22247b() {
        m22301h();
        m22317a(true);
        this.f20960a.m22244a((ConnectionResult) null);
        return true;
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC2982be
    @GuardedBy("mLock")
    /* renamed from: a */
    public final void mo22251a(int i) {
        m22315b(new ConnectionResult(8, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0023, code lost:
        if (r7 != false) goto L_0x0025;
     */
    @javax.annotation.concurrent.GuardedBy("mLock")
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m22314b(com.google.android.gms.common.ConnectionResult r5, com.google.android.gms.common.api.C2917a<?> r6, boolean r7) {
        /*
            r4 = this;
            com.google.android.gms.common.api.a$e r0 = r6.m22444a()
            int r0 = r0.m22438a()
            r1 = 0
            r2 = 1
            if (r7 == 0) goto L_0x0025
            boolean r7 = r5.m22487a()
            if (r7 == 0) goto L_0x0014
            r7 = 1
            goto L_0x0023
        L_0x0014:
            com.google.android.gms.common.e r7 = r4.f20963d
            int r3 = r5.m22483c()
            android.content.Intent r7 = r7.m21773c(r3)
            if (r7 == 0) goto L_0x0022
            r7 = 1
            goto L_0x0023
        L_0x0022:
            r7 = 0
        L_0x0023:
            if (r7 == 0) goto L_0x002e
        L_0x0025:
            com.google.android.gms.common.ConnectionResult r7 = r4.f20964e
            if (r7 == 0) goto L_0x002d
            int r7 = r4.f20965f
            if (r0 >= r7) goto L_0x002e
        L_0x002d:
            r1 = 1
        L_0x002e:
            if (r1 == 0) goto L_0x0034
            r4.f20964e = r5
            r4.f20965f = r0
        L_0x0034:
            com.google.android.gms.common.api.internal.bf r7 = r4.f20960a
            java.util.Map<com.google.android.gms.common.api.a$c<?>, com.google.android.gms.common.ConnectionResult> r7 = r7.f21036d
            com.google.android.gms.common.api.a$c r6 = r6.m22442c()
            r7.put(r6, r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.api.internal.C2961ak.m22314b(com.google.android.gms.common.ConnectionResult, com.google.android.gms.common.api.a, boolean):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    @GuardedBy("mLock")
    /* renamed from: g */
    public final void m22303g() {
        this.f20972m = false;
        this.f20960a.f21038f.f21002f = Collections.emptySet();
        for (C2917a.C2920c<?> cVar : this.f20969j) {
            if (!this.f20960a.f21036d.containsKey(cVar)) {
                this.f20960a.f21036d.put(cVar, new ConnectionResult(17, null));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @GuardedBy("mLock")
    /* renamed from: a */
    public final boolean m22324a(ConnectionResult connectionResult) {
        return this.f20971l && !connectionResult.m22487a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @GuardedBy("mLock")
    /* renamed from: b */
    public final void m22315b(ConnectionResult connectionResult) {
        m22301h();
        m22317a(!connectionResult.m22487a());
        this.f20960a.m22244a(connectionResult);
        this.f20960a.f21039g.mo22130a(connectionResult);
    }

    @GuardedBy("mLock")
    /* renamed from: a */
    private final void m22317a(boolean z) {
        AbstractC4151e eVar = this.f20970k;
        if (eVar != null) {
            if (eVar.m22432b() && z) {
                this.f20970k.mo18229C();
            }
            this.f20970k.mo21275a();
            if (this.f20977r.m21503m()) {
                this.f20970k = null;
            }
            this.f20974o = null;
        }
    }

    /* renamed from: h */
    private final void m22301h() {
        ArrayList<Future<?>> arrayList = this.f20980u;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Future<?> future = arrayList.get(i);
            i++;
            future.cancel(true);
        }
        this.f20980u.clear();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: i */
    public final Set<Scope> m22299i() {
        C3228f fVar = this.f20977r;
        if (fVar == null) {
            return Collections.emptySet();
        }
        HashSet hashSet = new HashSet(fVar.m21511e());
        Map<C2917a<?>, C3228f.C3230b> g = this.f20977r.m21509g();
        for (C2917a<?> aVar : g.keySet()) {
            if (!this.f20960a.f21036d.containsKey(aVar.m22442c())) {
                hashSet.addAll(g.get(aVar).f21581a);
            }
        }
        return hashSet;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @GuardedBy("mLock")
    /* renamed from: b */
    public final boolean m22316b(int i) {
        if (this.f20966g == i) {
            return true;
        }
        Log.w("GoogleApiClientConnecting", this.f20960a.f21038f.m22258o());
        String valueOf = String.valueOf(this);
        StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 23);
        sb.append("Unexpected callback in ");
        sb.append(valueOf);
        Log.w("GoogleApiClientConnecting", sb.toString());
        int i2 = this.f20967h;
        StringBuilder sb2 = new StringBuilder(33);
        sb2.append("mRemainingConnections=");
        sb2.append(i2);
        Log.w("GoogleApiClientConnecting", sb2.toString());
        String c = m22311c(this.f20966g);
        String c2 = m22311c(i);
        StringBuilder sb3 = new StringBuilder(String.valueOf(c).length() + 70 + String.valueOf(c2).length());
        sb3.append("GoogleApiClient connecting is in step ");
        sb3.append(c);
        sb3.append(" but received callback for step ");
        sb3.append(c2);
        Log.wtf("GoogleApiClientConnecting", sb3.toString(), new Exception());
        m22315b(new ConnectionResult(8, null));
        return false;
    }
}
