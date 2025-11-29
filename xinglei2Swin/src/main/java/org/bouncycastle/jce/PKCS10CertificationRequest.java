package org.bouncycastle.jce;

import java.io.IOException;
import java.security.AlgorithmParameters;
import java.security.GeneralSecurityException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.Signature;
import java.security.SignatureException;
import java.security.spec.PSSParameterSpec;
import java.util.HashSet;
import java.util.Hashtable;
import java.util.Set;
import javax.security.auth.x500.X500Principal;
import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.ASN1Encoding;
import org.bouncycastle.asn1.ASN1Integer;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.ASN1Set;
import org.bouncycastle.asn1.DERNull;
import org.bouncycastle.asn1.cryptopro.CryptoProObjectIdentifiers;
import org.bouncycastle.asn1.nist.NISTObjectIdentifiers;
import org.bouncycastle.asn1.oiw.OIWObjectIdentifiers;
import org.bouncycastle.asn1.pkcs.CertificationRequest;
import org.bouncycastle.asn1.pkcs.PKCSObjectIdentifiers;
import org.bouncycastle.asn1.pkcs.RSASSAPSSparams;
import org.bouncycastle.asn1.teletrust.TeleTrusTObjectIdentifiers;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import org.bouncycastle.asn1.x509.X509Name;
import org.bouncycastle.asn1.x9.X9ObjectIdentifiers;
import org.bouncycastle.jce.provider.BouncyCastleProvider;

public class PKCS10CertificationRequest extends CertificationRequest {
    private static Hashtable algorithms = new Hashtable();
    private static Hashtable keyAlgorithms = new Hashtable();
    private static Set noParams = new HashSet();
    private static Hashtable oids = new Hashtable();
    private static Hashtable params = new Hashtable();

