package org.bouncycastle.jce.provider;

import java.io.IOException;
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
import java.security.cert.X509CRL;
import java.security.cert.X509CRLEntry;
import java.util.Collections;
import java.util.Date;
import java.util.Enumeration;
import java.util.HashSet;
import java.util.Set;
import org.bouncycastle.asn1.ASN1Encoding;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.ASN1OctetString;
import org.bouncycastle.asn1.x500.X500Name;
import org.bouncycastle.asn1.x509.CertificateList;
import org.bouncycastle.asn1.x509.Extension;
import org.bouncycastle.asn1.x509.Extensions;
import org.bouncycastle.asn1.x509.GeneralNames;
import org.bouncycastle.asn1.x509.IssuingDistributionPoint;
import org.bouncycastle.asn1.x509.TBSCertList.CRLEntry;
import org.bouncycastle.jce.X509Principal;

public class X509CRLObject extends X509CRL {
    private CertificateList c;
    private int hashCodeValue;
    private boolean isHashCodeSet = false;
    private boolean isIndirect;
    private String sigAlgName;
    private byte[] sigAlgParams;

    public X509CRLObject(CertificateList certificateList) throws CRLException {
        this.c = certificateList;
        try {
            this.sigAlgName = X509SignatureUtil.getSignatureName(certificateList.getSignatureAlgorithm());
            if (certificateList.getSignatureAlgorithm().getParameters() != null) {
                this.sigAlgParams = certificateList.getSignatureAlgorithm().getParameters().toASN1Primitive().getEncoded(ASN1Encoding.DER);
            } else {
                this.sigAlgParams = null;
            }
            this.isIndirect = isIndirectCRL(this);
        } catch (Exception e) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("CRL contents invalid: ");
            stringBuilder.append(e);
            throw new CRLException(stringBuilder.toString());
        }
    }

    private void doVerify(PublicKey publicKey, Signature signature) throws CRLException, NoSuchAlgorithmException, InvalidKeyException, SignatureException {
        if (this.c.getSignatureAlgorithm().equals(this.c.getTBSCertList().getSignature())) {
            signature.initVerify(publicKey);
            signature.update(getTBSCertList());
            if (!signature.verify(getSignature())) {
                throw new SignatureException("CRL does not verify with supplied public key.");
            }
            return;
        }
        throw new CRLException("Signature algorithm on CertificateList does not match TBSCertList.");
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

    public static boolean isIndirectCRL(X509CRL x509crl) throws CRLException {
        try {
            Object extensionValue = x509crl.getExtensionValue(Extension.issuingDistributionPoint.getId());
            return extensionValue != null && IssuingDistributionPoint.getInstance(ASN1OctetString.getInstance(extensionValue).getOctets()).isIndirectCRL();
        } catch (Throwable e) {
            throw new ExtCRLException("Exception reading IssuingDistributionPoint", e);
        }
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

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof X509CRL)) {
            return false;
        }
        if (!(obj instanceof X509CRLObject)) {
            return super.equals(obj);
        }
        X509CRLObject x509CRLObject = (X509CRLObject) obj;
        return (this.isHashCodeSet && x509CRLObject.isHashCodeSet && x509CRLObject.hashCodeValue != this.hashCodeValue) ? false : this.c.equals(x509CRLObject.c);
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
        Extensions extensions = this.c.getTBSCertList().getExtensions();
        if (extensions != null) {
            Extension extension = extensions.getExtension(new ASN1ObjectIdentifier(str));
            if (extension != null) {
                try {
                    return extension.getExtnValue().getEncoded();
                } catch (Exception e) {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("error parsing ");
                    stringBuilder.append(e.toString());
                    throw new IllegalStateException(stringBuilder.toString());
                }
            }
        }
        return null;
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
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.jce.provider.X509CRLObject.getIssuerX500Principal():javax.security.auth.x500.X500Principal");
    }

    public Date getNextUpdate() {
        return this.c.getNextUpdate() != null ? this.c.getNextUpdate().getDate() : null;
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
        Object obj = this.sigAlgParams;
        if (obj == null) {
            return null;
        }
        Object obj2 = new byte[obj.length];
        System.arraycopy(obj, 0, obj2, 0, obj2.length);
        return obj2;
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
        criticalExtensionOIDs.remove(RFC3280CertPathUtilities.ISSUING_DISTRIBUTION_POINT);
        criticalExtensionOIDs.remove(RFC3280CertPathUtilities.DELTA_CRL_INDICATOR);
        return criticalExtensionOIDs.isEmpty() ^ 1;
    }

    public int hashCode() {
        if (!this.isHashCodeSet) {
            this.isHashCodeSet = true;
            this.hashCodeValue = super.hashCode();
        }
        return this.hashCodeValue;
    }

    public boolean isRevoked(java.security.cert.Certificate r9) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r8 = this;
        r0 = r9.getType();
        r1 = "X.509";
        r0 = r0.equals(r1);
        if (r0 == 0) goto L_0x0095;
    L_0x000c:
        r0 = r8.c;
        r0 = r0.getRevokedCertificateEnumeration();
        r1 = r8.c;
        r1 = r1.getIssuer();
        r2 = 0;
        if (r0 == 0) goto L_0x0094;
    L_0x001b:
        r3 = r9;
        r3 = (java.security.cert.X509Certificate) r3;
        r4 = r3.getSerialNumber();
    L_0x0022:
        r5 = r0.hasMoreElements();
        if (r5 == 0) goto L_0x0094;
    L_0x0028:
        r5 = r0.nextElement();
        r5 = org.bouncycastle.asn1.x509.TBSCertList.CRLEntry.getInstance(r5);
        r6 = r8.isIndirect;
        if (r6 == 0) goto L_0x005c;
    L_0x0034:
        r6 = r5.hasExtensions();
        if (r6 == 0) goto L_0x005c;
    L_0x003a:
        r6 = r5.getExtensions();
        r7 = org.bouncycastle.asn1.x509.Extension.certificateIssuer;
        r6 = r6.getExtension(r7);
        if (r6 == 0) goto L_0x005c;
    L_0x0046:
        r1 = r6.getParsedValue();
        r1 = org.bouncycastle.asn1.x509.GeneralNames.getInstance(r1);
        r1 = r1.getNames();
        r1 = r1[r2];
        r1 = r1.getName();
        r1 = org.bouncycastle.asn1.x500.X500Name.getInstance(r1);
    L_0x005c:
        r5 = r5.getUserCertificate();
        r5 = r5.hasValue(r4);
        if (r5 == 0) goto L_0x0022;
    L_0x0066:
        r0 = r9 instanceof java.security.cert.X509Certificate;
        if (r0 == 0) goto L_0x0077;
    L_0x006a:
        r9 = r3.getIssuerX500Principal();
        r9 = r9.getEncoded();
        r9 = org.bouncycastle.asn1.x500.X500Name.getInstance(r9);
        goto L_0x0083;
    L_0x0077:
        r9 = r9.getEncoded();	 Catch:{ CertificateEncodingException -> 0x008c }
        r9 = org.bouncycastle.asn1.x509.Certificate.getInstance(r9);	 Catch:{ CertificateEncodingException -> 0x008c }
        r9 = r9.getIssuer();	 Catch:{ CertificateEncodingException -> 0x008c }
    L_0x0083:
        r9 = r1.equals(r9);
        if (r9 != 0) goto L_0x008a;
    L_0x0089:
        return r2;
    L_0x008a:
        r9 = 1;
        return r9;
    L_0x008c:
        r9 = new java.lang.RuntimeException;
        r0 = "Cannot process certificate";
        r9.<init>(r0);
        throw r9;
    L_0x0094:
        return r2;
    L_0x0095:
        r9 = new java.lang.RuntimeException;
        r0 = "X.509 CRL used with non X.509 Cert";
        r9.<init>(r0);
        goto L_0x009e;
    L_0x009d:
        throw r9;
    L_0x009e:
        goto L_0x009d;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.jce.provider.X509CRLObject.isRevoked(java.security.cert.Certificate):boolean");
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
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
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
        r4 = "            Signature: ";
        r1.append(r4);
        r4 = new java.lang.String;
        r5 = 20;
        r6 = 0;
        r6 = org.bouncycastle.util.encoders.Hex.encode(r3, r6, r5);
        r4.<init>(r6);
        r1.append(r4);
        r1.append(r2);
        r4 = 20;
    L_0x0073:
        r6 = r3.length;
        if (r4 >= r6) goto L_0x009d;
    L_0x0076:
        r6 = r3.length;
        r6 = r6 - r5;
        r7 = "                       ";
        r1.append(r7);
        if (r4 >= r6) goto L_0x0089;
    L_0x007f:
        r6 = new java.lang.String;
        r7 = org.bouncycastle.util.encoders.Hex.encode(r3, r4, r5);
        r6.<init>(r7);
        goto L_0x0094;
    L_0x0089:
        r6 = new java.lang.String;
        r7 = r3.length;
        r7 = r7 - r4;
        r7 = org.bouncycastle.util.encoders.Hex.encode(r3, r4, r7);
        r6.<init>(r7);
    L_0x0094:
        r1.append(r6);
        r1.append(r2);
        r4 = r4 + 20;
        goto L_0x0073;
    L_0x009d:
        r3 = r9.c;
        r3 = r3.getTBSCertList();
        r3 = r3.getExtensions();
        if (r3 == 0) goto L_0x0191;
    L_0x00a9:
        r4 = r3.oids();
        r5 = r4.hasMoreElements();
        if (r5 == 0) goto L_0x00bb;
    L_0x00b3:
        r5 = "           Extensions: ";
    L_0x00b5:
        r1.append(r5);
    L_0x00b8:
        r1.append(r2);
    L_0x00bb:
        r5 = r4.hasMoreElements();
        if (r5 == 0) goto L_0x0191;
    L_0x00c1:
        r5 = r4.nextElement();
        r5 = (org.bouncycastle.asn1.ASN1ObjectIdentifier) r5;
        r6 = r3.getExtension(r5);
        r7 = r6.getExtnValue();
        if (r7 == 0) goto L_0x00b8;
    L_0x00d1:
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
        r6 = org.bouncycastle.asn1.x509.Extension.cRLNumber;	 Catch:{ Exception -> 0x0183 }
        r6 = r5.equals(r6);	 Catch:{ Exception -> 0x0183 }
        if (r6 == 0) goto L_0x010f;	 Catch:{ Exception -> 0x0183 }
    L_0x00f7:
        r6 = new org.bouncycastle.asn1.x509.CRLNumber;	 Catch:{ Exception -> 0x0183 }
        r7 = r8.readObject();	 Catch:{ Exception -> 0x0183 }
        r7 = org.bouncycastle.asn1.ASN1Integer.getInstance(r7);	 Catch:{ Exception -> 0x0183 }
        r7 = r7.getPositiveValue();	 Catch:{ Exception -> 0x0183 }
        r6.<init>(r7);	 Catch:{ Exception -> 0x0183 }
    L_0x0108:
        r1.append(r6);	 Catch:{ Exception -> 0x0183 }
    L_0x010b:
        r1.append(r2);	 Catch:{ Exception -> 0x0183 }
        goto L_0x00bb;	 Catch:{ Exception -> 0x0183 }
    L_0x010f:
        r6 = org.bouncycastle.asn1.x509.Extension.deltaCRLIndicator;	 Catch:{ Exception -> 0x0183 }
        r6 = r5.equals(r6);	 Catch:{ Exception -> 0x0183 }
        if (r6 == 0) goto L_0x013d;	 Catch:{ Exception -> 0x0183 }
    L_0x0117:
        r6 = new java.lang.StringBuilder;	 Catch:{ Exception -> 0x0183 }
        r6.<init>();	 Catch:{ Exception -> 0x0183 }
        r7 = "Base CRL: ";	 Catch:{ Exception -> 0x0183 }
        r6.append(r7);	 Catch:{ Exception -> 0x0183 }
        r7 = new org.bouncycastle.asn1.x509.CRLNumber;	 Catch:{ Exception -> 0x0183 }
        r8 = r8.readObject();	 Catch:{ Exception -> 0x0183 }
        r8 = org.bouncycastle.asn1.ASN1Integer.getInstance(r8);	 Catch:{ Exception -> 0x0183 }
        r8 = r8.getPositiveValue();	 Catch:{ Exception -> 0x0183 }
        r7.<init>(r8);	 Catch:{ Exception -> 0x0183 }
        r6.append(r7);	 Catch:{ Exception -> 0x0183 }
        r6 = r6.toString();	 Catch:{ Exception -> 0x0183 }
    L_0x0139:
        r1.append(r6);	 Catch:{ Exception -> 0x0183 }
        goto L_0x010b;	 Catch:{ Exception -> 0x0183 }
    L_0x013d:
        r6 = org.bouncycastle.asn1.x509.Extension.issuingDistributionPoint;	 Catch:{ Exception -> 0x0183 }
        r6 = r5.equals(r6);	 Catch:{ Exception -> 0x0183 }
        if (r6 == 0) goto L_0x014e;	 Catch:{ Exception -> 0x0183 }
    L_0x0145:
        r6 = r8.readObject();	 Catch:{ Exception -> 0x0183 }
        r6 = org.bouncycastle.asn1.x509.IssuingDistributionPoint.getInstance(r6);	 Catch:{ Exception -> 0x0183 }
        goto L_0x0108;	 Catch:{ Exception -> 0x0183 }
    L_0x014e:
        r6 = org.bouncycastle.asn1.x509.Extension.cRLDistributionPoints;	 Catch:{ Exception -> 0x0183 }
        r6 = r5.equals(r6);	 Catch:{ Exception -> 0x0183 }
        if (r6 == 0) goto L_0x015f;	 Catch:{ Exception -> 0x0183 }
    L_0x0156:
        r6 = r8.readObject();	 Catch:{ Exception -> 0x0183 }
        r6 = org.bouncycastle.asn1.x509.CRLDistPoint.getInstance(r6);	 Catch:{ Exception -> 0x0183 }
        goto L_0x0108;	 Catch:{ Exception -> 0x0183 }
    L_0x015f:
        r6 = org.bouncycastle.asn1.x509.Extension.freshestCRL;	 Catch:{ Exception -> 0x0183 }
        r6 = r5.equals(r6);	 Catch:{ Exception -> 0x0183 }
        if (r6 == 0) goto L_0x0170;	 Catch:{ Exception -> 0x0183 }
    L_0x0167:
        r6 = r8.readObject();	 Catch:{ Exception -> 0x0183 }
        r6 = org.bouncycastle.asn1.x509.CRLDistPoint.getInstance(r6);	 Catch:{ Exception -> 0x0183 }
        goto L_0x0108;	 Catch:{ Exception -> 0x0183 }
    L_0x0170:
        r6 = r5.getId();	 Catch:{ Exception -> 0x0183 }
        r1.append(r6);	 Catch:{ Exception -> 0x0183 }
        r1.append(r0);	 Catch:{ Exception -> 0x0183 }
        r6 = r8.readObject();	 Catch:{ Exception -> 0x0183 }
        r6 = org.bouncycastle.asn1.util.ASN1Dump.dumpAsString(r6);	 Catch:{ Exception -> 0x0183 }
        goto L_0x0139;
    L_0x0183:
        r5 = r5.getId();
        r1.append(r5);
        r1.append(r0);
        r5 = "*****";
        goto L_0x00b5;
    L_0x0191:
        r0 = r9.getRevokedCertificates();
        if (r0 == 0) goto L_0x01ac;
    L_0x0197:
        r0 = r0.iterator();
    L_0x019b:
        r3 = r0.hasNext();
        if (r3 == 0) goto L_0x01ac;
    L_0x01a1:
        r3 = r0.next();
        r1.append(r3);
        r1.append(r2);
        goto L_0x019b;
    L_0x01ac:
        r0 = r1.toString();
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.jce.provider.X509CRLObject.toString():java.lang.String");
    }

    public void verify(java.security.PublicKey r3) throws java.security.cert.CRLException, java.security.NoSuchAlgorithmException, java.security.InvalidKeyException, java.security.NoSuchProviderException, java.security.SignatureException {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r2 = this;
        r0 = r2.getSigAlgName();	 Catch:{ Exception -> 0x000b }
        r1 = "BC";	 Catch:{ Exception -> 0x000b }
        r0 = java.security.Signature.getInstance(r0, r1);	 Catch:{ Exception -> 0x000b }
        goto L_0x0013;
    L_0x000b:
        r0 = r2.getSigAlgName();
        r0 = java.security.Signature.getInstance(r0);
    L_0x0013:
        r2.doVerify(r3, r0);
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.jce.provider.X509CRLObject.verify(java.security.PublicKey):void");
    }

    public void verify(PublicKey publicKey, String str) throws CRLException, NoSuchAlgorithmException, InvalidKeyException, NoSuchProviderException, SignatureException {
        doVerify(publicKey, str != null ? Signature.getInstance(getSigAlgName(), str) : Signature.getInstance(getSigAlgName()));
    }

    public void verify(PublicKey publicKey, Provider provider) throws CRLException, NoSuchAlgorithmException, InvalidKeyException, SignatureException {
        doVerify(publicKey, provider != null ? Signature.getInstance(getSigAlgName(), provider) : Signature.getInstance(getSigAlgName()));
    }
}
