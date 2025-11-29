package org.eclipse.jetty.util.security;

import java.security.InvalidParameterException;
import java.security.KeyStore;
import java.security.Security;
import java.security.cert.CRL;
import java.security.cert.CertPathBuilder;
import java.security.cert.CertPathParameters;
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
import org.eclipse.jetty.util.log.Log;
import org.eclipse.jetty.util.log.Logger;

public class CertificateValidator {
    private static final Logger LOG = Log.getLogger(CertificateValidator.class);
    private static AtomicLong __aliasCount = new AtomicLong();
    private Collection<? extends CRL> _crls;
    private boolean _enableCRLDP = false;
    private boolean _enableOCSP = false;
    private int _maxCertPathLength = -1;
    private String _ocspResponderURL;
    private KeyStore _trustStore;

    public CertificateValidator(KeyStore keyStore, Collection<? extends CRL> collection) {
        if (keyStore != null) {
            this._trustStore = keyStore;
            this._crls = collection;
            return;
        }
        throw new InvalidParameterException("TrustStore must be specified for CertificateValidator.");
    }

    public void validate(KeyStore keyStore) throws CertificateException {
        try {
            Enumeration aliases = keyStore.aliases();
            while (aliases.hasMoreElements()) {
                validate(keyStore, (String) aliases.nextElement());
            }
        } catch (KeyStore keyStore2) {
            throw new CertificateException("Unable to retrieve aliases from keystore", keyStore2);
        }
    }

    public String validate(KeyStore keyStore, String str) throws CertificateException {
        if (str == null) {
            return null;
        }
        try {
            validate(keyStore, keyStore.getCertificate(str));
            return str;
        } catch (KeyStore keyStore2) {
            LOG.debug(keyStore2);
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Unable to validate certificate for alias [");
            stringBuilder.append(str);
            stringBuilder.append("]: ");
            stringBuilder.append(keyStore2.getMessage());
            throw new CertificateException(stringBuilder.toString(), keyStore2);
        }
    }

    public void validate(KeyStore keyStore, Certificate certificate) throws CertificateException {
        if (certificate != null && (certificate instanceof X509Certificate)) {
            ((X509Certificate) certificate).checkValidity();
            String str = null;
            if (keyStore != null) {
                StringBuilder stringBuilder;
                try {
                    str = keyStore.getCertificateAlias((X509Certificate) certificate);
                    if (str == null) {
                        stringBuilder = new StringBuilder();
                        stringBuilder.append("JETTY");
                        stringBuilder.append(String.format("%016X", new Object[]{Long.valueOf(__aliasCount.incrementAndGet())}));
                        str = stringBuilder.toString();
                        keyStore.setCertificateEntry(str, certificate);
                    }
                    Certificate[] certificateChain = keyStore.getCertificateChain(str);
                    if (certificateChain == null || certificateChain.length == null) {
                        throw new IllegalStateException("Unable to retrieve certificate chain");
                    }
                    validate(certificateChain);
                    return;
                } catch (KeyStore keyStore2) {
                    LOG.debug(keyStore2);
                    stringBuilder = new StringBuilder();
                    stringBuilder.append("Unable to validate certificate");
                    if (str == null) {
                        str = "";
                    } else {
                        StringBuilder stringBuilder2 = new StringBuilder();
                        stringBuilder2.append(" for alias [");
                        stringBuilder2.append(str);
                        stringBuilder2.append("]");
                        str = stringBuilder2.toString();
                    }
                    stringBuilder.append(str);
                    stringBuilder.append(": ");
                    stringBuilder.append(keyStore2.getMessage());
                    throw new CertificateException(stringBuilder.toString(), keyStore2);
                }
            }
            throw new InvalidParameterException("Keystore cannot be null");
        }
    }

    public void validate(Certificate[] certificateArr) throws CertificateException {
        String str = "PKIX";
        String str2 = "Collection";
        try {
            Collection arrayList = new ArrayList();
            for (Certificate certificate : certificateArr) {
                if (certificate != null) {
                    if (certificate instanceof X509Certificate) {
                        arrayList.add((X509Certificate) certificate);
                    } else {
                        throw new IllegalStateException("Invalid certificate type in chain");
                    }
                }
            }
            if (arrayList.isEmpty() == null) {
                certificateArr = new X509CertSelector();
                certificateArr.setCertificate((X509Certificate) arrayList.get(0));
                CertPathParameters pKIXBuilderParameters = new PKIXBuilderParameters(this._trustStore, certificateArr);
                pKIXBuilderParameters.addCertStore(CertStore.getInstance(str2, new CollectionCertStoreParameters(arrayList)));
                pKIXBuilderParameters.setMaxPathLength(this._maxCertPathLength);
                pKIXBuilderParameters.setRevocationEnabled(1);
                if (this._crls != null && this._crls.isEmpty() == null) {
                    pKIXBuilderParameters.addCertStore(CertStore.getInstance(str2, new CollectionCertStoreParameters(this._crls)));
                }
                str2 = "true";
                if (this._enableOCSP != null) {
                    Security.setProperty("ocsp.enable", str2);
                }
                if (this._enableCRLDP != null) {
                    System.setProperty("com.sun.security.enableCRLDP", str2);
                }
                CertPathValidator.getInstance(str).validate(CertPathBuilder.getInstance(str).build(pKIXBuilderParameters).getCertPath(), pKIXBuilderParameters);
                return;
            }
            throw new IllegalStateException("Invalid certificate chain");
        } catch (Certificate[] certificateArr2) {
            LOG.debug(certificateArr2);
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Unable to validate certificate: ");
            stringBuilder.append(certificateArr2.getMessage());
            throw new CertificateException(stringBuilder.toString(), certificateArr2);
        }
    }

    public KeyStore getTrustStore() {
        return this._trustStore;
    }

    public Collection<? extends CRL> getCrls() {
        return this._crls;
    }

    public int getMaxCertPathLength() {
        return this._maxCertPathLength;
    }

    public void setMaxCertPathLength(int i) {
        this._maxCertPathLength = i;
    }

    public boolean isEnableCRLDP() {
        return this._enableCRLDP;
    }

    public void setEnableCRLDP(boolean z) {
        this._enableCRLDP = z;
    }

    public boolean isEnableOCSP() {
        return this._enableOCSP;
    }

    public void setEnableOCSP(boolean z) {
        this._enableOCSP = z;
    }

    public String getOcspResponderURL() {
        return this._ocspResponderURL;
    }

    public void setOcspResponderURL(String str) {
        this._ocspResponderURL = str;
    }
}