    static {
        String str = "1.2.840.113549.1.1.2";
        algorithms.put("MD2WITHRSAENCRYPTION", new ASN1ObjectIdentifier(str));
        String str2 = "MD2WITHRSA";
        algorithms.put(str2, new ASN1ObjectIdentifier(str));
        String str3 = "1.2.840.113549.1.1.4";
        algorithms.put("MD5WITHRSAENCRYPTION", new ASN1ObjectIdentifier(str3));
        String str4 = "MD5WITHRSA";
        algorithms.put(str4, new ASN1ObjectIdentifier(str3));
        algorithms.put("RSAWITHMD5", new ASN1ObjectIdentifier(str3));
        String str5 = "1.2.840.113549.1.1.5";
        algorithms.put("SHA1WITHRSAENCRYPTION", new ASN1ObjectIdentifier(str5));
        String str6 = "SHA1WITHRSA";
        algorithms.put(str6, new ASN1ObjectIdentifier(str5));
        algorithms.put("SHA224WITHRSAENCRYPTION", PKCSObjectIdentifiers.sha224WithRSAEncryption);
        String str7 = "SHA224WITHRSA";
        algorithms.put(str7, PKCSObjectIdentifiers.sha224WithRSAEncryption);
        algorithms.put("SHA256WITHRSAENCRYPTION", PKCSObjectIdentifiers.sha256WithRSAEncryption);
        String str8 = "SHA256WITHRSA";
        algorithms.put(str8, PKCSObjectIdentifiers.sha256WithRSAEncryption);
        algorithms.put("SHA384WITHRSAENCRYPTION", PKCSObjectIdentifiers.sha384WithRSAEncryption);
        String str9 = "SHA384WITHRSA";
        algorithms.put(str9, PKCSObjectIdentifiers.sha384WithRSAEncryption);
        algorithms.put("SHA512WITHRSAENCRYPTION", PKCSObjectIdentifiers.sha512WithRSAEncryption);
        String str10 = "SHA512WITHRSA";
        algorithms.put(str10, PKCSObjectIdentifiers.sha512WithRSAEncryption);
        String str11 = "SHA1WITHRSAANDMGF1";
        algorithms.put(str11, PKCSObjectIdentifiers.id_RSASSA_PSS);
        String str12 = "SHA224WITHRSAANDMGF1";
        algorithms.put(str12, PKCSObjectIdentifiers.id_RSASSA_PSS);
        String str13 = "SHA256WITHRSAANDMGF1";
        algorithms.put(str13, PKCSObjectIdentifiers.id_RSASSA_PSS);
        algorithms.put("SHA384WITHRSAANDMGF1", PKCSObjectIdentifiers.id_RSASSA_PSS);
        algorithms.put("SHA512WITHRSAANDMGF1", PKCSObjectIdentifiers.id_RSASSA_PSS);
        algorithms.put("RSAWITHSHA1", new ASN1ObjectIdentifier(str5));
        algorithms.put("RIPEMD128WITHRSAENCRYPTION", TeleTrusTObjectIdentifiers.rsaSignatureWithripemd128);
        algorithms.put("RIPEMD128WITHRSA", TeleTrusTObjectIdentifiers.rsaSignatureWithripemd128);
        algorithms.put("RIPEMD160WITHRSAENCRYPTION", TeleTrusTObjectIdentifiers.rsaSignatureWithripemd160);
        algorithms.put("RIPEMD160WITHRSA", TeleTrusTObjectIdentifiers.rsaSignatureWithripemd160);
        algorithms.put("RIPEMD256WITHRSAENCRYPTION", TeleTrusTObjectIdentifiers.rsaSignatureWithripemd256);
        algorithms.put("RIPEMD256WITHRSA", TeleTrusTObjectIdentifiers.rsaSignatureWithripemd256);
        String str14 = "1.2.840.10040.4.3";
        String str15 = str13;
        str13 = "SHA1WITHDSA";
        algorithms.put(str13, new ASN1ObjectIdentifier(str14));
        String str16 = str12;
        algorithms.put("DSAWITHSHA1", new ASN1ObjectIdentifier(str14));
        algorithms.put("SHA224WITHDSA", NISTObjectIdentifiers.dsa_with_sha224);
        algorithms.put("SHA256WITHDSA", NISTObjectIdentifiers.dsa_with_sha256);
        algorithms.put("SHA384WITHDSA", NISTObjectIdentifiers.dsa_with_sha384);
        algorithms.put("SHA512WITHDSA", NISTObjectIdentifiers.dsa_with_sha512);
        algorithms.put("SHA1WITHECDSA", X9ObjectIdentifiers.ecdsa_with_SHA1);
        algorithms.put("SHA224WITHECDSA", X9ObjectIdentifiers.ecdsa_with_SHA224);
        algorithms.put("SHA256WITHECDSA", X9ObjectIdentifiers.ecdsa_with_SHA256);
        algorithms.put("SHA384WITHECDSA", X9ObjectIdentifiers.ecdsa_with_SHA384);
        algorithms.put("SHA512WITHECDSA", X9ObjectIdentifiers.ecdsa_with_SHA512);
        algorithms.put("ECDSAWITHSHA1", X9ObjectIdentifiers.ecdsa_with_SHA1);
        algorithms.put("GOST3411WITHGOST3410", CryptoProObjectIdentifiers.gostR3411_94_with_gostR3410_94);
        algorithms.put("GOST3410WITHGOST3411", CryptoProObjectIdentifiers.gostR3411_94_with_gostR3410_94);
        algorithms.put("GOST3411WITHECGOST3410", CryptoProObjectIdentifiers.gostR3411_94_with_gostR3410_2001);
        algorithms.put("GOST3411WITHECGOST3410-2001", CryptoProObjectIdentifiers.gostR3411_94_with_gostR3410_2001);
        algorithms.put("GOST3411WITHGOST3410-2001", CryptoProObjectIdentifiers.gostR3411_94_with_gostR3410_2001);
        oids.put(new ASN1ObjectIdentifier(str5), str6);
        oids.put(PKCSObjectIdentifiers.sha224WithRSAEncryption, str7);
        oids.put(PKCSObjectIdentifiers.sha256WithRSAEncryption, str8);
        oids.put(PKCSObjectIdentifiers.sha384WithRSAEncryption, str9);
        oids.put(PKCSObjectIdentifiers.sha512WithRSAEncryption, str10);
        oids.put(CryptoProObjectIdentifiers.gostR3411_94_with_gostR3410_94, "GOST3411WITHGOST3410");
        oids.put(CryptoProObjectIdentifiers.gostR3411_94_with_gostR3410_2001, "GOST3411WITHECGOST3410");
        oids.put(new ASN1ObjectIdentifier(str3), str4);
        oids.put(new ASN1ObjectIdentifier(str), str2);
        oids.put(new ASN1ObjectIdentifier(str14), str13);
        oids.put(X9ObjectIdentifiers.ecdsa_with_SHA1, "SHA1WITHECDSA");
        oids.put(X9ObjectIdentifiers.ecdsa_with_SHA224, "SHA224WITHECDSA");
        oids.put(X9ObjectIdentifiers.ecdsa_with_SHA256, "SHA256WITHECDSA");
        oids.put(X9ObjectIdentifiers.ecdsa_with_SHA384, "SHA384WITHECDSA");
        oids.put(X9ObjectIdentifiers.ecdsa_with_SHA512, "SHA512WITHECDSA");
        oids.put(OIWObjectIdentifiers.sha1WithRSA, str6);
        oids.put(OIWObjectIdentifiers.dsaWithSHA1, str13);
        oids.put(NISTObjectIdentifiers.dsa_with_sha224, "SHA224WITHDSA");
        oids.put(NISTObjectIdentifiers.dsa_with_sha256, "SHA256WITHDSA");
        keyAlgorithms.put(PKCSObjectIdentifiers.rsaEncryption, "RSA");
        keyAlgorithms.put(X9ObjectIdentifiers.id_dsa, "DSA");
        noParams.add(X9ObjectIdentifiers.ecdsa_with_SHA1);
        noParams.add(X9ObjectIdentifiers.ecdsa_with_SHA224);
        noParams.add(X9ObjectIdentifiers.ecdsa_with_SHA256);
        noParams.add(X9ObjectIdentifiers.ecdsa_with_SHA384);
        noParams.add(X9ObjectIdentifiers.ecdsa_with_SHA512);
        noParams.add(X9ObjectIdentifiers.id_dsa_with_sha1);
        noParams.add(OIWObjectIdentifiers.dsaWithSHA1);
        noParams.add(NISTObjectIdentifiers.dsa_with_sha224);
        noParams.add(NISTObjectIdentifiers.dsa_with_sha256);
        noParams.add(CryptoProObjectIdentifiers.gostR3411_94_with_gostR3410_94);
        noParams.add(CryptoProObjectIdentifiers.gostR3411_94_with_gostR3410_2001);
        params.put(str11, creatPSSParams(new AlgorithmIdentifier(OIWObjectIdentifiers.idSHA1, DERNull.INSTANCE), 20));
        str = str16;
        params.put(str, creatPSSParams(new AlgorithmIdentifier(NISTObjectIdentifiers.id_sha224, DERNull.INSTANCE), 28));
        str = str15;
        params.put(str, creatPSSParams(new AlgorithmIdentifier(NISTObjectIdentifiers.id_sha256, DERNull.INSTANCE), 32));
        str = "SHA384WITHRSAANDMGF1";
        params.put(str, creatPSSParams(new AlgorithmIdentifier(NISTObjectIdentifiers.id_sha384, DERNull.INSTANCE), 48));
        str = "SHA512WITHRSAANDMGF1";
        params.put(str, creatPSSParams(new AlgorithmIdentifier(NISTObjectIdentifiers.id_sha512, DERNull.INSTANCE), 64));
    }

