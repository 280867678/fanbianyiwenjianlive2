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
/* loaded from: classes9.dex */
public class C8651g {

    /* renamed from: b */
    private static String f4082b = "";

    /* renamed from: c */
    private static byte[] f4083c;

    /* renamed from: g */
    private static String f4085g;

    /* renamed from: d */
    private Cipher f4086d;

    /* renamed from: e */
    private Cipher f4087e;

    /* renamed from: a */
    protected static final char[] f4081a = "0123456789abcdef".toCharArray();

    /* renamed from: f */
    private static C8651g f4084f = null;

    private C8651g() throws Exception {
        this.f4086d = null;
        this.f4087e = null;
        f4085g = String.valueOf(new Random().nextInt(89999999) + 10000000) + String.valueOf(new Random().nextInt(89999999) + 10000000) + String.valueOf(new Random().nextInt(89999999) + 10000000);
        String str = "00000000";
        for (int i = 0; i < 12; i++) {
            str = str + String.valueOf(new Random().nextInt(89999999) + 10000000);
        }
        f4083c = (str + f4085g).getBytes();
        this.f4086d = Cipher.getInstance("RSA/ECB/NoPadding");
        this.f4086d.init(1, KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(Base64.decode((m307d() + m306e()).getBytes(), 0))));
        f4082b = m311b(this.f4086d.doFinal(f4083c));
        SecretKey generateSecret = SecretKeyFactory.getInstance("DESede").generateSecret(new DESedeKeySpec(f4085g.getBytes()));
        this.f4087e = Cipher.getInstance("DESede/ECB/PKCS5Padding");
        this.f4087e.init(1, generateSecret);
    }

    /* renamed from: a */
    public static C8651g m315a() {
        try {
            if (f4084f == null) {
                f4084f = new C8651g();
            }
            return f4084f;
        } catch (Exception e) {
            f4084f = null;
            e.printStackTrace();
            return null;
        }
    }

    /* renamed from: a */
    public static byte[] m313a(byte[] bArr, String str) throws Exception {
        SecretKey generateSecret = SecretKeyFactory.getInstance("DESede").generateSecret(new DESedeKeySpec(str.getBytes()));
        Cipher instance = Cipher.getInstance("DESede/ECB/PKCS5Padding");
        instance.init(1, generateSecret);
        return instance.doFinal(bArr);
    }

    /* renamed from: b */
    public static String m311b(byte[] bArr) {
        char[] cArr = new char[bArr.length * 2];
        for (int i = 0; i < bArr.length; i++) {
            int i2 = bArr[i] & UByte.MAX_VALUE;
            int i3 = i * 2;
            char[] cArr2 = f4081a;
            cArr[i3] = cArr2[i2 >>> 4];
            cArr[i3 + 1] = cArr2[i2 & 15];
        }
        return new String(cArr);
    }

    /* renamed from: b */
    public static byte[] m310b(byte[] bArr, String str) {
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
    public static String m309c() {
        return f4085g;
    }

    /* renamed from: d */
    private String m307d() {
        return "MIGfMA0GCSqGSIb3DQEBAQUAA4GNADCBiQKBgQDcEQ3TCNWPBqgIiY7WQ/IqTOTTV2w8aZ/GPm68FK0";
    }

    /* renamed from: e */
    private String m306e() {
        return "fAJBemZKtYR3Li46VJ+Hwnor7ZpQnblGWPFaLv5JoPqvavgB0GInuhm+T+syPs1mw0uPLWaqwvZsCfoaIvUuxy5xHJgmWARrK4/9pHyDxRlZte0PCIoR1ko5B8lVVH1X1dQIDAQAB";
    }

    /* renamed from: a */
    public byte[] m314a(byte[] bArr) throws Exception {
        return this.f4087e.doFinal(bArr);
    }

    /* renamed from: b */
    public String m312b() {
        return f4082b;
    }

    /* renamed from: c */
    public byte[] m308c(byte[] bArr) {
        try {
            SecretKey generateSecret = SecretKeyFactory.getInstance("DESede").generateSecret(new DESedeKeySpec(f4085g.getBytes()));
            Cipher instance = Cipher.getInstance("DESede/ECB/PKCS5Padding");
            instance.init(2, generateSecret);
            return instance.doFinal(bArr);
        } catch (Exception e) {
            TbsLog.m392i(e);
            return null;
        }
    }
}
