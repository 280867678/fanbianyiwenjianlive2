package okhttp3.internal.p325f;

import java.security.NoSuchAlgorithmException;
import java.security.Provider;
import java.util.List;
import javax.annotation.Nullable;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;
import okhttp3.Protocol;
import org.conscrypt.Conscrypt;

/* renamed from: okhttp3.internal.f.b */
/* loaded from: classes2.dex */
public class ConscryptPlatform extends Platform {
    private ConscryptPlatform() {
    }

    /* renamed from: f */
    private Provider m1473f() {
        return Conscrypt.newProviderBuilder().provideTrustManager().build();
    }

    @Override // okhttp3.internal.p325f.Platform
    @Nullable
    /* renamed from: a */
    public X509TrustManager mo1454a(SSLSocketFactory sSLSocketFactory) {
        if (!Conscrypt.isConscrypt(sSLSocketFactory)) {
            return super.mo1454a(sSLSocketFactory);
        }
        try {
            Object a = m1461a(sSLSocketFactory, Object.class, "sslParameters");
            if (a != null) {
                return (X509TrustManager) m1461a(a, X509TrustManager.class, "x509TrustManager");
            }
            return null;
        } catch (Exception e) {
            throw new UnsupportedOperationException("clientBuilder.sslSocketFactory(SSLSocketFactory) not supported on Conscrypt", e);
        }
    }

    @Override // okhttp3.internal.p325f.Platform
    /* renamed from: a */
    public void mo1455a(SSLSocket sSLSocket, String str, List<Protocol> list) {
        if (Conscrypt.isConscrypt(sSLSocket)) {
            if (str != null) {
                Conscrypt.setUseSessionTickets(sSLSocket, true);
                Conscrypt.setHostname(sSLSocket, str);
            }
            Conscrypt.setApplicationProtocols(sSLSocket, (String[]) Platform.m1457a(list).toArray(new String[0]));
            return;
        }
        super.mo1455a(sSLSocket, str, list);
    }

    @Override // okhttp3.internal.p325f.Platform
    @Nullable
    /* renamed from: a */
    public String mo1456a(SSLSocket sSLSocket) {
        if (Conscrypt.isConscrypt(sSLSocket)) {
            return Conscrypt.getApplicationProtocol(sSLSocket);
        }
        return super.mo1456a(sSLSocket);
    }

    @Override // okhttp3.internal.p325f.Platform
    /* renamed from: b */
    public SSLContext mo1452b() {
        try {
            return SSLContext.getInstance("TLSv1.3", m1473f());
        } catch (NoSuchAlgorithmException e) {
            try {
                return SSLContext.getInstance("TLS", m1473f());
            } catch (NoSuchAlgorithmException unused) {
                throw new IllegalStateException("No TLS provider", e);
            }
        }
    }

    /* renamed from: a */
    public static ConscryptPlatform m1474a() {
        try {
            Class.forName("org.conscrypt.Conscrypt");
            if (!Conscrypt.isAvailable()) {
                return null;
            }
            return new ConscryptPlatform();
        } catch (ClassNotFoundException unused) {
            return null;
        }
    }

    @Override // okhttp3.internal.p325f.Platform
    /* renamed from: b */
    public void mo1448b(SSLSocketFactory sSLSocketFactory) {
        if (Conscrypt.isConscrypt(sSLSocketFactory)) {
            Conscrypt.setUseEngineSocket(sSLSocketFactory, true);
        }
    }
}
