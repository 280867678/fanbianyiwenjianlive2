package org.bouncycastle.jcajce.provider.asymmetric.x509;

import java.security.PublicKey;
import java.security.cert.CertificateExpiredException;
import java.security.cert.CertificateNotYetValidException;
import java.security.cert.CertificateParsingException;
import java.util.Date;
import java.util.Enumeration;
import javax.security.auth.x500.X500Principal;
import org.bouncycastle.asn1.ASN1BitString;
import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.ASN1Encoding;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.DERBitString;
import org.bouncycastle.asn1.x509.BasicConstraints;
import org.bouncycastle.asn1.x509.Certificate;
import org.bouncycastle.jcajce.provider.asymmetric.util.PKCS12BagAttributeCarrierImpl;
import org.bouncycastle.jcajce.util.JcaJceHelper;
import org.bouncycastle.jce.interfaces.PKCS12BagAttributeCarrier;

class X509CertificateObject extends X509CertificateImpl implements PKCS12BagAttributeCarrier {
    private PKCS12BagAttributeCarrier attrCarrier = new PKCS12BagAttributeCarrierImpl();
    private final Object cacheLock = new Object();
    private volatile int hashValue;
    private volatile boolean hashValueSet;
    private X509CertificateInternal internalCertificateValue;
    private X500Principal issuerValue;
    private PublicKey publicKeyValue;
    private X500Principal subjectValue;
    private long[] validityValues;

    X509CertificateObject(JcaJceHelper jcaJceHelper, Certificate certificate) throws CertificateParsingException {
        super(jcaJceHelper, certificate, createBasicConstraints(certificate), createKeyUsage(certificate), createSigAlgName(certificate), createSigAlgParams(certificate));
    }

