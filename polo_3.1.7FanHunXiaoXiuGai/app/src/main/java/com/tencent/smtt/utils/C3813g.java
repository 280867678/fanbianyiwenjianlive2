package com.tencent.smtt.utils;

import android.util.Base64;
import com.flurry.android.Constants;
import java.security.KeyFactory;
import java.security.spec.X509EncodedKeySpec;
import java.util.Random;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESedeKeySpec;

/* renamed from: com.tencent.smtt.utils.g */
/* loaded from: classes2.dex */
public class C3813g {

    /* renamed from: b */
    public static String f11487b = "";

    /* renamed from: c */
    public static byte[] f11488c;

    /* renamed from: g */
    public static String f11490g;

    /* renamed from: d */
    public Cipher f11491d;

    /* renamed from: e */
    public Cipher f11492e;

    /* renamed from: a */
    public static final char[] f11486a = "0123456789abcdef".toCharArray();

    /* renamed from: f */
    public static C3813g f11489f = null;

    public C3813g() throws Exception {
        this.f11491d = null;
        this.f11492e = null;
        f11490g = String.valueOf(new Random().nextInt(89999999) + 10000000) + String.valueOf(new Random().nextInt(89999999) + 10000000) + String.valueOf(new Random().nextInt(89999999) + 10000000);
        String str = "00000000";
        for (int i = 0; i < 12; i++) {
            str = str + String.valueOf(new Random().nextInt(89999999) + 10000000);
        }
        f11488c = (str + f11490g).getBytes();
        this.f11491d = Cipher.getInstance("RSA/ECB/NoPadding");
        this.f11491d.init(1, KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(Base64.decode((m11247d() + m11246e()).getBytes(), 0))));
        f11487b = m11251b(this.f11491d.doFinal(f11488c));
        SecretKey generateSecret = SecretKeyFactory.getInstance("DESede").generateSecret(new DESedeKeySpec(f11490g.getBytes()));
        this.f11492e = Cipher.getInstance("DESede/ECB/PKCS5Padding");
        this.f11492e.init(1, generateSecret);
    }

    /* renamed from: a */
    public static C3813g m11255a() {
        try {
            if (f11489f == null) {
                f11489f = new C3813g();
            }
            return f11489f;
        } catch (Exception e) {
            f11489f = null;
            e.printStackTrace();
            return null;
        }
    }

    /* renamed from: a */
    public static byte[] m11253a(byte[] bArr, String str) throws Exception {
        SecretKey generateSecret = SecretKeyFactory.getInstance("DESede").generateSecret(new DESedeKeySpec(str.getBytes()));
        Cipher instance = Cipher.getInstance("DESede/ECB/PKCS5Padding");
        instance.init(1, generateSecret);
        return instance.doFinal(bArr);
    }

    /* renamed from: b */
    public static String m11251b(byte[] bArr) {
        char[] cArr = new char[bArr.length * 2];
        for (int i = 0; i < bArr.length; i++) {
            int i2 = bArr[i] & Constants.UNKNOWN;
            int i3 = i * 2;
            char[] cArr2 = f11486a;
            cArr[i3] = cArr2[i2 >>> 4];
            cArr[i3 + 1] = cArr2[i2 & 15];
        }
        return new String(cArr);
    }

    /* renamed from: b */
    public static byte[] m11250b(byte[] bArr, String str) {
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
    public static String m11249c() {
        return f11490g;
    }

    /* renamed from: d */
    private String m11247d() {
        return "MIGfMA0GCSqGSIb3DQEBAQUAA4GNADCBiQKBgQDcEQ3TCNWPBqgIiY7WQ/IqTOTTV2w8aZ/GPm68FK0";
    }

    /* renamed from: e */
    private String m11246e() {
        return "fAJBemZKtYR3Li46VJ+Hwnor7ZpQnblGWPFaLv5JoPqvavgB0GInuhm+T+syPs1mw0uPLWaqwvZsCfoaIvUuxy5xHJgmWARrK4/9pHyDxRlZte0PCIoR1ko5B8lVVH1X1dQIDAQAB";
    }

    /* renamed from: a */
    public byte[] m11254a(byte[] bArr) throws Exception {
        return this.f11492e.doFinal(bArr);
    }

    /* renamed from: b */
    public String m11252b() {
        return f11487b;
    }

    /* renamed from: c */
    public byte[] m11248c(byte[] bArr) {
        try {
            SecretKey generateSecret = SecretKeyFactory.getInstance("DESede").generateSecret(new DESedeKeySpec(f11490g.getBytes()));
            Cipher instance = Cipher.getInstance("DESede/ECB/PKCS5Padding");
            instance.init(2, generateSecret);
            return instance.doFinal(bArr);
        } catch (Exception e) {
            TbsLog.m11332i(e);
            return null;
        }
    }
}
