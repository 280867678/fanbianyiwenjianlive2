package p446h.p447i0.p451f;

import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.SocketAddress;
import java.net.SocketException;
import java.net.URI;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
import p421f.p425s.C7169k;
import p421f.p425s.C7170l;
import p421f.p425s.C7175q;
import p421f.p435x.p436b.AbstractC7225a;
import p421f.p435x.p437c.AbstractC7263m;
import p421f.p435x.p437c.C7256g;
import p421f.p435x.p437c.C7261l;
import p446h.AbstractC7318e;
import p446h.AbstractC7538s;
import p446h.C7291a;
import p446h.C7332g0;
import p446h.C7553w;
import p446h.p447i0.C7340b;

/* renamed from: h.i0.f.k */
/* loaded from: classes2.dex */
public final class C7391k {

    /* renamed from: a */
    public static final C7392a f29762a = new C7392a(null);

    /* renamed from: b */
    private List<? extends Proxy> f29763b;

    /* renamed from: c */
    private int f29764c;

    /* renamed from: d */
    private List<? extends InetSocketAddress> f29765d;

    /* renamed from: e */
    private final List<C7332g0> f29766e = new ArrayList();

    /* renamed from: f */
    private final C7291a f29767f;

    /* renamed from: g */
    private final C7389i f29768g;

    /* renamed from: h */
    private final AbstractC7318e f29769h;

    /* renamed from: i */
    private final AbstractC7538s f29770i;

    /* renamed from: h.i0.f.k$a */
    /* loaded from: classes2.dex */
    public static final class C7392a {
        private C7392a() {
        }

        public /* synthetic */ C7392a(C7256g c7256g) {
            this();
        }

        /* renamed from: a */
        public final String m1253a(InetSocketAddress inetSocketAddress) {
            String hostName;
            String str;
            C7261l.m1863e(inetSocketAddress, "$this$socketHost");
            InetAddress address = inetSocketAddress.getAddress();
            if (address != null) {
                hostName = address.getHostAddress();
                str = "address.hostAddress";
            } else {
                hostName = inetSocketAddress.getHostName();
                str = "hostName";
            }
            C7261l.m1864d(hostName, str);
            return hostName;
        }
    }

    /* renamed from: h.i0.f.k$b */
    /* loaded from: classes2.dex */
    public static final class C7393b {

        /* renamed from: a */
        private int f29771a;

        /* renamed from: b */
        private final List<C7332g0> f29772b;

        public C7393b(List<C7332g0> list) {
            C7261l.m1863e(list, "routes");
            this.f29772b = list;
        }

        /* renamed from: a */
        public final List<C7332g0> m1252a() {
            return this.f29772b;
        }

        /* renamed from: b */
        public final boolean m1251b() {
            return this.f29771a < this.f29772b.size();
        }

