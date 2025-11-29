package com.tencent.smtt.utils;

import android.util.Base64;
import com.flurry.android.Constants;
import com.tencent.smtt.sdk.stat.a;
import java.security.KeyFactory;
import java.security.Provider;
import java.security.Security;
import java.security.spec.X509EncodedKeySpec;
import java.util.Random;
import javax.crypto.Cipher;

/* loaded from: classes2.dex */
public class h {

    /* renamed from: a  reason: collision with root package name */
    public static final char[] f7353a = "0123456789abcdef".toCharArray();

    /* renamed from: b  reason: collision with root package name */
    public static h f7354b;

    /* renamed from: d  reason: collision with root package name */
    public String f7356d;

    /* renamed from: e  reason: collision with root package name */
    public String f7357e = String.valueOf(new Random().nextInt(89999999) + 10000000);

    /* renamed from: c  reason: collision with root package name */
    public String f7355c = this.f7357e + String.valueOf(new Random().nextInt(89999999) + 10000000);

    public static synchronized h a() {
        h hVar;
        synchronized (h.class) {
            if (f7354b == null) {
                f7354b = new h();
            }
            hVar = f7354b;
        }
        return hVar;
    }

    private String b(byte[] bArr) {
        char[] cArr = new char[bArr.length * 2];
        for (int i2 = 0; i2 < bArr.length; i2++) {
            int i3 = bArr[i2] & Constants.UNKNOWN;
            int i4 = i2 * 2;
            char[] cArr2 = f7353a;
            cArr[i4] = cArr2[i3 >>> 4];
            cArr[i4 + 1] = cArr2[i3 & 15];
        }
        return new String(cArr);
    }

    public byte[] a(byte[] bArr) throws Exception {
        return a.a(this.f7357e.getBytes(), bArr, 1);
    }

    public void b() throws Exception {
        Security.addProvider((Provider) Class.forName("com.android.org.bouncycastle.jce.provider.BouncyCastleProvider", true, ClassLoader.getSystemClassLoader()).newInstance());
    }

    public String c() throws Exception {
        if (this.f7356d == null) {
            byte[] bytes = this.f7355c.getBytes();
            Cipher cipher = null;
            try {
                try {
                    cipher = Cipher.getInstance("RSA/ECB/NoPadding");
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            } catch (Exception unused) {
                b();
                cipher = Cipher.getInstance("RSA/ECB/NoPadding");
            }
            cipher.init(1, KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(Base64.decode("MCwwDQYJKoZIhvcNAQEBBQADGwAwGAIRAMRB/Q0hTCD+XtnQhpQJefUCAwEAAQ==".getBytes(), 0))));
            this.f7356d = b(cipher.doFinal(bytes));
        }
        return this.f7356d;
    }
}
