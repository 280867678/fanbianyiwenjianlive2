package okhttp3;

import java.net.InetSocketAddress;
import java.net.Proxy;

/* loaded from: classes3.dex */
public final class Route {

    /* renamed from: a */
    public final Address f41680a;

    /* renamed from: b */
    public final Proxy f41681b;

    /* renamed from: c */
    public final InetSocketAddress f41682c;

    public Route(Address address, Proxy proxy, InetSocketAddress inetSocketAddress) {
        if (address == null) {
            throw new NullPointerException("address == null");
        } else if (proxy == null) {
            throw new NullPointerException("proxy == null");
        } else if (inetSocketAddress != null) {
            this.f41680a = address;
            this.f41681b = proxy;
            this.f41682c = inetSocketAddress;
        } else {
            throw new NullPointerException("inetSocketAddress == null");
        }
    }

    /* renamed from: a */
    public Address m3095a() {
        return this.f41680a;
    }

    /* renamed from: b */
    public Proxy m3094b() {
        return this.f41681b;
    }

    /* renamed from: c */
    public boolean m3093c() {
        return this.f41680a.f41268i != null && this.f41681b.type() == Proxy.Type.HTTP;
    }

    /* renamed from: d */
    public InetSocketAddress m3092d() {
        return this.f41682c;
    }

    public boolean equals(Object obj) {
        if (obj instanceof Route) {
            Route route = (Route) obj;
            if (route.f41680a.equals(this.f41680a) && route.f41681b.equals(this.f41681b) && route.f41682c.equals(this.f41682c)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((527 + this.f41680a.hashCode()) * 31) + this.f41681b.hashCode()) * 31) + this.f41682c.hashCode();
    }

    public String toString() {
        return "Route{" + this.f41682c + "}";
    }
}
