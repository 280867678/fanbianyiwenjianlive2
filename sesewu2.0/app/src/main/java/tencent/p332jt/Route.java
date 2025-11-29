package tencent.p332jt;

import java.net.InetSocketAddress;
import java.net.Proxy;
import java.util.Objects;
import javax.annotation.Nullable;
import tencent.p583s1.outline;

/* renamed from: tencent.jt.l0 */
/* loaded from: classes.dex */
public final class Route {

    /* renamed from: a */
    public final Address f12227a;

    /* renamed from: b */
    public final Proxy f12228b;

    /* renamed from: c */
    public final InetSocketAddress f12229c;

    public Route(Address eVar, Proxy proxy, InetSocketAddress inetSocketAddress) {
        Objects.requireNonNull(eVar, "address == null");
        Objects.requireNonNull(inetSocketAddress, "inetSocketAddress == null");
        this.f12227a = eVar;
        this.f12228b = proxy;
        this.f12229c = inetSocketAddress;
    }

    /* renamed from: a */
    public boolean m7629a() {
        return this.f12227a.f12117i != null && this.f12228b.type() == Proxy.Type.HTTP;
    }

    public boolean equals(@Nullable Object obj) {
        if (obj instanceof Route) {
            Route l0Var = (Route) obj;
            if (l0Var.f12227a.equals(this.f12227a) && l0Var.f12228b.equals(this.f12228b) && l0Var.f12229c.equals(this.f12229c)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int hashCode = this.f12228b.hashCode();
        return this.f12229c.hashCode() + ((hashCode + ((this.f12227a.hashCode() + 527) * 31)) * 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("Route{");
        T.append(this.f12229c);
        T.append("}");
        return T.toString();
    }
}
