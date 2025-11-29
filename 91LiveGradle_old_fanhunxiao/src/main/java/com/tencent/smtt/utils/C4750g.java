package com.tencent.smtt.utils;

import android.util.Base64;
import java.security.KeyFactory;
import java.security.spec.X509EncodedKeySpec;
import java.util.Random;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESedeKeySpec;

/* renamed from: com.tencent.smtt.utils.g */
public class C4750g {

    /* renamed from: a */
    protected static final char[] f2831a = "0123456789abcdef".toCharArray();

    /* renamed from: b */
    private static String f2832b = "";

    /* renamed from: c */
    private static byte[] f2833c;

    /* renamed from: f */
    private static C4750g f2834f = null;

    /* renamed from: g */
    private static String f2835g;

    /* renamed from: d */
    private Cipher f2836d = null;

    /* renamed from: e */
    private Cipher f2837e = null;

    private C4750g() throws Exception {
        f2835g = String.valueOf(new Random().nextInt(89999999) + 10000000) + String.valueOf(new Random().nextInt(89999999) + 10000000) + String.valueOf(new Random().nextInt(89999999) + 10000000);
        String str = "00000000";
        for (int i = 0; i < 12; i++) {
            str = str + String.valueOf(new Random().nextInt(89999999) + 10000000);
        }
        f2833c = (str + f2835g).getBytes();
        this.f2836d = Cipher.getInstance("RSA/ECB/NoPadding");
        this.f2836d.init(1, KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(Base64.decode((m3070d() + m3071e()).getBytes(), 0))));
        f2832b = m3067b(this.f2836d.doFinal(f2833c));
        SecretKey generateSecret = SecretKeyFactory.getInstance("DESede").generateSecret(new DESedeKeySpec(f2835g.getBytes()));
        this.f2837e = Cipher.getInstance("DESede/ECB/PKCS5Padding");
        this.f2837e.init(1, generateSecret);
    }

    /* renamed from: a */
    public static C4750g m3065a() {
        try {
            if (f2834f == null) {
                f2834f = new C4750g();
            }
            return f2834f;
        } catch (Exception e) {
            f2834f = null;
            e.printStackTrace();
            return null;
        }
    }

    /* renamed from: a */
    public static byte[] m3066a(byte[] bArr, String str) throws Exception {
        SecretKey generateSecret = SecretKeyFactory.getInstance("DESede").generateSecret(new DESedeKeySpec(str.getBytes()));
        Cipher instance = Cipher.getInstance("DESede/ECB/PKCS5Padding");
        instance.init(1, generateSecret);
        return instance.doFinal(bArr);
    }

    /* renamed from: b */
    public static String m3067b(byte[] bArr) {
        char[] cArr = new char[(bArr.length * 2)];
        for (int i = 0; i < bArr.length; i++) {
            int i2 = bArr[i] & 255;
            int i3 = i * 2;
            char[] cArr2 = f2831a;
            cArr[i3] = cArr2[i2 >>> 4];
            cArr[i3 + 1] = cArr2[i2 & 15];
        }
        return new String(cArr);
    }

    /* renamed from: b */
    public static byte[] m3068b(byte[] bArr, String str) {
        try {
            SecretKey generateSecret = SecretKeyFactory.getInstance("DESede").generateSecret(new DESedeKeySpec(str.getBytes()));
            Cipher instance = Cipher.getInstance("DESede/ECB/PKCS5Padding");
            instance.init(2, generateSecret);
            return instance.doFinal(bArr);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /* renamed from: c */
    public static String m3069c() {
        return f2835g;
    }

    /* renamed from: d */
    private String m3070d() {
        return "MIGfMA0GCSqGSIb3DQEBAQUAA4GNADCBiQKBgQDcEQ3TCNWPBqgIiY7WQ/IqTOTTV2w8aZ/GPm68FK0";
    }

    /* renamed from: e */
    private String m3071e() {
        return "fAJBemZKtYR3Li46VJ+Hwnor7ZpQnblGWPFaLv5JoPqvavgB0GInuhm+T+syPs1mw0uPLWaqwvZsCfoaIvUuxy5xHJgmWARrK4/9pHyDxRlZte0PCIoR1ko5B8lVVH1X1dQIDAQAB";
    }

    /* renamed from: a */
    public byte[] mo52624a(byte[] bArr) throws Exception {
        return this.f2837e.doFinal(bArr);
    }

    /* renamed from: b */
    public String mo52625b() {
        return f2832b;
    }

    /* renamed from: c */
    public byte[] mo52626c(byte[] bArr) {
        try {
            SecretKey generateSecret = SecretKeyFactory.getInstance("DESede").generateSecret(new DESedeKeySpec(f2835g.getBytes()));
            Cipher instance = Cipher.getInstance("DESede/ECB/PKCS5Padding");
            instance.init(2, generateSecret);
            return instance.doFinal(bArr);
        } catch (Exception e) {
            TbsLog.m2977i(e);
            return null;
        }
    }
}
