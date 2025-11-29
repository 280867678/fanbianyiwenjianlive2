package p446h;

import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.List;
import p421f.p425s.C7165h;
import p421f.p435x.p437c.C7256g;
import p421f.p435x.p437c.C7261l;

/* renamed from: h.r */
/* loaded from: classes2.dex */
public interface AbstractC7535r {

    /* renamed from: b */
    public static final C7536a f30158b = new C7536a(null);

    /* renamed from: a */
    public static final AbstractC7535r f30157a = new C7536a.C7537a();

    /* renamed from: h.r$a */
    /* loaded from: classes2.dex */
    public static final class C7536a {

        /* renamed from: h.r$a$a */
        /* loaded from: classes2.dex */
        private static final class C7537a implements AbstractC7535r {
            @Override // p446h.AbstractC7535r
            /* renamed from: a */
            public List<InetAddress> mo818a(String str) {
                List<InetAddress> m2018p;
                C7261l.m1863e(str, "hostname");
                try {
                    InetAddress[] allByName = InetAddress.getAllByName(str);
                    C7261l.m1864d(allByName, "InetAddress.getAllByName(hostname)");
                    m2018p = C7165h.m2018p(allByName);
                    return m2018p;
                } catch (NullPointerException e) {
                    UnknownHostException unknownHostException = new UnknownHostException("Broken system behaviour for dns lookup of " + str);
                    unknownHostException.initCause(e);
                    throw unknownHostException;
                }
            }
        }

        private C7536a() {
        }

        public /* synthetic */ C7536a(C7256g c7256g) {
            this();
        }
    }

    /* renamed from: a */
    List<InetAddress> mo818a(String str);
}
