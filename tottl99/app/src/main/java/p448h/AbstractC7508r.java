package p448h;

import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.List;
import p423f.p427s.C7138h;
import p423f.p437x.p439c.C7229g;
import p423f.p437x.p439c.C7234l;

/* renamed from: h.r */
/* loaded from: classes2.dex */
public interface AbstractC7508r {

    /* renamed from: b */
    public static final C7509a f27309b = new C7509a(null);

    /* renamed from: a */
    public static final AbstractC7508r f27308a = new C7509a.C7510a();

    /* renamed from: h.r$a */
    /* loaded from: classes2.dex */
    public static final class C7509a {

        /* renamed from: h.r$a$a */
        /* loaded from: classes2.dex */
        private static final class C7510a implements AbstractC7508r {
            @Override // p448h.AbstractC7508r
            /* renamed from: a */
            public List<InetAddress> mo25837a(String str) {
                List<InetAddress> m30448p;
                C7234l.m30617e(str, "hostname");
                try {
                    InetAddress[] allByName = InetAddress.getAllByName(str);
                    C7234l.m30616d(allByName, "InetAddress.getAllByName(hostname)");
                    m30448p = C7138h.m30448p(allByName);
                    return m30448p;
                } catch (NullPointerException e) {
                    UnknownHostException unknownHostException = new UnknownHostException("Broken system behaviour for dns lookup of " + str);
                    unknownHostException.initCause(e);
                    throw unknownHostException;
                }
            }
        }

        private C7509a() {
        }

        public /* synthetic */ C7509a(C7229g c7229g) {
            this();
        }
    }

    /* renamed from: a */
    List<InetAddress> mo25837a(String str);
}
