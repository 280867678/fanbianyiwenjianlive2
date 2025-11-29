package org.bouncycastle.cms.jcajce;

import com.amazonaws.services.s3.internal.crypto.JceEncryptionConstants;
import java.security.AlgorithmParameters;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.PrivateKey;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.InvalidParameterSpecException;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.Mac;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.PBEKeySpec;
import javax.crypto.spec.RC2ParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.ASN1Null;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.ASN1OctetString;
import org.bouncycastle.asn1.DERNull;
import org.bouncycastle.asn1.DEROctetString;
import org.bouncycastle.asn1.cryptopro.CryptoProObjectIdentifiers;
import org.bouncycastle.asn1.pkcs.PBKDF2Params;
import org.bouncycastle.asn1.pkcs.PKCSObjectIdentifiers;
import org.bouncycastle.asn1.pkcs.RC2CBCParameter;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import org.bouncycastle.cms.CMSAlgorithm;
import org.bouncycastle.cms.CMSEnvelopedGenerator;
import org.bouncycastle.cms.CMSException;
import org.bouncycastle.cms.PasswordRecipient.PRF;
import org.bouncycastle.jcajce.util.JcaJceHelper;
import org.bouncycastle.operator.DefaultSecretKeySizeProvider;
import org.bouncycastle.operator.GenericKey;
import org.bouncycastle.operator.SecretKeySizeProvider;
import org.bouncycastle.operator.SymmetricKeyUnwrapper;
import org.bouncycastle.operator.jcajce.JceAsymmetricKeyUnwrapper;
import org.bouncycastle.operator.jcajce.JceKTSKeyUnwrapper;

