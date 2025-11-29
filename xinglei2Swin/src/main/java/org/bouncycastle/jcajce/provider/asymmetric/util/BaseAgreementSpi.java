package org.bouncycastle.jcajce.provider.asymmetric.util;

import com.amazonaws.services.s3.internal.Constants;
import com.amazonaws.services.s3.internal.crypto.JceEncryptionConstants;
import com.facebook.imagepipeline.memory.BitmapCounterConfig;
import com.tencent.smtt.sdk.TbsListener.ErrorCode;
import java.security.NoSuchAlgorithmException;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.Map;
import javax.crypto.KeyAgreementSpi;
import javax.crypto.SecretKey;
import javax.crypto.ShortBufferException;
import javax.crypto.spec.SecretKeySpec;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.cryptopro.CryptoProObjectIdentifiers;
import org.bouncycastle.asn1.gnu.GNUObjectIdentifiers;
import org.bouncycastle.asn1.kisa.KISAObjectIdentifiers;
import org.bouncycastle.asn1.misc.MiscObjectIdentifiers;
import org.bouncycastle.asn1.nist.NISTObjectIdentifiers;
import org.bouncycastle.asn1.ntt.NTTObjectIdentifiers;
import org.bouncycastle.asn1.oiw.OIWObjectIdentifiers;
import org.bouncycastle.asn1.pkcs.PKCSObjectIdentifiers;
import org.bouncycastle.crypto.DerivationFunction;
import org.bouncycastle.crypto.params.DESParameters;
import org.bouncycastle.util.Integers;
import org.bouncycastle.util.Strings;

public abstract class BaseAgreementSpi extends KeyAgreementSpi {
    private static final Map<String, ASN1ObjectIdentifier> defaultOids = new HashMap();
    private static final Hashtable des = new Hashtable();
    private static final Map<String, Integer> keySizes = new HashMap();
    private static final Map<String, String> nameTable = new HashMap();
    private static final Hashtable oids = new Hashtable();
    protected final String kaAlgorithm;
    protected final DerivationFunction kdf;
    protected byte[] ukmParameters;

