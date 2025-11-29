package com.tencent.smtt.utils;

import android.util.Base64;
import com.tencent.smtt.sdk.stat.C4847a;
import java.security.KeyFactory;
import java.security.Provider;
import java.security.Security;
import java.security.spec.X509EncodedKeySpec;
import java.util.Random;
import javax.crypto.Cipher;

/* renamed from: com.tencent.smtt.utils.h */
/* loaded from: classes2.dex */
public class C4901h {

    /* renamed from: a */
    public static final char[] f33855a = "0123456789abcdef".toCharArray();

    /* renamed from: b */
    public static C4901h f33856b;

    /* renamed from: d */
    public String f33858d;

    /* renamed from: e */
    public String f33859e = String.valueOf(new Random().nextInt(89999999) + 10000000);

    /* renamed from: c */
    public String f33857c = this.f33859e + String.valueOf(new Random().nextInt(89999999) + 10000000);

    /* renamed from: a */
    public static synchronized C4901h m7526a() {
        C4901h hVar;
        synchronized (C4901h.class) {
            if (f33856b == null) {
                f33856b = new C4901h();
            }
            hVar = f33856b;
        }
        return hVar;
    }

    /* renamed from: b */
    private String m7523b(byte[] bArr) {
        char[] cArr = new char[bArr.length * 2];
        for (int i = 0; i < bArr.length; i++) {
            int i2 = bArr[i] & 255;
            int i3 = i * 2;
            char[] cArr2 = f33855a;
            cArr[i3] = cArr2[i2 >>> 4];
            cArr[i3 + 1] = cArr2[i2 & 15];
        }
        return new String(cArr);
    }

    /* renamed from: a */
    public byte[] m7525a(byte[] bArr) throws Exception {
        return C4847a.m7826a(this.f33859e.getBytes(), bArr, 1);
    }

    /* renamed from: b */
    public void m7524b() throws Exception {
        Security.addProvider((Provider) Class.forName("com.android.org.bouncycastle.jce.provider.BouncyCastleProvider", true, ClassLoader.getSystemClassLoader()).newInstance());
    }

    /* renamed from: c */
    public String m7522c() throws Exception {
        if (this.f33858d == null) {
            byte[] bytes = this.f33857c.getBytes();
            Cipher cipher = null;
            try {
                try {
                    cipher = Cipher.getInstance("RSA/ECB/NoPadding");
                } catch (Exception e) {
                    e.printStackTrace();
                }
            } catch (Exception unused) {
                m7524b();
                cipher = Cipher.getInstance("RSA/ECB/NoPadding");
            }
            cipher.init(1, KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(Base64.decode("MCwwDQYJKoZIhvcNAQEBBQADGwAwGAIRAMRB/Q0hTCD+XtnQhpQJefUCAwEAAQ==".getBytes(), 0))));
            this.f33858d = m7523b(cipher.doFinal(bytes));
        }
        return this.f33858d;
    }
}
