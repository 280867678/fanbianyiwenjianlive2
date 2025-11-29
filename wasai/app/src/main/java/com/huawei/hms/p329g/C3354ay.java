package com.huawei.hms.p329g;

import android.text.TextUtils;
import android.util.Pair;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* renamed from: com.huawei.hms.g.ay */
/* loaded from: classes.dex */
public class C3354ay implements AbstractC3362bd {

    /* renamed from: a */
    private static final Charset f15840a = Charset.forName("UTF-8");

    /* renamed from: a */
    private Pair<byte[], byte[]> m8610a(String str) {
        if (TextUtils.isEmpty(str) || str.length() < 32) {
            return new Pair<>(new byte[0], new byte[0]);
        }
        return new Pair<>(AbstractC3360bb.m8590a(str.substring(0, 32)), AbstractC3360bb.m8590a(str.substring(32)));
    }

    /* renamed from: a */
    private String m8609a(String str, byte[] bArr, byte[] bArr2) {
        return (bArr2 == null || str == null || bArr == null || bArr.length == 0) ? "" : m8608a(bArr, AbstractC3360bb.m8589a(m8606b(str, bArr, bArr2)));
    }

    /* renamed from: a */
    private String m8608a(byte[] bArr, String str) {
        if (bArr == null || bArr.length == 0) {
            return str;
        }
        if (str == null) {
            str = "";
        }
        return AbstractC3360bb.m8589a(bArr).concat(str);
    }

    /* renamed from: a */
    private String m8607a(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        String str;
        String str2;
        if (bArr.length == 0 || bArr2.length == 0 || bArr3.length == 0) {
            C3385g.m8413c("Aes", "decrypt: parameter exception");
            return "";
        }
        try {
            Cipher instance = Cipher.getInstance("AES/CBC/PKCS5Padding");
            instance.init(2, new SecretKeySpec(bArr, "AES"), new IvParameterSpec(bArr2));
            return new String(instance.doFinal(bArr3), f15840a);
        } catch (InvalidAlgorithmParameterException unused) {
            str2 = "Aes";
            str = "aesDecrypt(): init - Invalid algorithm parameters !";
            C3385g.m8413c(str2, str);
            return "";
        } catch (InvalidKeyException unused2) {
            str2 = "Aes";
            str = "aesDecrypt(): init - Invalid key!";
            C3385g.m8413c(str2, str);
            return "";
        } catch (NoSuchAlgorithmException unused3) {
            str2 = "Aes";
            str = "aesDecrypt(): getInstance - No such algorithm,transformation";
            C3385g.m8413c(str2, str);
            return "";
        } catch (BadPaddingException unused4) {
            str2 = "Aes";
            str = "aesDecrypt(): False filling parameters!";
            C3385g.m8413c(str2, str);
            return "";
        } catch (IllegalBlockSizeException unused5) {
            str2 = "Aes";
            str = "aesDecrypt(): doFinal - The provided block is not filled with";
            C3385g.m8413c(str2, str);
            return "";
        } catch (NoSuchPaddingException unused6) {
            str2 = "Aes";
            str = "aesDecrypt():  No such filling parameters ";
            C3385g.m8413c(str2, str);
            return "";
        }
    }

    /* renamed from: b */
    private byte[] m8606b(String str, byte[] bArr, byte[] bArr2) {
        String str2;
        String str3;
        if (TextUtils.isEmpty(str) || bArr == null || bArr.length == 0) {
            return new byte[0];
        }
        try {
            Cipher instance = Cipher.getInstance("AES/CBC/PKCS5Padding");
            instance.init(1, new SecretKeySpec(AbstractC3360bb.m8590a(str), "AES"), new IvParameterSpec(bArr));
            return instance.doFinal(bArr2);
        } catch (InvalidAlgorithmParameterException unused) {
            str2 = "Aes";
            str3 = "aesEncrypt(): init - Invalid algorithm parameters !";
            C3385g.m8413c(str2, str3);
            return new byte[0];
        } catch (InvalidKeyException unused2) {
            str2 = "Aes";
            str3 = "aesEncrypt(): init - Invalid key!";
            C3385g.m8413c(str2, str3);
            return new byte[0];
        } catch (NoSuchAlgorithmException unused3) {
            str2 = "Aes";
            str3 = "aesEncrypt(): getInstance - No such algorithm,transformation";
            C3385g.m8413c(str2, str3);
            return new byte[0];
        } catch (BadPaddingException unused4) {
            str2 = "Aes";
            str3 = "aesEncrypt(): False filling parameters!";
            C3385g.m8413c(str2, str3);
            return new byte[0];
        } catch (IllegalBlockSizeException unused5) {
            str2 = "Aes";
            str3 = "aesEncrypt(): doFinal - The provided block is not filled with";
            C3385g.m8413c(str2, str3);
            return new byte[0];
        } catch (NoSuchPaddingException unused6) {
            str2 = "Aes";
            str3 = "aesEncrypt(): No such filling parameters ";
            C3385g.m8413c(str2, str3);
            return new byte[0];
        }
    }

    @Override // com.huawei.hms.p329g.AbstractC3362bd
    /* renamed from: a */
    public String mo8588a(String str, String str2) {
        if (TextUtils.isEmpty(str2) || TextUtils.isEmpty(str)) {
            C3385g.m8413c("Aes", "decrypt: content or key is empty");
            return "";
        }
        byte[] a = AbstractC3360bb.m8590a(str);
        Pair<byte[], byte[]> a2 = m8610a(str2);
        return m8607a(a, (byte[]) a2.first, (byte[]) a2.second);
    }

    @Override // com.huawei.hms.p329g.AbstractC3362bd
    /* renamed from: a */
    public String mo8587a(String str, byte[] bArr) {
        return m8609a(str, AbstractC3360bb.m8593a(), bArr);
    }

    @Override // com.huawei.hms.p329g.AbstractC3362bd
    /* renamed from: b */
    public String mo8584b(String str, String str2) {
        try {
            return mo8587a(str, str2.getBytes("UTF-8"));
        } catch (UnsupportedEncodingException unused) {
            C3385g.m8415b("Aes", "Unsupported Encoding Exception : utf-8");
            return "";
        }
    }
}