    static {
        Integer valueOf = Integers.valueOf(64);
        Integer valueOf2 = Integers.valueOf(128);
        Integer valueOf3 = Integers.valueOf(192);
        Integer valueOf4 = Integers.valueOf(256);
        String str = "DES";
        keySizes.put(str, valueOf);
        String str2 = "DESEDE";
        keySizes.put(str2, valueOf3);
        keySizes.put("BLOWFISH", valueOf2);
        Map map = keySizes;
        String str3 = JceEncryptionConstants.SYMMETRIC_KEY_ALGORITHM;
        map.put(str3, valueOf4);
        keySizes.put(NISTObjectIdentifiers.id_aes128_ECB.getId(), valueOf2);
        keySizes.put(NISTObjectIdentifiers.id_aes192_ECB.getId(), valueOf3);
        keySizes.put(NISTObjectIdentifiers.id_aes256_ECB.getId(), valueOf4);
        keySizes.put(NISTObjectIdentifiers.id_aes128_CBC.getId(), valueOf2);
        keySizes.put(NISTObjectIdentifiers.id_aes192_CBC.getId(), valueOf3);
        keySizes.put(NISTObjectIdentifiers.id_aes256_CBC.getId(), valueOf4);
        keySizes.put(NISTObjectIdentifiers.id_aes128_CFB.getId(), valueOf2);
        keySizes.put(NISTObjectIdentifiers.id_aes192_CFB.getId(), valueOf3);
        keySizes.put(NISTObjectIdentifiers.id_aes256_CFB.getId(), valueOf4);
        keySizes.put(NISTObjectIdentifiers.id_aes128_OFB.getId(), valueOf2);
        keySizes.put(NISTObjectIdentifiers.id_aes192_OFB.getId(), valueOf3);
        keySizes.put(NISTObjectIdentifiers.id_aes256_OFB.getId(), valueOf4);
        keySizes.put(NISTObjectIdentifiers.id_aes128_wrap.getId(), valueOf2);
        keySizes.put(NISTObjectIdentifiers.id_aes192_wrap.getId(), valueOf3);
        keySizes.put(NISTObjectIdentifiers.id_aes256_wrap.getId(), valueOf4);
        keySizes.put(NISTObjectIdentifiers.id_aes128_CCM.getId(), valueOf2);
        keySizes.put(NISTObjectIdentifiers.id_aes192_CCM.getId(), valueOf3);
        keySizes.put(NISTObjectIdentifiers.id_aes256_CCM.getId(), valueOf4);
        keySizes.put(NISTObjectIdentifiers.id_aes128_GCM.getId(), valueOf2);
        keySizes.put(NISTObjectIdentifiers.id_aes192_GCM.getId(), valueOf3);
        keySizes.put(NISTObjectIdentifiers.id_aes256_GCM.getId(), valueOf4);
        keySizes.put(NTTObjectIdentifiers.id_camellia128_wrap.getId(), valueOf2);
        keySizes.put(NTTObjectIdentifiers.id_camellia192_wrap.getId(), valueOf3);
        keySizes.put(NTTObjectIdentifiers.id_camellia256_wrap.getId(), valueOf4);
        keySizes.put(KISAObjectIdentifiers.id_npki_app_cmsSeed_wrap.getId(), valueOf2);
        keySizes.put(PKCSObjectIdentifiers.id_alg_CMS3DESwrap.getId(), valueOf3);
        keySizes.put(PKCSObjectIdentifiers.des_EDE3_CBC.getId(), valueOf3);
        keySizes.put(OIWObjectIdentifiers.desCBC.getId(), valueOf);
        keySizes.put(CryptoProObjectIdentifiers.gostR28147_gcfb.getId(), valueOf4);
        keySizes.put(CryptoProObjectIdentifiers.id_Gost28147_89_None_KeyWrap.getId(), valueOf4);
        keySizes.put(CryptoProObjectIdentifiers.id_Gost28147_89_CryptoPro_KeyWrap.getId(), valueOf4);
        keySizes.put(PKCSObjectIdentifiers.id_hmacWithSHA1.getId(), Integers.valueOf(ErrorCode.STARTDOWNLOAD_1));
        keySizes.put(PKCSObjectIdentifiers.id_hmacWithSHA256.getId(), valueOf4);
        keySizes.put(PKCSObjectIdentifiers.id_hmacWithSHA384.getId(), Integers.valueOf(BitmapCounterConfig.DEFAULT_MAX_BITMAP_COUNT));
        keySizes.put(PKCSObjectIdentifiers.id_hmacWithSHA512.getId(), Integers.valueOf(512));
        defaultOids.put(str2, PKCSObjectIdentifiers.des_EDE3_CBC);
        defaultOids.put(str3, NISTObjectIdentifiers.id_aes256_CBC);
        defaultOids.put("CAMELLIA", NTTObjectIdentifiers.id_camellia256_cbc);
        String str4 = "SEED";
        defaultOids.put(str4, KISAObjectIdentifiers.id_seedCBC);
        defaultOids.put(str, OIWObjectIdentifiers.desCBC);
        nameTable.put(MiscObjectIdentifiers.cast5CBC.getId(), "CAST5");
        nameTable.put(MiscObjectIdentifiers.as_sys_sec_alg_ideaCBC.getId(), "IDEA");
        String str5 = "Blowfish";
        nameTable.put(MiscObjectIdentifiers.cryptlib_algorithm_blowfish_ECB.getId(), str5);
        nameTable.put(MiscObjectIdentifiers.cryptlib_algorithm_blowfish_CBC.getId(), str5);
        nameTable.put(MiscObjectIdentifiers.cryptlib_algorithm_blowfish_CFB.getId(), str5);
        nameTable.put(MiscObjectIdentifiers.cryptlib_algorithm_blowfish_OFB.getId(), str5);
        nameTable.put(OIWObjectIdentifiers.desECB.getId(), str);
        nameTable.put(OIWObjectIdentifiers.desCBC.getId(), str);
        nameTable.put(OIWObjectIdentifiers.desCFB.getId(), str);
        nameTable.put(OIWObjectIdentifiers.desOFB.getId(), str);
        str5 = "DESede";
        nameTable.put(OIWObjectIdentifiers.desEDE.getId(), str5);
        nameTable.put(PKCSObjectIdentifiers.des_EDE3_CBC.getId(), str5);
        nameTable.put(PKCSObjectIdentifiers.id_alg_CMS3DESwrap.getId(), str5);
        nameTable.put(PKCSObjectIdentifiers.id_alg_CMSRC2wrap.getId(), "RC2");
        nameTable.put(PKCSObjectIdentifiers.id_hmacWithSHA1.getId(), Constants.HMAC_SHA1_ALGORITHM);
        nameTable.put(PKCSObjectIdentifiers.id_hmacWithSHA224.getId(), "HmacSHA224");
        nameTable.put(PKCSObjectIdentifiers.id_hmacWithSHA256.getId(), "HmacSHA256");
        nameTable.put(PKCSObjectIdentifiers.id_hmacWithSHA384.getId(), "HmacSHA384");
        nameTable.put(PKCSObjectIdentifiers.id_hmacWithSHA512.getId(), "HmacSHA512");
        str5 = "Camellia";
        nameTable.put(NTTObjectIdentifiers.id_camellia128_cbc.getId(), str5);
        nameTable.put(NTTObjectIdentifiers.id_camellia192_cbc.getId(), str5);
        nameTable.put(NTTObjectIdentifiers.id_camellia256_cbc.getId(), str5);
        nameTable.put(NTTObjectIdentifiers.id_camellia128_wrap.getId(), str5);
        nameTable.put(NTTObjectIdentifiers.id_camellia192_wrap.getId(), str5);
        nameTable.put(NTTObjectIdentifiers.id_camellia256_wrap.getId(), str5);
        nameTable.put(KISAObjectIdentifiers.id_npki_app_cmsSeed_wrap.getId(), str4);
        nameTable.put(KISAObjectIdentifiers.id_seedCBC.getId(), str4);
        nameTable.put(KISAObjectIdentifiers.id_seedMAC.getId(), str4);
        nameTable.put(CryptoProObjectIdentifiers.gostR28147_gcfb.getId(), "GOST28147");
        nameTable.put(NISTObjectIdentifiers.id_aes128_wrap.getId(), str3);
        nameTable.put(NISTObjectIdentifiers.id_aes128_CCM.getId(), str3);
        nameTable.put(NISTObjectIdentifiers.id_aes128_CCM.getId(), str3);
        oids.put(str2, PKCSObjectIdentifiers.des_EDE3_CBC);
        oids.put(str3, NISTObjectIdentifiers.id_aes256_CBC);
        oids.put(str, OIWObjectIdentifiers.desCBC);
        des.put(str, str);
        des.put(str2, str);
        des.put(OIWObjectIdentifiers.desCBC.getId(), str);
        des.put(PKCSObjectIdentifiers.des_EDE3_CBC.getId(), str);
        des.put(PKCSObjectIdentifiers.id_alg_CMS3DESwrap.getId(), str);
    }