public class EnvelopedDataHelper {
    protected static final Map BASE_CIPHER_NAMES = new HashMap();
    protected static final Map CIPHER_ALG_NAMES = new HashMap();
    protected static final SecretKeySizeProvider KEY_SIZE_PROVIDER = DefaultSecretKeySizeProvider.INSTANCE;
    protected static final Map MAC_ALG_NAMES = new HashMap();
    private static final Map PBKDF2_ALG_NAMES = new HashMap();
    private static final short[] rc2Ekb = new short[]{(short) 93, (short) 190, (short) 155, (short) 139, (short) 17, (short) 153, (short) 110, (short) 77, (short) 89, (short) 243, (short) 133, (short) 166, (short) 63, (short) 183, (short) 131, (short) 197, (short) 228, (short) 115, (short) 107, (short) 58, (short) 104, (short) 90, (short) 192, (short) 71, (short) 160, (short) 100, (short) 52, (short) 12, (short) 241, (short) 208, (short) 82, (short) 165, (short) 185, (short) 30, (short) 150, (short) 67, (short) 65, (short) 216, (short) 212, (short) 44, (short) 219, (short) 248, (short) 7, (short) 119, (short) 42, (short) 202, (short) 235, (short) 239, (short) 16, (short) 28, (short) 22, (short) 13, (short) 56, (short) 114, (short) 47, (short) 137, (short) 193, (short) 249, (short) 128, (short) 196, (short) 109, (short) 174, (short) 48, (short) 61, (short) 206, (short) 32, (short) 99, (short) 254, (short) 230, (short) 26, (short) 199, (short) 184, (short) 80, (short) 232, (short) 36, (short) 23, (short) 252, (short) 37, (short) 111, (short) 187, (short) 106, (short) 163, (short) 68, (short) 83, (short) 217, (short) 162, (short) 1, (short) 171, (short) 188, (short) 182, (short) 31, (short) 152, (short) 238, (short) 154, (short) 167, (short) 45, (short) 79, (short) 158, (short) 142, (short) 172, (short) 224, (short) 198, (short) 73, (short) 70, (short) 41, (short) 244, (short) 148, (short) 138, (short) 175, (short) 225, (short) 91, (short) 195, (short) 179, (short) 123, (short) 87, (short) 209, (short) 124, (short) 156, (short) 237, (short) 135, (short) 64, (short) 140, (short) 226, (short) 203, (short) 147, (short) 20, (short) 201, (short) 97, (short) 46, (short) 229, (short) 204, (short) 246, (short) 94, (short) 168, (short) 92, (short) 214, (short) 117, (short) 141, (short) 98, (short) 149, (short) 88, (short) 105, (short) 118, (short) 161, (short) 74, (short) 181, (short) 85, (short) 9, (short) 120, (short) 51, (short) 130, (short) 215, (short) 221, (short) 121, (short) 245, (short) 27, (short) 11, (short) 222, (short) 38, (short) 33, (short) 40, (short) 116, (short) 4, (short) 151, (short) 86, (short) 223, (short) 60, (short) 240, (short) 55, (short) 57, (short) 220, (short) 255, (short) 6, (short) 164, (short) 234, (short) 66, (short) 8, (short) 218, (short) 180, (short) 113, (short) 176, (short) 207, (short) 18, (short) 122, (short) 78, (short) 250, (short) 108, (short) 29, (short) 132, (short) 0, (short) 200, (short) 127, (short) 145, (short) 69, (short) 170, (short) 43, (short) 194, (short) 177, (short) 143, (short) 213, (short) 186, (short) 242, (short) 173, (short) 25, (short) 178, (short) 103, (short) 54, (short) 247, (short) 15, (short) 10, (short) 146, (short) 125, (short) 227, (short) 157, (short) 233, (short) 144, (short) 62, (short) 35, (short) 39, (short) 102, (short) 19, (short) 236, (short) 129, (short) 21, (short) 189, (short) 34, (short) 191, (short) 159, (short) 126, (short) 169, (short) 81, (short) 75, (short) 76, (short) 251, (short) 2, (short) 211, (short) 112, (short) 134, (short) 49, (short) 231, (short) 59, (short) 5, (short) 3, (short) 84, (short) 96, (short) 72, (short) 101, (short) 24, (short) 210, (short) 205, (short) 95, (short) 50, (short) 136, (short) 14, (short) 53, (short) 253};
    private static final short[] rc2Table = new short[]{(short) 189, (short) 86, (short) 234, (short) 242, (short) 162, (short) 241, (short) 172, (short) 42, (short) 176, (short) 147, (short) 209, (short) 156, (short) 27, (short) 51, (short) 253, (short) 208, (short) 48, (short) 4, (short) 182, (short) 220, (short) 125, (short) 223, (short) 50, (short) 75, (short) 247, (short) 203, (short) 69, (short) 155, (short) 49, (short) 187, (short) 33, (short) 90, (short) 65, (short) 159, (short) 225, (short) 217, (short) 74, (short) 77, (short) 158, (short) 218, (short) 160, (short) 104, (short) 44, (short) 195, (short) 39, (short) 95, (short) 128, (short) 54, (short) 62, (short) 238, (short) 251, (short) 149, (short) 26, (short) 254, (short) 206, (short) 168, (short) 52, (short) 169, (short) 19, (short) 240, (short) 166, (short) 63, (short) 216, (short) 12, (short) 120, (short) 36, (short) 175, (short) 35, (short) 82, (short) 193, (short) 103, (short) 23, (short) 245, (short) 102, (short) 144, (short) 231, (short) 232, (short) 7, (short) 184, (short) 96, (short) 72, (short) 230, (short) 30, (short) 83, (short) 243, (short) 146, (short) 164, (short) 114, (short) 140, (short) 8, (short) 21, (short) 110, (short) 134, (short) 0, (short) 132, (short) 250, (short) 244, (short) 127, (short) 138, (short) 66, (short) 25, (short) 246, (short) 219, (short) 205, (short) 20, (short) 141, (short) 80, (short) 18, (short) 186, (short) 60, (short) 6, (short) 78, (short) 236, (short) 179, (short) 53, (short) 17, (short) 161, (short) 136, (short) 142, (short) 43, (short) 148, (short) 153, (short) 183, (short) 113, (short) 116, (short) 211, (short) 228, (short) 191, (short) 58, (short) 222, (short) 150, (short) 14, (short) 188, (short) 10, (short) 237, (short) 119, (short) 252, (short) 55, (short) 107, (short) 3, (short) 121, (short) 137, (short) 98, (short) 198, (short) 215, (short) 192, (short) 210, (short) 124, (short) 106, (short) 139, (short) 34, (short) 163, (short) 91, (short) 5, (short) 93, (short) 2, (short) 117, (short) 213, (short) 97, (short) 227, (short) 24, (short) 143, (short) 85, (short) 81, (short) 173, (short) 31, (short) 11, (short) 94, (short) 133, (short) 229, (short) 194, (short) 87, (short) 99, (short) 202, (short) 61, (short) 108, (short) 180, (short) 197, (short) 204, (short) 112, (short) 178, (short) 145, (short) 89, (short) 13, (short) 71, (short) 32, (short) 200, (short) 79, (short) 88, (short) 224, (short) 1, (short) 226, (short) 22, (short) 56, (short) 196, (short) 111, (short) 59, (short) 15, (short) 101, (short) 70, (short) 190, (short) 126, (short) 45, (short) 123, (short) 130, (short) 249, (short) 64, (short) 181, (short) 29, (short) 115, (short) 248, (short) 235, (short) 38, (short) 199, (short) 135, (short) 151, (short) 37, (short) 84, (short) 177, (short) 40, (short) 170, (short) 152, (short) 157, (short) 165, (short) 100, (short) 109, (short) 122, (short) 212, (short) 16, (short) 129, (short) 68, (short) 239, (short) 73, (short) 214, (short) 174, (short) 46, (short) 221, (short) 118, (short) 92, (short) 47, (short) 167, (short) 28, (short) 201, (short) 9, (short) 105, (short) 154, (short) 131, (short) 207, (short) 41, (short) 57, (short) 185, (short) 233, (short) 76, (short) 255, (short) 67, (short) 171};
    private JcaJceExtHelper helper;

