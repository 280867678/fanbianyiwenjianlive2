package com.google.android.gms.common.api.internal;

import android.app.Application;
import android.app.PendingIntent;
import android.content.Context;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import androidx.p013b.ArrayMap;
import androidx.p013b.ArraySet;
import androidx.work.PeriodicWorkRequest;
import androidx.work.WorkRequest;
import com.google.android.exoplayer2.DefaultRenderersFactory;
import com.google.android.gms.common.C3115d;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.api.AbstractC2944i;
import com.google.android.gms.common.api.AbstractC3099p;
import com.google.android.gms.common.api.C2917a;
import com.google.android.gms.common.api.C2941h;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.UnsupportedApiCallException;
import com.google.android.gms.common.api.internal.C3032d;
import com.google.android.gms.common.api.internal.C3068l;
import com.google.android.gms.common.internal.AbstractC3215e;
import com.google.android.gms.common.internal.AbstractC3242p;
import com.google.android.gms.common.internal.C3156aa;
import com.google.android.gms.common.internal.C3163ae;
import com.google.android.gms.common.internal.C3241o;
import com.google.android.gms.common.internal.C3262y;
import com.google.android.gms.common.util.C3315b;
import com.google.android.gms.common.util.C3335v;
import com.google.android.gms.internal.base.HandlerC3414o;
import com.google.android.gms.signin.AbstractC4151e;
import com.google.android.gms.tasks.AbstractC4189k;
import com.google.android.gms.tasks.C4190l;
import com.lzy.okgo.cache.CacheEntity;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import javax.annotation.concurrent.GuardedBy;

@KeepForSdk
/* renamed from: com.google.android.gms.common.api.internal.g */
/* loaded from: classes.dex */
public class C3058g implements Handler.Callback {

    /* renamed from: a */
    public static final Status f21204a = new Status(4, "Sign-out occurred while this API call was in progress.");

    /* renamed from: b */
    private static final Status f21205b = new Status(4, "The user must be signed in to make this API call.");

    /* renamed from: f */
    private static final Object f21206f = new Object();
    @GuardedBy("lock")

    /* renamed from: g */
    private static C3058g f21207g;

    /* renamed from: h */
    private final Context f21211h;

    /* renamed from: i */
    private final C3115d f21212i;

    /* renamed from: j */
    private final C3241o f21213j;

    /* renamed from: q */
    private final Handler f21220q;

    /* renamed from: c */
    private long f21208c = DefaultRenderersFactory.f15193a;

    /* renamed from: d */
    private long f21209d = 120000;

    /* renamed from: e */
    private long f21210e = WorkRequest.f10064e;

    /* renamed from: k */
    private final AtomicInteger f21214k = new AtomicInteger(1);

    /* renamed from: l */
    private final AtomicInteger f21215l = new AtomicInteger(0);

    /* renamed from: m */
    private final Map<C3031cz<?>, C3059a<?>> f21216m = new ConcurrentHashMap(5, 0.75f, 1);
    @GuardedBy("lock")

    /* renamed from: n */
    private C2955ae f21217n = null;
    @GuardedBy("lock")

    /* renamed from: o */
    private final Set<C3031cz<?>> f21218o = new ArraySet();

    /* renamed from: p */
    private final Set<C3031cz<?>> f21219p = new ArraySet();

