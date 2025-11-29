package p054c;

import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.Arrays;
import java.util.List;

/* renamed from: c.o */
/* loaded from: classes.dex */
public interface Dns {

    /* renamed from: a */
    public static final Dns f5053a = new Dns() { // from class: c.o.1
        @Override // p054c.Dns
        /* renamed from: a */
        public List<InetAddress> mo21057a(String str) throws UnknownHostException {
            if (str != null) {
                return Arrays.asList(InetAddress.getAllByName(str));
            }
            throw new UnknownHostException("hostname == null");
        }
    };

    /* renamed from: a */
    List<InetAddress> mo21057a(String str) throws UnknownHostException;
}
