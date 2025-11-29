package tencent.p580rt;

import java.security.NoSuchAlgorithmException;
import java.security.Provider;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.Nullable;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;
import org.conscrypt.Conscrypt;
import tencent.p332jt.Protocol;

/* renamed from: tencent.rt.c */
/* loaded from: classes.dex */
public class ConscryptPlatform extends C5248f {
    /* renamed from: r */
    public static ConscryptPlatform m3693r() {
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

    @Override // tencent.p580rt.C5248f
    /* renamed from: f */
    public void mo3686f(SSLSocketFactory sSLSocketFactory) {
        if (Conscrypt.isConscrypt(sSLSocketFactory)) {
            Conscrypt.setUseEngineSocket(sSLSocketFactory, true);
        }
    }

    @Override // tencent.p580rt.C5248f
    /* renamed from: g */
    public void mo3685g(SSLSocket sSLSocket, String str, List<Protocol> list) {
        if (Conscrypt.isConscrypt(sSLSocket)) {
            if (str != null) {
                Conscrypt.setUseSessionTickets(sSLSocket, true);
                Conscrypt.setHostname(sSLSocket, str);
            }
            Conscrypt.setApplicationProtocols(sSLSocket, (String[]) ((ArrayList) C5248f.m3690b(list)).toArray(new String[0]));
        }
    }

    @Override // tencent.p580rt.C5248f
    /* renamed from: i */
    public SSLContext mo3683i() {
        try {
            return SSLContext.getInstance("TLSv1.3", m3692s());
        } catch (NoSuchAlgorithmException e) {
            try {
                return SSLContext.getInstance("TLS", m3692s());
            } catch (NoSuchAlgorithmException unused) {
                throw new IllegalStateException("No TLS provider", e);
            }
        }
    }

    @Override // tencent.p580rt.C5248f
    @Nullable
    /* renamed from: j */
    public String mo3682j(SSLSocket sSLSocket) {
        if (Conscrypt.isConscrypt(sSLSocket)) {
            return Conscrypt.getApplicationProtocol(sSLSocket);
        }
        return null;
    }

    @Override // tencent.p580rt.C5248f
    @Nullable
    /* renamed from: q */
    public X509TrustManager mo3675q(SSLSocketFactory sSLSocketFactory) {
        if (!Conscrypt.isConscrypt(sSLSocketFactory)) {
            return super.mo3675q(sSLSocketFactory);
        }
        try {
            Object p = C5248f.m3676p(sSLSocketFactory, Object.class, "sslParameters");
            if (p != null) {
                return (X509TrustManager) C5248f.m3676p(p, X509TrustManager.class, "x509TrustManager");
            }
            return null;
        } catch (Exception e) {
            throw new UnsupportedOperationException("clientBuilder.sslSocketFactory(SSLSocketFactory) not supported on Conscrypt", e);
        }
    }

    /* renamed from: s */
    public final Provider m3692s() {
        return Conscrypt.newProviderBuilder().provideTrustManager().build();
    }
}
