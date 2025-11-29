package org.bouncycastle.jcajce.provider.asymmetric.x509;

import java.io.BufferedOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.math.BigInteger;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.Principal;
import java.security.Provider;
import java.security.PublicKey;
import java.security.Signature;
import java.security.SignatureException;
import java.security.cert.CRLException;
import java.security.cert.Certificate;
import java.security.cert.CertificateEncodingException;
import java.security.cert.X509CRL;
import java.security.cert.X509CRLEntry;
import java.security.cert.X509Certificate;
import java.util.Collections;
import java.util.Date;
import java.util.Enumeration;
import java.util.HashSet;
import java.util.Set;
import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.ASN1Encoding;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.ASN1OctetString;
import org.bouncycastle.asn1.x500.X500Name;
import org.bouncycastle.asn1.x509.CertificateList;
import org.bouncycastle.asn1.x509.Extension;
import org.bouncycastle.asn1.x509.Extensions;
import org.bouncycastle.asn1.x509.GeneralNames;
import org.bouncycastle.asn1.x509.TBSCertList.CRLEntry;
import org.bouncycastle.asn1.x509.Time;
import org.bouncycastle.jcajce.io.OutputStreamFactory;
import org.bouncycastle.jcajce.util.JcaJceHelper;
import org.bouncycastle.jce.X509Principal;
import org.bouncycastle.util.Arrays;

abstract class X509CRLImpl extends X509CRL {
    protected JcaJceHelper bcHelper;
    protected CertificateList c;
    protected boolean isIndirect;
    protected String sigAlgName;
    protected byte[] sigAlgParams;

    X509CRLImpl(JcaJceHelper jcaJceHelper, CertificateList certificateList, String str, byte[] bArr, boolean z) {
        this.bcHelper = jcaJceHelper;
        this.c = certificateList;
        this.sigAlgName = str;
        this.sigAlgParams = bArr;
        this.isIndirect = z;
    }

    private void checkSignature(PublicKey publicKey, Signature signature, ASN1Encodable aSN1Encodable, byte[] bArr) throws NoSuchAlgorithmException, SignatureException, InvalidKeyException, CRLException {
        if (aSN1Encodable != null) {
            X509SignatureUtil.setSignatureParameters(signature, aSN1Encodable);
        }
        signature.initVerify(publicKey);
        try {
            OutputStream bufferedOutputStream = new BufferedOutputStream(OutputStreamFactory.createStream(signature), 512);
            this.c.getTBSCertList().encodeTo(bufferedOutputStream, ASN1Encoding.DER);
            bufferedOutputStream.close();
            if (!signature.verify(bArr)) {
                throw new SignatureException("CRL does not verify with supplied public key.");
            }
        } catch (IOException e) {
            throw new CRLException(e.toString());
        }
    }

