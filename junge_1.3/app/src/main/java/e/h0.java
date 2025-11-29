package e;

import b.a.a.a.a;
import d.j.b.d;
import java.net.InetSocketAddress;
import java.net.Proxy;

/* loaded from: classes.dex */
public final class h0 {

    /* renamed from: a  reason: collision with root package name */
    public final a f3017a;

    /* renamed from: b  reason: collision with root package name */
    public final Proxy f3018b;

    /* renamed from: c  reason: collision with root package name */
    public final InetSocketAddress f3019c;

    public h0(a aVar, Proxy proxy, InetSocketAddress inetSocketAddress) {
        d.d(aVar, "address");
        d.d(proxy, "proxy");
        d.d(inetSocketAddress, "socketAddress");
        this.f3017a = aVar;
        this.f3018b = proxy;
        this.f3019c = inetSocketAddress;
    }

    public final boolean a() {
        return this.f3017a.f2953f != null && this.f3018b.type() == Proxy.Type.HTTP;
    }

    public boolean equals(Object obj) {
        if (obj instanceof h0) {
            h0 h0Var = (h0) obj;
            if (d.a(h0Var.f3017a, this.f3017a) && d.a(h0Var.f3018b, this.f3018b) && d.a(h0Var.f3019c, this.f3019c)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int hashCode = this.f3018b.hashCode();
        return this.f3019c.hashCode() + ((hashCode + ((this.f3017a.hashCode() + 527) * 31)) * 31);
    }

    public String toString() {
        StringBuilder i = a.i("Route{");
        i.append(this.f3019c);
        i.append('}');
        return i.toString();
    }
}
