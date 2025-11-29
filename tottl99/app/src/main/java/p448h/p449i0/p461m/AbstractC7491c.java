package p448h.p449i0.p461m;

import java.security.cert.Certificate;
import java.util.List;
import javax.net.ssl.X509TrustManager;
import p423f.p437x.p439c.C7229g;
import p423f.p437x.p439c.C7234l;
import p448h.p449i0.p458k.C7462h;

/* renamed from: h.i0.m.c */
/* loaded from: classes2.dex */
public abstract class AbstractC7491c {

    /* renamed from: a */
    public static final C7492a f27266a = new C7492a(null);

    /* renamed from: h.i0.m.c$a */
    /* loaded from: classes2.dex */
    public static final class C7492a {
        private C7492a() {
        }

        public /* synthetic */ C7492a(C7229g c7229g) {
            this();
        }

        /* renamed from: a */
        public final AbstractC7491c mo25799a(X509TrustManager x509TrustManager) {
            C7234l.m30617e(x509TrustManager, "trustManager");
            return C7462h.f27232c.mo25766g().mo25728c(x509TrustManager);
        }
    }

    /* renamed from: a */
    public abstract List<Certificate> mo25774a(List<? extends Certificate> list, String str);
}
