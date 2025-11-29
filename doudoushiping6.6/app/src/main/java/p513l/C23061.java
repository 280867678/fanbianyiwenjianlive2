package p513l;

import cc.binmt.signature.Hook;
import com.fasterxml.jackson.core.C4781d;
import java.nio.charset.Charset;
import java.util.zip.CRC32;

/* renamed from: l.ۤۛۜ  reason: contains not printable characters */
/* loaded from: mthook/hook.dex */
public class C23061 implements Cloneable {

    /* renamed from: ۖۤۢ  reason: not valid java name and contains not printable characters */
    private String f69862;

    /* renamed from: ۘ۠۠  reason: not valid java name and contains not printable characters */
    private long f69864;

    /* renamed from: ۙۛۤ  reason: not valid java name and contains not printable characters */
    private long f69865;

    /* renamed from: ۙۡۖ  reason: not valid java name and contains not printable characters */
    private long f69866;

    /* renamed from: ۛۨۖ  reason: not valid java name and contains not printable characters */
    private long f69867;

    /* renamed from: ۛ۬۫  reason: not valid java name and contains not printable characters */
    private int f69868;

    /* renamed from: ۡۨۧ  reason: not valid java name and contains not printable characters */
    private int f69869;

    /* renamed from: ۤۦۘ  reason: not valid java name and contains not printable characters */
    private int f69870;

    /* renamed from: ۥ۠ۡ  reason: contains not printable characters */
    private String f69871;

    /* renamed from: ۨ۬ۜ  reason: not valid java name and contains not printable characters */
    private byte[] f69873;

    /* renamed from: ۫ۙۗ  reason: not valid java name and contains not printable characters */
    private C23067 f69874;

    /* renamed from: ۫۠ۘ  reason: not valid java name and contains not printable characters */
    private byte[] f69875;

    /* renamed from: ۫ۧۦ  reason: not valid java name and contains not printable characters */
    private byte[] f69876;

    /* renamed from: ۬ۦۧ  reason: not valid java name and contains not printable characters */
    private long f69878;

    /* renamed from: ۘۙۢ  reason: not valid java name and contains not printable characters */
    private int f69863 = 0;

    /* renamed from: ۦۗۘ  reason: contains not printable characters */
    private int f69872 = 0;

    /* renamed from: ۬ۤۙ  reason: not valid java name and contains not printable characters */
    private int f69877 = 0;

    /* renamed from: ۟ۜۜ  reason: not valid java name and contains not printable characters */
    private String m73668(C23067 r7, byte[] bArr) {
        byte[] bArr2;
        int length;
        if (r7 == null || bArr == null || (length = (bArr2 = r7.m73760()).length) < 5 || r7.m73758(0) != 1) {
            return null;
        }
        int i = r7.m73761(1);
        CRC32 crc32 = new CRC32();
        crc32.update(bArr);
        if (i != ((int) crc32.getValue())) {
            return null;
        }
        return new String(bArr2, 5, length - 5, C23052.f69816);
    }

    /* renamed from: ۖۖ۟  reason: not valid java name and contains not printable characters */
    public void m73669(Charset charset, boolean z) {
        byte[] bArr = this.f69876;
        if (bArr == null || bArr.length == 0) {
            z = false;
        }
        String str = z ? m73668(C23067.m73757(AbstractC23060.f69847, this.f69876), this.f69875) : null;
        if (str == null) {
            str = new String(this.f69875, charset);
        }
        m73682(str);
        this.f69875 = null;
        if (this.f69873 != null) {
            String str2 = z ? m73668(C23067.m73757(AbstractC23060.f69856, this.f69876), this.f69873) : null;
            if (str2 == null) {
                str2 = new String(this.f69873, charset);
            }
            m73673(str2);
            this.f69873 = null;
        }
    }

    /* renamed from: ۖۛۢ  reason: not valid java name and contains not printable characters */
    public int m73670() {
        return this.f69872;
    }

    /* renamed from: ۖ۟ۘ  reason: not valid java name and contains not printable characters */
    public void m73671(long j) {
        this.f69867 = j;
    }

    /* renamed from: ۖۤ۠  reason: not valid java name and contains not printable characters */
    public void m73672(byte[] bArr) {
        this.f69876 = bArr;
    }

    /* renamed from: ۗۘۖ  reason: not valid java name and contains not printable characters */
    public void m73673(String str) {
        this.f69862 = str;
    }

    /* renamed from: ۗۚۤ  reason: not valid java name and contains not printable characters */
    public byte[] m73674() {
        return this.f69876;
    }

    /* renamed from: ۘۡۥ  reason: not valid java name and contains not printable characters */
    public void m73675(int i) {
        this.f69869 = i;
    }

    /* renamed from: ۘۦۙ  reason: not valid java name and contains not printable characters */
    public void m73676(int i) {
        this.f69872 = i;
    }

