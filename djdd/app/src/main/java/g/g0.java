package g;

import java.net.InetSocketAddress;
import java.net.Proxy;
import javax.annotation.Nullable;

/* compiled from: Route.java */
/* loaded from: classes.dex */
public final class g0 {

    /* renamed from: a  reason: collision with root package name */
    final a f11858a;

    /* renamed from: b  reason: collision with root package name */
    final Proxy f11859b;

    /* renamed from: c  reason: collision with root package name */
    final InetSocketAddress f11860c;

    public g0(a aVar, Proxy proxy, InetSocketAddress inetSocketAddress) {
        if (aVar == null) {
            throw new NullPointerException("address == null");
        } else if (proxy == null) {
            throw new NullPointerException("proxy == null");
        } else if (inetSocketAddress != null) {
            this.f11858a = aVar;
            this.f11859b = proxy;
            this.f11860c = inetSocketAddress;
        } else {
            throw new NullPointerException("inetSocketAddress == null");
        }
    }

    public a a() {
        return this.f11858a;
    }

    public Proxy b() {
        return this.f11859b;
    }

    public boolean c() {
        return this.f11858a.f11725i != null && this.f11859b.type() == Proxy.Type.HTTP;
    }

    public InetSocketAddress d() {
        return this.f11860c;
    }

    public boolean equals(@Nullable Object obj) {
        if (obj instanceof g0) {
            g0 g0Var = (g0) obj;
            if (g0Var.f11858a.equals(this.f11858a) && g0Var.f11859b.equals(this.f11859b) && g0Var.f11860c.equals(this.f11860c)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((527 + this.f11858a.hashCode()) * 31) + this.f11859b.hashCode()) * 31) + this.f11860c.hashCode();
    }

    public String toString() {
        return "Route{" + this.f11860c + "}";
    }
}
