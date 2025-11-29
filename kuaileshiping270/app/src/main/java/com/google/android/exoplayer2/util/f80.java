package com.google.android.exoplayer2.util;

import java.io.IOException;
import java.security.NoSuchAlgorithmException;
import java.security.Provider;
import java.util.List;
import javax.annotation.Nullable;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;
import org.conscrypt.Conscrypt;

/* loaded from: classes6.dex */
public class f80 extends i80 {
    public static f80 OooOoO0() {
        try {
            Class.forName("org.conscrypt.Conscrypt");
            if (!Conscrypt.isAvailable()) {
                return null;
            }
            return new f80();
        } catch (ClassNotFoundException unused) {
            return null;
        }
    }

    @Override // com.google.android.exoplayer2.util.i80
    public void OooO0oO(SSLSocketFactory sSLSocketFactory) {
        if (Conscrypt.isConscrypt(sSLSocketFactory)) {
            Conscrypt.setUseEngineSocket(sSLSocketFactory, true);
        }
    }

    @Override // com.google.android.exoplayer2.util.i80
    public void OooO0oo(SSLSocket sSLSocket, String str, List<x50> list) throws IOException {
        if (Conscrypt.isConscrypt(sSLSocket)) {
            if (str != null) {
                Conscrypt.setUseSessionTickets(sSLSocket, true);
                Conscrypt.setHostname(sSLSocket, str);
            }
            Conscrypt.setApplicationProtocols(sSLSocket, (String[]) i80.OooO0O0(list).toArray(new String[0]));
            return;
        }
        super.OooO0oo(sSLSocket, str, list);
    }

    @Override // com.google.android.exoplayer2.util.i80
    public SSLContext OooOOOO() {
        try {
            return SSLContext.getInstance("TLSv1.3", OooOoO());
        } catch (NoSuchAlgorithmException e) {
            try {
                return SSLContext.getInstance("TLS", OooOoO());
            } catch (NoSuchAlgorithmException unused) {
                throw new IllegalStateException("No TLS provider", e);
            }
        }
    }

    @Override // com.google.android.exoplayer2.util.i80
    @Nullable
    public String OooOOOo(SSLSocket sSLSocket) {
        if (Conscrypt.isConscrypt(sSLSocket)) {
            return Conscrypt.getApplicationProtocol(sSLSocket);
        }
        return super.OooOOOo(sSLSocket);
    }

    @Override // com.google.android.exoplayer2.util.i80
    @Nullable
    public X509TrustManager OooOo(SSLSocketFactory sSLSocketFactory) {
        if (!Conscrypt.isConscrypt(sSLSocketFactory)) {
            return super.OooOo(sSLSocketFactory);
        }
        try {
            Object OooOo0o = i80.OooOo0o(sSLSocketFactory, Object.class, "sslParameters");
            if (OooOo0o != null) {
                return (X509TrustManager) i80.OooOo0o(OooOo0o, X509TrustManager.class, "x509TrustManager");
            }
            return null;
        } catch (Exception e) {
            throw new UnsupportedOperationException("clientBuilder.sslSocketFactory(SSLSocketFactory) not supported on Conscrypt", e);
        }
    }

    public final Provider OooOoO() {
        return Conscrypt.newProviderBuilder().provideTrustManager().build();
    }
}
