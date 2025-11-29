package okhttp3.internal.platform;

import java.io.IOException;
import java.security.NoSuchAlgorithmException;
import java.security.Provider;
import java.util.List;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;
import okhttp3.Protocol;
import org.conscrypt.Conscrypt;

/* loaded from: classes3.dex */
public class ConscryptPlatform extends Platform {
    /* renamed from: i */
    public static ConscryptPlatform m2637i() {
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

    @Override // okhttp3.internal.platform.Platform
    /* renamed from: a */
    public void mo2625a(SSLSocket sSLSocket, String str, List<Protocol> list) throws IOException {
        if (Conscrypt.isConscrypt(sSLSocket)) {
            if (str != null) {
                Conscrypt.setUseSessionTickets(sSLSocket, true);
                Conscrypt.setHostname(sSLSocket, str);
            }
            Conscrypt.setApplicationProtocols(sSLSocket, (String[]) Platform.m2627a(list).toArray(new String[0]));
            return;
        }
        super.mo2625a(sSLSocket, str, list);
    }

    @Override // okhttp3.internal.platform.Platform
    /* renamed from: b */
    public String mo2619b(SSLSocket sSLSocket) {
        if (Conscrypt.isConscrypt(sSLSocket)) {
            return Conscrypt.getApplicationProtocol(sSLSocket);
        }
        return super.mo2619b(sSLSocket);
    }

    @Override // okhttp3.internal.platform.Platform
    /* renamed from: c */
    public X509TrustManager mo2615c(SSLSocketFactory sSLSocketFactory) {
        if (!Conscrypt.isConscrypt(sSLSocketFactory)) {
            return super.mo2615c(sSLSocketFactory);
        }
        try {
            Object a = Platform.m2631a(sSLSocketFactory, Object.class, "sslParameters");
            if (a != null) {
                return (X509TrustManager) Platform.m2631a(a, X509TrustManager.class, "x509TrustManager");
            }
            return null;
        } catch (Exception e) {
            throw new UnsupportedOperationException("clientBuilder.sslSocketFactory(SSLSocketFactory) not supported on Conscrypt", e);
        }
    }

    @Override // okhttp3.internal.platform.Platform
    /* renamed from: f */
    public SSLContext mo2612f() {
        try {
            return SSLContext.getInstance("TLSv1.3", m2636j());
        } catch (NoSuchAlgorithmException e) {
            try {
                return SSLContext.getInstance(org.apache.http.conn.ssl.SSLSocketFactory.TLS, m2636j());
            } catch (NoSuchAlgorithmException unused) {
                throw new IllegalStateException("No TLS provider", e);
            }
        }
    }

    /* renamed from: j */
    public final Provider m2636j() {
        return Conscrypt.newProviderBuilder().provideTrustManager().build();
    }

    @Override // okhttp3.internal.platform.Platform
    /* renamed from: b */
    public void mo2618b(SSLSocketFactory sSLSocketFactory) {
        if (Conscrypt.isConscrypt(sSLSocketFactory)) {
            Conscrypt.setUseEngineSocket(sSLSocketFactory, true);
        }
    }
}
