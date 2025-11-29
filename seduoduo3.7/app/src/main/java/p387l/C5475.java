package p387l;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import java.io.Closeable;
import java.io.File;
import java.nio.charset.Charset;
import java.security.cert.Certificate;

/* renamed from: l.ۥۤۖ  reason: contains not printable characters */
/* loaded from: mthook/hook.dex */
public class C5475 {

    /* renamed from: ۨۘ۟  reason: not valid java name and contains not printable characters */
    public static int f44780;

    /* renamed from: ۖۖۢ  reason: not valid java name and contains not printable characters */
    public int f44781;

    /* renamed from: ۗ۫ۖ  reason: not valid java name and contains not printable characters */
    public byte[] f44782;

    /* renamed from: ۗ۬ۢ  reason: not valid java name and contains not printable characters */
    public int f44783;

    /* renamed from: ۘۖۦ  reason: not valid java name and contains not printable characters */
    public long f44784;

    /* renamed from: ۘۛۖ  reason: not valid java name and contains not printable characters */
    public int f44785;

    /* renamed from: ۛ۟ۚ  reason: not valid java name and contains not printable characters */
    public long f44786;

    /* renamed from: ۜۤۗ  reason: not valid java name and contains not printable characters */
    public int f44787;

    /* renamed from: ۟۫ۢ  reason: not valid java name and contains not printable characters */
    public int f44788;

    /* renamed from: ۠ۙ۟  reason: not valid java name and contains not printable characters */
    public byte[] f44789;

    /* renamed from: ۠ۚۙ  reason: not valid java name and contains not printable characters */
    public int f44790;

    /* renamed from: ۠ۡۜ  reason: not valid java name and contains not printable characters */
    public int f44791;

    /* renamed from: ۡۧۖ  reason: not valid java name and contains not printable characters */
    public byte[] f44792;

    /* renamed from: ۤ۬ۖ  reason: not valid java name and contains not printable characters */
    public boolean f44793;

    /* renamed from: ۥۙۤ  reason: contains not printable characters */
    public int f44794;

    /* renamed from: ۥۤۢ  reason: contains not printable characters */
    public int f44795;

    /* renamed from: ۦۥۦ  reason: contains not printable characters */
    public int f44796;

    /* renamed from: ۨۦۤ  reason: not valid java name and contains not printable characters */
    public boolean f44797;

    /* renamed from: ۨۨ۟  reason: not valid java name and contains not printable characters */
    public int f44798;

    /* JADX WARN: Code restructure failed: missing block: B:5:0x0061, code lost:
        if (r3.endsWith(p387l.C5465.m42810(r0)) != false) goto L6;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public C5475(java.lang.String r3, java.nio.charset.Charset r4) {
        /*
            r2 = this;
            r2.<init>()
            r0 = 10
            r2.f44785 = r0
            r2.f44794 = r0
            byte[] r0 = r3.getBytes(r4)
            r2.f44782 = r0
            java.lang.String r4 = r4.name()
            r0 = 5
            short[] r0 = p387l.C5465.m42807(r0)
            r0 = {x0068: FILL_ARRAY_DATA  , data: [-71, -80, 32, -63, -36} // fill-array
            java.lang.String r0 = p387l.C5476.m42945(r0)
            boolean r4 = r4.equalsIgnoreCase(r0)
            r2.f44793 = r4
            r4 = 0
            byte[] r0 = new byte[r4]
            r2.f44789 = r0
            byte[] r0 = new byte[r4]
            r2.f44792 = r0
            long r0 = java.lang.System.currentTimeMillis()
            long r0 = p387l.C5476.m42947(r0)
            int r1 = (int) r0
            r2.f44788 = r1
            r0 = 1
            short[] r0 = p387l.C5465.m42807(r0)
            r0 = {x0072: FILL_ARRAY_DATA  , data: [-33} // fill-array
            java.lang.String r0 = p387l.C5465.m42810(r0)
            boolean r0 = r3.endsWith(r0)
            if (r0 != 0) goto L63
            r0 = 1
            short[] r0 = p387l.C5465.m42807(r0)
            r0 = {x0078: FILL_ARRAY_DATA  , data: [-84} // fill-array
            java.lang.String r0 = p387l.C5465.m42810(r0)
            boolean r3 = r3.endsWith(r0)
            if (r3 == 0) goto L64
        L63:
            r4 = 1
        L64:
            r2.f44797 = r4
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p387l.C5475.<init>(java.lang.String, java.nio.charset.Charset):void");
    }

    public C5475(C5472 r3, Charset charset) {
        this.f44785 = 10;
        this.f44794 = 10;
        if (r3.m42889()) {
            this.f44785 = 20;
            this.f44794 = 20;
        }
        this.f44782 = r3.m42897().getBytes(charset);
        String name = charset.name();
        short[] sArr = C5465.m42807(5);
        // fill-array-data instruction
        sArr[0] = 20;
        sArr[1] = 21;
        sArr[2] = 7;
        sArr[3] = 108;
        sArr[4] = 121;
        this.f44793 = name.equalsIgnoreCase(C5473.m42905(sArr));
        this.f44788 = (int) C5476.m42947(r3.m42882());
        this.f44789 = r3.m42869() == null ? new byte[0] : r3.m42869();
        this.f44792 = r3.m42891() == null ? new byte[0] : r3.m42891().getBytes(charset);
        this.f44798 = r3.m42865();
        this.f44791 = r3.m42875();
        this.f44797 = r3.m42876();
    }

    /* renamed from: ۖۥۚ  reason: not valid java name and contains not printable characters */
    public static Class m42924(Object obj) {
        return obj.getClass();
    }

    /* renamed from: ۚۦۙ  reason: not valid java name and contains not printable characters */
    public static File m42925(Object obj) {
        return ((File) obj).getParentFile();
    }

    /* renamed from: ۛۚ۠  reason: not valid java name and contains not printable characters */
    public static void m42926(Object obj) {
        ((Closeable) obj).close();
    }

    /* renamed from: ۛ۫ۘ  reason: not valid java name and contains not printable characters */
    public static File m42927(Object obj) {
        return ((Context) obj).getFilesDir();
    }

    /* renamed from: ۜۙۢ  reason: not valid java name and contains not printable characters */
    public static int m42928(Object obj) {
        return ((Number) obj).intValue();
    }

    /* renamed from: ۜ۬ۘ  reason: not valid java name and contains not printable characters */
    public static String m42929(Object obj) {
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
    public static byte[] m42930(Object obj) {
        return ((Certificate) obj).getEncoded();
    }

    /* renamed from: ۥۡۚ  reason: contains not printable characters */
    public static ClassLoader m42931(Object obj) {
        return ((Class) obj).getClassLoader();
    }

    /* renamed from: ۥ۫۟  reason: contains not printable characters */
    public static ApplicationInfo m42932(Object obj) {
        return ((Context) obj).getApplicationInfo();
    }

    /* renamed from: ۨۘ۟  reason: not valid java name and contains not printable characters */
    public static boolean m42933() {
        return true;
    }

    /* renamed from: ۨ۟۬  reason: not valid java name and contains not printable characters */
    public static StringBuilder m42934(Object obj, Object obj2) {
        return ((StringBuilder) obj).append((String) obj2);
    }
}
