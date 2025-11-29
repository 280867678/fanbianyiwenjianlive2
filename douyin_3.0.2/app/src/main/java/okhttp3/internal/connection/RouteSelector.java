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
import okhttp3.AbstractC6431e;
import okhttp3.Address;
import okhttp3.EventListener;
import okhttp3.HttpUrl;
import okhttp3.Route;
import okhttp3.internal.C6448c;

/* renamed from: okhttp3.internal.connection.e */
/* loaded from: classes2.dex */
public final class RouteSelector {

    /* renamed from: a */
    private final Address f33309a;

    /* renamed from: b */
    private final RouteDatabase f33310b;

    /* renamed from: c */
    private final AbstractC6431e f33311c;

    /* renamed from: d */
    private final EventListener f33312d;

    /* renamed from: f */
    private int f33314f;

    /* renamed from: e */
    private List<Proxy> f33313e = Collections.emptyList();

    /* renamed from: g */
    private List<InetSocketAddress> f33315g = Collections.emptyList();

    /* renamed from: h */
    private final List<Route> f33316h = new ArrayList();

    public RouteSelector(Address aVar, RouteDatabase dVar, AbstractC6431e eVar, EventListener rVar) {
        this.f33309a = aVar;
        this.f33310b = dVar;
        this.f33311c = eVar;
        this.f33312d = rVar;
        m1527a(aVar.m1917a(), aVar.m1909h());
    }

    /* renamed from: a */
    public boolean m1531a() {
        return m1525c() || !this.f33316h.isEmpty();
    }

    /* renamed from: b */
    public C6454a m1526b() throws IOException {
        if (m1531a()) {
            ArrayList arrayList = new ArrayList();
            while (m1525c()) {
                Proxy d = m1524d();
                int size = this.f33315g.size();
                for (int i = 0; i < size; i++) {
                    Route afVar = new Route(this.f33309a, d, this.f33315g.get(i));
                    if (this.f33310b.m1532c(afVar)) {
                        this.f33316h.add(afVar);
                    } else {
                        arrayList.add(afVar);
                    }
                }
                if (!arrayList.isEmpty()) {
                    break;
                }
            }
            if (arrayList.isEmpty()) {
                arrayList.addAll(this.f33316h);
                this.f33316h.clear();
            }
            return new C6454a(arrayList);
        }
        throw new NoSuchElementException();
    }

    /* renamed from: a */
    public void m1528a(Route afVar, IOException iOException) {
        if (!(afVar.m1808b().type() == Proxy.Type.DIRECT || this.f33309a.m1910g() == null)) {
            this.f33309a.m1910g().connectFailed(this.f33309a.m1917a().m1023b(), afVar.m1808b().address(), iOException);
        }
        this.f33310b.m1534a(afVar);
    }

    /* renamed from: a */
    private void m1527a(HttpUrl vVar, Proxy proxy) {
        if (proxy != null) {
            this.f33313e = Collections.singletonList(proxy);
        } else {
            List<Proxy> select = this.f33309a.m1910g().select(vVar.m1023b());
            this.f33313e = (select == null || select.isEmpty()) ? C6448c.m1618a(Proxy.NO_PROXY) : C6448c.m1624a(select);
        }
        this.f33314f = 0;
    }

    /* renamed from: c */
    private boolean m1525c() {
        return this.f33314f < this.f33313e.size();
    }

    /* renamed from: d */
    private Proxy m1524d() throws IOException {
        if (m1525c()) {
            List<Proxy> list = this.f33313e;
            int i = this.f33314f;
            this.f33314f = i + 1;
            Proxy proxy = list.get(i);
            m1529a(proxy);
            return proxy;
        }
        throw new SocketException("No route to " + this.f33309a.m1917a().m1007i() + "; exhausted proxy configurations: " + this.f33313e);
    }

    /* renamed from: a */
    private void m1529a(Proxy proxy) throws IOException {
        String str;
        int i;
        this.f33315g = new ArrayList();
        if (proxy.type() == Proxy.Type.DIRECT || proxy.type() == Proxy.Type.SOCKS) {
            str = this.f33309a.m1917a().m1007i();
            i = this.f33309a.m1917a().m1006j();
        } else {
            SocketAddress address = proxy.address();
            if (address instanceof InetSocketAddress) {
                InetSocketAddress inetSocketAddress = (InetSocketAddress) address;
                str = m1530a(inetSocketAddress);
                i = inetSocketAddress.getPort();
            } else {
                throw new IllegalArgumentException("Proxy.address() is not an InetSocketAddress: " + address.getClass());
            }
        }
        if (i < 1 || i > 65535) {
            throw new SocketException("No route to " + str + ":" + i + "; port is out of range");
        } else if (proxy.type() == Proxy.Type.SOCKS) {
            this.f33315g.add(InetSocketAddress.createUnresolved(str, i));
        } else {
            this.f33312d.m1101a(this.f33311c, str);
            List<InetAddress> a = this.f33309a.m1915b().mo1105a(str);
            if (!a.isEmpty()) {
                this.f33312d.m1100a(this.f33311c, str, a);
                int size = a.size();
                for (int i2 = 0; i2 < size; i2++) {
                    this.f33315g.add(new InetSocketAddress(a.get(i2), i));
                }
                return;
            }
            throw new UnknownHostException(this.f33309a.m1915b() + " returned no addresses for " + str);
        }
    }

    /* renamed from: a */
    static String m1530a(InetSocketAddress inetSocketAddress) {
        InetAddress address = inetSocketAddress.getAddress();
        if (address == null) {
            return inetSocketAddress.getHostName();
        }
        return address.getHostAddress();
    }

    /* compiled from: RouteSelector.java */
    /* renamed from: okhttp3.internal.connection.e$a */
    /* loaded from: classes2.dex */
    public static final class C6454a {

        /* renamed from: a */
        private final List<Route> f33317a;

        /* renamed from: b */
        private int f33318b = 0;

        C6454a(List<Route> list) {
            this.f33317a = list;
        }

        /* renamed from: a */
        public boolean m1523a() {
            return this.f33318b < this.f33317a.size();
        }

        /* renamed from: b */
        public Route m1522b() {
            if (m1523a()) {
                List<Route> list = this.f33317a;
                int i = this.f33318b;
                this.f33318b = i + 1;
                return list.get(i);
            }
            throw new NoSuchElementException();
        }

        /* renamed from: c */
        public List<Route> m1521c() {
            return new ArrayList(this.f33317a);
        }
    }
}
