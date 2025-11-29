package com.huawei.hms.p329g;

import java.io.UnsupportedEncodingException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.spec.InvalidKeySpecException;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;

/* renamed from: com.huawei.hms.g.ba */
/* loaded from: classes.dex */
public class C3359ba {
    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static String m8595a(String str) {
        String str2;
        String str3;
        try {
            return AbstractC3360bb.m8589a(MessageDigest.getInstance("SHA-256").digest(str.getBytes("UTF-8")));
        } catch (UnsupportedEncodingException unused) {
            str2 = "EncryptUtil";
            str3 = "sha256Digest(): UnsupportedEncodingException: Exception when writing the log file.";
            C3385g.m8413c(str2, str3);
            return "";
        } catch (NoSuchAlgorithmException unused2) {
            str2 = "EncryptUtil";
            str3 = "sha256Digest(): NoSuch Algorithm Exception";
            C3385g.m8413c(str2, str3);
            return "";
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static String m8594a(char[] cArr, byte[] bArr) {
        String str;
        String str2;
        try {
            return AbstractC3360bb.m8589a(SecretKeyFactory.getInstance("PBKDF2WithHmacSHA1").generateSecret(new PBEKeySpec(cArr, bArr, 10000, 128)).getEncoded());
        } catch (NoSuchAlgorithmException unused) {
            str2 = "EncryptUtil";
            str = "getAuthToken() encryptPBKDF2 No such algorithm!";
            C3385g.m8411d(str2, str);
            return null;
        } catch (InvalidKeySpecException unused2) {
            str2 = "EncryptUtil";
            str = "getAuthToken() encryptPBKDF2 Invalid key specification !";
            C3385g.m8411d(str2, str);
            return null;
        }
    }
}
