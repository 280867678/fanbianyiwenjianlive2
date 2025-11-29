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
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.ASN1OctetString;
import org.bouncycastle.asn1.DERNull;
import org.bouncycastle.asn1.x500.X500Name;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import org.bouncycastle.asn1.x509.BasicConstraints;
import org.bouncycastle.asn1.x509.Certificate;
import org.bouncycastle.asn1.x509.Extension;
import org.bouncycastle.asn1.x509.Extensions;
import org.bouncycastle.asn1.x509.TBSCertificate;
import org.bouncycastle.jcajce.interfaces.BCX509Certificate;
import org.bouncycastle.jcajce.io.OutputStreamFactory;
import org.bouncycastle.jcajce.util.JcaJceHelper;
import org.bouncycastle.jce.X509Principal;
import org.bouncycastle.util.Arrays;
import org.bouncycastle.util.Properties;

abstract class X509CertificateImpl extends X509Certificate implements BCX509Certificate {
    protected BasicConstraints basicConstraints;
    protected JcaJceHelper bcHelper;
    protected Certificate c;
    protected boolean[] keyUsage;
    protected String sigAlgName;
    protected byte[] sigAlgParams;

    X509CertificateImpl(JcaJceHelper jcaJceHelper, Certificate certificate, BasicConstraints basicConstraints, boolean[] zArr, String str, byte[] bArr) {
        this.bcHelper = jcaJceHelper;
        this.c = certificate;
        this.basicConstraints = basicConstraints;
        this.keyUsage = zArr;
        this.sigAlgName = str;
        this.sigAlgParams = bArr;
    }

    private void checkSignature(PublicKey publicKey, Signature signature, ASN1Encodable aSN1Encodable, byte[] bArr) throws CertificateException, NoSuchAlgorithmException, SignatureException, InvalidKeyException {
        if (isAlgIdEqual(this.c.getSignatureAlgorithm(), this.c.getTBSCertificate().getSignature())) {
            X509SignatureUtil.setSignatureParameters(signature, aSN1Encodable);
            signature.initVerify(publicKey);
            try {
                OutputStream bufferedOutputStream = new BufferedOutputStream(OutputStreamFactory.createStream(signature), 512);
                this.c.getTBSCertificate().encodeTo(bufferedOutputStream, ASN1Encoding.DER);
                bufferedOutputStream.close();
                if (!signature.verify(bArr)) {
                    throw new SignatureException("certificate does not verify with supplied key");
                }
                return;
            } catch (IOException e) {
                throw new CertificateEncodingException(e.toString());
            }
        }
        throw new CertificateException("signature algorithm in TBS cert not same as outer cert");
    }

