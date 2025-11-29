package p446h.p447i0.p448c;

import com.arialyy.aria.core.inf.IOptionConstant;
import java.net.Authenticator;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.PasswordAuthentication;
import java.net.Proxy;
import java.net.SocketAddress;
import java.util.List;
import java.util.Objects;
import p421f.p424c0.C7122p;
import p421f.p425s.C7168j;
import p421f.p435x.p437c.C7256g;
import p421f.p435x.p437c.C7261l;
import p446h.AbstractC7295b;
import p446h.AbstractC7535r;
import p446h.C7291a;
import p446h.C7308c0;
import p446h.C7320e0;
import p446h.C7332g0;
import p446h.C7333h;
import p446h.C7533p;
import p446h.C7553w;

/* renamed from: h.i0.c.b */
/* loaded from: classes2.dex */
public final class C7344b implements AbstractC7295b {

    /* renamed from: d */
    private final AbstractC7535r f29566d;

    public C7344b(AbstractC7535r abstractC7535r) {
        C7261l.m1863e(abstractC7535r, "defaultDns");
        this.f29566d = abstractC7535r;
    }

    public /* synthetic */ C7344b(AbstractC7535r abstractC7535r, int i, C7256g c7256g) {
        this((i & 1) != 0 ? AbstractC7535r.f30157a : abstractC7535r);
    }

    /* renamed from: b */
    private final InetAddress m1488b(Proxy proxy, C7553w c7553w, AbstractC7535r abstractC7535r) {
        Proxy.Type type = proxy.type();
        if (type != null && C7343a.f29565a[type.ordinal()] == 1) {
            return (InetAddress) C7168j.m1988w(abstractC7535r.mo818a(c7553w.m770i()));
        }
        SocketAddress address = proxy.address();
        Objects.requireNonNull(address, "null cannot be cast to non-null type java.net.InetSocketAddress");
        InetAddress address2 = ((InetSocketAddress) address).getAddress();
        C7261l.m1864d(address2, "(address() as InetSocketAddress).address");
        return address2;
    }

    @Override // p446h.AbstractC7295b
    /* renamed from: a */
    public C7308c0 mo1489a(C7332g0 c7332g0, C7320e0 c7320e0) {
        Proxy proxy;
        boolean m2145m;
        AbstractC7535r abstractC7535r;
        PasswordAuthentication requestPasswordAuthentication;
        C7291a m1559a;
        C7261l.m1863e(c7320e0, "response");
        List<C7333h> m1621B = c7320e0.m1621B();
        C7308c0 m1606Q = c7320e0.m1606Q();
        C7553w m1663k = m1606Q.m1663k();
        boolean z = c7320e0.m1620C() == 407;
        if (c7332g0 == null || (proxy = c7332g0.m1558b()) == null) {
            proxy = Proxy.NO_PROXY;
        }
        for (C7333h c7333h : m1621B) {
            m2145m = C7122p.m2145m("Basic", c7333h.m1553c(), true);
            if (m2145m) {
                if (c7332g0 == null || (m1559a = c7332g0.m1559a()) == null || (abstractC7535r = m1559a.m1790c()) == null) {
                    abstractC7535r = this.f29566d;
                }
                if (z) {
                    SocketAddress address = proxy.address();
                    Objects.requireNonNull(address, "null cannot be cast to non-null type java.net.InetSocketAddress");
                    InetSocketAddress inetSocketAddress = (InetSocketAddress) address;
                    String hostName = inetSocketAddress.getHostName();
                    C7261l.m1864d(proxy, IOptionConstant.proxy);
                    requestPasswordAuthentication = Authenticator.requestPasswordAuthentication(hostName, m1488b(proxy, m1663k, abstractC7535r), inetSocketAddress.getPort(), m1663k.m761r(), c7333h.m1554b(), c7333h.m1553c(), m1663k.m759t(), Authenticator.RequestorType.PROXY);
                } else {
                    String m770i = m1663k.m770i();
                    C7261l.m1864d(proxy, IOptionConstant.proxy);
                    requestPasswordAuthentication = Authenticator.requestPasswordAuthentication(m770i, m1488b(proxy, m1663k, abstractC7535r), m1663k.m765n(), m1663k.m761r(), c7333h.m1554b(), c7333h.m1553c(), m1663k.m759t(), Authenticator.RequestorType.SERVER);
                }
                if (requestPasswordAuthentication != null) {
                    String str = z ? "Proxy-Authorization" : "Authorization";
                    String userName = requestPasswordAuthentication.getUserName();
                    C7261l.m1864d(userName, "auth.userName");
                    char[] password = requestPasswordAuthentication.getPassword();
                    C7261l.m1864d(password, "auth.password");
                    return m1606Q.m1665i().m1660c(str, C7533p.m829a(userName, new String(password), c7333h.m1555a())).m1662a();
                }
            }
        }
        return null;
    }
}
