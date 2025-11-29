package org.bouncycastle.jcajce;

import java.math.BigInteger;
import java.security.cert.CRL;
import java.security.cert.CRLSelector;
import java.security.cert.CertStore;
import java.security.cert.CertStoreException;
import java.security.cert.X509CRLSelector;
import java.security.cert.X509Certificate;
import java.util.Collection;
import org.bouncycastle.util.Arrays;
import org.bouncycastle.util.Selector;

public class PKIXCRLStoreSelector<T extends CRL> implements Selector<T> {
    private final CRLSelector baseSelector;
    private final boolean completeCRLEnabled;
    private final boolean deltaCRLIndicator;
    private final byte[] issuingDistributionPoint;
    private final boolean issuingDistributionPointEnabled;
    private final BigInteger maxBaseCRLNumber;

    public static class Builder {
        private final CRLSelector baseSelector;
        private boolean completeCRLEnabled = false;
        private boolean deltaCRLIndicator = false;
        private byte[] issuingDistributionPoint = null;
        private boolean issuingDistributionPointEnabled = false;
        private BigInteger maxBaseCRLNumber = null;

        public Builder(CRLSelector cRLSelector) {
            this.baseSelector = (CRLSelector) cRLSelector.clone();
        }

        public PKIXCRLStoreSelector<? extends CRL> build() {
            return new PKIXCRLStoreSelector();
        }

        public Builder setCompleteCRLEnabled(boolean z) {
            this.completeCRLEnabled = z;
            return this;
        }

        public Builder setDeltaCRLIndicatorEnabled(boolean z) {
            this.deltaCRLIndicator = z;
            return this;
        }

        public void setIssuingDistributionPoint(byte[] bArr) {
            this.issuingDistributionPoint = Arrays.clone(bArr);
        }

        public void setIssuingDistributionPointEnabled(boolean z) {
            this.issuingDistributionPointEnabled = z;
        }

        public void setMaxBaseCRLNumber(BigInteger bigInteger) {
            this.maxBaseCRLNumber = bigInteger;
        }
    }

    private static class SelectorClone extends X509CRLSelector {
        private final PKIXCRLStoreSelector selector;

        SelectorClone(PKIXCRLStoreSelector pKIXCRLStoreSelector) {
            this.selector = pKIXCRLStoreSelector;
            if (pKIXCRLStoreSelector.baseSelector instanceof X509CRLSelector) {
                X509CRLSelector x509CRLSelector = (X509CRLSelector) pKIXCRLStoreSelector.baseSelector;
                setCertificateChecking(x509CRLSelector.getCertificateChecking());
                setDateAndTime(x509CRLSelector.getDateAndTime());
                setIssuers(x509CRLSelector.getIssuers());
                setMinCRLNumber(x509CRLSelector.getMinCRL());
                setMaxCRLNumber(x509CRLSelector.getMaxCRL());
            }
        }

        public boolean match(CRL crl) {
            PKIXCRLStoreSelector pKIXCRLStoreSelector = this.selector;
            return pKIXCRLStoreSelector == null ? crl != null : pKIXCRLStoreSelector.match(crl);
        }
    }

    private PKIXCRLStoreSelector(Builder builder) {
        this.baseSelector = builder.baseSelector;
        this.deltaCRLIndicator = builder.deltaCRLIndicator;
        this.completeCRLEnabled = builder.completeCRLEnabled;
        this.maxBaseCRLNumber = builder.maxBaseCRLNumber;
        this.issuingDistributionPoint = builder.issuingDistributionPoint;
        this.issuingDistributionPointEnabled = builder.issuingDistributionPointEnabled;
    }

    public static Collection<? extends CRL> getCRLs(PKIXCRLStoreSelector pKIXCRLStoreSelector, CertStore certStore) throws CertStoreException {
        return certStore.getCRLs(new SelectorClone(pKIXCRLStoreSelector));
    }