    /* renamed from: a */
    public static C3058g m22083a(Context context) {
        C3058g gVar;
        synchronized (f21206f) {
            if (f21207g == null) {
                HandlerThread handlerThread = new HandlerThread("GoogleApiHandler", 9);
                handlerThread.start();
                f21207g = new C3058g(context.getApplicationContext(), handlerThread.getLooper(), C3115d.m21884a());
            }
            gVar = f21207g;
        }
        return gVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.gms.common.api.internal.g$b */
    /* loaded from: classes.dex */
    public static class C3060b {

        /* renamed from: a */
        private final C3031cz<?> f21234a;

        /* renamed from: b */
        private final Feature f21235b;

        private C3060b(C3031cz<?> czVar, Feature feature) {
            this.f21234a = czVar;
            this.f21235b = feature;
        }

        public final boolean equals(Object obj) {
            if (obj == null || !(obj instanceof C3060b)) {
                return false;
            }
            C3060b bVar = (C3060b) obj;
            return C3262y.m21261a(this.f21234a, bVar.f21234a) && C3262y.m21261a(this.f21235b, bVar.f21235b);
        }

        public final int hashCode() {
            return C3262y.m21260a(this.f21234a, this.f21235b);
        }

        public final String toString() {
            return C3262y.m21262a(this).m21259a(CacheEntity.KEY, this.f21234a).m21259a("feature", this.f21235b).toString();
        }

        /* synthetic */ C3060b(C3031cz czVar, Feature feature, C2987bj bjVar) {
            this(czVar, feature);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.gms.common.api.internal.g$c */
    /* loaded from: classes.dex */
    public class C3061c implements AbstractC3014ci, AbstractC3215e.AbstractC3218c {

        /* renamed from: b */
        private final C2917a.AbstractC2929f f21237b;

        /* renamed from: c */
        private final C3031cz<?> f21238c;

        /* renamed from: d */
        private AbstractC3242p f21239d = null;

        /* renamed from: e */
        private Set<Scope> f21240e = null;

        /* renamed from: f */
        private boolean f21241f = false;

        public C3061c(C2917a.AbstractC2929f fVar, C3031cz<?> czVar) {
            this.f21237b = fVar;
            this.f21238c = czVar;
        }

        @Override // com.google.android.gms.common.internal.AbstractC3215e.AbstractC3218c
        /* renamed from: a */
        public final void mo21529a(@NonNull ConnectionResult connectionResult) {
            C3058g.this.f21220q.post(new RunnableC2993bp(this, connectionResult));
        }

        @Override // com.google.android.gms.common.api.internal.AbstractC3014ci
        @WorkerThread
        /* renamed from: b */
        public final void mo22007b(ConnectionResult connectionResult) {
            ((C3059a) C3058g.this.f21216m.get(this.f21238c)).m22038b(connectionResult);
        }

        @Override // com.google.android.gms.common.api.internal.AbstractC3014ci
        @WorkerThread
        /* renamed from: a */
        public final void mo22008a(AbstractC3242p pVar, Set<Scope> set) {
            if (pVar == null || set == null) {
                Log.wtf("GoogleApiManager", "Received null response from onSignInSuccess", new Exception());
                mo22007b(new ConnectionResult(4));
                return;
            }
            this.f21239d = pVar;
            this.f21240e = set;
            m22011a();
        }

        /* JADX INFO: Access modifiers changed from: private */
        @WorkerThread
        /* renamed from: a */
        public final void m22011a() {
            AbstractC3242p pVar;
            if (this.f21241f && (pVar = this.f21239d) != null) {
                this.f21237b.m22434a(pVar, this.f21240e);
            }
        }
    }

    /* renamed from: a */
    public static C3058g m22084a() {
        C3058g gVar;
        synchronized (f21206f) {
            C3156aa.m21634a(f21207g, "Must guarantee manager is non-null before using getInstance");
            gVar = f21207g;
        }
        return gVar;
    }

    @KeepForSdk
    /* renamed from: b */
    public static void m22072b() {
        synchronized (f21206f) {
            if (f21207g != null) {
                C3058g gVar = f21207g;
                gVar.f21215l.incrementAndGet();
                gVar.f21220q.sendMessageAtFrontOfQueue(gVar.f21220q.obtainMessage(10));
            }
        }
    }

    /* renamed from: com.google.android.gms.common.api.internal.g$a */
    /* loaded from: classes.dex */
    public class C3059a<O extends C2917a.AbstractC2921d> implements AbstractC2944i.AbstractC2946b, AbstractC2944i.AbstractC2947c, AbstractC3044di {

        /* renamed from: e */
        private final C2917a.AbstractC2929f f21223e;

        /* renamed from: f */
        private final C2917a.AbstractC2919b f21224f;

        /* renamed from: g */
        private final C3031cz<O> f21225g;

        /* renamed from: h */
        private final C2952ab f21226h;

        /* renamed from: k */
        private final int f21229k;

        /* renamed from: l */
        private final BinderC3011cf f21230l;

        /* renamed from: m */
        private boolean f21231m;

        /* renamed from: d */
        private final Queue<AbstractC2978ba> f21222d = new LinkedList();

        /* renamed from: i */
        private final Set<C3037db> f21227i = new HashSet();

        /* renamed from: j */
        private final Map<C3068l.C3069a<?>, C3000bw> f21228j = new HashMap();

        /* renamed from: n */
        private final List<C3060b> f21232n = new ArrayList();

        /* renamed from: o */
        private ConnectionResult f21233o = null;

        @WorkerThread
        public C3059a(C2941h<O> hVar) {
            this.f21223e = hVar.mo22128a(C3058g.this.f21220q.getLooper(), this);
            C2917a.AbstractC2929f fVar = this.f21223e;
            if (fVar instanceof C3163ae) {
                this.f21224f = ((C3163ae) fVar).m21620C();
            } else {
                this.f21224f = fVar;
            }
            this.f21225g = hVar.m22388d();
            this.f21226h = new C2952ab();
            this.f21229k = hVar.m22387e();
            if (this.f21223e.mo18223d()) {
                this.f21230l = hVar.mo22129a(C3058g.this.f21211h, C3058g.this.f21220q);
            } else {
                this.f21230l = null;
            }
        }

        @Override // com.google.android.gms.common.api.AbstractC2944i.AbstractC2946b
        /* renamed from: a */
        public final void mo22051a(@Nullable Bundle bundle) {
            if (Looper.myLooper() == C3058g.this.f21220q.getLooper()) {
                m22018n();
            } else {
                C3058g.this.f21220q.post(new RunnableC2988bk(this));
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        @WorkerThread
        /* renamed from: n */
        public final void m22018n() {
            m22029d();
            m22028d(ConnectionResult.f20807w);
            m22015q();
            Iterator<C3000bw> it = this.f21228j.values().iterator();
            while (it.hasNext()) {
                C3000bw next = it.next();
                if (m22040a(next.f21067a.m21975c()) != null) {
                    it.remove();
                } else {
                    try {
                        next.f21067a.mo21977a(this.f21224f, new C4190l<>());
                    } catch (DeadObjectException unused) {
                        mo22052a(1);
                        this.f21223e.mo21275a();
                    } catch (RemoteException unused2) {
                        it.remove();
                    }
                }
            }
            m22016p();
            m22014r();
        }

        @Override // com.google.android.gms.common.api.AbstractC2944i.AbstractC2946b
        /* renamed from: a */
        public final void mo22052a(int i) {
            if (Looper.myLooper() == C3058g.this.f21220q.getLooper()) {
                m22017o();
            } else {
                C3058g.this.f21220q.post(new RunnableC2989bl(this));
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        @WorkerThread
        /* renamed from: o */
        public final void m22017o() {
            m22029d();
            this.f21231m = true;
            this.f21226h.m22333c();
            C3058g.this.f21220q.sendMessageDelayed(Message.obtain(C3058g.this.f21220q, 9, this.f21225g), C3058g.this.f21208c);
            C3058g.this.f21220q.sendMessageDelayed(Message.obtain(C3058g.this.f21220q, 11, this.f21225g), C3058g.this.f21209d);
            C3058g.this.f21213j.m21424a();
        }

        @WorkerThread
        /* renamed from: b */
        public final void m22038b(@NonNull ConnectionResult connectionResult) {
            C3156aa.m21637a(C3058g.this.f21220q);
            this.f21223e.mo21275a();
            mo22050a(connectionResult);
        }

        @WorkerThread
        /* renamed from: c */
        private final boolean m22032c(@NonNull ConnectionResult connectionResult) {
            synchronized (C3058g.f21206f) {
                if (C3058g.this.f21217n == null || !C3058g.this.f21218o.contains(this.f21225g)) {
                    return false;
                }
                C3058g.this.f21217n.m22161b(connectionResult, this.f21229k);
                return true;
            }
        }

        @Override // com.google.android.gms.common.api.internal.AbstractC3044di
        /* renamed from: a */
        public final void mo22049a(ConnectionResult connectionResult, C2917a<?> aVar, boolean z) {
            if (Looper.myLooper() == C3058g.this.f21220q.getLooper()) {
                mo22050a(connectionResult);
            } else {
                C3058g.this.f21220q.post(new RunnableC2990bm(this, connectionResult));
            }
        }

        @Override // com.google.android.gms.common.api.AbstractC2944i.AbstractC2947c
        @WorkerThread
        /* renamed from: a */
        public final void mo22050a(@NonNull ConnectionResult connectionResult) {
            C3156aa.m21637a(C3058g.this.f21220q);
            BinderC3011cf cfVar = this.f21230l;
            if (cfVar != null) {
                cfVar.m22213b();
            }
            m22029d();
            C3058g.this.f21213j.m21424a();
            m22028d(connectionResult);
            if (connectionResult.m22483c() == 4) {
                m22048a(C3058g.f21205b);
            } else if (this.f21222d.isEmpty()) {
                this.f21233o = connectionResult;
            } else if (!m22032c(connectionResult) && !C3058g.this.m22082a(connectionResult, this.f21229k)) {
                if (connectionResult.m22483c() == 18) {
                    this.f21231m = true;
                }
                if (this.f21231m) {
                    C3058g.this.f21220q.sendMessageDelayed(Message.obtain(C3058g.this.f21220q, 9, this.f21225g), C3058g.this.f21208c);
                    return;
                }
                String a = this.f21225g.m22185a();
                StringBuilder sb = new StringBuilder(String.valueOf(a).length() + 38);
                sb.append("API: ");
                sb.append(a);
                sb.append(" is not available on this device.");
                m22048a(new Status(17, sb.toString()));
            }
        }

        @WorkerThread
        /* renamed from: p */
        private final void m22016p() {
            ArrayList arrayList = new ArrayList(this.f21222d);
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                AbstractC2978ba baVar = (AbstractC2978ba) obj;
                if (!this.f21223e.m22432b()) {
                    return;
                }
                if (m22037b(baVar)) {
                    this.f21222d.remove(baVar);
                }
            }
        }

        @WorkerThread
        /* renamed from: a */
        public final void m22047a(AbstractC2978ba baVar) {
            C3156aa.m21637a(C3058g.this.f21220q);
            if (!this.f21223e.m22432b()) {
                this.f21222d.add(baVar);
                ConnectionResult connectionResult = this.f21233o;
                if (connectionResult == null || !connectionResult.m22487a()) {
                    m22023i();
                } else {
                    mo22050a(this.f21233o);
                }
            } else if (m22037b(baVar)) {
                m22014r();
            } else {
                this.f21222d.add(baVar);
            }
        }

        @WorkerThread
        /* renamed from: a */
        public final void m22053a() {
            C3156aa.m21637a(C3058g.this.f21220q);
            m22048a(C3058g.f21204a);
            this.f21226h.m22335b();
            for (C3068l.C3069a aVar : (C3068l.C3069a[]) this.f21228j.keySet().toArray(new C3068l.C3069a[this.f21228j.size()])) {
                m22047a(new C3030cy(aVar, new C4190l()));
            }
            m22028d(new ConnectionResult(4));
            if (this.f21223e.m22432b()) {
                this.f21223e.m22435a(new C2991bn(this));
            }
        }

        /* renamed from: b */
        public final C2917a.AbstractC2929f m22039b() {
            return this.f21223e;
        }

        /* renamed from: c */
        public final Map<C3068l.C3069a<?>, C3000bw> m22033c() {
            return this.f21228j;
        }

        @WorkerThread
        /* renamed from: d */
        public final void m22029d() {
            C3156aa.m21637a(C3058g.this.f21220q);
            this.f21233o = null;
        }

        @WorkerThread
        /* renamed from: e */
        public final ConnectionResult m22027e() {
            C3156aa.m21637a(C3058g.this.f21220q);
            return this.f21233o;
        }

        @WorkerThread
        /* renamed from: b */
        private final boolean m22037b(AbstractC2978ba baVar) {
            if (!(baVar instanceof AbstractC3006ca)) {
                m22031c(baVar);
                return true;
            }
            AbstractC3006ca caVar = (AbstractC3006ca) baVar;
            Feature a = m22040a(caVar.mo22188b((C3059a<?>) this));
            if (a == null) {
                m22031c(baVar);
                return true;
            } else if (caVar.mo22187c(this)) {
                C3060b bVar = new C3060b(this.f21225g, a, null);
                int indexOf = this.f21232n.indexOf(bVar);
                if (indexOf >= 0) {
                    C3060b bVar2 = this.f21232n.get(indexOf);
                    C3058g.this.f21220q.removeMessages(15, bVar2);
                    C3058g.this.f21220q.sendMessageDelayed(Message.obtain(C3058g.this.f21220q, 15, bVar2), C3058g.this.f21208c);
                    return false;
                }
                this.f21232n.add(bVar);
                C3058g.this.f21220q.sendMessageDelayed(Message.obtain(C3058g.this.f21220q, 15, bVar), C3058g.this.f21208c);
                C3058g.this.f21220q.sendMessageDelayed(Message.obtain(C3058g.this.f21220q, 16, bVar), C3058g.this.f21209d);
                ConnectionResult connectionResult = new ConnectionResult(2, null);
                if (m22032c(connectionResult)) {
                    return false;
                }
                C3058g.this.m22082a(connectionResult, this.f21229k);
                return false;
            } else {
                caVar.mo22189a(new UnsupportedApiCallException(a));
                return false;
            }
        }

        @WorkerThread
        /* renamed from: c */
        private final void m22031c(AbstractC2978ba baVar) {
            baVar.mo22190a(this.f21226h, m22021k());
            try {
                baVar.mo22192a((C3059a<?>) this);
            } catch (DeadObjectException unused) {
                mo22052a(1);
                this.f21223e.mo21275a();
            }
        }

        @WorkerThread
        /* renamed from: a */
        public final void m22048a(Status status) {
            C3156aa.m21637a(C3058g.this.f21220q);
            for (AbstractC2978ba baVar : this.f21222d) {
                baVar.mo22191a(status);
            }
            this.f21222d.clear();
        }

        @WorkerThread
        /* renamed from: f */
        public final void m22026f() {
            C3156aa.m21637a(C3058g.this.f21220q);
            if (this.f21231m) {
                m22023i();
            }
        }

        @WorkerThread
        /* renamed from: q */
        private final void m22015q() {
            if (this.f21231m) {
                C3058g.this.f21220q.removeMessages(11, this.f21225g);
                C3058g.this.f21220q.removeMessages(9, this.f21225g);
                this.f21231m = false;
            }
        }

        @WorkerThread
        /* renamed from: g */
        public final void m22025g() {
            Status status;
            C3156aa.m21637a(C3058g.this.f21220q);
            if (this.f21231m) {
                m22015q();
                if (C3058g.this.f21212i.mo21783a(C3058g.this.f21211h) == 18) {
                    status = new Status(8, "Connection timed out while waiting for Google Play services update to complete.");
                } else {
                    status = new Status(8, "API failed to connect while resuming due to an unknown error.");
                }
                m22048a(status);
                this.f21223e.mo21275a();
            }
        }

        /* renamed from: r */
        private final void m22014r() {
            C3058g.this.f21220q.removeMessages(12, this.f21225g);
            C3058g.this.f21220q.sendMessageDelayed(C3058g.this.f21220q.obtainMessage(12, this.f21225g), C3058g.this.f21210e);
        }

        @WorkerThread
        /* renamed from: h */
        public final boolean m22024h() {
            return m22041a(true);
        }

        /* JADX INFO: Access modifiers changed from: private */
        @WorkerThread
        /* renamed from: a */
        public final boolean m22041a(boolean z) {
            C3156aa.m21637a(C3058g.this.f21220q);
            if (!this.f21223e.m22432b() || this.f21228j.size() != 0) {
                return false;
            }
            if (this.f21226h.m22340a()) {
                if (z) {
                    m22014r();
                }
                return false;
            }
            this.f21223e.mo21275a();
            return true;
        }

        @WorkerThread
        /* renamed from: i */
        public final void m22023i() {
            C3156aa.m21637a(C3058g.this.f21220q);
            if (!this.f21223e.m22432b() && !this.f21223e.m22431c()) {
                int a = C3058g.this.f21213j.m21423a(C3058g.this.f21211h, this.f21223e);
                if (a != 0) {
                    mo22050a(new ConnectionResult(a, null));
                    return;
                }
                C3061c cVar = new C3061c(this.f21223e, this.f21225g);
                if (this.f21223e.mo18223d()) {
                    this.f21230l.m22214a(cVar);
                }
                this.f21223e.m22436a(cVar);
            }
        }

        @WorkerThread
        /* renamed from: a */
        public final void m22046a(C3037db dbVar) {
            C3156aa.m21637a(C3058g.this.f21220q);
            this.f21227i.add(dbVar);
        }

        @WorkerThread
        /* renamed from: d */
        private final void m22028d(ConnectionResult connectionResult) {
            for (C3037db dbVar : this.f21227i) {
                String str = null;
                if (C3262y.m21261a(connectionResult, ConnectionResult.f20807w)) {
                    str = this.f21223e.m22425k();
                }
                dbVar.m22169a(this.f21225g, connectionResult, str);
            }
            this.f21227i.clear();
        }

        /* renamed from: j */
        final boolean m22022j() {
            return this.f21223e.m22432b();
        }

        /* renamed from: k */
        public final boolean m22021k() {
            return this.f21223e.mo18223d();
        }

        /* renamed from: l */
        public final int m22020l() {
            return this.f21229k;
        }

        /* renamed from: m */
        final AbstractC4151e m22019m() {
            BinderC3011cf cfVar = this.f21230l;
            if (cfVar == null) {
                return null;
            }
            return cfVar.m22217a();
        }

        @Nullable
        @WorkerThread
        /* renamed from: a */
        private final Feature m22040a(@Nullable Feature[] featureArr) {
            if (featureArr == null || featureArr.length == 0) {
                return null;
            }
            Feature[] m = this.f21223e.m22424m();
            if (m == null) {
                m = new Feature[0];
            }
            ArrayMap aVar = new ArrayMap(m.length);
            for (Feature feature : m) {
                aVar.put(feature.m22478a(), Long.valueOf(feature.m22477b()));
            }
            for (Feature feature2 : featureArr) {
                if (!aVar.containsKey(feature2.m22478a()) || ((Long) aVar.get(feature2.m22478a())).longValue() < feature2.m22477b()) {
                    return feature2;
                }
            }
            return null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        @WorkerThread
        /* renamed from: a */
        public final void m22042a(C3060b bVar) {
            if (!this.f21232n.contains(bVar) || this.f21231m) {
                return;
            }
            if (!this.f21223e.m22432b()) {
                m22023i();
            } else {
                m22016p();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        @WorkerThread
        /* renamed from: b */
        public final void m22034b(C3060b bVar) {
            Feature[] b;
            if (this.f21232n.remove(bVar)) {
                C3058g.this.f21220q.removeMessages(15, bVar);
                C3058g.this.f21220q.removeMessages(16, bVar);
                Feature feature = bVar.f21235b;
                ArrayList arrayList = new ArrayList(this.f21222d.size());
                for (AbstractC2978ba baVar : this.f21222d) {
                    if ((baVar instanceof AbstractC3006ca) && (b = ((AbstractC3006ca) baVar).mo22188b((C3059a<?>) this)) != null && C3315b.m21064a(b, feature)) {
                        arrayList.add(baVar);
                    }
                }
                ArrayList arrayList2 = arrayList;
                int size = arrayList2.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList2.get(i);
                    i++;
                    AbstractC2978ba baVar2 = (AbstractC2978ba) obj;
                    this.f21222d.remove(baVar2);
                    baVar2.mo22189a(new UnsupportedApiCallException(feature));
                }
            }
        }
    }

    @KeepForSdk
    private C3058g(Context context, Looper looper, C3115d dVar) {
        this.f21211h = context;
        this.f21220q = new HandlerC3414o(looper, this);
        this.f21212i = dVar;
        this.f21213j = new C3241o(dVar);
        Handler handler = this.f21220q;
        handler.sendMessage(handler.obtainMessage(6));
    }

    /* renamed from: c */
    public final int m22067c() {
        return this.f21214k.getAndIncrement();
    }

    /* renamed from: a */
    public final void m22081a(C2941h<?> hVar) {
        Handler handler = this.f21220q;
        handler.sendMessage(handler.obtainMessage(7, hVar));
    }

    @WorkerThread
    /* renamed from: c */
    private final void m22066c(C2941h<?> hVar) {
        C3031cz<?> d = hVar.m22388d();
        C3059a<?> aVar = this.f21216m.get(d);
        if (aVar == null) {
            aVar = new C3059a<>(hVar);
            this.f21216m.put(d, aVar);
        }
        if (aVar.m22021k()) {
            this.f21219p.add(d);
        }
        aVar.m22023i();
    }

    /* renamed from: a */
    public final void m22076a(@NonNull C2955ae aeVar) {
        synchronized (f21206f) {
            if (this.f21217n != aeVar) {
                this.f21217n = aeVar;
                this.f21218o.clear();
            }
            this.f21218o.addAll(aeVar.m22330g());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public final void m22069b(@NonNull C2955ae aeVar) {
        synchronized (f21206f) {
            if (this.f21217n == aeVar) {
                this.f21217n = null;
                this.f21218o.clear();
            }
        }
    }

    /* renamed from: a */
    public final AbstractC4189k<Map<C3031cz<?>, String>> m22073a(Iterable<? extends C2941h<?>> iterable) {
        C3037db dbVar = new C3037db(iterable);
        Handler handler = this.f21220q;
        handler.sendMessage(handler.obtainMessage(2, dbVar));
        return dbVar.m22168b();
    }

    /* renamed from: d */
    public final void m22064d() {
        Handler handler = this.f21220q;
        handler.sendMessage(handler.obtainMessage(3));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public final void m22062e() {
        this.f21215l.incrementAndGet();
        Handler handler = this.f21220q;
        handler.sendMessage(handler.obtainMessage(10));
    }

    /* renamed from: b */
    public final AbstractC4189k<Boolean> m22070b(C2941h<?> hVar) {
        C2956af afVar = new C2956af(hVar.m22388d());
        Handler handler = this.f21220q;
        handler.sendMessage(handler.obtainMessage(14, afVar));
        return afVar.m22327b().m18152a();
    }

    /* renamed from: a */
    public final <O extends C2917a.AbstractC2921d> void m22080a(C2941h<O> hVar, int i, C3032d.AbstractC3033a<? extends AbstractC3099p, C2917a.AbstractC2919b> aVar) {
        C3027cv cvVar = new C3027cv(i, aVar);
        Handler handler = this.f21220q;
        handler.sendMessage(handler.obtainMessage(4, new C2999bv(cvVar, this.f21215l.get(), hVar)));
    }

    /* renamed from: a */
    public final <O extends C2917a.AbstractC2921d, ResultT> void m22079a(C2941h<O> hVar, int i, AbstractC3083w<C2917a.AbstractC2919b, ResultT> wVar, C4190l<ResultT> lVar, AbstractC3081u uVar) {
        C3029cx cxVar = new C3029cx(i, wVar, lVar, uVar);
        Handler handler = this.f21220q;
        handler.sendMessage(handler.obtainMessage(4, new C2999bv(cxVar, this.f21215l.get(), hVar)));
    }

    /* renamed from: a */
    public final <O extends C2917a.AbstractC2921d> AbstractC4189k<Void> m22077a(@NonNull C2941h<O> hVar, @NonNull AbstractC3075p<C2917a.AbstractC2919b, ?> pVar, @NonNull AbstractC3086y<C2917a.AbstractC2919b, ?> yVar) {
        C4190l lVar = new C4190l();
        C3028cw cwVar = new C3028cw(new C3000bw(pVar, yVar), lVar);
        Handler handler = this.f21220q;
        handler.sendMessage(handler.obtainMessage(8, new C2999bv(cwVar, this.f21215l.get(), hVar)));
        return lVar.m18152a();
    }

    /* renamed from: a */
    public final <O extends C2917a.AbstractC2921d> AbstractC4189k<Boolean> m22078a(@NonNull C2941h<O> hVar, @NonNull C3068l.C3069a<?> aVar) {
        C4190l lVar = new C4190l();
        C3030cy cyVar = new C3030cy(aVar, lVar);
        Handler handler = this.f21220q;
        handler.sendMessage(handler.obtainMessage(13, new C2999bv(cyVar, this.f21215l.get(), hVar)));
        return lVar.m18152a();
    }

    @Override // android.os.Handler.Callback
    @WorkerThread
    public boolean handleMessage(Message message) {
        C3059a<?> aVar;
        int i = message.what;
        long j = PeriodicWorkRequest.f10055b;
        switch (i) {
            case 1:
                if (((Boolean) message.obj).booleanValue()) {
                    j = WorkRequest.f10064e;
                }
                this.f21210e = j;
                this.f21220q.removeMessages(12);
                for (C3031cz<?> czVar : this.f21216m.keySet()) {
                    Handler handler = this.f21220q;
                    handler.sendMessageDelayed(handler.obtainMessage(12, czVar), this.f21210e);
                }
                break;
            case 2:
                C3037db dbVar = (C3037db) message.obj;
                Iterator<C3031cz<?>> it = dbVar.m22170a().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    } else {
                        C3031cz<?> next = it.next();
                        C3059a<?> aVar2 = this.f21216m.get(next);
                        if (aVar2 == null) {
                            dbVar.m22169a(next, new ConnectionResult(13), null);
                            break;
                        } else if (aVar2.m22022j()) {
                            dbVar.m22169a(next, ConnectionResult.f20807w, aVar2.m22039b().m22425k());
                        } else if (aVar2.m22027e() != null) {
                            dbVar.m22169a(next, aVar2.m22027e(), null);
                        } else {
                            aVar2.m22046a(dbVar);
                            aVar2.m22023i();
                        }
                    }
                }
            case 3:
                for (C3059a<?> aVar3 : this.f21216m.values()) {
                    aVar3.m22029d();
                    aVar3.m22023i();
                }
                break;
            case 4:
            case 8:
            case 13:
                C2999bv bvVar = (C2999bv) message.obj;
                C3059a<?> aVar4 = this.f21216m.get(bvVar.f21066c.m22388d());
                if (aVar4 == null) {
                    m22066c(bvVar.f21066c);
                    aVar4 = this.f21216m.get(bvVar.f21066c.m22388d());
                }
                if (!aVar4.m22021k() || this.f21215l.get() == bvVar.f21065b) {
                    aVar4.m22047a(bvVar.f21064a);
                    break;
                } else {
                    bvVar.f21064a.mo22191a(f21204a);
                    aVar4.m22053a();
                    break;
                }
                break;
            case 5:
                int i2 = message.arg1;
                ConnectionResult connectionResult = (ConnectionResult) message.obj;
                Iterator<C3059a<?>> it2 = this.f21216m.values().iterator();
                while (true) {
                    if (it2.hasNext()) {
                        aVar = it2.next();
                        if (aVar.m22020l() == i2) {
                        }
                    } else {
                        aVar = null;
                    }
                }
                if (aVar != null) {
                    String b = this.f21212i.mo21777b(connectionResult.m22483c());
                    String e = connectionResult.m22481e();
                    StringBuilder sb = new StringBuilder(String.valueOf(b).length() + 69 + String.valueOf(e).length());
                    sb.append("Error resolution was canceled by the user, original error message: ");
                    sb.append(b);
                    sb.append(": ");
                    sb.append(e);
                    aVar.m22048a(new Status(17, sb.toString()));
                    break;
                } else {
                    StringBuilder sb2 = new StringBuilder(76);
                    sb2.append("Could not find API instance ");
                    sb2.append(i2);
                    sb2.append(" while trying to fail enqueued calls.");
                    Log.wtf("GoogleApiManager", sb2.toString(), new Exception());
                    break;
                }
            case 6:
                if (C3335v.m20992c() && (this.f21211h.getApplicationContext() instanceof Application)) {
                    ComponentCallbacks2C3004c.m22224a((Application) this.f21211h.getApplicationContext());
                    ComponentCallbacks2C3004c.m22225a().m22223a(new C2987bj(this));
                    if (!ComponentCallbacks2C3004c.m22225a().m22222a(true)) {
                        this.f21210e = PeriodicWorkRequest.f10055b;
                        break;
                    }
                }
                break;
            case 7:
                m22066c((C2941h) message.obj);
                break;
            case 9:
                if (this.f21216m.containsKey(message.obj)) {
                    this.f21216m.get(message.obj).m22026f();
                    break;
                }
                break;
            case 10:
                for (C3031cz<?> czVar2 : this.f21219p) {
                    this.f21216m.remove(czVar2).m22053a();
                }
                this.f21219p.clear();
                break;
            case 11:
                if (this.f21216m.containsKey(message.obj)) {
                    this.f21216m.get(message.obj).m22025g();
                    break;
                }
                break;
            case 12:
                if (this.f21216m.containsKey(message.obj)) {
                    this.f21216m.get(message.obj).m22024h();
                    break;
                }
                break;
            case 14:
                C2956af afVar = (C2956af) message.obj;
                C3031cz<?> a = afVar.m22328a();
                if (!this.f21216m.containsKey(a)) {
                    afVar.m22327b().m18149a((C4190l<Boolean>) false);
                    break;
                } else {
                    afVar.m22327b().m18149a((C4190l<Boolean>) Boolean.valueOf(this.f21216m.get(a).m22041a(false)));
                    break;
                }
            case 15:
                C3060b bVar = (C3060b) message.obj;
                if (this.f21216m.containsKey(bVar.f21234a)) {
                    this.f21216m.get(bVar.f21234a).m22042a(bVar);
                    break;
                }
                break;
            case 16:
                C3060b bVar2 = (C3060b) message.obj;
                if (this.f21216m.containsKey(bVar2.f21234a)) {
                    this.f21216m.get(bVar2.f21234a).m22034b(bVar2);
                    break;
                }
                break;
            default:
                int i3 = message.what;
                StringBuilder sb3 = new StringBuilder(31);
                sb3.append("Unknown message id: ");
                sb3.append(i3);
                Log.w("GoogleApiManager", sb3.toString());
                return false;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final PendingIntent m22075a(C3031cz<?> czVar, int i) {
        AbstractC4151e m;
        C3059a<?> aVar = this.f21216m.get(czVar);
        if (aVar == null || (m = aVar.m22019m()) == null) {
            return null;
        }
        return PendingIntent.getActivity(this.f21211h, i, m.m22427h(), 134217728);
    }

    /* renamed from: a */
    final boolean m22082a(ConnectionResult connectionResult, int i) {
        return this.f21212i.m21873a(this.f21211h, connectionResult, i);
    }

    /* renamed from: b */
    public final void m22071b(ConnectionResult connectionResult, int i) {
        if (!m22082a(connectionResult, i)) {
            Handler handler = this.f21220q;
            handler.sendMessage(handler.obtainMessage(5, i, 0, connectionResult));
        }
    }
}
