package okhttp3.internal.p532g;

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

/* renamed from: okhttp3.internal.g.b */
/* loaded from: classes3.dex */
public class C20070b extends C20075f {
    private C20070b() {
    }

    /* renamed from: f */
    private Provider m8161f() {
        return Conscrypt.newProviderBuilder().provideTrustManager().build();
    }

    @Override // okhttp3.internal.p532g.C20075f
    @Nullable
    /* renamed from: a */
    public X509TrustManager mo8142a(SSLSocketFactory sSLSocketFactory) {
        if (!Conscrypt.isConscrypt(sSLSocketFactory)) {
            return super.mo8142a(sSLSocketFactory);
        }
        try {
            Object a = m8149a(sSLSocketFactory, Object.class, "sslParameters");
            if (a != null) {
                return (X509TrustManager) m8149a(a, X509TrustManager.class, "x509TrustManager");
            }
            return null;
        } catch (Exception e) {
            throw new UnsupportedOperationException("clientBuilder.sslSocketFactory(SSLSocketFactory) not supported on Conscrypt", e);
        }
    }

    @Override // okhttp3.internal.p532g.C20075f
    /* renamed from: a */
    public void mo8143a(SSLSocket sSLSocket, String str, List<Protocol> list) {
        if (Conscrypt.isConscrypt(sSLSocket)) {
            if (str != null) {
                Conscrypt.setUseSessionTickets(sSLSocket, true);
                Conscrypt.setHostname(sSLSocket, str);
            }
            Conscrypt.setApplicationProtocols(sSLSocket, (String[]) C20075f.m8145a(list).toArray(new String[0]));
            return;
        }
        super.mo8143a(sSLSocket, str, list);
    }

    @Override // okhttp3.internal.p532g.C20075f
    @Nullable
    /* renamed from: a */
    public String mo8144a(SSLSocket sSLSocket) {
        if (Conscrypt.isConscrypt(sSLSocket)) {
            return Conscrypt.getApplicationProtocol(sSLSocket);
        }
        return super.mo8144a(sSLSocket);
    }

    @Override // okhttp3.internal.p532g.C20075f
    /* renamed from: b */
    public SSLContext mo8140b() {
        try {
            return SSLContext.getInstance("TLSv1.3", m8161f());
        } catch (NoSuchAlgorithmException e) {
            try {
                return SSLContext.getInstance("TLS", m8161f());
            } catch (NoSuchAlgorithmException unused) {
                throw new IllegalStateException("No TLS provider", e);
            }
        }
    }

    /* renamed from: a */
    public static C20070b m8162a() {
        try {
            Class.forName("org.conscrypt.Conscrypt");
            if (!Conscrypt.isAvailable()) {
                return null;
            }
            return new C20070b();
        } catch (ClassNotFoundException unused) {
            return null;
        }
    }

    @Override // okhttp3.internal.p532g.C20075f
    /* renamed from: b */
    public void mo8136b(SSLSocketFactory sSLSocketFactory) {
        if (Conscrypt.isConscrypt(sSLSocketFactory)) {
            Conscrypt.setUseEngineSocket(sSLSocketFactory, true);
        }
    }
}
