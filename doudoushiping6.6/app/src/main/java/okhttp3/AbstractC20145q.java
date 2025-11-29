package okhttp3;

import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.Arrays;
import java.util.List;

/* renamed from: okhttp3.q */
/* loaded from: classes3.dex */
public interface AbstractC20145q {

    /* renamed from: a */
    public static final AbstractC20145q f62248a = new AbstractC20145q() { // from class: okhttp3.q.1
        @Override // okhttp3.AbstractC20145q
        /* renamed from: a */
        public List<InetAddress> mo7790a(String str) throws UnknownHostException {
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
    List<InetAddress> mo7790a(String str) throws UnknownHostException;
}
