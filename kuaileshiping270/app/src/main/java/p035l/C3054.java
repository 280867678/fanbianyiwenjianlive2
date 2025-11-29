package p035l;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import java.io.Closeable;
import java.io.File;
import java.nio.charset.Charset;
import java.security.cert.Certificate;

/* JADX WARN: Classes with same name are omitted:
  classes.dex
 */
/* renamed from: l.ۥۤۖ  reason: contains not printable characters */
/* loaded from: mthook/hook.dex */
public class C3054 {

    /* renamed from: ۨۘ۟  reason: not valid java name and contains not printable characters */
    public static int f2258;

    /* renamed from: ۖۖۢ  reason: not valid java name and contains not printable characters */
    public int f2259;

    /* renamed from: ۗ۫ۖ  reason: not valid java name and contains not printable characters */
    public byte[] f2260;

    /* renamed from: ۗ۬ۢ  reason: not valid java name and contains not printable characters */
    public int f2261;

    /* renamed from: ۘۖۦ  reason: not valid java name and contains not printable characters */
    public long f2262;

    /* renamed from: ۘۛۖ  reason: not valid java name and contains not printable characters */
    public int f2263;

    /* renamed from: ۛ۟ۚ  reason: not valid java name and contains not printable characters */
    public long f2264;

    /* renamed from: ۜۤۗ  reason: not valid java name and contains not printable characters */
    public int f2265;

    /* renamed from: ۟۫ۢ  reason: not valid java name and contains not printable characters */
    public int f2266;

    /* renamed from: ۠ۙ۟  reason: not valid java name and contains not printable characters */
    public byte[] f2267;

    /* renamed from: ۠ۚۙ  reason: not valid java name and contains not printable characters */
    public int f2268;

    /* renamed from: ۠ۡۜ  reason: not valid java name and contains not printable characters */
    public int f2269;

    /* renamed from: ۡۧۖ  reason: not valid java name and contains not printable characters */
    public byte[] f2270;

    /* renamed from: ۤ۬ۖ  reason: not valid java name and contains not printable characters */
    public boolean f2271;

    /* renamed from: ۥۙۤ  reason: contains not printable characters */
    public int f2272;

    /* renamed from: ۥۤۢ  reason: contains not printable characters */
    public int f2273;

    /* renamed from: ۦۥۦ  reason: contains not printable characters */
    public int f2274;

    /* renamed from: ۨۦۤ  reason: not valid java name and contains not printable characters */
    public boolean f2275;

    /* renamed from: ۨۨ۟  reason: not valid java name and contains not printable characters */
    public int f2276;

