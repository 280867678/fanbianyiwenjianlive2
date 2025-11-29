package p035l;

import cc.binmt.signature.Hook;
import com.google.android.flexbox.FlexboxHelper;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX WARN: Classes with same name are omitted:
  classes.dex
 */
/* renamed from: l.۬ۧۡ  reason: contains not printable characters */
/* loaded from: mthook/hook.dex */
public class C3062 implements Closeable {

    /* renamed from: ۗۘۚ  reason: not valid java name and contains not printable characters */
    private Map<String, C3051> f2298;

    /* renamed from: ۘ۠ۤ  reason: not valid java name and contains not printable characters */
    private final AbstractC3053 f2299;

    /* renamed from: ۙۚ۠  reason: not valid java name and contains not printable characters */
    private boolean f2300;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public C3062(java.io.File r2) {
        /*
            r1 = this;
            r0 = 1
            short[] r0 = p035l.C3044.m1112(r0)
            r0 = {x0016: FILL_ARRAY_DATA  , data: [-20} // fill-array
            java.lang.String r0 = p035l.C3049.m1156(r0)
            l.ۤۨۥ r2 = p035l.C3049.m1158(r2, r0)
            r1.<init>(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p035l.C3062.<init>(java.io.File):void");
    }

    public C3062(AbstractC3053 r2) {
        this.f2298 = new LinkedHashMap();
        this.f2300 = false;
        this.f2299 = r2;
        m1277();
    }

    /* renamed from: ۚۚۙ  reason: not valid java name and contains not printable characters */
    private long m1272() {
        return this.f2299.mo1227();
    }

    /* renamed from: ۜ۫ۖ  reason: not valid java name and contains not printable characters */
    private long m1273() {
        return m1274() & FlexboxHelper.MEASURE_SPEC_WIDTH_MASK;
    }

    /* renamed from: ۤ۟ۙ  reason: not valid java name and contains not printable characters */
    private int m1274() {
        int i = this.f2299.mo1219();
        int i2 = this.f2299.mo1219();
        int i3 = this.f2299.mo1219();
        int i4 = this.f2299.mo1219();
        if ((i | i2 | i3 | i4) >= 0) {
            return i | (i2 << 8) | (i3 << 16) | (i4 << 24);
        }
        throw new EOFException();
    }

    /* renamed from: ۤۡۤ  reason: not valid java name and contains not printable characters */
    private void m1275(int i) {
        if (i >= 0) {
            long j = this.f2299.mo1224() + i;
            if (j <= this.f2299.mo1227()) {
                this.f2299.mo1228(j);
                return;
            }
            throw new EOFException();
        }
        StringBuilder sb = new StringBuilder();
        short[] sArr = C3044.m1112(5);
        // fill-array-data instruction
        sArr[0] = 18;
        sArr[1] = 42;
        sArr[2] = 40;
        sArr[3] = 49;
        sArr[4] = 97;
        sb.append(C3052.m1210(sArr));
        sb.append(i);
        throw new IOException(sb.toString());
    }

    /* renamed from: ۤۥۘ  reason: not valid java name and contains not printable characters */
    private void m1276() {
        boolean z;
        long j = m1272();
        long j2 = j - 22;
        long max = Math.max(0L, j - 65557);
        while (true) {
            if (j2 < max) {
                z = false;
                break;
            }
            m1279(j2);
            if (m1274() == 101010256) {
                z = true;
                break;
            }
            j2--;
        }
        if (z) {
            m1279(j2 + 16);
            m1279(m1273());
            return;
        }
        short[] sArr = C3044.m1112(28);
        // fill-array-data instruction
        sArr[0] = -41;
        sArr[1] = -101;
        sArr[2] = 93;
        sArr[3] = -104;
        sArr[4] = -1;
        sArr[5] = -97;
        sArr[6] = 91;
        sArr[7] = -48;
        sArr[8] = -1;
        sArr[9] = -102;
        sArr[10] = 30;
        sArr[11] = -98;
        sArr[12] = -7;
        sArr[13] = -99;
        sArr[14] = 30;
        sArr[15] = -111;
        sArr[16] = -74;
        sArr[17] = -77;
        sArr[18] = 119;
        sArr[19] = -96;
        sArr[20] = -74;
        sArr[21] = -120;
        sArr[22] = 76;
        sArr[23] = -109;
        sArr[24] = -2;
        sArr[25] = -128;
        sArr[26] = 72;
        sArr[27] = -107;
        throw new IOException(C3044.m1115(sArr));
    }

    /* renamed from: ۥۨۦ  reason: contains not printable characters */
    private void m1277() {
        ArrayList<C3051> arrayList = new ArrayList();
        m1276();
        while (m1274() == 33639248) {
            C3051 r1 = new C3051();
            r1.m1191((m1280() >> 8) & 15);
            m1280();
            r1.m1178(m1280());
            r1.m1175(m1280());
            r1.m1203(C3055.m1256(m1273()));
            r1.m1188(m1274());
            r1.m1201(m1273());
            r1.m1179(m1273());
            int i = m1280();
            int i2 = m1280();
            int i3 = m1280();
            m1280();
            r1.m1176(m1280());
            r1.m1192(m1274());
            r1.m1171(m1273());
            r1.m1183(m1278(i));
            if (i2 > 0) {
                m1275(i2);
            }
            if (i3 > 0) {
                r1.m1193(m1278(i3));
            }
            arrayList.add(r1);
        }
        Charset charset = C3042.f2194;
        Charset charset2 = C3042.f2194;
        this.f2298.clear();
        for (C3051 r4 : arrayList) {
            long j = r4.m1186() + 26;
            m1279(j);
            int i4 = m1280();
            int i5 = m1280();
            m1275(i4);
            r4.m1172(m1278(i5));
            r4.m1197(j + 2 + 2 + i4 + i5);
            int i6 = 0;
            if (r4.m1198()) {
                r4.m1169(charset2, false);
            } else {
                r4.m1169(charset, true);
            }
            if (r4.m1194()) {
                r4.m1178(r4.m1184() & (-2));
                int i7 = r4.m1190();
                if (!(i7 == 8 || i7 == 0)) {
                    if (r4.m1177() != r4.m1200()) {
                        i6 = 8;
                    }
                    r4.m1175(i6);
                }
            }
            this.f2298.put(r4.m1202(), r4);
        }
    }

    /* renamed from: ۦۦ۬  reason: contains not printable characters */
    private byte[] m1278(int i) {
        byte[] bArr = new byte[i];
        this.f2299.mo1220(bArr);
        return bArr;
    }

    /* renamed from: ۧ۠ۥ  reason: not valid java name and contains not printable characters */
    private void m1279(long j) {
        this.f2299.mo1228(j);
    }

    /* renamed from: ۫ۖۢ  reason: not valid java name and contains not printable characters */
    private int m1280() {
        int i = this.f2299.mo1219();
        int i2 = this.f2299.mo1219();
        if ((i | i2) >= 0) {
            return i | (i2 << 8);
        }
        throw new EOFException();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (!this.f2300) {
            this.f2299.close();
            this.f2298.clear();
            this.f2300 = true;
        }
    }

    /* renamed from: ۘۙۗ  reason: not valid java name and contains not printable characters */
    public ArrayList<C3051> m1281() {
        return new ArrayList<>(this.f2298.values());
    }

    /* renamed from: ۨ۠ۥ  reason: not valid java name and contains not printable characters */
    public InputStream m1282(C3051 r9) {
        long j = r9.m1195();
        int i = r9.m1190();
        C3047 r7 = new C3047(this.f2299, j, r9.m1200());
        if (i == 0) {
            return r7;
        }
        if (i == 8) {
            return new C3043(r7);
        }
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
        sb.append(r9.m1190());
        throw new IOException(sb.toString());
    }

    /* renamed from: ۫ۖ۠  reason: not valid java name and contains not printable characters */
    public byte[] m1283(C3051 r5) {
        int read;
        byte[] bArr = new byte[(int) r5.m1177()];
        InputStream inputStream = m1282(r5);
        int i = 0;
        while (i < bArr.length && (read = inputStream.read(bArr, i, bArr.length - i)) != -1) {
            i += read;
        }
        if (i == bArr.length) {
            return bArr;
        }
        short[] sArr = C3044.m1112(46);
        // fill-array-data instruction
        sArr[0] = -80;
        sArr[1] = 14;
        sArr[2] = -119;
        sArr[3] = -60;
        sArr[4] = 10;
        sArr[5] = -119;
        sArr[6] = -118;
        sArr[7] = 1;
        sArr[8] = -104;
        sArr[9] = -116;
        sArr[10] = 70;
        sArr[11] = -125;
        sArr[12] = -126;
        sArr[13] = 70;
        sArr[14] = -120;
        sArr[15] = -123;
        sArr[16] = 18;
        sArr[17] = -115;
        sArr[18] = -60;
        sArr[19] = 14;
        sArr[20] = -115;
        sArr[21] = -105;
        sArr[22] = 70;
        sArr[23] = -114;
        sArr[24] = -127;
        sArr[25] = 3;
        sArr[26] = -126;
        sArr[27] = -60;
        sArr[28] = 20;
        sArr[29] = -119;
        sArr[30] = -123;
        sArr[31] = 2;
        sArr[32] = -52;
        sArr[33] = -115;
        sArr[34] = 21;
        sArr[35] = -52;
        sArr[36] = -115;
        sArr[37] = 8;
        sArr[38] = -113;
        sArr[39] = -117;
        sArr[40] = 20;
        sArr[41] = -98;
        sArr[42] = -127;
        sArr[43] = 5;
        sArr[44] = -104;
        sArr[45] = -54;
        throw new IOException(C3055.m1250(sArr));
    }

    /* renamed from: ۫ۨ۠  reason: not valid java name and contains not printable characters */
    public InputStream m1284(C3051 r8) {
        return new C3047(this.f2299, r8.m1195(), r8.m1200());
    }
}
