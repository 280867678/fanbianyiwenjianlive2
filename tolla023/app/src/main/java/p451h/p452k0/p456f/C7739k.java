package p451h.p452k0.p456f;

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
import p426f.p430s.C7511k;
import p426f.p430s.C7512l;
import p426f.p430s.C7517q;
import p426f.p440x.p441b.AbstractC7567a;
import p426f.p440x.p442c.AbstractC7605m;
import p426f.p440x.p442c.C7598g;
import p426f.p440x.p442c.C7603l;
import p451h.AbstractC7661e;
import p451h.AbstractC7902s;
import p451h.C7634a;
import p451h.C7675g0;
import p451h.C7917w;
import p451h.p452k0.C7687b;

/* renamed from: h.k0.f.k */
/* loaded from: classes2.dex */
public final class C7739k {

    /* renamed from: a */
    public static final C7740a f30525a = new C7740a(null);

    /* renamed from: b */
    private List<? extends Proxy> f30526b;

    /* renamed from: c */
    private int f30527c;

    /* renamed from: d */
    private List<? extends InetSocketAddress> f30528d;

    /* renamed from: e */
    private final List<C7675g0> f30529e = new ArrayList();

    /* renamed from: f */
    private final C7634a f30530f;

    /* renamed from: g */
    private final C7737i f30531g;

    /* renamed from: h */
    private final AbstractC7661e f30532h;

    /* renamed from: i */
    private final AbstractC7902s f30533i;

    /* renamed from: h.k0.f.k$a */
    /* loaded from: classes2.dex */
    public static final class C7740a {
        private C7740a() {
        }

        public /* synthetic */ C7740a(C7598g c7598g) {
            this();
        }

        /* renamed from: a */
        public final String m1352a(InetSocketAddress inetSocketAddress) {
            String hostName;
            String str;
            C7603l.m1980e(inetSocketAddress, "$this$socketHost");
            InetAddress address = inetSocketAddress.getAddress();
            if (address != null) {
                hostName = address.getHostAddress();
                str = "address.hostAddress";
            } else {
                hostName = inetSocketAddress.getHostName();
                str = "hostName";
            }
            C7603l.m1981d(hostName, str);
            return hostName;
        }
    }

    /* renamed from: h.k0.f.k$b */
    /* loaded from: classes2.dex */
    public static final class C7741b {

        /* renamed from: a */
        private int f30534a;

        /* renamed from: b */
        private final List<C7675g0> f30535b;

        public C7741b(List<C7675g0> list) {
            C7603l.m1980e(list, "routes");
            this.f30535b = list;
        }

        /* renamed from: a */
        public final List<C7675g0> m1351a() {
            return this.f30535b;
        }

        /* renamed from: b */
        public final boolean m1350b() {
            return this.f30534a < this.f30535b.size();
        }

