package com.google.android.gms.common.api.internal;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.fragment.app.FragmentActivity;
import androidx.work.s;
import c.c.a.a.g.e;
import com.google.android.exoplayer2.DefaultRenderersFactory;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.a;
import com.google.android.gms.common.api.i;
import com.google.android.gms.common.api.internal.d;
import com.google.android.gms.common.api.k;
import com.google.android.gms.common.api.p;
import com.google.android.gms.common.d;
import com.google.android.gms.common.internal.a0;
import com.google.android.gms.common.internal.f;
import com.google.android.gms.common.internal.l;
import com.google.android.gms.common.util.VisibleForTesting;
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

/* loaded from: classes.dex */
public final class w0 extends i implements t1 {
    Set<n2> A;
    final q2 B;
    private final l.a C;
    private final Lock e;
    private boolean f;
    private final l g;
    private final int i;
    private final Context j;
    private final Looper k;
    private volatile boolean m;
    private long n;
    private long o;
    private final c1 p;
    private final d q;
    @VisibleForTesting
    private zabq r;
    final Map<a.c<?>, a.f> s;
    Set<Scope> t;
    private final f u;
    private final Map<a<?>, Boolean> v;
    private final a.AbstractC0213a<? extends e, c.c.a.a.g.a> w;
    private final m x;
    private final ArrayList<h3> y;
    private Integer z;
    private s1 h = null;
    @VisibleForTesting
    final Queue<d.a<?, ?>> l = new LinkedList();

    public w0(Context context, Lock lock, Looper looper, f fVar, com.google.android.gms.common.d dVar, a.AbstractC0213a<? extends e, c.c.a.a.g.a> aVar, Map<a<?>, Boolean> map, List<i.b> list, List<i.c> list2, Map<a.c<?>, a.f> map2, int i, int i2, ArrayList<h3> arrayList, boolean z) {
        this.n = com.google.android.gms.common.util.e.a() ? s.f : 120000L;
        this.o = DefaultRenderersFactory.e;
        this.t = new HashSet();
        this.x = new m();
        this.z = null;
        this.A = null;
        this.C = new x0(this);
        this.j = context;
        this.e = lock;
        this.f = false;
        this.g = new l(looper, this.C);
        this.k = looper;
        this.p = new c1(this, looper);
        this.q = dVar;
        this.i = i;
        if (this.i >= 0) {
            this.z = Integer.valueOf(i2);
        }
        this.v = map;
        this.s = map2;
        this.y = arrayList;
        this.B = new q2(this.s);
        for (i.b bVar : list) {
            this.g.b(bVar);
        }
        for (i.c cVar : list2) {
            this.g.b(cVar);
        }
        this.u = fVar;
        this.w = aVar;
    }

