package g.k0.h;

import g.e;
import g.g0;
import g.k0.c;
import g.r;
import g.v;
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

/* compiled from: RouteSelector.java */
/* loaded from: classes.dex */
public final class f {

    /* renamed from: a  reason: collision with root package name */
    private final g.a f11984a;

    /* renamed from: b  reason: collision with root package name */
    private final d f11985b;

    /* renamed from: c  reason: collision with root package name */
    private final e f11986c;

    /* renamed from: d  reason: collision with root package name */
    private final r f11987d;

    /* renamed from: f  reason: collision with root package name */
    private int f11989f;

    /* renamed from: e  reason: collision with root package name */
    private List<Proxy> f11988e = Collections.emptyList();

    /* renamed from: g  reason: collision with root package name */
    private List<InetSocketAddress> f11990g = Collections.emptyList();

    /* renamed from: h  reason: collision with root package name */
    private final List<g0> f11991h = new ArrayList();

    /* compiled from: RouteSelector.java */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        private final List<g0> f11992a;

        /* renamed from: b  reason: collision with root package name */
        private int f11993b = 0;

        a(List<g0> list) {
            this.f11992a = list;
        }

        public List<g0> a() {
            return new ArrayList(this.f11992a);
        }

        public boolean b() {
            return this.f11993b < this.f11992a.size();
        }

        public g0 c() {
            if (b()) {
                List<g0> list = this.f11992a;
                int i2 = this.f11993b;
                this.f11993b = i2 + 1;
                return list.get(i2);
            }
            throw new NoSuchElementException();
        }
    }

    public f(g.a aVar, d dVar, e eVar, r rVar) {
        this.f11984a = aVar;
        this.f11985b = dVar;
        this.f11986c = eVar;
        this.f11987d = rVar;
        a(aVar.k(), aVar.f());
    }

    private boolean c() {
        return this.f11989f < this.f11988e.size();
    }

    private Proxy d() throws IOException {
        if (c()) {
            List<Proxy> list = this.f11988e;
            int i2 = this.f11989f;
            this.f11989f = i2 + 1;
            Proxy proxy = list.get(i2);
            a(proxy);
            return proxy;
        }
        throw new SocketException("No route to " + this.f11984a.k().h() + "; exhausted proxy configurations: " + this.f11988e);
    }

    public boolean a() {
        return c() || !this.f11991h.isEmpty();
    }

    public a b() throws IOException {
        if (a()) {
            ArrayList arrayList = new ArrayList();
            while (c()) {
                Proxy d2 = d();
                int size = this.f11990g.size();
                for (int i2 = 0; i2 < size; i2++) {
                    g0 g0Var = new g0(this.f11984a, d2, this.f11990g.get(i2));
                    if (this.f11985b.c(g0Var)) {
                        this.f11991h.add(g0Var);
                    } else {
                        arrayList.add(g0Var);
                    }
                }
                if (!arrayList.isEmpty()) {
                    break;
                }
            }
            if (arrayList.isEmpty()) {
                arrayList.addAll(this.f11991h);
                this.f11991h.clear();
            }
            return new a(arrayList);
        }
        throw new NoSuchElementException();
    }

    public void a(g0 g0Var, IOException iOException) {
        if (!(g0Var.b().type() == Proxy.Type.DIRECT || this.f11984a.h() == null)) {
            this.f11984a.h().connectFailed(this.f11984a.k().u(), g0Var.b().address(), iOException);
        }
        this.f11985b.b(g0Var);
    }

    private void a(v vVar, Proxy proxy) {
        if (proxy != null) {
            this.f11988e = Collections.singletonList(proxy);
        } else {
            List<Proxy> select = this.f11984a.h().select(vVar.u());
            this.f11988e = (select == null || select.isEmpty()) ? c.a(Proxy.NO_PROXY) : c.a(select);
        }
        this.f11989f = 0;
    }

    private void a(Proxy proxy) throws IOException {
        String str;
        int i2;
        this.f11990g = new ArrayList();
        if (proxy.type() == Proxy.Type.DIRECT || proxy.type() == Proxy.Type.SOCKS) {
            str = this.f11984a.k().h();
            i2 = this.f11984a.k().n();
        } else {
            SocketAddress address = proxy.address();
            if (address instanceof InetSocketAddress) {
                InetSocketAddress inetSocketAddress = (InetSocketAddress) address;
                str = a(inetSocketAddress);
                i2 = inetSocketAddress.getPort();
            } else {
                throw new IllegalArgumentException("Proxy.address() is not an InetSocketAddress: " + address.getClass());
            }
        }
        if (i2 < 1 || i2 > 65535) {
            throw new SocketException("No route to " + str + ":" + i2 + "; port is out of range");
        } else if (proxy.type() == Proxy.Type.SOCKS) {
            this.f11990g.add(InetSocketAddress.createUnresolved(str, i2));
        } else {
            this.f11987d.a(this.f11986c, str);
            List<InetAddress> a2 = this.f11984a.c().a(str);
            if (!a2.isEmpty()) {
                this.f11987d.a(this.f11986c, str, a2);
                int size = a2.size();
                for (int i3 = 0; i3 < size; i3++) {
                    this.f11990g.add(new InetSocketAddress(a2.get(i3), i2));
                }
                return;
            }
            throw new UnknownHostException(this.f11984a.c() + " returned no addresses for " + str);
        }
    }

    static String a(InetSocketAddress inetSocketAddress) {
        InetAddress address = inetSocketAddress.getAddress();
        if (address == null) {
            return inetSocketAddress.getHostName();
        }
        return address.getHostAddress();
    }
}
