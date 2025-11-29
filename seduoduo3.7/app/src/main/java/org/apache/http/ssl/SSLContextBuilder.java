package org.apache.http.ssl;

import java.net.Socket;
import java.security.KeyStore;
import java.security.Principal;
import java.security.PrivateKey;
import java.security.Provider;
import java.security.SecureRandom;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import javax.net.ssl.KeyManager;
import javax.net.ssl.KeyManagerFactory;
import javax.net.ssl.SSLEngine;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509ExtendedKeyManager;
import javax.net.ssl.X509TrustManager;

/* loaded from: classes3.dex */
public class SSLContextBuilder {

    /* renamed from: a */
    public String f44204a;

    /* renamed from: g */
    public SecureRandom f44210g;

    /* renamed from: h */
    public Provider f44211h;

    /* renamed from: c */
    public String f44206c = KeyManagerFactory.getDefaultAlgorithm();

    /* renamed from: d */
    public String f44207d = KeyStore.getDefaultType();

    /* renamed from: f */
    public String f44209f = TrustManagerFactory.getDefaultAlgorithm();

    /* renamed from: b */
    public final Set<KeyManager> f44205b = new LinkedHashSet();

    /* renamed from: e */
    public final Set<TrustManager> f44208e = new LinkedHashSet();

    /* loaded from: classes3.dex */
    static class TrustManagerDelegate implements X509TrustManager {

        /* renamed from: a */
        public final X509TrustManager f44214a;

        /* renamed from: b */
        public final TrustStrategy f44215b;

        @Override // javax.net.ssl.X509TrustManager
        public void checkClientTrusted(X509Certificate[] x509CertificateArr, String str) throws CertificateException {
            this.f44214a.checkClientTrusted(x509CertificateArr, str);
        }

        @Override // javax.net.ssl.X509TrustManager
        public void checkServerTrusted(X509Certificate[] x509CertificateArr, String str) throws CertificateException {
            if (!this.f44215b.mo479a(x509CertificateArr, str)) {
                this.f44214a.checkServerTrusted(x509CertificateArr, str);
            }
        }

        @Override // javax.net.ssl.X509TrustManager
        public X509Certificate[] getAcceptedIssuers() {
            return this.f44214a.getAcceptedIssuers();
        }
    }

    public String toString() {
        return "[provider=" + this.f44211h + ", protocol=" + this.f44204a + ", keyStoreType=" + this.f44207d + ", keyManagerFactoryAlgorithm=" + this.f44206c + ", keyManagers=" + this.f44205b + ", trustManagerFactoryAlgorithm=" + this.f44209f + ", trustManagers=" + this.f44208e + ", secureRandom=" + this.f44210g + "]";
    }

    /* loaded from: classes3.dex */
    static class KeyManagerDelegate extends X509ExtendedKeyManager {

        /* renamed from: a */
        public final X509ExtendedKeyManager f44212a;

        /* renamed from: b */
        public final PrivateKeyStrategy f44213b;

        /* renamed from: a */
        public Map<String, PrivateKeyDetails> m481a(String[] strArr, Principal[] principalArr) {
            HashMap hashMap = new HashMap();
            for (String str : strArr) {
                String[] clientAliases = this.f44212a.getClientAliases(str, principalArr);
                if (clientAliases != null) {
                    for (String str2 : clientAliases) {
                        hashMap.put(str2, new PrivateKeyDetails(str, this.f44212a.getCertificateChain(str2)));
                    }
                }
            }
            return hashMap;
        }

        @Override // javax.net.ssl.X509KeyManager
        public String chooseClientAlias(String[] strArr, Principal[] principalArr, Socket socket) {
            return this.f44213b.m483a(m481a(strArr, principalArr), socket);
        }

        @Override // javax.net.ssl.X509ExtendedKeyManager
        public String chooseEngineClientAlias(String[] strArr, Principal[] principalArr, SSLEngine sSLEngine) {
            return this.f44213b.m483a(m481a(strArr, principalArr), null);
        }

        @Override // javax.net.ssl.X509ExtendedKeyManager
        public String chooseEngineServerAlias(String str, Principal[] principalArr, SSLEngine sSLEngine) {
            return this.f44213b.m483a(m482a(str, principalArr), null);
        }

        @Override // javax.net.ssl.X509KeyManager
        public String chooseServerAlias(String str, Principal[] principalArr, Socket socket) {
            return this.f44213b.m483a(m482a(str, principalArr), socket);
        }

        @Override // javax.net.ssl.X509KeyManager
        public X509Certificate[] getCertificateChain(String str) {
            return this.f44212a.getCertificateChain(str);
        }

        @Override // javax.net.ssl.X509KeyManager
        public String[] getClientAliases(String str, Principal[] principalArr) {
            return this.f44212a.getClientAliases(str, principalArr);
        }

        @Override // javax.net.ssl.X509KeyManager
        public PrivateKey getPrivateKey(String str) {
            return this.f44212a.getPrivateKey(str);
        }

        @Override // javax.net.ssl.X509KeyManager
        public String[] getServerAliases(String str, Principal[] principalArr) {
            return this.f44212a.getServerAliases(str, principalArr);
        }

        /* renamed from: a */
        public Map<String, PrivateKeyDetails> m482a(String str, Principal[] principalArr) {
            HashMap hashMap = new HashMap();
            String[] serverAliases = this.f44212a.getServerAliases(str, principalArr);
            if (serverAliases != null) {
                for (String str2 : serverAliases) {
                    hashMap.put(str2, new PrivateKeyDetails(str, this.f44212a.getCertificateChain(str2)));
                }
            }
            return hashMap;
        }
    }
}
