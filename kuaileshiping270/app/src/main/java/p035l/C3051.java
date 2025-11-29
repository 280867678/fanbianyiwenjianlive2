package p035l;

import cc.binmt.signature.Hook;
import com.google.android.exoplayer2.text.webvtt.WebvttCueParser;
import java.nio.charset.Charset;
import java.util.zip.CRC32;

/* JADX WARN: Classes with same name are omitted:
  classes.dex
 */
/* renamed from: l.ۤۛۜ  reason: contains not printable characters */
/* loaded from: mthook/hook.dex */
public class C3051 implements Cloneable {

    /* renamed from: ۖۤۢ  reason: not valid java name and contains not printable characters */
    private String f2240;

    /* renamed from: ۘ۠۠  reason: not valid java name and contains not printable characters */
    private long f2242;

    /* renamed from: ۙۛۤ  reason: not valid java name and contains not printable characters */
    private long f2243;

    /* renamed from: ۙۡۖ  reason: not valid java name and contains not printable characters */
    private long f2244;

    /* renamed from: ۛۨۖ  reason: not valid java name and contains not printable characters */
    private long f2245;

    /* renamed from: ۛ۬۫  reason: not valid java name and contains not printable characters */
    private int f2246;

    /* renamed from: ۡۨۧ  reason: not valid java name and contains not printable characters */
    private int f2247;

    /* renamed from: ۤۦۘ  reason: not valid java name and contains not printable characters */
    private int f2248;

    /* renamed from: ۥ۠ۡ  reason: contains not printable characters */
    private String f2249;

    /* renamed from: ۨ۬ۜ  reason: not valid java name and contains not printable characters */
    private byte[] f2251;

    /* renamed from: ۫ۙۗ  reason: not valid java name and contains not printable characters */
    private C3057 f2252;

    /* renamed from: ۫۠ۘ  reason: not valid java name and contains not printable characters */
    private byte[] f2253;

    /* renamed from: ۫ۧۦ  reason: not valid java name and contains not printable characters */
    private byte[] f2254;

    /* renamed from: ۬ۦۧ  reason: not valid java name and contains not printable characters */
    private long f2256;

    /* renamed from: ۘۙۢ  reason: not valid java name and contains not printable characters */
    private int f2241 = 0;

    /* renamed from: ۦۗۘ  reason: contains not printable characters */
    private int f2250 = 0;

    /* renamed from: ۬ۤۙ  reason: not valid java name and contains not printable characters */
    private int f2255 = 0;

    /* renamed from: ۟ۜۜ  reason: not valid java name and contains not printable characters */
    private String m1168(C3057 r7, byte[] bArr) {
        byte[] bArr2;
        int length;
        if (r7 == null || bArr == null || (length = (bArr2 = r7.m1260()).length) < 5 || r7.m1258(0) != 1) {
            return null;
        }
        int i = r7.m1261(1);
        CRC32 crc32 = new CRC32();
        crc32.update(bArr);
        if (i != ((int) crc32.getValue())) {
            return null;
        }
        return new String(bArr2, 5, length - 5, C3042.f2194);
    }

    /* renamed from: ۖۖ۟  reason: not valid java name and contains not printable characters */
    public void m1169(Charset charset, boolean z) {
        byte[] bArr = this.f2254;
        if (bArr == null || bArr.length == 0) {
            z = false;
        }
        String str = z ? m1168(C3057.m1257(28789, this.f2254), this.f2253) : null;
        if (str == null) {
            str = new String(this.f2253, charset);
        }
        m1182(str);
        this.f2253 = null;
        if (this.f2251 != null) {
            String str2 = z ? m1168(C3057.m1257(25461, this.f2254), this.f2251) : null;
            if (str2 == null) {
                str2 = new String(this.f2251, charset);
            }
            m1173(str2);
            this.f2251 = null;
        }
    }

    /* renamed from: ۖۛۢ  reason: not valid java name and contains not printable characters */
    public int m1170() {
        return this.f2250;
    }

    /* renamed from: ۖ۟ۘ  reason: not valid java name and contains not printable characters */
    public void m1171(long j) {
        this.f2245 = j;
    }

    /* renamed from: ۖۤ۠  reason: not valid java name and contains not printable characters */
    public void m1172(byte[] bArr) {
        this.f2254 = bArr;
    }

    /* renamed from: ۗۘۖ  reason: not valid java name and contains not printable characters */
    public void m1173(String str) {
        this.f2240 = str;
    }

    /* renamed from: ۗۚۤ  reason: not valid java name and contains not printable characters */
    public byte[] m1174() {
        return this.f2254;
    }

    /* renamed from: ۘۡۥ  reason: not valid java name and contains not printable characters */
    public void m1175(int i) {
        this.f2247 = i;
    }

    /* renamed from: ۘۦۙ  reason: not valid java name and contains not printable characters */
    public void m1176(int i) {
        this.f2250 = i;
    }

