package p448h.p449i0.p453f;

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
import p423f.p427s.C7142k;
import p423f.p427s.C7143l;
import p423f.p427s.C7148q;
import p423f.p437x.p438b.AbstractC7198a;
import p423f.p437x.p439c.AbstractC7236m;
import p423f.p437x.p439c.C7229g;
import p423f.p437x.p439c.C7234l;
import p448h.AbstractC7291e;
import p448h.AbstractC7511s;
import p448h.C7264a;
import p448h.C7305g0;
import p448h.C7526w;
import p448h.p449i0.C7313b;

/* renamed from: h.i0.f.k */
/* loaded from: classes2.dex */
public final class C7364k {

    /* renamed from: a */
    public static final C7365a f26913a = new C7365a(null);

    /* renamed from: b */
    private List<? extends Proxy> f26914b;

    /* renamed from: c */
    private int f26915c;

    /* renamed from: d */
    private List<? extends InetSocketAddress> f26916d;

    /* renamed from: e */
    private final List<C7305g0> f26917e = new ArrayList();

    /* renamed from: f */
    private final C7264a f26918f;

    /* renamed from: g */
    private final C7362i f26919g;

    /* renamed from: h */
    private final AbstractC7291e f26920h;

    /* renamed from: i */
    private final AbstractC7511s f26921i;

    /* renamed from: h.i0.f.k$a */
    /* loaded from: classes2.dex */
    public static final class C7365a {
        private C7365a() {
        }

        public /* synthetic */ C7365a(C7229g c7229g) {
            this();
        }

        /* renamed from: a */
        public final String mo25509a(InetSocketAddress inetSocketAddress) {
            String hostName;
            String str;
            C7234l.m30617e(inetSocketAddress, "$this$socketHost");
            InetAddress address = inetSocketAddress.getAddress();
            if (address != null) {
                hostName = address.getHostAddress();
                str = "address.hostAddress";
            } else {
                hostName = inetSocketAddress.getHostName();
                str = "hostName";
            }
            C7234l.m30616d(hostName, str);
            return hostName;
        }
    }

    /* renamed from: h.i0.f.k$b */
    /* loaded from: classes2.dex */
    public static final class C7366b {

        /* renamed from: a */
        private int f26922a;

        /* renamed from: b */
        private final List<C7305g0> f26923b;

        public C7366b(List<C7305g0> list) {
            C7234l.m30617e(list, "routes");
            this.f26923b = list;
        }

        /* renamed from: a */
        public final List<C7305g0> mo25510a() {
            return this.f26923b;
        }

        /* renamed from: b */
        public final boolean mo25511b() {
            return this.f26922a < this.f26923b.size();
        }

