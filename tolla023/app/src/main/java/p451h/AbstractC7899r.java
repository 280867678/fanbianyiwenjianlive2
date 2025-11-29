package p451h;

import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.List;
import p426f.p430s.C7507h;
import p426f.p440x.p442c.C7598g;
import p426f.p440x.p442c.C7603l;

/* renamed from: h.r */
/* loaded from: classes2.dex */
public interface AbstractC7899r {

    /* renamed from: b */
    public static final C7900a f31020b = new C7900a(null);

    /* renamed from: a */
    public static final AbstractC7899r f31019a = new C7900a.C7901a();

    /* renamed from: h.r$a */
    /* loaded from: classes2.dex */
    public static final class C7900a {

        /* renamed from: h.r$a$a */
        /* loaded from: classes2.dex */
        private static final class C7901a implements AbstractC7899r {
            @Override // p451h.AbstractC7899r
            /* renamed from: a */
            public List<InetAddress> mo866a(String str) {
                List<InetAddress> m2141q;
                C7603l.m1980e(str, "hostname");
                try {
                    InetAddress[] allByName = InetAddress.getAllByName(str);
                    C7603l.m1981d(allByName, "InetAddress.getAllByName(hostname)");
                    m2141q = C7507h.m2141q(allByName);
                    return m2141q;
                } catch (NullPointerException e) {
                    UnknownHostException unknownHostException = new UnknownHostException("Broken system behaviour for dns lookup of " + str);
                    unknownHostException.initCause(e);
                    throw unknownHostException;
                }
            }
        }

        private C7900a() {
        }

        public /* synthetic */ C7900a(C7598g c7598g) {
            this();
        }
    }

    /* renamed from: a */
    List<InetAddress> mo866a(String str);
}