    /* JADX WARN: Code restructure failed: missing block: B:5:0x0061, code lost:
        if (r3.endsWith(p035l.C3044.m1115(r0)) != false) goto L6;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public C3054(java.lang.String r3, java.nio.charset.Charset r4) {
        /*
            r2 = this;
            r2.<init>()
            r0 = 10
            r2.f2263 = r0
            r2.f2272 = r0
            byte[] r0 = r3.getBytes(r4)
            r2.f2260 = r0
            java.lang.String r4 = r4.name()
            r0 = 5
            short[] r0 = p035l.C3044.m1112(r0)
            r0 = {x0068: FILL_ARRAY_DATA  , data: [-71, -80, 32, -63, -36} // fill-array
            java.lang.String r0 = p035l.C3055.m1250(r0)
            boolean r4 = r4.equalsIgnoreCase(r0)
            r2.f2271 = r4
            r4 = 0
            byte[] r0 = new byte[r4]
            r2.f2267 = r0
            byte[] r0 = new byte[r4]
            r2.f2270 = r0
            long r0 = java.lang.System.currentTimeMillis()
            long r0 = p035l.C3055.m1252(r0)
            int r1 = (int) r0
            r2.f2266 = r1
            r0 = 1
            short[] r0 = p035l.C3044.m1112(r0)
            r0 = {x0072: FILL_ARRAY_DATA  , data: [-33} // fill-array
            java.lang.String r0 = p035l.C3044.m1115(r0)
            boolean r0 = r3.endsWith(r0)
            if (r0 != 0) goto L63
            r0 = 1
            short[] r0 = p035l.C3044.m1112(r0)
            r0 = {x0078: FILL_ARRAY_DATA  , data: [-84} // fill-array
            java.lang.String r0 = p035l.C3044.m1115(r0)
            boolean r3 = r3.endsWith(r0)
            if (r3 == 0) goto L64
        L63:
            r4 = 1
        L64:
            r2.f2275 = r4
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p035l.C3054.<init>(java.lang.String, java.nio.charset.Charset):void");
    }

    public C3054(C3051 r3, Charset charset) {
        this.f2263 = 10;
        this.f2272 = 10;
        if (r3.m1194()) {
            this.f2263 = 20;
            this.f2272 = 20;
        }
        this.f2260 = r3.m1202().getBytes(charset);
        String name = charset.name();
        short[] sArr = C3044.m1112(5);
        // fill-array-data instruction
        sArr[0] = 20;
        sArr[1] = 21;
        sArr[2] = 7;
        sArr[3] = 108;
        sArr[4] = 121;
        this.f2271 = name.equalsIgnoreCase(C3052.m1210(sArr));
        this.f2266 = (int) C3055.m1252(r3.m1187());
        this.f2267 = r3.m1174() == null ? new byte[0] : r3.m1174();
        this.f2270 = r3.m1196() == null ? new byte[0] : r3.m1196().getBytes(charset);
        this.f2276 = r3.m1170();
        this.f2269 = r3.m1180();
        this.f2275 = r3.m1181();
    }

    /* renamed from: ۖۥۚ  reason: not valid java name and contains not printable characters */
    public static Class m1229(Object obj) {
        return obj.getClass();
    }

    /* renamed from: ۚۦۙ  reason: not valid java name and contains not printable characters */
    public static File m1230(Object obj) {
        return ((File) obj).getParentFile();
    }

    /* renamed from: ۛۚ۠  reason: not valid java name and contains not printable characters */
    public static void m1231(Object obj) {
        ((Closeable) obj).close();
    }

    /* renamed from: ۛ۫ۘ  reason: not valid java name and contains not printable characters */
    public static File m1232(Object obj) {
        return ((Context) obj).getFilesDir();
    }

    /* renamed from: ۜۙۢ  reason: not valid java name and contains not printable characters */
    public static int m1233(Object obj) {
        return ((Number) obj).intValue();
    }

    /* renamed from: ۜ۬ۘ  reason: not valid java name and contains not printable characters */
    public static String m1234(Object obj) {
        short[] sArr = (short[]) obj;
        int length = sArr.length;
        char[] cArr = new char[length];
        do {
            int i = length - 1;
            cArr[i] = (char) (sArr[i] ^ (-115));
            if (i == 0) {
                break;
            }
            length = i - 1;
            cArr[length] = (char) (sArr[length] ^ (-67));
        } while (length != 0);
        return new String(cArr);
    }

    /* renamed from: ۜ۬۟  reason: not valid java name and contains not printable characters */
    public static byte[] m1235(Object obj) {
        return ((Certificate) obj).getEncoded();
    }

    /* renamed from: ۥۡۚ  reason: contains not printable characters */
    public static ClassLoader m1236(Object obj) {
        return ((Class) obj).getClassLoader();
    }

    /* renamed from: ۥ۫۟  reason: contains not printable characters */
    public static ApplicationInfo m1237(Object obj) {
        return ((Context) obj).getApplicationInfo();
    }

    /* renamed from: ۨۘ۟  reason: not valid java name and contains not printable characters */
    public static boolean m1238() {
        return true;
    }

    /* renamed from: ۨ۟۬  reason: not valid java name and contains not printable characters */
    public static StringBuilder m1239(Object obj, Object obj2) {
        return ((StringBuilder) obj).append((String) obj2);
    }
}
