package p387l;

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

/* renamed from: l.۠ۙ۠  reason: contains not printable characters */
/* loaded from: mthook/hook.dex */
public class C5469 implements Closeable {

    /* renamed from: ۘ۠ۥ  reason: not valid java name and contains not printable characters */
    public static final int f44732 = 0;

    /* renamed from: ۛۖۨ  reason: not valid java name and contains not printable characters */
    public static final int f44733 = 8;

    /* renamed from: ۧۘۧ  reason: not valid java name and contains not printable characters */
    public static final int f44734 = -1;

    /* renamed from: ۙۖۛ  reason: not valid java name and contains not printable characters */
    private boolean f44736;

    /* renamed from: ۥ۫ۢ  reason: contains not printable characters */
    private C5482 f44740;

    /* renamed from: ۦۢۗ  reason: contains not printable characters */
    private final AbstractC5474 f44741;

    /* renamed from: ۧۜۚ  reason: not valid java name and contains not printable characters */
    private C5475 f44742;

    /* renamed from: ۧ۟ۡ  reason: not valid java name and contains not printable characters */
    private String f44744;

    /* renamed from: ۧ۟ۤ  reason: not valid java name and contains not printable characters */
    private C5481 f44745;

    /* renamed from: ۠ۖۚ  reason: not valid java name and contains not printable characters */
    private final ArrayList<C5475> f44737 = new ArrayList<>();

    /* renamed from: ۤۚۥ  reason: not valid java name and contains not printable characters */
    private int f44739 = 8;

    /* renamed from: ۧ۟۠  reason: not valid java name and contains not printable characters */
    private int f44743 = -1;

    /* renamed from: ۗۡۢ  reason: not valid java name and contains not printable characters */
    private Charset f44735 = C5463.f44716;

    /* renamed from: ۢۖ۫  reason: not valid java name and contains not printable characters */
    private final byte[] f44738 = new byte[4096];

    public C5469(File file) {
        if (file.exists()) {
            file.delete();
        }
        short[] sArr = C5465.m42807(2);
        // fill-array-data instruction
        sArr[0] = 76;
        sArr[1] = -121;
        this.f44741 = C5470.m42853(file, C5465.m42810(sArr));
        this.f44736 = true;
    }

    /* renamed from: ۖۡ۫  reason: not valid java name and contains not printable characters */
    private void m42816(long j, long j2) {
        String str = this.f44744;
        byte[] bytes = str == null ? new byte[0] : str.getBytes(this.f44735);
        m42828(AbstractC5471.f44751);
        m42827(0);
        m42827(0);
        m42827(this.f44737.size());
        m42827(this.f44737.size());
        m42828((int) j);
        m42828((int) j2);
        m42827(bytes.length);
        m42823(bytes);
    }

    /* renamed from: ۗۨۘ  reason: not valid java name and contains not printable characters */
    private static boolean m42817(long j, int i) {
        return j % ((long) i) == 0;
    }

    /* renamed from: ۙ۟ۚ  reason: not valid java name and contains not printable characters */
    private long m42818() {
        return this.f44741.mo42919();
    }

    /* renamed from: ۛ۬ۘ  reason: not valid java name and contains not printable characters */
    private void m42819(C5475 r6) {
        OutputStream outputStream;
        if (this.f44742 != null) {
            m42836();
        }
        r6.f44784 = m42818();
        this.f44737.add(r6);
        int i = 2048;
        if (!r6.f44797) {
            this.f44742 = r6;
            int i2 = this.f44739;
            this.f44740 = new C5482(this.f44741);
            C5482 r3 = this.f44740;
            if (!r6.f44793) {
                i = 0;
            }
            int i3 = this.f44739;
            if (i3 == 0) {
                outputStream = r3;
            } else if (i3 == 8) {
                outputStream = new C5477(r3, this.f44743);
            } else {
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
                sb.append(i2);
                throw new IOException(sb.toString());
            }
            this.f44745 = new C5481(outputStream);
            r6.f44790 = i;
            r6.f44796 = i2;
        } else {
            r6.f44796 = 0;
            if (r6.f44793) {
                r6.f44790 = 2048;
            }
        }
        m42826(r6);
        r6.f44786 = m42818();
    }