    public PKCS10CertificationRequest(String str, X500Principal x500Principal, PublicKey publicKey, ASN1Set aSN1Set, PrivateKey privateKey) throws NoSuchAlgorithmException, NoSuchProviderException, InvalidKeyException, SignatureException {
        this(str, convertName(x500Principal), publicKey, aSN1Set, privateKey, BouncyCastleProvider.PROVIDER_NAME);
    }

    public PKCS10CertificationRequest(String str, X500Principal x500Principal, PublicKey publicKey, ASN1Set aSN1Set, PrivateKey privateKey, String str2) throws NoSuchAlgorithmException, NoSuchProviderException, InvalidKeyException, SignatureException {
        this(str, convertName(x500Principal), publicKey, aSN1Set, privateKey, str2);
    }

    public PKCS10CertificationRequest(String str, X509Name x509Name, PublicKey publicKey, ASN1Set aSN1Set, PrivateKey privateKey) throws NoSuchAlgorithmException, NoSuchProviderException, InvalidKeyException, SignatureException {
        this(str, x509Name, publicKey, aSN1Set, privateKey, BouncyCastleProvider.PROVIDER_NAME);
    }

    public PKCS10CertificationRequest(java.lang.String r5, org.bouncycastle.asn1.x509.X509Name r6, java.security.PublicKey r7, org.bouncycastle.asn1.ASN1Set r8, java.security.PrivateKey r9, java.lang.String r10) throws java.security.NoSuchAlgorithmException, java.security.NoSuchProviderException, java.security.InvalidKeyException, java.security.SignatureException {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r4 = this;
        r4.<init>();
        r0 = org.bouncycastle.util.Strings.toUpperCase(r5);
        r1 = algorithms;
        r1 = r1.get(r0);
        r1 = (org.bouncycastle.asn1.ASN1ObjectIdentifier) r1;
        if (r1 != 0) goto L_0x001f;
    L_0x0011:
        r1 = new org.bouncycastle.asn1.ASN1ObjectIdentifier;	 Catch:{ Exception -> 0x0017 }
        r1.<init>(r0);	 Catch:{ Exception -> 0x0017 }
        goto L_0x001f;
    L_0x0017:
        r5 = new java.lang.IllegalArgumentException;
        r6 = "Unknown signature type requested";
        r5.<init>(r6);
        throw r5;
    L_0x001f:
        if (r6 == 0) goto L_0x00b5;
    L_0x0021:
        if (r7 == 0) goto L_0x00ad;
    L_0x0023:
        r2 = noParams;
        r2 = r2.contains(r1);
        if (r2 == 0) goto L_0x0033;
    L_0x002b:
        r0 = new org.bouncycastle.asn1.x509.AlgorithmIdentifier;
        r0.<init>(r1);
    L_0x0030:
        r4.sigAlgId = r0;
        goto L_0x0053;
    L_0x0033:
        r2 = params;
        r2 = r2.containsKey(r0);
        if (r2 == 0) goto L_0x004b;
    L_0x003b:
        r2 = new org.bouncycastle.asn1.x509.AlgorithmIdentifier;
        r3 = params;
        r0 = r3.get(r0);
        r0 = (org.bouncycastle.asn1.ASN1Encodable) r0;
        r2.<init>(r1, r0);
        r4.sigAlgId = r2;
        goto L_0x0053;
    L_0x004b:
        r0 = new org.bouncycastle.asn1.x509.AlgorithmIdentifier;
        r2 = org.bouncycastle.asn1.DERNull.INSTANCE;
        r0.<init>(r1, r2);
        goto L_0x0030;
    L_0x0053:
        r7 = r7.getEncoded();	 Catch:{ IOException -> 0x00a5 }
        r7 = org.bouncycastle.asn1.ASN1Primitive.fromByteArray(r7);	 Catch:{ IOException -> 0x00a5 }
        r7 = (org.bouncycastle.asn1.ASN1Sequence) r7;	 Catch:{ IOException -> 0x00a5 }
        r0 = new org.bouncycastle.asn1.pkcs.CertificationRequestInfo;	 Catch:{ IOException -> 0x00a5 }
        r7 = org.bouncycastle.asn1.x509.SubjectPublicKeyInfo.getInstance(r7);	 Catch:{ IOException -> 0x00a5 }
        r0.<init>(r6, r7, r8);	 Catch:{ IOException -> 0x00a5 }
        r4.reqInfo = r0;	 Catch:{ IOException -> 0x00a5 }
        if (r10 != 0) goto L_0x006f;
    L_0x006a:
        r5 = java.security.Signature.getInstance(r5);
        goto L_0x0073;
    L_0x006f:
        r5 = java.security.Signature.getInstance(r5, r10);
    L_0x0073:
        r5.initSign(r9);
        r6 = r4.reqInfo;	 Catch:{ Exception -> 0x008d }
        r7 = "DER";	 Catch:{ Exception -> 0x008d }
        r6 = r6.getEncoded(r7);	 Catch:{ Exception -> 0x008d }
        r5.update(r6);	 Catch:{ Exception -> 0x008d }
        r6 = new org.bouncycastle.asn1.DERBitString;
        r5 = r5.sign();
        r6.<init>(r5);
        r4.sigBits = r6;
        return;
    L_0x008d:
        r5 = move-exception;
        r6 = new java.lang.IllegalArgumentException;
        r7 = new java.lang.StringBuilder;
        r7.<init>();
        r8 = "exception encoding TBS cert request - ";
        r7.append(r8);
        r7.append(r5);
        r5 = r7.toString();
        r6.<init>(r5);
        throw r6;
    L_0x00a5:
        r5 = new java.lang.IllegalArgumentException;
        r6 = "can't encode public key";
        r5.<init>(r6);
        throw r5;
    L_0x00ad:
        r5 = new java.lang.IllegalArgumentException;
        r6 = "public key must not be null";
        r5.<init>(r6);
        throw r5;
    L_0x00b5:
        r5 = new java.lang.IllegalArgumentException;
        r6 = "subject must not be null";
        r5.<init>(r6);
        goto L_0x00be;
    L_0x00bd:
        throw r5;
    L_0x00be:
        goto L_0x00bd;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.jce.PKCS10CertificationRequest.<init>(java.lang.String, org.bouncycastle.asn1.x509.X509Name, java.security.PublicKey, org.bouncycastle.asn1.ASN1Set, java.security.PrivateKey, java.lang.String):void");
    }