    public BaseAgreementSpi(String str, DerivationFunction derivationFunction) {
        this.kaAlgorithm = str;
        this.kdf = derivationFunction;
    }

    protected static String getAlgorithm(String str) {
        if (str.indexOf(91) > 0) {
            return str.substring(0, str.indexOf(91));
        }
        if (str.startsWith(NISTObjectIdentifiers.aes.getId())) {
            return JceEncryptionConstants.SYMMETRIC_KEY_ALGORITHM;
        }
        if (str.startsWith(GNUObjectIdentifiers.Serpent.getId())) {
            return "Serpent";
        }
        String str2 = (String) nameTable.get(Strings.toUpperCase(str));
        return str2 != null ? str2 : str;
    }

    protected static int getKeySize(String str) {
        if (str.indexOf(91) > 0) {
            return Integer.parseInt(str.substring(str.indexOf(91) + 1, str.indexOf(93)));
        }
        str = Strings.toUpperCase(str);
        return !keySizes.containsKey(str) ? -1 : ((Integer) keySizes.get(str)).intValue();
    }

    private byte[] getSharedSecretBytes(byte[] r5, java.lang.String r6, int r7) throws java.security.NoSuchAlgorithmException {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r4 = this;
        r0 = r4.kdf;
        r1 = 0;
        if (r0 == 0) goto L_0x006a;
    L_0x0005:
        if (r7 < 0) goto L_0x0053;
    L_0x0007:
        r2 = r7 / 8;
        r2 = new byte[r2];
        r0 = r0 instanceof org.bouncycastle.crypto.agreement.kdf.DHKEKGenerator;
        if (r0 == 0) goto L_0x003d;
    L_0x000f:
        if (r6 == 0) goto L_0x0035;
    L_0x0011:
        r0 = new org.bouncycastle.asn1.ASN1ObjectIdentifier;	 Catch:{ IllegalArgumentException -> 0x001e }
        r0.<init>(r6);	 Catch:{ IllegalArgumentException -> 0x001e }
        r6 = new org.bouncycastle.crypto.agreement.kdf.DHKDFParameters;
        r3 = r4.ukmParameters;
        r6.<init>(r0, r7, r5, r3);
        goto L_0x0044;
    L_0x001e:
        r5 = new java.security.NoSuchAlgorithmException;
        r7 = new java.lang.StringBuilder;
        r7.<init>();
        r0 = "no OID for algorithm: ";
        r7.append(r0);
        r7.append(r6);
        r6 = r7.toString();
        r5.<init>(r6);
        throw r5;
    L_0x0035:
        r5 = new java.security.NoSuchAlgorithmException;
        r6 = "algorithm OID is null";
        r5.<init>(r6);
        throw r5;
    L_0x003d:
        r6 = new org.bouncycastle.crypto.params.KDFParameters;
        r7 = r4.ukmParameters;
        r6.<init>(r5, r7);
    L_0x0044:
        r7 = r4.kdf;
        r7.init(r6);
        r6 = r4.kdf;
        r7 = r2.length;
        r6.generateBytes(r2, r1, r7);
        org.bouncycastle.util.Arrays.clear(r5);
        return r2;
    L_0x0053:
        r5 = new java.security.NoSuchAlgorithmException;
        r7 = new java.lang.StringBuilder;
        r7.<init>();
        r0 = "unknown algorithm encountered: ";
        r7.append(r0);
        r7.append(r6);
        r6 = r7.toString();
        r5.<init>(r6);
        throw r5;
    L_0x006a:
        if (r7 <= 0) goto L_0x0078;
    L_0x006c:
        r7 = r7 / 8;
        r6 = new byte[r7];
        r7 = r6.length;
        java.lang.System.arraycopy(r5, r1, r6, r1, r7);
        org.bouncycastle.util.Arrays.clear(r5);
        return r6;
    L_0x0078:
        return r5;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.jcajce.provider.asymmetric.util.BaseAgreementSpi.getSharedSecretBytes(byte[], java.lang.String, int):byte[]");
    }

