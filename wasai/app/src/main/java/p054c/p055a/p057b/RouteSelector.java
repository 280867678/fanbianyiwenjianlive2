package p054c.p055a.p057b;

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
import p054c.Address;
import p054c.HttpUrl;
import p054c.Route;
import p054c.p055a.Util;

/* renamed from: c.a.b.f */
/* loaded from: classes.dex */
public final class RouteSelector {

    /* renamed from: a */
    private final Address f4495a;

    /* renamed from: b */
    private final RouteDatabase f4496b;

    /* renamed from: c */
    private Proxy f4497c;

    /* renamed from: d */
    private InetSocketAddress f4498d;

    /* renamed from: f */
    private int f4500f;

    /* renamed from: h */
    private int f4502h;

    /* renamed from: e */
    private List<Proxy> f4499e = Collections.emptyList();

    /* renamed from: g */
    private List<InetSocketAddress> f4501g = Collections.emptyList();

    /* renamed from: i */
    private final List<Route> f4503i = new ArrayList();

    public RouteSelector(Address aVar, RouteDatabase dVar) {
        this.f4495a = aVar;
        this.f4496b = dVar;
        m21509a(aVar.m21575a(), aVar.m21567h());
    }

    /* renamed from: a */
    public boolean m21511a() {
        return m21503e() || m21505c() || m21501g();
    }

    /* renamed from: b */
    public Route m21506b() throws IOException {
        if (!m21503e()) {
            if (m21505c()) {
                this.f4497c = m21504d();
            } else if (m21501g()) {
                return m21500h();
            } else {
                throw new NoSuchElementException();
            }
        }
        this.f4498d = m21502f();
        Route aeVar = new Route(this.f4495a, this.f4497c, this.f4498d);
        if (!this.f4496b.m21515c(aeVar)) {
            return aeVar;
        }
        this.f4503i.add(aeVar);
        return m21506b();
    }

    /* renamed from: a */
    public void m21510a(Route aeVar, IOException iOException) {
        if (!(aeVar.m21136b().type() == Proxy.Type.DIRECT || this.f4495a.m21568g() == null)) {
            this.f4495a.m21568g().connectFailed(this.f4495a.m21575a().m21019b(), aeVar.m21136b().address(), iOException);
        }
        this.f4496b.m21517a(aeVar);
    }

    /* renamed from: a */
    private void m21509a(HttpUrl tVar, Proxy proxy) {
        if (proxy != null) {
            this.f4499e = Collections.singletonList(proxy);
        } else {
            List<Proxy> select = this.f4495a.m21568g().select(tVar.m21019b());
            this.f4499e = (select == null || select.isEmpty()) ? Util.m21466a(Proxy.NO_PROXY) : Util.m21467a(select);
        }
        this.f4500f = 0;
    }

    /* renamed from: c */
    private boolean m21505c() {
        return this.f4500f < this.f4499e.size();
    }

    /* renamed from: d */
    private Proxy m21504d() throws IOException {
        if (m21505c()) {
            List<Proxy> list = this.f4499e;
            int i = this.f4500f;
            this.f4500f = i + 1;
            Proxy proxy = list.get(i);
            m21507a(proxy);
            return proxy;
        }
        throw new SocketException("No route to " + this.f4495a.m21575a().m21009g() + "; exhausted proxy configurations: " + this.f4499e);
    }

    /* renamed from: a */
    private void m21507a(Proxy proxy) throws IOException {
        String str;
        int i;
        this.f4501g = new ArrayList();
        if (proxy.type() == Proxy.Type.DIRECT || proxy.type() == Proxy.Type.SOCKS) {
            str = this.f4495a.m21575a().m21009g();
            i = this.f4495a.m21575a().m21008h();
        } else {
            SocketAddress address = proxy.address();
            if (address instanceof InetSocketAddress) {
                InetSocketAddress inetSocketAddress = (InetSocketAddress) address;
                str = m21508a(inetSocketAddress);
                i = inetSocketAddress.getPort();
            } else {
                throw new IllegalArgumentException("Proxy.address() is not an InetSocketAddress: " + address.getClass());
            }
        }
        if (i < 1 || i > 65535) {
            throw new SocketException("No route to " + str + ":" + i + "; port is out of range");
        }
        if (proxy.type() == Proxy.Type.SOCKS) {
            this.f4501g.add(InetSocketAddress.createUnresolved(str, i));
        } else {
            List<InetAddress> a = this.f4495a.m21573b().mo21057a(str);
            if (!a.isEmpty()) {
                int size = a.size();
                for (int i2 = 0; i2 < size; i2++) {
                    this.f4501g.add(new InetSocketAddress(a.get(i2), i));
                }
            } else {
                throw new UnknownHostException(this.f4495a.m21573b() + " returned no addresses for " + str);
            }
        }
        this.f4502h = 0;
    }

    /* renamed from: a */
    static String m21508a(InetSocketAddress inetSocketAddress) {
        InetAddress address = inetSocketAddress.getAddress();
        if (address == null) {
            return inetSocketAddress.getHostName();
        }
        return address.getHostAddress();
    }

    /* renamed from: e */
    private boolean m21503e() {
        return this.f4502h < this.f4501g.size();
    }

    /* renamed from: f */
    private InetSocketAddress m21502f() throws IOException {
        if (m21503e()) {
            List<InetSocketAddress> list = this.f4501g;
            int i = this.f4502h;
            this.f4502h = i + 1;
            return list.get(i);
        }
        throw new SocketException("No route to " + this.f4495a.m21575a().m21009g() + "; exhausted inet socket addresses: " + this.f4501g);
    }

    /* renamed from: g */
    private boolean m21501g() {
        return !this.f4503i.isEmpty();
    }

    /* renamed from: h */
    private Route m21500h() {
        return this.f4503i.remove(0);
    }
}
