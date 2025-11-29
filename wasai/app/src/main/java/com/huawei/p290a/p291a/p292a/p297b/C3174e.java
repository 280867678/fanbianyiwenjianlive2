package com.huawei.p290a.p291a.p292a.p297b;

import com.huawei.p290a.p291a.p292a.p297b.p298a.AbstractC3167e;
import com.huawei.p290a.p291a.p292a.p297b.p298a.C3168f;
import java.io.IOException;
import java.io.InputStream;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;

/* renamed from: com.huawei.a.a.a.b.e */
/* loaded from: classes.dex */
public class C3174e implements X509TrustManager {

    /* renamed from: b */
    private static final String f15239b = "e";

    /* renamed from: a */
    protected List<X509TrustManager> f15240a = new ArrayList();

    /* renamed from: c */
    private X509Certificate[] f15241c;

    public C3174e(InputStream inputStream, String str) throws IllegalArgumentException {
        m9489a(inputStream, str);
    }

    /* renamed from: a */
    private void m9489a(InputStream inputStream, String str) {
        if (inputStream != null) {
            try {
                if (str != null) {
                    try {
                        TrustManagerFactory instance = TrustManagerFactory.getInstance("X509");
                        KeyStore instance2 = KeyStore.getInstance("bks");
                        instance2.load(inputStream, str.toCharArray());
                        instance.init(instance2);
                        TrustManager[] trustManagers = instance.getTrustManagers();
                        for (int i = 0; i < trustManagers.length; i++) {
                            if (trustManagers[i] instanceof X509TrustManager) {
                                this.f15240a.add((X509TrustManager) trustManagers[i]);
                            }
                        }
                    } catch (IOException | KeyStoreException | NoSuchAlgorithmException | CertificateException e) {
                        String str2 = f15239b;
                        C3168f.m9506d(str2, "loadInputStream: exception : " + e.getMessage());
                    }
                    return;
                }
            } finally {
                AbstractC3167e.m9512a(inputStream);
            }
        }
        throw new IllegalArgumentException("inputstream or trustPwd is null");
    }

    @Override // javax.net.ssl.X509TrustManager
    public void checkClientTrusted(X509Certificate[] x509CertificateArr, String str) throws CertificateException {
        C3168f.m9508b(f15239b, "checkClientTrusted: ");
        for (X509TrustManager x509TrustManager : this.f15240a) {
            try {
                x509TrustManager.checkServerTrusted(x509CertificateArr, str);
                return;
            } catch (CertificateException e) {
                String str2 = f15239b;
                C3168f.m9506d(str2, "checkServerTrusted CertificateException" + e.getMessage());
            }
        }
        throw new CertificateException("checkServerTrusted CertificateException");
    }

    @Override // javax.net.ssl.X509TrustManager
    public void checkServerTrusted(X509Certificate[] x509CertificateArr, String str) throws CertificateException {
        m9488a(x509CertificateArr);
        C3168f.m9508b(f15239b, "checkServerTrusted begin ,server ca chain size is : " + x509CertificateArr.length);
        for (X509Certificate x509Certificate : x509CertificateArr) {
            C3168f.m9509a(f15239b, "server ca chain: getSubjectDN is :" + x509Certificate.getSubjectDN() + " , getIssuerDN :" + x509Certificate.getIssuerDN());
        }
        int size = this.f15240a.size();
        for (int i = 0; i < size; i++) {
            try {
                C3168f.m9508b(f15239b, "check server i : " + i);
                X509TrustManager x509TrustManager = this.f15240a.get(i);
                X509Certificate[] acceptedIssuers = x509TrustManager.getAcceptedIssuers();
                if (acceptedIssuers != null) {
                    C3168f.m9508b(f15239b, "client root ca size is : " + acceptedIssuers.length);
                    for (int i2 = 0; i2 < acceptedIssuers.length; i2++) {
                        C3168f.m9509a(f15239b, "client root ca getIssuerDN :" + acceptedIssuers[i2].getIssuerDN());
                    }
                }
                x509TrustManager.checkServerTrusted(x509CertificateArr, str);
                return;
            } catch (CertificateException e) {
                C3168f.m9506d(f15239b, "checkServerTrusted error :" + e.getMessage() + " , time : " + i);
                if (i == size - 1) {
                    if (x509CertificateArr != null && x509CertificateArr.length > 0) {
                        C3168f.m9506d(f15239b, "root ca issuer : " + x509CertificateArr[x509CertificateArr.length - 1].getIssuerDN());
                    }
                    throw e;
                }
            }
        }
    }

    @Override // javax.net.ssl.X509TrustManager
    public X509Certificate[] getAcceptedIssuers() {
        try {
            ArrayList arrayList = new ArrayList();
            for (X509TrustManager x509TrustManager : this.f15240a) {
                arrayList.addAll(Arrays.asList(x509TrustManager.getAcceptedIssuers()));
            }
            return (X509Certificate[]) arrayList.toArray(new X509Certificate[arrayList.size()]);
        } catch (Exception e) {
            String str = f15239b;
            C3168f.m9506d(str, "getAcceptedIssuers exception : " + e.getMessage());
            return new X509Certificate[0];
        }
    }

    /* renamed from: a */
    public void m9488a(X509Certificate[] x509CertificateArr) {
        this.f15241c = x509CertificateArr;
    }
}
