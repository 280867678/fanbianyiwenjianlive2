package tencent.p425mt;

import java.io.IOException;
import java.lang.ref.Reference;
import java.net.Proxy;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import javax.annotation.Nullable;
import javax.net.ssl.SSLPeerUnverifiedException;
import tencent.p332jt.Address;
import tencent.p332jt.OkHttpClient;
import tencent.p332jt.Route;
import tencent.p363kt.C3002e;
import tencent.p363kt.Internal;
import tencent.p363kt.ThreadFactoryC3001b;
import tencent.p425mt.Transmitter;
import tencent.p580rt.C5248f;
import tencent.p583s1.outline;
import tencent.p642tt.OkHostnameVerifier;

/* renamed from: tencent.mt.g */
/* loaded from: classes.dex */
public final class RealConnectionPool {

    /* renamed from: g */
    public static final Executor f14041g;

    /* renamed from: a */
    public final int f14042a;

    /* renamed from: b */
    public final long f14043b;

    /* renamed from: c */
    public final Runnable f14044c = new Runnable() { // from class: tencent.mt.a
        @Override // java.lang.Runnable
        public final void run() {
            long j;
            RealConnectionPool gVar = RealConnectionPool.this;
            Objects.requireNonNull(gVar);
            while (true) {
                long nanoTime = System.nanoTime();
                synchronized (gVar) {
                    RealConnection fVar = null;
                    long j2 = Long.MIN_VALUE;
                    int i = 0;
                    int i2 = 0;
                    for (RealConnection fVar2 : gVar.f14045d) {
                        if (gVar.m6957b(fVar2, nanoTime) > 0) {
                            i2++;
                        } else {
                            i++;
                            long j3 = nanoTime - fVar2.f14040q;
                            if (j3 > j2) {
                                fVar = fVar2;
                                j2 = j3;
                            }
                        }
                    }
                    j = gVar.f14043b;
                    if (j2 < j && i <= gVar.f14042a) {
                        if (i > 0) {
                            j -= j2;
                        } else if (i2 <= 0) {
                            gVar.f14047f = false;
                            j = -1;
                        }
                    }
                    gVar.f14045d.remove(fVar);
                    C3002e.m7302f(fVar.f14028e);
                    j = 0;
                }
                if (j == -1) {
                    return;
                }
                if (j > 0) {
                    long j4 = j / 1000000;
                    long j5 = j - (1000000 * j4);
                    synchronized (gVar) {
                        try {
                            gVar.wait(j4, (int) j5);
                        } catch (InterruptedException unused) {
                        }
                    }
                }
            }
        }
    };

    /* renamed from: d */
    public final Deque<RealConnection> f14045d = new ArrayDeque();

    /* renamed from: e */
    public final RouteDatabase f14046e = new RouteDatabase();

    /* renamed from: f */
    public boolean f14047f;

    static {
        TimeUnit timeUnit = TimeUnit.SECONDS;
        SynchronousQueue synchronousQueue = new SynchronousQueue();
        byte[] bArr = C3002e.f12975a;
        f14041g = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60L, timeUnit, synchronousQueue, new ThreadFactoryC3001b("OkHttp ConnectionPool", true));
    }

    public RealConnectionPool(int i, long j, TimeUnit timeUnit) {
        this.f14042a = i;
        this.f14043b = timeUnit.toNanos(j);
        if (j <= 0) {
            throw new IllegalArgumentException(outline.m3665A("keepAliveDuration <= 0: ", j));
        }
    }

    /* renamed from: a */
    public void m6958a(Route l0Var, IOException iOException) {
        if (l0Var.f12228b.type() != Proxy.Type.DIRECT) {
            Address eVar = l0Var.f12227a;
            eVar.f12115g.connectFailed(eVar.f12109a.m7574t(), l0Var.f12228b.address(), iOException);
        }
        RouteDatabase hVar = this.f14046e;
        synchronized (hVar) {
            hVar.f14048a.add(l0Var);
        }
    }

    /* renamed from: b */
    public final int m6957b(RealConnection fVar, long j) {
        List<Reference<Transmitter>> list = fVar.f14039p;
        int i = 0;
        while (i < list.size()) {
            Reference<Transmitter> reference = list.get(i);
            if (reference.get() != null) {
                i++;
            } else {
                StringBuilder T = outline.m3646T("A connection to ");
                T.append(fVar.f14026c.f12227a.f12109a);
                T.append(" was leaked. Did you forget to close a response body?");
                C5248f.f20090a.mo3677o(T.toString(), ((Transmitter.C3323b) reference).f14074a);
                list.remove(i);
                fVar.f14034k = true;
                if (list.isEmpty()) {
                    fVar.f14040q = j - this.f14043b;
                    return 0;
                }
            }
        }
        return list.size();
    }

    /* renamed from: c */
    public boolean m6956c(Address eVar, Transmitter kVar, @Nullable List<Route> list, boolean z) {
        boolean z2;
        Iterator<RealConnection> it = this.f14045d.iterator();
        while (true) {
            boolean z3 = false;
            if (!it.hasNext()) {
                return false;
            }
            RealConnection next = it.next();
            if (!z || next.m6963g()) {
                if (next.f14039p.size() < next.f14038o && !next.f14034k) {
                    Internal cVar = Internal.f12973a;
                    Address eVar2 = next.f14026c.f12227a;
                    Objects.requireNonNull((OkHttpClient.C2774a) cVar);
                    if (eVar2.m7655a(eVar)) {
                        if (!eVar.f12109a.f12293d.equals(next.f14026c.f12227a.f12109a.f12293d)) {
                            if (!(next.f14031h == null || list == null)) {
                                int size = list.size();
                                int i = 0;
                                while (true) {
                                    if (i >= size) {
                                        z2 = false;
                                        break;
                                    }
                                    Route l0Var = list.get(i);
                                    if (l0Var.f12228b.type() == Proxy.Type.DIRECT && next.f14026c.f12228b.type() == Proxy.Type.DIRECT && next.f14026c.f12229c.equals(l0Var.f12229c)) {
                                        z2 = true;
                                        break;
                                    }
                                    i++;
                                }
                                if (z2 && eVar.f12118j == OkHostnameVerifier.f20889a && next.m6959k(eVar.f12109a)) {
                                    try {
                                        eVar.f12119k.m7637a(eVar.f12109a.f12293d, next.f14029f.f12285c);
                                    } catch (SSLPeerUnverifiedException unused) {
                                    }
                                }
                            }
                        }
                        z3 = true;
                    }
                }
                if (z3) {
                    kVar.m6948a(next);
                    return true;
                }
            }
        }
    }
}
