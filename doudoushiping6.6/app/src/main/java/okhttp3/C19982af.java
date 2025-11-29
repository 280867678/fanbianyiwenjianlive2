package okhttp3;

import com.alipay.sdk.util.C2794j;
import java.net.InetSocketAddress;
import java.net.Proxy;
import javax.annotation.Nullable;

/* renamed from: okhttp3.af */
/* loaded from: classes3.dex */
public final class C19982af {

    /* renamed from: a */
    final C19967a f61392a;

    /* renamed from: b */
    final Proxy f61393b;

    /* renamed from: c */
    final InetSocketAddress f61394c;

    public C19982af(C19967a aVar, Proxy proxy, InetSocketAddress inetSocketAddress) {
        if (aVar == null) {
            throw new NullPointerException("address == null");
        } else if (proxy == null) {
            throw new NullPointerException("proxy == null");
        } else if (inetSocketAddress != null) {
            this.f61392a = aVar;
            this.f61393b = proxy;
            this.f61394c = inetSocketAddress;
        } else {
            throw new NullPointerException("inetSocketAddress == null");
        }
    }

    /* renamed from: a */
    public C19967a m8494a() {
        return this.f61392a;
    }

    /* renamed from: b */
    public Proxy m8493b() {
        return this.f61393b;
    }

    /* renamed from: c */
    public InetSocketAddress m8492c() {
        return this.f61394c;
    }

    /* renamed from: d */
    public boolean m8491d() {
        return this.f61392a.f61326i != null && this.f61393b.type() == Proxy.Type.HTTP;
    }

    public boolean equals(@Nullable Object obj) {
        if (obj instanceof C19982af) {
            C19982af afVar = (C19982af) obj;
            if (afVar.f61392a.equals(this.f61392a) && afVar.f61393b.equals(this.f61393b) && afVar.f61394c.equals(this.f61394c)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((527 + this.f61392a.hashCode()) * 31) + this.f61393b.hashCode()) * 31) + this.f61394c.hashCode();
    }

    public String toString() {
        return "Route{" + this.f61394c + C2794j.f5766d;
    }
}
