package okhttp3.internal.connection;

import java.io.IOException;
import java.lang.ref.Reference;
import java.net.Proxy;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import okhttp3.Address;
import okhttp3.Route;
import okhttp3.internal.Util;
import okhttp3.internal.connection.RealConnectionPool;
import okhttp3.internal.connection.Transmitter;
import okhttp3.internal.platform.Platform;

/* loaded from: classes3.dex */
public final class RealConnectionPool {

    /* renamed from: a */
    public static final Executor f41824a = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60, TimeUnit.SECONDS, new SynchronousQueue(), Util.m3062a("OkHttp ConnectionPool", true));

    /* renamed from: b */
    public final int f41825b;

    /* renamed from: c */
    public final long f41826c;

    /* renamed from: d */
    public final Runnable f41827d = new Runnable() { // from class: d.a.a.a
        @Override // java.lang.Runnable
        public final void run() {
            RealConnectionPool.this.m2927a();
        }
    };

    /* renamed from: e */
    public final Deque<RealConnection> f41828e = new ArrayDeque();

    /* renamed from: f */
    public final RouteDatabase f41829f = new RouteDatabase();

    /* renamed from: g */
    public boolean f41830g;

    public RealConnectionPool(int i, long j, TimeUnit timeUnit) {
        this.f41825b = i;
        this.f41826c = timeUnit.toNanos(j);
        if (j <= 0) {
            throw new IllegalArgumentException("keepAliveDuration <= 0: " + j);
        }
    }

    /* renamed from: a */
    public /* synthetic */ void m2927a() {
        while (true) {
            long a = m2926a(System.nanoTime());
            if (a != -1) {
                if (a > 0) {
                    long j = a / 1000000;
                    long j2 = a - (1000000 * j);
                    synchronized (this) {
                        try {
                            wait(j, (int) j2);
                        } catch (InterruptedException unused) {
                        }
                    }
                }
            } else {
                return;
            }
        }
    }

    /* renamed from: b */
    public void m2921b(RealConnection realConnection) {
        if (!this.f41830g) {
            this.f41830g = true;
            f41824a.execute(this.f41827d);
        }
        this.f41828e.add(realConnection);
    }

    /* renamed from: a */
    public boolean m2925a(Address address, Transmitter transmitter, List<Route> list, boolean z) {
        for (RealConnection realConnection : this.f41828e) {
            if (!z || realConnection.m2931e()) {
                if (realConnection.m2941a(address, list)) {
                    transmitter.m2897a(realConnection);
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: a */
    public boolean m2923a(RealConnection realConnection) {
        if (realConnection.f41816k || this.f41825b == 0) {
            this.f41828e.remove(realConnection);
            return true;
        }
        notifyAll();
        return false;
    }

    /* renamed from: a */
    public long m2926a(long j) {
        synchronized (this) {
            RealConnection realConnection = null;
            long j2 = Long.MIN_VALUE;
            int i = 0;
            int i2 = 0;
            for (RealConnection realConnection2 : this.f41828e) {
                if (m2922a(realConnection2, j) > 0) {
                    i2++;
                } else {
                    i++;
                    long j3 = j - realConnection2.f41822q;
                    if (j3 > j2) {
                        realConnection = realConnection2;
                        j2 = j3;
                    }
                }
            }
            if (j2 < this.f41826c && i <= this.f41825b) {
                if (i > 0) {
                    return this.f41826c - j2;
                } else if (i2 > 0) {
                    return this.f41826c;
                } else {
                    this.f41830g = false;
                    return -1L;
                }
            }
            this.f41828e.remove(realConnection);
            Util.m3058a(realConnection.m2928h());
            return 0L;
        }
    }

    /* renamed from: a */
    public final int m2922a(RealConnection realConnection, long j) {
        List<Reference<Transmitter>> list = realConnection.f41821p;
        int i = 0;
        while (i < list.size()) {
            Reference<Transmitter> reference = list.get(i);
            if (reference.get() != null) {
                i++;
            } else {
                Platform.m2614d().mo2629a("A connection to " + realConnection.m2929g().m3095a().m3426k() + " was leaked. Did you forget to close a response body?", ((Transmitter.TransmitterReference) reference).f41859a);
                list.remove(i);
                realConnection.f41816k = true;
                if (list.isEmpty()) {
                    realConnection.f41822q = j - this.f41826c;
                    return 0;
                }
            }
        }
        return list.size();
    }

    /* renamed from: a */
    public void m2924a(Route route, IOException iOException) {
        if (route.m3094b().type() != Proxy.Type.DIRECT) {
            Address a = route.m3095a();
            a.m3429h().connectFailed(a.m3426k().m3256o(), route.m3094b().address(), iOException);
        }
        this.f41829f.m2919b(route);
    }
}
