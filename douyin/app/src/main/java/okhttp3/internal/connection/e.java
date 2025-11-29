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
import okhttp3.f0;
import okhttp3.i0.c;
import okhttp3.r;
import okhttp3.v;

/* compiled from: RouteSelector.java */
/* loaded from: classes2.dex */
public final class e {

    /* renamed from: a  reason: collision with root package name */
    private final okhttp3.a f10451a;

    /* renamed from: b  reason: collision with root package name */
    private final d f10452b;

    /* renamed from: c  reason: collision with root package name */
    private final okhttp3.e f10453c;

    /* renamed from: d  reason: collision with root package name */
    private final r f10454d;
    private int f;
    private List<Proxy> e = Collections.emptyList();
    private List<InetSocketAddress> g = Collections.emptyList();
    private final List<f0> h = new ArrayList();

    /* compiled from: RouteSelector.java */
    /* loaded from: classes2.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        private final List<f0> f10455a;

        /* renamed from: b  reason: collision with root package name */
        private int f10456b = 0;

        a(List<f0> list) {
            this.f10455a = list;
        }

        public List<f0> a() {
            return new ArrayList(this.f10455a);
        }

        public boolean b() {
            return this.f10456b < this.f10455a.size();
        }

        public f0 c() {
            if (b()) {
                List<f0> list = this.f10455a;
                int i = this.f10456b;
                this.f10456b = i + 1;
                return list.get(i);
            }
            throw new NoSuchElementException();
        }
    }

    public e(okhttp3.a aVar, d dVar, okhttp3.e eVar, r rVar) {
        this.f10451a = aVar;
        this.f10452b = dVar;
        this.f10453c = eVar;
        this.f10454d = rVar;
        a(aVar.k(), aVar.f());
    }

    private boolean c() {
        return this.f < this.e.size();
    }

    private Proxy d() throws IOException {
        if (c()) {
            List<Proxy> list = this.e;
            int i = this.f;
            this.f = i + 1;
            Proxy proxy = list.get(i);
            a(proxy);
            return proxy;
        }
        throw new SocketException("No route to " + this.f10451a.k().h() + "; exhausted proxy configurations: " + this.e);
    }

    public boolean a() {
        return c() || !this.h.isEmpty();
    }

    public a b() throws IOException {
        if (a()) {
            ArrayList arrayList = new ArrayList();
            while (c()) {
                Proxy d2 = d();
                int size = this.g.size();
                for (int i = 0; i < size; i++) {
                    f0 f0Var = new f0(this.f10451a, d2, this.g.get(i));
                    if (this.f10452b.c(f0Var)) {
                        this.h.add(f0Var);
                    } else {
                        arrayList.add(f0Var);
                    }
                }
                if (!arrayList.isEmpty()) {
                    break;
                }
            }
            if (arrayList.isEmpty()) {
                arrayList.addAll(this.h);
                this.h.clear();
            }
            return new a(arrayList);
        }
        throw new NoSuchElementException();
    }

    public void a(f0 f0Var, IOException iOException) {
        if (!(f0Var.b().type() == Proxy.Type.DIRECT || this.f10451a.h() == null)) {
            this.f10451a.h().connectFailed(this.f10451a.k().u(), f0Var.b().address(), iOException);
        }
        this.f10452b.b(f0Var);
    }

    private void a(v vVar, Proxy proxy) {
        if (proxy != null) {
            this.e = Collections.singletonList(proxy);
        } else {
            List<Proxy> select = this.f10451a.h().select(vVar.u());
            this.e = (select == null || select.isEmpty()) ? c.a(Proxy.NO_PROXY) : c.a(select);
        }
        this.f = 0;
    }

    private void a(Proxy proxy) throws IOException {
        String str;
        int i;
        this.g = new ArrayList();
        if (proxy.type() == Proxy.Type.DIRECT || proxy.type() == Proxy.Type.SOCKS) {
            str = this.f10451a.k().h();
            i = this.f10451a.k().n();
        } else {
            SocketAddress address = proxy.address();
            if (address instanceof InetSocketAddress) {
                InetSocketAddress inetSocketAddress = (InetSocketAddress) address;
                str = a(inetSocketAddress);
                i = inetSocketAddress.getPort();
            } else {
                throw new IllegalArgumentException("Proxy.address() is not an InetSocketAddress: " + address.getClass());
            }
        }
        if (i < 1 || i > 65535) {
            throw new SocketException("No route to " + str + ":" + i + "; port is out of range");
        } else if (proxy.type() == Proxy.Type.SOCKS) {
            this.g.add(InetSocketAddress.createUnresolved(str, i));
        } else {
            this.f10454d.a(this.f10453c, str);
            List<InetAddress> a2 = this.f10451a.c().a(str);
            if (!a2.isEmpty()) {
                this.f10454d.a(this.f10453c, str, a2);
                int size = a2.size();
                for (int i2 = 0; i2 < size; i2++) {
                    this.g.add(new InetSocketAddress(a2.get(i2), i));
                }
                return;
            }
            throw new UnknownHostException(this.f10451a.c() + " returned no addresses for " + str);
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