    private void doVerify(java.security.PublicKey r12, org.bouncycastle.jcajce.provider.asymmetric.x509.SignatureCreator r13) throws java.security.cert.CertificateException, java.security.NoSuchAlgorithmException, java.security.InvalidKeyException, java.security.SignatureException, java.security.NoSuchProviderException {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r11 = this;
        r0 = r12 instanceof org.bouncycastle.jcajce.CompositePublicKey;
        r1 = "no matching key found";
        r2 = 0;
        r3 = 1;
        r4 = 0;
        if (r0 == 0) goto L_0x0086;
    L_0x0009:
        r5 = r11.c;
        r5 = r5.getSignatureAlgorithm();
        r5 = org.bouncycastle.jcajce.provider.asymmetric.x509.X509SignatureUtil.isCompositeAlgorithm(r5);
        if (r5 == 0) goto L_0x0086;
    L_0x0015:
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
    L_0x003c:
        r7 = r12.size();
        if (r4 == r7) goto L_0x007c;
    L_0x0042:
        r7 = r12.get(r4);
        if (r7 != 0) goto L_0x0049;
    L_0x0048:
        goto L_0x0078;
    L_0x0049:
        r7 = r0.getObjectAt(r4);
        r7 = org.bouncycastle.asn1.x509.AlgorithmIdentifier.getInstance(r7);
        r8 = org.bouncycastle.jcajce.provider.asymmetric.x509.X509SignatureUtil.getSignatureName(r7);
        r8 = r13.createSignature(r8);
        r9 = r12.get(r4);	 Catch:{ SignatureException -> 0x0075 }
        r9 = (java.security.PublicKey) r9;	 Catch:{ SignatureException -> 0x0075 }
        r7 = r7.getParameters();	 Catch:{ SignatureException -> 0x0075 }
        r10 = r5.getObjectAt(r4);	 Catch:{ SignatureException -> 0x0075 }
        r10 = org.bouncycastle.asn1.DERBitString.getInstance(r10);	 Catch:{ SignatureException -> 0x0075 }
        r10 = r10.getBytes();	 Catch:{ SignatureException -> 0x0075 }
        r11.checkSignature(r9, r8, r7, r10);	 Catch:{ SignatureException -> 0x0075 }
        r7 = r2;
        r6 = 1;
        goto L_0x0076;
    L_0x0075:
        r7 = move-exception;
    L_0x0076:
        if (r7 != 0) goto L_0x007b;
    L_0x0078:
        r4 = r4 + 1;
        goto L_0x003c;
    L_0x007b:
        throw r7;
    L_0x007c:
        if (r6 == 0) goto L_0x0080;
    L_0x007e:
        goto L_0x0141;
    L_0x0080:
        r12 = new java.security.InvalidKeyException;
        r12.<init>(r1);
        throw r12;
    L_0x0086:
        r5 = r11.c;
        r5 = r5.getSignatureAlgorithm();
        r5 = org.bouncycastle.jcajce.provider.asymmetric.x509.X509SignatureUtil.isCompositeAlgorithm(r5);
        if (r5 == 0) goto L_0x00f1;
    L_0x0092:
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
    L_0x00b3:
        r7 = r5.size();
        if (r4 == r7) goto L_0x00e8;
    L_0x00b9:
        r7 = r0.getObjectAt(r4);
        r7 = org.bouncycastle.asn1.x509.AlgorithmIdentifier.getInstance(r7);
        r8 = org.bouncycastle.jcajce.provider.asymmetric.x509.X509SignatureUtil.getSignatureName(r7);
        r8 = r13.createSignature(r8);	 Catch:{ InvalidKeyException -> 0x00e1, InvalidKeyException -> 0x00e1, SignatureException -> 0x00df }
        r7 = r7.getParameters();	 Catch:{ InvalidKeyException -> 0x00e1, InvalidKeyException -> 0x00e1, SignatureException -> 0x00df }
        r9 = r5.getObjectAt(r4);	 Catch:{ InvalidKeyException -> 0x00e1, InvalidKeyException -> 0x00e1, SignatureException -> 0x00df }
        r9 = org.bouncycastle.asn1.DERBitString.getInstance(r9);	 Catch:{ InvalidKeyException -> 0x00e1, InvalidKeyException -> 0x00e1, SignatureException -> 0x00df }
        r9 = r9.getBytes();	 Catch:{ InvalidKeyException -> 0x00e1, InvalidKeyException -> 0x00e1, SignatureException -> 0x00df }
        r11.checkSignature(r12, r8, r7, r9);	 Catch:{ InvalidKeyException -> 0x00e1, InvalidKeyException -> 0x00e1, SignatureException -> 0x00df }
        r7 = r2;
        r6 = 1;
        goto L_0x00e2;
    L_0x00df:
        r7 = move-exception;
        goto L_0x00e2;
    L_0x00e1:
        r7 = r2;
    L_0x00e2:
        if (r7 != 0) goto L_0x00e7;
    L_0x00e4:
        r4 = r4 + 1;
        goto L_0x00b3;
    L_0x00e7:
        throw r7;
    L_0x00e8:
        if (r6 == 0) goto L_0x00eb;
    L_0x00ea:
        goto L_0x0141;
    L_0x00eb:
        r12 = new java.security.InvalidKeyException;
        r12.<init>(r1);
        throw r12;
    L_0x00f1:
        r1 = r11.c;
        r1 = r1.getSignatureAlgorithm();
        r1 = org.bouncycastle.jcajce.provider.asymmetric.x509.X509SignatureUtil.getSignatureName(r1);
        r13 = r13.createSignature(r1);
        if (r0 == 0) goto L_0x0130;
    L_0x0101:
        r12 = (org.bouncycastle.jcajce.CompositePublicKey) r12;
        r12 = r12.getPublicKeys();
    L_0x0107:
        r0 = r12.size();
        if (r4 == r0) goto L_0x0128;
    L_0x010d:
        r0 = r12.get(r4);	 Catch:{ InvalidKeyException -> 0x0125 }
        r0 = (java.security.PublicKey) r0;	 Catch:{ InvalidKeyException -> 0x0125 }
        r1 = r11.c;	 Catch:{ InvalidKeyException -> 0x0125 }
        r1 = r1.getSignatureAlgorithm();	 Catch:{ InvalidKeyException -> 0x0125 }
        r1 = r1.getParameters();	 Catch:{ InvalidKeyException -> 0x0125 }
        r2 = r11.getSignature();	 Catch:{ InvalidKeyException -> 0x0125 }
        r11.checkSignature(r0, r13, r1, r2);	 Catch:{ InvalidKeyException -> 0x0125 }
        return;
    L_0x0125:
        r4 = r4 + 1;
        goto L_0x0107;
    L_0x0128:
        r12 = new java.security.InvalidKeyException;
        r13 = "no matching signature found";
        r12.<init>(r13);
        throw r12;
    L_0x0130:
        r0 = r11.c;
        r0 = r0.getSignatureAlgorithm();
        r0 = r0.getParameters();
        r1 = r11.getSignature();
        r11.checkSignature(r12, r13, r0, r1);
    L_0x0141:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.jcajce.provider.asymmetric.x509.X509CertificateImpl.doVerify(java.security.PublicKey, org.bouncycastle.jcajce.provider.asymmetric.x509.SignatureCreator):void");
    }