        /* renamed from: c */
        public final C7305g0 mo25512c() {
            if (mo25511b()) {
                List<C7305g0> list = this.f26923b;
                int i = this.f26922a;
                this.f26922a = i + 1;
                return list.get(i);
            }
            throw new NoSuchElementException();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: h.i0.f.k$c */
    /* loaded from: classes2.dex */
    public static final class C7367c extends AbstractC7236m implements AbstractC7198a<List<? extends Proxy>> {

        /* renamed from: c */
        final /* synthetic */ Proxy f26925c;

        /* renamed from: d */
        final /* synthetic */ C7526w f26926d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C7367c(Proxy proxy, C7526w c7526w) {
            super(0);
            this.f26925c = proxy;
            this.f26926d = c7526w;
        }

        @Override // p423f.p437x.p438b.AbstractC7198a
        /* renamed from: d */
        public final List<Proxy> mo21221b() {
            List<Proxy> m30481b;
            Proxy proxy = this.f26925c;
            if (proxy != null) {
                m30481b = C7142k.m30481b(proxy);
                return m30481b;
            }
            URI mo25903s = this.f26926d.mo25903s();
            if (mo25903s.getHost() == null) {
                return C7313b.m31018t(Proxy.NO_PROXY);
            }
            List<Proxy> select = C7364k.this.f26918f.mo25072i().select(mo25903s);
            return select == null || select.isEmpty() ? C7313b.m31018t(Proxy.NO_PROXY) : C7313b.m30991O(select);
        }
    }

    public C7364k(C7264a c7264a, C7362i c7362i, AbstractC7291e abstractC7291e, AbstractC7511s abstractC7511s) {
        List<? extends Proxy> m30485f;
        List<? extends InetSocketAddress> m30485f2;
        C7234l.m30617e(c7264a, "address");
        C7234l.m30617e(c7362i, "routeDatabase");
        C7234l.m30617e(abstractC7291e, "call");
        C7234l.m30617e(abstractC7511s, "eventListener");
        this.f26918f = c7264a;
        this.f26919g = c7362i;
        this.f26920h = abstractC7291e;
        this.f26921i = abstractC7511s;
        m30485f = C7143l.m30485f();
        this.f26914b = m30485f;
        m30485f2 = C7143l.m30485f();
        this.f26916d = m30485f2;
        m31277g(c7264a.mo25075l(), c7264a.mo25069g());
    }

    /* renamed from: c */
    private final boolean m31274c() {
        return this.f26915c < this.f26914b.size();
    }

    /* renamed from: e */
    private final Proxy m31275e() {
        if (m31274c()) {
            List<? extends Proxy> list = this.f26914b;
            int i = this.f26915c;
            this.f26915c = i + 1;
            Proxy proxy = list.get(i);
            m31276f(proxy);
            return proxy;
        }
        throw new SocketException("No route to " + this.f26918f.mo25075l().mo25893i() + "; exhausted proxy configurations: " + this.f26914b);
    }

    /* renamed from: f */
    private final void m31276f(Proxy proxy) {
        String mo25893i;
        int mo25898n;
        ArrayList arrayList = new ArrayList();
        this.f26916d = arrayList;
        if (proxy.type() == Proxy.Type.DIRECT || proxy.type() == Proxy.Type.SOCKS) {
            mo25893i = this.f26918f.mo25075l().mo25893i();
            mo25898n = this.f26918f.mo25075l().mo25898n();
        } else {
            SocketAddress address = proxy.address();
            if (!(address instanceof InetSocketAddress)) {
                throw new IllegalArgumentException(("Proxy.address() is not an InetSocketAddress: " + address.getClass()).toString());
            }
            InetSocketAddress inetSocketAddress = (InetSocketAddress) address;
            mo25893i = f26913a.mo25509a(inetSocketAddress);
            mo25898n = inetSocketAddress.getPort();
        }
        if (1 > mo25898n || 65535 < mo25898n) {
            throw new SocketException("No route to " + mo25893i + ':' + mo25898n + "; port is out of range");
        } else if (proxy.type() != Proxy.Type.SOCKS) {
            this.f26921i.dnsStart(this.f26920h, mo25893i);
            List<InetAddress> mo25837a = this.f26918f.mo25064c().mo25837a(mo25893i);
            if (!mo25837a.isEmpty()) {
                this.f26921i.dnsEnd(this.f26920h, mo25893i, mo25837a);
                for (InetAddress inetAddress : mo25837a) {
                    arrayList.add(new InetSocketAddress(inetAddress, mo25898n));
                }
                return;
            }
            throw new UnknownHostException(this.f26918f.mo25064c() + " returned no addresses for " + mo25893i);
        } else {
            arrayList.add(InetSocketAddress.createUnresolved(mo25893i, mo25898n));
        }
    }

    /* renamed from: g */
    private final void m31277g(C7526w c7526w, Proxy proxy) {
        C7367c c7367c = new C7367c(proxy, c7526w);
        this.f26921i.proxySelectStart(this.f26920h, c7526w);
        List<Proxy> mo21221b = c7367c.mo21221b();
        this.f26914b = mo21221b;
        this.f26915c = 0;
        this.f26921i.proxySelectEnd(this.f26920h, c7526w, mo21221b);
    }

    /* renamed from: b */
    public final boolean mo25507b() {
        return m31274c() || (this.f26917e.isEmpty() ^ true);
    }

    /* renamed from: d */
    public final C7366b mo25508d() {
        if (mo25507b()) {
            ArrayList arrayList = new ArrayList();
            while (m31274c()) {
                Proxy m31275e = m31275e();
                for (InetSocketAddress inetSocketAddress : this.f26916d) {
                    C7305g0 c7305g0 = new C7305g0(this.f26918f, m31275e, inetSocketAddress);
                    if (this.f26919g.mo25503c(c7305g0)) {
                        this.f26917e.add(c7305g0);
                    } else {
                        arrayList.add(c7305g0);
                    }
                }
                if (!arrayList.isEmpty()) {
                    break;
                }
            }
            if (arrayList.isEmpty()) {
                C7148q.m30497r(arrayList, this.f26917e);
                this.f26917e.clear();
            }
            return new C7366b(arrayList);
        }
        throw new NoSuchElementException();
    }
}
