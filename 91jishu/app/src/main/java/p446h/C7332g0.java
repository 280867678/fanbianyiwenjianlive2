package p446h;

import com.arialyy.aria.core.inf.IOptionConstant;
import java.net.InetSocketAddress;
import java.net.Proxy;
import p421f.p435x.p437c.C7261l;

/* renamed from: h.g0 */
/* loaded from: classes2.dex */
public final class C7332g0 {

    /* renamed from: a */
    private final C7291a f29425a;

    /* renamed from: b */
    private final Proxy f29426b;

    /* renamed from: c */
    private final InetSocketAddress f29427c;

    public C7332g0(C7291a c7291a, Proxy proxy, InetSocketAddress inetSocketAddress) {
        C7261l.m1863e(c7291a, "address");
        C7261l.m1863e(proxy, IOptionConstant.proxy);
        C7261l.m1863e(inetSocketAddress, "socketAddress");
        this.f29425a = c7291a;
        this.f29426b = proxy;
        this.f29427c = inetSocketAddress;
    }

    /* renamed from: a */
    public final C7291a m1559a() {
        return this.f29425a;
    }

    /* renamed from: b */
    public final Proxy m1558b() {
        return this.f29426b;
    }

    /* renamed from: c */
    public final boolean m1557c() {
        return this.f29425a.m1782k() != null && this.f29426b.type() == Proxy.Type.HTTP;
    }

    /* renamed from: d */
    public final InetSocketAddress m1556d() {
        return this.f29427c;
    }

    public boolean equals(Object obj) {
        if (obj instanceof C7332g0) {
            C7332g0 c7332g0 = (C7332g0) obj;
            if (C7261l.m1867a(c7332g0.f29425a, this.f29425a) && C7261l.m1867a(c7332g0.f29426b, this.f29426b) && C7261l.m1867a(c7332g0.f29427c, this.f29427c)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((527 + this.f29425a.hashCode()) * 31) + this.f29426b.hashCode()) * 31) + this.f29427c.hashCode();
    }

    public String toString() {
        return "Route{" + this.f29427c + '}';
    }
}