    /* renamed from: ۙۖۥ  reason: not valid java name and contains not printable characters */
    public long m73677() {
        return this.f69865;
    }

    /* renamed from: ۙۘۚ  reason: not valid java name and contains not printable characters */
    public void m73678(int i) {
        this.f69870 = i;
    }

    /* renamed from: ۙۛۜ  reason: not valid java name and contains not printable characters */
    public void m73679(long j) {
        this.f69865 = j;
    }

    /* renamed from: ۙۡۡ  reason: not valid java name and contains not printable characters */
    public int m73680() {
        return this.f69877;
    }

    /* renamed from: ۚۖ۠  reason: not valid java name and contains not printable characters */
    public boolean m73681() {
        String str = m73702();
        short[] sArr = C23054.m73612(1);
        // fill-array-data instruction
        sArr[0] = 19;
        return str.endsWith(Hook.m72595(sArr));
    }

    /* renamed from: ۚۛۖ  reason: not valid java name and contains not printable characters */
    public void m73682(String str) {
        if (str == null) {
            throw new NullPointerException();
        } else if (!str.isEmpty()) {
            if (m73689() == 0) {
                short[] sArr = C23054.m73612(1);
                // fill-array-data instruction
                sArr[0] = -33;
                if (!str.contains(C23054.m73615(sArr))) {
                    str = str.replace('\\', C4781d.f14060a);
                }
            }
            this.f69871 = str;
        } else {
            short[] sArr2 = C23054.m73612(21);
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
            throw new IllegalArgumentException(C23062.m73710(sArr2));
        }
    }

    /* renamed from: ۚۨۗ  reason: not valid java name and contains not printable characters */
    public void m73683(byte[] bArr) {
        this.f69875 = bArr;
    }

    /* renamed from: ۚ۫ۘ  reason: not valid java name and contains not printable characters */
    public int m73684() {
        return this.f69870;
    }

    /* renamed from: ۜۥۤ  reason: not valid java name and contains not printable characters */
    public C23061 clone() {
        CloneNotSupportedException e;
        C23061 r1 = null;
        try {
            r1 = (C23061) super.clone();
            try {
                if (this.f69874 != null) {
                    r1.f69874 = this.f69874.clone();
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
    public long m73686() {
        return this.f69867;
    }

    /* renamed from: ۟ۛۘ  reason: not valid java name and contains not printable characters */
    public long m73687() {
        return this.f69878;
    }

    /* renamed from: ۠۫ۡ  reason: not valid java name and contains not printable characters */
    public void m73688(int i) {
        this.f69868 = i;
    }

    /* renamed from: ۢۜۙ  reason: not valid java name and contains not printable characters */
    public int m73689() {
        return this.f69863;
    }

    /* renamed from: ۢ۟ۗ  reason: not valid java name and contains not printable characters */
    public int m73690() {
        return this.f69869;
    }

    /* renamed from: ۤۙۥ  reason: not valid java name and contains not printable characters */
    public void m73691(int i) {
        this.f69863 = i;
    }

    /* renamed from: ۤۛۘ  reason: not valid java name and contains not printable characters */
    public void m73692(int i) {
        this.f69877 = i;
    }

    /* renamed from: ۤۜۙ  reason: not valid java name and contains not printable characters */
    public void m73693(byte[] bArr) {
        this.f69873 = bArr;
    }

    /* renamed from: ۤ۫ۛ  reason: not valid java name and contains not printable characters */
    public boolean m73694() {
        return (this.f69870 & 1) != 0;
    }

    /* renamed from: ۥۘۜ  reason: contains not printable characters */
    public long m73695() {
        return this.f69866;
    }

    /* renamed from: ۥ۠ۡ  reason: contains not printable characters */
    public String m73696() {
        return this.f69862;
    }

    /* renamed from: ۥۢۜ  reason: contains not printable characters */
    public void m73697(long j) {
        this.f69866 = j;
    }

    /* renamed from: ۥۨ۬  reason: contains not printable characters */
    public boolean m73698() {
        return (m73684() & 2048) != 0;
    }

    /* renamed from: ۧۛۚ  reason: not valid java name and contains not printable characters */
    public int m73699() {
        return this.f69868;
    }

    /* renamed from: ۧۛۧ  reason: not valid java name and contains not printable characters */
    public long m73700() {
        return this.f69864;
    }

    /* renamed from: ۨ۫ۗ  reason: not valid java name and contains not printable characters */
    public void m73701(long j) {
        this.f69864 = j;
    }

    /* renamed from: ۫ۖۨ  reason: not valid java name and contains not printable characters */
    public String m73702() {
        return this.f69871;
    }

    /* renamed from: ۬ۙۗ  reason: not valid java name and contains not printable characters */
    public void m73703(long j) {
        this.f69878 = j;
    }
}
