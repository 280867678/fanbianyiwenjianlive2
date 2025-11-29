package p513l;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import java.io.Closeable;
import java.io.File;
import java.nio.charset.Charset;
import java.security.cert.Certificate;

/* renamed from: l.ۥۤۖ  reason: contains not printable characters */
/* loaded from: mthook/hook.dex */
public class C23064 {

    /* renamed from: ۨۘ۟  reason: not valid java name and contains not printable characters */
    public static int f69880;

    /* renamed from: ۖۖۢ  reason: not valid java name and contains not printable characters */
    public int f69881;

    /* renamed from: ۗ۫ۖ  reason: not valid java name and contains not printable characters */
    public byte[] f69882;

    /* renamed from: ۗ۬ۢ  reason: not valid java name and contains not printable characters */
    public int f69883;

    /* renamed from: ۘۖۦ  reason: not valid java name and contains not printable characters */
    public long f69884;

    /* renamed from: ۘۛۖ  reason: not valid java name and contains not printable characters */
    public int f69885;

    /* renamed from: ۛ۟ۚ  reason: not valid java name and contains not printable characters */
    public long f69886;

    /* renamed from: ۜۤۗ  reason: not valid java name and contains not printable characters */
    public int f69887;

    /* renamed from: ۟۫ۢ  reason: not valid java name and contains not printable characters */
    public int f69888;

    /* renamed from: ۠ۙ۟  reason: not valid java name and contains not printable characters */
    public byte[] f69889;

    /* renamed from: ۠ۚۙ  reason: not valid java name and contains not printable characters */
    public int f69890;

    /* renamed from: ۠ۡۜ  reason: not valid java name and contains not printable characters */
    public int f69891;

    /* renamed from: ۡۧۖ  reason: not valid java name and contains not printable characters */
    public byte[] f69892;

    /* renamed from: ۤ۬ۖ  reason: not valid java name and contains not printable characters */
    public boolean f69893;

    /* renamed from: ۥۙۤ  reason: contains not printable characters */
    public int f69894;

    /* renamed from: ۥۤۢ  reason: contains not printable characters */
    public int f69895;

    /* renamed from: ۦۥۦ  reason: contains not printable characters */
    public int f69896;

    /* renamed from: ۨۦۤ  reason: not valid java name and contains not printable characters */
    public boolean f69897;

    /* renamed from: ۨۨ۟  reason: not valid java name and contains not printable characters */
    public int f69898;

    /* JADX WARN: Code restructure failed: missing block: B:5:0x0061, code lost:
        if (r3.endsWith(p513l.C23054.m73615(r0)) != false) goto L6;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public C23064(java.lang.String r3, java.nio.charset.Charset r4) {
        /*
            r2 = this;
            r2.<init>()
            r0 = 10
            r2.f69885 = r0
            r2.f69894 = r0
            byte[] r0 = r3.getBytes(r4)
            r2.f69882 = r0
            java.lang.String r4 = r4.name()
            r0 = 5
            short[] r0 = p513l.C23054.m73612(r0)
            r0 = {x0068: FILL_ARRAY_DATA  , data: [-71, -80, 32, -63, -36} // fill-array
            java.lang.String r0 = p513l.C23065.m73750(r0)
            boolean r4 = r4.equalsIgnoreCase(r0)
            r2.f69893 = r4
            r4 = 0
            byte[] r0 = new byte[r4]
            r2.f69889 = r0
            byte[] r0 = new byte[r4]
            r2.f69892 = r0
            long r0 = java.lang.System.currentTimeMillis()
            long r0 = p513l.C23065.m73752(r0)
            int r1 = (int) r0
            r2.f69888 = r1
            r0 = 1
            short[] r0 = p513l.C23054.m73612(r0)
            r0 = {x0072: FILL_ARRAY_DATA  , data: [-33} // fill-array
            java.lang.String r0 = p513l.C23054.m73615(r0)
            boolean r0 = r3.endsWith(r0)
            if (r0 != 0) goto L63
            r0 = 1
            short[] r0 = p513l.C23054.m73612(r0)
            r0 = {x0078: FILL_ARRAY_DATA  , data: [-84} // fill-array
            java.lang.String r0 = p513l.C23054.m73615(r0)
            boolean r3 = r3.endsWith(r0)
            if (r3 == 0) goto L64
        L63:
            r4 = 1
        L64:
            r2.f69897 = r4
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p513l.C23064.<init>(java.lang.String, java.nio.charset.Charset):void");
    }

    public C23064(C23061 r3, Charset charset) {
        this.f69885 = 10;
        this.f69894 = 10;
        if (r3.m73694()) {
            this.f69885 = 20;
            this.f69894 = 20;
        }
        this.f69882 = r3.m73702().getBytes(charset);
        String name = charset.name();
        short[] sArr = C23054.m73612(5);
        // fill-array-data instruction
        sArr[0] = 20;
        sArr[1] = 21;
        sArr[2] = 7;
        sArr[3] = 108;
        sArr[4] = 121;
        this.f69893 = name.equalsIgnoreCase(C23062.m73710(sArr));
        this.f69888 = (int) C23065.m73752(r3.m73687());
        this.f69889 = r3.m73674() == null ? new byte[0] : r3.m73674();
        this.f69892 = r3.m73696() == null ? new byte[0] : r3.m73696().getBytes(charset);
        this.f69898 = r3.m73670();
        this.f69891 = r3.m73680();
        this.f69897 = r3.m73681();
    }

    /* renamed from: ۖۥۚ  reason: not valid java name and contains not printable characters */
    public static Class m73729(Object obj) {
        return obj.getClass();
    }

    /* renamed from: ۚۦۙ  reason: not valid java name and contains not printable characters */
    public static File m73730(Object obj) {
        return ((File) obj).getParentFile();
    }

    /* renamed from: ۛۚ۠  reason: not valid java name and contains not printable characters */
    public static void m73731(Object obj) {
        ((Closeable) obj).close();
    }

    /* renamed from: ۛ۫ۘ  reason: not valid java name and contains not printable characters */
    public static File m73732(Object obj) {
        return ((Context) obj).getFilesDir();
    }

    /* renamed from: ۜۙۢ  reason: not valid java name and contains not printable characters */
    public static int m73733(Object obj) {
        return ((Number) obj).intValue();
    }

    /* renamed from: ۜ۬ۘ  reason: not valid java name and contains not printable characters */
    public static String m73734(Object obj) {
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
    public static byte[] m73735(Object obj) {
        return ((Certificate) obj).getEncoded();
    }

    /* renamed from: ۥۡۚ  reason: contains not printable characters */
    public static ClassLoader m73736(Object obj) {
        return ((Class) obj).getClassLoader();
    }

    /* renamed from: ۥ۫۟  reason: contains not printable characters */
    public static ApplicationInfo m73737(Object obj) {
        return ((Context) obj).getApplicationInfo();
    }

    /* renamed from: ۨۘ۟  reason: not valid java name and contains not printable characters */
    public static boolean m73738() {
        return true;
    }

    /* renamed from: ۨ۟۬  reason: not valid java name and contains not printable characters */
    public static StringBuilder m73739(Object obj, Object obj2) {
        return ((StringBuilder) obj).append((String) obj2);
    }
}
