package org.bouncycastle.cert.crmf.jcajce;

import com.amazonaws.services.s3.internal.crypto.JceEncryptionConstants;
import java.security.AlgorithmParameters;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.PublicKey;
import java.security.spec.InvalidParameterSpecException;
import java.security.spec.X509EncodedKeySpec;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.ASN1Null;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.ASN1OctetString;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.DERNull;
import org.bouncycastle.asn1.iana.IANAObjectIdentifiers;
import org.bouncycastle.asn1.nist.NISTObjectIdentifiers;
import org.bouncycastle.asn1.oiw.OIWObjectIdentifiers;
import org.bouncycastle.asn1.pkcs.PKCSObjectIdentifiers;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import org.bouncycastle.asn1.x509.SubjectPublicKeyInfo;
import org.bouncycastle.asn1.x9.X9ObjectIdentifiers;
import org.bouncycastle.cert.crmf.CRMFException;
import org.bouncycastle.cms.CMSAlgorithm;
import org.bouncycastle.jcajce.util.AlgorithmParametersUtils;
import org.bouncycastle.jcajce.util.JcaJceHelper;

class CRMFHelper {
    protected static final Map BASE_CIPHER_NAMES = new HashMap();
    protected static final Map CIPHER_ALG_NAMES = new HashMap();
    protected static final Map DIGEST_ALG_NAMES = new HashMap();
    protected static final Map KEY_ALG_NAMES = new HashMap();
    protected static final Map MAC_ALG_NAMES = new HashMap();
    private JcaJceHelper helper;

    interface JCECallback {
        Object doInJCE() throws CRMFException, InvalidAlgorithmParameterException, InvalidKeyException, InvalidParameterSpecException, NoSuchAlgorithmException, NoSuchPaddingException, NoSuchProviderException;
    }

    static {
        BASE_CIPHER_NAMES.put(PKCSObjectIdentifiers.des_EDE3_CBC, "DESEDE");
        Map map = BASE_CIPHER_NAMES;
        ASN1ObjectIdentifier aSN1ObjectIdentifier = NISTObjectIdentifiers.id_aes128_CBC;
        String str = JceEncryptionConstants.SYMMETRIC_KEY_ALGORITHM;
        map.put(aSN1ObjectIdentifier, str);
        BASE_CIPHER_NAMES.put(NISTObjectIdentifiers.id_aes192_CBC, str);
        BASE_CIPHER_NAMES.put(NISTObjectIdentifiers.id_aes256_CBC, str);
        CIPHER_ALG_NAMES.put(CMSAlgorithm.DES_EDE3_CBC, "DESEDE/CBC/PKCS5Padding");
        map = CIPHER_ALG_NAMES;
        aSN1ObjectIdentifier = CMSAlgorithm.AES128_CBC;
        str = JceEncryptionConstants.SYMMETRIC_CIPHER_METHOD;
        map.put(aSN1ObjectIdentifier, str);
        CIPHER_ALG_NAMES.put(CMSAlgorithm.AES192_CBC, str);
        CIPHER_ALG_NAMES.put(CMSAlgorithm.AES256_CBC, str);
        CIPHER_ALG_NAMES.put(new ASN1ObjectIdentifier(PKCSObjectIdentifiers.rsaEncryption.getId()), "RSA/ECB/PKCS1Padding");
        DIGEST_ALG_NAMES.put(OIWObjectIdentifiers.idSHA1, "SHA1");
        DIGEST_ALG_NAMES.put(NISTObjectIdentifiers.id_sha224, "SHA224");
        DIGEST_ALG_NAMES.put(NISTObjectIdentifiers.id_sha256, "SHA256");
        DIGEST_ALG_NAMES.put(NISTObjectIdentifiers.id_sha384, "SHA384");
        DIGEST_ALG_NAMES.put(NISTObjectIdentifiers.id_sha512, "SHA512");
        str = "HMACSHA1";
        MAC_ALG_NAMES.put(IANAObjectIdentifiers.hmacSHA1, str);
        MAC_ALG_NAMES.put(PKCSObjectIdentifiers.id_hmacWithSHA1, str);
        MAC_ALG_NAMES.put(PKCSObjectIdentifiers.id_hmacWithSHA224, "HMACSHA224");
        MAC_ALG_NAMES.put(PKCSObjectIdentifiers.id_hmacWithSHA256, "HMACSHA256");
        MAC_ALG_NAMES.put(PKCSObjectIdentifiers.id_hmacWithSHA384, "HMACSHA384");
        MAC_ALG_NAMES.put(PKCSObjectIdentifiers.id_hmacWithSHA512, "HMACSHA512");
        KEY_ALG_NAMES.put(PKCSObjectIdentifiers.rsaEncryption, "RSA");
        KEY_ALG_NAMES.put(X9ObjectIdentifiers.id_dsa, "DSA");
    }

