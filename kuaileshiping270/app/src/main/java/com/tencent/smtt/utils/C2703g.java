package com.tencent.smtt.utils;

import android.util.Base64;
import com.google.android.exoplayer2.audio.AudioTimestampPoller;
import java.security.KeyFactory;
import java.security.spec.X509EncodedKeySpec;
import java.util.Random;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESedeKeySpec;

/* renamed from: com.tencent.smtt.utils.g */
/* loaded from: classes4.dex */
public class C2703g {

    /* renamed from: b */
    public static String f2077b = "";

    /* renamed from: c */
    public static byte[] f2078c;

    /* renamed from: g */
    public static String f2080g;

    /* renamed from: d */
    public Cipher f2081d;

    /* renamed from: e */
    public Cipher f2082e;

    /* renamed from: a */
    public static final char[] f2076a = "0123456789abcdef".toCharArray();

    /* renamed from: f */
    public static C2703g f2079f = null;

    public C2703g() throws Exception {
        this.f2081d = null;
        this.f2082e = null;
        f2080g = String.valueOf(new Random().nextInt(89999999) + AudioTimestampPoller.SLOW_POLL_INTERVAL_US) + String.valueOf(new Random().nextInt(89999999) + AudioTimestampPoller.SLOW_POLL_INTERVAL_US) + String.valueOf(new Random().nextInt(89999999) + AudioTimestampPoller.SLOW_POLL_INTERVAL_US);
        String str = "00000000";
        for (int i = 0; i < 12; i++) {
            str = str + String.valueOf(new Random().nextInt(89999999) + AudioTimestampPoller.SLOW_POLL_INTERVAL_US);
        }
        f2078c = (str + f2080g).getBytes();
        this.f2081d = Cipher.getInstance("RSA/ECB/NoPadding");
        this.f2081d.init(1, KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(Base64.decode((m121d() + m120e()).getBytes(), 0))));
        f2077b = m125b(this.f2081d.doFinal(f2078c));
        SecretKey generateSecret = SecretKeyFactory.getInstance("DESede").generateSecret(new DESedeKeySpec(f2080g.getBytes()));
        Cipher cipher = Cipher.getInstance("DESede/ECB/PKCS5Padding");
        this.f2082e = cipher;
        cipher.init(1, generateSecret);
    }

    /* renamed from: a */
    public static C2703g m129a() {
        try {
            if (f2079f == null) {
                f2079f = new C2703g();
            }
            return f2079f;
        } catch (Exception e) {
            f2079f = null;
            e.printStackTrace();
            return null;
        }
    }

    /* renamed from: a */
    public static byte[] m127a(byte[] bArr, String str) throws Exception {
        SecretKey generateSecret = SecretKeyFactory.getInstance("DESede").generateSecret(new DESedeKeySpec(str.getBytes()));
        Cipher cipher = Cipher.getInstance("DESede/ECB/PKCS5Padding");
        cipher.init(1, generateSecret);
        return cipher.doFinal(bArr);
    }

    /* renamed from: b */
    public static String m125b(byte[] bArr) {
        char[] cArr = new char[bArr.length * 2];
        for (int i = 0; i < bArr.length; i++) {
            int i2 = bArr[i] & 255;
            int i3 = i * 2;
            char[] cArr2 = f2076a;
            cArr[i3] = cArr2[i2 >>> 4];
            cArr[i3 + 1] = cArr2[i2 & 15];
        }
        return new String(cArr);
    }

    /* renamed from: b */
    public static byte[] m124b(byte[] bArr, String str) {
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
    public static String m123c() {
        return f2080g;
    }

    /* renamed from: d */
    private String m121d() {
        return "MIGfMA0GCSqGSIb3DQEBAQUAA4GNADCBiQKBgQDcEQ3TCNWPBqgIiY7WQ/IqTOTTV2w8aZ/GPm68FK0";
    }

    /* renamed from: e */
    private String m120e() {
        return "fAJBemZKtYR3Li46VJ+Hwnor7ZpQnblGWPFaLv5JoPqvavgB0GInuhm+T+syPs1mw0uPLWaqwvZsCfoaIvUuxy5xHJgmWARrK4/9pHyDxRlZte0PCIoR1ko5B8lVVH1X1dQIDAQAB";
    }

    /* renamed from: a */
    public byte[] m128a(byte[] bArr) throws Exception {
        return this.f2082e.doFinal(bArr);
    }

    /* renamed from: b */
    public String m126b() {
        return f2077b;
    }

    /* renamed from: c */
    public byte[] m122c(byte[] bArr) {
        try {
            SecretKey generateSecret = SecretKeyFactory.getInstance("DESede").generateSecret(new DESedeKeySpec(f2080g.getBytes()));
            Cipher cipher = Cipher.getInstance("DESede/ECB/PKCS5Padding");
            cipher.init(2, generateSecret);
            return cipher.doFinal(bArr);
        } catch (Exception e) {
            TbsLog.m212i(e);
            return null;
        }
    }
}