    /* renamed from: ۙۖۥ  reason: not valid java name and contains not printable characters */
    public long m1177() {
        return this.f2243;
    }

    /* renamed from: ۙۘۚ  reason: not valid java name and contains not printable characters */
    public void m1178(int i) {
        this.f2248 = i;
    }

    /* renamed from: ۙۛۜ  reason: not valid java name and contains not printable characters */
    public void m1179(long j) {
        this.f2243 = j;
    }

    /* renamed from: ۙۡۡ  reason: not valid java name and contains not printable characters */
    public int m1180() {
        return this.f2255;
    }

    /* renamed from: ۚۖ۠  reason: not valid java name and contains not printable characters */
    public boolean m1181() {
        String str = m1202();
        short[] sArr = C3044.m1112(1);
        // fill-array-data instruction
        sArr[0] = 19;
        return str.endsWith(Hook.m1103(sArr));
    }

    /* renamed from: ۚۛۖ  reason: not valid java name and contains not printable characters */
    public void m1182(String str) {
        if (str == null) {
            throw new NullPointerException();
        } else if (!str.isEmpty()) {
            if (m1189() == 0) {
                short[] sArr = C3044.m1112(1);
                // fill-array-data instruction
                sArr[0] = -33;
                if (!str.contains(C3044.m1115(sArr))) {
                    str = str.replace('\\', WebvttCueParser.CHAR_SLASH);
                }
            }
            this.f2249 = str;
        } else {
            short[] sArr2 = C3044.m1112(21);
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
            throw new IllegalArgumentException(C3052.m1210(sArr2));
        }
    }

    /* renamed from: ۚۨۗ  reason: not valid java name and contains not printable characters */
    public void m1183(byte[] bArr) {
        this.f2253 = bArr;
    }

    /* renamed from: ۚ۫ۘ  reason: not valid java name and contains not printable characters */
    public int m1184() {
        return this.f2248;
    }

    /* renamed from: ۜۥۤ  reason: not valid java name and contains not printable characters */
    public C3051 clone() {
        CloneNotSupportedException e;
        C3051 r1 = null;
        try {
            r1 = (C3051) super.clone();
            try {
                if (this.f2252 != null) {
                    r1.f2252 = this.f2252.clone();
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
    public long m1186() {
        return this.f2245;
    }

    /* renamed from: ۟ۛۘ  reason: not valid java name and contains not printable characters */
    public long m1187() {
        return this.f2256;
    }

    /* renamed from: ۠۫ۡ  reason: not valid java name and contains not printable characters */
    public void m1188(int i) {
        this.f2246 = i;
    }

    /* renamed from: ۢۜۙ  reason: not valid java name and contains not printable characters */
    public int m1189() {
        return this.f2241;
    }

    /* renamed from: ۢ۟ۗ  reason: not valid java name and contains not printable characters */
    public int m1190() {
        return this.f2247;
    }

    /* renamed from: ۤۙۥ  reason: not valid java name and contains not printable characters */
    public void m1191(int i) {
        this.f2241 = i;
    }

    /* renamed from: ۤۛۘ  reason: not valid java name and contains not printable characters */
    public void m1192(int i) {
        this.f2255 = i;
    }

    /* renamed from: ۤۜۙ  reason: not valid java name and contains not printable characters */
    public void m1193(byte[] bArr) {
        this.f2251 = bArr;
    }

    /* renamed from: ۤ۫ۛ  reason: not valid java name and contains not printable characters */
    public boolean m1194() {
        return (this.f2248 & 1) != 0;
    }

    /* renamed from: ۥۘۜ  reason: contains not printable characters */
    public long m1195() {
        return this.f2244;
    }

    /* renamed from: ۥ۠ۡ  reason: contains not printable characters */
    public String m1196() {
        return this.f2240;
    }

    /* renamed from: ۥۢۜ  reason: contains not printable characters */
    public void m1197(long j) {
        this.f2244 = j;
    }

    /* renamed from: ۥۨ۬  reason: contains not printable characters */
    public boolean m1198() {
        return (m1184() & 2048) != 0;
    }

    /* renamed from: ۧۛۚ  reason: not valid java name and contains not printable characters */
    public int m1199() {
        return this.f2246;
    }

    /* renamed from: ۧۛۧ  reason: not valid java name and contains not printable characters */
    public long m1200() {
        return this.f2242;
    }

    /* renamed from: ۨ۫ۗ  reason: not valid java name and contains not printable characters */
    public void m1201(long j) {
        this.f2242 = j;
    }

    /* renamed from: ۫ۖۨ  reason: not valid java name and contains not printable characters */
    public String m1202() {
        return this.f2249;
    }

    /* renamed from: ۬ۙۗ  reason: not valid java name and contains not printable characters */
    public void m1203(long j) {
        this.f2256 = j;
    }
}
