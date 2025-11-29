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
import androidx.work.m;
import androidx.work.s;
import com.google.android.exoplayer2.DefaultRenderersFactory;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.UnsupportedApiCallException;
import com.google.android.gms.common.api.a;
import com.google.android.gms.common.api.h;
import com.google.android.gms.common.api.i;
import com.google.android.gms.common.api.internal.d;
import com.google.android.gms.common.api.internal.l;
import com.google.android.gms.common.d;
import com.google.android.gms.common.internal.a0;
import com.google.android.gms.common.internal.e;
import com.google.android.gms.common.internal.e0;
import com.google.android.gms.common.internal.o;
import com.google.android.gms.common.internal.p;
import com.google.android.gms.common.internal.y;
import com.google.android.gms.common.util.v;
import com.google.android.gms.tasks.k;
import com.google.android.gms.tasks.l;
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
/* loaded from: classes.dex */
public class g implements Handler.Callback {
    public static final Status B0 = new Status(4, "Sign-out occurred while this API call was in progress.");
    private static final Status C0 = new Status(4, "The user must be signed in to make this API call.");
    private static final Object D0 = new Object();
    @GuardedBy("lock")
    private static g E0;
    private final Handler A0;
    private final Context r0;
    private final d s0;
    private final o t0;
    private long o0 = DefaultRenderersFactory.e;
    private long p0 = 120000;
    private long q0 = s.f;
    private final AtomicInteger u0 = new AtomicInteger(1);
    private final AtomicInteger v0 = new AtomicInteger(0);
    private final Map<z2<?>, a<?>> w0 = new ConcurrentHashMap(5, 0.75f, 1);
    @GuardedBy("lock")
    private e0 x0 = null;
    @GuardedBy("lock")
    private final Set<z2<?>> y0 = new b.b.b();
    private final Set<z2<?>> z0 = new b.b.b();

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class c implements i2, e.c {

        /* renamed from: a  reason: collision with root package name */
        private final a.f f5815a;

        /* renamed from: b  reason: collision with root package name */
        private final z2<?> f5816b;

        /* renamed from: c  reason: collision with root package name */
        private p f5817c = null;

        /* renamed from: d  reason: collision with root package name */
        private Set<Scope> f5818d = null;
        private boolean e = false;

        public c(a.f fVar, z2<?> z2Var) {
            this.f5815a = fVar;
            this.f5816b = z2Var;
        }

        @Override // com.google.android.gms.common.internal.e.c
        public final void a(@NonNull ConnectionResult connectionResult) {
            g.this.A0.post(new p1(this, connectionResult));
        }

        @Override // com.google.android.gms.common.api.internal.i2
        @WorkerThread
        public final void b(ConnectionResult connectionResult) {
            ((a) g.this.w0.get(this.f5816b)).b(connectionResult);
        }

        @Override // com.google.android.gms.common.api.internal.i2
        @WorkerThread
        public final void a(p pVar, Set<Scope> set) {
            if (pVar == null || set == null) {
                Log.wtf("GoogleApiManager", "Received null response from onSignInSuccess", new Exception());
                b(new ConnectionResult(4));
                return;
            }
            this.f5817c = pVar;
            this.f5818d = set;
            a();
        }

        /* JADX INFO: Access modifiers changed from: private */
        @WorkerThread
        public final void a() {
            p pVar;
            if (this.e && (pVar = this.f5817c) != null) {
                this.f5815a.a(pVar, this.f5818d);
            }
        }
    }

    @KeepForSdk
    private g(Context context, Looper looper, d dVar) {
        this.r0 = context;
        this.A0 = new com.google.android.gms.internal.base.o(looper, this);
        this.s0 = dVar;
        this.t0 = new o(dVar);
        Handler handler = this.A0;
        handler.sendMessage(handler.obtainMessage(6));
    }

