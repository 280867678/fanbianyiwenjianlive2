package p035l;

import cc.binmt.signature.Hook;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;

/* JADX WARN: Classes with same name are omitted:
  classes.dex
 */
/* renamed from: l.۠ۙ۠  reason: contains not printable characters */
/* loaded from: mthook/hook.dex */
public class C3048 implements Closeable {

    /* renamed from: ۘ۠ۥ  reason: not valid java name and contains not printable characters */
    public static final int f2210 = 0;

    /* renamed from: ۛۖۨ  reason: not valid java name and contains not printable characters */
    public static final int f2211 = 8;

    /* renamed from: ۧۘۧ  reason: not valid java name and contains not printable characters */
    public static final int f2212 = -1;

    /* renamed from: ۙۖۛ  reason: not valid java name and contains not printable characters */
    private boolean f2214;

    /* renamed from: ۥ۫ۢ  reason: contains not printable characters */
    private C3061 f2218;

    /* renamed from: ۦۢۗ  reason: contains not printable characters */
    private final AbstractC3053 f2219;

    /* renamed from: ۧۜۚ  reason: not valid java name and contains not printable characters */
    private C3054 f2220;

    /* renamed from: ۧ۟ۡ  reason: not valid java name and contains not printable characters */
    private String f2222;

    /* renamed from: ۧ۟ۤ  reason: not valid java name and contains not printable characters */
    private C3060 f2223;

    /* renamed from: ۠ۖۚ  reason: not valid java name and contains not printable characters */
    private final ArrayList<C3054> f2215 = new ArrayList<>();

    /* renamed from: ۤۚۥ  reason: not valid java name and contains not printable characters */
    private int f2217 = 8;

    /* renamed from: ۧ۟۠  reason: not valid java name and contains not printable characters */
    private int f2221 = -1;

    /* renamed from: ۗۡۢ  reason: not valid java name and contains not printable characters */
    private Charset f2213 = C3042.f2194;

    /* renamed from: ۢۖ۫  reason: not valid java name and contains not printable characters */
    private final byte[] f2216 = new byte[4096];

    public C3048(File file) {
        if (file.exists()) {
            file.delete();
        }
        short[] sArr = C3044.m1112(2);
        // fill-array-data instruction
        sArr[0] = 76;
        sArr[1] = -121;
        this.f2219 = C3049.m1158(file, C3044.m1115(sArr));
        this.f2214 = true;
    }

    /* renamed from: ۖۡ۫  reason: not valid java name and contains not printable characters */
    private void m1121(long j, long j2) {
        String str = this.f2222;
        byte[] bytes = str == null ? new byte[0] : str.getBytes(this.f2213);
        m1133(101010256);
        m1132(0);
        m1132(0);
        m1132(this.f2215.size());
        m1132(this.f2215.size());
        m1133((int) j);
        m1133((int) j2);
        m1132(bytes.length);
        m1128(bytes);
    }

    /* renamed from: ۗۨۘ  reason: not valid java name and contains not printable characters */
    private static boolean m1122(long j, int i) {
        return j % ((long) i) == 0;
    }

    /* renamed from: ۙ۟ۚ  reason: not valid java name and contains not printable characters */
    private long m1123() {
        return this.f2219.mo1224();
    }

    /* renamed from: ۛ۬ۘ  reason: not valid java name and contains not printable characters */
    private void m1124(C3054 r6) {
        OutputStream outputStream;
        if (this.f2220 != null) {
            m1141();
        }
        r6.f2262 = m1123();
        this.f2215.add(r6);
        int i = 2048;
        if (!r6.f2275) {
            this.f2220 = r6;
            int i2 = this.f2217;
            this.f2218 = new C3061(this.f2219);
            C3061 r3 = this.f2218;
            if (!r6.f2271) {
                i = 0;
            }
            int i3 = this.f2217;
            if (i3 == 0) {
                outputStream = r3;
            } else if (i3 == 8) {
                outputStream = new C3056(r3, this.f2221);
            } else {
                StringBuilder sb = new StringBuilder();
                short[] sArr = C3044.m1112(31);
                // fill-array-data instruction
                sArr[0] = 105;
                sArr[1] = 119;
                sArr[2] = -86;
                sArr[3] = 49;
                sArr[4] = 68;
                sArr[5] = 76;
                sArr[6] = 118;
                sArr[7] = -85;
                sArr[8] = 48;
                sArr[9] = 81;
                sArr[10] = 88;
                sArr[11] = 57;
                sArr[12] = -70;
                sArr[13] = 43;
                sArr[14] = 89;
                sArr[15] = 76;
                sArr[16] = 107;
                sArr[17] = -68;
                sArr[18] = 55;
                sArr[19] = 71;
                sArr[20] = 85;
                sArr[21] = 118;
                sArr[22] = -73;
                sArr[23] = 100;
                sArr[24] = 89;
                sArr[25] = 89;
                sArr[26] = 109;
                sArr[27] = -79;
                sArr[28] = 43;
                sArr[29] = 80;
                sArr[30] = 28;
                sb.append(Hook.m1103(sArr));
                sb.append(i2);
                throw new IOException(sb.toString());
            }
            this.f2223 = new C3060(outputStream);
            r6.f2268 = i;
            r6.f2274 = i2;
        } else {
            r6.f2274 = 0;
            if (r6.f2271) {
                r6.f2268 = 2048;
            }
        }
        m1131(r6);
        r6.f2264 = m1123();
    }

