package com.tencent.smtt.utils;

import android.util.Base64;
import java.security.KeyFactory;
import java.security.spec.X509EncodedKeySpec;
import java.util.Random;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESedeKeySpec;
import kotlin.UByte;

/* renamed from: com.tencent.smtt.utils.g */
/* loaded from: classes12.dex */
public class C8645g {

    /* renamed from: b */
    private static String f4084b = "";

    /* renamed from: c */
    private static byte[] f4085c;

    /* renamed from: g */
    private static String f4087g;

    /* renamed from: d */
    private Cipher f4088d;

    /* renamed from: e */
    private Cipher f4089e;

    /* renamed from: a */
    protected static final char[] f4083a = "0123456789abcdef".toCharArray();

    /* renamed from: f */
    private static C8645g f4086f = null;

    private C8645g() throws Exception {
        this.f4088d = null;
        this.f4089e = null;
        f4087g = String.valueOf(new Random().nextInt(89999999) + 10000000) + String.valueOf(new Random().nextInt(89999999) + 10000000) + String.valueOf(new Random().nextInt(89999999) + 10000000);
        String str = "00000000";
        for (int i = 0; i < 12; i++) {
            str = str + String.valueOf(new Random().nextInt(89999999) + 10000000);
        }
        f4085c = (str + f4087g).getBytes();
        this.f4088d = Cipher.getInstance("RSA/ECB/NoPadding");
        this.f4088d.init(1, KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(Base64.decode((m434d() + m433e()).getBytes(), 0))));
        f4084b = m438b(this.f4088d.doFinal(f4085c));
        SecretKey generateSecret = SecretKeyFactory.getInstance("DESede").generateSecret(new DESedeKeySpec(f4087g.getBytes()));
        this.f4089e = Cipher.getInstance("DESede/ECB/PKCS5Padding");
        this.f4089e.init(1, generateSecret);
    }

    /* renamed from: a */
    public static C8645g m442a() {
        try {
            if (f4086f == null) {
                f4086f = new C8645g();
            }
            return f4086f;
        } catch (Exception e) {
            f4086f = null;
            e.printStackTrace();
            return null;
        }
    }

    /* renamed from: a */
    public static byte[] m440a(byte[] bArr, String str) throws Exception {
        SecretKey generateSecret = SecretKeyFactory.getInstance("DESede").generateSecret(new DESedeKeySpec(str.getBytes()));
        Cipher cipher = Cipher.getInstance("DESede/ECB/PKCS5Padding");
        cipher.init(1, generateSecret);
        return cipher.doFinal(bArr);
    }

    /* renamed from: b */
    public static String m438b(byte[] bArr) {
        char[] cArr = new char[bArr.length * 2];
        for (int i = 0; i < bArr.length; i++) {
            int i2 = bArr[i] & UByte.MAX_VALUE;
            int i3 = i * 2;
            char[] cArr2 = f4083a;
            cArr[i3] = cArr2[i2 >>> 4];
            cArr[i3 + 1] = cArr2[i2 & 15];
        }
        return new String(cArr);
    }

    /* renamed from: b */
    public static byte[] m437b(byte[] bArr, String str) {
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
    public static String m436c() {
        return f4087g;
    }

    /* renamed from: d */
    private String m434d() {
        return "MIGfMA0GCSqGSIb3DQEBAQUAA4GNADCBiQKBgQDcEQ3TCNWPBqgIiY7WQ/IqTOTTV2w8aZ/GPm68FK0";
    }

    /* renamed from: e */
    private String m433e() {
        return "fAJBemZKtYR3Li46VJ+Hwnor7ZpQnblGWPFaLv5JoPqvavgB0GInuhm+T+syPs1mw0uPLWaqwvZsCfoaIvUuxy5xHJgmWARrK4/9pHyDxRlZte0PCIoR1ko5B8lVVH1X1dQIDAQAB";
    }

    /* renamed from: a */
    public byte[] m441a(byte[] bArr) throws Exception {
        return this.f4089e.doFinal(bArr);
    }

    /* renamed from: b */
    public String m439b() {
        return f4084b;
    }

    /* renamed from: c */
    public byte[] m435c(byte[] bArr) {
        try {
            SecretKey generateSecret = SecretKeyFactory.getInstance("DESede").generateSecret(new DESedeKeySpec(f4087g.getBytes()));
            Cipher cipher = Cipher.getInstance("DESede/ECB/PKCS5Padding");
            cipher.init(2, generateSecret);
            return cipher.doFinal(bArr);
        } catch (Exception e) {
            TbsLog.m519i(e);
            return null;
        }
    }
}
