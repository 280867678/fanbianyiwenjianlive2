package com.tencent.smtt.utils;

import android.util.Base64;
import com.tencent.smtt.sdk.stat.C4695a;
import java.security.KeyFactory;
import java.security.Provider;
import java.security.Security;
import java.security.spec.X509EncodedKeySpec;
import java.util.Random;
import javax.crypto.Cipher;

/* renamed from: com.tencent.smtt.utils.h */
public class C4751h {

    /* renamed from: a */
    private static final char[] f2838a = "0123456789abcdef".toCharArray();

    /* renamed from: b */
    private static C4751h f2839b;

    /* renamed from: c */
    private String f2840c = (this.f2842e + String.valueOf(new Random().nextInt(89999999) + 10000000));

    /* renamed from: d */
    private String f2841d;

    /* renamed from: e */
    private String f2842e = String.valueOf(new Random().nextInt(89999999) + 10000000);

    private C4751h() {
    }

    /* renamed from: a */
    public static synchronized C4751h m3075a() {
        C4751h hVar;
        synchronized (C4751h.class) {
            if (f2839b == null) {
                f2839b = new C4751h();
            }
            hVar = f2839b;
        }
        return hVar;
    }

    /* renamed from: b */
    private String m3076b(byte[] bArr) {
        char[] cArr = new char[(bArr.length * 2)];
        for (int i = 0; i < bArr.length; i++) {
            int i2 = bArr[i] & 255;
            int i3 = i * 2;
            char[] cArr2 = f2838a;
            cArr[i3] = cArr2[i2 >>> 4];
            cArr[i3 + 1] = cArr2[i2 & 15];
        }
        return new String(cArr);
    }

    /* renamed from: a */
    public byte[] mo52627a(byte[] bArr) throws Exception {
        return C4695a.m2744a(this.f2842e.getBytes(), bArr, 1);
    }

    /* renamed from: b */
    public void mo52628b() throws Exception {
        Security.addProvider((Provider) Class.forName("com.android.org.bouncycastle.jce.provider.BouncyCastleProvider", true, ClassLoader.getSystemClassLoader()).newInstance());
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(6:2|3|4|5|6|9) */
    /* JADX WARNING: Code restructure failed: missing block: B:7:0x001b, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:8:0x001c, code lost:
        r0.printStackTrace();
     */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x0013 */
    /* renamed from: c */
    public String mo52629c() throws Exception {
        if (this.f2841d == null) {
            byte[] bytes = this.f2840c.getBytes();
            Cipher cipher = null;
            cipher = Cipher.getInstance("RSA/ECB/NoPadding");
            mo52628b();
            cipher = Cipher.getInstance("RSA/ECB/NoPadding");
            cipher.init(1, KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(Base64.decode("MCwwDQYJKoZIhvcNAQEBBQADGwAwGAIRAMRB/Q0hTCD+XtnQhpQJefUCAwEAAQ==".getBytes(), 0))));
            this.f2841d = m3076b(cipher.doFinal(bytes));
        }
        return this.f2841d;
    }
}
