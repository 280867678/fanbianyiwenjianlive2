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
import okhttp3.AbstractC7499e;
import okhttp3.Address;
import okhttp3.EventListener;
import okhttp3.HttpUrl;
import okhttp3.Route;
import okhttp3.internal.C7516c;

/* renamed from: okhttp3.internal.connection.e */
/* loaded from: classes2.dex */
public final class RouteSelector {

    /* renamed from: a */
    private final Address f36827a;

    /* renamed from: b */
    private final RouteDatabase f36828b;

    /* renamed from: c */
    private final AbstractC7499e f36829c;

    /* renamed from: d */
    private final EventListener f36830d;

    /* renamed from: f */
    private int f36832f;

    /* renamed from: e */
    private List<Proxy> f36831e = Collections.emptyList();

    /* renamed from: g */
    private List<InetSocketAddress> f36833g = Collections.emptyList();

    /* renamed from: h */
    private final List<Route> f36834h = new ArrayList();

    public RouteSelector(Address aVar, RouteDatabase dVar, AbstractC7499e eVar, EventListener rVar) {
        this.f36827a = aVar;
        this.f36828b = dVar;
        this.f36829c = eVar;
        this.f36830d = rVar;
        m1527a(aVar.m1917a(), aVar.m1909h());
    }

    /* renamed from: a */
    public boolean m1531a() {
        return m1525c() || !this.f36834h.isEmpty();
    }

    /* renamed from: b */
    public C7522a m1526b() throws IOException {
        if (m1531a()) {
            ArrayList arrayList = new ArrayList();
            while (m1525c()) {
                Proxy d = m1524d();
                int size = this.f36833g.size();
                for (int i = 0; i < size; i++) {
                    Route afVar = new Route(this.f36827a, d, this.f36833g.get(i));
                    if (this.f36828b.m1532c(afVar)) {
                        this.f36834h.add(afVar);
                    } else {
                        arrayList.add(afVar);
                    }
                }
                if (!arrayList.isEmpty()) {
                    break;
                }
            }
            if (arrayList.isEmpty()) {
                arrayList.addAll(this.f36834h);
                this.f36834h.clear();
            }
            return new C7522a(arrayList);
        }
        throw new NoSuchElementException();
    }

    /* renamed from: a */
    public void m1528a(Route afVar, IOException iOException) {
        if (!(afVar.m1808b().type() == Proxy.Type.DIRECT || this.f36827a.m1910g() == null)) {
            this.f36827a.m1910g().connectFailed(this.f36827a.m1917a().m1023b(), afVar.m1808b().address(), iOException);
        }
        this.f36828b.m1534a(afVar);
    }

    /* renamed from: a */
    private void m1527a(HttpUrl vVar, Proxy proxy) {
        if (proxy != null) {
            this.f36831e = Collections.singletonList(proxy);
        } else {
            List<Proxy> select = this.f36827a.m1910g().select(vVar.m1023b());
            this.f36831e = (select == null || select.isEmpty()) ? C7516c.m1618a(Proxy.NO_PROXY) : C7516c.m1624a(select);
        }
        this.f36832f = 0;
    }

    /* renamed from: c */
    private boolean m1525c() {
        return this.f36832f < this.f36831e.size();
    }

    /* renamed from: d */
    private Proxy m1524d() throws IOException {
        if (m1525c()) {
            List<Proxy> list = this.f36831e;
            int i = this.f36832f;
            this.f36832f = i + 1;
            Proxy proxy = list.get(i);
            m1529a(proxy);
            return proxy;
        }
        throw new SocketException("No route to " + this.f36827a.m1917a().m1007i() + "; exhausted proxy configurations: " + this.f36831e);
    }

    /* renamed from: a */
    private void m1529a(Proxy proxy) throws IOException {
        String str;
        int i;
        this.f36833g = new ArrayList();
        if (proxy.type() == Proxy.Type.DIRECT || proxy.type() == Proxy.Type.SOCKS) {
            str = this.f36827a.m1917a().m1007i();
            i = this.f36827a.m1917a().m1006j();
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
            this.f36833g.add(InetSocketAddress.createUnresolved(str, i));
        } else {
            this.f36830d.m1101a(this.f36829c, str);
            List<InetAddress> a = this.f36827a.m1915b().mo1105a(str);
            if (!a.isEmpty()) {
                this.f36830d.m1100a(this.f36829c, str, a);
                int size = a.size();
                for (int i2 = 0; i2 < size; i2++) {
                    this.f36833g.add(new InetSocketAddress(a.get(i2), i));
                }
                return;
            }
            throw new UnknownHostException(this.f36827a.m1915b() + " returned no addresses for " + str);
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
    public static final class C7522a {

        /* renamed from: a */
        private final List<Route> f36835a;

        /* renamed from: b */
        private int f36836b = 0;

        C7522a(List<Route> list) {
            this.f36835a = list;
        }

        /* renamed from: a */
        public boolean m1523a() {
            return this.f36836b < this.f36835a.size();
        }

        /* renamed from: b */
        public Route m1522b() {
            if (m1523a()) {
                List<Route> list = this.f36835a;
                int i = this.f36836b;
                this.f36836b = i + 1;
                return list.get(i);
            }
            throw new NoSuchElementException();
        }

        /* renamed from: c */
        public List<Route> m1521c() {
            return new ArrayList(this.f36835a);
        }
    }
}
