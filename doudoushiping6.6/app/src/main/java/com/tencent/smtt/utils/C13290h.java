package com.tencent.smtt.utils;

import android.util.Base64;
import com.tencent.smtt.sdk.stat.C13234a;
import java.security.KeyFactory;
import java.security.Provider;
import java.security.Security;
import java.security.spec.X509EncodedKeySpec;
import java.util.Random;
import javax.crypto.Cipher;

/* renamed from: com.tencent.smtt.utils.h */
/* loaded from: classes3.dex */
public class C13290h {

    /* renamed from: a */
    private static final char[] f46545a = "0123456789abcdef".toCharArray();

    /* renamed from: b */
    private static C13290h f46546b;

    /* renamed from: d */
    private String f46548d;

    /* renamed from: e */
    private String f46549e = String.valueOf(new Random().nextInt(89999999) + 10000000);

    /* renamed from: c */
    private String f46547c = this.f46549e + String.valueOf(new Random().nextInt(89999999) + 10000000);

    private C13290h() {
    }

    /* renamed from: a */
    public static synchronized C13290h m26506a() {
        C13290h hVar;
        synchronized (C13290h.class) {
            if (f46546b == null) {
                f46546b = new C13290h();
            }
            hVar = f46546b;
        }
        return hVar;
    }

    /* renamed from: b */
    private String m26503b(byte[] bArr) {
        char[] cArr = new char[bArr.length * 2];
        for (int i = 0; i < bArr.length; i++) {
            int i2 = bArr[i] & 255;
            int i3 = i * 2;
            char[] cArr2 = f46545a;
            cArr[i3] = cArr2[i2 >>> 4];
            cArr[i3 + 1] = cArr2[i2 & 15];
        }
        return new String(cArr);
    }

    /* renamed from: a */
    public byte[] m26505a(byte[] bArr) throws Exception {
        return C13234a.m26825a(this.f46549e.getBytes(), bArr, 1);
    }

    /* renamed from: b */
    public void m26504b() throws Exception {
        Security.addProvider((Provider) Class.forName("com.android.org.bouncycastle.jce.provider.BouncyCastleProvider", true, ClassLoader.getSystemClassLoader()).newInstance());
    }

    /* renamed from: c */
    public String m26502c() throws Exception {
        if (this.f46548d == null) {
            byte[] bytes = this.f46547c.getBytes();
            Cipher cipher = null;
            try {
                try {
                    cipher = Cipher.getInstance("RSA/ECB/NoPadding");
                } catch (Exception e) {
                    e.printStackTrace();
                }
            } catch (Exception unused) {
                m26504b();
                cipher = Cipher.getInstance("RSA/ECB/NoPadding");
            }
            cipher.init(1, KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(Base64.decode("MCwwDQYJKoZIhvcNAQEBBQADGwAwGAIRAMRB/Q0hTCD+XtnQhpQJefUCAwEAAQ==".getBytes(), 0))));
            this.f46548d = m26503b(cipher.doFinal(bytes));
        }
        return this.f46548d;
    }
}
