package tencent.p425mt;

import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.Socket;
import java.net.SocketAddress;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Objects;
import tencent.p332jt.AbstractC2791i;
import tencent.p332jt.Address;
import tencent.p332jt.C2777c;
import tencent.p332jt.EventListener;
import tencent.p332jt.HttpUrl;
import tencent.p332jt.Route;
import tencent.p363kt.C3002e;
import tencent.p425mt.RouteSelector;
import tencent.p518pt.Http2Connection;
import tencent.p583s1.outline;

/* renamed from: tencent.mt.e */
/* loaded from: classes.dex */
public final class ExchangeFinder {

    /* renamed from: a */
    public final Transmitter f14015a;

    /* renamed from: b */
    public final Address f14016b;

    /* renamed from: c */
    public final RealConnectionPool f14017c;

    /* renamed from: d */
    public final AbstractC2791i f14018d;

    /* renamed from: e */
    public final EventListener f14019e;

    /* renamed from: f */
    public RouteSelector.C3321a f14020f;

    /* renamed from: g */
    public final RouteSelector f14021g;

    /* renamed from: h */
    public RealConnection f14022h;

    /* renamed from: i */
    public boolean f14023i;

    /* renamed from: j */
    public Route f14024j;

    public ExchangeFinder(Transmitter kVar, RealConnectionPool gVar, Address eVar, AbstractC2791i iVar, EventListener sVar) {
        this.f14015a = kVar;
        this.f14017c = gVar;
        this.f14016b = eVar;
        this.f14018d = iVar;
        this.f14019e = sVar;
        this.f14021g = new RouteSelector(eVar, gVar.f14046e, iVar, sVar);
    }