    private static java.util.Collection getAlternativeNames(org.bouncycastle.asn1.x509.Certificate r4, java.lang.String r5) throws java.security.cert.CertificateParsingException {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r4 = getExtensionOctets(r4, r5);
        r5 = 0;
        if (r4 != 0) goto L_0x0008;
    L_0x0007:
        return r5;
    L_0x0008:
        r0 = new java.util.ArrayList;	 Catch:{ Exception -> 0x00b0 }
        r0.<init>();	 Catch:{ Exception -> 0x00b0 }
        r4 = org.bouncycastle.asn1.ASN1Sequence.getInstance(r4);	 Catch:{ Exception -> 0x00b0 }
        r4 = r4.getObjects();	 Catch:{ Exception -> 0x00b0 }
    L_0x0015:
        r1 = r4.hasMoreElements();	 Catch:{ Exception -> 0x00b0 }
        if (r1 == 0) goto L_0x00a4;	 Catch:{ Exception -> 0x00b0 }
    L_0x001b:
        r1 = r4.nextElement();	 Catch:{ Exception -> 0x00b0 }
        r1 = org.bouncycastle.asn1.x509.GeneralName.getInstance(r1);	 Catch:{ Exception -> 0x00b0 }
        r2 = new java.util.ArrayList;	 Catch:{ Exception -> 0x00b0 }
        r2.<init>();	 Catch:{ Exception -> 0x00b0 }
        r3 = r1.getTagNo();	 Catch:{ Exception -> 0x00b0 }
        r3 = org.bouncycastle.util.Integers.valueOf(r3);	 Catch:{ Exception -> 0x00b0 }
        r2.add(r3);	 Catch:{ Exception -> 0x00b0 }
        r3 = r1.getTagNo();	 Catch:{ Exception -> 0x00b0 }
        switch(r3) {
            case 0: goto L_0x007c;
            case 1: goto L_0x0071;
            case 2: goto L_0x0071;
            case 3: goto L_0x007c;
            case 4: goto L_0x0062;
            case 5: goto L_0x007c;
            case 6: goto L_0x0071;
            case 7: goto L_0x004d;
            case 8: goto L_0x003d;
            default: goto L_0x003a;
        };	 Catch:{ Exception -> 0x00b0 }
    L_0x003a:
        r4 = new java.io.IOException;	 Catch:{ Exception -> 0x00b0 }
        goto L_0x008b;	 Catch:{ Exception -> 0x00b0 }
    L_0x003d:
        r1 = r1.getName();	 Catch:{ Exception -> 0x00b0 }
        r1 = org.bouncycastle.asn1.ASN1ObjectIdentifier.getInstance(r1);	 Catch:{ Exception -> 0x00b0 }
        r1 = r1.getId();	 Catch:{ Exception -> 0x00b0 }
    L_0x0049:
        r2.add(r1);	 Catch:{ Exception -> 0x00b0 }
        goto L_0x0083;	 Catch:{ Exception -> 0x00b0 }
    L_0x004d:
        r1 = r1.getName();	 Catch:{ Exception -> 0x00b0 }
        r1 = org.bouncycastle.asn1.ASN1OctetString.getInstance(r1);	 Catch:{ Exception -> 0x00b0 }
        r1 = r1.getOctets();	 Catch:{ Exception -> 0x00b0 }
        r1 = java.net.InetAddress.getByAddress(r1);	 Catch:{ UnknownHostException -> 0x0015 }
        r1 = r1.getHostAddress();	 Catch:{ UnknownHostException -> 0x0015 }
        goto L_0x0049;
    L_0x0062:
        r3 = org.bouncycastle.asn1.x500.style.RFC4519Style.INSTANCE;	 Catch:{ Exception -> 0x00b0 }
        r1 = r1.getName();	 Catch:{ Exception -> 0x00b0 }
        r1 = org.bouncycastle.asn1.x500.X500Name.getInstance(r3, r1);	 Catch:{ Exception -> 0x00b0 }
        r1 = r1.toString();	 Catch:{ Exception -> 0x00b0 }
        goto L_0x0049;	 Catch:{ Exception -> 0x00b0 }
    L_0x0071:
        r1 = r1.getName();	 Catch:{ Exception -> 0x00b0 }
        r1 = (org.bouncycastle.asn1.ASN1String) r1;	 Catch:{ Exception -> 0x00b0 }
        r1 = r1.getString();	 Catch:{ Exception -> 0x00b0 }
        goto L_0x0049;	 Catch:{ Exception -> 0x00b0 }
    L_0x007c:
        r1 = r1.getEncoded();	 Catch:{ Exception -> 0x00b0 }
        r2.add(r1);	 Catch:{ Exception -> 0x00b0 }
    L_0x0083:
        r1 = java.util.Collections.unmodifiableList(r2);	 Catch:{ Exception -> 0x00b0 }
        r0.add(r1);	 Catch:{ Exception -> 0x00b0 }
        goto L_0x0015;	 Catch:{ Exception -> 0x00b0 }
    L_0x008b:
        r5 = new java.lang.StringBuilder;	 Catch:{ Exception -> 0x00b0 }
        r5.<init>();	 Catch:{ Exception -> 0x00b0 }
        r0 = "Bad tag number: ";	 Catch:{ Exception -> 0x00b0 }
        r5.append(r0);	 Catch:{ Exception -> 0x00b0 }
        r0 = r1.getTagNo();	 Catch:{ Exception -> 0x00b0 }
        r5.append(r0);	 Catch:{ Exception -> 0x00b0 }
        r5 = r5.toString();	 Catch:{ Exception -> 0x00b0 }
        r4.<init>(r5);	 Catch:{ Exception -> 0x00b0 }
        throw r4;	 Catch:{ Exception -> 0x00b0 }
    L_0x00a4:
        r4 = r0.size();	 Catch:{ Exception -> 0x00b0 }
        if (r4 != 0) goto L_0x00ab;	 Catch:{ Exception -> 0x00b0 }
    L_0x00aa:
        return r5;	 Catch:{ Exception -> 0x00b0 }
    L_0x00ab:
        r4 = java.util.Collections.unmodifiableCollection(r0);	 Catch:{ Exception -> 0x00b0 }
        return r4;
    L_0x00b0:
        r4 = move-exception;
        r5 = new java.security.cert.CertificateParsingException;
        r4 = r4.getMessage();
        r5.<init>(r4);
        goto L_0x00bc;
    L_0x00bb:
        throw r5;
    L_0x00bc:
        goto L_0x00bb;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.jcajce.provider.asymmetric.x509.X509CertificateImpl.getAlternativeNames(org.bouncycastle.asn1.x509.Certificate, java.lang.String):java.util.Collection");
    }