    interface JCECallback {
        Object doInJCE() throws CMSException, InvalidAlgorithmParameterException, InvalidKeyException, InvalidParameterSpecException, NoSuchAlgorithmException, NoSuchPaddingException, NoSuchProviderException;
    }

    static {
        BASE_CIPHER_NAMES.put(CMSAlgorithm.DES_CBC, "DES");
        BASE_CIPHER_NAMES.put(CMSAlgorithm.DES_EDE3_CBC, "DESEDE");
        Map map = BASE_CIPHER_NAMES;
        ASN1ObjectIdentifier aSN1ObjectIdentifier = CMSAlgorithm.AES128_CBC;
        String str = JceEncryptionConstants.SYMMETRIC_KEY_ALGORITHM;
        map.put(aSN1ObjectIdentifier, str);
        BASE_CIPHER_NAMES.put(CMSAlgorithm.AES192_CBC, str);
        BASE_CIPHER_NAMES.put(CMSAlgorithm.AES256_CBC, str);
        BASE_CIPHER_NAMES.put(CMSAlgorithm.RC2_CBC, "RC2");
        BASE_CIPHER_NAMES.put(CMSAlgorithm.CAST5_CBC, "CAST5");
        str = "Camellia";
        BASE_CIPHER_NAMES.put(CMSAlgorithm.CAMELLIA128_CBC, str);
        BASE_CIPHER_NAMES.put(CMSAlgorithm.CAMELLIA192_CBC, str);
        BASE_CIPHER_NAMES.put(CMSAlgorithm.CAMELLIA256_CBC, str);
        BASE_CIPHER_NAMES.put(CMSAlgorithm.SEED_CBC, "SEED");
        str = "RC4";
        BASE_CIPHER_NAMES.put(PKCSObjectIdentifiers.rc4, str);
        BASE_CIPHER_NAMES.put(CryptoProObjectIdentifiers.gostR28147_gcfb, "GOST28147");
        CIPHER_ALG_NAMES.put(CMSAlgorithm.DES_CBC, "DES/CBC/PKCS5Padding");
        CIPHER_ALG_NAMES.put(CMSAlgorithm.RC2_CBC, "RC2/CBC/PKCS5Padding");
        CIPHER_ALG_NAMES.put(CMSAlgorithm.DES_EDE3_CBC, "DESEDE/CBC/PKCS5Padding");
        map = CIPHER_ALG_NAMES;
        aSN1ObjectIdentifier = CMSAlgorithm.AES128_CBC;
        String str2 = JceEncryptionConstants.SYMMETRIC_CIPHER_METHOD;
        map.put(aSN1ObjectIdentifier, str2);
        CIPHER_ALG_NAMES.put(CMSAlgorithm.AES192_CBC, str2);
        CIPHER_ALG_NAMES.put(CMSAlgorithm.AES256_CBC, str2);
        CIPHER_ALG_NAMES.put(PKCSObjectIdentifiers.rsaEncryption, "RSA/ECB/PKCS1Padding");
        CIPHER_ALG_NAMES.put(CMSAlgorithm.CAST5_CBC, "CAST5/CBC/PKCS5Padding");
        str2 = "Camellia/CBC/PKCS5Padding";
        CIPHER_ALG_NAMES.put(CMSAlgorithm.CAMELLIA128_CBC, str2);
        CIPHER_ALG_NAMES.put(CMSAlgorithm.CAMELLIA192_CBC, str2);
        CIPHER_ALG_NAMES.put(CMSAlgorithm.CAMELLIA256_CBC, str2);
        CIPHER_ALG_NAMES.put(CMSAlgorithm.SEED_CBC, "SEED/CBC/PKCS5Padding");
        CIPHER_ALG_NAMES.put(PKCSObjectIdentifiers.rc4, str);
        MAC_ALG_NAMES.put(CMSAlgorithm.DES_EDE3_CBC, "DESEDEMac");
        str = "AESMac";
        MAC_ALG_NAMES.put(CMSAlgorithm.AES128_CBC, str);
        MAC_ALG_NAMES.put(CMSAlgorithm.AES192_CBC, str);
        MAC_ALG_NAMES.put(CMSAlgorithm.AES256_CBC, str);
        MAC_ALG_NAMES.put(CMSAlgorithm.RC2_CBC, "RC2Mac");
        PBKDF2_ALG_NAMES.put(PRF.HMacSHA1.getAlgorithmID(), "PBKDF2WITHHMACSHA1");
        PBKDF2_ALG_NAMES.put(PRF.HMacSHA224.getAlgorithmID(), "PBKDF2WITHHMACSHA224");
        PBKDF2_ALG_NAMES.put(PRF.HMacSHA256.getAlgorithmID(), "PBKDF2WITHHMACSHA256");
        PBKDF2_ALG_NAMES.put(PRF.HMacSHA384.getAlgorithmID(), "PBKDF2WITHHMACSHA384");
        PBKDF2_ALG_NAMES.put(PRF.HMacSHA512.getAlgorithmID(), "PBKDF2WITHHMACSHA512");
    }

