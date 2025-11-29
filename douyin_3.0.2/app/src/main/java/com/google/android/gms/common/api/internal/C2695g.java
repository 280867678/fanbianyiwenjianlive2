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
import com.google.android.gms.common.C2752d;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.api.AbstractC2581i;
import com.google.android.gms.common.api.AbstractC2736p;
import com.google.android.gms.common.api.C2554a;
import com.google.android.gms.common.api.C2578h;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.UnsupportedApiCallException;
import com.google.android.gms.common.api.internal.C2669d;
import com.google.android.gms.common.api.internal.C2705l;
import com.google.android.gms.common.internal.AbstractC2852e;
import com.google.android.gms.common.internal.AbstractC2879p;
import com.google.android.gms.common.internal.C2793aa;
import com.google.android.gms.common.internal.C2800ae;
import com.google.android.gms.common.internal.C2878o;
import com.google.android.gms.common.internal.C2899y;
import com.google.android.gms.common.util.C2952b;
import com.google.android.gms.common.util.C2972v;
import com.google.android.gms.internal.base.HandlerC3051o;
import com.google.android.gms.signin.AbstractC3788e;
import com.google.android.gms.tasks.AbstractC3826k;
import com.google.android.gms.tasks.C3827l;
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
public class C2695g implements Handler.Callback {

    /* renamed from: a */
    public static final Status f19178a = new Status(4, "Sign-out occurred while this API call was in progress.");

    /* renamed from: b */
    private static final Status f19179b = new Status(4, "The user must be signed in to make this API call.");

    /* renamed from: f */
    private static final Object f19180f = new Object();
    @GuardedBy("lock")

    /* renamed from: g */
    private static C2695g f19181g;

    /* renamed from: h */
    private final Context f19185h;

    /* renamed from: i */
    private final C2752d f19186i;

    /* renamed from: j */
    private final C2878o f19187j;

    /* renamed from: q */
    private final Handler f19194q;

    /* renamed from: c */
    private long f19182c = DefaultRenderersFactory.f13167a;

    /* renamed from: d */
    private long f19183d = 120000;

    /* renamed from: e */
    private long f19184e = WorkRequest.f8541e;

    /* renamed from: k */
    private final AtomicInteger f19188k = new AtomicInteger(1);

    /* renamed from: l */
    private final AtomicInteger f19189l = new AtomicInteger(0);

    /* renamed from: m */
    private final Map<C2668cz<?>, C2696a<?>> f19190m = new ConcurrentHashMap(5, 0.75f, 1);
    @GuardedBy("lock")

    /* renamed from: n */
    private C2592ae f19191n = null;
    @GuardedBy("lock")

    /* renamed from: o */
    private final Set<C2668cz<?>> f19192o = new ArraySet();

    /* renamed from: p */
    private final Set<C2668cz<?>> f19193p = new ArraySet();

