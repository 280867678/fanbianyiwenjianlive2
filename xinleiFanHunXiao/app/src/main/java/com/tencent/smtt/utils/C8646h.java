package com.tencent.smtt.utils;

import android.util.Base64;
import com.tencent.smtt.sdk.stat.C8590a;
import java.security.KeyFactory;
import java.security.Provider;
import java.security.Security;
import java.security.spec.X509EncodedKeySpec;
import java.util.Random;
import javax.crypto.Cipher;
import kotlin.UByte;

/* renamed from: com.tencent.smtt.utils.h */
/* loaded from: classes12.dex */
public class C8646h {

    /* renamed from: a */
    private static final char[] f4090a = "0123456789abcdef".toCharArray();

    /* renamed from: b */
    private static C8646h f4091b;

    /* renamed from: d */
    private String f4093d;

    /* renamed from: e */
    private String f4094e = String.valueOf(new Random().nextInt(89999999) + 10000000);

    /* renamed from: c */
    private String f4092c = this.f4094e + String.valueOf(new Random().nextInt(89999999) + 10000000);

    private C8646h() {
    }

    /* renamed from: a */
    public static synchronized C8646h m432a() {
        C8646h hVar;
        synchronized (C8646h.class) {
            if (f4091b == null) {
                f4091b = new C8646h();
            }
            hVar = f4091b;
        }
        return hVar;
    }

    /* renamed from: b */
    private String m429b(byte[] bArr) {
        char[] cArr = new char[bArr.length * 2];
        for (int i = 0; i < bArr.length; i++) {
            int i2 = bArr[i] & UByte.MAX_VALUE;
            int i3 = i * 2;
            char[] cArr2 = f4090a;
            cArr[i3] = cArr2[i2 >>> 4];
            cArr[i3 + 1] = cArr2[i2 & 15];
        }
        return new String(cArr);
    }

    /* renamed from: a */
    public byte[] m431a(byte[] bArr) throws Exception {
        return C8590a.m751a(this.f4094e.getBytes(), bArr, 1);
    }

    /* renamed from: b */
    public void m430b() throws Exception {
        Security.addProvider((Provider) Class.forName("com.android.org.bouncycastle.jce.provider.BouncyCastleProvider", true, ClassLoader.getSystemClassLoader()).newInstance());
    }

    /* renamed from: c */
    public String m428c() throws Exception {
        if (this.f4093d == null) {
            byte[] bytes = this.f4092c.getBytes();
            Cipher cipher = null;
            try {
                try {
                    cipher = Cipher.getInstance("RSA/ECB/NoPadding");
                } catch (Exception e) {
                    e.printStackTrace();
                }
            } catch (Exception unused) {
                m430b();
                cipher = Cipher.getInstance("RSA/ECB/NoPadding");
            }
            cipher.init(1, KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(Base64.decode("MCwwDQYJKoZIhvcNAQEBBQADGwAwGAIRAMRB/Q0hTCD+XtnQhpQJefUCAwEAAQ==".getBytes(), 0))));
            this.f4093d = m429b(cipher.doFinal(bytes));
        }
        return this.f4093d;
    }
}
