package p448h.p449i0.p458k.p459i;

import android.net.http.X509TrustManagerExtensions;
import java.security.cert.Certificate;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.List;
import java.util.Objects;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.X509TrustManager;
import p423f.p437x.p439c.C7229g;
import p423f.p437x.p439c.C7234l;
import p448h.p449i0.p461m.AbstractC7491c;

/* renamed from: h.i0.k.i.b */
/* loaded from: classes2.dex */
public final class C7466b extends AbstractC7491c {

    /* renamed from: b */
    public static final C7467a f27234b = new C7467a(null);

    /* renamed from: c */
    private final X509TrustManager f27235c;

    /* renamed from: d */
    private final X509TrustManagerExtensions f27236d;

    /* renamed from: h.i0.k.i.b$a */
    /* loaded from: classes2.dex */
    public static final class C7467a {
        private C7467a() {
        }

        public /* synthetic */ C7467a(C7229g c7229g) {
            this();
        }

        /* renamed from: a */
        public final C7466b mo25777a(X509TrustManager x509TrustManager) {
            X509TrustManagerExtensions x509TrustManagerExtensions;
            C7234l.m30617e(x509TrustManager, "trustManager");
            try {
                x509TrustManagerExtensions = new X509TrustManagerExtensions(x509TrustManager);
            } catch (IllegalArgumentException unused) {
                x509TrustManagerExtensions = null;
            }
            if (x509TrustManagerExtensions != null) {
                return new C7466b(x509TrustManager, x509TrustManagerExtensions);
            }
            return null;
        }
    }

    public C7466b(X509TrustManager x509TrustManager, X509TrustManagerExtensions x509TrustManagerExtensions) {
        C7234l.m30617e(x509TrustManager, "trustManager");
        C7234l.m30617e(x509TrustManagerExtensions, "x509TrustManagerExtensions");
        this.f27235c = x509TrustManager;
        this.f27236d = x509TrustManagerExtensions;
    }

    @Override // p448h.p449i0.p461m.AbstractC7491c
    /* renamed from: a */
    public List<Certificate> mo25774a(List<? extends Certificate> list, String str) {
        C7234l.m30617e(list, "chain");
        C7234l.m30617e(str, "hostname");
        Object[] array = list.toArray(new X509Certificate[0]);
        Objects.requireNonNull(array, "null cannot be cast to non-null type kotlin.Array<T>");
        try {
            List<X509Certificate> checkServerTrusted = this.f27236d.checkServerTrusted((X509Certificate[]) array, "RSA", str);
            C7234l.m30616d(checkServerTrusted, "x509TrustManagerExtensio…ficates, \"RSA\", hostname)");
            return checkServerTrusted;
        } catch (CertificateException e) {
            SSLPeerUnverifiedException sSLPeerUnverifiedException = new SSLPeerUnverifiedException(e.getMessage());
            sSLPeerUnverifiedException.initCause(e);
            throw sSLPeerUnverifiedException;
        }
    }

    public boolean equals(Object obj) {
        return (obj instanceof C7466b) && ((C7466b) obj).f27235c == this.f27235c;
    }

    public int hashCode() {
        return System.identityHashCode(this.f27235c);
    }
}
