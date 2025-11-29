package org.bouncycastle.jce.provider;

import java.io.ByteArrayInputStream;
import java.net.URI;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.PublicKey;
import java.security.Signature;
import java.security.cert.CertPathValidatorException;
import java.security.cert.Extension;
import java.security.cert.X509Certificate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.ASN1Encoding;
import org.bouncycastle.asn1.ASN1GeneralizedTime;
import org.bouncycastle.asn1.ASN1Integer;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.DERNull;
import org.bouncycastle.asn1.DEROctetString;
import org.bouncycastle.asn1.bsi.BSIObjectIdentifiers;
import org.bouncycastle.asn1.cryptopro.CryptoProObjectIdentifiers;
import org.bouncycastle.asn1.eac.EACObjectIdentifiers;
import org.bouncycastle.asn1.isara.IsaraObjectIdentifiers;
import org.bouncycastle.asn1.nist.NISTObjectIdentifiers;
import org.bouncycastle.asn1.ocsp.BasicOCSPResponse;
import org.bouncycastle.asn1.ocsp.CertID;
import org.bouncycastle.asn1.ocsp.OCSPObjectIdentifiers;
import org.bouncycastle.asn1.ocsp.OCSPResponse;
import org.bouncycastle.asn1.ocsp.ResponderID;
import org.bouncycastle.asn1.ocsp.ResponseBytes;
import org.bouncycastle.asn1.ocsp.ResponseData;
import org.bouncycastle.asn1.ocsp.RevokedInfo;
import org.bouncycastle.asn1.ocsp.SingleResponse;
import org.bouncycastle.asn1.oiw.OIWObjectIdentifiers;
import org.bouncycastle.asn1.pkcs.PKCSObjectIdentifiers;
import org.bouncycastle.asn1.pkcs.RSASSAPSSparams;
import org.bouncycastle.asn1.rosstandart.RosstandartObjectIdentifiers;
import org.bouncycastle.asn1.x500.X500Name;
import org.bouncycastle.asn1.x500.style.BCStrictStyle;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import org.bouncycastle.asn1.x509.CRLReason;
import org.bouncycastle.asn1.x509.Certificate;
import org.bouncycastle.asn1.x509.KeyPurposeId;
import org.bouncycastle.asn1.x509.SubjectPublicKeyInfo;
import org.bouncycastle.asn1.x9.X9ObjectIdentifiers;
import org.bouncycastle.jcajce.PKIXCertRevocationChecker;
import org.bouncycastle.jcajce.PKIXCertRevocationCheckerParameters;
import org.bouncycastle.jcajce.util.JcaJceHelper;
import org.bouncycastle.jcajce.util.MessageDigestUtils;
import org.bouncycastle.jce.exception.ExtCertPathValidatorException;
import org.bouncycastle.util.Arrays;
import org.bouncycastle.util.Properties;

class ProvOcspRevocationChecker implements PKIXCertRevocationChecker {
    private static final int DEFAULT_OCSP_MAX_RESPONSE_SIZE = 32768;
    private static final int DEFAULT_OCSP_TIMEOUT = 15000;
    private static final Map oids = new HashMap();
    private final JcaJceHelper helper;
    private boolean isEnabledOCSP;
    private String ocspURL;
    private PKIXCertRevocationCheckerParameters parameters;
    private final ProvRevocationChecker parent;

