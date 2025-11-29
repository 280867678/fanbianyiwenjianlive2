package p446h.p447i0.p456k.p457i;

import android.net.http.X509TrustManagerExtensions;
import java.security.cert.Certificate;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.List;
import java.util.Objects;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.X509TrustManager;
import p421f.p435x.p437c.C7256g;
import p421f.p435x.p437c.C7261l;
import p446h.p447i0.p459m.AbstractC7518c;

/* renamed from: h.i0.k.i.b */
/* loaded from: classes2.dex */
public final class C7493b extends AbstractC7518c {

    /* renamed from: b */
    public static final C7494a f30083b = new C7494a(null);

    /* renamed from: c */
    private final X509TrustManager f30084c;

    /* renamed from: d */
    private final X509TrustManagerExtensions f30085d;

    /* renamed from: h.i0.k.i.b$a */
    /* loaded from: classes2.dex */
    public static final class C7494a {
        private C7494a() {
        }

        public /* synthetic */ C7494a(C7256g c7256g) {
            this();
        }

        /* renamed from: a */
        public final C7493b m901a(X509TrustManager x509TrustManager) {
            X509TrustManagerExtensions x509TrustManagerExtensions;
            C7261l.m1863e(x509TrustManager, "trustManager");
            try {
                x509TrustManagerExtensions = new X509TrustManagerExtensions(x509TrustManager);
            } catch (IllegalArgumentException unused) {
                x509TrustManagerExtensions = null;
            }
            if (x509TrustManagerExtensions != null) {
                return new C7493b(x509TrustManager, x509TrustManagerExtensions);
            }
            return null;
        }
    }

    public C7493b(X509TrustManager x509TrustManager, X509TrustManagerExtensions x509TrustManagerExtensions) {
        C7261l.m1863e(x509TrustManager, "trustManager");
        C7261l.m1863e(x509TrustManagerExtensions, "x509TrustManagerExtensions");
        this.f30084c = x509TrustManager;
        this.f30085d = x509TrustManagerExtensions;
    }

    @Override // p446h.p447i0.p459m.AbstractC7518c
    /* renamed from: a */
    public List<Certificate> mo872a(List<? extends Certificate> list, String str) {
        C7261l.m1863e(list, "chain");
        C7261l.m1863e(str, "hostname");
        Object[] array = list.toArray(new X509Certificate[0]);
        Objects.requireNonNull(array, "null cannot be cast to non-null type kotlin.Array<T>");
        try {
            List<X509Certificate> checkServerTrusted = this.f30085d.checkServerTrusted((X509Certificate[]) array, "RSA", str);
            C7261l.m1864d(checkServerTrusted, "x509TrustManagerExtensio…ficates, \"RSA\", hostname)");
            return checkServerTrusted;
        } catch (CertificateException e) {
            SSLPeerUnverifiedException sSLPeerUnverifiedException = new SSLPeerUnverifiedException(e.getMessage());
            sSLPeerUnverifiedException.initCause(e);
            throw sSLPeerUnverifiedException;
        }
    }

    public boolean equals(Object obj) {
        return (obj instanceof C7493b) && ((C7493b) obj).f30084c == this.f30084c;
    }

    public int hashCode() {
        return System.identityHashCode(this.f30084c);
    }
}
