package com.success.wtsecret.p336c;

import android.os.Build;
import android.support.annotation.AbstractC0208af;
import com.amazonaws.services.p092s3.internal.crypto.JceEncryptionConstants;
import com.success.wtsecret.base.C11997b;
import com.success.wtsecret.base.CryptoProvider;
import com.success.wtsecret.p334a.C11989a;
import java.io.UnsupportedEncodingException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.SecureRandom;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.KeyGenerator;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* renamed from: com.success.wtsecret.c.a */
/* loaded from: classes3.dex */
public class C12000a {

    /* renamed from: a */
    private static final String f40763a = "SHA1PRNG";

    /* renamed from: b */
    private static final String f40764b = "16-Bytes--String";

    /* renamed from: com.success.wtsecret.c.a$a */
    /* loaded from: classes5.dex */
    @interface AbstractC12001a {
    }

    /* renamed from: a */
    public static String m31837a(String str, String str2, @AbstractC12001a int i) {
        SecureRandom secureRandom;
        try {
            KeyGenerator keyGenerator = KeyGenerator.getInstance(JceEncryptionConstants.f8529a);
            if (Build.VERSION.SDK_INT >= 24) {
                secureRandom = SecureRandom.getInstance(f40763a, new CryptoProvider());
            } else if (Build.VERSION.SDK_INT >= 17) {
                secureRandom = SecureRandom.getInstance(f40763a, "Crypto");
            } else {
                secureRandom = SecureRandom.getInstance(f40763a);
            }
            secureRandom.setSeed(str2.getBytes());
            keyGenerator.init(128, secureRandom);
            SecretKeySpec secretKeySpec = new SecretKeySpec(keyGenerator.generateKey().getEncoded(), JceEncryptionConstants.f8529a);
            Cipher cipher = Cipher.getInstance(JceEncryptionConstants.f8529a);
            cipher.init(i, secretKeySpec);
            if (i == 1) {
                return C11997b.m31841a(cipher.doFinal(str.getBytes("utf-8")));
            }
            return new String(cipher.doFinal(C11997b.m31842a(str)));
        } catch (UnsupportedEncodingException | InvalidKeyException | NoSuchAlgorithmException | NoSuchProviderException | BadPaddingException | IllegalBlockSizeException | NoSuchPaddingException e) {
            e.printStackTrace();
            return null;
        }
    }

    @AbstractC0208af
    /* renamed from: a */
    public static String m31838a(String str, String str2) throws InvalidKeyException, NoSuchAlgorithmException, NoSuchPaddingException, UnsupportedEncodingException, InvalidAlgorithmParameterException, IllegalBlockSizeException, BadPaddingException {
        byte[] bytes = str.getBytes("UTF-8");
        SecretKeySpec secretKeySpec = new SecretKeySpec(str2.getBytes(), JceEncryptionConstants.f8529a);
        IvParameterSpec ivParameterSpec = new IvParameterSpec(f40764b.getBytes());
        Cipher cipher = Cipher.getInstance(JceEncryptionConstants.f8530b);
        cipher.init(1, secretKeySpec, ivParameterSpec);
        return C11989a.m31864a(cipher.doFinal(bytes));
    }

    @AbstractC0208af
    /* renamed from: b */
    public static String m31836b(String str, String str2) throws InvalidKeyException, NoSuchAlgorithmException, NoSuchPaddingException, InvalidAlgorithmParameterException, IllegalBlockSizeException, BadPaddingException, UnsupportedEncodingException {
        byte[] f = C11989a.m31859f(str);
        SecretKeySpec secretKeySpec = new SecretKeySpec(str2.getBytes(), JceEncryptionConstants.f8529a);
        IvParameterSpec ivParameterSpec = new IvParameterSpec(f40764b.getBytes());
        Cipher cipher = Cipher.getInstance(JceEncryptionConstants.f8530b);
        cipher.init(2, secretKeySpec, ivParameterSpec);
        return new String(cipher.doFinal(f), "UTF-8");
    }
}
