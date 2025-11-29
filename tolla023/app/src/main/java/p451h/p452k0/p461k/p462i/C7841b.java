package p451h.p452k0.p461k.p462i;

import android.net.http.X509TrustManagerExtensions;
import java.security.cert.Certificate;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.List;
import java.util.Objects;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.X509TrustManager;
import p426f.p440x.p442c.C7598g;
import p426f.p440x.p442c.C7603l;
import p451h.p452k0.p464m.AbstractC7866c;

/* renamed from: h.k0.k.i.b */
/* loaded from: classes2.dex */
public final class C7841b extends AbstractC7866c {

    /* renamed from: b */
    public static final C7842a f30846b = new C7842a(null);

    /* renamed from: c */
    private final X509TrustManager f30847c;

    /* renamed from: d */
    private final X509TrustManagerExtensions f30848d;

    /* renamed from: h.k0.k.i.b$a */
    /* loaded from: classes2.dex */
    public static final class C7842a {
        private C7842a() {
        }

        public /* synthetic */ C7842a(C7598g c7598g) {
            this();
        }

        /* renamed from: a */
        public final C7841b m1001a(X509TrustManager x509TrustManager) {
            X509TrustManagerExtensions x509TrustManagerExtensions;
            C7603l.m1980e(x509TrustManager, "trustManager");
            try {
                x509TrustManagerExtensions = new X509TrustManagerExtensions(x509TrustManager);
            } catch (IllegalArgumentException unused) {
                x509TrustManagerExtensions = null;
            }
            if (x509TrustManagerExtensions != null) {
                return new C7841b(x509TrustManager, x509TrustManagerExtensions);
            }
            return null;
        }
    }

    public C7841b(X509TrustManager x509TrustManager, X509TrustManagerExtensions x509TrustManagerExtensions) {
        C7603l.m1980e(x509TrustManager, "trustManager");
        C7603l.m1980e(x509TrustManagerExtensions, "x509TrustManagerExtensions");
        this.f30847c = x509TrustManager;
        this.f30848d = x509TrustManagerExtensions;
    }

    @Override // p451h.p452k0.p464m.AbstractC7866c
    /* renamed from: a */
    public List<Certificate> mo972a(List<? extends Certificate> list, String str) {
        C7603l.m1980e(list, "chain");
        C7603l.m1980e(str, "hostname");
        Object[] array = list.toArray(new X509Certificate[0]);
        Objects.requireNonNull(array, "null cannot be cast to non-null type kotlin.Array<T>");
        try {
            List<X509Certificate> checkServerTrusted = this.f30848d.checkServerTrusted((X509Certificate[]) array, "RSA", str);
            C7603l.m1981d(checkServerTrusted, "x509TrustManagerExtensio…ficates, \"RSA\", hostname)");
            return checkServerTrusted;
        } catch (CertificateException e) {
            SSLPeerUnverifiedException sSLPeerUnverifiedException = new SSLPeerUnverifiedException(e.getMessage());
            sSLPeerUnverifiedException.initCause(e);
            throw sSLPeerUnverifiedException;
        }
    }

    public boolean equals(Object obj) {
        return (obj instanceof C7841b) && ((C7841b) obj).f30847c == this.f30847c;
    }

    public int hashCode() {
        return System.identityHashCode(this.f30847c);
    }
}
