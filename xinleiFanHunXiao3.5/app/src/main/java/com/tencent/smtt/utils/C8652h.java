package com.tencent.smtt.utils;

import android.util.Base64;
import com.tencent.smtt.sdk.stat.C8596a;
import java.security.KeyFactory;
import java.security.Provider;
import java.security.Security;
import java.security.spec.X509EncodedKeySpec;
import java.util.Random;
import javax.crypto.Cipher;
import kotlin.UByte;

/* renamed from: com.tencent.smtt.utils.h */
/* loaded from: classes9.dex */
public class C8652h {

    /* renamed from: a */
    private static final char[] f4088a = "0123456789abcdef".toCharArray();

    /* renamed from: b */
    private static C8652h f4089b;

    /* renamed from: d */
    private String f4091d;

    /* renamed from: e */
    private String f4092e = String.valueOf(new Random().nextInt(89999999) + 10000000);

    /* renamed from: c */
    private String f4090c = this.f4092e + String.valueOf(new Random().nextInt(89999999) + 10000000);

    private C8652h() {
    }

    /* renamed from: a */
    public static synchronized C8652h m305a() {
        C8652h hVar;
        synchronized (C8652h.class) {
            if (f4089b == null) {
                f4089b = new C8652h();
            }
            hVar = f4089b;
        }
        return hVar;
    }

    /* renamed from: b */
    private String m302b(byte[] bArr) {
        char[] cArr = new char[bArr.length * 2];
        for (int i = 0; i < bArr.length; i++) {
            int i2 = bArr[i] & UByte.MAX_VALUE;
            int i3 = i * 2;
            char[] cArr2 = f4088a;
            cArr[i3] = cArr2[i2 >>> 4];
            cArr[i3 + 1] = cArr2[i2 & 15];
        }
        return new String(cArr);
    }

    /* renamed from: a */
    public byte[] m304a(byte[] bArr) throws Exception {
        return C8596a.m624a(this.f4092e.getBytes(), bArr, 1);
    }

    /* renamed from: b */
    public void m303b() throws Exception {
        Security.addProvider((Provider) Class.forName("com.android.org.bouncycastle.jce.provider.BouncyCastleProvider", true, ClassLoader.getSystemClassLoader()).newInstance());
    }

    /* renamed from: c */
    public String m301c() throws Exception {
        if (this.f4091d == null) {
            byte[] bytes = this.f4090c.getBytes();
            Cipher cipher = null;
            try {
                try {
                    cipher = Cipher.getInstance("RSA/ECB/NoPadding");
                } catch (Exception e) {
                    e.printStackTrace();
                }
            } catch (Exception unused) {
                m303b();
                cipher = Cipher.getInstance("RSA/ECB/NoPadding");
            }
            cipher.init(1, KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(Base64.decode("MCwwDQYJKoZIhvcNAQEBBQADGwAwGAIRAMRB/Q0hTCD+XtnQhpQJefUCAwEAAQ==".getBytes(), 0))));
            this.f4091d = m302b(cipher.doFinal(bytes));
        }
        return this.f4091d;
    }
}
