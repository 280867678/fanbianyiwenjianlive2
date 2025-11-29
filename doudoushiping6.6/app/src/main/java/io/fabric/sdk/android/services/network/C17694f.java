package io.fabric.sdk.android.services.network;

import io.fabric.sdk.android.C17558d;
import java.security.KeyStoreException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;

/* renamed from: io.fabric.sdk.android.services.network.f */
/* loaded from: classes.dex */
class C17694f implements X509TrustManager {

    /* renamed from: a */
    private static final long f56142a = 15552000000L;

    /* renamed from: b */
    private static final X509Certificate[] f56143b = new X509Certificate[0];

    /* renamed from: c */
    private final TrustManager[] f56144c;

    /* renamed from: d */
    private final C17695g f56145d;

    /* renamed from: e */
    private final long f56146e;

    /* renamed from: f */
    private final List<byte[]> f56147f = new LinkedList();

    /* renamed from: g */
    private final Set<X509Certificate> f56148g = Collections.synchronizedSet(new HashSet());

    public C17694f(C17695g gVar, AbstractC17693e eVar) {
        this.f56144c = m17489a(gVar);
        this.f56145d = gVar;
        this.f56146e = eVar.mo17490d();
        for (String str : eVar.mo17491c()) {
            this.f56147f.add(m17488a(str));
        }
    }

    /* renamed from: a */
    private TrustManager[] m17489a(C17695g gVar) {
        try {
            TrustManagerFactory trustManagerFactory = TrustManagerFactory.getInstance("X509");
            trustManagerFactory.init(gVar.f56149a);
            return trustManagerFactory.getTrustManagers();
        } catch (KeyStoreException e) {
            throw new AssertionError(e);
        } catch (NoSuchAlgorithmException e2) {
            throw new AssertionError(e2);
        }
    }

    /* renamed from: a */
    private boolean m17487a(X509Certificate x509Certificate) throws CertificateException {
        try {
            byte[] digest = MessageDigest.getInstance("SHA1").digest(x509Certificate.getPublicKey().getEncoded());
            for (byte[] bArr : this.f56147f) {
                if (Arrays.equals(bArr, digest)) {
                    return true;
                }
            }
            return false;
        } catch (NoSuchAlgorithmException e) {
            throw new CertificateException(e);
        }
    }

    /* renamed from: a */
    private void m17485a(X509Certificate[] x509CertificateArr, String str) throws CertificateException {
        for (TrustManager trustManager : this.f56144c) {
            ((X509TrustManager) trustManager).checkServerTrusted(x509CertificateArr, str);
        }
    }

    /* renamed from: a */
    private void m17486a(X509Certificate[] x509CertificateArr) throws CertificateException {
        if (this.f56146e == -1 || System.currentTimeMillis() - this.f56146e <= f56142a) {
            for (X509Certificate x509Certificate : C17688a.m17503a(x509CertificateArr, this.f56145d)) {
                if (m17487a(x509Certificate)) {
                    return;
                }
            }
            throw new CertificateException("No valid pins found in chain!");
        }
        C17558d.m18063i().mo17995d(C17558d.f55732a, "Certificate pins are stale, (" + (System.currentTimeMillis() - this.f56146e) + " millis vs " + f56142a + " millis) falling back to system trust.");
    }

    @Override // javax.net.ssl.X509TrustManager
    public void checkClientTrusted(X509Certificate[] x509CertificateArr, String str) throws CertificateException {
        throw new CertificateException("Client certificates not supported!");
    }

    @Override // javax.net.ssl.X509TrustManager
    public void checkServerTrusted(X509Certificate[] x509CertificateArr, String str) throws CertificateException {
        if (!this.f56148g.contains(x509CertificateArr[0])) {
            m17485a(x509CertificateArr, str);
            m17486a(x509CertificateArr);
            this.f56148g.add(x509CertificateArr[0]);
        }
    }

    @Override // javax.net.ssl.X509TrustManager
    public X509Certificate[] getAcceptedIssuers() {
        return f56143b;
    }

    /* renamed from: a */
    private byte[] m17488a(String str) {
        int length = str.length();
        byte[] bArr = new byte[length / 2];
        for (int i = 0; i < length; i += 2) {
            bArr[i / 2] = (byte) ((Character.digit(str.charAt(i), 16) << 4) + Character.digit(str.charAt(i + 1), 16));
        }
        return bArr;
    }
}