    CRMFHelper(JcaJceHelper jcaJceHelper) {
        this.helper = jcaJceHelper;
    }

    static Object execute(JCECallback jCECallback) throws CRMFException {
        try {
            return jCECallback.doInJCE();
        } catch (Throwable e) {
            throw new CRMFException("can't find algorithm.", e);
        } catch (Throwable e2) {
            throw new CRMFException("key invalid in message.", e2);
        } catch (Throwable e22) {
            throw new CRMFException("can't find provider.", e22);
        } catch (Throwable e222) {
            throw new CRMFException("required padding not supported.", e222);
        } catch (Throwable e2222) {
            throw new CRMFException("algorithm parameters invalid.", e2222);
        } catch (Throwable e22222) {
            throw new CRMFException("MAC algorithm parameter spec invalid.", e22222);
        }
    }

    java.security.AlgorithmParameterGenerator createAlgorithmParameterGenerator(org.bouncycastle.asn1.ASN1ObjectIdentifier r3) throws java.security.GeneralSecurityException {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r2 = this;
        r0 = BASE_CIPHER_NAMES;
        r0 = r0.get(r3);
        r0 = (java.lang.String) r0;
        if (r0 == 0) goto L_0x0011;
    L_0x000a:
        r1 = r2.helper;	 Catch:{ NoSuchAlgorithmException -> 0x0011 }
        r3 = r1.createAlgorithmParameterGenerator(r0);	 Catch:{ NoSuchAlgorithmException -> 0x0011 }
        return r3;
    L_0x0011:
        r0 = r2.helper;
        r3 = r3.getId();
        r3 = r0.createAlgorithmParameterGenerator(r3);
        return r3;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.cert.crmf.jcajce.CRMFHelper.createAlgorithmParameterGenerator(org.bouncycastle.asn1.ASN1ObjectIdentifier):java.security.AlgorithmParameterGenerator");
    }

    java.security.AlgorithmParameters createAlgorithmParameters(org.bouncycastle.asn1.ASN1ObjectIdentifier r3) throws java.security.NoSuchAlgorithmException, java.security.NoSuchProviderException {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r2 = this;
        r0 = BASE_CIPHER_NAMES;
        r0 = r0.get(r3);
        r0 = (java.lang.String) r0;
        if (r0 == 0) goto L_0x0011;
    L_0x000a:
        r1 = r2.helper;	 Catch:{ NoSuchAlgorithmException -> 0x0011 }
        r3 = r1.createAlgorithmParameters(r0);	 Catch:{ NoSuchAlgorithmException -> 0x0011 }
        return r3;
    L_0x0011:
        r0 = r2.helper;
        r3 = r3.getId();
        r3 = r0.createAlgorithmParameters(r3);
        return r3;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.cert.crmf.jcajce.CRMFHelper.createAlgorithmParameters(org.bouncycastle.asn1.ASN1ObjectIdentifier):java.security.AlgorithmParameters");
    }

