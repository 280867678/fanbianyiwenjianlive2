package com.google.android.gms.common.api.internal;

import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import android.util.Log;
import com.google.android.gms.common.C2772e;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.AbstractC2736p;
import com.google.android.gms.common.api.C2554a;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.api.internal.C2669d;
import com.google.android.gms.common.internal.AbstractC2879p;
import com.google.android.gms.common.internal.C2865f;
import com.google.android.gms.common.internal.ResolveAccountResponse;
import com.google.android.gms.signin.AbstractC3788e;
import com.google.android.gms.signin.C3783a;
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
public final class C2598ak implements AbstractC2619be {

    /* renamed from: a */
    private final C2620bf f18934a;

    /* renamed from: b */
    private final Lock f18935b;

    /* renamed from: c */
    private final Context f18936c;

    /* renamed from: d */
    private final C2772e f18937d;

    /* renamed from: e */
    private ConnectionResult f18938e;

    /* renamed from: f */
    private int f18939f;

    /* renamed from: h */
    private int f18941h;

    /* renamed from: k */
    private AbstractC3788e f18944k;

    /* renamed from: l */
    private boolean f18945l;

    /* renamed from: m */
    private boolean f18946m;

    /* renamed from: n */
    private boolean f18947n;

    /* renamed from: o */
    private AbstractC2879p f18948o;

    /* renamed from: p */
    private boolean f18949p;

    /* renamed from: q */
    private boolean f18950q;

    /* renamed from: r */
    private final C2865f f18951r;

    /* renamed from: s */
    private final Map<C2554a<?>, Boolean> f18952s;

    /* renamed from: t */
    private final C2554a.AbstractC2555a<? extends AbstractC3788e, C3783a> f18953t;

    /* renamed from: g */
    private int f18940g = 0;

    /* renamed from: i */
    private final Bundle f18942i = new Bundle();

    /* renamed from: j */
    private final Set<C2554a.C2557c> f18943j = new HashSet();

    /* renamed from: u */
    private ArrayList<Future<?>> f18954u = new ArrayList<>();

    public C2598ak(C2620bf bfVar, C2865f fVar, Map<C2554a<?>, Boolean> map, C2772e eVar, C2554a.AbstractC2555a<? extends AbstractC3788e, C3783a> aVar, Lock lock, Context context) {
        this.f18934a = bfVar;
        this.f18951r = fVar;
        this.f18952s = map;
        this.f18937d = eVar;
        this.f18953t = aVar;
        this.f18935b = lock;
        this.f18936c = context;
    }

