package com.gen.p060mh.webapp_extensions.utils;

import android.util.Base64;
import com.bumptech.glide.load.Key;
import java.security.KeyFactory;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.X509EncodedKeySpec;
import java.util.Random;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* renamed from: com.gen.mh.webapp_extensions.utils.CryptoHelper */
public class CryptoHelper {
    private String appKey = "a70f318a787706d612b83336acd4f297";

    /* renamed from: iv */
    private String f1358iv = "a396202596eacb41";
    private String publicKey = "MFwwDQYJKoZIhvcNAQEBBQADSwAwSAJBAKzfcbQHLCXqVRrcBOj8H+4ccWd6rwEc+p1LDfMQCCz9CTguRQOh15/pMwqkQW8EWX9FmQkJOM6/vENcUcP7emMCAwEAAQ==";

    public CryptoHelper(long j) {
        String valueOf = String.valueOf(j);
        String generateString = generateString(new Random(), "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789", 12);
        this.appKey = valueOf.substring(valueOf.length() - 4) + generateString;
        this.f1358iv = this.appKey;
    }

    public String generateString(Random random, String str, int i) {
        char[] cArr = new char[i];
        for (int i2 = 0; i2 < i; i2++) {
            cArr[i2] = str.charAt(random.nextInt(str.length()));
        }
        return new String(cArr);
    }

    public String cryptoBody(String str) {
        return EncodeUtils.base64Encode2String(EncryptUtils.encryptAES(str.getBytes(), this.appKey.getBytes(), "AES/CBC/PKCS5Padding", this.f1358iv.getBytes()));
    }

    public String decryptBody(String str) {
        try {
            IvParameterSpec ivParameterSpec = new IvParameterSpec(this.f1358iv.getBytes(Key.STRING_CHARSET_NAME));
            SecretKeySpec secretKeySpec = new SecretKeySpec(this.appKey.getBytes(Key.STRING_CHARSET_NAME), "AES");
            Cipher instance = Cipher.getInstance("AES/CBC/PKCS5PADDING");
            instance.init(2, secretKeySpec, ivParameterSpec);
            return new String(instance.doFinal(Base64.decode(str, 2)));
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public String rsaEncrypt() throws Exception {
        byte[] decode = Base64.decode(this.publicKey, 2);
        Cipher instance = Cipher.getInstance("RSA/ECB/PKCS1Padding");
        instance.init(1, (RSAPublicKey) KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(decode)));
        return Base64.encodeToString(instance.doFinal(this.appKey.getBytes(Key.STRING_CHARSET_NAME)), 2);
    }
}