    javax.crypto.Cipher createCipher(org.bouncycastle.asn1.ASN1ObjectIdentifier r4) throws org.bouncycastle.cert.crmf.CRMFException {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r3 = this;
        r0 = CIPHER_ALG_NAMES;	 Catch:{ GeneralSecurityException -> 0x001c }
        r0 = r0.get(r4);	 Catch:{ GeneralSecurityException -> 0x001c }
        r0 = (java.lang.String) r0;	 Catch:{ GeneralSecurityException -> 0x001c }
        if (r0 == 0) goto L_0x0011;
    L_0x000a:
        r1 = r3.helper;	 Catch:{ NoSuchAlgorithmException -> 0x0011 }
        r4 = r1.createCipher(r0);	 Catch:{ NoSuchAlgorithmException -> 0x0011 }
        return r4;
    L_0x0011:
        r0 = r3.helper;	 Catch:{ GeneralSecurityException -> 0x001c }
        r4 = r4.getId();	 Catch:{ GeneralSecurityException -> 0x001c }
        r4 = r0.createCipher(r4);	 Catch:{ GeneralSecurityException -> 0x001c }
        return r4;
    L_0x001c:
        r4 = move-exception;
        r0 = new org.bouncycastle.cert.crmf.CRMFException;
        r1 = new java.lang.StringBuilder;
        r1.<init>();
        r2 = "cannot create cipher: ";
        r1.append(r2);
        r2 = r4.getMessage();
        r1.append(r2);
        r1 = r1.toString();
        r0.<init>(r1, r4);
        throw r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.cert.crmf.jcajce.CRMFHelper.createCipher(org.bouncycastle.asn1.ASN1ObjectIdentifier):javax.crypto.Cipher");
    }

    Cipher createContentCipher(final Key key, final AlgorithmIdentifier algorithmIdentifier) throws CRMFException {
        return (Cipher) execute(new JCECallback() {
            public Object doInJCE() throws CRMFException, InvalidAlgorithmParameterException, InvalidKeyException, InvalidParameterSpecException, NoSuchAlgorithmException, NoSuchPaddingException, NoSuchProviderException {
                Cipher createCipher = CRMFHelper.this.createCipher(algorithmIdentifier.getAlgorithm());
                ASN1Primitive aSN1Primitive = (ASN1Primitive) algorithmIdentifier.getParameters();
                ASN1Primitive algorithm = algorithmIdentifier.getAlgorithm();
                if (aSN1Primitive == null || (aSN1Primitive instanceof ASN1Null)) {
                    if (!(algorithm.equals(CMSAlgorithm.DES_EDE3_CBC) || algorithm.equals(CMSAlgorithm.IDEA_CBC))) {
                        if (!algorithm.equals(CMSAlgorithm.CAST5_CBC)) {
                            createCipher.init(2, key);
                        }
                    }
                    createCipher.init(2, key, new IvParameterSpec(new byte[8]));
                } else {
                    try {
                        AlgorithmParameters createAlgorithmParameters = CRMFHelper.this.createAlgorithmParameters(algorithmIdentifier.getAlgorithm());
                        AlgorithmParametersUtils.loadParameters(createAlgorithmParameters, aSN1Primitive);
                        createCipher.init(2, key, createAlgorithmParameters);
                    } catch (Throwable e) {
                        throw new CRMFException("error decoding algorithm parameters.", e);
                    } catch (NoSuchAlgorithmException e2) {
                        if (!(algorithm.equals(CMSAlgorithm.DES_EDE3_CBC) || algorithm.equals(CMSAlgorithm.IDEA_CBC) || algorithm.equals(CMSAlgorithm.AES128_CBC) || algorithm.equals(CMSAlgorithm.AES192_CBC))) {
                            if (!algorithm.equals(CMSAlgorithm.AES256_CBC)) {
                                throw e2;
                            }
                        }
                        createCipher.init(2, key, new IvParameterSpec(ASN1OctetString.getInstance(aSN1Primitive).getOctets()));
                    }
                }
                return createCipher;
            }
        });
    }