    /* renamed from: c */
    private static String m19726c(int i) {
        switch (i) {
            case 0:
                return "STEP_SERVICE_BINDINGS_AND_SIGN_IN";
            case 1:
                return "STEP_GETTING_REMOTE_SERVICE";
            default:
                return "UNKNOWN";
        }
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC2619be
    /* renamed from: c */
    public final void mo19660c() {
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC2619be
    @GuardedBy("mLock")
    /* renamed from: a */
    public final void mo19667a() {
        this.f18934a.f19010d.clear();
        this.f18946m = false;
        this.f18938e = null;
        this.f18940g = 0;
        this.f18945l = true;
        this.f18947n = false;
        this.f18949p = false;
        HashMap hashMap = new HashMap();
        boolean z = false;
        for (C2554a<?> aVar : this.f18952s.keySet()) {
            C2554a.AbstractC2566f fVar = this.f18934a.f19009c.get(aVar.m19857c());
            z |= aVar.m19859a().m19853a() == 1;
            boolean booleanValue = this.f18952s.get(aVar).booleanValue();
            if (fVar.mo15638d()) {
                this.f18946m = true;
                if (booleanValue) {
                    this.f18943j.add(aVar.m19857c());
                } else {
                    this.f18945l = false;
                }
            }
            hashMap.put(fVar, new C2600am(this, aVar, booleanValue));
        }
        if (z) {
            this.f18946m = false;
        }
        if (this.f18946m) {
            this.f18951r.m18930a(Integer.valueOf(System.identityHashCode(this.f18934a.f19012f)));
            C2607at atVar = new C2607at(this, null);
            C2554a.AbstractC2555a<? extends AbstractC3788e, C3783a> aVar2 = this.f18953t;
            Context context = this.f18936c;
            Looper c = this.f18934a.f19012f.mo19644c();
            C2865f fVar2 = this.f18951r;
            this.f18944k = (AbstractC3788e) aVar2.mo15645a(context, c, fVar2, fVar2.m18920k(), atVar, atVar);
        }
        this.f18941h = this.f18934a.f19009c.size();
        this.f18954u.add(C2623bi.m19650a().submit(new C2601an(this, hashMap)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    @GuardedBy("mLock")
    /* renamed from: d */
    public final boolean m19724d() {
        this.f18941h--;
        int i = this.f18941h;
        if (i > 0) {
            return false;
        }
        if (i < 0) {
            Log.w("GoogleApiClientConnecting", this.f18934a.f19012f.m19673o());
            Log.wtf("GoogleApiClientConnecting", "GoogleApiClient received too many callbacks for the given step. Clients may be in an unexpected state; GoogleApiClient will now disconnect.", new Exception());
            m19730b(new ConnectionResult(8, null));
            return false;
        }
        ConnectionResult connectionResult = this.f18938e;
        if (connectionResult == null) {
            return true;
        }
        this.f18934a.f19011e = this.f18939f;
        m19730b(connectionResult);
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @GuardedBy("mLock")
    /* renamed from: a */
    public final void m19733a(zaj zajVar) {
        if (m19731b(0)) {
            ConnectionResult a = zajVar.m15623a();
            if (a.m19899b()) {
                ResolveAccountResponse b = zajVar.m15622b();
                ConnectionResult b2 = b.m19068b();
                if (!b2.m19899b()) {
                    String valueOf = String.valueOf(b2);
                    StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 48);
                    sb.append("Sign-in succeeded with resolve account failure: ");
                    sb.append(valueOf);
                    Log.wtf("GoogleApiClientConnecting", sb.toString(), new Exception());
                    m19730b(b2);
                    return;
                }
                this.f18947n = true;
                this.f18948o = b.m19071a();
                this.f18949p = b.m19066c();
                this.f18950q = b.m19065d();
                m19722e();
            } else if (m19739a(a)) {
                m19718g();
                m19722e();
            } else {
                m19730b(a);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @GuardedBy("mLock")
    /* renamed from: e */
    public final void m19722e() {
        if (this.f18941h == 0) {
            if (!this.f18946m || this.f18947n) {
                ArrayList arrayList = new ArrayList();
                this.f18940g = 1;
                this.f18941h = this.f18934a.f19009c.size();
                for (C2554a.C2557c<?> cVar : this.f18934a.f19009c.keySet()) {
                    if (!this.f18934a.f19010d.containsKey(cVar)) {
                        arrayList.add(this.f18934a.f19009c.get(cVar));
                    } else if (m19724d()) {
                        m19720f();
                    }
                }
                if (!arrayList.isEmpty()) {
                    this.f18954u.add(C2623bi.m19650a().submit(new C2604aq(this, arrayList)));
                }
            }
        }
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC2619be
    @GuardedBy("mLock")
    /* renamed from: a */
    public final void mo19665a(Bundle bundle) {
        if (m19731b(1)) {
            if (bundle != null) {
                this.f18942i.putAll(bundle);
            }
            if (m19724d()) {
                m19720f();
            }
        }
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC2619be
    @GuardedBy("mLock")
    /* renamed from: a */
    public final void mo19664a(ConnectionResult connectionResult, C2554a<?> aVar, boolean z) {
        if (m19731b(1)) {
            m19729b(connectionResult, aVar, z);
            if (m19724d()) {
                m19720f();
            }
        }
    }

    @GuardedBy("mLock")
    /* renamed from: f */
    private final void m19720f() {
        this.f18934a.m19653e();
        C2623bi.m19650a().execute(new RunnableC2599al(this));
        AbstractC3788e eVar = this.f18944k;
        if (eVar != null) {
            if (this.f18949p) {
                eVar.mo15640a(this.f18948o, this.f18950q);
            }
            m19732a(false);
        }
        for (C2554a.C2557c<?> cVar : this.f18934a.f19010d.keySet()) {
            this.f18934a.f19009c.get(cVar).mo18690a();
        }
        this.f18934a.f19013g.mo19546a(this.f18942i.isEmpty() ? null : this.f18942i);
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC2619be
    /* renamed from: a */
    public final <A extends C2554a.AbstractC2556b, R extends AbstractC2736p, T extends C2669d.AbstractC2670a<R, A>> T mo19663a(T t) {
        this.f18934a.f19012f.f18974d.add(t);
        return t;
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC2619be
    /* renamed from: b */
    public final <A extends C2554a.AbstractC2556b, T extends C2669d.AbstractC2670a<? extends AbstractC2736p, A>> T mo19661b(T t) {
        throw new IllegalStateException("GoogleApiClient is not connected yet.");
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC2619be
    @GuardedBy("mLock")
    /* renamed from: b */
    public final boolean mo19662b() {
        m19716h();
        m19732a(true);
        this.f18934a.m19659a((ConnectionResult) null);
        return true;
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC2619be
    @GuardedBy("mLock")
    /* renamed from: a */
    public final void mo19666a(int i) {
        m19730b(new ConnectionResult(8, null));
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
    public final void m19729b(com.google.android.gms.common.ConnectionResult r5, com.google.android.gms.common.api.C2554a<?> r6, boolean r7) {
        /*
            r4 = this;
            com.google.android.gms.common.api.a$e r0 = r6.m19859a()
            int r0 = r0.m19853a()
            r1 = 0
            r2 = 1
            if (r7 == 0) goto L_0x0025
            boolean r7 = r5.m19902a()
            if (r7 == 0) goto L_0x0014
            r7 = 1
            goto L_0x0023
        L_0x0014:
            com.google.android.gms.common.e r7 = r4.f18937d
            int r3 = r5.m19898c()
            android.content.Intent r7 = r7.m19188c(r3)
            if (r7 == 0) goto L_0x0022
            r7 = 1
            goto L_0x0023
        L_0x0022:
            r7 = 0
        L_0x0023:
            if (r7 == 0) goto L_0x002e
        L_0x0025:
            com.google.android.gms.common.ConnectionResult r7 = r4.f18938e
            if (r7 == 0) goto L_0x002d
            int r7 = r4.f18939f
            if (r0 >= r7) goto L_0x002e
        L_0x002d:
            r1 = 1
        L_0x002e:
            if (r1 == 0) goto L_0x0034
            r4.f18938e = r5
            r4.f18939f = r0
        L_0x0034:
            com.google.android.gms.common.api.internal.bf r7 = r4.f18934a
            java.util.Map<com.google.android.gms.common.api.a$c<?>, com.google.android.gms.common.ConnectionResult> r7 = r7.f19010d
            com.google.android.gms.common.api.a$c r6 = r6.m19857c()
            r7.put(r6, r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.api.internal.C2598ak.m19729b(com.google.android.gms.common.ConnectionResult, com.google.android.gms.common.api.a, boolean):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    @GuardedBy("mLock")
    /* renamed from: g */
    public final void m19718g() {
        this.f18946m = false;
        this.f18934a.f19012f.f18976f = Collections.emptySet();
        for (C2554a.C2557c<?> cVar : this.f18943j) {
            if (!this.f18934a.f19010d.containsKey(cVar)) {
                this.f18934a.f19010d.put(cVar, new ConnectionResult(17, null));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @GuardedBy("mLock")
    /* renamed from: a */
    public final boolean m19739a(ConnectionResult connectionResult) {
        return this.f18945l && !connectionResult.m19902a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @GuardedBy("mLock")
    /* renamed from: b */
    public final void m19730b(ConnectionResult connectionResult) {
        m19716h();
        m19732a(!connectionResult.m19902a());
        this.f18934a.m19659a(connectionResult);
        this.f18934a.f19013g.mo19545a(connectionResult);
    }

    @GuardedBy("mLock")
    /* renamed from: a */
    private final void m19732a(boolean z) {
        AbstractC3788e eVar = this.f18944k;
        if (eVar != null) {
            if (eVar.m19847b() && z) {
                this.f18944k.mo15644C();
            }
            this.f18944k.mo18690a();
            if (this.f18951r.m18918m()) {
                this.f18944k = null;
            }
            this.f18948o = null;
        }
    }

    /* renamed from: h */
    private final void m19716h() {
        ArrayList<Future<?>> arrayList = this.f18954u;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Future<?> future = arrayList.get(i);
            i++;
            future.cancel(true);
        }
        this.f18954u.clear();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: i */
    public final Set<Scope> m19714i() {
        C2865f fVar = this.f18951r;
        if (fVar == null) {
            return Collections.emptySet();
        }
        HashSet hashSet = new HashSet(fVar.m18926e());
        Map<C2554a<?>, C2865f.C2867b> g = this.f18951r.m18924g();
        for (C2554a<?> aVar : g.keySet()) {
            if (!this.f18934a.f19010d.containsKey(aVar.m19857c())) {
                hashSet.addAll(g.get(aVar).f19555a);
            }
        }
        return hashSet;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @GuardedBy("mLock")
    /* renamed from: b */
    public final boolean m19731b(int i) {
        if (this.f18940g == i) {
            return true;
        }
        Log.w("GoogleApiClientConnecting", this.f18934a.f19012f.m19673o());
        String valueOf = String.valueOf(this);
        StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 23);
        sb.append("Unexpected callback in ");
        sb.append(valueOf);
        Log.w("GoogleApiClientConnecting", sb.toString());
        int i2 = this.f18941h;
        StringBuilder sb2 = new StringBuilder(33);
        sb2.append("mRemainingConnections=");
        sb2.append(i2);
        Log.w("GoogleApiClientConnecting", sb2.toString());
        String c = m19726c(this.f18940g);
        String c2 = m19726c(i);
        StringBuilder sb3 = new StringBuilder(String.valueOf(c).length() + 70 + String.valueOf(c2).length());
        sb3.append("GoogleApiClient connecting is in step ");
        sb3.append(c);
        sb3.append(" but received callback for step ");
        sb3.append(c2);
        Log.wtf("GoogleApiClientConnecting", sb3.toString(), new Exception());
        m19730b(new ConnectionResult(8, null));
        return false;
    }
}
