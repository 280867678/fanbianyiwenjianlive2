package e.j0.k.i;

import android.net.http.X509TrustManagerExtensions;
import d.j.b.d;
import e.j0.m.c;
import java.security.cert.Certificate;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.List;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.X509TrustManager;

/* loaded from: classes.dex */
public final class b extends c {

    /* renamed from: a  reason: collision with root package name */
    public final X509TrustManager f3346a;

    /* renamed from: b  reason: collision with root package name */
    public final X509TrustManagerExtensions f3347b;

    public b(X509TrustManager x509TrustManager, X509TrustManagerExtensions x509TrustManagerExtensions) {
        d.d(x509TrustManager, "trustManager");
        d.d(x509TrustManagerExtensions, "x509TrustManagerExtensions");
        this.f3346a = x509TrustManager;
        this.f3347b = x509TrustManagerExtensions;
    }

    @Override // e.j0.m.c
    public List<Certificate> a(List<? extends Certificate> list, String str) {
        d.d(list, "chain");
        d.d(str, "hostname");
        Object[] array = list.toArray(new X509Certificate[0]);
        if (array != null) {
            try {
                List<X509Certificate> checkServerTrusted = this.f3347b.checkServerTrusted((X509Certificate[]) array, "RSA", str);
                d.c(checkServerTrusted, "x509TrustManagerExtensio…ficates, \"RSA\", hostname)");
                return checkServerTrusted;
            } catch (CertificateException e2) {
                SSLPeerUnverifiedException sSLPeerUnverifiedException = new SSLPeerUnverifiedException(e2.getMessage());
                sSLPeerUnverifiedException.initCause(e2);
                throw sSLPeerUnverifiedException;
            }
        } else {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
        }
    }

    public boolean equals(Object obj) {
        return (obj instanceof b) && ((b) obj).f3346a == this.f3346a;
    }

    public int hashCode() {
        return System.identityHashCode(this.f3346a);
    }
}