    public Object clone() {
        return this;
    }

    public X509Certificate getCertificateChecking() {
        CRLSelector cRLSelector = this.baseSelector;
        return cRLSelector instanceof X509CRLSelector ? ((X509CRLSelector) cRLSelector).getCertificateChecking() : null;
    }

    public byte[] getIssuingDistributionPoint() {
        return Arrays.clone(this.issuingDistributionPoint);
    }

    public BigInteger getMaxBaseCRLNumber() {
        return this.maxBaseCRLNumber;
    }

    public boolean isCompleteCRLEnabled() {
        return this.completeCRLEnabled;
    }

    public boolean isDeltaCRLIndicatorEnabled() {
        return this.deltaCRLIndicator;
    }

    public boolean isIssuingDistributionPointEnabled() {
        return this.issuingDistributionPointEnabled;
    }

    public boolean match(java.security.cert.CRL r5) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r4 = this;
        r0 = r5 instanceof java.security.cert.X509CRL;
        if (r0 != 0) goto L_0x000b;
    L_0x0004:
        r0 = r4.baseSelector;
        r5 = r0.match(r5);
        return r5;
    L_0x000b:
        r0 = r5;
        r0 = (java.security.cert.X509CRL) r0;
        r1 = 0;
        r2 = 0;
        r3 = org.bouncycastle.asn1.x509.Extension.deltaCRLIndicator;	 Catch:{ Exception -> 0x0069 }
        r3 = r3.getId();	 Catch:{ Exception -> 0x0069 }
        r3 = r0.getExtensionValue(r3);	 Catch:{ Exception -> 0x0069 }
        if (r3 == 0) goto L_0x0028;	 Catch:{ Exception -> 0x0069 }
    L_0x001c:
        r1 = org.bouncycastle.asn1.ASN1OctetString.getInstance(r3);	 Catch:{ Exception -> 0x0069 }
        r1 = r1.getOctets();	 Catch:{ Exception -> 0x0069 }
        r1 = org.bouncycastle.asn1.ASN1Integer.getInstance(r1);	 Catch:{ Exception -> 0x0069 }
    L_0x0028:
        r3 = r4.isDeltaCRLIndicatorEnabled();
        if (r3 == 0) goto L_0x0031;
    L_0x002e:
        if (r1 != 0) goto L_0x0031;
    L_0x0030:
        return r2;
    L_0x0031:
        r3 = r4.isCompleteCRLEnabled();
        if (r3 == 0) goto L_0x003a;
    L_0x0037:
        if (r1 == 0) goto L_0x003a;
    L_0x0039:
        return r2;
    L_0x003a:
        if (r1 == 0) goto L_0x004e;
    L_0x003c:
        r3 = r4.maxBaseCRLNumber;
        if (r3 == 0) goto L_0x004e;
    L_0x0040:
        r1 = r1.getPositiveValue();
        r3 = r4.maxBaseCRLNumber;
        r1 = r1.compareTo(r3);
        r3 = 1;
        if (r1 != r3) goto L_0x004e;
    L_0x004d:
        return r2;
    L_0x004e:
        r1 = r4.issuingDistributionPointEnabled;
        if (r1 == 0) goto L_0x0004;
    L_0x0052:
        r1 = org.bouncycastle.asn1.x509.Extension.issuingDistributionPoint;
        r1 = r1.getId();
        r0 = r0.getExtensionValue(r1);
        r1 = r4.issuingDistributionPoint;
        if (r1 != 0) goto L_0x0063;
    L_0x0060:
        if (r0 == 0) goto L_0x0004;
    L_0x0062:
        return r2;
    L_0x0063:
        r0 = org.bouncycastle.util.Arrays.areEqual(r0, r1);
        if (r0 != 0) goto L_0x0004;
    L_0x0069:
        return r2;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.jcajce.PKIXCRLStoreSelector.match(java.security.cert.CRL):boolean");
    }
}
