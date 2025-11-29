package org.eclipse.jetty.util.security;

import java.security.GeneralSecurityException;
import java.security.InvalidParameterException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.Security;
import java.security.cert.CRL;
import java.security.cert.CertPathBuilder;
import java.security.cert.CertPathValidator;
import java.security.cert.CertStore;
import java.security.cert.Certificate;
import java.security.cert.CertificateException;
import java.security.cert.CollectionCertStoreParameters;
import java.security.cert.PKIXBuilderParameters;
import java.security.cert.X509CertSelector;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Enumeration;
import java.util.concurrent.atomic.AtomicLong;
import org.eclipse.jetty.util.p574c.AbstractC20904e;
import org.eclipse.jetty.util.p574c.C20902d;

/* renamed from: org.eclipse.jetty.util.security.c */
/* loaded from: classes.dex */
public class C20970c {

    /* renamed from: a */
    private static final AbstractC20904e f65356a = C20902d.m3444a(C20970c.class);

    /* renamed from: b */
    private static AtomicLong f65357b = new AtomicLong();

    /* renamed from: c */
    private KeyStore f65358c;

    /* renamed from: d */
    private Collection<? extends CRL> f65359d;

    /* renamed from: e */
    private int f65360e = -1;

    /* renamed from: f */
    private boolean f65361f = false;

    /* renamed from: g */
    private boolean f65362g = false;

    /* renamed from: h */
    private String f65363h;

    public C20970c(KeyStore keyStore, Collection<? extends CRL> collection) {
        if (keyStore != null) {
            this.f65358c = keyStore;
            this.f65359d = collection;
            return;
        }
        throw new InvalidParameterException("TrustStore must be specified for CertificateValidator.");
    }

    /* renamed from: a */
    public void m3000a(KeyStore keyStore) throws CertificateException {
        try {
            Enumeration<String> aliases = keyStore.aliases();
            while (aliases.hasMoreElements()) {
                m2999a(keyStore, aliases.nextElement());
            }
        } catch (KeyStoreException e) {
            throw new CertificateException("Unable to retrieve aliases from keystore", e);
        }
    }

    /* renamed from: a */
    public String m2999a(KeyStore keyStore, String str) throws CertificateException {
        if (str == null) {
            return null;
        }
        try {
            m2998a(keyStore, keyStore.getCertificate(str));
            return str;
        } catch (KeyStoreException e) {
            f65356a.mo3393c(e);
            throw new CertificateException("Unable to validate certificate for alias [" + str + "]: " + e.getMessage(), e);
        }
    }

    /* renamed from: a */
    public void m2998a(KeyStore keyStore, Certificate certificate) throws CertificateException {
        String str;
        if (certificate != null && (certificate instanceof X509Certificate)) {
            ((X509Certificate) certificate).checkValidity();
            try {
                if (keyStore != null) {
                    String certificateAlias = keyStore.getCertificateAlias((X509Certificate) certificate);
                    if (certificateAlias == null) {
                        certificateAlias = "JETTY" + String.format("%016X", Long.valueOf(f65357b.incrementAndGet()));
                        keyStore.setCertificateEntry(certificateAlias, certificate);
                    }
                    Certificate[] certificateChain = keyStore.getCertificateChain(certificateAlias);
                    if (certificateChain == null || certificateChain.length == 0) {
                        throw new IllegalStateException("Unable to retrieve certificate chain");
                    }
                    m2996a(certificateChain);
                    return;
                }
                throw new InvalidParameterException("Keystore cannot be null");
            } catch (KeyStoreException e) {
                f65356a.mo3393c(e);
                StringBuilder sb = new StringBuilder();
                sb.append("Unable to validate certificate");
                if (0 == 0) {
                    str = "";
                } else {
                    str = " for alias [" + ((String) null) + "]";
                }
                sb.append(str);
                sb.append(": ");
                sb.append(e.getMessage());
                throw new CertificateException(sb.toString(), e);
            }
        }
    }

    /* renamed from: a */
    public void m2996a(Certificate[] certificateArr) throws CertificateException {
        try {
            ArrayList arrayList = new ArrayList();
            for (Certificate certificate : certificateArr) {
                if (certificate != null) {
                    if (certificate instanceof X509Certificate) {
                        arrayList.add((X509Certificate) certificate);
                    } else {
                        throw new IllegalStateException("Invalid certificate type in chain");
                    }
                }
            }
            if (!arrayList.isEmpty()) {
                X509CertSelector x509CertSelector = new X509CertSelector();
                x509CertSelector.setCertificate((X509Certificate) arrayList.get(0));
                PKIXBuilderParameters pKIXBuilderParameters = new PKIXBuilderParameters(this.f65358c, x509CertSelector);
                pKIXBuilderParameters.addCertStore(CertStore.getInstance("Collection", new CollectionCertStoreParameters(arrayList)));
                pKIXBuilderParameters.setMaxPathLength(this.f65360e);
                pKIXBuilderParameters.setRevocationEnabled(true);
                if (this.f65359d != null && !this.f65359d.isEmpty()) {
                    pKIXBuilderParameters.addCertStore(CertStore.getInstance("Collection", new CollectionCertStoreParameters(this.f65359d)));
                }
                if (this.f65362g) {
                    Security.setProperty("ocsp.enable", "true");
                }
                if (this.f65361f) {
                    System.setProperty("com.sun.security.enableCRLDP", "true");
                }
                CertPathValidator.getInstance("PKIX").validate(CertPathBuilder.getInstance("PKIX").build(pKIXBuilderParameters).getCertPath(), pKIXBuilderParameters);
                return;
            }
            throw new IllegalStateException("Invalid certificate chain");
        } catch (GeneralSecurityException e) {
            f65356a.mo3393c(e);
            throw new CertificateException("Unable to validate certificate: " + e.getMessage(), e);
        }
    }

    /* renamed from: a */
    public KeyStore m3003a() {
        return this.f65358c;
    }

    /* renamed from: b */
    public Collection<? extends CRL> m2995b() {
        return this.f65359d;
    }

    /* renamed from: c */
    public int m2993c() {
        return this.f65360e;
    }

    /* renamed from: a */
    public void m3002a(int i) {
        this.f65360e = i;
    }

    /* renamed from: d */
    public boolean m2992d() {
        return this.f65361f;
    }

    /* renamed from: a */
    public void m2997a(boolean z) {
        this.f65361f = z;
    }

    /* renamed from: e */
    public boolean m2991e() {
        return this.f65362g;
    }

    /* renamed from: b */
    public void m2994b(boolean z) {
        this.f65362g = z;
    }

    /* renamed from: f */
    public String m2990f() {
        return this.f65363h;
    }

    /* renamed from: a */
    public void m3001a(String str) {
        this.f65363h = str;
    }
}
