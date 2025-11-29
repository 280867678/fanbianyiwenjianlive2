package p451h.p452k0.p453c;

import com.arialyy.aria.core.inf.IOptionConstant;
import java.net.Authenticator;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.PasswordAuthentication;
import java.net.Proxy;
import java.net.SocketAddress;
import java.util.List;
import java.util.Objects;
import p426f.p429c0.C7464p;
import p426f.p430s.C7510j;
import p426f.p440x.p442c.C7598g;
import p426f.p440x.p442c.C7603l;
import p451h.AbstractC7638b;
import p451h.AbstractC7899r;
import p451h.C7634a;
import p451h.C7651c0;
import p451h.C7663e0;
import p451h.C7675g0;
import p451h.C7676h;
import p451h.C7897p;
import p451h.C7917w;

/* renamed from: h.k0.c.b */
/* loaded from: classes2.dex */
public final class C7691b implements AbstractC7638b {

    /* renamed from: d */
    private final AbstractC7899r f30326d;

    public C7691b(AbstractC7899r abstractC7899r) {
        C7603l.m1980e(abstractC7899r, "defaultDns");
        this.f30326d = abstractC7899r;
    }

    public /* synthetic */ C7691b(AbstractC7899r abstractC7899r, int i, C7598g c7598g) {
        this((i & 1) != 0 ? AbstractC7899r.f31019a : abstractC7899r);
    }

    /* renamed from: b */
    private final InetAddress m1590b(Proxy proxy, C7917w c7917w, AbstractC7899r abstractC7899r) {
        Proxy.Type type = proxy.type();
        if (type != null && C7690a.f30325a[type.ordinal()] == 1) {
            return (InetAddress) C7510j.m2107y(abstractC7899r.mo866a(c7917w.m818i()));
        }
        SocketAddress address = proxy.address();
        Objects.requireNonNull(address, "null cannot be cast to non-null type java.net.InetSocketAddress");
        InetAddress address2 = ((InetSocketAddress) address).getAddress();
        C7603l.m1981d(address2, "(address() as InetSocketAddress).address");
        return address2;
    }

    @Override // p451h.AbstractC7638b
    /* renamed from: a */
    public C7651c0 mo1591a(C7675g0 c7675g0, C7663e0 c7663e0) {
        Proxy proxy;
        boolean m2271m;
        AbstractC7899r abstractC7899r;
        PasswordAuthentication requestPasswordAuthentication;
        C7634a m1670a;
        C7603l.m1980e(c7663e0, "response");
        List<C7676h> m1732D = c7663e0.m1732D();
        C7651c0 m1717S = c7663e0.m1717S();
        C7917w m1777k = m1717S.m1777k();
        boolean z = c7663e0.m1731E() == 407;
        if (c7675g0 == null || (proxy = c7675g0.m1669b()) == null) {
            proxy = Proxy.NO_PROXY;
        }
        for (C7676h c7676h : m1732D) {
            m2271m = C7464p.m2271m("Basic", c7676h.m1664c(), true);
            if (m2271m) {
                if (c7675g0 == null || (m1670a = c7675g0.m1670a()) == null || (abstractC7899r = m1670a.m1907c()) == null) {
                    abstractC7899r = this.f30326d;
                }
                if (z) {
                    SocketAddress address = proxy.address();
                    Objects.requireNonNull(address, "null cannot be cast to non-null type java.net.InetSocketAddress");
                    InetSocketAddress inetSocketAddress = (InetSocketAddress) address;
                    String hostName = inetSocketAddress.getHostName();
                    C7603l.m1981d(proxy, IOptionConstant.proxy);
                    requestPasswordAuthentication = Authenticator.requestPasswordAuthentication(hostName, m1590b(proxy, m1777k, abstractC7899r), inetSocketAddress.getPort(), m1777k.m809r(), c7676h.m1665b(), c7676h.m1664c(), m1777k.m807t(), Authenticator.RequestorType.PROXY);
                } else {
                    String m818i = m1777k.m818i();
                    C7603l.m1981d(proxy, IOptionConstant.proxy);
                    requestPasswordAuthentication = Authenticator.requestPasswordAuthentication(m818i, m1590b(proxy, m1777k, abstractC7899r), m1777k.m813n(), m1777k.m809r(), c7676h.m1665b(), c7676h.m1664c(), m1777k.m807t(), Authenticator.RequestorType.SERVER);
                }
                if (requestPasswordAuthentication != null) {
                    String str = z ? "Proxy-Authorization" : "Authorization";
                    String userName = requestPasswordAuthentication.getUserName();
                    C7603l.m1981d(userName, "auth.userName");
                    char[] password = requestPasswordAuthentication.getPassword();
                    C7603l.m1981d(password, "auth.password");
                    return m1717S.m1779i().m1774c(str, C7897p.m877a(userName, new String(password), c7676h.m1666a())).m1776a();
                }
            }
        }
        return null;
    }
}
