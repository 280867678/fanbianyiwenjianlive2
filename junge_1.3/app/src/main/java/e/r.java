package e;

import b.b.a.a.a;
import d.g.c;
import d.g.h;
import d.j.b.d;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class r implements s {
    @Override // e.s
    public List<InetAddress> a(String str) {
        d.d(str, "hostname");
        try {
            InetAddress[] allByName = InetAddress.getAllByName(str);
            d.c(allByName, "InetAddress.getAllByName(hostname)");
            d.d(allByName, "$this$toList");
            int length = allByName.length;
            if (length == 0) {
                return h.f2897b;
            }
            if (length == 1) {
                return a.G(allByName[0]);
            }
            d.d(allByName, "$this$toMutableList");
            d.d(allByName, "$this$asCollection");
            return new ArrayList(new c(allByName, false));
        } catch (NullPointerException e2) {
            UnknownHostException unknownHostException = new UnknownHostException(b.a.a.a.a.e("Broken system behaviour for dns lookup of ", str));
            unknownHostException.initCause(e2);
            throw unknownHostException;
        }
    }
}
