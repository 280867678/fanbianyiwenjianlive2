package p387l;

import cc.binmt.signature.Hook;
import java.nio.charset.Charset;
import java.util.zip.CRC32;

/* renamed from: l.ۤۛۜ  reason: contains not printable characters */
/* loaded from: mthook/hook.dex */
public class C5472 implements Cloneable {

    /* renamed from: ۖۤۢ  reason: not valid java name and contains not printable characters */
    private String f44762;

    /* renamed from: ۘ۠۠  reason: not valid java name and contains not printable characters */
    private long f44764;

    /* renamed from: ۙۛۤ  reason: not valid java name and contains not printable characters */
    private long f44765;

    /* renamed from: ۙۡۖ  reason: not valid java name and contains not printable characters */
    private long f44766;

    /* renamed from: ۛۨۖ  reason: not valid java name and contains not printable characters */
    private long f44767;

    /* renamed from: ۛ۬۫  reason: not valid java name and contains not printable characters */
    private int f44768;

    /* renamed from: ۡۨۧ  reason: not valid java name and contains not printable characters */
    private int f44769;

    /* renamed from: ۤۦۘ  reason: not valid java name and contains not printable characters */
    private int f44770;

    /* renamed from: ۥ۠ۡ  reason: contains not printable characters */
    private String f44771;

    /* renamed from: ۨ۬ۜ  reason: not valid java name and contains not printable characters */
    private byte[] f44773;

    /* renamed from: ۫ۙۗ  reason: not valid java name and contains not printable characters */
    private C5478 f44774;

    /* renamed from: ۫۠ۘ  reason: not valid java name and contains not printable characters */
    private byte[] f44775;

    /* renamed from: ۫ۧۦ  reason: not valid java name and contains not printable characters */
    private byte[] f44776;

    /* renamed from: ۬ۦۧ  reason: not valid java name and contains not printable characters */
    private long f44778;

    /* renamed from: ۘۙۢ  reason: not valid java name and contains not printable characters */
    private int f44763 = 0;

    /* renamed from: ۦۗۘ  reason: contains not printable characters */
    private int f44772 = 0;

    /* renamed from: ۬ۤۙ  reason: not valid java name and contains not printable characters */
    private int f44777 = 0;

    /* renamed from: ۟ۜۜ  reason: not valid java name and contains not printable characters */
    private String m42863(C5478 r7, byte[] bArr) {
        byte[] bArr2;
        int length;
        if (r7 == null || bArr == null || (length = (bArr2 = r7.m42955()).length) < 5 || r7.m42953(0) != 1) {
            return null;
        }
        int i = r7.m42956(1);
        CRC32 crc32 = new CRC32();
        crc32.update(bArr);
        if (i != ((int) crc32.getValue())) {
            return null;
        }
        return new String(bArr2, 5, length - 5, C5463.f44716);
    }

    /* renamed from: ۖۖ۟  reason: not valid java name and contains not printable characters */
    public void m42864(Charset charset, boolean z) {
        byte[] bArr = this.f44776;
        if (bArr == null || bArr.length == 0) {
            z = false;
        }
        String str = z ? m42863(C5478.m42952(AbstractC5471.f44747, this.f44776), this.f44775) : null;
        if (str == null) {
            str = new String(this.f44775, charset);
        }
        m42877(str);
        this.f44775 = null;
        if (this.f44773 != null) {
            String str2 = z ? m42863(C5478.m42952(AbstractC5471.f44756, this.f44776), this.f44773) : null;
            if (str2 == null) {
                str2 = new String(this.f44773, charset);
            }
            m42868(str2);
            this.f44773 = null;
        }
    }

    /* renamed from: ۖۛۢ  reason: not valid java name and contains not printable characters */
    public int m42865() {
        return this.f44772;
    }

    /* renamed from: ۖ۟ۘ  reason: not valid java name and contains not printable characters */
    public void m42866(long j) {
        this.f44767 = j;
    }

    /* renamed from: ۖۤ۠  reason: not valid java name and contains not printable characters */
    public void m42867(byte[] bArr) {
        this.f44776 = bArr;
    }

    /* renamed from: ۗۘۖ  reason: not valid java name and contains not printable characters */
    public void m42868(String str) {
        this.f44762 = str;
    }

    /* renamed from: ۗۚۤ  reason: not valid java name and contains not printable characters */
    public byte[] m42869() {
        return this.f44776;
    }

    /* renamed from: ۘۡۥ  reason: not valid java name and contains not printable characters */
    public void m42870(int i) {
        this.f44769 = i;
    }

    /* renamed from: ۘۦۙ  reason: not valid java name and contains not printable characters */
    public void m42871(int i) {
        this.f44772 = i;
    }

    /* renamed from: ۙۖۥ  reason: not valid java name and contains not printable characters */
    public long m42872() {
        return this.f44765;
    }

    /* renamed from: ۙۘۚ  reason: not valid java name and contains not printable characters */
    public void m42873(int i) {
        this.f44770 = i;
    }

    /* renamed from: ۙۛۜ  reason: not valid java name and contains not printable characters */
    public void m42874(long j) {
        this.f44765 = j;
    }

    /* renamed from: ۙۡۡ  reason: not valid java name and contains not printable characters */
    public int m42875() {
        return this.f44777;
    }

