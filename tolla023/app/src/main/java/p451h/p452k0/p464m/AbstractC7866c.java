package p451h.p452k0.p464m;

import java.security.cert.Certificate;
import java.util.List;
import javax.net.ssl.X509TrustManager;
import p426f.p440x.p442c.C7598g;
import p426f.p440x.p442c.C7603l;
import p451h.p452k0.p461k.C7837h;

/* renamed from: h.k0.m.c */
/* loaded from: classes2.dex */
public abstract class AbstractC7866c {

    /* renamed from: a */
    public static final C7867a f30878a = new C7867a(null);

    /* renamed from: h.k0.m.c$a */
    /* loaded from: classes2.dex */
    public static final class C7867a {
        private C7867a() {
        }

        public /* synthetic */ C7867a(C7598g c7598g) {
            this();
        }

        /* renamed from: a */
        public final AbstractC7866c m971a(X509TrustManager x509TrustManager) {
            C7603l.m1980e(x509TrustManager, "trustManager");
            return C7837h.f30844c.m1008g().mo1028c(x509TrustManager);
        }
    }

    /* renamed from: a */
    public abstract List<Certificate> mo972a(List<? extends Certificate> list, String str);
}
