package okhttp3;

import com.alipay.sdk.util.g;
import java.net.InetSocketAddress;
import java.net.Proxy;
import javax.annotation.Nullable;

/* compiled from: Route.java */
/* loaded from: classes2.dex */
public final class f0 {

    /* renamed from: a  reason: collision with root package name */
    final a f10330a;

    /* renamed from: b  reason: collision with root package name */
    final Proxy f10331b;

    /* renamed from: c  reason: collision with root package name */
    final InetSocketAddress f10332c;

    public f0(a aVar, Proxy proxy, InetSocketAddress inetSocketAddress) {
        if (aVar == null) {
            throw new NullPointerException("address == null");
        } else if (proxy == null) {
            throw new NullPointerException("proxy == null");
        } else if (inetSocketAddress != null) {
            this.f10330a = aVar;
            this.f10331b = proxy;
            this.f10332c = inetSocketAddress;
        } else {
            throw new NullPointerException("inetSocketAddress == null");
        }
    }

    public a a() {
        return this.f10330a;
    }

    public Proxy b() {
        return this.f10331b;
    }

    public boolean c() {
        return this.f10330a.i != null && this.f10331b.type() == Proxy.Type.HTTP;
    }

    public InetSocketAddress d() {
        return this.f10332c;
    }

    public boolean equals(@Nullable Object obj) {
        if (obj instanceof f0) {
            f0 f0Var = (f0) obj;
            if (f0Var.f10330a.equals(this.f10330a) && f0Var.f10331b.equals(this.f10331b) && f0Var.f10332c.equals(this.f10332c)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((527 + this.f10330a.hashCode()) * 31) + this.f10331b.hashCode()) * 31) + this.f10332c.hashCode();
    }

    public String toString() {
        return "Route{" + this.f10332c + g.f3195d;
    }
}
