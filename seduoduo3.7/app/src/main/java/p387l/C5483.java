package p387l;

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
public class C5483 implements Closeable {

    /* renamed from: ۗۘۚ  reason: not valid java name and contains not printable characters */
    private Map<String, C5472> f44820;

    /* renamed from: ۘ۠ۤ  reason: not valid java name and contains not printable characters */
    private final AbstractC5474 f44821;

    /* renamed from: ۙۚ۠  reason: not valid java name and contains not printable characters */
    private boolean f44822;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public C5483(java.io.File r2) {
        /*
            r1 = this;
            r0 = 1
            short[] r0 = p387l.C5465.m42807(r0)
            r0 = {x0016: FILL_ARRAY_DATA  , data: [-20} // fill-array
            java.lang.String r0 = p387l.C5470.m42851(r0)
            l.ۤۨۥ r2 = p387l.C5470.m42853(r2, r0)
            r1.<init>(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p387l.C5483.<init>(java.io.File):void");
    }

    public C5483(AbstractC5474 r2) {
        this.f44820 = new LinkedHashMap();
        this.f44822 = false;
        this.f44821 = r2;
        m42972();
    }

    /* renamed from: ۚۚۙ  reason: not valid java name and contains not printable characters */
    private long m42967() {
        return this.f44821.mo42922();
    }

    /* renamed from: ۜ۫ۖ  reason: not valid java name and contains not printable characters */
    private long m42968() {
        return m42969() & 4294967295L;
    }

    /* renamed from: ۤ۟ۙ  reason: not valid java name and contains not printable characters */
    private int m42969() {
        int i = this.f44821.mo42914();
        int i2 = this.f44821.mo42914();
        int i3 = this.f44821.mo42914();
        int i4 = this.f44821.mo42914();
        if ((i | i2 | i3 | i4) >= 0) {
            return i | (i2 << 8) | (i3 << 16) | (i4 << 24);
        }
        throw new EOFException();
    }

    /* renamed from: ۤۡۤ  reason: not valid java name and contains not printable characters */
    private void m42970(int i) {
        if (i >= 0) {
            long j = this.f44821.mo42919() + i;
            if (j <= this.f44821.mo42922()) {
                this.f44821.mo42923(j);
                return;
            }
            throw new EOFException();
        }
        StringBuilder sb = new StringBuilder();
        short[] sArr = C5465.m42807(5);
        // fill-array-data instruction
        sArr[0] = 18;
        sArr[1] = 42;
        sArr[2] = 40;
        sArr[3] = 49;
        sArr[4] = 97;
        sb.append(C5473.m42905(sArr));
        sb.append(i);
        throw new IOException(sb.toString());
    }

    /* renamed from: ۤۥۘ  reason: not valid java name and contains not printable characters */
    private void m42971() {
        boolean z;
        long j = m42967();
        long j2 = j - 22;
        long max = Math.max(0L, j - 65557);
        while (true) {
            if (j2 < max) {
                z = false;
                break;
            }
            m42974(j2);
            if (m42969() == 101010256) {
                z = true;
                break;
            }
            j2--;
        }
        if (z) {
            m42974(j2 + 16);
            m42974(m42968());
            return;
        }
        short[] sArr = C5465.m42807(28);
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
        throw new IOException(C5465.m42810(sArr));
    }

    /* renamed from: ۥۨۦ  reason: contains not printable characters */
    private void m42972() {
        ArrayList<C5472> arrayList = new ArrayList();
        m42971();
        while (m42969() == 33639248) {
            C5472 r1 = new C5472();
            r1.m42886((m42975() >> 8) & 15);
            m42975();
            r1.m42873(m42975());
            r1.m42870(m42975());
            r1.m42898(C5476.m42951(m42968()));
            r1.m42883(m42969());
            r1.m42896(m42968());
            r1.m42874(m42968());
            int i = m42975();
            int i2 = m42975();
            int i3 = m42975();
            m42975();
            r1.m42871(m42975());
            r1.m42887(m42969());
            r1.m42866(m42968());
            r1.m42878(m42973(i));
            if (i2 > 0) {
                m42970(i2);
            }
            if (i3 > 0) {
                r1.m42888(m42973(i3));
            }
            arrayList.add(r1);
        }
        Charset charset = C5463.f44716;
        Charset charset2 = C5463.f44716;
        this.f44820.clear();
        for (C5472 r4 : arrayList) {
            long j = r4.m42881() + 26;
            m42974(j);
            int i4 = m42975();
            int i5 = m42975();
            m42970(i4);
            r4.m42867(m42973(i5));
            r4.m42892(j + 2 + 2 + i4 + i5);
            int i6 = 0;
            if (r4.m42893()) {
                r4.m42864(charset2, false);
            } else {
                r4.m42864(charset, true);
            }
            if (r4.m42889()) {
                r4.m42873(r4.m42879() & (-2));
                int i7 = r4.m42885();
                if (!(i7 == 8 || i7 == 0)) {
                    if (r4.m42872() != r4.m42895()) {
                        i6 = 8;
                    }
                    r4.m42870(i6);
                }
            }
            this.f44820.put(r4.m42897(), r4);
        }
    }

    /* renamed from: ۦۦ۬  reason: contains not printable characters */
    private byte[] m42973(int i) {
        byte[] bArr = new byte[i];
        this.f44821.mo42915(bArr);
        return bArr;
    }

    /* renamed from: ۧ۠ۥ  reason: not valid java name and contains not printable characters */
    private void m42974(long j) {
        this.f44821.mo42923(j);
    }

    /* renamed from: ۫ۖۢ  reason: not valid java name and contains not printable characters */
    private int m42975() {
        int i = this.f44821.mo42914();
        int i2 = this.f44821.mo42914();
        if ((i | i2) >= 0) {
            return i | (i2 << 8);
        }
        throw new EOFException();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (!this.f44822) {
            this.f44821.close();
            this.f44820.clear();
            this.f44822 = true;
        }
    }

    /* renamed from: ۘۙۗ  reason: not valid java name and contains not printable characters */
    public ArrayList<C5472> m42976() {
        return new ArrayList<>(this.f44820.values());
    }

    /* renamed from: ۨ۠ۥ  reason: not valid java name and contains not printable characters */
    public InputStream m42977(C5472 r9) {
        long j = r9.m42890();
        int i = r9.m42885();
        C5468 r7 = new C5468(this.f44821, j, r9.m42895());
        if (i == 0) {
            return r7;
        }
        if (i == 8) {
            return new C5464(r7);
        }
        StringBuilder sb = new StringBuilder();
        short[] sArr = C5465.m42807(31);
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
        sb.append(Hook.m42798(sArr));
        sb.append(r9.m42885());
        throw new IOException(sb.toString());
    }

    /* renamed from: ۫ۖ۠  reason: not valid java name and contains not printable characters */
    public byte[] m42978(C5472 r5) {
        int read;
        byte[] bArr = new byte[(int) r5.m42872()];
        InputStream inputStream = m42977(r5);
        int i = 0;
        while (i < bArr.length && (read = inputStream.read(bArr, i, bArr.length - i)) != -1) {
            i += read;
        }
        if (i == bArr.length) {
            return bArr;
        }
        short[] sArr = C5465.m42807(46);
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
        throw new IOException(C5476.m42945(sArr));
    }

    /* renamed from: ۫ۨ۠  reason: not valid java name and contains not printable characters */
    public InputStream m42979(C5472 r8) {
        return new C5468(this.f44821, r8.m42890(), r8.m42895());
    }
}