    public static g a(Context context) {
        g gVar;
        synchronized (D0) {
            if (E0 == null) {
                HandlerThread handlerThread = new HandlerThread("GoogleApiHandler", 9);
                handlerThread.start();
                E0 = new g(context.getApplicationContext(), handlerThread.getLooper(), d.a());
            }
            gVar = E0;
        }
        return gVar;
    }

    @WorkerThread
    private final void c(h<?> hVar) {
        z2<?> i = hVar.i();
        a<?> aVar = this.w0.get(i);
        if (aVar == null) {
            aVar = new a<>(hVar);
            this.w0.put(i, aVar);
        }
        if (aVar.d()) {
            this.z0.add(i);
        }
        aVar.a();
    }

    @KeepForSdk
    public static void d() {
        synchronized (D0) {
            if (E0 != null) {
                g gVar = E0;
                gVar.v0.incrementAndGet();
                gVar.A0.sendMessageAtFrontOfQueue(gVar.A0.obtainMessage(10));
            }
        }
    }

    public static g e() {
        g gVar;
        synchronized (D0) {
            a0.a(E0, "Must guarantee manager is non-null before using getInstance");
            gVar = E0;
        }
        return gVar;
    }

    public final int b() {
        return this.u0.getAndIncrement();
    }

    @Override // android.os.Handler.Callback
    @WorkerThread
    public boolean handleMessage(Message message) {
        a<?> aVar;
        int i = message.what;
        long j = m.h;
        switch (i) {
            case 1:
                if (((Boolean) message.obj).booleanValue()) {
                    j = s.f;
                }
                this.q0 = j;
                this.A0.removeMessages(12);
                for (z2<?> z2Var : this.w0.keySet()) {
                    Handler handler = this.A0;
                    handler.sendMessageDelayed(handler.obtainMessage(12, z2Var), this.q0);
                }
                break;
            case 2:
                b3 b3Var = (b3) message.obj;
                Iterator<z2<?>> it = b3Var.b().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    } else {
                        z2<?> next = it.next();
                        a<?> aVar2 = this.w0.get(next);
                        if (aVar2 == null) {
                            b3Var.a(next, new ConnectionResult(13), null);
                            break;
                        } else if (aVar2.c()) {
                            b3Var.a(next, ConnectionResult.O0, aVar2.f().d());
                        } else if (aVar2.k() != null) {
                            b3Var.a(next, aVar2.k(), null);
                        } else {
                            aVar2.a(b3Var);
                            aVar2.a();
                        }
                    }
                }
            case 3:
                for (a<?> aVar3 : this.w0.values()) {
                    aVar3.j();
                    aVar3.a();
                }
                break;
            case 4:
            case 8:
            case 13:
                v1 v1Var = (v1) message.obj;
                a<?> aVar4 = this.w0.get(v1Var.f5893c.i());
                if (aVar4 == null) {
                    c(v1Var.f5893c);
                    aVar4 = this.w0.get(v1Var.f5893c.i());
                }
                if (!aVar4.d() || this.v0.get() == v1Var.f5892b) {
                    aVar4.a(v1Var.f5891a);
                    break;
                } else {
                    v1Var.f5891a.a(B0);
                    aVar4.h();
                    break;
                }
                break;
            case 5:
                int i2 = message.arg1;
                ConnectionResult connectionResult = (ConnectionResult) message.obj;
                Iterator<a<?>> it2 = this.w0.values().iterator();
                while (true) {
                    if (it2.hasNext()) {
                        aVar = it2.next();
                        if (aVar.b() == i2) {
                        }
                    } else {
                        aVar = null;
                    }
                }
                if (aVar != null) {
                    String b2 = this.s0.b(connectionResult.X());
                    String Y = connectionResult.Y();
                    StringBuilder sb = new StringBuilder(String.valueOf(b2).length() + 69 + String.valueOf(Y).length());
                    sb.append("Error resolution was canceled by the user, original error message: ");
                    sb.append(b2);
                    sb.append(": ");
                    sb.append(Y);
                    aVar.a(new Status(17, sb.toString()));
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
                if (v.c() && (this.r0.getApplicationContext() instanceof Application)) {
                    com.google.android.gms.common.api.internal.c.a((Application) this.r0.getApplicationContext());
                    com.google.android.gms.common.api.internal.c.b().a(new j1(this));
                    if (!com.google.android.gms.common.api.internal.c.b().a(true)) {
                        this.q0 = m.h;
                        break;
                    }
                }
                break;
            case 7:
                c((h) message.obj);
                break;
            case 9:
                if (this.w0.containsKey(message.obj)) {
                    this.w0.get(message.obj).e();
                    break;
                }
                break;
            case 10:
                for (z2<?> z2Var2 : this.z0) {
                    this.w0.remove(z2Var2).h();
                }
                this.z0.clear();
                break;
            case 11:
                if (this.w0.containsKey(message.obj)) {
                    this.w0.get(message.obj).g();
                    break;
                }
                break;
            case 12:
                if (this.w0.containsKey(message.obj)) {
                    this.w0.get(message.obj).l();
                    break;
                }
                break;
            case 14:
                f0 f0Var = (f0) message.obj;
                z2<?> b3 = f0Var.b();
                if (!this.w0.containsKey(b3)) {
                    f0Var.a().a((l<Boolean>) false);
                    break;
                } else {
                    f0Var.a().a((l<Boolean>) Boolean.valueOf(this.w0.get(b3).a(false)));
                    break;
                }
            case 15:
                b bVar = (b) message.obj;
                if (this.w0.containsKey(bVar.f5813a)) {
                    this.w0.get(bVar.f5813a).a(bVar);
                    break;
                }
                break;
            case 16:
                b bVar2 = (b) message.obj;
                if (this.w0.containsKey(bVar2.f5813a)) {
                    this.w0.get(bVar2.f5813a).b(bVar2);
                    break;
                }
                break;
            default:
                StringBuilder sb3 = new StringBuilder(31);
                sb3.append("Unknown message id: ");
                sb3.append(i);
                Log.w("GoogleApiManager", sb3.toString());
                return false;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void b(@NonNull e0 e0Var) {
        synchronized (D0) {
            if (this.x0 == e0Var) {
                this.x0 = null;
                this.y0.clear();
            }
        }
    }

    /* loaded from: classes.dex */
    public class a<O extends a.d> implements i.b, i.c, i3 {

        /* renamed from: d  reason: collision with root package name */
        private final a.f f5812d;
        private final a.b e;
        private final z2<O> f;
        private final b0 g;
        private final int j;
        private final f2 k;
        private boolean l;

        /* renamed from: c  reason: collision with root package name */
        private final Queue<a1> f5811c = new LinkedList();
        private final Set<b3> h = new HashSet();
        private final Map<l.a<?>, w1> i = new HashMap();
        private final List<b> m = new ArrayList();
        private ConnectionResult n = null;

        @WorkerThread
        public a(h<O> hVar) {
            this.f5812d = hVar.a(g.this.A0.getLooper(), this);
            a.f fVar = this.f5812d;
            if (fVar instanceof e0) {
                this.e = ((e0) fVar).C();
            } else {
                this.e = fVar;
            }
            this.f = hVar.i();
            this.g = new b0();
            this.j = hVar.g();
            if (this.f5812d.k()) {
                this.k = hVar.a(g.this.r0, g.this.A0);
            } else {
                this.k = null;
            }
        }

        @WorkerThread
        private final boolean c(@NonNull ConnectionResult connectionResult) {
            synchronized (g.D0) {
                if (g.this.x0 == null || !g.this.y0.contains(this.f)) {
                    return false;
                }
                g.this.x0.b(connectionResult, this.j);
                return true;
            }
        }

        @WorkerThread
        private final void d(ConnectionResult connectionResult) {
            for (b3 b3Var : this.h) {
                String str = null;
                if (y.a(connectionResult, ConnectionResult.O0)) {
                    str = this.f5812d.d();
                }
                b3Var.a(this.f, connectionResult, str);
            }
            this.h.clear();
        }

        /* JADX INFO: Access modifiers changed from: private */
        @WorkerThread
        public final void n() {
            j();
            d(ConnectionResult.O0);
            q();
            Iterator<w1> it = this.i.values().iterator();
            while (it.hasNext()) {
                w1 next = it.next();
                if (a(next.f5900a.c()) != null) {
                    it.remove();
                } else {
                    try {
                        next.f5900a.a(this.e, new com.google.android.gms.tasks.l<>());
                    } catch (DeadObjectException unused) {
                        g(1);
                        this.f5812d.disconnect();
                    } catch (RemoteException unused2) {
                        it.remove();
                    }
                }
            }
            p();
            r();
        }

        /* JADX INFO: Access modifiers changed from: private */
        @WorkerThread
        public final void o() {
            j();
            this.l = true;
            this.g.c();
            g.this.A0.sendMessageDelayed(Message.obtain(g.this.A0, 9, this.f), g.this.o0);
            g.this.A0.sendMessageDelayed(Message.obtain(g.this.A0, 11, this.f), g.this.p0);
            g.this.t0.a();
        }

        @WorkerThread
        private final void p() {
            ArrayList arrayList = new ArrayList(this.f5811c);
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                a1 a1Var = (a1) obj;
                if (!this.f5812d.isConnected()) {
                    return;
                }
                if (b(a1Var)) {
                    this.f5811c.remove(a1Var);
                }
            }
        }

        @WorkerThread
        private final void q() {
            if (this.l) {
                g.this.A0.removeMessages(11, this.f);
                g.this.A0.removeMessages(9, this.f);
                this.l = false;
            }
        }

        private final void r() {
            g.this.A0.removeMessages(12, this.f);
            g.this.A0.sendMessageDelayed(g.this.A0.obtainMessage(12, this.f), g.this.q0);
        }

        @Override // com.google.android.gms.common.api.i.b
        public final void a(@Nullable Bundle bundle) {
            if (Looper.myLooper() == g.this.A0.getLooper()) {
                n();
            } else {
                g.this.A0.post(new k1(this));
            }
        }

        @WorkerThread
        public final void b(@NonNull ConnectionResult connectionResult) {
            a0.a(g.this.A0);
            this.f5812d.disconnect();
            a(connectionResult);
        }

        @WorkerThread
        public final void e() {
            a0.a(g.this.A0);
            if (this.l) {
                a();
            }
        }

        public final a.f f() {
            return this.f5812d;
        }

        @Override // com.google.android.gms.common.api.i.b
        public final void g(int i) {
            if (Looper.myLooper() == g.this.A0.getLooper()) {
                o();
            } else {
                g.this.A0.post(new l1(this));
            }
        }

        @WorkerThread
        public final void h() {
            a0.a(g.this.A0);
            a(g.B0);
            this.g.b();
            for (l.a aVar : (l.a[]) this.i.keySet().toArray(new l.a[this.i.size()])) {
                a(new y2(aVar, new com.google.android.gms.tasks.l()));
            }
            d(new ConnectionResult(4));
            if (this.f5812d.isConnected()) {
                this.f5812d.a(new n1(this));
            }
        }

        public final Map<l.a<?>, w1> i() {
            return this.i;
        }

        @WorkerThread
        public final void j() {
            a0.a(g.this.A0);
            this.n = null;
        }

        @WorkerThread
        public final ConnectionResult k() {
            a0.a(g.this.A0);
            return this.n;
        }

        @WorkerThread
        public final boolean l() {
            return a(true);
        }

        final c.c.a.a.g.e m() {
            f2 f2Var = this.k;
            if (f2Var == null) {
                return null;
            }
            return f2Var.v();
        }

        @WorkerThread
        private final boolean b(a1 a1Var) {
            if (!(a1Var instanceof a2)) {
                c(a1Var);
                return true;
            }
            a2 a2Var = (a2) a1Var;
            Feature a2 = a(a2Var.b((a<?>) this));
            if (a2 == null) {
                c(a1Var);
                return true;
            } else if (a2Var.c(this)) {
                b bVar = new b(this.f, a2, null);
                int indexOf = this.m.indexOf(bVar);
                if (indexOf >= 0) {
                    b bVar2 = this.m.get(indexOf);
                    g.this.A0.removeMessages(15, bVar2);
                    g.this.A0.sendMessageDelayed(Message.obtain(g.this.A0, 15, bVar2), g.this.o0);
                    return false;
                }
                this.m.add(bVar);
                g.this.A0.sendMessageDelayed(Message.obtain(g.this.A0, 15, bVar), g.this.o0);
                g.this.A0.sendMessageDelayed(Message.obtain(g.this.A0, 16, bVar), g.this.p0);
                ConnectionResult connectionResult = new ConnectionResult(2, null);
                if (c(connectionResult)) {
                    return false;
                }
                g.this.b(connectionResult, this.j);
                return false;
            } else {
                a2Var.a(new UnsupportedApiCallException(a2));
                return false;
            }
        }

        @Override // com.google.android.gms.common.api.internal.i3
        public final void a(ConnectionResult connectionResult, com.google.android.gms.common.api.a<?> aVar, boolean z) {
            if (Looper.myLooper() == g.this.A0.getLooper()) {
                a(connectionResult);
            } else {
                g.this.A0.post(new m1(this, connectionResult));
            }
        }

        @WorkerThread
        public final void g() {
            Status status;
            a0.a(g.this.A0);
            if (this.l) {
                q();
                if (g.this.s0.d(g.this.r0) == 18) {
                    status = new Status(8, "Connection timed out while waiting for Google Play services update to complete.");
                } else {
                    status = new Status(8, "API failed to connect while resuming due to an unknown error.");
                }
                a(status);
                this.f5812d.disconnect();
            }
        }

        public final boolean d() {
            return this.f5812d.k();
        }

        @WorkerThread
        private final void c(a1 a1Var) {
            a1Var.a(this.g, d());
            try {
                a1Var.a((a<?>) this);
            } catch (DeadObjectException unused) {
                g(1);
                this.f5812d.disconnect();
            }
        }

        @Override // com.google.android.gms.common.api.i.c
        @WorkerThread
        public final void a(@NonNull ConnectionResult connectionResult) {
            a0.a(g.this.A0);
            f2 f2Var = this.k;
            if (f2Var != null) {
                f2Var.w();
            }
            j();
            g.this.t0.a();
            d(connectionResult);
            if (connectionResult.X() == 4) {
                a(g.C0);
            } else if (this.f5811c.isEmpty()) {
                this.n = connectionResult;
            } else if (!c(connectionResult) && !g.this.b(connectionResult, this.j)) {
                if (connectionResult.X() == 18) {
                    this.l = true;
                }
                if (this.l) {
                    g.this.A0.sendMessageDelayed(Message.obtain(g.this.A0, 9, this.f), g.this.o0);
                    return;
                }
                String a2 = this.f.a();
                StringBuilder sb = new StringBuilder(String.valueOf(a2).length() + 38);
                sb.append("API: ");
                sb.append(a2);
                sb.append(" is not available on this device.");
                a(new Status(17, sb.toString()));
            }
        }

        final boolean c() {
            return this.f5812d.isConnected();
        }

        @WorkerThread
        public final void a(a1 a1Var) {
            a0.a(g.this.A0);
            if (!this.f5812d.isConnected()) {
                this.f5811c.add(a1Var);
                ConnectionResult connectionResult = this.n;
                if (connectionResult == null || !connectionResult.a0()) {
                    a();
                } else {
                    a(this.n);
                }
            } else if (b(a1Var)) {
                r();
            } else {
                this.f5811c.add(a1Var);
            }
        }

        public final int b() {
            return this.j;
        }

        /* JADX INFO: Access modifiers changed from: private */
        @WorkerThread
        public final void b(b bVar) {
            Feature[] b2;
            if (this.m.remove(bVar)) {
                g.this.A0.removeMessages(15, bVar);
                g.this.A0.removeMessages(16, bVar);
                Feature feature = bVar.f5814b;
                ArrayList arrayList = new ArrayList(this.f5811c.size());
                for (a1 a1Var : this.f5811c) {
                    if ((a1Var instanceof a2) && (b2 = ((a2) a1Var).b((a<?>) this)) != null && com.google.android.gms.common.util.b.b(b2, feature)) {
                        arrayList.add(a1Var);
                    }
                }
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    a1 a1Var2 = (a1) obj;
                    this.f5811c.remove(a1Var2);
                    a1Var2.a(new UnsupportedApiCallException(feature));
                }
            }
        }

