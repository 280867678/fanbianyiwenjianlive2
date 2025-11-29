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
public class C13289g {

    /* renamed from: b */
    private static String f46539b = "";

    /* renamed from: c */
    private static byte[] f46540c;

    /* renamed from: g */
    private static String f46542g;

    /* renamed from: d */
    private Cipher f46543d;

    /* renamed from: e */
    private Cipher f46544e;

    /* renamed from: a */
    protected static final char[] f46538a = "0123456789abcdef".toCharArray();

    /* renamed from: f */
    private static C13289g f46541f = null;

    private C13289g() throws Exception {
        this.f46543d = null;
        this.f46544e = null;
        f46542g = String.valueOf(new Random().nextInt(89999999) + 10000000) + String.valueOf(new Random().nextInt(89999999) + 10000000) + String.valueOf(new Random().nextInt(89999999) + 10000000);
        String str = "00000000";
        for (int i = 0; i < 12; i++) {
            str = str + String.valueOf(new Random().nextInt(89999999) + 10000000);
        }
        f46540c = (str + f46542g).getBytes();
        this.f46543d = Cipher.getInstance("RSA/ECB/NoPadding");
        this.f46543d.init(1, KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(Base64.decode((m26508d() + m26507e()).getBytes(), 0))));
        f46539b = m26512b(this.f46543d.doFinal(f46540c));
        SecretKey generateSecret = SecretKeyFactory.getInstance("DESede").generateSecret(new DESedeKeySpec(f46542g.getBytes()));
        this.f46544e = Cipher.getInstance("DESede/ECB/PKCS5Padding");
        this.f46544e.init(1, generateSecret);
    }

    /* renamed from: a */
    public static C13289g m26516a() {
        try {
            if (f46541f == null) {
                f46541f = new C13289g();
            }
            return f46541f;
        } catch (Exception e) {
            f46541f = null;
            e.printStackTrace();
            return null;
        }
    }

    /* renamed from: a */
    public static byte[] m26514a(byte[] bArr, String str) throws Exception {
        SecretKey generateSecret = SecretKeyFactory.getInstance("DESede").generateSecret(new DESedeKeySpec(str.getBytes()));
        Cipher cipher = Cipher.getInstance("DESede/ECB/PKCS5Padding");
        cipher.init(1, generateSecret);
        return cipher.doFinal(bArr);
    }

    /* renamed from: b */
    public static String m26512b(byte[] bArr) {
        char[] cArr = new char[bArr.length * 2];
        for (int i = 0; i < bArr.length; i++) {
            int i2 = bArr[i] & 255;
            int i3 = i * 2;
            char[] cArr2 = f46538a;
            cArr[i3] = cArr2[i2 >>> 4];
            cArr[i3 + 1] = cArr2[i2 & 15];
        }
        return new String(cArr);
    }

    /* renamed from: b */
    public static byte[] m26511b(byte[] bArr, String str) {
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
    public static String m26510c() {
        return f46542g;
    }

    /* renamed from: d */
    private String m26508d() {
        return "MIGfMA0GCSqGSIb3DQEBAQUAA4GNADCBiQKBgQDcEQ3TCNWPBqgIiY7WQ/IqTOTTV2w8aZ/GPm68FK0";
    }

    /* renamed from: e */
    private String m26507e() {
        return "fAJBemZKtYR3Li46VJ+Hwnor7ZpQnblGWPFaLv5JoPqvavgB0GInuhm+T+syPs1mw0uPLWaqwvZsCfoaIvUuxy5xHJgmWARrK4/9pHyDxRlZte0PCIoR1ko5B8lVVH1X1dQIDAQAB";
    }

    /* renamed from: a */
    public byte[] m26515a(byte[] bArr) throws Exception {
        return this.f46544e.doFinal(bArr);
    }

    /* renamed from: b */
    public String m26513b() {
        return f46539b;
    }

    /* renamed from: c */
    public byte[] m26509c(byte[] bArr) {
        try {
            SecretKey generateSecret = SecretKeyFactory.getInstance("DESede").generateSecret(new DESedeKeySpec(f46542g.getBytes()));
            Cipher cipher = Cipher.getInstance("DESede/ECB/PKCS5Padding");
            cipher.init(2, generateSecret);
            return cipher.doFinal(bArr);
        } catch (Exception e) {
            TbsLog.m26593i(e);
            return null;
        }
    }
}
