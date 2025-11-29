package p448h;

import com.arialyy.aria.core.inf.IOptionConstant;
import java.net.InetSocketAddress;
import java.net.Proxy;
import p423f.p437x.p439c.C7234l;

/* renamed from: h.g0 */
/* loaded from: classes2.dex */
public final class C7305g0 {

    /* renamed from: a */
    private final C7264a f26576a;

    /* renamed from: b */
    private final Proxy f26577b;

    /* renamed from: c */
    private final InetSocketAddress f26578c;

    public C7305g0(C7264a c7264a, Proxy proxy, InetSocketAddress inetSocketAddress) {
        C7234l.m30617e(c7264a, "address");
        C7234l.m30617e(proxy, IOptionConstant.proxy);
        C7234l.m30617e(inetSocketAddress, "socketAddress");
        this.f26576a = c7264a;
        this.f26577b = proxy;
        this.f26578c = inetSocketAddress;
    }

    /* renamed from: a */
    public final C7264a mo25310a() {
        return this.f26576a;
    }

    /* renamed from: b */
    public final Proxy mo25311b() {
        return this.f26577b;
    }

    /* renamed from: c */
    public final boolean mo25312c() {
        return this.f26576a.mo25074k() != null && this.f26577b.type() == Proxy.Type.HTTP;
    }

    /* renamed from: d */
    public final InetSocketAddress mo25313d() {
        return this.f26578c;
    }

    public boolean equals(Object obj) {
        if (obj instanceof C7305g0) {
            C7305g0 c7305g0 = (C7305g0) obj;
            if (C7234l.m30613a(c7305g0.f26576a, this.f26576a) && C7234l.m30613a(c7305g0.f26577b, this.f26577b) && C7234l.m30613a(c7305g0.f26578c, this.f26578c)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((527 + this.f26576a.hashCode()) * 31) + this.f26577b.hashCode()) * 31) + this.f26578c.hashCode();
    }

    public String toString() {
        return "Route{" + this.f26578c + '}';
    }
}