    /* renamed from: ۠۬ۘ  reason: not valid java name and contains not printable characters */
    private static boolean m42820(byte[] bArr) {
        for (byte b : bArr) {
            if (b != 0) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: ۢ۟ۥ  reason: not valid java name and contains not printable characters */
    private void m42821(C5475 r3) {
        m42828(AbstractC5471.f44757);
        m42827(r3.f44785);
        m42827(r3.f44794);
        m42827(r3.f44790);
        m42827(r3.f44796);
        m42828(r3.f44788);
        m42828(r3.f44781);
        m42828(r3.f44783);
        m42828(r3.f44795);
        m42827(r3.f44782.length);
        m42827(r3.f44789.length);
        m42827(r3.f44792.length);
        m42827(r3.f44787);
        m42827(r3.f44798);
        m42828(r3.f44791);
        m42828((int) r3.f44784);
        m42823(r3.f44782);
        m42823(r3.f44789);
        m42823(r3.f44792);
    }

    /* renamed from: ۤۗ۬  reason: not valid java name and contains not printable characters */
    private static int m42822(long j, int i) {
        long j2 = i;
        return ((int) (j2 - (j % j2))) % i;
    }

    /* renamed from: ۤۨۘ  reason: not valid java name and contains not printable characters */
    private void m42823(byte[] bArr) {
        if (bArr.length > 0) {
            this.f44741.mo42916(bArr);
        }
    }

    /* renamed from: ۥۨۛ  reason: contains not printable characters */
    private void m42824(long j) {
        this.f44741.mo42923(j);
    }

    /* renamed from: ۧۗۜ  reason: not valid java name and contains not printable characters */
    private void m42825(C5475 r4, long j) {
        String str = new String(r4.f44782, C5463.f44716);
        short[] sArr = C5465.m42807(3);
        // fill-array-data instruction
        sArr[0] = 106;
        sArr[1] = 71;
        sArr[2] = 83;
        int i = str.endsWith(Hook.m42798(sArr)) ? 4096 : 4;
        if (!m42817(r4.f44789.length + j, i)) {
            if (m42820(r4.f44789)) {
                r4.f44789 = new byte[m42822(j, i)];
            } else {
                r4.f44789 = Arrays.copyOf(r4.f44789, r4.f44789.length + m42822(j + r4.f44789.length, i));
            }
        }
    }

    /* renamed from: ۨۨۢ  reason: not valid java name and contains not printable characters */
    private void m42826(C5475 r5) {
        m42828(AbstractC5471.f44761);
        m42827(r5.f44794);
        m42827(r5.f44790);
        m42827(r5.f44796);
        m42828(r5.f44788);
        m42828(r5.f44781);
        m42828(r5.f44783);
        m42828(r5.f44795);
        m42827(r5.f44782.length);
        if (this.f44736 && r5.f44796 == 0) {
            m42825(r5, m42818() + 2 + r5.f44782.length);
        }
        m42827(r5.f44789.length);
        m42823(r5.f44782);
        m42823(r5.f44789);
    }

    /* renamed from: ۬۠۬  reason: not valid java name and contains not printable characters */
    private void m42827(int i) {
        this.f44741.mo42917(i & 255);
        this.f44741.mo42917((i >>> 8) & 255);
    }

    /* renamed from: ۬ۧۘ  reason: not valid java name and contains not printable characters */
    private void m42828(int i) {
        this.f44741.mo42917(i & 255);
        this.f44741.mo42917((i >>> 8) & 255);
        this.f44741.mo42917((i >>> 16) & 255);
        this.f44741.mo42917((i >>> 24) & 255);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (!this.f44741.mo42918()) {
            if (this.f44742 != null) {
                m42836();
            }
            long j = m42818();
            Iterator<C5475> it = this.f44737.iterator();
            while (it.hasNext()) {
                m42821(it.next());
            }
            m42816(m42818() - j, j);
            this.f44741.close();
        }
    }

    /* renamed from: ۖۢۤ  reason: not valid java name and contains not printable characters */
    public void m42829(byte[] bArr) {
        this.f44745.write(bArr);
    }

    /* renamed from: ۗ۬ۡ  reason: not valid java name and contains not printable characters */
    public void m42830(byte[] bArr, int i, int i2) {
        this.f44745.write(bArr, i, i2);
    }

    /* renamed from: ۙۗۥ  reason: not valid java name and contains not printable characters */
    public int m42831() {
        return this.f44739;
    }

    /* renamed from: ۙ۠ۧ  reason: not valid java name and contains not printable characters */
    public String m42832() {
        return this.f44744;
    }

    /* renamed from: ۚۗۢ  reason: not valid java name and contains not printable characters */
    public void m42833(int i) {
        this.f44739 = i;
    }

    /* renamed from: ۜۡۧ  reason: not valid java name and contains not printable characters */
    public int m42834() {
        return this.f44743;
    }

    /* renamed from: ۠ۖۛ  reason: not valid java name and contains not printable characters */
    public void m42835(InputStream inputStream) {
        byte[] bArr = new byte[4096];
        while (true) {
            int read = inputStream.read(bArr);
            if (read > 0) {
                m42830(bArr, 0, read);
            } else {
                return;
            }
        }
    }

    /* renamed from: ۠ۡۘ  reason: not valid java name and contains not printable characters */
    public void m42836() {
        if (this.f44742 != null) {
            this.f44745.close();
            this.f44742.f44781 = this.f44745.m42964();
            this.f44742.f44783 = this.f44740.m42966();
            this.f44742.f44795 = this.f44745.m42965();
            long j = m42818();
            m42824(this.f44742.f44784 + 4 + 2 + 2 + 2 + 4);
            m42828(this.f44742.f44781);
            m42828(this.f44742.f44783);
            m42828(this.f44742.f44795);
            this.f44741.mo42923(j);
            this.f44745 = null;
            this.f44740 = null;
            this.f44742 = null;
        }
    }

    /* renamed from: ۡۘۧ  reason: not valid java name and contains not printable characters */
    public void m42837(C5472 r4) {
        if (this.f44742 != null) {
            m42836();
        }
        C5475 r0 = new C5475(r4, this.f44735);
        if (r4.m42889()) {
            r0.f44790 |= 1;
        }
        if (r0.f44793) {
            r0.f44790 |= 2048;
        }
        r0.f44796 = r4.m42885();
        r0.f44781 = r4.m42894();
        r0.f44783 = (int) r4.m42895();
        r0.f44795 = (int) r4.m42872();
        r0.f44784 = m42818();
        this.f44737.add(r0);
        m42826(r0);
    }

    /* renamed from: ۡۥ۫  reason: not valid java name and contains not printable characters */
    public void m42838(int i) {
        this.f44743 = i;
    }

    /* renamed from: ۤۗ۬  reason: not valid java name and contains not printable characters */
    public void m42839(byte[] bArr, int i, int i2) {
        this.f44741.mo42920(bArr, i, i2);
    }

    /* renamed from: ۤۢۙ  reason: not valid java name and contains not printable characters */
    public void m42840(String str) {
        this.f44744 = str;
    }

    /* renamed from: ۥۗۙ  reason: contains not printable characters */
    public void m42841(Charset charset) {
        this.f44735 = charset;
    }

    /* renamed from: ۦۡ۫  reason: contains not printable characters */
    public void m42842(C5472 r3, C5483 r4) {
        m42837(r3);
        InputStream inputStream = r4.m42979(r3);
        byte[] bArr = this.f44738;
        while (true) {
            int read = inputStream.read(bArr);
            if (read != -1) {
                m42839(bArr, 0, read);
            } else {
                return;
            }
        }
    }

    /* renamed from: ۦۢۗ  reason: contains not printable characters */
    public void m42843(String str) {
        this.f44735 = Charset.forName(str);
    }

    /* renamed from: ۦۥۚ  reason: contains not printable characters */
    public void m42844(String str) {
        m42819(new C5475(str, this.f44735));
    }

    /* renamed from: ۧۜ۫  reason: not valid java name and contains not printable characters */
    public void m42845(int i) {
        this.f44745.write(i);
    }
}
