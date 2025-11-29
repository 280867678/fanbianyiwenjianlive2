package okhttp3;

import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.Arrays;
import java.util.List;

/* renamed from: okhttp3.q */
/* loaded from: classes2.dex */
public interface Dns {

    /* renamed from: a */
    public static final Dns f37294a = new Dns() { // from class: okhttp3.q.1
        @Override // okhttp3.Dns
        /* renamed from: a */
        public List<InetAddress> mo1105a(String str) throws UnknownHostException {
            if (str != null) {
                try {
                    return Arrays.asList(InetAddress.getAllByName(str));
                } catch (NullPointerException e) {
                    UnknownHostException unknownHostException = new UnknownHostException("Broken system behaviour for dns lookup of " + str);
                    unknownHostException.initCause(e);
                    throw unknownHostException;
                }
            } else {
                throw new UnknownHostException("hostname == null");
            }
        }
    };

    /* renamed from: a */
    List<InetAddress> mo1105a(String str) throws UnknownHostException;
}
