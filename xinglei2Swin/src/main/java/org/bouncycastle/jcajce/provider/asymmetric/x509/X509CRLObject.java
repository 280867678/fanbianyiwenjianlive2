package org.bouncycastle.jcajce.provider.asymmetric.x509;

import java.security.cert.CRLException;
import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.ASN1Encoding;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.x509.CertificateList;
import org.bouncycastle.asn1.x509.Extension;
import org.bouncycastle.asn1.x509.IssuingDistributionPoint;
import org.bouncycastle.jcajce.util.JcaJceHelper;

class X509CRLObject extends X509CRLImpl {
    private final Object cacheLock = new Object();
    private volatile int hashValue;
    private volatile boolean hashValueSet;
    private X509CRLInternal internalCRLValue;

    X509CRLObject(JcaJceHelper jcaJceHelper, CertificateList certificateList) throws CRLException {
        super(jcaJceHelper, certificateList, createSigAlgName(certificateList), createSigAlgParams(certificateList), isIndirectCRL(certificateList));
    }

    private static String createSigAlgName(CertificateList certificateList) throws CRLException {
        try {
            return X509SignatureUtil.getSignatureName(certificateList.getSignatureAlgorithm());
        } catch (Exception e) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("CRL contents invalid: ");
            stringBuilder.append(e);
            throw new CRLException(stringBuilder.toString());
        }
    }

    private static byte[] createSigAlgParams(CertificateList certificateList) throws CRLException {
        try {
            ASN1Encodable parameters = certificateList.getSignatureAlgorithm().getParameters();
            return parameters == null ? null : parameters.toASN1Primitive().getEncoded(ASN1Encoding.DER);
        } catch (Exception e) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("CRL contents invalid: ");
            stringBuilder.append(e);
            throw new CRLException(stringBuilder.toString());
        }
    }

    private org.bouncycastle.jcajce.provider.asymmetric.x509.X509CRLInternal getInternalCRL() {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r8 = this;
        r0 = r8.cacheLock;
        monitor-enter(r0);
        r1 = r8.internalCRLValue;	 Catch:{ all -> 0x0034 }
        if (r1 == 0) goto L_0x000b;	 Catch:{ all -> 0x0034 }
    L_0x0007:
        r1 = r8.internalCRLValue;	 Catch:{ all -> 0x0034 }
        monitor-exit(r0);	 Catch:{ all -> 0x0034 }
        return r1;	 Catch:{ all -> 0x0034 }
    L_0x000b:
        monitor-exit(r0);	 Catch:{ all -> 0x0034 }
        r0 = r8.getEncoded();	 Catch:{ CRLException -> 0x0012 }
    L_0x0010:
        r7 = r0;
        goto L_0x0014;
    L_0x0012:
        r0 = 0;
        goto L_0x0010;
    L_0x0014:
        r0 = new org.bouncycastle.jcajce.provider.asymmetric.x509.X509CRLInternal;
        r2 = r8.bcHelper;
        r3 = r8.c;
        r4 = r8.sigAlgName;
        r5 = r8.sigAlgParams;
        r6 = r8.isIndirect;
        r1 = r0;
        r1.<init>(r2, r3, r4, r5, r6, r7);
        r1 = r8.cacheLock;
        monitor-enter(r1);
        r2 = r8.internalCRLValue;	 Catch:{ all -> 0x0031 }
        if (r2 != 0) goto L_0x002d;	 Catch:{ all -> 0x0031 }
    L_0x002b:
        r8.internalCRLValue = r0;	 Catch:{ all -> 0x0031 }
    L_0x002d:
        r0 = r8.internalCRLValue;	 Catch:{ all -> 0x0031 }
        monitor-exit(r1);	 Catch:{ all -> 0x0031 }
        return r0;	 Catch:{ all -> 0x0031 }
    L_0x0031:
        r0 = move-exception;	 Catch:{ all -> 0x0031 }
        monitor-exit(r1);	 Catch:{ all -> 0x0031 }
        throw r0;
    L_0x0034:
        r1 = move-exception;
        monitor-exit(r0);	 Catch:{ all -> 0x0034 }
        goto L_0x0038;
    L_0x0037:
        throw r1;
    L_0x0038:
        goto L_0x0037;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.jcajce.provider.asymmetric.x509.X509CRLObject.getInternalCRL():org.bouncycastle.jcajce.provider.asymmetric.x509.X509CRLInternal");
    }

    private static boolean isIndirectCRL(CertificateList certificateList) throws CRLException {
        try {
            Object extensionOctets = X509CRLImpl.getExtensionOctets(certificateList, Extension.issuingDistributionPoint.getId());
            return extensionOctets == null ? false : IssuingDistributionPoint.getInstance(extensionOctets).isIndirectCRL();
        } catch (Throwable e) {
            throw new ExtCRLException("Exception reading IssuingDistributionPoint", e);
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof X509CRLObject) {
            X509CRLObject x509CRLObject = (X509CRLObject) obj;
            if (this.hashValueSet && x509CRLObject.hashValueSet) {
                if (this.hashValue != x509CRLObject.hashValue) {
                    return false;
                }
            } else if (this.internalCRLValue == null || x509CRLObject.internalCRLValue == null) {
                ASN1Primitive signature = this.c.getSignature();
                if (!(signature == null || signature.equals(x509CRLObject.c.getSignature()))) {
                    return false;
                }
            }
        }
        return getInternalCRL().equals(obj);
    }

    public int hashCode() {
        if (!this.hashValueSet) {
            this.hashValue = getInternalCRL().hashCode();
            this.hashValueSet = true;
        }
        return this.hashValue;
    }
}