        @WorkerThread
        public final void a(Status status) {
            a0.a(g.this.A0);
            for (a1 a1Var : this.f5811c) {
                a1Var.a(status);
            }
            this.f5811c.clear();
        }

        /* JADX INFO: Access modifiers changed from: private */
        @WorkerThread
        public final boolean a(boolean z) {
            a0.a(g.this.A0);
            if (!this.f5812d.isConnected() || this.i.size() != 0) {
                return false;
            }
            if (this.g.a()) {
                if (z) {
                    r();
                }
                return false;
            }
            this.f5812d.disconnect();
            return true;
        }

        @WorkerThread
        public final void a() {
            a0.a(g.this.A0);
            if (!this.f5812d.isConnected() && !this.f5812d.a()) {
                int a2 = g.this.t0.a(g.this.r0, this.f5812d);
                if (a2 != 0) {
                    a(new ConnectionResult(a2, null));
                    return;
                }
                c cVar = new c(this.f5812d, this.f);
                if (this.f5812d.k()) {
                    this.k.a(cVar);
                }
                this.f5812d.a(cVar);
            }
        }

        @WorkerThread
        public final void a(b3 b3Var) {
            a0.a(g.this.A0);
            this.h.add(b3Var);
        }

        @Nullable
        @WorkerThread
        private final Feature a(@Nullable Feature[] featureArr) {
            if (!(featureArr == null || featureArr.length == 0)) {
                Feature[] i = this.f5812d.i();
                if (i == null) {
                    i = new Feature[0];
                }
                b.b.a aVar = new b.b.a(i.length);
                for (Feature feature : i) {
                    aVar.put(feature.X(), Long.valueOf(feature.getVersion()));
                }
                for (Feature feature2 : featureArr) {
                    if (!aVar.containsKey(feature2.X()) || ((Long) aVar.get(feature2.X())).longValue() < feature2.getVersion()) {
                        return feature2;
                    }
                }
            }
            return null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        @WorkerThread
        public final void a(b bVar) {
            if (!this.m.contains(bVar) || this.l) {
                return;
            }
            if (!this.f5812d.isConnected()) {
                a();
            } else {
                p();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        private final z2<?> f5813a;

        /* renamed from: b  reason: collision with root package name */
        private final Feature f5814b;

        private b(z2<?> z2Var, Feature feature) {
            this.f5813a = z2Var;
            this.f5814b = feature;
        }

        public final boolean equals(Object obj) {
            if (obj != null && (obj instanceof b)) {
                b bVar = (b) obj;
                if (y.a(this.f5813a, bVar.f5813a) && y.a(this.f5814b, bVar.f5814b)) {
                    return true;
                }
            }
            return false;
        }

        public final int hashCode() {
            return y.a(this.f5813a, this.f5814b);
        }

        public final String toString() {
            return y.a(this).a(CacheEntity.KEY, this.f5813a).a("feature", this.f5814b).toString();
        }

        /* synthetic */ b(z2 z2Var, Feature feature, j1 j1Var) {
            this(z2Var, feature);
        }
    }

    public final k<Boolean> b(h<?> hVar) {
        f0 f0Var = new f0(hVar.i());
        Handler handler = this.A0;
        handler.sendMessage(handler.obtainMessage(14, f0Var));
        return f0Var.a().a();
    }

    public final void c() {
        Handler handler = this.A0;
        handler.sendMessage(handler.obtainMessage(3));
    }

    public final void a(h<?> hVar) {
        Handler handler = this.A0;
        handler.sendMessage(handler.obtainMessage(7, hVar));
    }

    final boolean b(ConnectionResult connectionResult, int i) {
        return this.s0.a(this.r0, connectionResult, i);
    }

    public final void a(@NonNull e0 e0Var) {
        synchronized (D0) {
            if (this.x0 != e0Var) {
                this.x0 = e0Var;
                this.y0.clear();
            }
            this.y0.addAll(e0Var.h());
        }
    }

    public final k<Map<z2<?>, String>> a(Iterable<? extends h<?>> iterable) {
        b3 b3Var = new b3(iterable);
        Handler handler = this.A0;
        handler.sendMessage(handler.obtainMessage(2, b3Var));
        return b3Var.a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void a() {
        this.v0.incrementAndGet();
        Handler handler = this.A0;
        handler.sendMessage(handler.obtainMessage(10));
    }

    public final <O extends a.d> void a(h<O> hVar, int i, d.a<? extends com.google.android.gms.common.api.p, a.b> aVar) {
        v2 v2Var = new v2(i, aVar);
        Handler handler = this.A0;
        handler.sendMessage(handler.obtainMessage(4, new v1(v2Var, this.v0.get(), hVar)));
    }

    public final <O extends a.d, ResultT> void a(h<O> hVar, int i, w<a.b, ResultT> wVar, com.google.android.gms.tasks.l<ResultT> lVar, u uVar) {
        x2 x2Var = new x2(i, wVar, lVar, uVar);
        Handler handler = this.A0;
        handler.sendMessage(handler.obtainMessage(4, new v1(x2Var, this.v0.get(), hVar)));
    }

    public final <O extends a.d> k<Void> a(@NonNull h<O> hVar, @NonNull p<a.b, ?> pVar, @NonNull y<a.b, ?> yVar) {
        com.google.android.gms.tasks.l lVar = new com.google.android.gms.tasks.l();
        w2 w2Var = new w2(new w1(pVar, yVar), lVar);
        Handler handler = this.A0;
        handler.sendMessage(handler.obtainMessage(8, new v1(w2Var, this.v0.get(), hVar)));
        return lVar.a();
    }

    public final <O extends a.d> k<Boolean> a(@NonNull h<O> hVar, @NonNull l.a<?> aVar) {
        com.google.android.gms.tasks.l lVar = new com.google.android.gms.tasks.l();
        y2 y2Var = new y2(aVar, lVar);
        Handler handler = this.A0;
        handler.sendMessage(handler.obtainMessage(13, new v1(y2Var, this.v0.get(), hVar)));
        return lVar.a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final PendingIntent a(z2<?> z2Var, int i) {
        c.c.a.a.g.e m;
        a<?> aVar = this.w0.get(z2Var);
        if (aVar == null || (m = aVar.m()) == null) {
            return null;
        }
        return PendingIntent.getActivity(this.r0, i, m.j(), 134217728);
    }

    public final void a(ConnectionResult connectionResult, int i) {
        if (!b(connectionResult, i)) {
            Handler handler = this.A0;
            handler.sendMessage(handler.obtainMessage(5, i, 0, connectionResult));
        }
    }
}
