package com.tencent.smtt.utils;

import android.util.Base64;
import com.flurry.android.Constants;
import com.tencent.smtt.sdk.stat.C3758a;
import java.security.KeyFactory;
import java.security.Provider;
import java.security.Security;
import java.security.spec.X509EncodedKeySpec;
import java.util.Random;
import javax.crypto.Cipher;

/* renamed from: com.tencent.smtt.utils.h */
/* loaded from: classes2.dex */
public class C3814h {

    /* renamed from: a */
    public static final char[] f11493a = "0123456789abcdef".toCharArray();

    /* renamed from: b */
    public static C3814h f11494b;

    /* renamed from: d */
    public String f11496d;

    /* renamed from: e */
    public String f11497e = String.valueOf(new Random().nextInt(89999999) + 10000000);

    /* renamed from: c */
    public String f11495c = this.f11497e + String.valueOf(new Random().nextInt(89999999) + 10000000);

    /* renamed from: a */
    public static synchronized C3814h m11245a() {
        C3814h hVar;
        synchronized (C3814h.class) {
            if (f11494b == null) {
                f11494b = new C3814h();
            }
            hVar = f11494b;
        }
        return hVar;
    }

    /* renamed from: b */
    private String m11242b(byte[] bArr) {
        char[] cArr = new char[bArr.length * 2];
        for (int i = 0; i < bArr.length; i++) {
            int i2 = bArr[i] & Constants.UNKNOWN;
            int i3 = i * 2;
            char[] cArr2 = f11493a;
            cArr[i3] = cArr2[i2 >>> 4];
            cArr[i3 + 1] = cArr2[i2 & 15];
        }
        return new String(cArr);
    }

    /* renamed from: a */
    public byte[] m11244a(byte[] bArr) throws Exception {
        return C3758a.m11564a(this.f11497e.getBytes(), bArr, 1);
    }

    /* renamed from: b */
    public void m11243b() throws Exception {
        Security.addProvider((Provider) Class.forName("com.android.org.bouncycastle.jce.provider.BouncyCastleProvider", true, ClassLoader.getSystemClassLoader()).newInstance());
    }

    /* renamed from: c */
    public String m11241c() throws Exception {
        if (this.f11496d == null) {
            byte[] bytes = this.f11495c.getBytes();
            Cipher cipher = null;
            try {
                try {
                    cipher = Cipher.getInstance("RSA/ECB/NoPadding");
                } catch (Exception e) {
                    e.printStackTrace();
                }
            } catch (Exception unused) {
                m11243b();
                cipher = Cipher.getInstance("RSA/ECB/NoPadding");
            }
            cipher.init(1, KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(Base64.decode("MCwwDQYJKoZIhvcNAQEBBQADGwAwGAIRAMRB/Q0hTCD+XtnQhpQJefUCAwEAAQ==".getBytes(), 0))));
            this.f11496d = m11242b(cipher.doFinal(bytes));
        }
        return this.f11496d;
    }
}