        /* renamed from: c */
        public final C7675g0 m1349c() {
            if (m1350b()) {
                List<C7675g0> list = this.f30535b;
                int i = this.f30534a;
                this.f30534a = i + 1;
                return list.get(i);
            }
            throw new NoSuchElementException();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: h.k0.f.k$c */
    /* loaded from: classes2.dex */
    public static final class C7742c extends AbstractC7605m implements AbstractC7567a<List<? extends Proxy>> {

        /* renamed from: c */
        final /* synthetic */ Proxy f30537c;

        /* renamed from: d */
        final /* synthetic */ C7917w f30538d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C7742c(Proxy proxy, C7917w c7917w) {
            super(0);
            this.f30537c = proxy;
            this.f30538d = c7917w;
        }

        @Override // p426f.p440x.p441b.AbstractC7567a
        /* renamed from: d */
        public final List<Proxy> mo851b() {
            List<Proxy> m2105b;
            Proxy proxy = this.f30537c;
            if (proxy != null) {
                m2105b = C7511k.m2105b(proxy);
                return m2105b;
            }
            URI m808s = this.f30538d.m808s();
            if (m808s.getHost() == null) {
                return C7687b.m1598t(Proxy.NO_PROXY);
            }
            List<Proxy> select = C7739k.this.f30530f.m1901i().select(m808s);
            return select == null || select.isEmpty() ? C7687b.m1598t(Proxy.NO_PROXY) : C7687b.m1625Q(select);
        }
    }

    public C7739k(C7634a c7634a, C7737i c7737i, AbstractC7661e abstractC7661e, AbstractC7902s abstractC7902s) {
        List<? extends Proxy> m2100g;
        List<? extends InetSocketAddress> m2100g2;
        C7603l.m1980e(c7634a, "address");
        C7603l.m1980e(c7737i, "routeDatabase");
        C7603l.m1980e(abstractC7661e, "call");
        C7603l.m1980e(abstractC7902s, "eventListener");
        this.f30530f = c7634a;
        this.f30531g = c7737i;
        this.f30532h = abstractC7661e;
        this.f30533i = abstractC7902s;
        m2100g = C7512l.m2100g();
        this.f30526b = m2100g;
        m2100g2 = C7512l.m2100g();
        this.f30528d = m2100g2;
        m1353g(c7634a.m1898l(), c7634a.m1903g());
    }

    /* renamed from: c */
    private final boolean m1357c() {
        return this.f30527c < this.f30526b.size();
    }

    /* renamed from: e */
    private final Proxy m1355e() {
        if (m1357c()) {
            List<? extends Proxy> list = this.f30526b;
            int i = this.f30527c;
            this.f30527c = i + 1;
            Proxy proxy = list.get(i);
            m1354f(proxy);
            return proxy;
        }
        throw new SocketException("No route to " + this.f30530f.m1898l().m818i() + "; exhausted proxy configurations: " + this.f30526b);
    }

    /* renamed from: f */
    private final void m1354f(Proxy proxy) {
        String m818i;
        int m813n;
        ArrayList arrayList = new ArrayList();
        this.f30528d = arrayList;
        if (proxy.type() == Proxy.Type.DIRECT || proxy.type() == Proxy.Type.SOCKS) {
            m818i = this.f30530f.m1898l().m818i();
            m813n = this.f30530f.m1898l().m813n();
        } else {
            SocketAddress address = proxy.address();
            if (!(address instanceof InetSocketAddress)) {
                throw new IllegalArgumentException(("Proxy.address() is not an InetSocketAddress: " + address.getClass()).toString());
            }
            InetSocketAddress inetSocketAddress = (InetSocketAddress) address;
            m818i = f30525a.m1352a(inetSocketAddress);
            m813n = inetSocketAddress.getPort();
        }
        if (1 > m813n || 65535 < m813n) {
            throw new SocketException("No route to " + m818i + ':' + m813n + "; port is out of range");
        } else if (proxy.type() != Proxy.Type.SOCKS) {
            this.f30533i.dnsStart(this.f30532h, m818i);
            List<InetAddress> mo866a = this.f30530f.m1907c().mo866a(m818i);
            if (!mo866a.isEmpty()) {
                this.f30533i.dnsEnd(this.f30532h, m818i, mo866a);
                for (InetAddress inetAddress : mo866a) {
                    arrayList.add(new InetSocketAddress(inetAddress, m813n));
                }
                return;
            }
            throw new UnknownHostException(this.f30530f.m1907c() + " returned no addresses for " + m818i);
        } else {
            arrayList.add(InetSocketAddress.createUnresolved(m818i, m813n));
        }
    }

    /* renamed from: g */
    private final void m1353g(C7917w c7917w, Proxy proxy) {
        C7742c c7742c = new C7742c(proxy, c7917w);
        this.f30533i.proxySelectStart(this.f30532h, c7917w);
        List<Proxy> mo851b = c7742c.mo851b();
        this.f30526b = mo851b;
        this.f30527c = 0;
        this.f30533i.proxySelectEnd(this.f30532h, c7917w, mo851b);
    }

    /* renamed from: b */
    public final boolean m1358b() {
        return m1357c() || (this.f30529e.isEmpty() ^ true);
    }

    /* renamed from: d */
    public final C7741b m1356d() {
        if (m1358b()) {
            ArrayList arrayList = new ArrayList();
            while (m1357c()) {
                Proxy m1355e = m1355e();
                for (InetSocketAddress inetSocketAddress : this.f30528d) {
                    C7675g0 c7675g0 = new C7675g0(this.f30530f, m1355e, inetSocketAddress);
                    if (this.f30531g.m1363c(c7675g0)) {
                        this.f30529e.add(c7675g0);
                    } else {
                        arrayList.add(c7675g0);
                    }
                }
                if (!arrayList.isEmpty()) {
                    break;
                }
            }
            if (arrayList.isEmpty()) {
                C7517q.m2087t(arrayList, this.f30529e);
                this.f30529e.clear();
            }
            return new C7741b(arrayList);
        }
        throw new NoSuchElementException();
    }
}