    private static String c(int i) {
        return i != 1 ? i != 2 ? i != 3 ? "UNKNOWN" : "SIGN_IN_MODE_NONE" : "SIGN_IN_MODE_OPTIONAL" : "SIGN_IN_MODE_REQUIRED";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void p() {
        this.e.lock();
        try {
            if (this.m) {
                q();
            }
        } finally {
            this.e.unlock();
        }
    }

    @GuardedBy("mLock")
    private final void q() {
        this.g.c();
        this.h.connect();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void r() {
        this.e.lock();
        try {
            if (m()) {
                q();
            }
        } finally {
            this.e.unlock();
        }
    }

    @Override // com.google.android.gms.common.api.i
    public final <A extends a.b, R extends p, T extends d.a<R, A>> T a(@NonNull T t) {
        a0.a(t.i() != null, "This task can not be enqueued (it's probably a Batch or malformed)");
        boolean containsKey = this.s.containsKey(t.i());
        String b2 = t.h() != null ? t.h().b() : "the API";
        StringBuilder sb = new StringBuilder(String.valueOf(b2).length() + 65);
        sb.append("GoogleApiClient is not configured to use ");
        sb.append(b2);
        sb.append(" required for this call.");
        a0.a(containsKey, sb.toString());
        this.e.lock();
        try {
            if (this.h != null) {
                return (T) this.h.b(t);
            }
            this.l.add(t);
            return t;
        } finally {
            this.e.unlock();
        }
    }

    @Override // com.google.android.gms.common.api.i
    public final <A extends a.b, T extends d.a<? extends p, A>> T b(@NonNull T t) {
        a0.a(t.i() != null, "This task can not be executed (it's probably a Batch or malformed)");
        boolean containsKey = this.s.containsKey(t.i());
        String b2 = t.h() != null ? t.h().b() : "the API";
        StringBuilder sb = new StringBuilder(String.valueOf(b2).length() + 65);
        sb.append("GoogleApiClient is not configured to use ");
        sb.append(b2);
        sb.append(" required for this call.");
        a0.a(containsKey, sb.toString());
        this.e.lock();
        try {
            if (this.h == null) {
                throw new IllegalStateException("GoogleApiClient is not connected yet.");
            } else if (!this.m) {
                return (T) this.h.a((s1) t);
            } else {
                this.l.add(t);
                while (!this.l.isEmpty()) {
                    d.a<?, ?> remove = this.l.remove();
                    this.B.a(remove);
                    remove.a(Status.u0);
                }
                return t;
            }
        } finally {
            this.e.unlock();
        }
    }

    @Override // com.google.android.gms.common.api.i
    public final boolean c(@NonNull a<?> aVar) {
        a.f fVar;
        return g() && (fVar = this.s.get(aVar.a())) != null && fVar.isConnected();
    }

    @Override // com.google.android.gms.common.api.i
    public final void d() {
        this.e.lock();
        try {
            this.B.a();
            if (this.h != null) {
                this.h.disconnect();
            }
            this.x.a();
            for (d.a<?, ?> aVar : this.l) {
                aVar.a((t2) null);
                aVar.b();
            }
            this.l.clear();
            if (this.h != null) {
                m();
                this.g.b();
            }
        } finally {
            this.e.unlock();
        }
    }

    @Override // com.google.android.gms.common.api.i
    public final Context e() {
        return this.j;
    }

    @Override // com.google.android.gms.common.api.i
    public final Looper f() {
        return this.k;
    }

    @Override // com.google.android.gms.common.api.i
    public final boolean g() {
        s1 s1Var = this.h;
        return s1Var != null && s1Var.isConnected();
    }

    @Override // com.google.android.gms.common.api.i
    public final boolean h() {
        s1 s1Var = this.h;
        return s1Var != null && s1Var.a();
    }

    @Override // com.google.android.gms.common.api.i
    public final void i() {
        s1 s1Var = this.h;
        if (s1Var != null) {
            s1Var.c();
        }
    }

    @Override // com.google.android.gms.common.api.i
    public final void j() {
        d();
        c();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @GuardedBy("mLock")
    public final boolean m() {
        if (!this.m) {
            return false;
        }
        this.m = false;
        this.p.removeMessages(2);
        this.p.removeMessages(1);
        zabq zabqVar = this.r;
        if (zabqVar != null) {
            zabqVar.a();
            this.r = null;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Finally extract failed */
    public final boolean n() {
        this.e.lock();
        try {
            if (this.A == null) {
                this.e.unlock();
                return false;
            }
            boolean z = !this.A.isEmpty();
            this.e.unlock();
            return z;
        } catch (Throwable th) {
            this.e.unlock();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final String o() {
        StringWriter stringWriter = new StringWriter();
        a("", (FileDescriptor) null, new PrintWriter(stringWriter), (String[]) null);
        return stringWriter.toString();
    }

    @Override // com.google.android.gms.common.api.i
    public final void c() {
        this.e.lock();
        try {
            boolean z = false;
            if (this.i >= 0) {
                if (this.z != null) {
                    z = true;
                }
                a0.b(z, "Sign-in mode should have been set explicitly by auto-manage.");
            } else if (this.z == null) {
                this.z = Integer.valueOf(a((Iterable<a.f>) this.s.values(), false));
            } else if (this.z.intValue() == 2) {
                throw new IllegalStateException("Cannot call connect() when SignInMode is set to SIGN_IN_MODE_OPTIONAL. Call connect(SIGN_IN_MODE_OPTIONAL) instead.");
            }
            a(this.z.intValue());
        } finally {
            this.e.unlock();
        }
    }

    @Override // com.google.android.gms.common.api.i
    public final <L> l<L> a(@NonNull L l) {
        this.e.lock();
        try {
            return this.x.a(l, this.k, "NO_TYPE");
        } finally {
            this.e.unlock();
        }
    }

    @Override // com.google.android.gms.common.api.i
    public final void c(@NonNull i.b bVar) {
        this.g.c(bVar);
    }

    @Override // com.google.android.gms.common.api.i
    public final void c(@NonNull i.c cVar) {
        this.g.c(cVar);
    }

    @Override // com.google.android.gms.common.api.i
    @NonNull
    public final <C extends a.f> C a(@NonNull a.c<C> cVar) {
        C c2 = (C) this.s.get(cVar);
        a0.a(c2, "Appropriate Api was not requested.");
        return c2;
    }

    @Override // com.google.android.gms.common.api.i
    public final boolean b(@NonNull a<?> aVar) {
        return this.s.containsKey(aVar.a());
    }

    @Override // com.google.android.gms.common.api.i
    @NonNull
    public final ConnectionResult a(@NonNull a<?> aVar) {
        this.e.lock();
        try {
            if (!g() && !this.m) {
                throw new IllegalStateException("Cannot invoke getConnectionResult unless GoogleApiClient is connected");
            }
            if (this.s.containsKey(aVar.a())) {
                ConnectionResult a2 = this.h.a(aVar);
                if (a2 != null) {
                    return a2;
                }
                if (this.m) {
                    return ConnectionResult.O0;
                }
                Log.w("GoogleApiClientImpl", o());
                Log.wtf("GoogleApiClientImpl", String.valueOf(aVar.b()).concat(" requested in getConnectionResult is not connected but is not present in the failed  connections map"), new Exception());
                return new ConnectionResult(8, null);
            }
            throw new IllegalArgumentException(String.valueOf(aVar.b()).concat(" was never registered with GoogleApiClient"));
        } finally {
            this.e.unlock();
        }
    }

    @Override // com.google.android.gms.common.api.i
    public final k<Status> b() {
        a0.b(g(), "GoogleApiClient is not connected yet.");
        a0.b(this.z.intValue() != 2, "Cannot use clearDefaultAccountAndReconnect with GOOGLE_SIGN_IN_API");
        v vVar = new v(this);
        if (this.s.containsKey(com.google.android.gms.common.internal.i0.a.f6013a)) {
            a(this, vVar, false);
        } else {
            AtomicReference atomicReference = new AtomicReference();
            i a2 = new i.a(this.j).a(com.google.android.gms.common.internal.i0.a.f6015c).a(new y0(this, atomicReference, vVar)).a(new z0(this, vVar)).a(this.p).a();
            atomicReference.set(a2);
            a2.c();
        }
        return vVar;
    }

    private final void b(int i) {
        Integer num = this.z;
        if (num == null) {
            this.z = Integer.valueOf(i);
        } else if (num.intValue() != i) {
            String c2 = c(i);
            String c3 = c(this.z.intValue());
            StringBuilder sb = new StringBuilder(String.valueOf(c2).length() + 51 + String.valueOf(c3).length());
            sb.append("Cannot use sign-in mode: ");
            sb.append(c2);
            sb.append(". Mode was already set to ");
            sb.append(c3);
            throw new IllegalStateException(sb.toString());
        }
        if (this.h == null) {
            boolean z = false;
            boolean z2 = false;
            for (a.f fVar : this.s.values()) {
                if (fVar.k()) {
                    z = true;
                }
                if (fVar.c()) {
                    z2 = true;
                }
            }
            int intValue = this.z.intValue();
            if (intValue != 1) {
                if (intValue == 2 && z) {
                    if (this.f) {
                        this.h = new o3(this.j, this.e, this.k, this.q, this.s, this.u, this.v, this.w, this.y, this, true);
                        return;
                    } else {
                        this.h = j3.a(this.j, this, this.e, this.k, this.q, this.s, this.u, this.v, this.w, this.y);
                        return;
                    }
                }
            } else if (!z) {
                throw new IllegalStateException("SIGN_IN_MODE_REQUIRED cannot be used on a GoogleApiClient that does not contain any authenticated APIs. Use connect() instead.");
            } else if (z2) {
                throw new IllegalStateException("Cannot use SIGN_IN_MODE_REQUIRED with GOOGLE_SIGN_IN_API. Use connect(SIGN_IN_MODE_OPTIONAL) instead.");
            }
            if (!this.f || z2) {
                this.h = new f1(this.j, this, this.e, this.k, this.q, this.s, this.u, this.v, this.w, this.y, this);
            } else {
                this.h = new o3(this.j, this.e, this.k, this.q, this.s, this.u, this.v, this.w, this.y, this, false);
            }
        }
    }

    @Override // com.google.android.gms.common.api.i
    public final void a(int i) {
        this.e.lock();
        boolean z = true;
        if (!(i == 3 || i == 1 || i == 2)) {
            z = false;
        }
        try {
            StringBuilder sb = new StringBuilder(33);
            sb.append("Illegal sign-in mode: ");
            sb.append(i);
            a0.a(z, sb.toString());
            b(i);
            q();
        } finally {
            this.e.unlock();
        }
    }

    @Override // com.google.android.gms.common.api.i
    public final ConnectionResult a() {
        boolean z = true;
        a0.b(Looper.myLooper() != Looper.getMainLooper(), "blockingConnect must not be called on the UI thread");
        this.e.lock();
        try {
            if (this.i >= 0) {
                if (this.z == null) {
                    z = false;
                }
                a0.b(z, "Sign-in mode should have been set explicitly by auto-manage.");
            } else if (this.z == null) {
                this.z = Integer.valueOf(a((Iterable<a.f>) this.s.values(), false));
            } else if (this.z.intValue() == 2) {
                throw new IllegalStateException("Cannot call blockingConnect() when sign-in mode is set to SIGN_IN_MODE_OPTIONAL. Call connect(SIGN_IN_MODE_OPTIONAL) instead.");
            }
            b(this.z.intValue());
            this.g.c();
            return this.h.d();
        } finally {
            this.e.unlock();
        }
    }

    @Override // com.google.android.gms.common.api.i
    public final void b(@NonNull i.b bVar) {
        this.g.b(bVar);
    }

    @Override // com.google.android.gms.common.api.i
    public final ConnectionResult a(long j, @NonNull TimeUnit timeUnit) {
        a0.b(Looper.myLooper() != Looper.getMainLooper(), "blockingConnect must not be called on the UI thread");
        a0.a(timeUnit, "TimeUnit must not be null");
        this.e.lock();
        try {
            if (this.z == null) {
                this.z = Integer.valueOf(a((Iterable<a.f>) this.s.values(), false));
            } else if (this.z.intValue() == 2) {
                throw new IllegalStateException("Cannot call blockingConnect() when sign-in mode is set to SIGN_IN_MODE_OPTIONAL. Call connect(SIGN_IN_MODE_OPTIONAL) instead.");
            }
            b(this.z.intValue());
            this.g.c();
            return this.h.a(j, timeUnit);
        } finally {
            this.e.unlock();
        }
    }

    @Override // com.google.android.gms.common.api.i
    public final void b(@NonNull i.c cVar) {
        this.g.b(cVar);
    }

    @Override // com.google.android.gms.common.api.i
    public final void b(n2 n2Var) {
        this.e.lock();
        try {
            if (this.A == null) {
                Log.wtf("GoogleApiClientImpl", "Attempted to remove pending transform when no transforms are registered.", new Exception());
            } else if (!this.A.remove(n2Var)) {
                Log.wtf("GoogleApiClientImpl", "Failed to remove pending transform - this may lead to memory leaks!", new Exception());
            } else if (!n()) {
                this.h.b();
            }
        } finally {
            this.e.unlock();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(i iVar, v vVar, boolean z) {
        com.google.android.gms.common.internal.i0.a.f6016d.a(iVar).a(new b1(this, vVar, z, iVar));
    }

    @Override // com.google.android.gms.common.api.i
    public final void a(@NonNull FragmentActivity fragmentActivity) {
        j jVar = new j((Activity) fragmentActivity);
        if (this.i >= 0) {
            a3.b(jVar).a(this.i);
            return;
        }
        throw new IllegalStateException("Called stopAutoManage but automatic lifecycle management is not enabled.");
    }

    @Override // com.google.android.gms.common.api.i
    public final boolean a(@NonNull i.b bVar) {
        return this.g.a(bVar);
    }

    @Override // com.google.android.gms.common.api.i
    public final boolean a(@NonNull i.c cVar) {
        return this.g.a(cVar);
    }

    @Override // com.google.android.gms.common.api.internal.t1
    @GuardedBy("mLock")
    public final void a(Bundle bundle) {
        while (!this.l.isEmpty()) {
            b((w0) this.l.remove());
        }
        this.g.a(bundle);
    }

    @Override // com.google.android.gms.common.api.internal.t1
    @GuardedBy("mLock")
    public final void a(ConnectionResult connectionResult) {
        if (!this.q.b(this.j, connectionResult.X())) {
            m();
        }
        if (!this.m) {
            this.g.a(connectionResult);
            this.g.b();
        }
    }

    @Override // com.google.android.gms.common.api.internal.t1
    @GuardedBy("mLock")
    public final void a(int i, boolean z) {
        if (i == 1 && !z && !this.m) {
            this.m = true;
            if (this.r == null && !com.google.android.gms.common.util.e.a()) {
                this.r = this.q.a(this.j.getApplicationContext(), new d1(this));
            }
            c1 c1Var = this.p;
            c1Var.sendMessageDelayed(c1Var.obtainMessage(1), this.n);
            c1 c1Var2 = this.p;
            c1Var2.sendMessageDelayed(c1Var2.obtainMessage(2), this.o);
        }
        this.B.b();
        this.g.a(i);
        this.g.b();
        if (i == 2) {
            q();
        }
    }

    @Override // com.google.android.gms.common.api.i
    public final boolean a(s sVar) {
        s1 s1Var = this.h;
        return s1Var != null && s1Var.a(sVar);
    }

    @Override // com.google.android.gms.common.api.i
    public final void a(n2 n2Var) {
        this.e.lock();
        try {
            if (this.A == null) {
                this.A = new HashSet();
            }
            this.A.add(n2Var);
        } finally {
            this.e.unlock();
        }
    }

    @Override // com.google.android.gms.common.api.i
    public final void a(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        printWriter.append((CharSequence) str).append("mContext=").println(this.j);
        printWriter.append((CharSequence) str).append("mResuming=").print(this.m);
        printWriter.append(" mWorkQueue.size()=").print(this.l.size());
        printWriter.append(" mUnconsumedApiCalls.size()=").println(this.B.f5876a.size());
        s1 s1Var = this.h;
        if (s1Var != null) {
            s1Var.a(str, fileDescriptor, printWriter, strArr);
        }
    }

    public static int a(Iterable<a.f> iterable, boolean z) {
        boolean z2 = false;
        boolean z3 = false;
        for (a.f fVar : iterable) {
            if (fVar.k()) {
                z2 = true;
            }
            if (fVar.c()) {
                z3 = true;
            }
        }
        if (z2) {
            return (!z3 || !z) ? 1 : 2;
        }
        return 3;
    }
}
