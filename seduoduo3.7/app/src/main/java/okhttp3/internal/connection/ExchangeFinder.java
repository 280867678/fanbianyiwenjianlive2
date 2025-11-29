package okhttp3.internal.connection;

import java.io.IOException;
import java.net.Socket;
import java.util.List;
import okhttp3.Address;
import okhttp3.Call;
import okhttp3.EventListener;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import okhttp3.Route;
import okhttp3.internal.Util;
import okhttp3.internal.connection.RouteSelector;
import okhttp3.internal.http.ExchangeCodec;

/* loaded from: classes3.dex */
public final class ExchangeFinder {

    /* renamed from: a */
    public final Transmitter f41797a;

    /* renamed from: b */
    public final Address f41798b;

    /* renamed from: c */
    public final RealConnectionPool f41799c;

    /* renamed from: d */
    public final Call f41800d;

    /* renamed from: e */
    public final EventListener f41801e;

    /* renamed from: f */
    public RouteSelector.Selection f41802f;

    /* renamed from: g */
    public final RouteSelector f41803g;

    /* renamed from: h */
    public RealConnection f41804h;

    /* renamed from: i */
    public boolean f41805i;

    /* renamed from: j */
    public Route f41806j;

    public ExchangeFinder(Transmitter transmitter, RealConnectionPool realConnectionPool, Address address, Call call, EventListener eventListener) {
        this.f41797a = transmitter;
        this.f41799c = realConnectionPool;
        this.f41798b = address;
        this.f41800d = call;
        this.f41801e = eventListener;
        this.f41803g = new RouteSelector(address, realConnectionPool.f41829f, call, eventListener);
    }

    /* renamed from: a */
    public ExchangeCodec m2954a(OkHttpClient okHttpClient, Interceptor.Chain chain, boolean z) {
        try {
            return m2955a(chain.mo2859d(), chain.mo2861b(), chain.mo2860c(), okHttpClient.m3194s(), okHttpClient.m3217A(), z).m2939a(okHttpClient, chain);
        } catch (IOException e) {
            m2950e();
            throw new RouteException(e);
        } catch (RouteException e2) {
            m2950e();
            throw e2;
        }
    }

    /* renamed from: b */
    public boolean m2953b() {
        synchronized (this.f41799c) {
            boolean z = true;
            if (this.f41806j != null) {
                return true;
            }
            if (m2951d()) {
                this.f41806j = this.f41797a.f41852i.m2929g();
                return true;
            }
            if ((this.f41802f == null || !this.f41802f.m2906b()) && !this.f41803g.m2914a()) {
                z = false;
            }
            return z;
        }
    }

    /* renamed from: c */
    public boolean m2952c() {
        boolean z;
        synchronized (this.f41799c) {
            z = this.f41805i;
        }
        return z;
    }

    /* renamed from: d */
    public final boolean m2951d() {
        RealConnection realConnection = this.f41797a.f41852i;
        return realConnection != null && realConnection.f41817l == 0 && Util.m3052a(realConnection.m2929g().m3095a().m3426k(), this.f41798b.m3426k());
    }

    /* renamed from: e */
    public void m2950e() {
        synchronized (this.f41799c) {
            this.f41805i = true;
        }
    }

    /* renamed from: a */
    public final RealConnection m2955a(int i, int i2, int i3, int i4, boolean z, boolean z2) throws IOException {
        while (true) {
            RealConnection a = m2956a(i, i2, i3, i4, z);
            synchronized (this.f41799c) {
                if (a.f41818m == 0 && !a.m2931e()) {
                    return a;
                }
                if (a.m2935a(z2)) {
                    return a;
                }
                a.m2930f();
            }
        }
    }

    /* renamed from: a */
    public final RealConnection m2956a(int i, int i2, int i3, int i4, boolean z) throws IOException {
        Socket socket;
        Socket g;
        RealConnection realConnection;
        RealConnection realConnection2;
        Route route;
        RealConnection realConnection3;
        boolean z2;
        boolean z3;
        List<Route> list;
        RouteSelector.Selection selection;
        Route g2;
        synchronized (this.f41799c) {
            if (!this.f41797a.m2891f()) {
                this.f41805i = false;
                realConnection = this.f41797a.f41852i;
                socket = null;
                g = (this.f41797a.f41852i == null || !this.f41797a.f41852i.f41816k) ? null : this.f41797a.m2890g();
                if (this.f41797a.f41852i != null) {
                    realConnection2 = this.f41797a.f41852i;
                    realConnection = null;
                } else {
                    realConnection2 = null;
                }
                if (realConnection2 == null) {
                    if (this.f41799c.m2925a(this.f41798b, this.f41797a, null, false)) {
                        realConnection3 = this.f41797a.f41852i;
                        route = null;
                        z2 = true;
                    } else {
                        if (this.f41806j != null) {
                            g2 = this.f41806j;
                            this.f41806j = null;
                        } else if (m2951d()) {
                            g2 = this.f41797a.f41852i.m2929g();
                        }
                        route = g2;
                        realConnection3 = realConnection2;
                        z2 = false;
                    }
                }
                realConnection3 = realConnection2;
                route = null;
                z2 = false;
            } else {
                throw new IOException("Canceled");
            }
        }
        Util.m3058a(g);
        if (realConnection != null) {
            this.f41801e.m3328b(this.f41800d, realConnection);
        }
        if (z2) {
            this.f41801e.m3337a(this.f41800d, realConnection3);
        }
        if (realConnection3 != null) {
            return realConnection3;
        }
        if (route != null || ((selection = this.f41802f) != null && selection.m2906b())) {
            z3 = false;
        } else {
            this.f41802f = this.f41803g.m2909c();
            z3 = true;
        }
        synchronized (this.f41799c) {
            if (!this.f41797a.m2891f()) {
                if (z3) {
                    list = this.f41802f.m2907a();
                    if (this.f41799c.m2925a(this.f41798b, this.f41797a, list, false)) {
                        realConnection3 = this.f41797a.f41852i;
                        z2 = true;
                    }
                } else {
                    list = null;
                }
                if (!z2) {
                    if (route == null) {
                        route = this.f41802f.m2905c();
                    }
                    realConnection3 = new RealConnection(this.f41799c, route);
                    this.f41804h = realConnection3;
                }
            } else {
                throw new IOException("Canceled");
            }
        }
        if (z2) {
            this.f41801e.m3337a(this.f41800d, realConnection3);
            return realConnection3;
        }
        realConnection3.m2947a(i, i2, i3, i4, z, this.f41800d, this.f41801e);
        this.f41799c.f41829f.m2920a(realConnection3.m2929g());
        synchronized (this.f41799c) {
            this.f41804h = null;
            if (this.f41799c.m2925a(this.f41798b, this.f41797a, list, true)) {
                realConnection3.f41816k = true;
                socket = realConnection3.m2928h();
                realConnection3 = this.f41797a.f41852i;
                this.f41806j = route;
            } else {
                this.f41799c.m2921b(realConnection3);
                this.f41797a.m2897a(realConnection3);
            }
        }
        Util.m3058a(socket);
        this.f41801e.m3337a(this.f41800d, realConnection3);
        return realConnection3;
    }

    /* renamed from: a */
    public RealConnection m2957a() {
        return this.f41804h;
    }
}