        /* renamed from: c */
        public final C7332g0 m1250c() {
            if (m1251b()) {
                List<C7332g0> list = this.f29772b;
                int i = this.f29771a;
                this.f29771a = i + 1;
                return list.get(i);
            }
            throw new NoSuchElementException();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: h.i0.f.k$c */
    /* loaded from: classes2.dex */
    public static final class C7394c extends AbstractC7263m implements AbstractC7225a<List<? extends Proxy>> {

        /* renamed from: c */
        final /* synthetic */ Proxy f29774c;

        /* renamed from: d */
        final /* synthetic */ C7553w f29775d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C7394c(Proxy proxy, C7553w c7553w) {
            super(0);
            this.f29774c = proxy;
            this.f29775d = c7553w;
        }

        @Override // p421f.p435x.p436b.AbstractC7225a
        /* renamed from: d */
        public final List<Proxy> mo803b() {
            List<Proxy> m1985b;
            Proxy proxy = this.f29774c;
            if (proxy != null) {
                m1985b = C7169k.m1985b(proxy);
                return m1985b;
            }
            URI m760s = this.f29775d.m760s();
            if (m760s.getHost() == null) {
                return C7340b.m1496t(Proxy.NO_PROXY);
            }
            List<Proxy> select = C7391k.this.f29767f.m1784i().select(m760s);
            return select == null || select.isEmpty() ? C7340b.m1496t(Proxy.NO_PROXY) : C7340b.m1523O(select);
        }
    }

    public C7391k(C7291a c7291a, C7389i c7389i, AbstractC7318e abstractC7318e, AbstractC7538s abstractC7538s) {
        List<? extends Proxy> m1981f;
        List<? extends InetSocketAddress> m1981f2;
        C7261l.m1863e(c7291a, "address");
        C7261l.m1863e(c7389i, "routeDatabase");
        C7261l.m1863e(abstractC7318e, "call");
        C7261l.m1863e(abstractC7538s, "eventListener");
        this.f29767f = c7291a;
        this.f29768g = c7389i;
        this.f29769h = abstractC7318e;
        this.f29770i = abstractC7538s;
        m1981f = C7170l.m1981f();
        this.f29763b = m1981f;
        m1981f2 = C7170l.m1981f();
        this.f29765d = m1981f2;
        m1254g(c7291a.m1781l(), c7291a.m1786g());
    }

    /* renamed from: c */
    private final boolean m1258c() {
        return this.f29764c < this.f29763b.size();
    }

    /* renamed from: e */
    private final Proxy m1256e() {
        if (m1258c()) {
            List<? extends Proxy> list = this.f29763b;
            int i = this.f29764c;
            this.f29764c = i + 1;
            Proxy proxy = list.get(i);
            m1255f(proxy);
            return proxy;
        }
        throw new SocketException("No route to " + this.f29767f.m1781l().m770i() + "; exhausted proxy configurations: " + this.f29763b);
    }

    /* renamed from: f */
    private final void m1255f(Proxy proxy) {
        String m770i;
        int m765n;
        ArrayList arrayList = new ArrayList();
        this.f29765d = arrayList;
        if (proxy.type() == Proxy.Type.DIRECT || proxy.type() == Proxy.Type.SOCKS) {
            m770i = this.f29767f.m1781l().m770i();
            m765n = this.f29767f.m1781l().m765n();
        } else {
            SocketAddress address = proxy.address();
            if (!(address instanceof InetSocketAddress)) {
                throw new IllegalArgumentException(("Proxy.address() is not an InetSocketAddress: " + address.getClass()).toString());
            }
            InetSocketAddress inetSocketAddress = (InetSocketAddress) address;
            m770i = f29762a.m1253a(inetSocketAddress);
            m765n = inetSocketAddress.getPort();
        }
        if (1 > m765n || 65535 < m765n) {
            throw new SocketException("No route to " + m770i + ':' + m765n + "; port is out of range");
        } else if (proxy.type() != Proxy.Type.SOCKS) {
            this.f29770i.dnsStart(this.f29769h, m770i);
            List<InetAddress> mo818a = this.f29767f.m1790c().mo818a(m770i);
            if (!mo818a.isEmpty()) {
                this.f29770i.dnsEnd(this.f29769h, m770i, mo818a);
                for (InetAddress inetAddress : mo818a) {
                    arrayList.add(new InetSocketAddress(inetAddress, m765n));
                }
                return;
            }
            throw new UnknownHostException(this.f29767f.m1790c() + " returned no addresses for " + m770i);
        } else {
            arrayList.add(InetSocketAddress.createUnresolved(m770i, m765n));
        }
    }

    /* renamed from: g */
    private final void m1254g(C7553w c7553w, Proxy proxy) {
        C7394c c7394c = new C7394c(proxy, c7553w);
        this.f29770i.proxySelectStart(this.f29769h, c7553w);
        List<Proxy> mo803b = c7394c.mo803b();
        this.f29763b = mo803b;
        this.f29764c = 0;
        this.f29770i.proxySelectEnd(this.f29769h, c7553w, mo803b);
    }

    /* renamed from: b */
    public final boolean m1259b() {
        return m1258c() || (this.f29766e.isEmpty() ^ true);
    }

    /* renamed from: d */
    public final C7393b m1257d() {
        if (m1259b()) {
            ArrayList arrayList = new ArrayList();
            while (m1258c()) {
                Proxy m1256e = m1256e();
                for (InetSocketAddress inetSocketAddress : this.f29765d) {
                    C7332g0 c7332g0 = new C7332g0(this.f29767f, m1256e, inetSocketAddress);
                    if (this.f29768g.m1264c(c7332g0)) {
                        this.f29766e.add(c7332g0);
                    } else {
                        arrayList.add(c7332g0);
                    }
                }
                if (!arrayList.isEmpty()) {
                    break;
                }
            }
            if (arrayList.isEmpty()) {
                C7175q.m1969r(arrayList, this.f29766e);
                this.f29766e.clear();
            }
            return new C7393b(arrayList);
        }
        throw new NoSuchElementException();
    }
}