    protected static byte[] getExtensionOctets(Certificate certificate, String str) {
        ASN1OctetString extensionValue = getExtensionValue(certificate, str);
        return extensionValue != null ? extensionValue.getOctets() : null;
    }

    protected static ASN1OctetString getExtensionValue(Certificate certificate, String str) {
        Extensions extensions = certificate.getTBSCertificate().getExtensions();
        if (extensions != null) {
            Extension extension = extensions.getExtension(new ASN1ObjectIdentifier(str));
            if (extension != null) {
                return extension.getExtnValue();
            }
        }
        return null;
    }

    private boolean isAlgIdEqual(AlgorithmIdentifier algorithmIdentifier, AlgorithmIdentifier algorithmIdentifier2) {
        if (!algorithmIdentifier.getAlgorithm().equals(algorithmIdentifier2.getAlgorithm())) {
            return false;
        }
        if (Properties.isOverrideSet("org.bouncycastle.x509.allow_absent_equiv_NULL")) {
            if (algorithmIdentifier.getParameters() == null) {
                return algorithmIdentifier2.getParameters() == null || algorithmIdentifier2.getParameters().equals(DERNull.INSTANCE);
            } else {
                if (algorithmIdentifier2.getParameters() == null) {
                    return algorithmIdentifier.getParameters() == null || algorithmIdentifier.getParameters().equals(DERNull.INSTANCE);
                }
            }
        }
        return algorithmIdentifier.getParameters() != null ? algorithmIdentifier.getParameters().equals(algorithmIdentifier2.getParameters()) : algorithmIdentifier2.getParameters() != null ? algorithmIdentifier2.getParameters().equals(algorithmIdentifier.getParameters()) : true;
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
        r0 = r4.c;
        r1 = "2.5.29.37";
        r0 = getExtensionOctets(r0, r1);
        if (r0 != 0) goto L_0x000c;
    L_0x000a:
        r0 = 0;
        return r0;
    L_0x000c:
        r0 = org.bouncycastle.asn1.ASN1Primitive.fromByteArray(r0);	 Catch:{ Exception -> 0x0035 }
        r0 = org.bouncycastle.asn1.ASN1Sequence.getInstance(r0);	 Catch:{ Exception -> 0x0035 }
        r1 = new java.util.ArrayList;	 Catch:{ Exception -> 0x0035 }
        r1.<init>();	 Catch:{ Exception -> 0x0035 }
        r2 = 0;	 Catch:{ Exception -> 0x0035 }
    L_0x001a:
        r3 = r0.size();	 Catch:{ Exception -> 0x0035 }
        if (r2 == r3) goto L_0x0030;	 Catch:{ Exception -> 0x0035 }
    L_0x0020:
        r3 = r0.getObjectAt(r2);	 Catch:{ Exception -> 0x0035 }
        r3 = (org.bouncycastle.asn1.ASN1ObjectIdentifier) r3;	 Catch:{ Exception -> 0x0035 }
        r3 = r3.getId();	 Catch:{ Exception -> 0x0035 }
        r1.add(r3);	 Catch:{ Exception -> 0x0035 }
        r2 = r2 + 1;	 Catch:{ Exception -> 0x0035 }
        goto L_0x001a;	 Catch:{ Exception -> 0x0035 }
    L_0x0030:
        r0 = java.util.Collections.unmodifiableList(r1);	 Catch:{ Exception -> 0x0035 }
        return r0;
    L_0x0035:
        r0 = new java.security.cert.CertificateParsingException;
        r1 = "error processing extended key usage extension";
        r0.<init>(r1);
        goto L_0x003e;
    L_0x003d:
        throw r0;
    L_0x003e:
        goto L_0x003d;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.jcajce.provider.asymmetric.x509.X509CertificateImpl.getExtendedKeyUsage():java.util.List");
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

    public Collection getIssuerAlternativeNames() throws CertificateParsingException {
        return getAlternativeNames(this.c, Extension.issuerAlternativeName.getId());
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

    public X500Name getIssuerX500Name() {
        return this.c.getIssuer();
    }

    public javax.security.auth.x500.X500Principal getIssuerX500Principal() {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r2 = this;
        r0 = r2.c;	 Catch:{ IOException -> 0x0012 }
        r0 = r0.getIssuer();	 Catch:{ IOException -> 0x0012 }
        r1 = "DER";	 Catch:{ IOException -> 0x0012 }
        r0 = r0.getEncoded(r1);	 Catch:{ IOException -> 0x0012 }
        r1 = new javax.security.auth.x500.X500Principal;	 Catch:{ IOException -> 0x0012 }
        r1.<init>(r0);	 Catch:{ IOException -> 0x0012 }
        return r1;
    L_0x0012:
        r0 = new java.lang.IllegalStateException;
        r1 = "can't encode issuer DN";
        r0.<init>(r1);
        throw r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.jcajce.provider.asymmetric.x509.X509CertificateImpl.getIssuerX500Principal():javax.security.auth.x500.X500Principal");
    }

    public boolean[] getKeyUsage() {
        return Arrays.clone(this.keyUsage);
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
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.jcajce.provider.asymmetric.x509.X509CertificateImpl.getPublicKey():java.security.PublicKey");
    }

    public BigInteger getSerialNumber() {
        return this.c.getSerialNumber().getValue();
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

    public Collection getSubjectAlternativeNames() throws CertificateParsingException {
        return getAlternativeNames(this.c, Extension.subjectAlternativeName.getId());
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

    public X500Name getSubjectX500Name() {
        return this.c.getSubject();
    }

    public javax.security.auth.x500.X500Principal getSubjectX500Principal() {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r2 = this;
        r0 = r2.c;	 Catch:{ IOException -> 0x0012 }
        r0 = r0.getSubject();	 Catch:{ IOException -> 0x0012 }
        r1 = "DER";	 Catch:{ IOException -> 0x0012 }
        r0 = r0.getEncoded(r1);	 Catch:{ IOException -> 0x0012 }
        r1 = new javax.security.auth.x500.X500Principal;	 Catch:{ IOException -> 0x0012 }
        r1.<init>(r0);	 Catch:{ IOException -> 0x0012 }
        return r1;
    L_0x0012:
        r0 = new java.lang.IllegalStateException;
        r1 = "can't encode subject DN";
        r0.<init>(r1);
        throw r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.jcajce.provider.asymmetric.x509.X509CertificateImpl.getSubjectX500Principal():javax.security.auth.x500.X500Principal");
    }

    public byte[] getTBSCertificate() throws CertificateEncodingException {
        try {
            return this.c.getTBSCertificate().getEncoded(ASN1Encoding.DER);
        } catch (IOException e) {
            throw new CertificateEncodingException(e.toString());
        }
    }

    public TBSCertificate getTBSCertificateNative() {
        return this.c.getTBSCertificate();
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
                    if (!(aSN1ObjectIdentifier.equals(Extension.keyUsage) || aSN1ObjectIdentifier.equals(Extension.certificatePolicies) || aSN1ObjectIdentifier.equals(Extension.policyMappings) || aSN1ObjectIdentifier.equals(Extension.inhibitAnyPolicy) || aSN1ObjectIdentifier.equals(Extension.cRLDistributionPoints) || aSN1ObjectIdentifier.equals(Extension.issuingDistributionPoint) || aSN1ObjectIdentifier.equals(Extension.deltaCRLIndicator) || aSN1ObjectIdentifier.equals(Extension.policyConstraints) || aSN1ObjectIdentifier.equals(Extension.basicConstraints) || aSN1ObjectIdentifier.equals(Extension.subjectAlternativeName))) {
                        if (!aSN1ObjectIdentifier.equals(Extension.nameConstraints)) {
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
        org.bouncycastle.jcajce.provider.asymmetric.x509.X509SignatureUtil.prettyPrintSignature(r3, r1, r2);
        r3 = r9.c;
        r3 = r3.getTBSCertificate();
        r3 = r3.getExtensions();
        if (r3 == 0) goto L_0x016d;
    L_0x0096:
        r4 = r3.oids();
        r5 = r4.hasMoreElements();
        if (r5 == 0) goto L_0x00a5;
    L_0x00a0:
        r5 = "       Extensions: \n";
        r1.append(r5);
    L_0x00a5:
        r5 = r4.hasMoreElements();
        if (r5 == 0) goto L_0x016d;
    L_0x00ab:
        r5 = r4.nextElement();
        r5 = (org.bouncycastle.asn1.ASN1ObjectIdentifier) r5;
        r6 = r3.getExtension(r5);
        r7 = r6.getExtnValue();
        if (r7 == 0) goto L_0x0168;
    L_0x00bb:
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
        r6 = org.bouncycastle.asn1.x509.Extension.basicConstraints;	 Catch:{ Exception -> 0x0159 }
        r6 = r5.equals(r6);	 Catch:{ Exception -> 0x0159 }
        if (r6 == 0) goto L_0x00f0;	 Catch:{ Exception -> 0x0159 }
    L_0x00e1:
        r6 = r8.readObject();	 Catch:{ Exception -> 0x0159 }
        r6 = org.bouncycastle.asn1.x509.BasicConstraints.getInstance(r6);	 Catch:{ Exception -> 0x0159 }
    L_0x00e9:
        r1.append(r6);	 Catch:{ Exception -> 0x0159 }
    L_0x00ec:
        r1.append(r2);	 Catch:{ Exception -> 0x0159 }
        goto L_0x00a5;	 Catch:{ Exception -> 0x0159 }
    L_0x00f0:
        r6 = org.bouncycastle.asn1.x509.Extension.keyUsage;	 Catch:{ Exception -> 0x0159 }
        r6 = r5.equals(r6);	 Catch:{ Exception -> 0x0159 }
        if (r6 == 0) goto L_0x0101;	 Catch:{ Exception -> 0x0159 }
    L_0x00f8:
        r6 = r8.readObject();	 Catch:{ Exception -> 0x0159 }
        r6 = org.bouncycastle.asn1.x509.KeyUsage.getInstance(r6);	 Catch:{ Exception -> 0x0159 }
        goto L_0x00e9;	 Catch:{ Exception -> 0x0159 }
    L_0x0101:
        r6 = org.bouncycastle.asn1.misc.MiscObjectIdentifiers.netscapeCertType;	 Catch:{ Exception -> 0x0159 }
        r6 = r5.equals(r6);	 Catch:{ Exception -> 0x0159 }
        if (r6 == 0) goto L_0x0117;	 Catch:{ Exception -> 0x0159 }
    L_0x0109:
        r6 = new org.bouncycastle.asn1.misc.NetscapeCertType;	 Catch:{ Exception -> 0x0159 }
        r7 = r8.readObject();	 Catch:{ Exception -> 0x0159 }
        r7 = org.bouncycastle.asn1.DERBitString.getInstance(r7);	 Catch:{ Exception -> 0x0159 }
        r6.<init>(r7);	 Catch:{ Exception -> 0x0159 }
        goto L_0x00e9;	 Catch:{ Exception -> 0x0159 }
    L_0x0117:
        r6 = org.bouncycastle.asn1.misc.MiscObjectIdentifiers.netscapeRevocationURL;	 Catch:{ Exception -> 0x0159 }
        r6 = r5.equals(r6);	 Catch:{ Exception -> 0x0159 }
        if (r6 == 0) goto L_0x012d;	 Catch:{ Exception -> 0x0159 }
    L_0x011f:
        r6 = new org.bouncycastle.asn1.misc.NetscapeRevocationURL;	 Catch:{ Exception -> 0x0159 }
        r7 = r8.readObject();	 Catch:{ Exception -> 0x0159 }
        r7 = org.bouncycastle.asn1.DERIA5String.getInstance(r7);	 Catch:{ Exception -> 0x0159 }
        r6.<init>(r7);	 Catch:{ Exception -> 0x0159 }
        goto L_0x00e9;	 Catch:{ Exception -> 0x0159 }
    L_0x012d:
        r6 = org.bouncycastle.asn1.misc.MiscObjectIdentifiers.verisignCzagExtension;	 Catch:{ Exception -> 0x0159 }
        r6 = r5.equals(r6);	 Catch:{ Exception -> 0x0159 }
        if (r6 == 0) goto L_0x0143;	 Catch:{ Exception -> 0x0159 }
    L_0x0135:
        r6 = new org.bouncycastle.asn1.misc.VerisignCzagExtension;	 Catch:{ Exception -> 0x0159 }
        r7 = r8.readObject();	 Catch:{ Exception -> 0x0159 }
        r7 = org.bouncycastle.asn1.DERIA5String.getInstance(r7);	 Catch:{ Exception -> 0x0159 }
        r6.<init>(r7);	 Catch:{ Exception -> 0x0159 }
        goto L_0x00e9;	 Catch:{ Exception -> 0x0159 }
    L_0x0143:
        r6 = r5.getId();	 Catch:{ Exception -> 0x0159 }
        r1.append(r6);	 Catch:{ Exception -> 0x0159 }
        r1.append(r0);	 Catch:{ Exception -> 0x0159 }
        r6 = r8.readObject();	 Catch:{ Exception -> 0x0159 }
        r6 = org.bouncycastle.asn1.util.ASN1Dump.dumpAsString(r6);	 Catch:{ Exception -> 0x0159 }
        r1.append(r6);	 Catch:{ Exception -> 0x0159 }
        goto L_0x00ec;
    L_0x0159:
        r5 = r5.getId();
        r1.append(r5);
        r1.append(r0);
        r5 = "*****";
        r1.append(r5);
    L_0x0168:
        r1.append(r2);
        goto L_0x00a5;
    L_0x016d:
        r0 = r1.toString();
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.jcajce.provider.asymmetric.x509.X509CertificateImpl.toString():java.lang.String");
    }

    public final void verify(PublicKey publicKey) throws CertificateException, NoSuchAlgorithmException, InvalidKeyException, NoSuchProviderException, SignatureException {
        doVerify(publicKey, new SignatureCreator() {
            public java.security.Signature createSignature(java.lang.String r2) throws java.security.NoSuchAlgorithmException {
                /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
                /*
                r1 = this;
                r0 = org.bouncycastle.jcajce.provider.asymmetric.x509.X509CertificateImpl.this;	 Catch:{ Exception -> 0x0009 }
                r0 = r0.bcHelper;	 Catch:{ Exception -> 0x0009 }
                r2 = r0.createSignature(r2);	 Catch:{ Exception -> 0x0009 }
                return r2;
            L_0x0009:
                r2 = java.security.Signature.getInstance(r2);
                return r2;
                */
                throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.jcajce.provider.asymmetric.x509.X509CertificateImpl.1.createSignature(java.lang.String):java.security.Signature");
            }
        });
    }

    public final void verify(PublicKey publicKey, final String str) throws CertificateException, NoSuchAlgorithmException, InvalidKeyException, NoSuchProviderException, SignatureException {
        doVerify(publicKey, new SignatureCreator() {
            public Signature createSignature(String str) throws NoSuchAlgorithmException, NoSuchProviderException {
                String str2 = str;
                return str2 != null ? Signature.getInstance(str, str2) : Signature.getInstance(str);
            }
        });
    }

    public final void verify(PublicKey publicKey, final Provider provider) throws CertificateException, NoSuchAlgorithmException, InvalidKeyException, SignatureException {
        try {
            doVerify(publicKey, new SignatureCreator() {
                public Signature createSignature(String str) throws NoSuchAlgorithmException {
                    Provider provider = provider;
                    return provider != null ? Signature.getInstance(str, provider) : Signature.getInstance(str);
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
