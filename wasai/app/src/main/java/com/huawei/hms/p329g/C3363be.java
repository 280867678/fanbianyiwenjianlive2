package com.huawei.hms.p329g;

import java.io.UnsupportedEncodingException;
import java.security.InvalidKeyException;
import java.security.KeyFactory;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.X509EncodedKeySpec;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;

/* renamed from: com.huawei.hms.g.be */
/* loaded from: classes.dex */
public class C3363be implements AbstractC3362bd {
    /* renamed from: a */
    private PublicKey m8586a(byte[] bArr) {
        return KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(bArr));
    }

    /* renamed from: a */
    private byte[] m8585a(byte[] bArr, PublicKey publicKey) {
        String str;
        String str2;
        try {
            if (publicKey != null) {
                Cipher instance = Cipher.getInstance("RSA/ECB/OAEPWITHSHA-1ANDMGF1PADDING");
                instance.init(1, publicKey);
                return instance.doFinal(bArr);
            }
            throw new UnsupportedEncodingException("The loaded public key is null");
        } catch (UnsupportedEncodingException unused) {
            str2 = "Rsa";
            str = "rsaEncrypt(): getBytes - Unsupported coding format!";
            C3385g.m8413c(str2, str);
            return new byte[0];
        } catch (InvalidKeyException unused2) {
            str2 = "Rsa";
            str = "rsaEncrypt(): init - Invalid key!";
            C3385g.m8413c(str2, str);
            return new byte[0];
        } catch (NoSuchAlgorithmException unused3) {
            str2 = "Rsa";
            str = "rsaEncrypt(): getInstance - No such algorithm,transformation";
            C3385g.m8413c(str2, str);
            return new byte[0];
        } catch (BadPaddingException unused4) {
            str2 = "Rsa";
            str = "rsaEncrypt():False filling parameters!";
            C3385g.m8413c(str2, str);
            return new byte[0];
        } catch (IllegalBlockSizeException unused5) {
            str2 = "Rsa";
            str = "rsaEncrypt(): doFinal - The provided block is not filled with";
            C3385g.m8413c(str2, str);
            return new byte[0];
        } catch (NoSuchPaddingException unused6) {
            str2 = "Rsa";
            str = "rsaEncrypt():  No such filling parameters ";
            C3385g.m8413c(str2, str);
            return new byte[0];
        }
    }

    @Override // com.huawei.hms.p329g.AbstractC3362bd
    /* renamed from: a */
    public String mo8588a(String str, String str2) {
        C3385g.m8415b("Rsa", "No RSA decryption method");
        return "";
    }

    @Override // com.huawei.hms.p329g.AbstractC3362bd
    /* renamed from: a */
    public String mo8587a(String str, byte[] bArr) {
        String str2;
        String str3;
        if (bArr == null || bArr.length == 0) {
            C3385g.m8413c("Rsa", "encrypt: content is empty or null");
            return "";
        }
        try {
            return AbstractC3360bb.m8589a(m8585a(bArr, m8586a(AbstractC3360bb.m8590a(str))));
        } catch (NoSuchAlgorithmException unused) {
            str3 = "Rsa";
            str2 = "encrypt(): getInstance - No such algorithm,transformation";
            C3385g.m8413c(str3, str2);
            return "";
        } catch (InvalidKeySpecException unused2) {
            str3 = "Rsa";
            str2 = "encrypt(): Invalid key specification";
            C3385g.m8413c(str3, str2);
            return "";
        }
    }

    @Override // com.huawei.hms.p329g.AbstractC3362bd
    /* renamed from: b */
    public String mo8584b(String str, String str2) {
        try {
            return mo8587a(str, str2.getBytes("UTF-8"));
        } catch (UnsupportedEncodingException unused) {
            C3385g.m8415b("Rsa", "Unsupported encoding exception,utf-8");
            return "";
        }
    }
}
