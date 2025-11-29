package org.bouncycastle.jce.provider;

import java.io.IOException;
import java.math.BigInteger;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.Principal;
import java.security.Provider;
import java.security.PublicKey;
import java.security.Security;
import java.security.Signature;
import java.security.SignatureException;
import java.security.cert.CertificateEncodingException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateExpiredException;
import java.security.cert.CertificateNotYetValidException;
import java.security.cert.CertificateParsingException;
import java.security.cert.X509Certificate;
import java.util.Collection;
import java.util.Date;
import java.util.Enumeration;
import java.util.HashSet;
import java.util.Set;
import org.bouncycastle.asn1.ASN1BitString;
import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.ASN1Encoding;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.DERBitString;
import org.bouncycastle.asn1.DERNull;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import org.bouncycastle.asn1.x509.BasicConstraints;
import org.bouncycastle.asn1.x509.Certificate;
import org.bouncycastle.asn1.x509.Extension;
import org.bouncycastle.asn1.x509.Extensions;
import org.bouncycastle.jcajce.provider.asymmetric.util.PKCS12BagAttributeCarrierImpl;
import org.bouncycastle.jce.X509Principal;
import org.bouncycastle.jce.interfaces.PKCS12BagAttributeCarrier;

public class X509CertificateObject extends X509Certificate implements PKCS12BagAttributeCarrier {
    private PKCS12BagAttributeCarrier attrCarrier = new PKCS12BagAttributeCarrierImpl();
    private BasicConstraints basicConstraints;
    private Certificate c;
    private int hashValue;
    private boolean hashValueSet;
    private boolean[] keyUsage;

    public X509CertificateObject(Certificate certificate) throws CertificateParsingException {
        StringBuilder stringBuilder;
        this.c = certificate;
        try {
            byte[] extensionBytes = getExtensionBytes("2.5.29.19");
            if (extensionBytes != null) {
                this.basicConstraints = BasicConstraints.getInstance(ASN1Primitive.fromByteArray(extensionBytes));
            }
            try {
                extensionBytes = getExtensionBytes("2.5.29.15");
                if (extensionBytes != null) {
                    ASN1BitString instance = DERBitString.getInstance(ASN1Primitive.fromByteArray(extensionBytes));
                    byte[] bytes = instance.getBytes();
                    int length = (bytes.length * 8) - instance.getPadBits();
                    int i = 9;
                    if (length >= 9) {
                        i = length;
                    }
                    this.keyUsage = new boolean[i];
                    for (int i2 = 0; i2 != length; i2++) {
                        this.keyUsage[i2] = (bytes[i2 / 8] & (128 >>> (i2 % 8))) != 0;
                    }
                    return;
                }
                this.keyUsage = null;
            } catch (Exception e) {
                stringBuilder = new StringBuilder();
                stringBuilder.append("cannot construct KeyUsage: ");
                stringBuilder.append(e);
                throw new CertificateParsingException(stringBuilder.toString());
            }
        } catch (Exception e2) {
            stringBuilder = new StringBuilder();
            stringBuilder.append("cannot construct BasicConstraints: ");
            stringBuilder.append(e2);
            throw new CertificateParsingException(stringBuilder.toString());
        }
    }

    private int calculateHashCode() {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r5 = this;
        r0 = 0;
        r1 = r5.getEncoded();	 Catch:{ CertificateEncodingException -> 0x0013 }
        r2 = 1;	 Catch:{ CertificateEncodingException -> 0x0013 }
        r3 = 0;	 Catch:{ CertificateEncodingException -> 0x0013 }
    L_0x0007:
        r4 = r1.length;	 Catch:{ CertificateEncodingException -> 0x0013 }
        if (r2 >= r4) goto L_0x0012;	 Catch:{ CertificateEncodingException -> 0x0013 }
    L_0x000a:
        r4 = r1[r2];	 Catch:{ CertificateEncodingException -> 0x0013 }
        r4 = r4 * r2;
        r3 = r3 + r4;
        r2 = r2 + 1;
        goto L_0x0007;
    L_0x0012:
        return r3;
    L_0x0013:
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.jce.provider.X509CertificateObject.calculateHashCode():int");
    }

    private void checkSignature(PublicKey publicKey, Signature signature) throws CertificateException, NoSuchAlgorithmException, SignatureException, InvalidKeyException {
        if (isAlgIdEqual(this.c.getSignatureAlgorithm(), this.c.getTBSCertificate().getSignature())) {
            X509SignatureUtil.setSignatureParameters(signature, this.c.getSignatureAlgorithm().getParameters());
            signature.initVerify(publicKey);
            signature.update(getTBSCertificate());
            if (!signature.verify(getSignature())) {
                throw new SignatureException("certificate does not verify with supplied key");
            }
            return;
        }
        throw new CertificateException("signature algorithm in TBS cert not same as outer cert");
    }