    /* renamed from: a */
    public final RealConnection m6972a(int i, int i2, int i3, int i4, boolean z) {
        RealConnection fVar;
        Socket socket;
        Socket h;
        RealConnection fVar2;
        int i5;
        boolean z2;
        Route l0Var;
        boolean z3;
        ArrayList arrayList;
        RouteSelector.C3321a aVar;
        String str;
        int i6;
        boolean contains;
        synchronized (this.f14017c) {
            if (!this.f14015a.m6944e()) {
                this.f14023i = false;
                Transmitter kVar = this.f14015a;
                fVar = kVar.f14067i;
                socket = null;
                h = (fVar == null || !fVar.f14034k) ? null : kVar.m6941h();
                Transmitter kVar2 = this.f14015a;
                fVar2 = kVar2.f14067i;
                if (fVar2 != null) {
                    fVar = null;
                } else {
                    fVar2 = null;
                }
                i5 = 1;
                if (fVar2 == null) {
                    if (this.f14017c.m6956c(this.f14016b, kVar2, null, false)) {
                        fVar2 = this.f14015a.f14067i;
                        l0Var = null;
                        z2 = true;
                    } else {
                        l0Var = this.f14024j;
                        if (l0Var != null) {
                            this.f14024j = null;
                        } else if (m6969d()) {
                            l0Var = this.f14015a.f14067i.f14026c;
                        }
                        z2 = false;
                    }
                }
                z2 = false;
                l0Var = null;
            } else {
                throw new IOException("Canceled");
            }
        }
        C3002e.m7302f(h);
        if (fVar != null) {
            Objects.requireNonNull(this.f14019e);
        }
        if (z2) {
            Objects.requireNonNull(this.f14019e);
        }
        if (fVar2 != null) {
            return fVar2;
        }
        if (l0Var != null || ((aVar = this.f14020f) != null && aVar.m6949a())) {
            z3 = false;
        } else {
            RouteSelector jVar = this.f14021g;
            if (jVar.m6951a()) {
                ArrayList arrayList2 = new ArrayList();
                while (jVar.m6950b()) {
                    if (jVar.m6950b()) {
                        List<Proxy> list = jVar.f14053e;
                        int i7 = jVar.f14054f;
                        jVar.f14054f = i7 + 1;
                        Proxy proxy = list.get(i7);
                        jVar.f14055g = new ArrayList();
                        if (proxy.type() == Proxy.Type.DIRECT || proxy.type() == Proxy.Type.SOCKS) {
                            HttpUrl wVar = jVar.f14049a.f12109a;
                            str = wVar.f12293d;
                            i6 = wVar.f12294e;
                        } else {
                            SocketAddress address = proxy.address();
                            if (address instanceof InetSocketAddress) {
                                InetSocketAddress inetSocketAddress = (InetSocketAddress) address;
                                InetAddress address2 = inetSocketAddress.getAddress();
                                if (address2 == null) {
                                    str = inetSocketAddress.getHostName();
                                } else {
                                    str = address2.getHostAddress();
                                }
                                i6 = inetSocketAddress.getPort();
                            } else {
                                StringBuilder T = outline.m3646T("Proxy.address() is not an InetSocketAddress: ");
                                T.append(address.getClass());
                                throw new IllegalArgumentException(T.toString());
                            }
                        }
                        if (i6 < i5 || i6 > 65535) {
                            throw new SocketException("No route to " + str + ":" + i6 + "; port is out of range");
                        }
                        if (proxy.type() == Proxy.Type.SOCKS) {
                            jVar.f14055g.add(InetSocketAddress.createUnresolved(str, i6));
                        } else {
                            Objects.requireNonNull(jVar.f14052d);
                            Objects.requireNonNull((C2777c) jVar.f14049a.f12110b);
                            if (str != null) {
                                try {
                                    List asList = Arrays.asList(InetAddress.getAllByName(str));
                                    if (!asList.isEmpty()) {
                                        Objects.requireNonNull(jVar.f14052d);
                                        int size = asList.size();
                                        for (int i8 = 0; i8 < size; i8++) {
                                            jVar.f14055g.add(new InetSocketAddress((InetAddress) asList.get(i8), i6));
                                        }
                                    } else {
                                        throw new UnknownHostException(jVar.f14049a.f12110b + " returned no addresses for " + str);
                                    }
                                } catch (NullPointerException e) {
                                    UnknownHostException unknownHostException = new UnknownHostException(outline.m3662D("Broken system behaviour for dns lookup of ", str));
                                    unknownHostException.initCause(e);
                                    throw unknownHostException;
                                }
                            } else {
                                throw new UnknownHostException("hostname == null");
                            }
                        }
                        int size2 = jVar.f14055g.size();
                        for (int i9 = 0; i9 < size2; i9++) {
                            Route l0Var2 = new Route(jVar.f14049a, proxy, jVar.f14055g.get(i9));
                            RouteDatabase hVar = jVar.f14050b;
                            synchronized (hVar) {
                                contains = hVar.f14048a.contains(l0Var2);
                            }
                            if (contains) {
                                jVar.f14056h.add(l0Var2);
                            } else {
                                arrayList2.add(l0Var2);
                            }
                        }
                        if (!arrayList2.isEmpty()) {
                            break;
                        }
                        i5 = 1;
                    } else {
                        StringBuilder T2 = outline.m3646T("No route to ");
                        T2.append(jVar.f14049a.f12109a.f12293d);
                        T2.append("; exhausted proxy configurations: ");
                        T2.append(jVar.f14053e);
                        throw new SocketException(T2.toString());
                    }
                }
                if (arrayList2.isEmpty()) {
                    arrayList2.addAll(jVar.f14056h);
                    jVar.f14056h.clear();
                }
                this.f14020f = new RouteSelector.C3321a(arrayList2);
                z3 = true;
            } else {
                throw new NoSuchElementException();
            }
        }
        synchronized (this.f14017c) {
            if (!this.f14015a.m6944e()) {
                if (z3) {
                    RouteSelector.C3321a aVar2 = this.f14020f;
                    Objects.requireNonNull(aVar2);
                    arrayList = new ArrayList(aVar2.f14057a);
                    if (this.f14017c.m6956c(this.f14016b, this.f14015a, arrayList, false)) {
                        fVar2 = this.f14015a.f14067i;
                        z2 = true;
                    }
                } else {
                    arrayList = null;
                }
                if (!z2) {
                    if (l0Var == null) {
                        RouteSelector.C3321a aVar3 = this.f14020f;
                        if (aVar3.m6949a()) {
                            List<Route> list2 = aVar3.f14057a;
                            int i10 = aVar3.f14058b;
                            aVar3.f14058b = i10 + 1;
                            l0Var = list2.get(i10);
                        } else {
                            throw new NoSuchElementException();
                        }
                    }
                    fVar2 = new RealConnection(this.f14017c, l0Var);
                    this.f14022h = fVar2;
                }
            } else {
                throw new IOException("Canceled");
            }
        }
        if (z2) {
            Objects.requireNonNull(this.f14019e);
            return fVar2;
        }
        fVar2.m6967c(i, i2, i3, i4, z, this.f14018d, this.f14019e);
        this.f14017c.f14046e.m6955a(fVar2.f14026c);
        synchronized (this.f14017c) {
            this.f14022h = null;
            if (this.f14017c.m6956c(this.f14016b, this.f14015a, arrayList, true)) {
                fVar2.f14034k = true;
                socket = fVar2.f14028e;
                fVar2 = this.f14015a.f14067i;
                this.f14024j = l0Var;
            } else {
                RealConnectionPool gVar = this.f14017c;
                if (!gVar.f14047f) {
                    gVar.f14047f = true;
                    RealConnectionPool.f14041g.execute(gVar.f14044c);
                }
                gVar.f14045d.add(fVar2);
                this.f14015a.m6948a(fVar2);
            }
        }
        C3002e.m7302f(socket);
        Objects.requireNonNull(this.f14019e);
        return fVar2;
    }

