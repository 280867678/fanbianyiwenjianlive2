package p451h;

import com.arialyy.aria.core.inf.IOptionConstant;
import java.net.InetSocketAddress;
import java.net.Proxy;
import p426f.p440x.p442c.C7603l;

/* renamed from: h.g0 */
/* loaded from: classes2.dex */
public final class C7675g0 {

    /* renamed from: a */
    private final C7634a f30184a;

    /* renamed from: b */
    private final Proxy f30185b;

    /* renamed from: c */
    private final InetSocketAddress f30186c;

    public C7675g0(C7634a c7634a, Proxy proxy, InetSocketAddress inetSocketAddress) {
        C7603l.m1980e(c7634a, "address");
        C7603l.m1980e(proxy, IOptionConstant.proxy);
        C7603l.m1980e(inetSocketAddress, "socketAddress");
        this.f30184a = c7634a;
        this.f30185b = proxy;
        this.f30186c = inetSocketAddress;
    }

    /* renamed from: a */
    public final C7634a m1670a() {
        return this.f30184a;
    }

    /* renamed from: b */
    public final Proxy m1669b() {
        return this.f30185b;
    }

    /* renamed from: c */
    public final boolean m1668c() {
        return this.f30184a.m1899k() != null && this.f30185b.type() == Proxy.Type.HTTP;
    }

    /* renamed from: d */
    public final InetSocketAddress m1667d() {
        return this.f30186c;
    }

    public boolean equals(Object obj) {
        if (obj instanceof C7675g0) {
            C7675g0 c7675g0 = (C7675g0) obj;
            if (C7603l.m1984a(c7675g0.f30184a, this.f30184a) && C7603l.m1984a(c7675g0.f30185b, this.f30185b) && C7603l.m1984a(c7675g0.f30186c, this.f30186c)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((527 + this.f30184a.hashCode()) * 31) + this.f30185b.hashCode()) * 31) + this.f30186c.hashCode();
    }

    public String toString() {
        return "Route{" + this.f30186c + '}';
    }
}
