package okhttp3;

import com.alipay.sdk.util.C1493g;
import java.net.InetSocketAddress;
import java.net.Proxy;
import javax.annotation.Nullable;

/* renamed from: okhttp3.af */
/* loaded from: classes2.dex */
public final class Route {

    /* renamed from: a */
    final Address f32925a;

    /* renamed from: b */
    final Proxy f32926b;

    /* renamed from: c */
    final InetSocketAddress f32927c;

    public Route(Address aVar, Proxy proxy, InetSocketAddress inetSocketAddress) {
        if (aVar == null) {
            throw new NullPointerException("address == null");
        } else if (proxy == null) {
            throw new NullPointerException("proxy == null");
        } else if (inetSocketAddress != null) {
            this.f32925a = aVar;
            this.f32926b = proxy;
            this.f32927c = inetSocketAddress;
        } else {
            throw new NullPointerException("inetSocketAddress == null");
        }
    }

    /* renamed from: a */
    public Address m1809a() {
        return this.f32925a;
    }

    /* renamed from: b */
    public Proxy m1808b() {
        return this.f32926b;
    }

    /* renamed from: c */
    public InetSocketAddress m1807c() {
        return this.f32927c;
    }

    /* renamed from: d */
    public boolean m1806d() {
        return this.f32925a.f32859i != null && this.f32926b.type() == Proxy.Type.HTTP;
    }

    public boolean equals(@Nullable Object obj) {
        if (obj instanceof Route) {
            Route afVar = (Route) obj;
            if (afVar.f32925a.equals(this.f32925a) && afVar.f32926b.equals(this.f32926b) && afVar.f32927c.equals(this.f32927c)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((527 + this.f32925a.hashCode()) * 31) + this.f32926b.hashCode()) * 31) + this.f32927c.hashCode();
    }

    public String toString() {
        return "Route{" + this.f32927c + C1493g.f10008d;
    }
}
