package com;

import arm.ok;
import com.xiaomi.mipush.sdk.C16737c;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.SocketAddress;
import java.net.SocketException;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.NoSuchElementException;

/* compiled from: ۢۖۢۢۢۖۢۢۖۢۢۢۢۢۖۢۖۖۖۢۢۖۢۖۖۢۖۖۢۖ */
/* renamed from: com.de */
/* loaded from: classes6.dex */
public final class C4491de {

    /* renamed from: a */
    public final C7660iZ f13111a;

    /* renamed from: b */
    public final C3488bc f13112b;

    /* renamed from: c */
    public Proxy f13113c;

    /* renamed from: d */
    public InetSocketAddress f13114d;

    /* renamed from: e */
    public List<Proxy> f13115e;

    /* renamed from: f */
    public int f13116f;

    /* renamed from: h */
    public int f13118h;

    /* renamed from: g */
    public List<InetSocketAddress> f13117g = Collections.emptyList();

    /* renamed from: i */
    public final List<ok> f13119i = new ArrayList();

    public C4491de(C7660iZ iZVar, C3488bc bcVar) {
        List<Proxy> list;
        this.f13115e = Collections.emptyList();
        this.f13111a = iZVar;
        this.f13112b = bcVar;
        C4490dd ddVar = iZVar.f25481a;
        Proxy proxy = iZVar.f25488h;
        if (proxy != null) {
            list = Collections.singletonList(proxy);
        } else {
            List<Proxy> select = iZVar.f25487g.select(ddVar.m55560f());
            list = (select == null || select.isEmpty()) ? C8600oh.m42067a(Proxy.NO_PROXY) : C8600oh.m42068a(select);
        }
        this.f13115e = list;
        this.f13116f = 0;
    }

    /* renamed from: a */
    public final boolean m55559a() {
        return this.f13118h < this.f13117g.size();
    }

    /* renamed from: b */
    public final boolean m55558b() {
        return this.f13116f < this.f13115e.size();
    }

    /* renamed from: c */
    public C8062lf m55557c() {
        String str;
        int i;
        if (!m55559a()) {
            if (!m55558b()) {
                if (!this.f13119i.isEmpty()) {
                    return this.f13119i.remove(0);
                }
                throw new NoSuchElementException();
            } else if (m55558b()) {
                List<Proxy> list = this.f13115e;
                int i2 = this.f13116f;
                this.f13116f = i2 + 1;
                Proxy proxy = list.get(i2);
                this.f13117g = new ArrayList();
                if (proxy.type() == Proxy.Type.DIRECT || proxy.type() == Proxy.Type.SOCKS) {
                    C4490dd ddVar = this.f13111a.f25481a;
                    str = ddVar.f13106d;
                    i = ddVar.f13107e;
                } else {
                    SocketAddress address = proxy.address();
                    if (address instanceof InetSocketAddress) {
                        InetSocketAddress inetSocketAddress = (InetSocketAddress) address;
                        InetAddress address2 = inetSocketAddress.getAddress();
                        str = address2 == null ? inetSocketAddress.getHostName() : address2.getHostAddress();
                        i = inetSocketAddress.getPort();
                    } else {
                        StringBuilder a = C7565hQ.m44562a("Proxy.address() is not an InetSocketAddress: ");
                        a.append(address.getClass());
                        throw new IllegalArgumentException(a.toString());
                    }
                }
                if (i < 1 || i > 65535) {
                    throw new SocketException("No route to " + str + C16737c.f52579I + i + "; port is out of range");
                }
                if (proxy.type() == Proxy.Type.SOCKS) {
                    this.f13117g.add(InetSocketAddress.createUnresolved(str, i));
                } else if (((C12149tb) this.f13111a.f25482b) == null) {
                    throw null;
                } else if (str != null) {
                    List asList = Arrays.asList(InetAddress.getAllByName(str));
                    int size = asList.size();
                    for (int i3 = 0; i3 < size; i3++) {
                        this.f13117g.add(new InetSocketAddress((InetAddress) asList.get(i3), i));
                    }
                } else {
                    throw new UnknownHostException("hostname == null");
                }
                this.f13118h = 0;
                this.f13113c = proxy;
            } else {
                StringBuilder a2 = C7565hQ.m44562a("No route to ");
                a2.append(this.f13111a.f25481a.f13106d);
                a2.append("; exhausted proxy configurations: ");
                a2.append(this.f13115e);
                throw new SocketException(a2.toString());
            }
        }
        if (m55559a()) {
            List<InetSocketAddress> list2 = this.f13117g;
            int i4 = this.f13118h;
            this.f13118h = i4 + 1;
            InetSocketAddress inetSocketAddress2 = list2.get(i4);
            this.f13114d = inetSocketAddress2;
            ok lfVar = new C8062lf(this.f13111a, this.f13113c, inetSocketAddress2);
            if (!this.f13112b.m60326c(lfVar)) {
                return lfVar;
            }
            this.f13119i.add(lfVar);
            return m55557c();
        }
        StringBuilder a3 = C7565hQ.m44562a("No route to ");
        a3.append(this.f13111a.f25481a.f13106d);
        a3.append("; exhausted inet socket addresses: ");
        a3.append(this.f13117g);
        throw new SocketException(a3.toString());
    }
}