    private void doVerify(java.security.PublicKey r12, org.bouncycastle.jcajce.provider.asymmetric.x509.SignatureCreator r13) throws java.security.cert.CRLException, java.security.NoSuchAlgorithmException, java.security.InvalidKeyException, java.security.SignatureException, java.security.NoSuchProviderException {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r11 = this;
        r0 = r11.c;
        r0 = r0.getSignatureAlgorithm();
        r1 = r11.c;
        r1 = r1.getTBSCertList();
        r1 = r1.getSignature();
        r0 = r0.equals(r1);
        if (r0 == 0) goto L_0x0143;
    L_0x0016:
        r0 = r12 instanceof org.bouncycastle.jcajce.CompositePublicKey;
        r1 = "no matching key found";
        r2 = 0;
        r3 = 1;
        r4 = 0;
        if (r0 == 0) goto L_0x009c;
    L_0x001f:
        r0 = r11.c;
        r0 = r0.getSignatureAlgorithm();
        r0 = org.bouncycastle.jcajce.provider.asymmetric.x509.X509SignatureUtil.isCompositeAlgorithm(r0);
        if (r0 == 0) goto L_0x009c;
    L_0x002b:
        r12 = (org.bouncycastle.jcajce.CompositePublicKey) r12;
        r12 = r12.getPublicKeys();
        r0 = r11.c;
        r0 = r0.getSignatureAlgorithm();
        r0 = r0.getParameters();
        r0 = org.bouncycastle.asn1.ASN1Sequence.getInstance(r0);
        r5 = r11.c;
        r5 = r5.getSignature();
        r5 = org.bouncycastle.asn1.DERBitString.getInstance(r5);
        r5 = r5.getBytes();
        r5 = org.bouncycastle.asn1.ASN1Sequence.getInstance(r5);
        r6 = 0;
    L_0x0052:
        r7 = r12.size();
        if (r4 == r7) goto L_0x0092;
    L_0x0058:
        r7 = r12.get(r4);
        if (r7 != 0) goto L_0x005f;
    L_0x005e:
        goto L_0x008e;
    L_0x005f:
        r7 = r0.getObjectAt(r4);
        r7 = org.bouncycastle.asn1.x509.AlgorithmIdentifier.getInstance(r7);
        r8 = org.bouncycastle.jcajce.provider.asymmetric.x509.X509SignatureUtil.getSignatureName(r7);
        r8 = r13.createSignature(r8);
        r9 = r12.get(r4);	 Catch:{ SignatureException -> 0x008b }
        r9 = (java.security.PublicKey) r9;	 Catch:{ SignatureException -> 0x008b }
        r7 = r7.getParameters();	 Catch:{ SignatureException -> 0x008b }
        r10 = r5.getObjectAt(r4);	 Catch:{ SignatureException -> 0x008b }
        r10 = org.bouncycastle.asn1.DERBitString.getInstance(r10);	 Catch:{ SignatureException -> 0x008b }
        r10 = r10.getBytes();	 Catch:{ SignatureException -> 0x008b }
        r11.checkSignature(r9, r8, r7, r10);	 Catch:{ SignatureException -> 0x008b }
        r7 = r2;
        r6 = 1;
        goto L_0x008c;
    L_0x008b:
        r7 = move-exception;
    L_0x008c:
        if (r7 != 0) goto L_0x0091;
    L_0x008e:
        r4 = r4 + 1;
        goto L_0x0052;
    L_0x0091:
        throw r7;
    L_0x0092:
        if (r6 == 0) goto L_0x0096;
    L_0x0094:
        goto L_0x0126;
    L_0x0096:
        r12 = new java.security.InvalidKeyException;
        r12.<init>(r1);
        throw r12;
    L_0x009c:
        r0 = r11.c;
        r0 = r0.getSignatureAlgorithm();
        r0 = org.bouncycastle.jcajce.provider.asymmetric.x509.X509SignatureUtil.isCompositeAlgorithm(r0);
        if (r0 == 0) goto L_0x0107;
    L_0x00a8:
        r0 = r11.c;
        r0 = r0.getSignatureAlgorithm();
        r0 = r0.getParameters();
        r0 = org.bouncycastle.asn1.ASN1Sequence.getInstance(r0);
        r5 = r11.c;
        r5 = r5.getSignature();
        r5 = org.bouncycastle.asn1.DERBitString.getInstance(r5);
        r5 = r5.getBytes();
        r5 = org.bouncycastle.asn1.ASN1Sequence.getInstance(r5);
        r6 = 0;
    L_0x00c9:
        r7 = r5.size();
        if (r4 == r7) goto L_0x00fe;
    L_0x00cf:
        r7 = r0.getObjectAt(r4);
        r7 = org.bouncycastle.asn1.x509.AlgorithmIdentifier.getInstance(r7);
        r8 = org.bouncycastle.jcajce.provider.asymmetric.x509.X509SignatureUtil.getSignatureName(r7);
        r8 = r13.createSignature(r8);	 Catch:{ InvalidKeyException -> 0x00f7, InvalidKeyException -> 0x00f7, SignatureException -> 0x00f5 }
        r7 = r7.getParameters();	 Catch:{ InvalidKeyException -> 0x00f7, InvalidKeyException -> 0x00f7, SignatureException -> 0x00f5 }
        r9 = r5.getObjectAt(r4);	 Catch:{ InvalidKeyException -> 0x00f7, InvalidKeyException -> 0x00f7, SignatureException -> 0x00f5 }
        r9 = org.bouncycastle.asn1.DERBitString.getInstance(r9);	 Catch:{ InvalidKeyException -> 0x00f7, InvalidKeyException -> 0x00f7, SignatureException -> 0x00f5 }
        r9 = r9.getBytes();	 Catch:{ InvalidKeyException -> 0x00f7, InvalidKeyException -> 0x00f7, SignatureException -> 0x00f5 }
        r11.checkSignature(r12, r8, r7, r9);	 Catch:{ InvalidKeyException -> 0x00f7, InvalidKeyException -> 0x00f7, SignatureException -> 0x00f5 }
        r7 = r2;
        r6 = 1;
        goto L_0x00f8;
    L_0x00f5:
        r7 = move-exception;
        goto L_0x00f8;
    L_0x00f7:
        r7 = r2;
    L_0x00f8:
        if (r7 != 0) goto L_0x00fd;
    L_0x00fa:
        r4 = r4 + 1;
        goto L_0x00c9;
    L_0x00fd:
        throw r7;
    L_0x00fe:
        if (r6 == 0) goto L_0x0101;
    L_0x0100:
        goto L_0x0126;
    L_0x0101:
        r12 = new java.security.InvalidKeyException;
        r12.<init>(r1);
        throw r12;
    L_0x0107:
        r0 = r11.getSigAlgName();
        r13 = r13.createSignature(r0);
        r0 = r11.sigAlgParams;
        if (r0 != 0) goto L_0x011b;
    L_0x0113:
        r0 = r11.getSignature();
        r11.checkSignature(r12, r13, r2, r0);
        goto L_0x0126;
    L_0x011b:
        r0 = org.bouncycastle.asn1.ASN1Primitive.fromByteArray(r0);	 Catch:{ IOException -> 0x0127 }
        r1 = r11.getSignature();	 Catch:{ IOException -> 0x0127 }
        r11.checkSignature(r12, r13, r0, r1);	 Catch:{ IOException -> 0x0127 }
    L_0x0126:
        return;
    L_0x0127:
        r12 = move-exception;
        r13 = new java.security.SignatureException;
        r0 = new java.lang.StringBuilder;
        r0.<init>();
        r1 = "cannot decode signature parameters: ";
        r0.append(r1);
        r12 = r12.getMessage();
        r0.append(r12);
        r12 = r0.toString();
        r13.<init>(r12);
        throw r13;
    L_0x0143:
        r12 = new java.security.cert.CRLException;
        r13 = "Signature algorithm on CertificateList does not match TBSCertList.";
        r12.<init>(r13);
        goto L_0x014c;
    L_0x014b:
        throw r12;
    L_0x014c:
        goto L_0x014b;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.jcajce.provider.asymmetric.x509.X509CRLImpl.doVerify(java.security.PublicKey, org.bouncycastle.jcajce.provider.asymmetric.x509.SignatureCreator):void");
    }