    private static java.util.Collection getAlternativeNames(byte[] r5) throws java.security.cert.CertificateParsingException {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = 0;
        if (r5 != 0) goto L_0x0004;
    L_0x0003:
        return r0;
    L_0x0004:
        r1 = new java.util.ArrayList;	 Catch:{ Exception -> 0x00ac }
        r1.<init>();	 Catch:{ Exception -> 0x00ac }
        r5 = org.bouncycastle.asn1.ASN1Sequence.getInstance(r5);	 Catch:{ Exception -> 0x00ac }
        r5 = r5.getObjects();	 Catch:{ Exception -> 0x00ac }
    L_0x0011:
        r2 = r5.hasMoreElements();	 Catch:{ Exception -> 0x00ac }
        if (r2 == 0) goto L_0x00a0;	 Catch:{ Exception -> 0x00ac }
    L_0x0017:
        r2 = r5.nextElement();	 Catch:{ Exception -> 0x00ac }
        r2 = org.bouncycastle.asn1.x509.GeneralName.getInstance(r2);	 Catch:{ Exception -> 0x00ac }
        r3 = new java.util.ArrayList;	 Catch:{ Exception -> 0x00ac }
        r3.<init>();	 Catch:{ Exception -> 0x00ac }
        r4 = r2.getTagNo();	 Catch:{ Exception -> 0x00ac }
        r4 = org.bouncycastle.util.Integers.valueOf(r4);	 Catch:{ Exception -> 0x00ac }
        r3.add(r4);	 Catch:{ Exception -> 0x00ac }
        r4 = r2.getTagNo();	 Catch:{ Exception -> 0x00ac }
        switch(r4) {
            case 0: goto L_0x0078;
            case 1: goto L_0x006d;
            case 2: goto L_0x006d;
            case 3: goto L_0x0078;
            case 4: goto L_0x005e;
            case 5: goto L_0x0078;
            case 6: goto L_0x006d;
            case 7: goto L_0x0049;
            case 8: goto L_0x0039;
            default: goto L_0x0036;
        };	 Catch:{ Exception -> 0x00ac }
    L_0x0036:
        r5 = new java.io.IOException;	 Catch:{ Exception -> 0x00ac }
        goto L_0x0087;	 Catch:{ Exception -> 0x00ac }
    L_0x0039:
        r2 = r2.getName();	 Catch:{ Exception -> 0x00ac }
        r2 = org.bouncycastle.asn1.ASN1ObjectIdentifier.getInstance(r2);	 Catch:{ Exception -> 0x00ac }
        r2 = r2.getId();	 Catch:{ Exception -> 0x00ac }
    L_0x0045:
        r3.add(r2);	 Catch:{ Exception -> 0x00ac }
        goto L_0x007f;	 Catch:{ Exception -> 0x00ac }
    L_0x0049:
        r2 = r2.getName();	 Catch:{ Exception -> 0x00ac }
        r2 = org.bouncycastle.asn1.ASN1OctetString.getInstance(r2);	 Catch:{ Exception -> 0x00ac }
        r2 = r2.getOctets();	 Catch:{ Exception -> 0x00ac }
        r2 = java.net.InetAddress.getByAddress(r2);	 Catch:{ UnknownHostException -> 0x0011 }
        r2 = r2.getHostAddress();	 Catch:{ UnknownHostException -> 0x0011 }
        goto L_0x0045;
    L_0x005e:
        r4 = org.bouncycastle.asn1.x500.style.RFC4519Style.INSTANCE;	 Catch:{ Exception -> 0x00ac }
        r2 = r2.getName();	 Catch:{ Exception -> 0x00ac }
        r2 = org.bouncycastle.asn1.x500.X500Name.getInstance(r4, r2);	 Catch:{ Exception -> 0x00ac }
        r2 = r2.toString();	 Catch:{ Exception -> 0x00ac }
        goto L_0x0045;	 Catch:{ Exception -> 0x00ac }
    L_0x006d:
        r2 = r2.getName();	 Catch:{ Exception -> 0x00ac }
        r2 = (org.bouncycastle.asn1.ASN1String) r2;	 Catch:{ Exception -> 0x00ac }
        r2 = r2.getString();	 Catch:{ Exception -> 0x00ac }
        goto L_0x0045;	 Catch:{ Exception -> 0x00ac }
    L_0x0078:
        r2 = r2.getEncoded();	 Catch:{ Exception -> 0x00ac }
        r3.add(r2);	 Catch:{ Exception -> 0x00ac }
    L_0x007f:
        r2 = java.util.Collections.unmodifiableList(r3);	 Catch:{ Exception -> 0x00ac }
        r1.add(r2);	 Catch:{ Exception -> 0x00ac }
        goto L_0x0011;	 Catch:{ Exception -> 0x00ac }
    L_0x0087:
        r0 = new java.lang.StringBuilder;	 Catch:{ Exception -> 0x00ac }
        r0.<init>();	 Catch:{ Exception -> 0x00ac }
        r1 = "Bad tag number: ";	 Catch:{ Exception -> 0x00ac }
        r0.append(r1);	 Catch:{ Exception -> 0x00ac }
        r1 = r2.getTagNo();	 Catch:{ Exception -> 0x00ac }
        r0.append(r1);	 Catch:{ Exception -> 0x00ac }
        r0 = r0.toString();	 Catch:{ Exception -> 0x00ac }
        r5.<init>(r0);	 Catch:{ Exception -> 0x00ac }
        throw r5;	 Catch:{ Exception -> 0x00ac }
    L_0x00a0:
        r5 = r1.size();	 Catch:{ Exception -> 0x00ac }
        if (r5 != 0) goto L_0x00a7;	 Catch:{ Exception -> 0x00ac }
    L_0x00a6:
        return r0;	 Catch:{ Exception -> 0x00ac }
    L_0x00a7:
        r5 = java.util.Collections.unmodifiableCollection(r1);	 Catch:{ Exception -> 0x00ac }
        return r5;
    L_0x00ac:
        r5 = move-exception;
        r0 = new java.security.cert.CertificateParsingException;
        r5 = r5.getMessage();
        r0.<init>(r5);
        goto L_0x00b8;
    L_0x00b7:
        throw r0;
    L_0x00b8:
        goto L_0x00b7;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.jce.provider.X509CertificateObject.getAlternativeNames(byte[]):java.util.Collection");
    }