    private static BasicConstraints createBasicConstraints(Certificate certificate) throws CertificateParsingException {
        try {
            byte[] extensionOctets = X509CertificateImpl.getExtensionOctets(certificate, "2.5.29.19");
            return extensionOctets == null ? null : BasicConstraints.getInstance(ASN1Primitive.fromByteArray(extensionOctets));
        } catch (Exception e) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("cannot construct BasicConstraints: ");
            stringBuilder.append(e);
            throw new CertificateParsingException(stringBuilder.toString());
        }
    }

    private static boolean[] createKeyUsage(Certificate certificate) throws CertificateParsingException {
        try {
            byte[] extensionOctets = X509CertificateImpl.getExtensionOctets(certificate, "2.5.29.15");
            if (extensionOctets == null) {
                return null;
            }
            ASN1BitString instance = DERBitString.getInstance(ASN1Primitive.fromByteArray(extensionOctets));
            byte[] bytes = instance.getBytes();
            int length = (bytes.length * 8) - instance.getPadBits();
            int i = 9;
            if (length >= 9) {
                i = length;
            }
            boolean[] zArr = new boolean[i];
            for (int i2 = 0; i2 != length; i2++) {
                zArr[i2] = (bytes[i2 / 8] & (128 >>> (i2 % 8))) != 0;
            }
            return zArr;
        } catch (Exception e) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("cannot construct KeyUsage: ");
            stringBuilder.append(e);
            throw new CertificateParsingException(stringBuilder.toString());
        }
    }

    private static String createSigAlgName(Certificate certificate) throws CertificateParsingException {
        try {
            return X509SignatureUtil.getSignatureName(certificate.getSignatureAlgorithm());
        } catch (Exception e) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("cannot construct SigAlgName: ");
            stringBuilder.append(e);
            throw new CertificateParsingException(stringBuilder.toString());
        }
    }

    private static byte[] createSigAlgParams(Certificate certificate) throws CertificateParsingException {
        try {
            ASN1Encodable parameters = certificate.getSignatureAlgorithm().getParameters();
            return parameters == null ? null : parameters.toASN1Primitive().getEncoded(ASN1Encoding.DER);
        } catch (Exception e) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("cannot construct SigAlgParams: ");
            stringBuilder.append(e);
            throw new CertificateParsingException(stringBuilder.toString());
        }
    }

    private org.bouncycastle.jcajce.provider.asymmetric.x509.X509CertificateInternal getInternalCertificate() {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r9 = this;
        r0 = r9.cacheLock;
        monitor-enter(r0);
        r1 = r9.internalCertificateValue;	 Catch:{ all -> 0x0036 }
        if (r1 == 0) goto L_0x000b;	 Catch:{ all -> 0x0036 }
    L_0x0007:
        r1 = r9.internalCertificateValue;	 Catch:{ all -> 0x0036 }
        monitor-exit(r0);	 Catch:{ all -> 0x0036 }
        return r1;	 Catch:{ all -> 0x0036 }
    L_0x000b:
        monitor-exit(r0);	 Catch:{ all -> 0x0036 }
        r0 = r9.getEncoded();	 Catch:{ CertificateEncodingException -> 0x0012 }
    L_0x0010:
        r8 = r0;
        goto L_0x0014;
    L_0x0012:
        r0 = 0;
        goto L_0x0010;
    L_0x0014:
        r0 = new org.bouncycastle.jcajce.provider.asymmetric.x509.X509CertificateInternal;
        r2 = r9.bcHelper;
        r3 = r9.c;
        r4 = r9.basicConstraints;
        r5 = r9.keyUsage;
        r6 = r9.sigAlgName;
        r7 = r9.sigAlgParams;
        r1 = r0;
        r1.<init>(r2, r3, r4, r5, r6, r7, r8);
        r1 = r9.cacheLock;
        monitor-enter(r1);
        r2 = r9.internalCertificateValue;	 Catch:{ all -> 0x0033 }
        if (r2 != 0) goto L_0x002f;	 Catch:{ all -> 0x0033 }
    L_0x002d:
        r9.internalCertificateValue = r0;	 Catch:{ all -> 0x0033 }
    L_0x002f:
        r0 = r9.internalCertificateValue;	 Catch:{ all -> 0x0033 }
        monitor-exit(r1);	 Catch:{ all -> 0x0033 }
        return r0;	 Catch:{ all -> 0x0033 }
    L_0x0033:
        r0 = move-exception;	 Catch:{ all -> 0x0033 }
        monitor-exit(r1);	 Catch:{ all -> 0x0033 }
        throw r0;
    L_0x0036:
        r1 = move-exception;
        monitor-exit(r0);	 Catch:{ all -> 0x0036 }
        goto L_0x003a;
    L_0x0039:
        throw r1;
    L_0x003a:
        goto L_0x0039;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.jcajce.provider.asymmetric.x509.X509CertificateObject.getInternalCertificate():org.bouncycastle.jcajce.provider.asymmetric.x509.X509CertificateInternal");
    }

    public void checkValidity(Date date) throws CertificateExpiredException, CertificateNotYetValidException {
        long time = date.getTime();
        long[] validityValues = getValidityValues();
        StringBuilder stringBuilder;
        if (time > validityValues[1]) {
            stringBuilder = new StringBuilder();
            stringBuilder.append("certificate expired on ");
            stringBuilder.append(this.c.getEndDate().getTime());
            throw new CertificateExpiredException(stringBuilder.toString());
        } else if (time < validityValues[0]) {
            stringBuilder = new StringBuilder();
            stringBuilder.append("certificate not valid till ");
            stringBuilder.append(this.c.getStartDate().getTime());
            throw new CertificateNotYetValidException(stringBuilder.toString());
        }
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof X509CertificateObject) {
            X509CertificateObject x509CertificateObject = (X509CertificateObject) obj;
            if (this.hashValueSet && x509CertificateObject.hashValueSet) {
                if (this.hashValue != x509CertificateObject.hashValue) {
                    return false;
                }
            } else if (this.internalCertificateValue == null || x509CertificateObject.internalCertificateValue == null) {
                ASN1Primitive signature = this.c.getSignature();
                if (!(signature == null || signature.equals(x509CertificateObject.c.getSignature()))) {
                    return false;
                }
            }
        }
        return getInternalCertificate().equals(obj);
    }

    public ASN1Encodable getBagAttribute(ASN1ObjectIdentifier aSN1ObjectIdentifier) {
        return this.attrCarrier.getBagAttribute(aSN1ObjectIdentifier);
    }

    public Enumeration getBagAttributeKeys() {
        return this.attrCarrier.getBagAttributeKeys();
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public javax.security.auth.x500.X500Principal getIssuerX500Principal() {
        /*
        r3 = this;
        r0 = r3.cacheLock;
        monitor-enter(r0);
        r1 = r3.issuerValue;	 Catch:{ all -> 0x0020 }
        if (r1 == 0) goto L_0x000b;
    L_0x0007:
        r1 = r3.issuerValue;	 Catch:{ all -> 0x0020 }
        monitor-exit(r0);	 Catch:{ all -> 0x0020 }
        return r1;
    L_0x000b:
        monitor-exit(r0);	 Catch:{ all -> 0x0020 }
        r0 = super.getIssuerX500Principal();
        r1 = r3.cacheLock;
        monitor-enter(r1);
        r2 = r3.issuerValue;	 Catch:{ all -> 0x001d }
        if (r2 != 0) goto L_0x0019;
    L_0x0017:
        r3.issuerValue = r0;	 Catch:{ all -> 0x001d }
    L_0x0019:
        r0 = r3.issuerValue;	 Catch:{ all -> 0x001d }
        monitor-exit(r1);	 Catch:{ all -> 0x001d }
        return r0;
    L_0x001d:
        r0 = move-exception;
        monitor-exit(r1);	 Catch:{ all -> 0x001d }
        throw r0;
    L_0x0020:
        r1 = move-exception;
        monitor-exit(r0);	 Catch:{ all -> 0x0020 }
        throw r1;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.jcajce.provider.asymmetric.x509.X509CertificateObject.getIssuerX500Principal():javax.security.auth.x500.X500Principal");
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.security.PublicKey getPublicKey() {
        /*
        r3 = this;
        r0 = r3.cacheLock;
        monitor-enter(r0);
        r1 = r3.publicKeyValue;	 Catch:{ all -> 0x0024 }
        if (r1 == 0) goto L_0x000b;
    L_0x0007:
        r1 = r3.publicKeyValue;	 Catch:{ all -> 0x0024 }
        monitor-exit(r0);	 Catch:{ all -> 0x0024 }
        return r1;
    L_0x000b:
        monitor-exit(r0);	 Catch:{ all -> 0x0024 }
        r0 = super.getPublicKey();
        if (r0 != 0) goto L_0x0014;
    L_0x0012:
        r0 = 0;
        return r0;
    L_0x0014:
        r1 = r3.cacheLock;
        monitor-enter(r1);
        r2 = r3.publicKeyValue;	 Catch:{ all -> 0x0021 }
        if (r2 != 0) goto L_0x001d;
    L_0x001b:
        r3.publicKeyValue = r0;	 Catch:{ all -> 0x0021 }
    L_0x001d:
        r0 = r3.publicKeyValue;	 Catch:{ all -> 0x0021 }
        monitor-exit(r1);	 Catch:{ all -> 0x0021 }
        return r0;
    L_0x0021:
        r0 = move-exception;
        monitor-exit(r1);	 Catch:{ all -> 0x0021 }
        throw r0;
    L_0x0024:
        r1 = move-exception;
        monitor-exit(r0);	 Catch:{ all -> 0x0024 }
        throw r1;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.jcajce.provider.asymmetric.x509.X509CertificateObject.getPublicKey():java.security.PublicKey");
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public javax.security.auth.x500.X500Principal getSubjectX500Principal() {
        /*
        r3 = this;
        r0 = r3.cacheLock;
        monitor-enter(r0);
        r1 = r3.subjectValue;	 Catch:{ all -> 0x0020 }
        if (r1 == 0) goto L_0x000b;
    L_0x0007:
        r1 = r3.subjectValue;	 Catch:{ all -> 0x0020 }
        monitor-exit(r0);	 Catch:{ all -> 0x0020 }
        return r1;
    L_0x000b:
        monitor-exit(r0);	 Catch:{ all -> 0x0020 }
        r0 = super.getSubjectX500Principal();
        r1 = r3.cacheLock;
        monitor-enter(r1);
        r2 = r3.subjectValue;	 Catch:{ all -> 0x001d }
        if (r2 != 0) goto L_0x0019;
    L_0x0017:
        r3.subjectValue = r0;	 Catch:{ all -> 0x001d }
    L_0x0019:
        r0 = r3.subjectValue;	 Catch:{ all -> 0x001d }
        monitor-exit(r1);	 Catch:{ all -> 0x001d }
        return r0;
    L_0x001d:
        r0 = move-exception;
        monitor-exit(r1);	 Catch:{ all -> 0x001d }
        throw r0;
    L_0x0020:
        r1 = move-exception;
        monitor-exit(r0);	 Catch:{ all -> 0x0020 }
        throw r1;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.jcajce.provider.asymmetric.x509.X509CertificateObject.getSubjectX500Principal():javax.security.auth.x500.X500Principal");
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public long[] getValidityValues() {
        /*
        r4 = this;
        r0 = r4.cacheLock;
        monitor-enter(r0);
        r1 = r4.validityValues;	 Catch:{ all -> 0x0035 }
        if (r1 == 0) goto L_0x000b;
    L_0x0007:
        r1 = r4.validityValues;	 Catch:{ all -> 0x0035 }
        monitor-exit(r0);	 Catch:{ all -> 0x0035 }
        return r1;
    L_0x000b:
        monitor-exit(r0);	 Catch:{ all -> 0x0035 }
        r0 = 2;
        r0 = new long[r0];
        r1 = 0;
        r2 = super.getNotBefore();
        r2 = r2.getTime();
        r0[r1] = r2;
        r1 = 1;
        r2 = super.getNotAfter();
        r2 = r2.getTime();
        r0[r1] = r2;
        r1 = r4.cacheLock;
        monitor-enter(r1);
        r2 = r4.validityValues;	 Catch:{ all -> 0x0032 }
        if (r2 != 0) goto L_0x002e;
    L_0x002c:
        r4.validityValues = r0;	 Catch:{ all -> 0x0032 }
    L_0x002e:
        r0 = r4.validityValues;	 Catch:{ all -> 0x0032 }
        monitor-exit(r1);	 Catch:{ all -> 0x0032 }
        return r0;
    L_0x0032:
        r0 = move-exception;
        monitor-exit(r1);	 Catch:{ all -> 0x0032 }
        throw r0;
    L_0x0035:
        r1 = move-exception;
        monitor-exit(r0);	 Catch:{ all -> 0x0035 }
        throw r1;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.jcajce.provider.asymmetric.x509.X509CertificateObject.getValidityValues():long[]");
    }

    public int hashCode() {
        if (!this.hashValueSet) {
            this.hashValue = getInternalCertificate().hashCode();
            this.hashValueSet = true;
        }
        return this.hashValue;
    }

    public int originalHashCode() {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r5 = this;
        r0 = 0;
        r1 = r5.getInternalCertificate();	 Catch:{ CertificateEncodingException -> 0x0017 }
        r1 = r1.getEncoded();	 Catch:{ CertificateEncodingException -> 0x0017 }
        r2 = 1;	 Catch:{ CertificateEncodingException -> 0x0017 }
        r3 = 0;	 Catch:{ CertificateEncodingException -> 0x0017 }
    L_0x000b:
        r4 = r1.length;	 Catch:{ CertificateEncodingException -> 0x0017 }
        if (r2 >= r4) goto L_0x0016;	 Catch:{ CertificateEncodingException -> 0x0017 }
    L_0x000e:
        r4 = r1[r2];	 Catch:{ CertificateEncodingException -> 0x0017 }
        r4 = r4 * r2;
        r3 = r3 + r4;
        r2 = r2 + 1;
        goto L_0x000b;
    L_0x0016:
        return r3;
    L_0x0017:
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.jcajce.provider.asymmetric.x509.X509CertificateObject.originalHashCode():int");
    }

    public void setBagAttribute(ASN1ObjectIdentifier aSN1ObjectIdentifier, ASN1Encodable aSN1Encodable) {
        this.attrCarrier.setBagAttribute(aSN1ObjectIdentifier, aSN1Encodable);
    }
}