    private Set getExtensionOIDs(boolean z) {
        if (getVersion() == 2) {
            Extensions extensions = this.c.getTBSCertList().getExtensions();
            if (extensions != null) {
                Set hashSet = new HashSet();
                Enumeration oids = extensions.oids();
                while (oids.hasMoreElements()) {
                    ASN1ObjectIdentifier aSN1ObjectIdentifier = (ASN1ObjectIdentifier) oids.nextElement();
                    if (z == extensions.getExtension(aSN1ObjectIdentifier).isCritical()) {
                        hashSet.add(aSN1ObjectIdentifier.getId());
                    }
                }
                return hashSet;
            }
        }
        return null;
    }

    protected static byte[] getExtensionOctets(CertificateList certificateList, String str) {
        ASN1OctetString extensionValue = getExtensionValue(certificateList, str);
        return extensionValue != null ? extensionValue.getOctets() : null;
    }

    protected static ASN1OctetString getExtensionValue(CertificateList certificateList, String str) {
        Extensions extensions = certificateList.getTBSCertList().getExtensions();
        if (extensions != null) {
            Extension extension = extensions.getExtension(new ASN1ObjectIdentifier(str));
            if (extension != null) {
                return extension.getExtnValue();
            }
        }
        return null;
    }

    private Set loadCRLEntries() {
        Set hashSet = new HashSet();
        Enumeration revokedCertificateEnumeration = this.c.getRevokedCertificateEnumeration();
        X500Name x500Name = null;
        while (revokedCertificateEnumeration.hasMoreElements()) {
            CRLEntry cRLEntry = (CRLEntry) revokedCertificateEnumeration.nextElement();
            hashSet.add(new X509CRLEntryObject(cRLEntry, this.isIndirect, x500Name));
            if (this.isIndirect && cRLEntry.hasExtensions()) {
                Extension extension = cRLEntry.getExtensions().getExtension(Extension.certificateIssuer);
                if (extension != null) {
                    x500Name = X500Name.getInstance(GeneralNames.getInstance(extension.getParsedValue()).getNames()[0].getName());
                }
            }
        }
        return hashSet;
    }

