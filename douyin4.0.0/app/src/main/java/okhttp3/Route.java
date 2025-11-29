package okhttp3;

import com.alipay.sdk.util.C1705g;
import java.net.InetSocketAddress;
import java.net.Proxy;
import javax.annotation.Nullable;

/* renamed from: okhttp3.af */
/* loaded from: classes2.dex */
public final class Route {

    /* renamed from: a */
    final Address f36443a;

    /* renamed from: b */
    final Proxy f36444b;

    /* renamed from: c */
    final InetSocketAddress f36445c;

    public Route(Address aVar, Proxy proxy, InetSocketAddress inetSocketAddress) {
        if (aVar == null) {
            throw new NullPointerException("address == null");
        } else if (proxy == null) {
            throw new NullPointerException("proxy == null");
        } else if (inetSocketAddress != null) {
            this.f36443a = aVar;
            this.f36444b = proxy;
            this.f36445c = inetSocketAddress;
        } else {
            throw new NullPointerException("inetSocketAddress == null");
        }
    }

    /* renamed from: a */
    public Address m1809a() {
        return this.f36443a;
    }

    /* renamed from: b */
    public Proxy m1808b() {
        return this.f36444b;
    }

    /* renamed from: c */
    public InetSocketAddress m1807c() {
        return this.f36445c;
    }

    /* renamed from: d */
    public boolean m1806d() {
        return this.f36443a.f36377i != null && this.f36444b.type() == Proxy.Type.HTTP;
    }

    public boolean equals(@Nullable Object obj) {
        if (obj instanceof Route) {
            Route afVar = (Route) obj;
            if (afVar.f36443a.equals(this.f36443a) && afVar.f36444b.equals(this.f36444b) && afVar.f36445c.equals(this.f36445c)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((527 + this.f36443a.hashCode()) * 31) + this.f36444b.hashCode()) * 31) + this.f36445c.hashCode();
    }

    public String toString() {
        return "Route{" + this.f36445c + C1705g.f11538d;
    }
}
