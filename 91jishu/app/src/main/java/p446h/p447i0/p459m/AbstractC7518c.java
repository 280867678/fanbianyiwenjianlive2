package p446h.p447i0.p459m;

import java.security.cert.Certificate;
import java.util.List;
import javax.net.ssl.X509TrustManager;
import p421f.p435x.p437c.C7256g;
import p421f.p435x.p437c.C7261l;
import p446h.p447i0.p456k.C7489h;

/* renamed from: h.i0.m.c */
/* loaded from: classes2.dex */
public abstract class AbstractC7518c {

    /* renamed from: a */
    public static final C7519a f30115a = new C7519a(null);

    /* renamed from: h.i0.m.c$a */
    /* loaded from: classes2.dex */
    public static final class C7519a {
        private C7519a() {
        }

        public /* synthetic */ C7519a(C7256g c7256g) {
            this();
        }

        /* renamed from: a */
        public final AbstractC7518c m871a(X509TrustManager x509TrustManager) {
            C7261l.m1863e(x509TrustManager, "trustManager");
            return C7489h.f30081c.m908g().mo928c(x509TrustManager);
        }
    }

    /* renamed from: a */
    public abstract List<Certificate> mo872a(List<? extends Certificate> list, String str);
}
