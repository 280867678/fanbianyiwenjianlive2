package p513l;

import cc.binmt.signature.Hook;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: l.۬ۧۡ  reason: contains not printable characters */
/* loaded from: mthook/hook.dex */
public class C23072 implements Closeable {

    /* renamed from: ۗۘۚ  reason: not valid java name and contains not printable characters */
    private Map<String, C23061> f69920;

    /* renamed from: ۘ۠ۤ  reason: not valid java name and contains not printable characters */
    private final AbstractC23063 f69921;

    /* renamed from: ۙۚ۠  reason: not valid java name and contains not printable characters */
    private boolean f69922;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public C23072(java.io.File r2) {
        /*
            r1 = this;
            r0 = 1
            short[] r0 = p513l.C23054.m73612(r0)
            r0 = {x0016: FILL_ARRAY_DATA  , data: [-20} // fill-array
            java.lang.String r0 = p513l.C23059.m73656(r0)
            l.ۤۨۥ r2 = p513l.C23059.m73658(r2, r0)
            r1.<init>(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p513l.C23072.<init>(java.io.File):void");
    }

    public C23072(AbstractC23063 r2) {
        this.f69920 = new LinkedHashMap();
        this.f69922 = false;
        this.f69921 = r2;
        m73777();
    }

    /* renamed from: ۚۚۙ  reason: not valid java name and contains not printable characters */
    private long m73772() {
        return this.f69921.mo73727();
    }

    /* renamed from: ۜ۫ۖ  reason: not valid java name and contains not printable characters */
    private long m73773() {
        return m73774() & 4294967295L;
    }

    /* renamed from: ۤ۟ۙ  reason: not valid java name and contains not printable characters */
    private int m73774() {
        int i = this.f69921.mo73719();
        int i2 = this.f69921.mo73719();
        int i3 = this.f69921.mo73719();
        int i4 = this.f69921.mo73719();
        if ((i | i2 | i3 | i4) >= 0) {
            return i | (i2 << 8) | (i3 << 16) | (i4 << 24);
        }
        throw new EOFException();
    }

    /* renamed from: ۤۡۤ  reason: not valid java name and contains not printable characters */
    private void m73775(int i) {
        if (i >= 0) {
            long j = this.f69921.mo73724() + i;
            if (j <= this.f69921.mo73727()) {
                this.f69921.mo73728(j);
                return;
            }
            throw new EOFException();
        }
        StringBuilder sb = new StringBuilder();
        short[] sArr = C23054.m73612(5);
        // fill-array-data instruction
        sArr[0] = 18;
        sArr[1] = 42;
        sArr[2] = 40;
        sArr[3] = 49;
        sArr[4] = 97;
        sb.append(C23062.m73710(sArr));
        sb.append(i);
        throw new IOException(sb.toString());
    }

    /* renamed from: ۤۥۘ  reason: not valid java name and contains not printable characters */
    private void m73776() {
        boolean z;
        long j = m73772();
        long j2 = j - 22;
        long max = Math.max(0L, j - 65557);
        while (true) {
            if (j2 < max) {
                z = false;
                break;
            }
            m73779(j2);
            if (m73774() == 101010256) {
                z = true;
                break;
            }
            j2--;
        }
        if (z) {
            m73779(j2 + 16);
            m73779(m73773());
            return;
        }
        short[] sArr = C23054.m73612(28);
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
        throw new IOException(C23054.m73615(sArr));
    }

    /* renamed from: ۥۨۦ  reason: contains not printable characters */
    private void m73777() {
        ArrayList<C23061> arrayList = new ArrayList();
        m73776();
        while (m73774() == 33639248) {
            C23061 r1 = new C23061();
            r1.m73691((m73780() >> 8) & 15);
            m73780();
            r1.m73678(m73780());
            r1.m73675(m73780());
            r1.m73703(C23065.m73756(m73773()));
            r1.m73688(m73774());
            r1.m73701(m73773());
            r1.m73679(m73773());
            int i = m73780();
            int i2 = m73780();
            int i3 = m73780();
            m73780();
            r1.m73676(m73780());
            r1.m73692(m73774());
            r1.m73671(m73773());
            r1.m73683(m73778(i));
            if (i2 > 0) {
                m73775(i2);
            }
            if (i3 > 0) {
                r1.m73693(m73778(i3));
            }
            arrayList.add(r1);
        }
        Charset charset = C23052.f69816;
        Charset charset2 = C23052.f69816;
        this.f69920.clear();
        for (C23061 r4 : arrayList) {
            long j = r4.m73686() + 26;
            m73779(j);
            int i4 = m73780();
            int i5 = m73780();
            m73775(i4);
            r4.m73672(m73778(i5));
            r4.m73697(j + 2 + 2 + i4 + i5);
            int i6 = 0;
            if (r4.m73698()) {
                r4.m73669(charset2, false);
            } else {
                r4.m73669(charset, true);
            }
            if (r4.m73694()) {
                r4.m73678(r4.m73684() & (-2));
                int i7 = r4.m73690();
                if (!(i7 == 8 || i7 == 0)) {
                    if (r4.m73677() != r4.m73700()) {
                        i6 = 8;
                    }
                    r4.m73675(i6);
                }
            }
            this.f69920.put(r4.m73702(), r4);
        }
    }

    /* renamed from: ۦۦ۬  reason: contains not printable characters */
    private byte[] m73778(int i) {
        byte[] bArr = new byte[i];
        this.f69921.mo73720(bArr);
        return bArr;
    }

    /* renamed from: ۧ۠ۥ  reason: not valid java name and contains not printable characters */
    private void m73779(long j) {
        this.f69921.mo73728(j);
    }

    /* renamed from: ۫ۖۢ  reason: not valid java name and contains not printable characters */
    private int m73780() {
        int i = this.f69921.mo73719();
        int i2 = this.f69921.mo73719();
        if ((i | i2) >= 0) {
            return i | (i2 << 8);
        }
        throw new EOFException();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (!this.f69922) {
            this.f69921.close();
            this.f69920.clear();
            this.f69922 = true;
        }
    }

    /* renamed from: ۘۙۗ  reason: not valid java name and contains not printable characters */
    public ArrayList<C23061> m73781() {
        return new ArrayList<>(this.f69920.values());
    }

    /* renamed from: ۨ۠ۥ  reason: not valid java name and contains not printable characters */
    public InputStream m73782(C23061 r9) {
        long j = r9.m73695();
        int i = r9.m73690();
        C23057 r7 = new C23057(this.f69921, j, r9.m73700());
        if (i == 0) {
            return r7;
        }
        if (i == 8) {
            return new C23053(r7);
        }
        StringBuilder sb = new StringBuilder();
        short[] sArr = C23054.m73612(31);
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
        sb.append(Hook.m72595(sArr));
        sb.append(r9.m73690());
        throw new IOException(sb.toString());
    }

    /* renamed from: ۫ۖ۠  reason: not valid java name and contains not printable characters */
    public byte[] m73783(C23061 r5) {
        int read;
        byte[] bArr = new byte[(int) r5.m73677()];
        InputStream inputStream = m73782(r5);
        int i = 0;
        while (i < bArr.length && (read = inputStream.read(bArr, i, bArr.length - i)) != -1) {
            i += read;
        }
        if (i == bArr.length) {
            return bArr;
        }
        short[] sArr = C23054.m73612(46);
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
        throw new IOException(C23065.m73750(sArr));
    }

    /* renamed from: ۫ۨ۠  reason: not valid java name and contains not printable characters */
    public InputStream m73784(C23061 r8) {
        return new C23057(this.f69921, r8.m73695(), r8.m73700());
    }
}
