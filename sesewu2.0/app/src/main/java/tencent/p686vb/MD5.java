package tencent.p686vb;

import com.umeng.commonsdk.proguard.TType;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* renamed from: tencent.vb.c */
/* loaded from: classes.dex */
public class MD5 {

    /* renamed from: a */
    public static final char[] f22561a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    /* renamed from: b */
    public static final char[] f22562b = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    /* renamed from: a */
    public static String m2228a(String str) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            messageDigest.update(str.getBytes(Charset.defaultCharset()));
            return new String(m2226c(messageDigest.digest(), false));
        } catch (NoSuchAlgorithmException unused) {
            return "";
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0041 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String m2227b(java.io.File r5) {
        /*
            r0 = 0
            java.io.FileInputStream r1 = new java.io.FileInputStream     // Catch: java.lang.Throwable -> L30 java.lang.Exception -> L32
            r1.<init>(r5)     // Catch: java.lang.Throwable -> L30 java.lang.Exception -> L32
            r5 = 1024(0x400, float:1.435E-42)
            byte[] r5 = new byte[r5]     // Catch: java.lang.Exception -> L2e java.lang.Throwable -> L3d
            java.lang.String r2 = "MD5"
            java.security.MessageDigest r2 = java.security.MessageDigest.getInstance(r2)     // Catch: java.lang.Exception -> L2e java.lang.Throwable -> L3d
        L10:
            int r3 = r1.read(r5)     // Catch: java.lang.Exception -> L2e java.lang.Throwable -> L3d
            if (r3 <= 0) goto L1b
            r4 = 0
            r2.update(r5, r4, r3)     // Catch: java.lang.Exception -> L2e java.lang.Throwable -> L3d
            goto L10
        L1b:
            java.lang.String r5 = new java.lang.String     // Catch: java.lang.Exception -> L2e java.lang.Throwable -> L3d
            byte[] r2 = r2.digest()     // Catch: java.lang.Exception -> L2e java.lang.Throwable -> L3d
            r3 = 1
            char[] r2 = m2226c(r2, r3)     // Catch: java.lang.Exception -> L2e java.lang.Throwable -> L3d
            r5.<init>(r2)     // Catch: java.lang.Exception -> L2e java.lang.Throwable -> L3d
            r1.close()     // Catch: java.lang.Exception -> L2c
        L2c:
            r0 = r5
            goto L3c
        L2e:
            r5 = move-exception
            goto L34
        L30:
            r5 = move-exception
            goto L3f
        L32:
            r5 = move-exception
            r1 = r0
        L34:
            r5.printStackTrace()     // Catch: java.lang.Throwable -> L3d
            if (r1 == 0) goto L3c
            r1.close()     // Catch: java.lang.Exception -> L3c
        L3c:
            return r0
        L3d:
            r5 = move-exception
            r0 = r1
        L3f:
            if (r0 == 0) goto L44
            r0.close()     // Catch: java.lang.Exception -> L44
        L44:
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p686vb.MD5.m2227b(java.io.File):java.lang.String");
    }

    /* renamed from: c */
    public static char[] m2226c(byte[] bArr, boolean z) {
        char[] cArr = z ? f22561a : f22562b;
        int length = bArr.length;
        char[] cArr2 = new char[length << 1];
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            int i3 = i + 1;
            cArr2[i] = cArr[(bArr[i2] & 240) >>> 4];
            i = i3 + 1;
            cArr2[i3] = cArr[bArr[i2] & TType.f4285m];
        }
        return cArr2;
    }
}
