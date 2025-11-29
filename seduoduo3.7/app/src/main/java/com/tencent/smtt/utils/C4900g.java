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
/* loaded from: classes2.dex */
public class C4900g {

    /* renamed from: b */
    public static String f33849b = "";

    /* renamed from: c */
    public static byte[] f33850c;

    /* renamed from: g */
    public static String f33852g;

    /* renamed from: d */
    public Cipher f33853d;

    /* renamed from: e */
    public Cipher f33854e;

    /* renamed from: a */
    public static final char[] f33848a = "0123456789abcdef".toCharArray();

    /* renamed from: f */
    public static C4900g f33851f = null;

    public C4900g() throws Exception {
        this.f33853d = null;
        this.f33854e = null;
        f33852g = String.valueOf(new Random().nextInt(89999999) + 10000000) + String.valueOf(new Random().nextInt(89999999) + 10000000) + String.valueOf(new Random().nextInt(89999999) + 10000000);
        String str = "00000000";
        for (int i = 0; i < 12; i++) {
            str = str + String.valueOf(new Random().nextInt(89999999) + 10000000);
        }
        f33850c = (str + f33852g).getBytes();
        this.f33853d = Cipher.getInstance("RSA/ECB/NoPadding");
        this.f33853d.init(1, KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(Base64.decode((m7528d() + m7527e()).getBytes(), 0))));
        f33849b = m7532b(this.f33853d.doFinal(f33850c));
        SecretKey generateSecret = SecretKeyFactory.getInstance("DESede").generateSecret(new DESedeKeySpec(f33852g.getBytes()));
        this.f33854e = Cipher.getInstance("DESede/ECB/PKCS5Padding");
        this.f33854e.init(1, generateSecret);
    }

    /* renamed from: a */
    public static C4900g m7536a() {
        try {
            if (f33851f == null) {
                f33851f = new C4900g();
            }
            return f33851f;
        } catch (Exception e) {
            f33851f = null;
            e.printStackTrace();
            return null;
        }
    }

    /* renamed from: a */
    public static byte[] m7534a(byte[] bArr, String str) throws Exception {
        SecretKey generateSecret = SecretKeyFactory.getInstance("DESede").generateSecret(new DESedeKeySpec(str.getBytes()));
        Cipher cipher = Cipher.getInstance("DESede/ECB/PKCS5Padding");
        cipher.init(1, generateSecret);
        return cipher.doFinal(bArr);
    }

    /* renamed from: b */
    public static String m7532b(byte[] bArr) {
        char[] cArr = new char[bArr.length * 2];
        for (int i = 0; i < bArr.length; i++) {
            int i2 = bArr[i] & 255;
            int i3 = i * 2;
            char[] cArr2 = f33848a;
            cArr[i3] = cArr2[i2 >>> 4];
            cArr[i3 + 1] = cArr2[i2 & 15];
        }
        return new String(cArr);
    }

    /* renamed from: b */
    public static byte[] m7531b(byte[] bArr, String str) {
        try {
            SecretKey generateSecret = SecretKeyFactory.getInstance("DESede").generateSecret(new DESedeKeySpec(str.getBytes()));
            Cipher cipher = Cipher.getInstance("DESede/ECB/PKCS5Padding");
            cipher.init(2, generateSecret);
            return cipher.doFinal(bArr);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /* renamed from: c */
    public static String m7530c() {
        return f33852g;
    }

    /* renamed from: d */
    private String m7528d() {
        return "MIGfMA0GCSqGSIb3DQEBAQUAA4GNADCBiQKBgQDcEQ3TCNWPBqgIiY7WQ/IqTOTTV2w8aZ/GPm68FK0";
    }

    /* renamed from: e */
    private String m7527e() {
        return "fAJBemZKtYR3Li46VJ+Hwnor7ZpQnblGWPFaLv5JoPqvavgB0GInuhm+T+syPs1mw0uPLWaqwvZsCfoaIvUuxy5xHJgmWARrK4/9pHyDxRlZte0PCIoR1ko5B8lVVH1X1dQIDAQAB";
    }

    /* renamed from: a */
    public byte[] m7535a(byte[] bArr) throws Exception {
        return this.f33854e.doFinal(bArr);
    }

    /* renamed from: b */
    public String m7533b() {
        return f33849b;
    }

    /* renamed from: c */
    public byte[] m7529c(byte[] bArr) {
        try {
            SecretKey generateSecret = SecretKeyFactory.getInstance("DESede").generateSecret(new DESedeKeySpec(f33852g.getBytes()));
            Cipher cipher = Cipher.getInstance("DESede/ECB/PKCS5Padding");
            cipher.init(2, generateSecret);
            return cipher.doFinal(bArr);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