    java.security.MessageDigest createDigest(org.bouncycastle.asn1.ASN1ObjectIdentifier r4) throws org.bouncycastle.cert.crmf.CRMFException {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r3 = this;
        r0 = DIGEST_ALG_NAMES;	 Catch:{ GeneralSecurityException -> 0x001c }
        r0 = r0.get(r4);	 Catch:{ GeneralSecurityException -> 0x001c }
        r0 = (java.lang.String) r0;	 Catch:{ GeneralSecurityException -> 0x001c }
        if (r0 == 0) goto L_0x0011;
    L_0x000a:
        r1 = r3.helper;	 Catch:{ NoSuchAlgorithmException -> 0x0011 }
        r4 = r1.createMessageDigest(r0);	 Catch:{ NoSuchAlgorithmException -> 0x0011 }
        return r4;
    L_0x0011:
        r0 = r3.helper;	 Catch:{ GeneralSecurityException -> 0x001c }
        r4 = r4.getId();	 Catch:{ GeneralSecurityException -> 0x001c }
        r4 = r0.createMessageDigest(r4);	 Catch:{ GeneralSecurityException -> 0x001c }
        return r4;
    L_0x001c:
        r4 = move-exception;
        r0 = new org.bouncycastle.cert.crmf.CRMFException;
        r1 = new java.lang.StringBuilder;
        r1.<init>();
        r2 = "cannot create cipher: ";
        r1.append(r2);
        r2 = r4.getMessage();
        r1.append(r2);
        r1 = r1.toString();
        r0.<init>(r1, r4);
        throw r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.cert.crmf.jcajce.CRMFHelper.createDigest(org.bouncycastle.asn1.ASN1ObjectIdentifier):java.security.MessageDigest");
    }

    java.security.KeyFactory createKeyFactory(org.bouncycastle.asn1.ASN1ObjectIdentifier r4) throws org.bouncycastle.cert.crmf.CRMFException {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r3 = this;
        r0 = KEY_ALG_NAMES;	 Catch:{ GeneralSecurityException -> 0x001c }
        r0 = r0.get(r4);	 Catch:{ GeneralSecurityException -> 0x001c }
        r0 = (java.lang.String) r0;	 Catch:{ GeneralSecurityException -> 0x001c }
        if (r0 == 0) goto L_0x0011;
    L_0x000a:
        r1 = r3.helper;	 Catch:{ NoSuchAlgorithmException -> 0x0011 }
        r4 = r1.createKeyFactory(r0);	 Catch:{ NoSuchAlgorithmException -> 0x0011 }
        return r4;
    L_0x0011:
        r0 = r3.helper;	 Catch:{ GeneralSecurityException -> 0x001c }
        r4 = r4.getId();	 Catch:{ GeneralSecurityException -> 0x001c }
        r4 = r0.createKeyFactory(r4);	 Catch:{ GeneralSecurityException -> 0x001c }
        return r4;
    L_0x001c:
        r4 = move-exception;
        r0 = new org.bouncycastle.cert.crmf.CRMFException;
        r1 = new java.lang.StringBuilder;
        r1.<init>();
        r2 = "cannot create cipher: ";
        r1.append(r2);
        r2 = r4.getMessage();
        r1.append(r2);
        r1 = r1.toString();
        r0.<init>(r1, r4);
        throw r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.cert.crmf.jcajce.CRMFHelper.createKeyFactory(org.bouncycastle.asn1.ASN1ObjectIdentifier):java.security.KeyFactory");
    }

    public javax.crypto.KeyGenerator createKeyGenerator(org.bouncycastle.asn1.ASN1ObjectIdentifier r4) throws org.bouncycastle.cert.crmf.CRMFException {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r3 = this;
        r0 = BASE_CIPHER_NAMES;	 Catch:{ GeneralSecurityException -> 0x001c }
        r0 = r0.get(r4);	 Catch:{ GeneralSecurityException -> 0x001c }
        r0 = (java.lang.String) r0;	 Catch:{ GeneralSecurityException -> 0x001c }
        if (r0 == 0) goto L_0x0011;
    L_0x000a:
        r1 = r3.helper;	 Catch:{ NoSuchAlgorithmException -> 0x0011 }
        r4 = r1.createKeyGenerator(r0);	 Catch:{ NoSuchAlgorithmException -> 0x0011 }
        return r4;
    L_0x0011:
        r0 = r3.helper;	 Catch:{ GeneralSecurityException -> 0x001c }
        r4 = r4.getId();	 Catch:{ GeneralSecurityException -> 0x001c }
        r4 = r0.createKeyGenerator(r4);	 Catch:{ GeneralSecurityException -> 0x001c }
        return r4;
    L_0x001c:
        r4 = move-exception;
        r0 = new org.bouncycastle.cert.crmf.CRMFException;
        r1 = new java.lang.StringBuilder;
        r1.<init>();
        r2 = "cannot create key generator: ";
        r1.append(r2);
        r2 = r4.getMessage();
        r1.append(r2);
        r1 = r1.toString();
        r0.<init>(r1, r4);
        throw r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.cert.crmf.jcajce.CRMFHelper.createKeyGenerator(org.bouncycastle.asn1.ASN1ObjectIdentifier):javax.crypto.KeyGenerator");
    }

