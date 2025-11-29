package com.tencent.smtt.utils;

import android.util.Base64;
import com.google.android.exoplayer2.audio.AudioTimestampPoller;
import com.tencent.smtt.sdk.stat.C2641a;
import java.security.KeyFactory;
import java.security.Provider;
import java.security.Security;
import java.security.spec.X509EncodedKeySpec;
import java.util.Random;
import javax.crypto.Cipher;

/* renamed from: com.tencent.smtt.utils.h */
/* loaded from: classes4.dex */
public class C2704h {

    /* renamed from: a */
    public static final char[] f2083a = "0123456789abcdef".toCharArray();

    /* renamed from: b */
    public static C2704h f2084b;

    /* renamed from: c */
    public String f2085c;

    /* renamed from: d */
    public String f2086d;

    /* renamed from: e */
    public String f2087e;

    public C2704h() {
        int nextInt = new Random().nextInt(89999999) + AudioTimestampPoller.SLOW_POLL_INTERVAL_US;
        int nextInt2 = new Random().nextInt(89999999) + AudioTimestampPoller.SLOW_POLL_INTERVAL_US;
        this.f2087e = String.valueOf(nextInt);
        this.f2085c = this.f2087e + String.valueOf(nextInt2);
    }

    /* renamed from: a */
    public static synchronized C2704h m119a() {
        C2704h hVar;
        synchronized (C2704h.class) {
            if (f2084b == null) {
                f2084b = new C2704h();
            }
            hVar = f2084b;
        }
        return hVar;
    }

    /* renamed from: b */
    private String m116b(byte[] bArr) {
        char[] cArr = new char[bArr.length * 2];
        for (int i = 0; i < bArr.length; i++) {
            int i2 = bArr[i] & 255;
            int i3 = i * 2;
            char[] cArr2 = f2083a;
            cArr[i3] = cArr2[i2 >>> 4];
            cArr[i3 + 1] = cArr2[i2 & 15];
        }
        return new String(cArr);
    }

    /* renamed from: a */
    public byte[] m118a(byte[] bArr) throws Exception {
        return C2641a.m456a(this.f2087e.getBytes(), bArr, 1);
    }

    /* renamed from: b */
    public void m117b() throws Exception {
        Security.addProvider((Provider) Class.forName("com.android.org.bouncycastle.jce.provider.BouncyCastleProvider", true, ClassLoader.getSystemClassLoader()).newInstance());
    }

    /* renamed from: c */
    public String m115c() throws Exception {
        if (this.f2086d == null) {
            byte[] bytes = this.f2085c.getBytes();
            Cipher cipher = null;
            try {
                try {
                    cipher = Cipher.getInstance("RSA/ECB/NoPadding");
                } catch (Exception e) {
                    e.printStackTrace();
                }
            } catch (Exception unused) {
                m117b();
                cipher = Cipher.getInstance("RSA/ECB/NoPadding");
            }
            cipher.init(1, KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(Base64.decode("MCwwDQYJKoZIhvcNAQEBBQADGwAwGAIRAMRB/Q0hTCD+XtnQhpQJefUCAwEAAQ==".getBytes(), 0))));
            this.f2086d = m116b(cipher.doFinal(bytes));
        }
        return this.f2086d;
    }
}