    public Set getCriticalExtensionOIDs() {
        return getExtensionOIDs(true);
    }

    public byte[] getEncoded() throws CRLException {
        try {
            return this.c.getEncoded(ASN1Encoding.DER);
        } catch (IOException e) {
            throw new CRLException(e.toString());
        }
    }

    public byte[] getExtensionValue(String str) {
        ASN1Object extensionValue = getExtensionValue(this.c, str);
        if (extensionValue == null) {
            return null;
        }
        try {
            return extensionValue.getEncoded();
        } catch (Exception e) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("error parsing ");
            stringBuilder.append(e.toString());
            throw new IllegalStateException(stringBuilder.toString());
        }
    }

    public Principal getIssuerDN() {
        return new X509Principal(X500Name.getInstance(this.c.getIssuer().toASN1Primitive()));
    }

    public javax.security.auth.x500.X500Principal getIssuerX500Principal() {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r2 = this;
        r0 = new javax.security.auth.x500.X500Principal;	 Catch:{ IOException -> 0x0010 }
        r1 = r2.c;	 Catch:{ IOException -> 0x0010 }
        r1 = r1.getIssuer();	 Catch:{ IOException -> 0x0010 }
        r1 = r1.getEncoded();	 Catch:{ IOException -> 0x0010 }
        r0.<init>(r1);	 Catch:{ IOException -> 0x0010 }
        return r0;
    L_0x0010:
        r0 = new java.lang.IllegalStateException;
        r1 = "can't encode issuer DN";
        r0.<init>(r1);
        throw r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.jcajce.provider.asymmetric.x509.X509CRLImpl.getIssuerX500Principal():javax.security.auth.x500.X500Principal");
    }

    public Date getNextUpdate() {
        Time nextUpdate = this.c.getNextUpdate();
        return nextUpdate == null ? null : nextUpdate.getDate();
    }

    public Set getNonCriticalExtensionOIDs() {
        return getExtensionOIDs(false);
    }

    public X509CRLEntry getRevokedCertificate(BigInteger bigInteger) {
        Enumeration revokedCertificateEnumeration = this.c.getRevokedCertificateEnumeration();
        X500Name x500Name = null;
        while (revokedCertificateEnumeration.hasMoreElements()) {
            CRLEntry cRLEntry = (CRLEntry) revokedCertificateEnumeration.nextElement();
            if (cRLEntry.getUserCertificate().hasValue(bigInteger)) {
                return new X509CRLEntryObject(cRLEntry, this.isIndirect, x500Name);
            }
            if (this.isIndirect && cRLEntry.hasExtensions()) {
                Extension extension = cRLEntry.getExtensions().getExtension(Extension.certificateIssuer);
                if (extension != null) {
                    x500Name = X500Name.getInstance(GeneralNames.getInstance(extension.getParsedValue()).getNames()[0].getName());
                }
            }
        }
        return null;
    }

    public Set getRevokedCertificates() {
        Set loadCRLEntries = loadCRLEntries();
        return !loadCRLEntries.isEmpty() ? Collections.unmodifiableSet(loadCRLEntries) : null;
    }

    public String getSigAlgName() {
        return this.sigAlgName;
    }

    public String getSigAlgOID() {
        return this.c.getSignatureAlgorithm().getAlgorithm().getId();
    }

    public byte[] getSigAlgParams() {
        return Arrays.clone(this.sigAlgParams);
    }

    public byte[] getSignature() {
        return this.c.getSignature().getOctets();
    }

    public byte[] getTBSCertList() throws CRLException {
        try {
            return this.c.getTBSCertList().getEncoded(ASN1Encoding.DER);
        } catch (IOException e) {
            throw new CRLException(e.toString());
        }
    }

    public Date getThisUpdate() {
        return this.c.getThisUpdate().getDate();
    }

    public int getVersion() {
        return this.c.getVersionNumber();
    }

    public boolean hasUnsupportedCriticalExtension() {
        Set criticalExtensionOIDs = getCriticalExtensionOIDs();
        if (criticalExtensionOIDs == null) {
            return false;
        }
        criticalExtensionOIDs.remove(Extension.issuingDistributionPoint.getId());
        criticalExtensionOIDs.remove(Extension.deltaCRLIndicator.getId());
        return criticalExtensionOIDs.isEmpty() ^ 1;
    }

    public boolean isRevoked(Certificate certificate) {
        if (certificate.getType().equals("X.509")) {
            Enumeration revokedCertificateEnumeration = this.c.getRevokedCertificateEnumeration();
            X500Name issuer = this.c.getIssuer();
            if (revokedCertificateEnumeration.hasMoreElements()) {
                X509Certificate x509Certificate = (X509Certificate) certificate;
                BigInteger serialNumber = x509Certificate.getSerialNumber();
                while (revokedCertificateEnumeration.hasMoreElements()) {
                    CRLEntry instance = CRLEntry.getInstance(revokedCertificateEnumeration.nextElement());
                    if (this.isIndirect && instance.hasExtensions()) {
                        Extension extension = instance.getExtensions().getExtension(Extension.certificateIssuer);
                        if (extension != null) {
                            issuer = X500Name.getInstance(GeneralNames.getInstance(extension.getParsedValue()).getNames()[0].getName());
                        }
                    }
                    if (instance.getUserCertificate().hasValue(serialNumber)) {
                        Object instance2;
                        if (certificate instanceof X509Certificate) {
                            instance2 = X500Name.getInstance(x509Certificate.getIssuerX500Principal().getEncoded());
                        } else {
                            try {
                                instance2 = org.bouncycastle.asn1.x509.Certificate.getInstance(certificate.getEncoded()).getIssuer();
                            } catch (CertificateEncodingException e) {
                                StringBuilder stringBuilder = new StringBuilder();
                                stringBuilder.append("Cannot process certificate: ");
                                stringBuilder.append(e.getMessage());
                                throw new IllegalArgumentException(stringBuilder.toString());
                            }
                        }
                        return issuer.equals(instance2);
                    }
                }
            }
            return false;
        }
        throw new IllegalArgumentException("X.509 CRL used with non X.509 Cert");
    }

    public java.lang.String toString() {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:37)
	at jadx.core.utils.ErrorsCounter.methodError(ErrorsCounter.java:61)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:33)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r9 = this;
        r0 = " value = ";
        r1 = new java.lang.StringBuffer;
        r1.<init>();
        r2 = org.bouncycastle.util.Strings.lineSeparator();
        r3 = "              Version: ";
        r1.append(r3);
        r3 = r9.getVersion();
        r1.append(r3);
        r1.append(r2);
        r3 = "             IssuerDN: ";
        r1.append(r3);
        r3 = r9.getIssuerDN();
        r1.append(r3);
        r1.append(r2);
        r3 = "          This update: ";
        r1.append(r3);
        r3 = r9.getThisUpdate();
        r1.append(r3);
        r1.append(r2);
        r3 = "          Next update: ";
        r1.append(r3);
        r3 = r9.getNextUpdate();
        r1.append(r3);
        r1.append(r2);
        r3 = "  Signature Algorithm: ";
        r1.append(r3);
        r3 = r9.getSigAlgName();
        r1.append(r3);
        r1.append(r2);
        r3 = r9.getSignature();
        org.bouncycastle.jcajce.provider.asymmetric.x509.X509SignatureUtil.prettyPrintSignature(r3, r1, r2);
        r3 = r9.c;
        r3 = r3.getTBSCertList();
        r3 = r3.getExtensions();
        if (r3 == 0) goto L_0x0151;
    L_0x0069:
        r4 = r3.oids();
        r5 = r4.hasMoreElements();
        if (r5 == 0) goto L_0x007b;
    L_0x0073:
        r5 = "           Extensions: ";
    L_0x0075:
        r1.append(r5);
    L_0x0078:
        r1.append(r2);
    L_0x007b:
        r5 = r4.hasMoreElements();
        if (r5 == 0) goto L_0x0151;
    L_0x0081:
        r5 = r4.nextElement();
        r5 = (org.bouncycastle.asn1.ASN1ObjectIdentifier) r5;
        r6 = r3.getExtension(r5);
        r7 = r6.getExtnValue();
        if (r7 == 0) goto L_0x0078;
    L_0x0091:
        r7 = r6.getExtnValue();
        r7 = r7.getOctets();
        r8 = new org.bouncycastle.asn1.ASN1InputStream;
        r8.<init>(r7);
        r7 = "                       critical(";
        r1.append(r7);
        r6 = r6.isCritical();
        r1.append(r6);
        r6 = ") ";
        r1.append(r6);
        r6 = org.bouncycastle.asn1.x509.Extension.cRLNumber;	 Catch:{ Exception -> 0x0143 }
        r6 = r5.equals(r6);	 Catch:{ Exception -> 0x0143 }
        if (r6 == 0) goto L_0x00cf;	 Catch:{ Exception -> 0x0143 }
    L_0x00b7:
        r6 = new org.bouncycastle.asn1.x509.CRLNumber;	 Catch:{ Exception -> 0x0143 }
        r7 = r8.readObject();	 Catch:{ Exception -> 0x0143 }
        r7 = org.bouncycastle.asn1.ASN1Integer.getInstance(r7);	 Catch:{ Exception -> 0x0143 }
        r7 = r7.getPositiveValue();	 Catch:{ Exception -> 0x0143 }
        r6.<init>(r7);	 Catch:{ Exception -> 0x0143 }
    L_0x00c8:
        r1.append(r6);	 Catch:{ Exception -> 0x0143 }
    L_0x00cb:
        r1.append(r2);	 Catch:{ Exception -> 0x0143 }
        goto L_0x007b;	 Catch:{ Exception -> 0x0143 }
    L_0x00cf:
        r6 = org.bouncycastle.asn1.x509.Extension.deltaCRLIndicator;	 Catch:{ Exception -> 0x0143 }
        r6 = r5.equals(r6);	 Catch:{ Exception -> 0x0143 }
        if (r6 == 0) goto L_0x00fd;	 Catch:{ Exception -> 0x0143 }
    L_0x00d7:
        r6 = new java.lang.StringBuilder;	 Catch:{ Exception -> 0x0143 }
        r6.<init>();	 Catch:{ Exception -> 0x0143 }
        r7 = "Base CRL: ";	 Catch:{ Exception -> 0x0143 }
        r6.append(r7);	 Catch:{ Exception -> 0x0143 }
        r7 = new org.bouncycastle.asn1.x509.CRLNumber;	 Catch:{ Exception -> 0x0143 }
        r8 = r8.readObject();	 Catch:{ Exception -> 0x0143 }
        r8 = org.bouncycastle.asn1.ASN1Integer.getInstance(r8);	 Catch:{ Exception -> 0x0143 }
        r8 = r8.getPositiveValue();	 Catch:{ Exception -> 0x0143 }
        r7.<init>(r8);	 Catch:{ Exception -> 0x0143 }
        r6.append(r7);	 Catch:{ Exception -> 0x0143 }
        r6 = r6.toString();	 Catch:{ Exception -> 0x0143 }
    L_0x00f9:
        r1.append(r6);	 Catch:{ Exception -> 0x0143 }
        goto L_0x00cb;	 Catch:{ Exception -> 0x0143 }
    L_0x00fd:
        r6 = org.bouncycastle.asn1.x509.Extension.issuingDistributionPoint;	 Catch:{ Exception -> 0x0143 }
        r6 = r5.equals(r6);	 Catch:{ Exception -> 0x0143 }
        if (r6 == 0) goto L_0x010e;	 Catch:{ Exception -> 0x0143 }
    L_0x0105:
        r6 = r8.readObject();	 Catch:{ Exception -> 0x0143 }
        r6 = org.bouncycastle.asn1.x509.IssuingDistributionPoint.getInstance(r6);	 Catch:{ Exception -> 0x0143 }
        goto L_0x00c8;	 Catch:{ Exception -> 0x0143 }
    L_0x010e:
        r6 = org.bouncycastle.asn1.x509.Extension.cRLDistributionPoints;	 Catch:{ Exception -> 0x0143 }
        r6 = r5.equals(r6);	 Catch:{ Exception -> 0x0143 }
        if (r6 == 0) goto L_0x011f;	 Catch:{ Exception -> 0x0143 }
    L_0x0116:
        r6 = r8.readObject();	 Catch:{ Exception -> 0x0143 }
        r6 = org.bouncycastle.asn1.x509.CRLDistPoint.getInstance(r6);	 Catch:{ Exception -> 0x0143 }
        goto L_0x00c8;	 Catch:{ Exception -> 0x0143 }
    L_0x011f:
        r6 = org.bouncycastle.asn1.x509.Extension.freshestCRL;	 Catch:{ Exception -> 0x0143 }
        r6 = r5.equals(r6);	 Catch:{ Exception -> 0x0143 }
        if (r6 == 0) goto L_0x0130;	 Catch:{ Exception -> 0x0143 }
    L_0x0127:
        r6 = r8.readObject();	 Catch:{ Exception -> 0x0143 }
        r6 = org.bouncycastle.asn1.x509.CRLDistPoint.getInstance(r6);	 Catch:{ Exception -> 0x0143 }
        goto L_0x00c8;	 Catch:{ Exception -> 0x0143 }
    L_0x0130:
        r6 = r5.getId();	 Catch:{ Exception -> 0x0143 }
        r1.append(r6);	 Catch:{ Exception -> 0x0143 }
        r1.append(r0);	 Catch:{ Exception -> 0x0143 }
        r6 = r8.readObject();	 Catch:{ Exception -> 0x0143 }
        r6 = org.bouncycastle.asn1.util.ASN1Dump.dumpAsString(r6);	 Catch:{ Exception -> 0x0143 }
        goto L_0x00f9;
    L_0x0143:
        r5 = r5.getId();
        r1.append(r5);
        r1.append(r0);
        r5 = "*****";
        goto L_0x0075;
    L_0x0151:
        r0 = r9.getRevokedCertificates();
        if (r0 == 0) goto L_0x016c;
    L_0x0157:
        r0 = r0.iterator();
    L_0x015b:
        r3 = r0.hasNext();
        if (r3 == 0) goto L_0x016c;
    L_0x0161:
        r3 = r0.next();
        r1.append(r3);
        r1.append(r2);
        goto L_0x015b;
    L_0x016c:
        r0 = r1.toString();
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.jcajce.provider.asymmetric.x509.X509CRLImpl.toString():java.lang.String");
    }

    public void verify(PublicKey publicKey) throws CRLException, NoSuchAlgorithmException, InvalidKeyException, NoSuchProviderException, SignatureException {
        doVerify(publicKey, new SignatureCreator() {
            public java.security.Signature createSignature(java.lang.String r2) throws java.security.NoSuchAlgorithmException, java.security.NoSuchProviderException {
                /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
                /*
                r1 = this;
                r0 = org.bouncycastle.jcajce.provider.asymmetric.x509.X509CRLImpl.this;	 Catch:{ Exception -> 0x0009 }
                r0 = r0.bcHelper;	 Catch:{ Exception -> 0x0009 }
                r2 = r0.createSignature(r2);	 Catch:{ Exception -> 0x0009 }
                return r2;
            L_0x0009:
                r2 = java.security.Signature.getInstance(r2);
                return r2;
                */
                throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.jcajce.provider.asymmetric.x509.X509CRLImpl.1.createSignature(java.lang.String):java.security.Signature");
            }
        });
    }

    public void verify(PublicKey publicKey, final String str) throws CRLException, NoSuchAlgorithmException, InvalidKeyException, NoSuchProviderException, SignatureException {
        doVerify(publicKey, new SignatureCreator() {
            public Signature createSignature(String str) throws NoSuchAlgorithmException, NoSuchProviderException {
                String str2 = str;
                return str2 != null ? Signature.getInstance(str, str2) : Signature.getInstance(str);
            }
        });
    }

    public void verify(PublicKey publicKey, final Provider provider) throws CRLException, NoSuchAlgorithmException, InvalidKeyException, SignatureException {
        try {
            doVerify(publicKey, new SignatureCreator() {
                public Signature createSignature(String str) throws NoSuchAlgorithmException, NoSuchProviderException {
                    return provider != null ? Signature.getInstance(X509CRLImpl.this.getSigAlgName(), provider) : Signature.getInstance(X509CRLImpl.this.getSigAlgName());
                }
            });
        } catch (NoSuchProviderException e) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("provider issue: ");
            stringBuilder.append(e.getMessage());
            throw new NoSuchAlgorithmException(stringBuilder.toString());
        }
    }
}