    javax.crypto.Mac createMac(org.bouncycastle.asn1.ASN1ObjectIdentifier r4) throws org.bouncycastle.cert.crmf.CRMFException {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r3 = this;
        r0 = MAC_ALG_NAMES;	 Catch:{ GeneralSecurityException -> 0x001c }
        r0 = r0.get(r4);	 Catch:{ GeneralSecurityException -> 0x001c }
        r0 = (java.lang.String) r0;	 Catch:{ GeneralSecurityException -> 0x001c }
        if (r0 == 0) goto L_0x0011;
    L_0x000a:
        r1 = r3.helper;	 Catch:{ NoSuchAlgorithmException -> 0x0011 }
        r4 = r1.createMac(r0);	 Catch:{ NoSuchAlgorithmException -> 0x0011 }
        return r4;
    L_0x0011:
        r0 = r3.helper;	 Catch:{ GeneralSecurityException -> 0x001c }
        r4 = r4.getId();	 Catch:{ GeneralSecurityException -> 0x001c }
        r4 = r0.createMac(r4);	 Catch:{ GeneralSecurityException -> 0x001c }
        return r4;
    L_0x001c:
        r4 = move-exception;
        r0 = new org.bouncycastle.cert.crmf.CRMFException;
        r1 = new java.lang.StringBuilder;
        r1.<init>();
        r2 = "cannot create mac: ";
        r1.append(r2);
        r2 = r4.getMessage();
        r1.append(r2);
        r1 = r1.toString();
        r0.<init>(r1, r4);
        throw r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.cert.crmf.jcajce.CRMFHelper.createMac(org.bouncycastle.asn1.ASN1ObjectIdentifier):javax.crypto.Mac");
    }