    static {
        String str = "SHA1WITHRSA";
        oids.put(new ASN1ObjectIdentifier("1.2.840.113549.1.1.5"), str);
        oids.put(PKCSObjectIdentifiers.sha224WithRSAEncryption, "SHA224WITHRSA");
        oids.put(PKCSObjectIdentifiers.sha256WithRSAEncryption, "SHA256WITHRSA");
        oids.put(PKCSObjectIdentifiers.sha384WithRSAEncryption, "SHA384WITHRSA");
        oids.put(PKCSObjectIdentifiers.sha512WithRSAEncryption, "SHA512WITHRSA");
        oids.put(CryptoProObjectIdentifiers.gostR3411_94_with_gostR3410_94, "GOST3411WITHGOST3410");
        oids.put(CryptoProObjectIdentifiers.gostR3411_94_with_gostR3410_2001, "GOST3411WITHECGOST3410");
        oids.put(RosstandartObjectIdentifiers.id_tc26_signwithdigest_gost_3410_12_256, "GOST3411-2012-256WITHECGOST3410-2012-256");
        oids.put(RosstandartObjectIdentifiers.id_tc26_signwithdigest_gost_3410_12_512, "GOST3411-2012-512WITHECGOST3410-2012-512");
        oids.put(BSIObjectIdentifiers.ecdsa_plain_SHA1, "SHA1WITHPLAIN-ECDSA");
        oids.put(BSIObjectIdentifiers.ecdsa_plain_SHA224, "SHA224WITHPLAIN-ECDSA");
        oids.put(BSIObjectIdentifiers.ecdsa_plain_SHA256, "SHA256WITHPLAIN-ECDSA");
        oids.put(BSIObjectIdentifiers.ecdsa_plain_SHA384, "SHA384WITHPLAIN-ECDSA");
        oids.put(BSIObjectIdentifiers.ecdsa_plain_SHA512, "SHA512WITHPLAIN-ECDSA");
        oids.put(BSIObjectIdentifiers.ecdsa_plain_RIPEMD160, "RIPEMD160WITHPLAIN-ECDSA");
        oids.put(EACObjectIdentifiers.id_TA_ECDSA_SHA_1, "SHA1WITHCVC-ECDSA");
        oids.put(EACObjectIdentifiers.id_TA_ECDSA_SHA_224, "SHA224WITHCVC-ECDSA");
        oids.put(EACObjectIdentifiers.id_TA_ECDSA_SHA_256, "SHA256WITHCVC-ECDSA");
        oids.put(EACObjectIdentifiers.id_TA_ECDSA_SHA_384, "SHA384WITHCVC-ECDSA");
        oids.put(EACObjectIdentifiers.id_TA_ECDSA_SHA_512, "SHA512WITHCVC-ECDSA");
        oids.put(IsaraObjectIdentifiers.id_alg_xmss, "XMSS");
        oids.put(IsaraObjectIdentifiers.id_alg_xmssmt, "XMSSMT");
        oids.put(new ASN1ObjectIdentifier("1.2.840.113549.1.1.4"), "MD5WITHRSA");
        oids.put(new ASN1ObjectIdentifier("1.2.840.113549.1.1.2"), "MD2WITHRSA");
        String str2 = "SHA1WITHDSA";
        oids.put(new ASN1ObjectIdentifier("1.2.840.10040.4.3"), str2);
        oids.put(X9ObjectIdentifiers.ecdsa_with_SHA1, "SHA1WITHECDSA");
        oids.put(X9ObjectIdentifiers.ecdsa_with_SHA224, "SHA224WITHECDSA");
        oids.put(X9ObjectIdentifiers.ecdsa_with_SHA256, "SHA256WITHECDSA");
        oids.put(X9ObjectIdentifiers.ecdsa_with_SHA384, "SHA384WITHECDSA");
        oids.put(X9ObjectIdentifiers.ecdsa_with_SHA512, "SHA512WITHECDSA");
        oids.put(OIWObjectIdentifiers.sha1WithRSA, str);
        oids.put(OIWObjectIdentifiers.dsaWithSHA1, str2);
        oids.put(NISTObjectIdentifiers.dsa_with_sha224, "SHA224WITHDSA");
        oids.put(NISTObjectIdentifiers.dsa_with_sha256, "SHA256WITHDSA");
    }

    public ProvOcspRevocationChecker(ProvRevocationChecker provRevocationChecker, JcaJceHelper jcaJceHelper) {
        this.parent = provRevocationChecker;
        this.helper = jcaJceHelper;
    }

    private static byte[] calcKeyHash(MessageDigest messageDigest, PublicKey publicKey) {
        return messageDigest.digest(SubjectPublicKeyInfo.getInstance(publicKey.getEncoded()).getPublicKeyData().getBytes());
    }

    private CertID createCertID(CertID certID, Certificate certificate, ASN1Integer aSN1Integer) throws CertPathValidatorException {
        return createCertID(certID.getHashAlgorithm(), certificate, aSN1Integer);
    }

