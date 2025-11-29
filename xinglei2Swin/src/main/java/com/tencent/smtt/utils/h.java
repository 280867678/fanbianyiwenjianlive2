package com.tencent.smtt.utils;

import com.tencent.smtt.sdk.stat.a;
import java.security.Provider;
import java.security.Security;
import java.util.Random;

public class h {
    private static final char[] a = "0123456789abcdef".toCharArray();
    private static h b;
    private String c;
    private String d;
    private String e = String.valueOf(new Random().nextInt(89999999) + 10000000);

    private h() {
        int nextInt = new Random().nextInt(89999999) + 10000000;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.e);
        stringBuilder.append(String.valueOf(nextInt));
        this.c = stringBuilder.toString();
    }

    public static synchronized h a() {
        h hVar;
        synchronized (h.class) {
            if (b == null) {
                b = new h();
            }
            hVar = b;
        }
        return hVar;
    }

    private String b(byte[] bArr) {
        char[] cArr = new char[(bArr.length * 2)];
        for (int i = 0; i < bArr.length; i++) {
            int i2 = bArr[i] & 255;
            int i3 = i * 2;
            char[] cArr2 = a;
            cArr[i3] = cArr2[i2 >>> 4];
            cArr[i3 + 1] = cArr2[i2 & 15];
        }
        return new String(cArr);
    }

    public byte[] a(byte[] bArr) throws Exception {
        return a.a(this.e.getBytes(), bArr, 1);
    }

    public void b() throws Exception {
        Security.addProvider((Provider) Class.forName("com.android.org.bouncycastle.jce.provider.BouncyCastleProvider", true, ClassLoader.getSystemClassLoader()).newInstance());
    }

    public java.lang.String c() throws java.lang.Exception {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r5 = this;
        r0 = "RSA/ECB/NoPadding";
        r1 = r5.d;
        if (r1 != 0) goto L_0x0046;
    L_0x0006:
        r1 = r5.c;
        r1 = r1.getBytes();
        r2 = 0;
        r2 = javax.crypto.Cipher.getInstance(r0);	 Catch:{ Exception -> 0x0012 }
        goto L_0x001e;
    L_0x0012:
        r5.b();	 Catch:{ Exception -> 0x001a }
        r2 = javax.crypto.Cipher.getInstance(r0);	 Catch:{ Exception -> 0x001a }
        goto L_0x001e;
    L_0x001a:
        r0 = move-exception;
        r0.printStackTrace();
    L_0x001e:
        r0 = "MCwwDQYJKoZIhvcNAQEBBQADGwAwGAIRAMRB/Q0hTCD+XtnQhpQJefUCAwEAAQ==";
        r0 = r0.getBytes();
        r3 = new java.security.spec.X509EncodedKeySpec;
        r4 = 0;
        r0 = android.util.Base64.decode(r0, r4);
        r3.<init>(r0);
        r0 = "RSA";
        r0 = java.security.KeyFactory.getInstance(r0);
        r0 = r0.generatePublic(r3);
        r3 = 1;
        r2.init(r3, r0);
        r0 = r2.doFinal(r1);
        r0 = r5.b(r0);
        r5.d = r0;
    L_0x0046:
        r0 = r5.d;
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.utils.h.c():java.lang.String");
    }
}
