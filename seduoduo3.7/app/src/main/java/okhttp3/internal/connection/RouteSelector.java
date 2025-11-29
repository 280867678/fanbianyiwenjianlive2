package okhttp3.internal.connection;

import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.SocketAddress;
import java.net.SocketException;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.NoSuchElementException;
import okhttp3.Address;
import okhttp3.Call;
import okhttp3.EventListener;
import okhttp3.HttpUrl;
import okhttp3.Route;
import okhttp3.internal.Util;

/* loaded from: classes3.dex */
public final class RouteSelector {

    /* renamed from: a */
    public final Address f41834a;

    /* renamed from: b */
    public final RouteDatabase f41835b;

    /* renamed from: c */
    public final Call f41836c;

    /* renamed from: d */
    public final EventListener f41837d;

    /* renamed from: f */
    public int f41839f;

    /* renamed from: e */
    public List<Proxy> f41838e = Collections.emptyList();

    /* renamed from: g */
    public List<InetSocketAddress> f41840g = Collections.emptyList();

    /* renamed from: h */
    public final List<Route> f41841h = new ArrayList();

    /* loaded from: classes3.dex */
    public static final class Selection {

        /* renamed from: a */
        public final List<Route> f41842a;

        /* renamed from: b */
        public int f41843b = 0;

        public Selection(List<Route> list) {
            this.f41842a = list;
        }

        /* renamed from: a */
        public List<Route> m2907a() {
            return new ArrayList(this.f41842a);
        }

        /* renamed from: b */
        public boolean m2906b() {
            return this.f41843b < this.f41842a.size();
        }

        /* renamed from: c */
        public Route m2905c() {
            if (m2906b()) {
                List<Route> list = this.f41842a;
                int i = this.f41843b;
                this.f41843b = i + 1;
                return list.get(i);
            }
            throw new NoSuchElementException();
        }
    }

    public RouteSelector(Address address, RouteDatabase routeDatabase, Call call, EventListener eventListener) {
        this.f41834a = address;
        this.f41835b = routeDatabase;
        this.f41836c = call;
        this.f41837d = eventListener;
        m2911a(address.m3426k(), address.m3431f());
    }

    /* renamed from: a */
    public boolean m2914a() {
        return m2910b() || !this.f41841h.isEmpty();
    }

    /* renamed from: b */
    public final boolean m2910b() {
        return this.f41839f < this.f41838e.size();
    }

    /* renamed from: c */
    public Selection m2909c() throws IOException {
        if (m2914a()) {
            ArrayList arrayList = new ArrayList();
            while (m2910b()) {
                Proxy d = m2908d();
                int size = this.f41840g.size();
                for (int i = 0; i < size; i++) {
                    Route route = new Route(this.f41834a, d, this.f41840g.get(i));
                    if (this.f41835b.m2918c(route)) {
                        this.f41841h.add(route);
                    } else {
                        arrayList.add(route);
                    }
                }
                if (!arrayList.isEmpty()) {
                    break;
                }
            }
            if (arrayList.isEmpty()) {
                arrayList.addAll(this.f41841h);
                this.f41841h.clear();
            }
            return new Selection(arrayList);
        }
        throw new NoSuchElementException();
    }

    /* renamed from: d */
    public final Proxy m2908d() throws IOException {
        if (m2910b()) {
            List<Proxy> list = this.f41838e;
            int i = this.f41839f;
            this.f41839f = i + 1;
            Proxy proxy = list.get(i);
            m2912a(proxy);
            return proxy;
        }
        throw new SocketException("No route to " + this.f41834a.m3426k().m3264g() + "; exhausted proxy configurations: " + this.f41838e);
    }

    /* renamed from: a */
    public final void m2911a(HttpUrl httpUrl, Proxy proxy) {
        if (proxy != null) {
            this.f41838e = Collections.singletonList(proxy);
        } else {
            List<Proxy> select = this.f41834a.m3429h().select(httpUrl.m3256o());
            this.f41838e = (select == null || select.isEmpty()) ? Util.m3047a(Proxy.NO_PROXY) : Util.m3055a(select);
        }
        this.f41839f = 0;
    }

    /* renamed from: a */
    public final void m2912a(Proxy proxy) throws IOException {
        String str;
        int i;
        this.f41840g = new ArrayList();
        if (proxy.type() == Proxy.Type.DIRECT || proxy.type() == Proxy.Type.SOCKS) {
            str = this.f41834a.m3426k().m3264g();
            i = this.f41834a.m3426k().m3260k();
        } else {
            SocketAddress address = proxy.address();
            if (address instanceof InetSocketAddress) {
                InetSocketAddress inetSocketAddress = (InetSocketAddress) address;
                str = m2913a(inetSocketAddress);
                i = inetSocketAddress.getPort();
            } else {
                throw new IllegalArgumentException("Proxy.address() is not an InetSocketAddress: " + address.getClass());
            }
        }
        if (i < 1 || i > 65535) {
            throw new SocketException("No route to " + str + ":" + i + "; port is out of range");
        } else if (proxy.type() == Proxy.Type.SOCKS) {
            this.f41840g.add(InetSocketAddress.createUnresolved(str, i));
        } else {
            this.f41837d.m3342a(this.f41836c, str);
            List<InetAddress> lookup = this.f41834a.m3434c().lookup(str);
            if (!lookup.isEmpty()) {
                this.f41837d.m3341a(this.f41836c, str, lookup);
                int size = lookup.size();
                for (int i2 = 0; i2 < size; i2++) {
                    this.f41840g.add(new InetSocketAddress(lookup.get(i2), i));
                }
                return;
            }
            throw new UnknownHostException(this.f41834a.m3434c() + " returned no addresses for " + str);
        }
    }

    /* renamed from: a */
    public static String m2913a(InetSocketAddress inetSocketAddress) {
        InetAddress address = inetSocketAddress.getAddress();
        if (address == null) {
            return inetSocketAddress.getHostName();
        }
        return address.getHostAddress();
    }
}