    java.security.AlgorithmParameters generateParameters(org.bouncycastle.asn1.ASN1ObjectIdentifier r4, javax.crypto.SecretKey r5, java.security.SecureRandom r6) throws org.bouncycastle.cert.crmf.CRMFException {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r3 = this;
        r0 = r3.createAlgorithmParameterGenerator(r4);	 Catch:{ NoSuchAlgorithmException -> 0x0058, GeneralSecurityException -> 0x0040 }
        r1 = org.bouncycastle.cms.CMSAlgorithm.RC2_CBC;	 Catch:{ NoSuchAlgorithmException -> 0x0058, GeneralSecurityException -> 0x0040 }
        r4 = r4.equals(r1);	 Catch:{ NoSuchAlgorithmException -> 0x0058, GeneralSecurityException -> 0x0040 }
        if (r4 == 0) goto L_0x003b;	 Catch:{ NoSuchAlgorithmException -> 0x0058, GeneralSecurityException -> 0x0040 }
    L_0x000c:
        r4 = 8;	 Catch:{ NoSuchAlgorithmException -> 0x0058, GeneralSecurityException -> 0x0040 }
        r1 = new byte[r4];	 Catch:{ NoSuchAlgorithmException -> 0x0058, GeneralSecurityException -> 0x0040 }
        r6.nextBytes(r1);	 Catch:{ NoSuchAlgorithmException -> 0x0058, GeneralSecurityException -> 0x0040 }
        r2 = new javax.crypto.spec.RC2ParameterSpec;	 Catch:{ InvalidAlgorithmParameterException -> 0x0023 }
        r5 = r5.getEncoded();	 Catch:{ InvalidAlgorithmParameterException -> 0x0023 }
        r5 = r5.length;	 Catch:{ InvalidAlgorithmParameterException -> 0x0023 }
        r5 = r5 * 8;	 Catch:{ InvalidAlgorithmParameterException -> 0x0023 }
        r2.<init>(r5, r1);	 Catch:{ InvalidAlgorithmParameterException -> 0x0023 }
        r0.init(r2, r6);	 Catch:{ InvalidAlgorithmParameterException -> 0x0023 }
        goto L_0x003b;
    L_0x0023:
        r4 = move-exception;
        r5 = new org.bouncycastle.cert.crmf.CRMFException;	 Catch:{ NoSuchAlgorithmException -> 0x0058, GeneralSecurityException -> 0x0040 }
        r6 = new java.lang.StringBuilder;	 Catch:{ NoSuchAlgorithmException -> 0x0058, GeneralSecurityException -> 0x0040 }
        r6.<init>();	 Catch:{ NoSuchAlgorithmException -> 0x0058, GeneralSecurityException -> 0x0040 }
        r0 = "parameters generation error: ";	 Catch:{ NoSuchAlgorithmException -> 0x0058, GeneralSecurityException -> 0x0040 }
        r6.append(r0);	 Catch:{ NoSuchAlgorithmException -> 0x0058, GeneralSecurityException -> 0x0040 }
        r6.append(r4);	 Catch:{ NoSuchAlgorithmException -> 0x0058, GeneralSecurityException -> 0x0040 }
        r6 = r6.toString();	 Catch:{ NoSuchAlgorithmException -> 0x0058, GeneralSecurityException -> 0x0040 }
        r5.<init>(r6, r4);	 Catch:{ NoSuchAlgorithmException -> 0x0058, GeneralSecurityException -> 0x0040 }
        throw r5;	 Catch:{ NoSuchAlgorithmException -> 0x0058, GeneralSecurityException -> 0x0040 }
    L_0x003b:
        r4 = r0.generateParameters();	 Catch:{ NoSuchAlgorithmException -> 0x0058, GeneralSecurityException -> 0x0040 }
        return r4;
    L_0x0040:
        r4 = move-exception;
        r5 = new org.bouncycastle.cert.crmf.CRMFException;
        r6 = new java.lang.StringBuilder;
        r6.<init>();
        r0 = "exception creating algorithm parameter generator: ";
        r6.append(r0);
        r6.append(r4);
        r6 = r6.toString();
        r5.<init>(r6, r4);
        throw r5;
    L_0x0058:
        r4 = 0;
        return r4;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.cert.crmf.jcajce.CRMFHelper.generateParameters(org.bouncycastle.asn1.ASN1ObjectIdentifier, javax.crypto.SecretKey, java.security.SecureRandom):java.security.AlgorithmParameters");
    }

    AlgorithmIdentifier getAlgorithmIdentifier(ASN1ObjectIdentifier aSN1ObjectIdentifier, AlgorithmParameters algorithmParameters) throws CRMFException {
        ASN1Encodable extractParameters;
        if (algorithmParameters != null) {
            try {
                extractParameters = AlgorithmParametersUtils.extractParameters(algorithmParameters);
            } catch (Throwable e) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("cannot encode parameters: ");
                stringBuilder.append(e.getMessage());
                throw new CRMFException(stringBuilder.toString(), e);
            }
        }
        extractParameters = DERNull.INSTANCE;
        return new AlgorithmIdentifier(aSN1ObjectIdentifier, extractParameters);
    }

    PublicKey toPublicKey(SubjectPublicKeyInfo subjectPublicKeyInfo) throws CRMFException {
        try {
            return createKeyFactory(subjectPublicKeyInfo.getAlgorithm().getAlgorithm()).generatePublic(new X509EncodedKeySpec(subjectPublicKeyInfo.getEncoded()));
        } catch (Throwable e) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("invalid key: ");
            stringBuilder.append(e.getMessage());
            throw new CRMFException(stringBuilder.toString(), e);
        }
    }
}
