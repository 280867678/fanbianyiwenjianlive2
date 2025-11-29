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

/* loaded from: classes2.dex */
public class g {

    /* renamed from: b  reason: collision with root package name */
    public static String f7347b = "";

    /* renamed from: c  reason: collision with root package name */
    public static byte[] f7348c;

    /* renamed from: g  reason: collision with root package name */
    public static String f7350g;

    /* renamed from: d  reason: collision with root package name */
    public Cipher f7351d;

    /* renamed from: e  reason: collision with root package name */
    public Cipher f7352e;

    /* renamed from: a  reason: collision with root package name */
    public static final char[] f7346a = "0123456789abcdef".toCharArray();

    /* renamed from: f  reason: collision with root package name */
    public static g f7349f = null;

    public g() throws Exception {
        this.f7351d = null;
        this.f7352e = null;
        f7350g = String.valueOf(new Random().nextInt(89999999) + 10000000) + String.valueOf(new Random().nextInt(89999999) + 10000000) + String.valueOf(new Random().nextInt(89999999) + 10000000);
        String str = "00000000";
        for (int i2 = 0; i2 < 12; i2++) {
            str = str + String.valueOf(new Random().nextInt(89999999) + 10000000);
        }
        f7348c = (str + f7350g).getBytes();
        this.f7351d = Cipher.getInstance("RSA/ECB/NoPadding");
        this.f7351d.init(1, KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(Base64.decode((d() + e()).getBytes(), 0))));
        f7347b = b(this.f7351d.doFinal(f7348c));
        SecretKey generateSecret = SecretKeyFactory.getInstance("DESede").generateSecret(new DESedeKeySpec(f7350g.getBytes()));
        this.f7352e = Cipher.getInstance("DESede/ECB/PKCS5Padding");
        this.f7352e.init(1, generateSecret);
    }

    public static g a() {
        try {
            if (f7349f == null) {
                f7349f = new g();
            }
            return f7349f;
        } catch (Exception e2) {
            f7349f = null;
            e2.printStackTrace();
            return null;
        }
    }

    public static byte[] a(byte[] bArr, String str) throws Exception {
        SecretKey generateSecret = SecretKeyFactory.getInstance("DESede").generateSecret(new DESedeKeySpec(str.getBytes()));
        Cipher instance = Cipher.getInstance("DESede/ECB/PKCS5Padding");
        instance.init(1, generateSecret);
        return instance.doFinal(bArr);
    }

    public static String b(byte[] bArr) {
        char[] cArr = new char[bArr.length * 2];
        for (int i2 = 0; i2 < bArr.length; i2++) {
            int i3 = bArr[i2] & Constants.UNKNOWN;
            int i4 = i2 * 2;
            char[] cArr2 = f7346a;
            cArr[i4] = cArr2[i3 >>> 4];
            cArr[i4 + 1] = cArr2[i3 & 15];
        }
        return new String(cArr);
    }

    public static byte[] b(byte[] bArr, String str) {
        try {
            SecretKey generateSecret = SecretKeyFactory.getInstance("DESede").generateSecret(new DESedeKeySpec(str.getBytes()));
            Cipher instance = Cipher.getInstance("DESede/ECB/PKCS5Padding");
            instance.init(2, generateSecret);
            return instance.doFinal(bArr);
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }

    public static String c() {
        return f7350g;
    }

    private String d() {
        return "MIGfMA0GCSqGSIb3DQEBAQUAA4GNADCBiQKBgQDcEQ3TCNWPBqgIiY7WQ/IqTOTTV2w8aZ/GPm68FK0";
    }

    private String e() {
        return "fAJBemZKtYR3Li46VJ+Hwnor7ZpQnblGWPFaLv5JoPqvavgB0GInuhm+T+syPs1mw0uPLWaqwvZsCfoaIvUuxy5xHJgmWARrK4/9pHyDxRlZte0PCIoR1ko5B8lVVH1X1dQIDAQAB";
    }

    public byte[] a(byte[] bArr) throws Exception {
        return this.f7352e.doFinal(bArr);
    }

    public String b() {
        return f7347b;
    }

    public byte[] c(byte[] bArr) {
        try {
            SecretKey generateSecret = SecretKeyFactory.getInstance("DESede").generateSecret(new DESedeKeySpec(f7350g.getBytes()));
            Cipher instance = Cipher.getInstance("DESede/ECB/PKCS5Padding");
            instance.init(2, generateSecret);
            return instance.doFinal(bArr);
        } catch (Exception e2) {
            TbsLog.i(e2);
            return null;
        }
    }
}