    /* renamed from: ۚۖ۠  reason: not valid java name and contains not printable characters */
    public boolean m42876() {
        String str = m42897();
        short[] sArr = C5465.m42807(1);
        // fill-array-data instruction
        sArr[0] = 19;
        return str.endsWith(Hook.m42798(sArr));
    }

    /* renamed from: ۚۛۖ  reason: not valid java name and contains not printable characters */
    public void m42877(String str) {
        if (str == null) {
            throw new NullPointerException();
        } else if (!str.isEmpty()) {
            if (m42884() == 0) {
                short[] sArr = C5465.m42807(1);
                // fill-array-data instruction
                sArr[0] = -33;
                if (!str.contains(C5465.m42810(sArr))) {
                    str = str.replace('\\', '/');
                }
            }
            this.f44771 = str;
        } else {
            short[] sArr2 = C5465.m42807(21);
            // fill-array-data instruction
            sArr2[0] = 15;
            sArr2[1] = 32;
            sArr2[2] = 44;
            sArr2[3] = 36;
            sArr2[4] = 97;
            sArr2[5] = 34;
            sArr2[6] = 32;
            sArr2[7] = 47;
            sArr2[8] = 97;
            sArr2[9] = 47;
            sArr2[10] = 46;
            sArr2[11] = 53;
            sArr2[12] = 97;
            sArr2[13] = 35;
            sArr2[14] = 36;
            sArr2[15] = 97;
            sArr2[16] = 36;
            sArr2[17] = 44;
            sArr2[18] = 49;
            sArr2[19] = 53;
            sArr2[20] = 56;
            throw new IllegalArgumentException(C5473.m42905(sArr2));
        }
    }

    /* renamed from: ۚۨۗ  reason: not valid java name and contains not printable characters */
    public void m42878(byte[] bArr) {
        this.f44775 = bArr;
    }

    /* renamed from: ۚ۫ۘ  reason: not valid java name and contains not printable characters */
    public int m42879() {
        return this.f44770;
    }

    /* renamed from: ۜۥۤ  reason: not valid java name and contains not printable characters */
    public C5472 clone() {
        CloneNotSupportedException e;
        C5472 r1 = null;
        try {
            r1 = (C5472) super.clone();
            try {
                if (this.f44774 != null) {
                    r1.f44774 = this.f44774.clone();
                }
            } catch (CloneNotSupportedException e2) {
                e = e2;
                e.printStackTrace();
                return r1;
            }
        } catch (CloneNotSupportedException e3) {
            e = e3;
        }
        return r1;
    }

    /* renamed from: ۜ۫۫  reason: not valid java name and contains not printable characters */
    public long m42881() {
        return this.f44767;
    }

    /* renamed from: ۟ۛۘ  reason: not valid java name and contains not printable characters */
    public long m42882() {
        return this.f44778;
    }

    /* renamed from: ۠۫ۡ  reason: not valid java name and contains not printable characters */
    public void m42883(int i) {
        this.f44768 = i;
    }

    /* renamed from: ۢۜۙ  reason: not valid java name and contains not printable characters */
    public int m42884() {
        return this.f44763;
    }

    /* renamed from: ۢ۟ۗ  reason: not valid java name and contains not printable characters */
    public int m42885() {
        return this.f44769;
    }

    /* renamed from: ۤۙۥ  reason: not valid java name and contains not printable characters */
    public void m42886(int i) {
        this.f44763 = i;
    }

    /* renamed from: ۤۛۘ  reason: not valid java name and contains not printable characters */
    public void m42887(int i) {
        this.f44777 = i;
    }

    /* renamed from: ۤۜۙ  reason: not valid java name and contains not printable characters */
    public void m42888(byte[] bArr) {
        this.f44773 = bArr;
    }

    /* renamed from: ۤ۫ۛ  reason: not valid java name and contains not printable characters */
    public boolean m42889() {
        return (this.f44770 & 1) != 0;
    }

    /* renamed from: ۥۘۜ  reason: contains not printable characters */
    public long m42890() {
        return this.f44766;
    }

    /* renamed from: ۥ۠ۡ  reason: contains not printable characters */
    public String m42891() {
        return this.f44762;
    }

    /* renamed from: ۥۢۜ  reason: contains not printable characters */
    public void m42892(long j) {
        this.f44766 = j;
    }

    /* renamed from: ۥۨ۬  reason: contains not printable characters */
    public boolean m42893() {
        return (m42879() & 2048) != 0;
    }

    /* renamed from: ۧۛۚ  reason: not valid java name and contains not printable characters */
    public int m42894() {
        return this.f44768;
    }

    /* renamed from: ۧۛۧ  reason: not valid java name and contains not printable characters */
    public long m42895() {
        return this.f44764;
    }

    /* renamed from: ۨ۫ۗ  reason: not valid java name and contains not printable characters */
    public void m42896(long j) {
        this.f44764 = j;
    }

    /* renamed from: ۫ۖۨ  reason: not valid java name and contains not printable characters */
    public String m42897() {
        return this.f44771;
    }

    /* renamed from: ۬ۙۗ  reason: not valid java name and contains not printable characters */
    public void m42898(long j) {
        this.f44778 = j;
    }
}