    EnvelopedDataHelper(JcaJceExtHelper jcaJceExtHelper) {
        this.helper = jcaJceExtHelper;
    }

    static Object execute(JCECallback jCECallback) throws CMSException {
        try {
            return jCECallback.doInJCE();
        } catch (Exception e) {
            throw new CMSException("can't find algorithm.", e);
        } catch (Exception e2) {
            throw new CMSException("key invalid in message.", e2);
        } catch (Exception e22) {
            throw new CMSException("can't find provider.", e22);
        } catch (Exception e222) {
            throw new CMSException("required padding not supported.", e222);
        } catch (Exception e2222) {
            throw new CMSException("algorithm parameters invalid.", e2222);
        } catch (Exception e22222) {
            throw new CMSException("MAC algorithm parameter spec invalid.", e22222);
        }
    }

    byte[] calculateDerivedKey(int i, char[] cArr, AlgorithmIdentifier algorithmIdentifier, int i2) throws CMSException {
        JcaJceHelper jcaJceHelper;
        String str;
        PBKDF2Params instance = PBKDF2Params.getInstance(algorithmIdentifier.getParameters());
        if (i == 0) {
            try {
                jcaJceHelper = this.helper;
                str = "PBKDF2with8BIT";
            } catch (Exception e) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Unable to calculate derived key from password: ");
                stringBuilder.append(e.getMessage());
                throw new CMSException(stringBuilder.toString(), e);
            }
        }
        jcaJceHelper = this.helper;
        str = (String) PBKDF2_ALG_NAMES.get(instance.getPrf());
        return jcaJceHelper.createSecretKeyFactory(str).generateSecret(new PBEKeySpec(cArr, instance.getSalt(), instance.getIterationCount().intValue(), i2)).getEncoded();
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
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.cms.jcajce.EnvelopedDataHelper.createAlgorithmParameterGenerator(org.bouncycastle.asn1.ASN1ObjectIdentifier):java.security.AlgorithmParameterGenerator");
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
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.cms.jcajce.EnvelopedDataHelper.createAlgorithmParameters(org.bouncycastle.asn1.ASN1ObjectIdentifier):java.security.AlgorithmParameters");
    }

    public JceAsymmetricKeyUnwrapper createAsymmetricUnwrapper(AlgorithmIdentifier algorithmIdentifier, PrivateKey privateKey) {
        return this.helper.createAsymmetricUnwrapper(algorithmIdentifier, CMSUtils.cleanPrivateKey(privateKey));
    }

    public JceKTSKeyUnwrapper createAsymmetricUnwrapper(AlgorithmIdentifier algorithmIdentifier, PrivateKey privateKey, byte[] bArr, byte[] bArr2) {
        return this.helper.createAsymmetricUnwrapper(algorithmIdentifier, CMSUtils.cleanPrivateKey(privateKey), bArr, bArr2);
    }

    javax.crypto.Cipher createCipher(org.bouncycastle.asn1.ASN1ObjectIdentifier r4) throws org.bouncycastle.cms.CMSException {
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
        r0 = new org.bouncycastle.cms.CMSException;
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
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.cms.jcajce.EnvelopedDataHelper.createCipher(org.bouncycastle.asn1.ASN1ObjectIdentifier):javax.crypto.Cipher");
    }

    public Cipher createContentCipher(final Key key, final AlgorithmIdentifier algorithmIdentifier) throws CMSException {
        return (Cipher) execute(new JCECallback() {
            public Object doInJCE() throws CMSException, InvalidAlgorithmParameterException, InvalidKeyException, InvalidParameterSpecException, NoSuchAlgorithmException, NoSuchPaddingException, NoSuchProviderException {
                Cipher createCipher = EnvelopedDataHelper.this.createCipher(algorithmIdentifier.getAlgorithm());
                ASN1Encodable parameters = algorithmIdentifier.getParameters();
                String id = algorithmIdentifier.getAlgorithm().getId();
                String str = CMSEnvelopedGenerator.IDEA_CBC;
                if (parameters == null || (parameters instanceof ASN1Null)) {
                    if (!(id.equals(CMSAlgorithm.DES_CBC.getId()) || id.equals(CMSEnvelopedGenerator.DES_EDE3_CBC) || id.equals(str))) {
                        if (!id.equals(CMSEnvelopedGenerator.CAST5_CBC)) {
                            createCipher.init(2, key);
                        }
                    }
                    createCipher.init(2, key, new IvParameterSpec(new byte[8]));
                } else {
                    try {
                        AlgorithmParameters createAlgorithmParameters = EnvelopedDataHelper.this.createAlgorithmParameters(algorithmIdentifier.getAlgorithm());
                        CMSUtils.loadParameters(createAlgorithmParameters, parameters);
                        createCipher.init(2, key, createAlgorithmParameters);
                    } catch (NoSuchAlgorithmException e) {
                        if (!(id.equals(CMSAlgorithm.DES_CBC.getId()) || id.equals(CMSEnvelopedGenerator.DES_EDE3_CBC) || id.equals(str) || id.equals(CMSEnvelopedGenerator.AES128_CBC) || id.equals(CMSEnvelopedGenerator.AES192_CBC))) {
                            if (!id.equals(CMSEnvelopedGenerator.AES256_CBC)) {
                                throw e;
                            }
                        }
                        createCipher.init(2, key, new IvParameterSpec(ASN1OctetString.getInstance(parameters).getOctets()));
                    }
                }
                return createCipher;
            }
        });
    }

    Mac createContentMac(final Key key, final AlgorithmIdentifier algorithmIdentifier) throws CMSException {
        return (Mac) execute(new JCECallback() {
            public Object doInJCE() throws CMSException, InvalidAlgorithmParameterException, InvalidKeyException, InvalidParameterSpecException, NoSuchAlgorithmException, NoSuchPaddingException, NoSuchProviderException {
                Mac createMac = EnvelopedDataHelper.this.createMac(algorithmIdentifier.getAlgorithm());
                ASN1Encodable parameters = algorithmIdentifier.getParameters();
                algorithmIdentifier.getAlgorithm().getId();
                if (parameters == null || (parameters instanceof ASN1Null)) {
                    createMac.init(key);
                } else {
                    try {
                        AlgorithmParameters createAlgorithmParameters = EnvelopedDataHelper.this.createAlgorithmParameters(algorithmIdentifier.getAlgorithm());
                        CMSUtils.loadParameters(createAlgorithmParameters, parameters);
                        createMac.init(key, createAlgorithmParameters.getParameterSpec(AlgorithmParameterSpec.class));
                    } catch (NoSuchAlgorithmException e) {
                        throw e;
                    }
                }
                return createMac;
            }
        });
    }

    javax.crypto.KeyAgreement createKeyAgreement(org.bouncycastle.asn1.ASN1ObjectIdentifier r4) throws org.bouncycastle.cms.CMSException {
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
        r4 = r1.createKeyAgreement(r0);	 Catch:{ NoSuchAlgorithmException -> 0x0011 }
        return r4;
    L_0x0011:
        r0 = r3.helper;	 Catch:{ GeneralSecurityException -> 0x001c }
        r4 = r4.getId();	 Catch:{ GeneralSecurityException -> 0x001c }
        r4 = r0.createKeyAgreement(r4);	 Catch:{ GeneralSecurityException -> 0x001c }
        return r4;
    L_0x001c:
        r4 = move-exception;
        r0 = new org.bouncycastle.cms.CMSException;
        r1 = new java.lang.StringBuilder;
        r1.<init>();
        r2 = "cannot create key agreement: ";
        r1.append(r2);
        r2 = r4.getMessage();
        r1.append(r2);
        r1 = r1.toString();
        r0.<init>(r1, r4);
        throw r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.cms.jcajce.EnvelopedDataHelper.createKeyAgreement(org.bouncycastle.asn1.ASN1ObjectIdentifier):javax.crypto.KeyAgreement");
    }

    public java.security.KeyFactory createKeyFactory(org.bouncycastle.asn1.ASN1ObjectIdentifier r4) throws org.bouncycastle.cms.CMSException {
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
        r4 = r1.createKeyFactory(r0);	 Catch:{ NoSuchAlgorithmException -> 0x0011 }
        return r4;
    L_0x0011:
        r0 = r3.helper;	 Catch:{ GeneralSecurityException -> 0x001c }
        r4 = r4.getId();	 Catch:{ GeneralSecurityException -> 0x001c }
        r4 = r0.createKeyFactory(r4);	 Catch:{ GeneralSecurityException -> 0x001c }
        return r4;
    L_0x001c:
        r4 = move-exception;
        r0 = new org.bouncycastle.cms.CMSException;
        r1 = new java.lang.StringBuilder;
        r1.<init>();
        r2 = "cannot create key factory: ";
        r1.append(r2);
        r2 = r4.getMessage();
        r1.append(r2);
        r1 = r1.toString();
        r0.<init>(r1, r4);
        throw r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.cms.jcajce.EnvelopedDataHelper.createKeyFactory(org.bouncycastle.asn1.ASN1ObjectIdentifier):java.security.KeyFactory");
    }

    public javax.crypto.KeyGenerator createKeyGenerator(org.bouncycastle.asn1.ASN1ObjectIdentifier r4) throws org.bouncycastle.cms.CMSException {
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
        r0 = new org.bouncycastle.cms.CMSException;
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
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.cms.jcajce.EnvelopedDataHelper.createKeyGenerator(org.bouncycastle.asn1.ASN1ObjectIdentifier):javax.crypto.KeyGenerator");
    }

    java.security.KeyPairGenerator createKeyPairGenerator(org.bouncycastle.asn1.ASN1ObjectIdentifier r4) throws org.bouncycastle.cms.CMSException {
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
        r4 = r1.createKeyPairGenerator(r0);	 Catch:{ NoSuchAlgorithmException -> 0x0011 }
        return r4;
    L_0x0011:
        r0 = r3.helper;	 Catch:{ GeneralSecurityException -> 0x001c }
        r4 = r4.getId();	 Catch:{ GeneralSecurityException -> 0x001c }
        r4 = r0.createKeyPairGenerator(r4);	 Catch:{ GeneralSecurityException -> 0x001c }
        return r4;
    L_0x001c:
        r4 = move-exception;
        r0 = new org.bouncycastle.cms.CMSException;
        r1 = new java.lang.StringBuilder;
        r1.<init>();
        r2 = "cannot create key pair generator: ";
        r1.append(r2);
        r2 = r4.getMessage();
        r1.append(r2);
        r1 = r1.toString();
        r0.<init>(r1, r4);
        throw r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.cms.jcajce.EnvelopedDataHelper.createKeyPairGenerator(org.bouncycastle.asn1.ASN1ObjectIdentifier):java.security.KeyPairGenerator");
    }

    javax.crypto.Mac createMac(org.bouncycastle.asn1.ASN1ObjectIdentifier r4) throws org.bouncycastle.cms.CMSException {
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
        r0 = new org.bouncycastle.cms.CMSException;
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
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.cms.jcajce.EnvelopedDataHelper.createMac(org.bouncycastle.asn1.ASN1ObjectIdentifier):javax.crypto.Mac");
    }

    Cipher createRFC3211Wrapper(ASN1ObjectIdentifier aSN1ObjectIdentifier) throws CMSException {
        String str = (String) BASE_CIPHER_NAMES.get(aSN1ObjectIdentifier);
        if (str != null) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(str);
            stringBuilder.append("RFC3211Wrap");
            try {
                return this.helper.createCipher(stringBuilder.toString());
            } catch (Exception e) {
                StringBuilder stringBuilder2 = new StringBuilder();
                stringBuilder2.append("cannot create cipher: ");
                stringBuilder2.append(e.getMessage());
                throw new CMSException(stringBuilder2.toString(), e);
            }
        }
        stringBuilder2 = new StringBuilder();
        stringBuilder2.append("no name for ");
        stringBuilder2.append(aSN1ObjectIdentifier);
        throw new CMSException(stringBuilder2.toString());
    }

    SecretKeyFactory createSecretKeyFactory(String str) throws NoSuchProviderException, NoSuchAlgorithmException {
        return this.helper.createSecretKeyFactory(str);
    }

    public SymmetricKeyUnwrapper createSymmetricUnwrapper(AlgorithmIdentifier algorithmIdentifier, SecretKey secretKey) {
        return this.helper.createSymmetricUnwrapper(algorithmIdentifier, secretKey);
    }

    java.security.AlgorithmParameters generateParameters(org.bouncycastle.asn1.ASN1ObjectIdentifier r4, javax.crypto.SecretKey r5, java.security.SecureRandom r6) throws org.bouncycastle.cms.CMSException {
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
        r5 = new org.bouncycastle.cms.CMSException;	 Catch:{ NoSuchAlgorithmException -> 0x0058, GeneralSecurityException -> 0x0040 }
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
        r5 = new org.bouncycastle.cms.CMSException;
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
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.cms.jcajce.EnvelopedDataHelper.generateParameters(org.bouncycastle.asn1.ASN1ObjectIdentifier, javax.crypto.SecretKey, java.security.SecureRandom):java.security.AlgorithmParameters");
    }

    AlgorithmIdentifier getAlgorithmIdentifier(ASN1ObjectIdentifier aSN1ObjectIdentifier, AlgorithmParameters algorithmParameters) throws CMSException {
        return new AlgorithmIdentifier(aSN1ObjectIdentifier, algorithmParameters != null ? CMSUtils.extractParameters(algorithmParameters) : DERNull.INSTANCE);
    }

    public AlgorithmIdentifier getAlgorithmIdentifier(ASN1ObjectIdentifier aSN1ObjectIdentifier, AlgorithmParameterSpec algorithmParameterSpec) {
        if (algorithmParameterSpec instanceof IvParameterSpec) {
            return new AlgorithmIdentifier(aSN1ObjectIdentifier, new DEROctetString(((IvParameterSpec) algorithmParameterSpec).getIV()));
        }
        if (algorithmParameterSpec instanceof RC2ParameterSpec) {
            RC2ParameterSpec rC2ParameterSpec = (RC2ParameterSpec) algorithmParameterSpec;
            int effectiveKeyBits = rC2ParameterSpec.getEffectiveKeyBits();
            if (effectiveKeyBits == -1) {
                return new AlgorithmIdentifier(aSN1ObjectIdentifier, new RC2CBCParameter(rC2ParameterSpec.getIV()));
            }
            if (effectiveKeyBits < 256) {
                effectiveKeyBits = rc2Table[effectiveKeyBits];
            }
            return new AlgorithmIdentifier(aSN1ObjectIdentifier, new RC2CBCParameter(effectiveKeyBits, rC2ParameterSpec.getIV()));
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("unknown parameter spec: ");
        stringBuilder.append(algorithmParameterSpec);
        throw new IllegalStateException(stringBuilder.toString());
    }

    String getBaseCipherName(ASN1ObjectIdentifier aSN1ObjectIdentifier) {
        String str = (String) BASE_CIPHER_NAMES.get(aSN1ObjectIdentifier);
        return str == null ? aSN1ObjectIdentifier.getId() : str;
    }

    public Key getJceKey(ASN1ObjectIdentifier aSN1ObjectIdentifier, GenericKey genericKey) {
        if (genericKey.getRepresentation() instanceof Key) {
            return (Key) genericKey.getRepresentation();
        }
        if (genericKey.getRepresentation() instanceof byte[]) {
            return new SecretKeySpec((byte[]) genericKey.getRepresentation(), getBaseCipherName(aSN1ObjectIdentifier));
        }
        throw new IllegalArgumentException("unknown generic key type");
    }

    Key getJceKey(GenericKey genericKey) {
        if (genericKey.getRepresentation() instanceof Key) {
            return (Key) genericKey.getRepresentation();
        }
        if (genericKey.getRepresentation() instanceof byte[]) {
            return new SecretKeySpec((byte[]) genericKey.getRepresentation(), "ENC");
        }
        throw new IllegalArgumentException("unknown generic key type");
    }

    public void keySizeCheck(org.bouncycastle.asn1.x509.AlgorithmIdentifier r1, java.security.Key r2) throws org.bouncycastle.cms.CMSException {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.DecodeException: Load method exception: null in method: org.bouncycastle.cms.jcajce.EnvelopedDataHelper.keySizeCheck(org.bouncycastle.asn1.x509.AlgorithmIdentifier, java.security.Key):void
	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:116)
	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:249)
	at jadx.core.ProcessClass.process(ProcessClass.java:31)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
Caused by: java.lang.NullPointerException
*/
        /*
        r0 = this;
        r0 = KEY_SIZE_PROVIDER;
        r2 = r0.getKeySize(r2);
        if (r2 <= 0) goto L_0x001f;
        r0 = 0;
        r0 = r3.getEncoded();
        goto L_0x000f;
        if (r0 == 0) goto L_0x001f;
        r3 = r0.length;
        r3 = r3 * 8;
        if (r3 != r2) goto L_0x0017;
        goto L_0x001f;
        r2 = new org.bouncycastle.cms.CMSException;
        r3 = "Expected key size for algorithm OID not found in recipient.";
        r2.<init>(r3);
        throw r2;
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.cms.jcajce.EnvelopedDataHelper.keySizeCheck(org.bouncycastle.asn1.x509.AlgorithmIdentifier, java.security.Key):void");
    }
}