    /* renamed from: a */
    public static C2695g m19498a(Context context) {
        C2695g gVar;
        synchronized (f19180f) {
            if (f19181g == null) {
                HandlerThread handlerThread = new HandlerThread("GoogleApiHandler", 9);
                handlerThread.start();
                f19181g = new C2695g(context.getApplicationContext(), handlerThread.getLooper(), C2752d.m19299a());
            }
            gVar = f19181g;
        }
        return gVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.gms.common.api.internal.g$b */
    /* loaded from: classes.dex */
    public static class C2697b {

        /* renamed from: a */
        private final C2668cz<?> f19208a;

        /* renamed from: b */
        private final Feature f19209b;

        private C2697b(C2668cz<?> czVar, Feature feature) {
            this.f19208a = czVar;
            this.f19209b = feature;
        }

        public final boolean equals(Object obj) {
            if (obj == null || !(obj instanceof C2697b)) {
                return false;
            }
            C2697b bVar = (C2697b) obj;
            return C2899y.m18676a(this.f19208a, bVar.f19208a) && C2899y.m18676a(this.f19209b, bVar.f19209b);
        }

        public final int hashCode() {
            return C2899y.m18675a(this.f19208a, this.f19209b);
        }

        public final String toString() {
            return C2899y.m18677a(this).m18674a(CacheEntity.KEY, this.f19208a).m18674a("feature", this.f19209b).toString();
        }

        /* synthetic */ C2697b(C2668cz czVar, Feature feature, C2624bj bjVar) {
            this(czVar, feature);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.gms.common.api.internal.g$c */
    /* loaded from: classes.dex */
    public class C2698c implements AbstractC2651ci, AbstractC2852e.AbstractC2855c {

        /* renamed from: b */
        private final C2554a.AbstractC2566f f19211b;

        /* renamed from: c */
        private final C2668cz<?> f19212c;

        /* renamed from: d */
        private AbstractC2879p f19213d = null;

        /* renamed from: e */
        private Set<Scope> f19214e = null;

        /* renamed from: f */
        private boolean f19215f = false;

        public C2698c(C2554a.AbstractC2566f fVar, C2668cz<?> czVar) {
            this.f19211b = fVar;
            this.f19212c = czVar;
        }

        @Override // com.google.android.gms.common.internal.AbstractC2852e.AbstractC2855c
        /* renamed from: a */
        public final void mo18944a(@NonNull ConnectionResult connectionResult) {
            C2695g.this.f19194q.post(new RunnableC2630bp(this, connectionResult));
        }

        @Override // com.google.android.gms.common.api.internal.AbstractC2651ci
        @WorkerThread
        /* renamed from: b */
        public final void mo19422b(ConnectionResult connectionResult) {
            ((C2696a) C2695g.this.f19190m.get(this.f19212c)).m19453b(connectionResult);
        }

        @Override // com.google.android.gms.common.api.internal.AbstractC2651ci
        @WorkerThread
        /* renamed from: a */
        public final void mo19423a(AbstractC2879p pVar, Set<Scope> set) {
            if (pVar == null || set == null) {
                Log.wtf("GoogleApiManager", "Received null response from onSignInSuccess", new Exception());
                mo19422b(new ConnectionResult(4));
                return;
            }
            this.f19213d = pVar;
            this.f19214e = set;
            m19426a();
        }

        /* JADX INFO: Access modifiers changed from: private */
        @WorkerThread
        /* renamed from: a */
        public final void m19426a() {
            AbstractC2879p pVar;
            if (this.f19215f && (pVar = this.f19213d) != null) {
                this.f19211b.m19849a(pVar, this.f19214e);
            }
        }
    }

    /* renamed from: a */
    public static C2695g m19499a() {
        C2695g gVar;
        synchronized (f19180f) {
            C2793aa.m19049a(f19181g, "Must guarantee manager is non-null before using getInstance");
            gVar = f19181g;
        }
        return gVar;
    }

    @KeepForSdk
    /* renamed from: b */
    public static void m19487b() {
        synchronized (f19180f) {
            if (f19181g != null) {
                C2695g gVar = f19181g;
                gVar.f19189l.incrementAndGet();
                gVar.f19194q.sendMessageAtFrontOfQueue(gVar.f19194q.obtainMessage(10));
            }
        }
    }

    /* renamed from: com.google.android.gms.common.api.internal.g$a */
    /* loaded from: classes.dex */
    public class C2696a<O extends C2554a.AbstractC2558d> implements AbstractC2581i.AbstractC2583b, AbstractC2581i.AbstractC2584c, AbstractC2681di {

        /* renamed from: e */
        private final C2554a.AbstractC2566f f19197e;

        /* renamed from: f */
        private final C2554a.AbstractC2556b f19198f;

        /* renamed from: g */
        private final C2668cz<O> f19199g;

        /* renamed from: h */
        private final C2589ab f19200h;

        /* renamed from: k */
        private final int f19203k;

        /* renamed from: l */
        private final BinderC2648cf f19204l;

        /* renamed from: m */
        private boolean f19205m;

        /* renamed from: d */
        private final Queue<AbstractC2615ba> f19196d = new LinkedList();

        /* renamed from: i */
        private final Set<C2674db> f19201i = new HashSet();

        /* renamed from: j */
        private final Map<C2705l.C2706a<?>, C2637bw> f19202j = new HashMap();

        /* renamed from: n */
        private final List<C2697b> f19206n = new ArrayList();

        /* renamed from: o */
        private ConnectionResult f19207o = null;

        @WorkerThread
        public C2696a(C2578h<O> hVar) {
            this.f19197e = hVar.mo19543a(C2695g.this.f19194q.getLooper(), this);
            C2554a.AbstractC2566f fVar = this.f19197e;
            if (fVar instanceof C2800ae) {
                this.f19198f = ((C2800ae) fVar).m19035C();
            } else {
                this.f19198f = fVar;
            }
            this.f19199g = hVar.m19803d();
            this.f19200h = new C2589ab();
            this.f19203k = hVar.m19802e();
            if (this.f19197e.mo15638d()) {
                this.f19204l = hVar.mo19544a(C2695g.this.f19185h, C2695g.this.f19194q);
            } else {
                this.f19204l = null;
            }
        }

        @Override // com.google.android.gms.common.api.AbstractC2581i.AbstractC2583b
        /* renamed from: a */
        public final void mo19466a(@Nullable Bundle bundle) {
            if (Looper.myLooper() == C2695g.this.f19194q.getLooper()) {
                m19433n();
            } else {
                C2695g.this.f19194q.post(new RunnableC2625bk(this));
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        @WorkerThread
        /* renamed from: n */
        public final void m19433n() {
            m19444d();
            m19443d(ConnectionResult.f18781w);
            m19430q();
            Iterator<C2637bw> it = this.f19202j.values().iterator();
            while (it.hasNext()) {
                C2637bw next = it.next();
                if (m19455a(next.f19041a.m19390c()) != null) {
                    it.remove();
                } else {
                    try {
                        next.f19041a.mo19392a(this.f19198f, new C3827l<>());
                    } catch (DeadObjectException unused) {
                        mo19467a(1);
                        this.f19197e.mo18690a();
                    } catch (RemoteException unused2) {
                        it.remove();
                    }
                }
            }
            m19431p();
            m19429r();
        }

        @Override // com.google.android.gms.common.api.AbstractC2581i.AbstractC2583b
        /* renamed from: a */
        public final void mo19467a(int i) {
            if (Looper.myLooper() == C2695g.this.f19194q.getLooper()) {
                m19432o();
            } else {
                C2695g.this.f19194q.post(new RunnableC2626bl(this));
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        @WorkerThread
        /* renamed from: o */
        public final void m19432o() {
            m19444d();
            this.f19205m = true;
            this.f19200h.m19748c();
            C2695g.this.f19194q.sendMessageDelayed(Message.obtain(C2695g.this.f19194q, 9, this.f19199g), C2695g.this.f19182c);
            C2695g.this.f19194q.sendMessageDelayed(Message.obtain(C2695g.this.f19194q, 11, this.f19199g), C2695g.this.f19183d);
            C2695g.this.f19187j.m18839a();
        }

        @WorkerThread
        /* renamed from: b */
        public final void m19453b(@NonNull ConnectionResult connectionResult) {
            C2793aa.m19052a(C2695g.this.f19194q);
            this.f19197e.mo18690a();
            mo19465a(connectionResult);
        }

        @WorkerThread
        /* renamed from: c */
        private final boolean m19447c(@NonNull ConnectionResult connectionResult) {
            synchronized (C2695g.f19180f) {
                if (C2695g.this.f19191n == null || !C2695g.this.f19192o.contains(this.f19199g)) {
                    return false;
                }
                C2695g.this.f19191n.m19576b(connectionResult, this.f19203k);
                return true;
            }
        }

        @Override // com.google.android.gms.common.api.internal.AbstractC2681di
        /* renamed from: a */
        public final void mo19464a(ConnectionResult connectionResult, C2554a<?> aVar, boolean z) {
            if (Looper.myLooper() == C2695g.this.f19194q.getLooper()) {
                mo19465a(connectionResult);
            } else {
                C2695g.this.f19194q.post(new RunnableC2627bm(this, connectionResult));
            }
        }

        @Override // com.google.android.gms.common.api.AbstractC2581i.AbstractC2584c
        @WorkerThread
        /* renamed from: a */
        public final void mo19465a(@NonNull ConnectionResult connectionResult) {
            C2793aa.m19052a(C2695g.this.f19194q);
            BinderC2648cf cfVar = this.f19204l;
            if (cfVar != null) {
                cfVar.m19628b();
            }
            m19444d();
            C2695g.this.f19187j.m18839a();
            m19443d(connectionResult);
            if (connectionResult.m19898c() == 4) {
                m19463a(C2695g.f19179b);
            } else if (this.f19196d.isEmpty()) {
                this.f19207o = connectionResult;
            } else if (!m19447c(connectionResult) && !C2695g.this.m19497a(connectionResult, this.f19203k)) {
                if (connectionResult.m19898c() == 18) {
                    this.f19205m = true;
                }
                if (this.f19205m) {
                    C2695g.this.f19194q.sendMessageDelayed(Message.obtain(C2695g.this.f19194q, 9, this.f19199g), C2695g.this.f19182c);
                    return;
                }
                String a = this.f19199g.m19600a();
                StringBuilder sb = new StringBuilder(String.valueOf(a).length() + 38);
                sb.append("API: ");
                sb.append(a);
                sb.append(" is not available on this device.");
                m19463a(new Status(17, sb.toString()));
            }
        }

        @WorkerThread
        /* renamed from: p */
        private final void m19431p() {
            ArrayList arrayList = new ArrayList(this.f19196d);
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                AbstractC2615ba baVar = (AbstractC2615ba) obj;
                if (!this.f19197e.m19847b()) {
                    return;
                }
                if (m19452b(baVar)) {
                    this.f19196d.remove(baVar);
                }
            }
        }

        @WorkerThread
        /* renamed from: a */
        public final void m19462a(AbstractC2615ba baVar) {
            C2793aa.m19052a(C2695g.this.f19194q);
            if (!this.f19197e.m19847b()) {
                this.f19196d.add(baVar);
                ConnectionResult connectionResult = this.f19207o;
                if (connectionResult == null || !connectionResult.m19902a()) {
                    m19438i();
                } else {
                    mo19465a(this.f19207o);
                }
            } else if (m19452b(baVar)) {
                m19429r();
            } else {
                this.f19196d.add(baVar);
            }
        }

        @WorkerThread
        /* renamed from: a */
        public final void m19468a() {
            C2793aa.m19052a(C2695g.this.f19194q);
            m19463a(C2695g.f19178a);
            this.f19200h.m19750b();
            for (C2705l.C2706a aVar : (C2705l.C2706a[]) this.f19202j.keySet().toArray(new C2705l.C2706a[this.f19202j.size()])) {
                m19462a(new C2667cy(aVar, new C3827l()));
            }
            m19443d(new ConnectionResult(4));
            if (this.f19197e.m19847b()) {
                this.f19197e.m19850a(new C2628bn(this));
            }
        }

        /* renamed from: b */
        public final C2554a.AbstractC2566f m19454b() {
            return this.f19197e;
        }

        /* renamed from: c */
        public final Map<C2705l.C2706a<?>, C2637bw> m19448c() {
            return this.f19202j;
        }

        @WorkerThread
        /* renamed from: d */
        public final void m19444d() {
            C2793aa.m19052a(C2695g.this.f19194q);
            this.f19207o = null;
        }

        @WorkerThread
        /* renamed from: e */
        public final ConnectionResult m19442e() {
            C2793aa.m19052a(C2695g.this.f19194q);
            return this.f19207o;
        }

        @WorkerThread
        /* renamed from: b */
        private final boolean m19452b(AbstractC2615ba baVar) {
            if (!(baVar instanceof AbstractC2643ca)) {
                m19446c(baVar);
                return true;
            }
            AbstractC2643ca caVar = (AbstractC2643ca) baVar;
            Feature a = m19455a(caVar.mo19603b((C2696a<?>) this));
            if (a == null) {
                m19446c(baVar);
                return true;
            } else if (caVar.mo19602c(this)) {
                C2697b bVar = new C2697b(this.f19199g, a, null);
                int indexOf = this.f19206n.indexOf(bVar);
                if (indexOf >= 0) {
                    C2697b bVar2 = this.f19206n.get(indexOf);
                    C2695g.this.f19194q.removeMessages(15, bVar2);
                    C2695g.this.f19194q.sendMessageDelayed(Message.obtain(C2695g.this.f19194q, 15, bVar2), C2695g.this.f19182c);
                    return false;
                }
                this.f19206n.add(bVar);
                C2695g.this.f19194q.sendMessageDelayed(Message.obtain(C2695g.this.f19194q, 15, bVar), C2695g.this.f19182c);
                C2695g.this.f19194q.sendMessageDelayed(Message.obtain(C2695g.this.f19194q, 16, bVar), C2695g.this.f19183d);
                ConnectionResult connectionResult = new ConnectionResult(2, null);
                if (m19447c(connectionResult)) {
                    return false;
                }
                C2695g.this.m19497a(connectionResult, this.f19203k);
                return false;
            } else {
                caVar.mo19604a(new UnsupportedApiCallException(a));
                return false;
            }
        }

        @WorkerThread
        /* renamed from: c */
        private final void m19446c(AbstractC2615ba baVar) {
            baVar.mo19605a(this.f19200h, m19436k());
            try {
                baVar.mo19607a((C2696a<?>) this);
            } catch (DeadObjectException unused) {
                mo19467a(1);
                this.f19197e.mo18690a();
            }
        }

        @WorkerThread
        /* renamed from: a */
        public final void m19463a(Status status) {
            C2793aa.m19052a(C2695g.this.f19194q);
            for (AbstractC2615ba baVar : this.f19196d) {
                baVar.mo19606a(status);
            }
            this.f19196d.clear();
        }

        @WorkerThread
        /* renamed from: f */
        public final void m19441f() {
            C2793aa.m19052a(C2695g.this.f19194q);
            if (this.f19205m) {
                m19438i();
            }
        }

        @WorkerThread
        /* renamed from: q */
        private final void m19430q() {
            if (this.f19205m) {
                C2695g.this.f19194q.removeMessages(11, this.f19199g);
                C2695g.this.f19194q.removeMessages(9, this.f19199g);
                this.f19205m = false;
            }
        }

        @WorkerThread
        /* renamed from: g */
        public final void m19440g() {
            Status status;
            C2793aa.m19052a(C2695g.this.f19194q);
            if (this.f19205m) {
                m19430q();
                if (C2695g.this.f19186i.mo19198a(C2695g.this.f19185h) == 18) {
                    status = new Status(8, "Connection timed out while waiting for Google Play services update to complete.");
                } else {
                    status = new Status(8, "API failed to connect while resuming due to an unknown error.");
                }
                m19463a(status);
                this.f19197e.mo18690a();
            }
        }

        /* renamed from: r */
        private final void m19429r() {
            C2695g.this.f19194q.removeMessages(12, this.f19199g);
            C2695g.this.f19194q.sendMessageDelayed(C2695g.this.f19194q.obtainMessage(12, this.f19199g), C2695g.this.f19184e);
        }

        @WorkerThread
        /* renamed from: h */
        public final boolean m19439h() {
            return m19456a(true);
        }

        /* JADX INFO: Access modifiers changed from: private */
        @WorkerThread
        /* renamed from: a */
        public final boolean m19456a(boolean z) {
            C2793aa.m19052a(C2695g.this.f19194q);
            if (!this.f19197e.m19847b() || this.f19202j.size() != 0) {
                return false;
            }
            if (this.f19200h.m19755a()) {
                if (z) {
                    m19429r();
                }
                return false;
            }
            this.f19197e.mo18690a();
            return true;
        }

        @WorkerThread
        /* renamed from: i */
        public final void m19438i() {
            C2793aa.m19052a(C2695g.this.f19194q);
            if (!this.f19197e.m19847b() && !this.f19197e.m19846c()) {
                int a = C2695g.this.f19187j.m18838a(C2695g.this.f19185h, this.f19197e);
                if (a != 0) {
                    mo19465a(new ConnectionResult(a, null));
                    return;
                }
                C2698c cVar = new C2698c(this.f19197e, this.f19199g);
                if (this.f19197e.mo15638d()) {
                    this.f19204l.m19629a(cVar);
                }
                this.f19197e.m19851a(cVar);
            }
        }

        @WorkerThread
        /* renamed from: a */
        public final void m19461a(C2674db dbVar) {
            C2793aa.m19052a(C2695g.this.f19194q);
            this.f19201i.add(dbVar);
        }

        @WorkerThread
        /* renamed from: d */
        private final void m19443d(ConnectionResult connectionResult) {
            for (C2674db dbVar : this.f19201i) {
                String str = null;
                if (C2899y.m18676a(connectionResult, ConnectionResult.f18781w)) {
                    str = this.f19197e.m19840k();
                }
                dbVar.m19584a(this.f19199g, connectionResult, str);
            }
            this.f19201i.clear();
        }

        /* renamed from: j */
        final boolean m19437j() {
            return this.f19197e.m19847b();
        }

        /* renamed from: k */
        public final boolean m19436k() {
            return this.f19197e.mo15638d();
        }

        /* renamed from: l */
        public final int m19435l() {
            return this.f19203k;
        }

        /* renamed from: m */
        final AbstractC3788e m19434m() {
            BinderC2648cf cfVar = this.f19204l;
            if (cfVar == null) {
                return null;
            }
            return cfVar.m19632a();
        }

        @Nullable
        @WorkerThread
        /* renamed from: a */
        private final Feature m19455a(@Nullable Feature[] featureArr) {
            if (featureArr == null || featureArr.length == 0) {
                return null;
            }
            Feature[] m = this.f19197e.m19839m();
            if (m == null) {
                m = new Feature[0];
            }
            ArrayMap aVar = new ArrayMap(m.length);
            for (Feature feature : m) {
                aVar.put(feature.m19893a(), Long.valueOf(feature.m19892b()));
            }
            for (Feature feature2 : featureArr) {
                if (!aVar.containsKey(feature2.m19893a()) || ((Long) aVar.get(feature2.m19893a())).longValue() < feature2.m19892b()) {
                    return feature2;
                }
            }
            return null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        @WorkerThread
        /* renamed from: a */
        public final void m19457a(C2697b bVar) {
            if (!this.f19206n.contains(bVar) || this.f19205m) {
                return;
            }
            if (!this.f19197e.m19847b()) {
                m19438i();
            } else {
                m19431p();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        @WorkerThread
        /* renamed from: b */
        public final void m19449b(C2697b bVar) {
            Feature[] b;
            if (this.f19206n.remove(bVar)) {
                C2695g.this.f19194q.removeMessages(15, bVar);
                C2695g.this.f19194q.removeMessages(16, bVar);
                Feature feature = bVar.f19209b;
                ArrayList arrayList = new ArrayList(this.f19196d.size());
                for (AbstractC2615ba baVar : this.f19196d) {
                    if ((baVar instanceof AbstractC2643ca) && (b = ((AbstractC2643ca) baVar).mo19603b((C2696a<?>) this)) != null && C2952b.m18479a(b, feature)) {
                        arrayList.add(baVar);
                    }
                }
                ArrayList arrayList2 = arrayList;
                int size = arrayList2.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList2.get(i);
                    i++;
                    AbstractC2615ba baVar2 = (AbstractC2615ba) obj;
                    this.f19196d.remove(baVar2);
                    baVar2.mo19604a(new UnsupportedApiCallException(feature));
                }
            }
        }
    }

    @KeepForSdk
    private C2695g(Context context, Looper looper, C2752d dVar) {
        this.f19185h = context;
        this.f19194q = new HandlerC3051o(looper, this);
        this.f19186i = dVar;
        this.f19187j = new C2878o(dVar);
        Handler handler = this.f19194q;
        handler.sendMessage(handler.obtainMessage(6));
    }

    /* renamed from: c */
    public final int m19482c() {
        return this.f19188k.getAndIncrement();
    }

    /* renamed from: a */
    public final void m19496a(C2578h<?> hVar) {
        Handler handler = this.f19194q;
        handler.sendMessage(handler.obtainMessage(7, hVar));
    }

    @WorkerThread
    /* renamed from: c */
    private final void m19481c(C2578h<?> hVar) {
        C2668cz<?> d = hVar.m19803d();
        C2696a<?> aVar = this.f19190m.get(d);
        if (aVar == null) {
            aVar = new C2696a<>(hVar);
            this.f19190m.put(d, aVar);
        }
        if (aVar.m19436k()) {
            this.f19193p.add(d);
        }
        aVar.m19438i();
    }

    /* renamed from: a */
    public final void m19491a(@NonNull C2592ae aeVar) {
        synchronized (f19180f) {
            if (this.f19191n != aeVar) {
                this.f19191n = aeVar;
                this.f19192o.clear();
            }
            this.f19192o.addAll(aeVar.m19745g());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public final void m19484b(@NonNull C2592ae aeVar) {
        synchronized (f19180f) {
            if (this.f19191n == aeVar) {
                this.f19191n = null;
                this.f19192o.clear();
            }
        }
    }

    /* renamed from: a */
    public final AbstractC3826k<Map<C2668cz<?>, String>> m19488a(Iterable<? extends C2578h<?>> iterable) {
        C2674db dbVar = new C2674db(iterable);
        Handler handler = this.f19194q;
        handler.sendMessage(handler.obtainMessage(2, dbVar));
        return dbVar.m19583b();
    }

    /* renamed from: d */
    public final void m19479d() {
        Handler handler = this.f19194q;
        handler.sendMessage(handler.obtainMessage(3));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public final void m19477e() {
        this.f19189l.incrementAndGet();
        Handler handler = this.f19194q;
        handler.sendMessage(handler.obtainMessage(10));
    }

    /* renamed from: b */
    public final AbstractC3826k<Boolean> m19485b(C2578h<?> hVar) {
        C2593af afVar = new C2593af(hVar.m19803d());
        Handler handler = this.f19194q;
        handler.sendMessage(handler.obtainMessage(14, afVar));
        return afVar.m19742b().m15567a();
    }

    /* renamed from: a */
    public final <O extends C2554a.AbstractC2558d> void m19495a(C2578h<O> hVar, int i, C2669d.AbstractC2670a<? extends AbstractC2736p, C2554a.AbstractC2556b> aVar) {
        C2664cv cvVar = new C2664cv(i, aVar);
        Handler handler = this.f19194q;
        handler.sendMessage(handler.obtainMessage(4, new C2636bv(cvVar, this.f19189l.get(), hVar)));
    }

    /* renamed from: a */
    public final <O extends C2554a.AbstractC2558d, ResultT> void m19494a(C2578h<O> hVar, int i, AbstractC2720w<C2554a.AbstractC2556b, ResultT> wVar, C3827l<ResultT> lVar, AbstractC2718u uVar) {
        C2666cx cxVar = new C2666cx(i, wVar, lVar, uVar);
        Handler handler = this.f19194q;
        handler.sendMessage(handler.obtainMessage(4, new C2636bv(cxVar, this.f19189l.get(), hVar)));
    }

    /* renamed from: a */
    public final <O extends C2554a.AbstractC2558d> AbstractC3826k<Void> m19492a(@NonNull C2578h<O> hVar, @NonNull AbstractC2712p<C2554a.AbstractC2556b, ?> pVar, @NonNull AbstractC2723y<C2554a.AbstractC2556b, ?> yVar) {
        C3827l lVar = new C3827l();
        C2665cw cwVar = new C2665cw(new C2637bw(pVar, yVar), lVar);
        Handler handler = this.f19194q;
        handler.sendMessage(handler.obtainMessage(8, new C2636bv(cwVar, this.f19189l.get(), hVar)));
        return lVar.m15567a();
    }

    /* renamed from: a */
    public final <O extends C2554a.AbstractC2558d> AbstractC3826k<Boolean> m19493a(@NonNull C2578h<O> hVar, @NonNull C2705l.C2706a<?> aVar) {
        C3827l lVar = new C3827l();
        C2667cy cyVar = new C2667cy(aVar, lVar);
        Handler handler = this.f19194q;
        handler.sendMessage(handler.obtainMessage(13, new C2636bv(cyVar, this.f19189l.get(), hVar)));
        return lVar.m15567a();
    }

    @Override // android.os.Handler.Callback
    @WorkerThread
    public boolean handleMessage(Message message) {
        C2696a<?> aVar;
        int i = message.what;
        long j = PeriodicWorkRequest.f8100b;
        switch (i) {
            case 1:
                if (((Boolean) message.obj).booleanValue()) {
                    j = WorkRequest.f8541e;
                }
                this.f19184e = j;
                this.f19194q.removeMessages(12);
                for (C2668cz<?> czVar : this.f19190m.keySet()) {
                    Handler handler = this.f19194q;
                    handler.sendMessageDelayed(handler.obtainMessage(12, czVar), this.f19184e);
                }
                break;
            case 2:
                C2674db dbVar = (C2674db) message.obj;
                Iterator<C2668cz<?>> it = dbVar.m19585a().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    } else {
                        C2668cz<?> next = it.next();
                        C2696a<?> aVar2 = this.f19190m.get(next);
                        if (aVar2 == null) {
                            dbVar.m19584a(next, new ConnectionResult(13), null);
                            break;
                        } else if (aVar2.m19437j()) {
                            dbVar.m19584a(next, ConnectionResult.f18781w, aVar2.m19454b().m19840k());
                        } else if (aVar2.m19442e() != null) {
                            dbVar.m19584a(next, aVar2.m19442e(), null);
                        } else {
                            aVar2.m19461a(dbVar);
                            aVar2.m19438i();
                        }
                    }
                }
            case 3:
                for (C2696a<?> aVar3 : this.f19190m.values()) {
                    aVar3.m19444d();
                    aVar3.m19438i();
                }
                break;
            case 4:
            case 8:
            case 13:
                C2636bv bvVar = (C2636bv) message.obj;
                C2696a<?> aVar4 = this.f19190m.get(bvVar.f19040c.m19803d());
                if (aVar4 == null) {
                    m19481c(bvVar.f19040c);
                    aVar4 = this.f19190m.get(bvVar.f19040c.m19803d());
                }
                if (!aVar4.m19436k() || this.f19189l.get() == bvVar.f19039b) {
                    aVar4.m19462a(bvVar.f19038a);
                    break;
                } else {
                    bvVar.f19038a.mo19606a(f19178a);
                    aVar4.m19468a();
                    break;
                }
                break;
            case 5:
                int i2 = message.arg1;
                ConnectionResult connectionResult = (ConnectionResult) message.obj;
                Iterator<C2696a<?>> it2 = this.f19190m.values().iterator();
                while (true) {
                    if (it2.hasNext()) {
                        aVar = it2.next();
                        if (aVar.m19435l() == i2) {
                        }
                    } else {
                        aVar = null;
                    }
                }
                if (aVar != null) {
                    String b = this.f19186i.mo19192b(connectionResult.m19898c());
                    String e = connectionResult.m19896e();
                    StringBuilder sb = new StringBuilder(String.valueOf(b).length() + 69 + String.valueOf(e).length());
                    sb.append("Error resolution was canceled by the user, original error message: ");
                    sb.append(b);
                    sb.append(": ");
                    sb.append(e);
                    aVar.m19463a(new Status(17, sb.toString()));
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
                if (C2972v.m18407c() && (this.f19185h.getApplicationContext() instanceof Application)) {
                    ComponentCallbacks2C2641c.m19639a((Application) this.f19185h.getApplicationContext());
                    ComponentCallbacks2C2641c.m19640a().m19638a(new C2624bj(this));
                    if (!ComponentCallbacks2C2641c.m19640a().m19637a(true)) {
                        this.f19184e = PeriodicWorkRequest.f8100b;
                        break;
                    }
                }
                break;
            case 7:
                m19481c((C2578h) message.obj);
                break;
            case 9:
                if (this.f19190m.containsKey(message.obj)) {
                    this.f19190m.get(message.obj).m19441f();
                    break;
                }
                break;
            case 10:
                for (C2668cz<?> czVar2 : this.f19193p) {
                    this.f19190m.remove(czVar2).m19468a();
                }
                this.f19193p.clear();
                break;
            case 11:
                if (this.f19190m.containsKey(message.obj)) {
                    this.f19190m.get(message.obj).m19440g();
                    break;
                }
                break;
            case 12:
                if (this.f19190m.containsKey(message.obj)) {
                    this.f19190m.get(message.obj).m19439h();
                    break;
                }
                break;
            case 14:
                C2593af afVar = (C2593af) message.obj;
                C2668cz<?> a = afVar.m19743a();
                if (!this.f19190m.containsKey(a)) {
                    afVar.m19742b().m15564a((C3827l<Boolean>) false);
                    break;
                } else {
                    afVar.m19742b().m15564a((C3827l<Boolean>) Boolean.valueOf(this.f19190m.get(a).m19456a(false)));
                    break;
                }
            case 15:
                C2697b bVar = (C2697b) message.obj;
                if (this.f19190m.containsKey(bVar.f19208a)) {
                    this.f19190m.get(bVar.f19208a).m19457a(bVar);
                    break;
                }
                break;
            case 16:
                C2697b bVar2 = (C2697b) message.obj;
                if (this.f19190m.containsKey(bVar2.f19208a)) {
                    this.f19190m.get(bVar2.f19208a).m19449b(bVar2);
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
    public final PendingIntent m19490a(C2668cz<?> czVar, int i) {
        AbstractC3788e m;
        C2696a<?> aVar = this.f19190m.get(czVar);
        if (aVar == null || (m = aVar.m19434m()) == null) {
            return null;
        }
        return PendingIntent.getActivity(this.f19185h, i, m.m19842h(), 134217728);
    }

    /* renamed from: a */
    final boolean m19497a(ConnectionResult connectionResult, int i) {
        return this.f19186i.m19288a(this.f19185h, connectionResult, i);
    }

    /* renamed from: b */
    public final void m19486b(ConnectionResult connectionResult, int i) {
        if (!m19497a(connectionResult, i)) {
            Handler handler = this.f19194q;
            handler.sendMessage(handler.obtainMessage(5, i, 0, connectionResult));
        }
    }
}