    private CertID createCertID(AlgorithmIdentifier algorithmIdentifier, Certificate certificate, ASN1Integer aSN1Integer) throws CertPathValidatorException {
        try {
            MessageDigest createMessageDigest = this.helper.createMessageDigest(MessageDigestUtils.getDigestName(algorithmIdentifier.getAlgorithm()));
            return new CertID(algorithmIdentifier, new DEROctetString(createMessageDigest.digest(certificate.getSubject().getEncoded(ASN1Encoding.DER))), new DEROctetString(createMessageDigest.digest(certificate.getSubjectPublicKeyInfo().getPublicKeyData().getBytes())), aSN1Integer);
        } catch (Throwable e) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("problem creating ID: ");
            stringBuilder.append(e);
            throw new CertPathValidatorException(stringBuilder.toString(), e);
        }
    }

    private Certificate extractCert() throws CertPathValidatorException {
        try {
            return Certificate.getInstance(this.parameters.getSigningCert().getEncoded());
        } catch (Throwable e) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("cannot process signing cert: ");
            stringBuilder.append(e.getMessage());
            throw new CertPathValidatorException(stringBuilder.toString(), e, this.parameters.getCertPath(), this.parameters.getIndex());
        }
    }

    private static String getDigestName(ASN1ObjectIdentifier aSN1ObjectIdentifier) {
        String digestName = MessageDigestUtils.getDigestName(aSN1ObjectIdentifier);
        int indexOf = digestName.indexOf(45);
        if (indexOf <= 0 || digestName.startsWith("SHA3")) {
            return digestName;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(digestName.substring(0, indexOf));
        stringBuilder.append(digestName.substring(indexOf + 1));
        return stringBuilder.toString();
    }

    static java.net.URI getOcspResponderURI(java.security.cert.X509Certificate r5) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = org.bouncycastle.asn1.x509.Extension.authorityInfoAccess;
        r0 = r0.getId();
        r5 = r5.getExtensionValue(r0);
        r0 = 0;
        if (r5 != 0) goto L_0x000e;
    L_0x000d:
        return r0;
    L_0x000e:
        r5 = org.bouncycastle.asn1.ASN1OctetString.getInstance(r5);
        r5 = r5.getOctets();
        r5 = org.bouncycastle.asn1.x509.AuthorityInformationAccess.getInstance(r5);
        r5 = r5.getAccessDescriptions();
        r1 = 0;
    L_0x001f:
        r2 = r5.length;
        if (r1 == r2) goto L_0x004e;
    L_0x0022:
        r2 = r5[r1];
        r3 = org.bouncycastle.asn1.x509.AccessDescription.id_ad_ocsp;
        r4 = r2.getAccessMethod();
        r3 = r3.equals(r4);
        if (r3 == 0) goto L_0x004b;
    L_0x0030:
        r2 = r2.getAccessLocation();
        r3 = r2.getTagNo();
        r4 = 6;
        if (r3 != r4) goto L_0x004b;
    L_0x003b:
        r3 = new java.net.URI;	 Catch:{ URISyntaxException -> 0x004b }
        r2 = r2.getName();	 Catch:{ URISyntaxException -> 0x004b }
        r2 = (org.bouncycastle.asn1.ASN1String) r2;	 Catch:{ URISyntaxException -> 0x004b }
        r2 = r2.getString();	 Catch:{ URISyntaxException -> 0x004b }
        r3.<init>(r2);	 Catch:{ URISyntaxException -> 0x004b }
        return r3;
    L_0x004b:
        r1 = r1 + 1;
        goto L_0x001f;
    L_0x004e:
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.jce.provider.ProvOcspRevocationChecker.getOcspResponderURI(java.security.cert.X509Certificate):java.net.URI");
    }

    private static String getSignatureName(AlgorithmIdentifier algorithmIdentifier) {
        ASN1Encodable parameters = algorithmIdentifier.getParameters();
        if (parameters == null || DERNull.INSTANCE.equals(parameters) || !algorithmIdentifier.getAlgorithm().equals(PKCSObjectIdentifiers.id_RSASSA_PSS)) {
            return oids.containsKey(algorithmIdentifier.getAlgorithm()) ? (String) oids.get(algorithmIdentifier.getAlgorithm()) : algorithmIdentifier.getAlgorithm().getId();
        } else {
            RSASSAPSSparams instance = RSASSAPSSparams.getInstance(parameters);
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(getDigestName(instance.getHashAlgorithm().getAlgorithm()));
            stringBuilder.append("WITHRSAANDMGF1");
            return stringBuilder.toString();
        }
    }

    private static X509Certificate getSignerCert(BasicOCSPResponse basicOCSPResponse, X509Certificate x509Certificate, X509Certificate x509Certificate2, JcaJceHelper jcaJceHelper) throws NoSuchProviderException, NoSuchAlgorithmException {
        ResponderID responderID = basicOCSPResponse.getTbsResponseData().getResponderID();
        byte[] keyHash = responderID.getKeyHash();
        if (keyHash != null) {
            MessageDigest createMessageDigest = jcaJceHelper.createMessageDigest("SHA1");
            if (x509Certificate2 != null && Arrays.areEqual(keyHash, calcKeyHash(createMessageDigest, x509Certificate2.getPublicKey()))) {
                return x509Certificate2;
            }
            if (x509Certificate != null && Arrays.areEqual(keyHash, calcKeyHash(createMessageDigest, x509Certificate.getPublicKey()))) {
                return x509Certificate;
            }
        }
        X500Name instance = X500Name.getInstance(BCStrictStyle.INSTANCE, responderID.getName());
        if (x509Certificate2 != null && instance.equals(X500Name.getInstance(BCStrictStyle.INSTANCE, x509Certificate2.getSubjectX500Principal().getEncoded()))) {
            return x509Certificate2;
        }
        if (x509Certificate != null && instance.equals(X500Name.getInstance(BCStrictStyle.INSTANCE, x509Certificate.getSubjectX500Principal().getEncoded()))) {
            return x509Certificate;
        }
        return null;
    }

    private static boolean responderMatches(ResponderID responderID, X509Certificate x509Certificate, JcaJceHelper jcaJceHelper) throws NoSuchProviderException, NoSuchAlgorithmException {
        byte[] keyHash = responderID.getKeyHash();
        return keyHash != null ? Arrays.areEqual(keyHash, calcKeyHash(jcaJceHelper.createMessageDigest("SHA1"), x509Certificate.getPublicKey())) : X500Name.getInstance(BCStrictStyle.INSTANCE, responderID.getName()).equals(X500Name.getInstance(BCStrictStyle.INSTANCE, x509Certificate.getSubjectX500Principal().getEncoded()));
    }

    static boolean validatedOcspResponse(BasicOCSPResponse basicOCSPResponse, PKIXCertRevocationCheckerParameters pKIXCertRevocationCheckerParameters, byte[] bArr, X509Certificate x509Certificate, JcaJceHelper jcaJceHelper) throws CertPathValidatorException {
        StringBuilder stringBuilder;
        String str = "OCSP response failure: ";
        try {
            ASN1Sequence certs = basicOCSPResponse.getCerts();
            Signature createSignature = jcaJceHelper.createSignature(getSignatureName(basicOCSPResponse.getSignatureAlgorithm()));
            x509Certificate = getSignerCert(basicOCSPResponse, pKIXCertRevocationCheckerParameters.getSigningCert(), x509Certificate, jcaJceHelper);
            if (x509Certificate == null) {
                if (certs == null) {
                    throw new CertPathValidatorException("OCSP responder certificate not found");
                }
            }
            if (x509Certificate != null) {
                createSignature.initVerify(x509Certificate.getPublicKey());
            } else {
                x509Certificate = (X509Certificate) jcaJceHelper.createCertificateFactory("X.509").generateCertificate(new ByteArrayInputStream(certs.getObjectAt(0).toASN1Primitive().getEncoded()));
                x509Certificate.verify(pKIXCertRevocationCheckerParameters.getSigningCert().getPublicKey());
                x509Certificate.checkValidity(pKIXCertRevocationCheckerParameters.getValidDate());
                if (responderMatches(basicOCSPResponse.getTbsResponseData().getResponderID(), x509Certificate, jcaJceHelper)) {
                    List extendedKeyUsage = x509Certificate.getExtendedKeyUsage();
                    if (extendedKeyUsage == null || !extendedKeyUsage.contains(KeyPurposeId.id_kp_OCSPSigning.getId())) {
                        throw new CertPathValidatorException("responder certificate not valid for signing OCSP responses", null, pKIXCertRevocationCheckerParameters.getCertPath(), pKIXCertRevocationCheckerParameters.getIndex());
                    }
                    createSignature.initVerify(x509Certificate);
                } else {
                    throw new CertPathValidatorException("responder certificate does not match responderID", null, pKIXCertRevocationCheckerParameters.getCertPath(), pKIXCertRevocationCheckerParameters.getIndex());
                }
            }
            createSignature.update(basicOCSPResponse.getTbsResponseData().getEncoded(ASN1Encoding.DER));
            if (!createSignature.verify(basicOCSPResponse.getSignature().getBytes())) {
                return false;
            }
            if (bArr != null) {
                if (!Arrays.areEqual(bArr, basicOCSPResponse.getTbsResponseData().getResponseExtensions().getExtension(OCSPObjectIdentifiers.id_pkix_ocsp_nonce).getExtnValue().getOctets())) {
                    throw new CertPathValidatorException("nonce mismatch in OCSP response", null, pKIXCertRevocationCheckerParameters.getCertPath(), pKIXCertRevocationCheckerParameters.getIndex());
                }
            }
            return true;
        } catch (CertPathValidatorException e) {
            throw e;
        } catch (Throwable e2) {
            stringBuilder = new StringBuilder();
            stringBuilder.append(str);
            stringBuilder.append(e2.getMessage());
            throw new CertPathValidatorException(stringBuilder.toString(), e2, pKIXCertRevocationCheckerParameters.getCertPath(), pKIXCertRevocationCheckerParameters.getIndex());
        } catch (Throwable e22) {
            stringBuilder = new StringBuilder();
            stringBuilder.append(str);
            stringBuilder.append(e22.getMessage());
            throw new CertPathValidatorException(stringBuilder.toString(), e22, pKIXCertRevocationCheckerParameters.getCertPath(), pKIXCertRevocationCheckerParameters.getIndex());
        }
    }

    public void check(java.security.cert.Certificate certificate) throws CertPathValidatorException {
        URI uri;
        List ocspExtensions;
        byte[] bArr;
        int i;
        byte[] value;
        Object obj;
        OCSPResponse instance;
        ASN1Integer aSN1Integer;
        ResponseBytes instance2;
        BasicOCSPResponse instance3;
        ASN1Sequence responses;
        CertID certID;
        int i2;
        SingleResponse instance4;
        ASN1GeneralizedTime nextUpdate;
        StringBuilder stringBuilder;
        X509Certificate x509Certificate = (X509Certificate) certificate;
        Map ocspResponses = this.parent.getOcspResponses();
        URI ocspResponder = this.parent.getOcspResponder();
        if (ocspResponder == null) {
            String str = this.ocspURL;
            if (str != null) {
                try {
                    uri = new URI(str);
                    if (ocspResponses.get(x509Certificate) == null || uri == null) {
                        ocspExtensions = this.parent.getOcspExtensions();
                        bArr = null;
                        for (i = 0; i != ocspExtensions.size(); i++) {
                            Extension extension;
                            extension = (Extension) ocspExtensions.get(i);
                            value = extension.getValue();
                            if (OCSPObjectIdentifiers.id_pkix_ocsp_nonce.getId().equals(extension.getId())) {
                                bArr = value;
                            }
                        }
                        obj = null;
                    } else {
                        if (this.ocspURL == null && this.parent.getOcspResponder() == null) {
                            if (!this.isEnabledOCSP) {
                                throw new RecoverableCertPathValidatorException("OCSP disabled by \"ocsp.enable\" setting", null, this.parameters.getCertPath(), this.parameters.getIndex());
                            }
                        }
                        try {
                            ocspResponses.put(x509Certificate, OcspCache.getOcspResponse(createCertID(new AlgorithmIdentifier(OIWObjectIdentifiers.idSHA1), extractCert(), new ASN1Integer(x509Certificate.getSerialNumber())), this.parameters, uri, this.parent.getOcspResponderCert(), this.parent.getOcspExtensions(), this.helper).getEncoded());
                            bArr = null;
                            obj = 1;
                        } catch (Throwable e) {
                            throw new CertPathValidatorException("unable to encode OCSP response", e, this.parameters.getCertPath(), this.parameters.getIndex());
                        }
                    }
                    if (ocspResponses.isEmpty()) {
                        instance = OCSPResponse.getInstance(ocspResponses.get(x509Certificate));
                        aSN1Integer = new ASN1Integer(x509Certificate.getSerialNumber());
                        if (instance != null) {
                            throw new RecoverableCertPathValidatorException("no OCSP response found for certificate", null, this.parameters.getCertPath(), this.parameters.getIndex());
                        } else if (instance.getResponseStatus().getIntValue() != 0) {
                            instance2 = ResponseBytes.getInstance(instance.getResponseBytes());
                            if (instance2.getResponseType().equals(OCSPObjectIdentifiers.id_pkix_ocsp_basic)) {
                                try {
                                    instance3 = BasicOCSPResponse.getInstance(instance2.getResponse().getOctets());
                                    if (obj != null || validatedOcspResponse(instance3, this.parameters, r3, this.parent.getOcspResponderCert(), this.helper)) {
                                        responses = ResponseData.getInstance(instance3.getTbsResponseData()).getResponses();
                                        certID = null;
                                        for (i2 = 0; i2 != responses.size(); i2++) {
                                            instance4 = SingleResponse.getInstance(responses.getObjectAt(i2));
                                            if (aSN1Integer.equals(instance4.getCertID().getSerialNumber())) {
                                                nextUpdate = instance4.getNextUpdate();
                                                if (nextUpdate != null) {
                                                    if (!this.parameters.getValidDate().after(nextUpdate.getDate())) {
                                                        throw new ExtCertPathValidatorException("OCSP response expired");
                                                    }
                                                }
                                                if (certID == null || !certID.getHashAlgorithm().equals(instance4.getCertID().getHashAlgorithm())) {
                                                    certID = createCertID(instance4.getCertID(), extractCert(), aSN1Integer);
                                                }
                                                if (certID.equals(instance4.getCertID())) {
                                                    if (instance4.getCertStatus().getTagNo() != 0) {
                                                        if (instance4.getCertStatus().getTagNo() != 1) {
                                                            RevokedInfo instance5 = RevokedInfo.getInstance(instance4.getCertStatus().getStatus());
                                                            CRLReason revocationReason = instance5.getRevocationReason();
                                                            StringBuilder stringBuilder2 = new StringBuilder();
                                                            stringBuilder2.append("certificate revoked, reason=(");
                                                            stringBuilder2.append(revocationReason);
                                                            stringBuilder2.append("), date=");
                                                            stringBuilder2.append(instance5.getRevocationTime().getDate());
                                                            throw new CertPathValidatorException(stringBuilder2.toString(), null, this.parameters.getCertPath(), this.parameters.getIndex());
                                                        }
                                                        throw new CertPathValidatorException("certificate revoked, details unknown", null, this.parameters.getCertPath(), this.parameters.getIndex());
                                                    }
                                                    return;
                                                }
                                            }
                                        }
                                    }
                                } catch (CertPathValidatorException e2) {
                                    throw e2;
                                } catch (Throwable e3) {
                                    throw new CertPathValidatorException("unable to process OCSP response", e3, this.parameters.getCertPath(), this.parameters.getIndex());
                                }
                            }
                        } else {
                            stringBuilder = new StringBuilder();
                            stringBuilder.append("OCSP response failed: ");
                            stringBuilder.append(instance.getResponseStatus().getValue());
                            throw new CertPathValidatorException(stringBuilder.toString(), null, this.parameters.getCertPath(), this.parameters.getIndex());
                        }
                    }
                    throw new RecoverableCertPathValidatorException("no OCSP response found for any certificate", null, this.parameters.getCertPath(), this.parameters.getIndex());
                } catch (Throwable e32) {
                    stringBuilder = new StringBuilder();
                    stringBuilder.append("configuration error: ");
                    stringBuilder.append(e32.getMessage());
                    throw new CertPathValidatorException(stringBuilder.toString(), e32, this.parameters.getCertPath(), this.parameters.getIndex());
                }
            }
            ocspResponder = getOcspResponderURI(x509Certificate);
        }
        uri = ocspResponder;
        if (ocspResponses.get(x509Certificate) == null) {
        }
        ocspExtensions = this.parent.getOcspExtensions();
        bArr = null;
        for (i = 0; i != ocspExtensions.size(); i++) {
            extension = (Extension) ocspExtensions.get(i);
            value = extension.getValue();
            if (OCSPObjectIdentifiers.id_pkix_ocsp_nonce.getId().equals(extension.getId())) {
                bArr = value;
            }
        }
        obj = null;
        if (ocspResponses.isEmpty()) {
            throw new RecoverableCertPathValidatorException("no OCSP response found for any certificate", null, this.parameters.getCertPath(), this.parameters.getIndex());
        }
        instance = OCSPResponse.getInstance(ocspResponses.get(x509Certificate));
        aSN1Integer = new ASN1Integer(x509Certificate.getSerialNumber());
        if (instance != null) {
            throw new RecoverableCertPathValidatorException("no OCSP response found for certificate", null, this.parameters.getCertPath(), this.parameters.getIndex());
        } else if (instance.getResponseStatus().getIntValue() != 0) {
            stringBuilder = new StringBuilder();
            stringBuilder.append("OCSP response failed: ");
            stringBuilder.append(instance.getResponseStatus().getValue());
            throw new CertPathValidatorException(stringBuilder.toString(), null, this.parameters.getCertPath(), this.parameters.getIndex());
        } else {
            instance2 = ResponseBytes.getInstance(instance.getResponseBytes());
            if (instance2.getResponseType().equals(OCSPObjectIdentifiers.id_pkix_ocsp_basic)) {
                instance3 = BasicOCSPResponse.getInstance(instance2.getResponse().getOctets());
                responses = ResponseData.getInstance(instance3.getTbsResponseData()).getResponses();
                certID = null;
                for (i2 = 0; i2 != responses.size(); i2++) {
                    instance4 = SingleResponse.getInstance(responses.getObjectAt(i2));
                    if (aSN1Integer.equals(instance4.getCertID().getSerialNumber())) {
                        nextUpdate = instance4.getNextUpdate();
                        if (nextUpdate != null) {
                            if (!this.parameters.getValidDate().after(nextUpdate.getDate())) {
                                throw new ExtCertPathValidatorException("OCSP response expired");
                            }
                        }
                        certID = createCertID(instance4.getCertID(), extractCert(), aSN1Integer);
                        if (certID.equals(instance4.getCertID())) {
                            if (instance4.getCertStatus().getTagNo() != 0) {
                                return;
                            }
                            if (instance4.getCertStatus().getTagNo() != 1) {
                                throw new CertPathValidatorException("certificate revoked, details unknown", null, this.parameters.getCertPath(), this.parameters.getIndex());
                            }
                            RevokedInfo instance52 = RevokedInfo.getInstance(instance4.getCertStatus().getStatus());
                            CRLReason revocationReason2 = instance52.getRevocationReason();
                            StringBuilder stringBuilder22 = new StringBuilder();
                            stringBuilder22.append("certificate revoked, reason=(");
                            stringBuilder22.append(revocationReason2);
                            stringBuilder22.append("), date=");
                            stringBuilder22.append(instance52.getRevocationTime().getDate());
                            throw new CertPathValidatorException(stringBuilder22.toString(), null, this.parameters.getCertPath(), this.parameters.getIndex());
                        }
                    }
                }
            }
        }
    }

    public List<CertPathValidatorException> getSoftFailExceptions() {
        return null;
    }

    public Set<String> getSupportedExtensions() {
        return null;
    }

    public void init(boolean z) throws CertPathValidatorException {
        if (z) {
            throw new CertPathValidatorException("forward checking not supported");
        }
        this.parameters = null;
        this.isEnabledOCSP = Properties.isOverrideSet("ocsp.enable");
        this.ocspURL = Properties.getPropertyValue("ocsp.responderURL");
    }

    public void initialize(PKIXCertRevocationCheckerParameters pKIXCertRevocationCheckerParameters) {
        this.parameters = pKIXCertRevocationCheckerParameters;
        this.isEnabledOCSP = Properties.isOverrideSet("ocsp.enable");
        this.ocspURL = Properties.getPropertyValue("ocsp.responderURL");
    }

    public boolean isForwardCheckingSupported() {
        return false;
    }

    public void setParameter(String str, Object obj) {
    }
}
