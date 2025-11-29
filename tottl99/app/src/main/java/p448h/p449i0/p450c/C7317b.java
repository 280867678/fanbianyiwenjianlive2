package p448h.p449i0.p450c;

import com.arialyy.aria.core.inf.IOptionConstant;
import java.net.Authenticator;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.PasswordAuthentication;
import java.net.Proxy;
import java.net.SocketAddress;
import java.util.List;
import java.util.Objects;
import p423f.p426c0.C7095p;
import p423f.p427s.C7141j;
import p423f.p437x.p439c.C7229g;
import p423f.p437x.p439c.C7234l;
import p448h.AbstractC7268b;
import p448h.AbstractC7508r;
import p448h.C7264a;
import p448h.C7281c0;
import p448h.C7293e0;
import p448h.C7305g0;
import p448h.C7306h;
import p448h.C7506p;
import p448h.C7526w;

/* renamed from: h.i0.c.b */
/* loaded from: classes2.dex */
public final class C7317b implements AbstractC7268b {

    /* renamed from: d */
    private final AbstractC7508r f26717d;

    public C7317b(AbstractC7508r abstractC7508r) {
        C7234l.m30617e(abstractC7508r, "defaultDns");
        this.f26717d = abstractC7508r;
    }

    public /* synthetic */ C7317b(AbstractC7508r abstractC7508r, int i, C7229g c7229g) {
        this((i & 1) != 0 ? AbstractC7508r.f27308a : abstractC7508r);
    }

    /* renamed from: b */
    private final InetAddress m31025b(Proxy proxy, C7526w c7526w, AbstractC7508r abstractC7508r) {
        Proxy.Type type = proxy.type();
        if (type != null && C7316a.f26716a[type.ordinal()] == 1) {
            return (InetAddress) C7141j.m30478w(abstractC7508r.mo25837a(c7526w.mo25893i()));
        }
        SocketAddress address = proxy.address();
        Objects.requireNonNull(address, "null cannot be cast to non-null type java.net.InetSocketAddress");
        InetAddress address2 = ((InetSocketAddress) address).getAddress();
        C7234l.m30616d(address2, "(address() as InetSocketAddress).address");
        return address2;
    }

    @Override // p448h.AbstractC7268b
    /* renamed from: a */
    public C7281c0 mo25153a(C7305g0 c7305g0, C7293e0 c7293e0) {
        Proxy proxy;
        boolean m30315m;
        AbstractC7508r abstractC7508r;
        PasswordAuthentication requestPasswordAuthentication;
        C7264a mo25310a;
        C7234l.m30617e(c7293e0, "response");
        List<C7306h> mo25237B = c7293e0.mo25237B();
        C7281c0 mo25251Q = c7293e0.mo25251Q();
        C7526w mo25193k = mo25251Q.mo25193k();
        boolean z = c7293e0.mo25238C() == 407;
        if (c7305g0 == null || (proxy = c7305g0.mo25311b()) == null) {
            proxy = Proxy.NO_PROXY;
        }
        for (C7306h c7306h : mo25237B) {
            m30315m = C7095p.m30315m("Basic", c7306h.mo25319c(), true);
            if (m30315m) {
                if (c7305g0 == null || (mo25310a = c7305g0.mo25310a()) == null || (abstractC7508r = mo25310a.mo25064c()) == null) {
                    abstractC7508r = this.f26717d;
                }
                if (z) {
                    SocketAddress address = proxy.address();
                    Objects.requireNonNull(address, "null cannot be cast to non-null type java.net.InetSocketAddress");
                    InetSocketAddress inetSocketAddress = (InetSocketAddress) address;
                    String hostName = inetSocketAddress.getHostName();
                    C7234l.m30616d(proxy, IOptionConstant.proxy);
                    requestPasswordAuthentication = Authenticator.requestPasswordAuthentication(hostName, m31025b(proxy, mo25193k, abstractC7508r), inetSocketAddress.getPort(), mo25193k.mo25902r(), c7306h.mo25318b(), c7306h.mo25319c(), mo25193k.mo25904t(), Authenticator.RequestorType.PROXY);
                } else {
                    String mo25893i = mo25193k.mo25893i();
                    C7234l.m30616d(proxy, IOptionConstant.proxy);
                    requestPasswordAuthentication = Authenticator.requestPasswordAuthentication(mo25893i, m31025b(proxy, mo25193k, abstractC7508r), mo25193k.mo25898n(), mo25193k.mo25902r(), c7306h.mo25318b(), c7306h.mo25319c(), mo25193k.mo25904t(), Authenticator.RequestorType.SERVER);
                }
                if (requestPasswordAuthentication != null) {
                    String str = z ? "Proxy-Authorization" : "Authorization";
                    String userName = requestPasswordAuthentication.getUserName();
                    C7234l.m30616d(userName, "auth.userName");
                    char[] password = requestPasswordAuthentication.getPassword();
                    C7234l.m30616d(password, "auth.password");
                    return mo25251Q.mo25191i().mo25197c(str, C7506p.m31838a(userName, new String(password), c7306h.mo25317a())).mo25195a();
                }
            }
        }
        return null;
    }
}