    public PKCS10CertificationRequest(ASN1Sequence aSN1Sequence) {
        super(aSN1Sequence);
    }

    public PKCS10CertificationRequest(byte[] bArr) {
        super(toDERSequence(bArr));
    }

    private static org.bouncycastle.asn1.x509.X509Name convertName(javax.security.auth.x500.X500Principal r1) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = new org.bouncycastle.jce.X509Principal;	 Catch:{ IOException -> 0x000a }
        r1 = r1.getEncoded();	 Catch:{ IOException -> 0x000a }
        r0.<init>(r1);	 Catch:{ IOException -> 0x000a }
        return r0;
    L_0x000a:
        r1 = new java.lang.IllegalArgumentException;
        r0 = "can't convert name";
        r1.<init>(r0);
        throw r1;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.jce.PKCS10CertificationRequest.convertName(javax.security.auth.x500.X500Principal):org.bouncycastle.asn1.x509.X509Name");
    }

    private static RSASSAPSSparams creatPSSParams(AlgorithmIdentifier algorithmIdentifier, int i) {
        return new RSASSAPSSparams(algorithmIdentifier, new AlgorithmIdentifier(PKCSObjectIdentifiers.id_mgf1, algorithmIdentifier), new ASN1Integer((long) i), new ASN1Integer(1));
    }

    private static String getDigestAlgName(ASN1ObjectIdentifier aSN1ObjectIdentifier) {
        return PKCSObjectIdentifiers.md5.equals(aSN1ObjectIdentifier) ? "MD5" : OIWObjectIdentifiers.idSHA1.equals(aSN1ObjectIdentifier) ? "SHA1" : NISTObjectIdentifiers.id_sha224.equals(aSN1ObjectIdentifier) ? "SHA224" : NISTObjectIdentifiers.id_sha256.equals(aSN1ObjectIdentifier) ? "SHA256" : NISTObjectIdentifiers.id_sha384.equals(aSN1ObjectIdentifier) ? "SHA384" : NISTObjectIdentifiers.id_sha512.equals(aSN1ObjectIdentifier) ? "SHA512" : TeleTrusTObjectIdentifiers.ripemd128.equals(aSN1ObjectIdentifier) ? "RIPEMD128" : TeleTrusTObjectIdentifiers.ripemd160.equals(aSN1ObjectIdentifier) ? "RIPEMD160" : TeleTrusTObjectIdentifiers.ripemd256.equals(aSN1ObjectIdentifier) ? "RIPEMD256" : CryptoProObjectIdentifiers.gostR3411.equals(aSN1ObjectIdentifier) ? "GOST3411" : aSN1ObjectIdentifier.getId();
    }

    static String getSignatureName(AlgorithmIdentifier algorithmIdentifier) {
        ASN1Encodable parameters = algorithmIdentifier.getParameters();
        if (parameters == null || DERNull.INSTANCE.equals(parameters) || !algorithmIdentifier.getAlgorithm().equals(PKCSObjectIdentifiers.id_RSASSA_PSS)) {
            return algorithmIdentifier.getAlgorithm().getId();
        }
        RSASSAPSSparams instance = RSASSAPSSparams.getInstance(parameters);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(getDigestAlgName(instance.getHashAlgorithm().getAlgorithm()));
        stringBuilder.append("withRSAandMGF1");
        return stringBuilder.toString();
    }

    private void setSignatureParameters(Signature signature, ASN1Encodable aSN1Encodable) throws NoSuchAlgorithmException, SignatureException, InvalidKeyException {
        StringBuilder stringBuilder;
        if (aSN1Encodable != null && !DERNull.INSTANCE.equals(aSN1Encodable)) {
            AlgorithmParameters instance = AlgorithmParameters.getInstance(signature.getAlgorithm(), signature.getProvider());
            try {
                instance.init(aSN1Encodable.toASN1Primitive().getEncoded(ASN1Encoding.DER));
                if (signature.getAlgorithm().endsWith("MGF1")) {
                    try {
                        signature.setParameter(instance.getParameterSpec(PSSParameterSpec.class));
                    } catch (GeneralSecurityException e) {
                        stringBuilder = new StringBuilder();
                        stringBuilder.append("Exception extracting parameters: ");
                        stringBuilder.append(e.getMessage());
                        throw new SignatureException(stringBuilder.toString());
                    }
                }
            } catch (IOException e2) {
                stringBuilder = new StringBuilder();
                stringBuilder.append("IOException decoding parameters: ");
                stringBuilder.append(e2.getMessage());
                throw new SignatureException(stringBuilder.toString());
            }
        }
    }

    private static org.bouncycastle.asn1.ASN1Sequence toDERSequence(byte[] r1) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = new org.bouncycastle.asn1.ASN1InputStream;	 Catch:{ Exception -> 0x000c }
        r0.<init>(r1);	 Catch:{ Exception -> 0x000c }
        r1 = r0.readObject();	 Catch:{ Exception -> 0x000c }
        r1 = (org.bouncycastle.asn1.ASN1Sequence) r1;	 Catch:{ Exception -> 0x000c }
        return r1;
    L_0x000c:
        r1 = new java.lang.IllegalArgumentException;
        r0 = "badly encoded request";
        r1.<init>(r0);
        throw r1;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.jce.PKCS10CertificationRequest.toDERSequence(byte[]):org.bouncycastle.asn1.ASN1Sequence");
    }

    public byte[] getEncoded() {
        try {
            return getEncoded(ASN1Encoding.DER);
        } catch (IOException e) {
            throw new RuntimeException(e.toString());
        }
    }

    public PublicKey getPublicKey() throws NoSuchAlgorithmException, NoSuchProviderException, InvalidKeyException {
        return getPublicKey(BouncyCastleProvider.PROVIDER_NAME);
    }

    public java.security.PublicKey getPublicKey(java.lang.String r7) throws java.security.NoSuchAlgorithmException, java.security.NoSuchProviderException, java.security.InvalidKeyException {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r6 = this;
        r0 = "error decoding public key";
        r1 = r6.reqInfo;
        r1 = r1.getSubjectPublicKeyInfo();
        r2 = new java.security.spec.X509EncodedKeySpec;	 Catch:{ InvalidKeySpecException -> 0x0072, IOException -> 0x006c }
        r3 = new org.bouncycastle.asn1.DERBitString;	 Catch:{ InvalidKeySpecException -> 0x0072, IOException -> 0x006c }
        r3.<init>(r1);	 Catch:{ InvalidKeySpecException -> 0x0072, IOException -> 0x006c }
        r3 = r3.getOctets();	 Catch:{ InvalidKeySpecException -> 0x0072, IOException -> 0x006c }
        r2.<init>(r3);	 Catch:{ InvalidKeySpecException -> 0x0072, IOException -> 0x006c }
        r1 = r1.getAlgorithm();	 Catch:{ InvalidKeySpecException -> 0x0072, IOException -> 0x006c }
        if (r7 != 0) goto L_0x002d;
    L_0x001c:
        r3 = r1.getAlgorithm();	 Catch:{ NoSuchAlgorithmException -> 0x003e }
        r3 = r3.getId();	 Catch:{ NoSuchAlgorithmException -> 0x003e }
        r3 = java.security.KeyFactory.getInstance(r3);	 Catch:{ NoSuchAlgorithmException -> 0x003e }
        r7 = r3.generatePublic(r2);	 Catch:{ NoSuchAlgorithmException -> 0x003e }
        return r7;	 Catch:{ NoSuchAlgorithmException -> 0x003e }
    L_0x002d:
        r3 = r1.getAlgorithm();	 Catch:{ NoSuchAlgorithmException -> 0x003e }
        r3 = r3.getId();	 Catch:{ NoSuchAlgorithmException -> 0x003e }
        r3 = java.security.KeyFactory.getInstance(r3, r7);	 Catch:{ NoSuchAlgorithmException -> 0x003e }
        r7 = r3.generatePublic(r2);	 Catch:{ NoSuchAlgorithmException -> 0x003e }
        return r7;
    L_0x003e:
        r3 = move-exception;
        r4 = keyAlgorithms;	 Catch:{ InvalidKeySpecException -> 0x0072, IOException -> 0x006c }
        r5 = r1.getAlgorithm();	 Catch:{ InvalidKeySpecException -> 0x0072, IOException -> 0x006c }
        r4 = r4.get(r5);	 Catch:{ InvalidKeySpecException -> 0x0072, IOException -> 0x006c }
        if (r4 == 0) goto L_0x006b;	 Catch:{ InvalidKeySpecException -> 0x0072, IOException -> 0x006c }
    L_0x004b:
        r3 = keyAlgorithms;	 Catch:{ InvalidKeySpecException -> 0x0072, IOException -> 0x006c }
        r1 = r1.getAlgorithm();	 Catch:{ InvalidKeySpecException -> 0x0072, IOException -> 0x006c }
        r1 = r3.get(r1);	 Catch:{ InvalidKeySpecException -> 0x0072, IOException -> 0x006c }
        r1 = (java.lang.String) r1;	 Catch:{ InvalidKeySpecException -> 0x0072, IOException -> 0x006c }
        if (r7 != 0) goto L_0x0062;	 Catch:{ InvalidKeySpecException -> 0x0072, IOException -> 0x006c }
    L_0x0059:
        r7 = java.security.KeyFactory.getInstance(r1);	 Catch:{ InvalidKeySpecException -> 0x0072, IOException -> 0x006c }
        r7 = r7.generatePublic(r2);	 Catch:{ InvalidKeySpecException -> 0x0072, IOException -> 0x006c }
        return r7;	 Catch:{ InvalidKeySpecException -> 0x0072, IOException -> 0x006c }
    L_0x0062:
        r7 = java.security.KeyFactory.getInstance(r1, r7);	 Catch:{ InvalidKeySpecException -> 0x0072, IOException -> 0x006c }
        r7 = r7.generatePublic(r2);	 Catch:{ InvalidKeySpecException -> 0x0072, IOException -> 0x006c }
        return r7;	 Catch:{ InvalidKeySpecException -> 0x0072, IOException -> 0x006c }
    L_0x006b:
        throw r3;	 Catch:{ InvalidKeySpecException -> 0x0072, IOException -> 0x006c }
    L_0x006c:
        r7 = new java.security.InvalidKeyException;
        r7.<init>(r0);
        throw r7;
    L_0x0072:
        r7 = new java.security.InvalidKeyException;
        r7.<init>(r0);
        throw r7;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.jce.PKCS10CertificationRequest.getPublicKey(java.lang.String):java.security.PublicKey");
    }

    public boolean verify() throws NoSuchAlgorithmException, NoSuchProviderException, InvalidKeyException, SignatureException {
        return verify(BouncyCastleProvider.PROVIDER_NAME);
    }

    public boolean verify(String str) throws NoSuchAlgorithmException, NoSuchProviderException, InvalidKeyException, SignatureException {
        return verify(getPublicKey(str), str);
    }

    public boolean verify(PublicKey publicKey, String str) throws NoSuchAlgorithmException, NoSuchProviderException, InvalidKeyException, SignatureException {
        Signature instance;
        if (str == null) {
            try {
                instance = Signature.getInstance(getSignatureName(this.sigAlgId));
            } catch (NoSuchAlgorithmException e) {
                if (oids.get(this.sigAlgId.getAlgorithm()) != null) {
                    String str2 = (String) oids.get(this.sigAlgId.getAlgorithm());
                    instance = str == null ? Signature.getInstance(str2) : Signature.getInstance(str2, str);
                } else {
                    throw e;
                }
            }
        }
        instance = Signature.getInstance(getSignatureName(this.sigAlgId), str);
        setSignatureParameters(instance, this.sigAlgId.getParameters());
        instance.initVerify(publicKey);
        try {
            instance.update(this.reqInfo.getEncoded(ASN1Encoding.DER));
            return instance.verify(this.sigBits.getOctets());
        } catch (Exception e2) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("exception encoding TBS cert request - ");
            stringBuilder.append(e2);
            throw new SignatureException(stringBuilder.toString());
        }
    }
}