    /* renamed from: b */
    public final RealConnection m6971b(int i, int i2, int i3, int i4, boolean z, boolean z2) {
        while (true) {
            RealConnection a = m6972a(i, i2, i3, i4, z);
            synchronized (this.f14017c) {
                if (a.f14036m == 0 && !a.m6963g()) {
                    return a;
                }
                boolean z3 = false;
                if (!a.f14028e.isClosed() && !a.f14028e.isInputShutdown() && !a.f14028e.isOutputShutdown()) {
                    Http2Connection fVar = a.f14031h;
                    if (fVar != null) {
                        long nanoTime = System.nanoTime();
                        synchronized (fVar) {
                            if (!fVar.f17429g) {
                                if (fVar.f17436n >= fVar.f17435m || nanoTime < fVar.f17438p) {
                                    z3 = true;
                                }
                            }
                        }
                    } else {
                        if (z2) {
                            try {
                                int soTimeout = a.f14028e.getSoTimeout();
                                a.f14028e.setSoTimeout(1);
                                if (a.f14032i.mo2084A()) {
                                    a.f14028e.setSoTimeout(soTimeout);
                                } else {
                                    a.f14028e.setSoTimeout(soTimeout);
                                }
                            } catch (SocketTimeoutException unused) {
                            } catch (IOException unused2) {
                            }
                        }
                        z3 = true;
                    }
                }
                if (z3) {
                    return a;
                }
                a.m6961i();
            }
        }
    }

    /* renamed from: c */
    public boolean m6970c() {
        synchronized (this.f14017c) {
            boolean z = true;
            if (this.f14024j != null) {
                return true;
            }
            if (m6969d()) {
                this.f14024j = this.f14015a.f14067i.f14026c;
                return true;
            }
            RouteSelector.C3321a aVar = this.f14020f;
            if ((aVar == null || !aVar.m6949a()) && !this.f14021g.m6951a()) {
                z = false;
            }
            return z;
        }
    }

    /* renamed from: d */
    public final boolean m6969d() {
        RealConnection fVar = this.f14015a.f14067i;
        return fVar != null && fVar.f14035l == 0 && C3002e.m7288t(fVar.f14026c.f12227a.f12109a, this.f14016b.f12109a);
    }

    /* renamed from: e */
    public void m6968e() {
        synchronized (this.f14017c) {
            this.f14023i = true;
        }
    }
}