    private byte[] getExtensionBytes(String str) {
        Extensions extensions = this.c.getTBSCertificate().getExtensions();
        if (extensions != null) {
            Extension extension = extensions.getExtension(new ASN1ObjectIdentifier(str));
            if (extension != null) {
                return extension.getExtnValue().getOctets();
            }
        }
        return null;
    }

    private boolean isAlgIdEqual(AlgorithmIdentifier algorithmIdentifier, AlgorithmIdentifier algorithmIdentifier2) {
        return !algorithmIdentifier.getAlgorithm().equals(algorithmIdentifier2.getAlgorithm()) ? false : algorithmIdentifier.getParameters() == null ? algorithmIdentifier2.getParameters() == null || algorithmIdentifier2.getParameters().equals(DERNull.INSTANCE) : algorithmIdentifier2.getParameters() == null ? algorithmIdentifier.getParameters() == null || algorithmIdentifier.getParameters().equals(DERNull.INSTANCE) : algorithmIdentifier.getParameters().equals(algorithmIdentifier2.getParameters());
    }

    public void checkValidity() throws CertificateExpiredException, CertificateNotYetValidException {
        checkValidity(new Date());
    }

    public void checkValidity(Date date) throws CertificateExpiredException, CertificateNotYetValidException {
        StringBuilder stringBuilder;
        if (date.getTime() > getNotAfter().getTime()) {
            stringBuilder = new StringBuilder();
            stringBuilder.append("certificate expired on ");
            stringBuilder.append(this.c.getEndDate().getTime());
            throw new CertificateExpiredException(stringBuilder.toString());
        } else if (date.getTime() < getNotBefore().getTime()) {
            stringBuilder = new StringBuilder();
            stringBuilder.append("certificate not valid till ");
            stringBuilder.append(this.c.getStartDate().getTime());
            throw new CertificateNotYetValidException(stringBuilder.toString());
        }
    }

