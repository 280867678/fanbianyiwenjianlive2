package b.b.a;

import java.net.Inet4Address;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.util.Comparator;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: b.b.a.j  reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public class C0127j implements Comparator<InetAddress> {
    /* renamed from: a */
    public int compare(InetAddress inetAddress, InetAddress inetAddress2) {
        boolean z = inetAddress instanceof Inet4Address;
        if (z && (inetAddress2 instanceof Inet4Address)) {
            return 0;
        }
        if (!(inetAddress instanceof Inet6Address) || !(inetAddress2 instanceof Inet6Address)) {
            return (!z || !(inetAddress2 instanceof Inet6Address)) ? 1 : -1;
        }
        return 0;
    }
}
