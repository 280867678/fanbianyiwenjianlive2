package p054c;

import java.net.InetSocketAddress;
import java.net.Proxy;
import javax.annotation.Nullable;

/* renamed from: c.ae */
/* loaded from: classes.dex */
public final class Route {

    /* renamed from: a */
    final Address f4852a;

    /* renamed from: b */
    final Proxy f4853b;

    /* renamed from: c */
    final InetSocketAddress f4854c;

    public Route(Address aVar, Proxy proxy, InetSocketAddress inetSocketAddress) {
        if (aVar == null) {
            throw new NullPointerException("address == null");
        } else if (proxy == null) {
            throw new NullPointerException("proxy == null");
        } else if (inetSocketAddress != null) {
            this.f4852a = aVar;
            this.f4853b = proxy;
            this.f4854c = inetSocketAddress;
        } else {
            throw new NullPointerException("inetSocketAddress == null");
        }
    }

    /* renamed from: a */
    public Address m21137a() {
        return this.f4852a;
    }

    /* renamed from: b */
    public Proxy m21136b() {
        return this.f4853b;
    }

    /* renamed from: c */
    public InetSocketAddress m21135c() {
        return this.f4854c;
    }

    /* renamed from: d */
    public boolean m21134d() {
        return this.f4852a.f4422i != null && this.f4853b.type() == Proxy.Type.HTTP;
    }

    public boolean equals(@Nullable Object obj) {
        if (obj instanceof Route) {
            Route aeVar = (Route) obj;
            if (aeVar.f4852a.equals(this.f4852a) && aeVar.f4853b.equals(this.f4853b) && aeVar.f4854c.equals(this.f4854c)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((527 + this.f4852a.hashCode()) * 31) + this.f4853b.hashCode()) * 31) + this.f4854c.hashCode();
    }

    public String toString() {
        return "Route{" + this.f4854c + "}";
    }
}