    public boolean equals(java.lang.Object r3) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r2 = this;
        if (r3 != r2) goto L_0x0004;
    L_0x0002:
        r3 = 1;
        return r3;
    L_0x0004:
        r0 = r3 instanceof java.security.cert.Certificate;
        r1 = 0;
        if (r0 != 0) goto L_0x000a;
    L_0x0009:
        return r1;
    L_0x000a:
        r3 = (java.security.cert.Certificate) r3;
        r0 = r2.getEncoded();	 Catch:{ CertificateEncodingException -> 0x0019 }
        r3 = r3.getEncoded();	 Catch:{ CertificateEncodingException -> 0x0019 }
        r3 = org.bouncycastle.util.Arrays.areEqual(r0, r3);	 Catch:{ CertificateEncodingException -> 0x0019 }
        return r3;
    L_0x0019:
        return r1;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.jce.provider.X509CertificateObject.equals(java.lang.Object):boolean");
    }

    public ASN1Encodable getBagAttribute(ASN1ObjectIdentifier aSN1ObjectIdentifier) {
        return this.attrCarrier.getBagAttribute(aSN1ObjectIdentifier);
    }

    public Enumeration getBagAttributeKeys() {
        return this.attrCarrier.getBagAttributeKeys();
    }

    public int getBasicConstraints() {
        BasicConstraints basicConstraints = this.basicConstraints;
        return (basicConstraints == null || !basicConstraints.isCA()) ? -1 : this.basicConstraints.getPathLenConstraint() == null ? Integer.MAX_VALUE : this.basicConstraints.getPathLenConstraint().intValue();
    }

    public Set getCriticalExtensionOIDs() {
        if (getVersion() == 3) {
            Set hashSet = new HashSet();
            Extensions extensions = this.c.getTBSCertificate().getExtensions();
            if (extensions != null) {
                Enumeration oids = extensions.oids();
                while (oids.hasMoreElements()) {
                    ASN1ObjectIdentifier aSN1ObjectIdentifier = (ASN1ObjectIdentifier) oids.nextElement();
                    if (extensions.getExtension(aSN1ObjectIdentifier).isCritical()) {
                        hashSet.add(aSN1ObjectIdentifier.getId());
                    }
                }
                return hashSet;
            }
        }
        return null;
    }

    public byte[] getEncoded() throws CertificateEncodingException {
        try {
            return this.c.getEncoded(ASN1Encoding.DER);
        } catch (IOException e) {
            throw new CertificateEncodingException(e.toString());
        }
    }

    public java.util.List getExtendedKeyUsage() throws java.security.cert.CertificateParsingException {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r4 = this;
        r0 = "2.5.29.37";
        r0 = r4.getExtensionBytes(r0);
        if (r0 == 0) goto L_0x003c;
    L_0x0008:
        r1 = new org.bouncycastle.asn1.ASN1InputStream;	 Catch:{ Exception -> 0x0034 }
        r1.<init>(r0);	 Catch:{ Exception -> 0x0034 }
        r0 = r1.readObject();	 Catch:{ Exception -> 0x0034 }
        r0 = (org.bouncycastle.asn1.ASN1Sequence) r0;	 Catch:{ Exception -> 0x0034 }
        r1 = new java.util.ArrayList;	 Catch:{ Exception -> 0x0034 }
        r1.<init>();	 Catch:{ Exception -> 0x0034 }
        r2 = 0;	 Catch:{ Exception -> 0x0034 }
    L_0x0019:
        r3 = r0.size();	 Catch:{ Exception -> 0x0034 }
        if (r2 == r3) goto L_0x002f;	 Catch:{ Exception -> 0x0034 }
    L_0x001f:
        r3 = r0.getObjectAt(r2);	 Catch:{ Exception -> 0x0034 }
        r3 = (org.bouncycastle.asn1.ASN1ObjectIdentifier) r3;	 Catch:{ Exception -> 0x0034 }
        r3 = r3.getId();	 Catch:{ Exception -> 0x0034 }
        r1.add(r3);	 Catch:{ Exception -> 0x0034 }
        r2 = r2 + 1;	 Catch:{ Exception -> 0x0034 }
        goto L_0x0019;	 Catch:{ Exception -> 0x0034 }
    L_0x002f:
        r0 = java.util.Collections.unmodifiableList(r1);	 Catch:{ Exception -> 0x0034 }
        return r0;
    L_0x0034:
        r0 = new java.security.cert.CertificateParsingException;
        r1 = "error processing extended key usage extension";
        r0.<init>(r1);
        throw r0;
    L_0x003c:
        r0 = 0;
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.jce.provider.X509CertificateObject.getExtendedKeyUsage():java.util.List");
    }

    public byte[] getExtensionValue(String str) {
        Extensions extensions = this.c.getTBSCertificate().getExtensions();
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

    public Collection getIssuerAlternativeNames() throws CertificateParsingException {
        return getAlternativeNames(getExtensionBytes(Extension.issuerAlternativeName.getId()));
    }

    public Principal getIssuerDN() {
        return new X509Principal(this.c.getIssuer());
    }

    public boolean[] getIssuerUniqueID() {
        ASN1BitString issuerUniqueId = this.c.getTBSCertificate().getIssuerUniqueId();
        if (issuerUniqueId == null) {
            return null;
        }
        byte[] bytes = issuerUniqueId.getBytes();
        boolean[] zArr = new boolean[((bytes.length * 8) - issuerUniqueId.getPadBits())];
        for (int i = 0; i != zArr.length; i++) {
            zArr[i] = (bytes[i / 8] & (128 >>> (i % 8))) != 0;
        }
        return zArr;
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
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.jce.provider.X509CertificateObject.getIssuerX500Principal():javax.security.auth.x500.X500Principal");
    }

    public boolean[] getKeyUsage() {
        return this.keyUsage;
    }

    public Set getNonCriticalExtensionOIDs() {
        if (getVersion() == 3) {
            Set hashSet = new HashSet();
            Extensions extensions = this.c.getTBSCertificate().getExtensions();
            if (extensions != null) {
                Enumeration oids = extensions.oids();
                while (oids.hasMoreElements()) {
                    ASN1ObjectIdentifier aSN1ObjectIdentifier = (ASN1ObjectIdentifier) oids.nextElement();
                    if (!extensions.getExtension(aSN1ObjectIdentifier).isCritical()) {
                        hashSet.add(aSN1ObjectIdentifier.getId());
                    }
                }
                return hashSet;
            }
        }
        return null;
    }

    public Date getNotAfter() {
        return this.c.getEndDate().getDate();
    }

    public Date getNotBefore() {
        return this.c.getStartDate().getDate();
    }

    public java.security.PublicKey getPublicKey() {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r1 = this;
        r0 = r1.c;	 Catch:{ IOException -> 0x000b }
        r0 = r0.getSubjectPublicKeyInfo();	 Catch:{ IOException -> 0x000b }
        r0 = org.bouncycastle.jce.provider.BouncyCastleProvider.getPublicKey(r0);	 Catch:{ IOException -> 0x000b }
        return r0;
    L_0x000b:
        r0 = 0;
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.jce.provider.X509CertificateObject.getPublicKey():java.security.PublicKey");
    }

    public BigInteger getSerialNumber() {
        return this.c.getSerialNumber().getValue();
    }

    public String getSigAlgName() {
        Provider provider = Security.getProvider(BouncyCastleProvider.PROVIDER_NAME);
        String str = "Alg.Alias.Signature.";
        if (provider != null) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(str);
            stringBuilder.append(getSigAlgOID());
            String property = provider.getProperty(stringBuilder.toString());
            if (property != null) {
                return property;
            }
        }
        Provider[] providers = Security.getProviders();
        for (int i = 0; i != providers.length; i++) {
            Provider provider2 = providers[i];
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append(str);
            stringBuilder2.append(getSigAlgOID());
            String property2 = provider2.getProperty(stringBuilder2.toString());
            if (property2 != null) {
                return property2;
            }
        }
        return getSigAlgOID();
    }

    public String getSigAlgOID() {
        return this.c.getSignatureAlgorithm().getAlgorithm().getId();
    }

    public byte[] getSigAlgParams() {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r3 = this;
        r0 = r3.c;
        r0 = r0.getSignatureAlgorithm();
        r0 = r0.getParameters();
        r1 = 0;
        if (r0 == 0) goto L_0x0022;
    L_0x000d:
        r0 = r3.c;	 Catch:{ IOException -> 0x0022 }
        r0 = r0.getSignatureAlgorithm();	 Catch:{ IOException -> 0x0022 }
        r0 = r0.getParameters();	 Catch:{ IOException -> 0x0022 }
        r0 = r0.toASN1Primitive();	 Catch:{ IOException -> 0x0022 }
        r2 = "DER";	 Catch:{ IOException -> 0x0022 }
        r0 = r0.getEncoded(r2);	 Catch:{ IOException -> 0x0022 }
        return r0;
    L_0x0022:
        return r1;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.jce.provider.X509CertificateObject.getSigAlgParams():byte[]");
    }

    public byte[] getSignature() {
        return this.c.getSignature().getOctets();
    }

    public Collection getSubjectAlternativeNames() throws CertificateParsingException {
        return getAlternativeNames(getExtensionBytes(Extension.subjectAlternativeName.getId()));
    }

    public Principal getSubjectDN() {
        return new X509Principal(this.c.getSubject());
    }

    public boolean[] getSubjectUniqueID() {
        ASN1BitString subjectUniqueId = this.c.getTBSCertificate().getSubjectUniqueId();
        if (subjectUniqueId == null) {
            return null;
        }
        byte[] bytes = subjectUniqueId.getBytes();
        boolean[] zArr = new boolean[((bytes.length * 8) - subjectUniqueId.getPadBits())];
        for (int i = 0; i != zArr.length; i++) {
            zArr[i] = (bytes[i / 8] & (128 >>> (i % 8))) != 0;
        }
        return zArr;
    }

    public javax.security.auth.x500.X500Principal getSubjectX500Principal() {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r2 = this;
        r0 = new javax.security.auth.x500.X500Principal;	 Catch:{ IOException -> 0x0010 }
        r1 = r2.c;	 Catch:{ IOException -> 0x0010 }
        r1 = r1.getSubject();	 Catch:{ IOException -> 0x0010 }
        r1 = r1.getEncoded();	 Catch:{ IOException -> 0x0010 }
        r0.<init>(r1);	 Catch:{ IOException -> 0x0010 }
        return r0;
    L_0x0010:
        r0 = new java.lang.IllegalStateException;
        r1 = "can't encode issuer DN";
        r0.<init>(r1);
        throw r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.jce.provider.X509CertificateObject.getSubjectX500Principal():javax.security.auth.x500.X500Principal");
    }

    public byte[] getTBSCertificate() throws CertificateEncodingException {
        try {
            return this.c.getTBSCertificate().getEncoded(ASN1Encoding.DER);
        } catch (IOException e) {
            throw new CertificateEncodingException(e.toString());
        }
    }

    public int getVersion() {
        return this.c.getVersionNumber();
    }

    public boolean hasUnsupportedCriticalExtension() {
        if (getVersion() == 3) {
            Extensions extensions = this.c.getTBSCertificate().getExtensions();
            if (extensions != null) {
                Enumeration oids = extensions.oids();
                while (oids.hasMoreElements()) {
                    ASN1ObjectIdentifier aSN1ObjectIdentifier = (ASN1ObjectIdentifier) oids.nextElement();
                    String id = aSN1ObjectIdentifier.getId();
                    if (!(id.equals(RFC3280CertPathUtilities.KEY_USAGE) || id.equals(RFC3280CertPathUtilities.CERTIFICATE_POLICIES) || id.equals(RFC3280CertPathUtilities.POLICY_MAPPINGS) || id.equals(RFC3280CertPathUtilities.INHIBIT_ANY_POLICY) || id.equals(RFC3280CertPathUtilities.CRL_DISTRIBUTION_POINTS) || id.equals(RFC3280CertPathUtilities.ISSUING_DISTRIBUTION_POINT) || id.equals(RFC3280CertPathUtilities.DELTA_CRL_INDICATOR) || id.equals(RFC3280CertPathUtilities.POLICY_CONSTRAINTS) || id.equals(RFC3280CertPathUtilities.BASIC_CONSTRAINTS) || id.equals(RFC3280CertPathUtilities.SUBJECT_ALTERNATIVE_NAME))) {
                        if (!id.equals(RFC3280CertPathUtilities.NAME_CONSTRAINTS)) {
                            if (extensions.getExtension(aSN1ObjectIdentifier).isCritical()) {
                                return true;
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    public synchronized int hashCode() {
        if (!this.hashValueSet) {
            this.hashValue = calculateHashCode();
            this.hashValueSet = true;
        }
        return this.hashValue;
    }

    public void setBagAttribute(ASN1ObjectIdentifier aSN1ObjectIdentifier, ASN1Encodable aSN1Encodable) {
        this.attrCarrier.setBagAttribute(aSN1ObjectIdentifier, aSN1Encodable);
    }

    public java.lang.String toString() {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r9 = this;
        r0 = " value = ";
        r1 = new java.lang.StringBuffer;
        r1.<init>();
        r2 = org.bouncycastle.util.Strings.lineSeparator();
        r3 = "  [0]         Version: ";
        r1.append(r3);
        r3 = r9.getVersion();
        r1.append(r3);
        r1.append(r2);
        r3 = "         SerialNumber: ";
        r1.append(r3);
        r3 = r9.getSerialNumber();
        r1.append(r3);
        r1.append(r2);
        r3 = "             IssuerDN: ";
        r1.append(r3);
        r3 = r9.getIssuerDN();
        r1.append(r3);
        r1.append(r2);
        r3 = "           Start Date: ";
        r1.append(r3);
        r3 = r9.getNotBefore();
        r1.append(r3);
        r1.append(r2);
        r3 = "           Final Date: ";
        r1.append(r3);
        r3 = r9.getNotAfter();
        r1.append(r3);
        r1.append(r2);
        r3 = "            SubjectDN: ";
        r1.append(r3);
        r3 = r9.getSubjectDN();
        r1.append(r3);
        r1.append(r2);
        r3 = "           Public Key: ";
        r1.append(r3);
        r3 = r9.getPublicKey();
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
    L_0x00a0:
        r6 = r3.length;
        if (r4 >= r6) goto L_0x00ca;
    L_0x00a3:
        r6 = r3.length;
        r6 = r6 - r5;
        r7 = "                       ";
        r1.append(r7);
        if (r4 >= r6) goto L_0x00b6;
    L_0x00ac:
        r6 = new java.lang.String;
        r7 = org.bouncycastle.util.encoders.Hex.encode(r3, r4, r5);
        r6.<init>(r7);
        goto L_0x00c1;
    L_0x00b6:
        r6 = new java.lang.String;
        r7 = r3.length;
        r7 = r7 - r4;
        r7 = org.bouncycastle.util.encoders.Hex.encode(r3, r4, r7);
        r6.<init>(r7);
    L_0x00c1:
        r1.append(r6);
        r1.append(r2);
        r4 = r4 + 20;
        goto L_0x00a0;
    L_0x00ca:
        r3 = r9.c;
        r3 = r3.getTBSCertificate();
        r3 = r3.getExtensions();
        if (r3 == 0) goto L_0x01a7;
    L_0x00d6:
        r4 = r3.oids();
        r5 = r4.hasMoreElements();
        if (r5 == 0) goto L_0x00e5;
    L_0x00e0:
        r5 = "       Extensions: \n";
        r1.append(r5);
    L_0x00e5:
        r5 = r4.hasMoreElements();
        if (r5 == 0) goto L_0x01a7;
    L_0x00eb:
        r5 = r4.nextElement();
        r5 = (org.bouncycastle.asn1.ASN1ObjectIdentifier) r5;
        r6 = r3.getExtension(r5);
        r7 = r6.getExtnValue();
        if (r7 == 0) goto L_0x01a2;
    L_0x00fb:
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
        r6 = org.bouncycastle.asn1.x509.Extension.basicConstraints;	 Catch:{ Exception -> 0x0193 }
        r6 = r5.equals(r6);	 Catch:{ Exception -> 0x0193 }
        if (r6 == 0) goto L_0x0130;	 Catch:{ Exception -> 0x0193 }
    L_0x0121:
        r6 = r8.readObject();	 Catch:{ Exception -> 0x0193 }
        r6 = org.bouncycastle.asn1.x509.BasicConstraints.getInstance(r6);	 Catch:{ Exception -> 0x0193 }
    L_0x0129:
        r1.append(r6);	 Catch:{ Exception -> 0x0193 }
    L_0x012c:
        r1.append(r2);	 Catch:{ Exception -> 0x0193 }
        goto L_0x00e5;	 Catch:{ Exception -> 0x0193 }
    L_0x0130:
        r6 = org.bouncycastle.asn1.x509.Extension.keyUsage;	 Catch:{ Exception -> 0x0193 }
        r6 = r5.equals(r6);	 Catch:{ Exception -> 0x0193 }
        if (r6 == 0) goto L_0x0141;	 Catch:{ Exception -> 0x0193 }
    L_0x0138:
        r6 = r8.readObject();	 Catch:{ Exception -> 0x0193 }
        r6 = org.bouncycastle.asn1.x509.KeyUsage.getInstance(r6);	 Catch:{ Exception -> 0x0193 }
        goto L_0x0129;	 Catch:{ Exception -> 0x0193 }
    L_0x0141:
        r6 = org.bouncycastle.asn1.misc.MiscObjectIdentifiers.netscapeCertType;	 Catch:{ Exception -> 0x0193 }
        r6 = r5.equals(r6);	 Catch:{ Exception -> 0x0193 }
        if (r6 == 0) goto L_0x0155;	 Catch:{ Exception -> 0x0193 }
    L_0x0149:
        r6 = new org.bouncycastle.asn1.misc.NetscapeCertType;	 Catch:{ Exception -> 0x0193 }
        r7 = r8.readObject();	 Catch:{ Exception -> 0x0193 }
        r7 = (org.bouncycastle.asn1.DERBitString) r7;	 Catch:{ Exception -> 0x0193 }
        r6.<init>(r7);	 Catch:{ Exception -> 0x0193 }
        goto L_0x0129;	 Catch:{ Exception -> 0x0193 }
    L_0x0155:
        r6 = org.bouncycastle.asn1.misc.MiscObjectIdentifiers.netscapeRevocationURL;	 Catch:{ Exception -> 0x0193 }
        r6 = r5.equals(r6);	 Catch:{ Exception -> 0x0193 }
        if (r6 == 0) goto L_0x0169;	 Catch:{ Exception -> 0x0193 }
    L_0x015d:
        r6 = new org.bouncycastle.asn1.misc.NetscapeRevocationURL;	 Catch:{ Exception -> 0x0193 }
        r7 = r8.readObject();	 Catch:{ Exception -> 0x0193 }
        r7 = (org.bouncycastle.asn1.DERIA5String) r7;	 Catch:{ Exception -> 0x0193 }
        r6.<init>(r7);	 Catch:{ Exception -> 0x0193 }
        goto L_0x0129;	 Catch:{ Exception -> 0x0193 }
    L_0x0169:
        r6 = org.bouncycastle.asn1.misc.MiscObjectIdentifiers.verisignCzagExtension;	 Catch:{ Exception -> 0x0193 }
        r6 = r5.equals(r6);	 Catch:{ Exception -> 0x0193 }
        if (r6 == 0) goto L_0x017d;	 Catch:{ Exception -> 0x0193 }
    L_0x0171:
        r6 = new org.bouncycastle.asn1.misc.VerisignCzagExtension;	 Catch:{ Exception -> 0x0193 }
        r7 = r8.readObject();	 Catch:{ Exception -> 0x0193 }
        r7 = (org.bouncycastle.asn1.DERIA5String) r7;	 Catch:{ Exception -> 0x0193 }
        r6.<init>(r7);	 Catch:{ Exception -> 0x0193 }
        goto L_0x0129;	 Catch:{ Exception -> 0x0193 }
    L_0x017d:
        r6 = r5.getId();	 Catch:{ Exception -> 0x0193 }
        r1.append(r6);	 Catch:{ Exception -> 0x0193 }
        r1.append(r0);	 Catch:{ Exception -> 0x0193 }
        r6 = r8.readObject();	 Catch:{ Exception -> 0x0193 }
        r6 = org.bouncycastle.asn1.util.ASN1Dump.dumpAsString(r6);	 Catch:{ Exception -> 0x0193 }
        r1.append(r6);	 Catch:{ Exception -> 0x0193 }
        goto L_0x012c;
    L_0x0193:
        r5 = r5.getId();
        r1.append(r5);
        r1.append(r0);
        r5 = "*****";
        r1.append(r5);
    L_0x01a2:
        r1.append(r2);
        goto L_0x00e5;
    L_0x01a7:
        r0 = r1.toString();
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.jce.provider.X509CertificateObject.toString():java.lang.String");
    }

    public final void verify(java.security.PublicKey r3) throws java.security.cert.CertificateException, java.security.NoSuchAlgorithmException, java.security.InvalidKeyException, java.security.NoSuchProviderException, java.security.SignatureException {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r2 = this;
        r0 = r2.c;
        r0 = r0.getSignatureAlgorithm();
        r0 = org.bouncycastle.jce.provider.X509SignatureUtil.getSignatureName(r0);
        r1 = "BC";	 Catch:{ Exception -> 0x0011 }
        r0 = java.security.Signature.getInstance(r0, r1);	 Catch:{ Exception -> 0x0011 }
        goto L_0x0015;
    L_0x0011:
        r0 = java.security.Signature.getInstance(r0);
    L_0x0015:
        r2.checkSignature(r3, r0);
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.jce.provider.X509CertificateObject.verify(java.security.PublicKey):void");
    }

    public final void verify(PublicKey publicKey, String str) throws CertificateException, NoSuchAlgorithmException, InvalidKeyException, NoSuchProviderException, SignatureException {
        String signatureName = X509SignatureUtil.getSignatureName(this.c.getSignatureAlgorithm());
        checkSignature(publicKey, str != null ? Signature.getInstance(signatureName, str) : Signature.getInstance(signatureName));
    }

    public final void verify(PublicKey publicKey, Provider provider) throws CertificateException, NoSuchAlgorithmException, InvalidKeyException, SignatureException {
        String signatureName = X509SignatureUtil.getSignatureName(this.c.getSignatureAlgorithm());
        checkSignature(publicKey, provider != null ? Signature.getInstance(signatureName, provider) : Signature.getInstance(signatureName));
    }
}