    protected static byte[] trimZeroes(byte[] bArr) {
        if (bArr[0] != (byte) 0) {
            return bArr;
        }
        int i = 0;
        while (i < bArr.length && bArr[i] == (byte) 0) {
            i++;
        }
        Object obj = new byte[(bArr.length - i)];
        System.arraycopy(bArr, i, obj, 0, obj.length);
        return obj;
    }

    protected abstract byte[] calcSecret();

    protected int engineGenerateSecret(byte[] bArr, int i) throws IllegalStateException, ShortBufferException {
        Object engineGenerateSecret = engineGenerateSecret();
        if (bArr.length - i >= engineGenerateSecret.length) {
            System.arraycopy(engineGenerateSecret, 0, bArr, i, engineGenerateSecret.length);
            return engineGenerateSecret.length;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.kaAlgorithm);
        stringBuilder.append(" key agreement: need ");
        stringBuilder.append(engineGenerateSecret.length);
        stringBuilder.append(" bytes");
        throw new ShortBufferException(stringBuilder.toString());
    }

    protected SecretKey engineGenerateSecret(String str) throws NoSuchAlgorithmException {
        String toUpperCase = Strings.toUpperCase(str);
        toUpperCase = oids.containsKey(toUpperCase) ? ((ASN1ObjectIdentifier) oids.get(toUpperCase)).getId() : str;
        byte[] sharedSecretBytes = getSharedSecretBytes(calcSecret(), toUpperCase, getKeySize(toUpperCase));
        str = getAlgorithm(str);
        if (des.containsKey(str)) {
            DESParameters.setOddParity(sharedSecretBytes);
        }
        return new SecretKeySpec(sharedSecretBytes, str);
    }

    protected byte[] engineGenerateSecret() throws IllegalStateException {
        if (this.kdf == null) {
            return calcSecret();
        }
        byte[] calcSecret = calcSecret();
        try {
            return getSharedSecretBytes(calcSecret, null, calcSecret.length * 8);
        } catch (NoSuchAlgorithmException e) {
            throw new IllegalStateException(e.getMessage());
        }
    }
}