    /* renamed from: ۠۬ۘ  reason: not valid java name and contains not printable characters */
    private static boolean m1125(byte[] bArr) {
        for (byte b : bArr) {
            if (b != 0) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: ۢ۟ۥ  reason: not valid java name and contains not printable characters */
    private void m1126(C3054 r3) {
        m1133(33639248);
        m1132(r3.f2263);
        m1132(r3.f2272);
        m1132(r3.f2268);
        m1132(r3.f2274);
        m1133(r3.f2266);
        m1133(r3.f2259);
        m1133(r3.f2261);
        m1133(r3.f2273);
        m1132(r3.f2260.length);
        m1132(r3.f2267.length);
        m1132(r3.f2270.length);
        m1132(r3.f2265);
        m1132(r3.f2276);
        m1133(r3.f2269);
        m1133((int) r3.f2262);
        m1128(r3.f2260);
        m1128(r3.f2267);
        m1128(r3.f2270);
    }

    /* renamed from: ۤۗ۬  reason: not valid java name and contains not printable characters */
    private static int m1127(long j, int i) {
        long j2 = i;
        return ((int) (j2 - (j % j2))) % i;
    }

    /* renamed from: ۤۨۘ  reason: not valid java name and contains not printable characters */
    private void m1128(byte[] bArr) {
        if (bArr.length > 0) {
            this.f2219.mo1221(bArr);
        }
    }

    /* renamed from: ۥۨۛ  reason: contains not printable characters */
    private void m1129(long j) {
        this.f2219.mo1228(j);
    }

    /* renamed from: ۧۗۜ  reason: not valid java name and contains not printable characters */
    private void m1130(C3054 r4, long j) {
        String str = new String(r4.f2260, C3042.f2194);
        short[] sArr = C3044.m1112(3);
        // fill-array-data instruction
        sArr[0] = 106;
        sArr[1] = 71;
        sArr[2] = 83;
        int i = str.endsWith(Hook.m1103(sArr)) ? 4096 : 4;
        if (!m1122(r4.f2267.length + j, i)) {
            if (m1125(r4.f2267)) {
                r4.f2267 = new byte[m1127(j, i)];
            } else {
                r4.f2267 = Arrays.copyOf(r4.f2267, r4.f2267.length + m1127(j + r4.f2267.length, i));
            }
        }
    }

    /* renamed from: ۨۨۢ  reason: not valid java name and contains not printable characters */
    private void m1131(C3054 r5) {
        m1133(67324752);
        m1132(r5.f2272);
        m1132(r5.f2268);
        m1132(r5.f2274);
        m1133(r5.f2266);
        m1133(r5.f2259);
        m1133(r5.f2261);
        m1133(r5.f2273);
        m1132(r5.f2260.length);
        if (this.f2214 && r5.f2274 == 0) {
            m1130(r5, m1123() + 2 + r5.f2260.length);
        }
        m1132(r5.f2267.length);
        m1128(r5.f2260);
        m1128(r5.f2267);
    }

    /* renamed from: ۬۠۬  reason: not valid java name and contains not printable characters */
    private void m1132(int i) {
        this.f2219.mo1222(i & 255);
        this.f2219.mo1222((i >>> 8) & 255);
    }

    /* renamed from: ۬ۧۘ  reason: not valid java name and contains not printable characters */
    private void m1133(int i) {
        this.f2219.mo1222(i & 255);
        this.f2219.mo1222((i >>> 8) & 255);
        this.f2219.mo1222((i >>> 16) & 255);
        this.f2219.mo1222((i >>> 24) & 255);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (!this.f2219.mo1223()) {
            if (this.f2220 != null) {
                m1141();
            }
            long j = m1123();
            Iterator<C3054> it = this.f2215.iterator();
            while (it.hasNext()) {
                m1126(it.next());
            }
            m1121(m1123() - j, j);
            this.f2219.close();
        }
    }

    /* renamed from: ۖۢۤ  reason: not valid java name and contains not printable characters */
    public void m1134(byte[] bArr) {
        this.f2223.write(bArr);
    }

    /* renamed from: ۗ۬ۡ  reason: not valid java name and contains not printable characters */
    public void m1135(byte[] bArr, int i, int i2) {
        this.f2223.write(bArr, i, i2);
    }

    /* renamed from: ۙۗۥ  reason: not valid java name and contains not printable characters */
    public int m1136() {
        return this.f2217;
    }

    /* renamed from: ۙ۠ۧ  reason: not valid java name and contains not printable characters */
    public String m1137() {
        return this.f2222;
    }

    /* renamed from: ۚۗۢ  reason: not valid java name and contains not printable characters */
    public void m1138(int i) {
        this.f2217 = i;
    }

    /* renamed from: ۜۡۧ  reason: not valid java name and contains not printable characters */
    public int m1139() {
        return this.f2221;
    }

    /* renamed from: ۠ۖۛ  reason: not valid java name and contains not printable characters */
    public void m1140(InputStream inputStream) {
        byte[] bArr = new byte[4096];
        while (true) {
            int read = inputStream.read(bArr);
            if (read > 0) {
                m1135(bArr, 0, read);
            } else {
                return;
            }
        }
    }

    /* renamed from: ۠ۡۘ  reason: not valid java name and contains not printable characters */
    public void m1141() {
        if (this.f2220 != null) {
            this.f2223.close();
            this.f2220.f2259 = this.f2223.m1269();
            this.f2220.f2261 = this.f2218.m1271();
            this.f2220.f2273 = this.f2223.m1270();
            long j = m1123();
            m1129(this.f2220.f2262 + 4 + 2 + 2 + 2 + 4);
            m1133(this.f2220.f2259);
            m1133(this.f2220.f2261);
            m1133(this.f2220.f2273);
            this.f2219.mo1228(j);
            this.f2223 = null;
            this.f2218 = null;
            this.f2220 = null;
        }
    }

    /* renamed from: ۡۘۧ  reason: not valid java name and contains not printable characters */
    public void m1142(C3051 r4) {
        if (this.f2220 != null) {
            m1141();
        }
        C3054 r0 = new C3054(r4, this.f2213);
        if (r4.m1194()) {
            r0.f2268 |= 1;
        }
        if (r0.f2271) {
            r0.f2268 |= 2048;
        }
        r0.f2274 = r4.m1190();
        r0.f2259 = r4.m1199();
        r0.f2261 = (int) r4.m1200();
        r0.f2273 = (int) r4.m1177();
        r0.f2262 = m1123();
        this.f2215.add(r0);
        m1131(r0);
    }

    /* renamed from: ۡۥ۫  reason: not valid java name and contains not printable characters */
    public void m1143(int i) {
        this.f2221 = i;
    }

    /* renamed from: ۤۗ۬  reason: not valid java name and contains not printable characters */
    public void m1144(byte[] bArr, int i, int i2) {
        this.f2219.mo1225(bArr, i, i2);
    }

    /* renamed from: ۤۢۙ  reason: not valid java name and contains not printable characters */
    public void m1145(String str) {
        this.f2222 = str;
    }

    /* renamed from: ۥۗۙ  reason: contains not printable characters */
    public void m1146(Charset charset) {
        this.f2213 = charset;
    }

    /* renamed from: ۦۡ۫  reason: contains not printable characters */
    public void m1147(C3051 r3, C3062 r4) {
        m1142(r3);
        InputStream inputStream = r4.m1284(r3);
        byte[] bArr = this.f2216;
        while (true) {
            int read = inputStream.read(bArr);
            if (read != -1) {
                m1144(bArr, 0, read);
            } else {
                return;
            }
        }
    }

    /* renamed from: ۦۢۗ  reason: contains not printable characters */
    public void m1148(String str) {
        this.f2213 = Charset.forName(str);
    }

    /* renamed from: ۦۥۚ  reason: contains not printable characters */
    public void m1149(String str) {
        m1124(new C3054(str, this.f2213));
    }

    /* renamed from: ۧۜ۫  reason: not valid java name and contains not printable characters */
    public void m1150(int i) {
        this.f2223.write(i);
    }
}
