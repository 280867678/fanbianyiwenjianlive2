package okhttp3.internal.connection;

import com.xiaomi.mipush.sdk.C16737c;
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
import okhttp3.AbstractC19999e;
import okhttp3.AbstractC20147r;
import okhttp3.C19967a;
import okhttp3.C19982af;
import okhttp3.C20156v;
import okhttp3.internal.C20026c;

/* renamed from: okhttp3.internal.connection.e */
/* loaded from: classes.dex */
public final class C20037e {

    /* renamed from: a */
    private final C19967a f61739a;

    /* renamed from: b */
    private final C20036d f61740b;

    /* renamed from: c */
    private final AbstractC19999e f61741c;

    /* renamed from: d */
    private final AbstractC20147r f61742d;

    /* renamed from: f */
    private int f61744f;

    /* renamed from: e */
    private List<Proxy> f61743e = Collections.emptyList();

    /* renamed from: g */
    private List<InetSocketAddress> f61745g = Collections.emptyList();

    /* renamed from: h */
    private final List<C19982af> f61746h = new ArrayList();

    public C20037e(C19967a aVar, C20036d dVar, AbstractC19999e eVar, AbstractC20147r rVar) {
        this.f61739a = aVar;
        this.f61740b = dVar;
        this.f61741c = eVar;
        this.f61742d = rVar;
        m8265a(aVar.m8597a(), aVar.m8589h());
    }

    /* renamed from: a */
    public boolean m8269a() {
        return m8263c() || !this.f61746h.isEmpty();
    }

    /* renamed from: b */
    public C20038a m8264b() throws IOException {
        if (m8269a()) {
            ArrayList arrayList = new ArrayList();
            while (m8263c()) {
                Proxy d = m8262d();
                int size = this.f61745g.size();
                for (int i = 0; i < size; i++) {
                    C19982af afVar = new C19982af(this.f61739a, d, this.f61745g.get(i));
                    if (this.f61740b.m8270c(afVar)) {
                        this.f61746h.add(afVar);
                    } else {
                        arrayList.add(afVar);
                    }
                }
                if (!arrayList.isEmpty()) {
                    break;
                }
            }
            if (arrayList.isEmpty()) {
                arrayList.addAll(this.f61746h);
                this.f61746h.clear();
            }
            return new C20038a(arrayList);
        }
        throw new NoSuchElementException();
    }

    /* renamed from: a */
    public void m8266a(C19982af afVar, IOException iOException) {
        if (!(afVar.m8493b().type() == Proxy.Type.DIRECT || this.f61739a.m8590g() == null)) {
            this.f61739a.m8590g().connectFailed(this.f61739a.m8597a().m7708b(), afVar.m8493b().address(), iOException);
        }
        this.f61740b.m8272a(afVar);
    }

    /* renamed from: a */
    private void m8265a(C20156v vVar, Proxy proxy) {
        if (proxy != null) {
            this.f61743e = Collections.singletonList(proxy);
        } else {
            List<Proxy> select = this.f61739a.m8590g().select(vVar.m7708b());
            this.f61743e = (select == null || select.isEmpty()) ? C20026c.m8313a(Proxy.NO_PROXY) : C20026c.m8319a(select);
        }
        this.f61744f = 0;
    }

    /* renamed from: c */
    private boolean m8263c() {
        return this.f61744f < this.f61743e.size();
    }

    /* renamed from: d */
    private Proxy m8262d() throws IOException {
        if (m8263c()) {
            List<Proxy> list = this.f61743e;
            int i = this.f61744f;
            this.f61744f = i + 1;
            Proxy proxy = list.get(i);
            m8267a(proxy);
            return proxy;
        }
        throw new SocketException("No route to " + this.f61739a.m8597a().m7692i() + "; exhausted proxy configurations: " + this.f61743e);
    }

    /* renamed from: a */
    private void m8267a(Proxy proxy) throws IOException {
        String str;
        int i;
        this.f61745g = new ArrayList();
        if (proxy.type() == Proxy.Type.DIRECT || proxy.type() == Proxy.Type.SOCKS) {
            str = this.f61739a.m8597a().m7692i();
            i = this.f61739a.m8597a().m7691j();
        } else {
            SocketAddress address = proxy.address();
            if (address instanceof InetSocketAddress) {
                InetSocketAddress inetSocketAddress = (InetSocketAddress) address;
                str = m8268a(inetSocketAddress);
                i = inetSocketAddress.getPort();
            } else {
                throw new IllegalArgumentException("Proxy.address() is not an InetSocketAddress: " + address.getClass());
            }
        }
        if (i < 1 || i > 65535) {
            throw new SocketException("No route to " + str + C16737c.f52579I + i + "; port is out of range");
        } else if (proxy.type() == Proxy.Type.SOCKS) {
            this.f61745g.add(InetSocketAddress.createUnresolved(str, i));
        } else {
            this.f61742d.m7786a(this.f61741c, str);
            List<InetAddress> a = this.f61739a.m8595b().mo7790a(str);
            if (!a.isEmpty()) {
                this.f61742d.m7785a(this.f61741c, str, a);
                int size = a.size();
                for (int i2 = 0; i2 < size; i2++) {
                    this.f61745g.add(new InetSocketAddress(a.get(i2), i));
                }
                return;
            }
            throw new UnknownHostException(this.f61739a.m8595b() + " returned no addresses for " + str);
        }
    }

    /* renamed from: a */
    static String m8268a(InetSocketAddress inetSocketAddress) {
        InetAddress address = inetSocketAddress.getAddress();
        if (address == null) {
            return inetSocketAddress.getHostName();
        }
        return address.getHostAddress();
    }

    /* renamed from: okhttp3.internal.connection.e$a */
    /* loaded from: classes.dex */
    public static final class C20038a {

        /* renamed from: a */
        private final List<C19982af> f61747a;

        /* renamed from: b */
        private int f61748b = 0;

        C20038a(List<C19982af> list) {
            this.f61747a = list;
        }

        /* renamed from: a */
        public boolean m8261a() {
            return this.f61748b < this.f61747a.size();
        }

        /* renamed from: b */
        public C19982af m8260b() {
            if (m8261a()) {
                List<C19982af> list = this.f61747a;
                int i = this.f61748b;
                this.f61748b = i + 1;
                return list.get(i);
            }
            throw new NoSuchElementException();
        }

        /* renamed from: c */
        public List<C19982af> m8259c() {
            return new ArrayList(this.f61747a);
        }
    }
}
