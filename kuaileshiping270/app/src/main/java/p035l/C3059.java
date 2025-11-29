package p035l;

import java.io.EOFException;
import java.util.Arrays;

/* JADX WARN: Classes with same name are omitted:
  classes.dex
 */
/* renamed from: l.ۧۖۢ  reason: contains not printable characters */
/* loaded from: mthook/hook.dex */
public final class C3059 implements AbstractC3053 {

    /* renamed from: ۗۦۚ  reason: not valid java name and contains not printable characters */
    private static final long f2280 = -65536;

    /* renamed from: ۟ۗ۠  reason: not valid java name and contains not printable characters */
    private static final int f2281 = 65536;

    /* renamed from: ۟ۜۛ  reason: not valid java name and contains not printable characters */
    private static final int f2282 = 16;

    /* renamed from: ۗۡۢ  reason: not valid java name and contains not printable characters */
    private AbstractC3045 f2283;

    /* renamed from: ۘ۠ۗ  reason: not valid java name and contains not printable characters */
    private boolean f2284;

    /* renamed from: ۙ۬۫  reason: not valid java name and contains not printable characters */
    private boolean f2285;

    /* renamed from: ۚۘۤ  reason: not valid java name and contains not printable characters */
    private byte[] f2286;

    /* renamed from: ۛۢۚ  reason: not valid java name and contains not printable characters */
    private long f2287;

    /* renamed from: ۠ۧۛ  reason: not valid java name and contains not printable characters */
    private long f2288;

    /* renamed from: ۢ۬ۛ  reason: not valid java name and contains not printable characters */
    private long f2289;

    /* renamed from: ۤ۟۠  reason: not valid java name and contains not printable characters */
    private long f2290;

    /* renamed from: ۥۖۨ  reason: contains not printable characters */
    private long f2291;

    /* renamed from: ۬ۛۡ  reason: not valid java name and contains not printable characters */
    private boolean f2292;

    public C3059(AbstractC3045 r1) {
        this.f2283 = r1;
        m1266();
    }

    /* renamed from: ۖ۠ۙ  reason: not valid java name and contains not printable characters */
    private int m1263(byte[] bArr, int i, int i2) {
        long j = this.f2287;
        long j2 = this.f2291;
        if (j >= j2) {
            if (this.f2284) {
                long j3 = this.f2290;
                if (j2 < j3) {
                    this.f2291 = j3;
                }
            }
            mo1228(this.f2287);
            if (this.f2287 == this.f2291) {
                this.f2291 = this.f2290;
            }
        }
        int min = Math.min(i2, (int) (this.f2291 - this.f2287));
        System.arraycopy(bArr, i, this.f2286, (int) (this.f2287 - this.f2289), min);
        this.f2287 += min;
        return min;
    }

    /* renamed from: ۛۜۤ  reason: not valid java name and contains not printable characters */
    private int m1264() {
        int length = this.f2286.length;
        boolean z = false;
        int i = 0;
        while (length > 0) {
            int i2 = this.f2283.mo1116(this.f2286, i, length);
            if (i2 < 0) {
                break;
            }
            i += i2;
            length -= i2;
        }
        if (i < this.f2286.length) {
            z = true;
        }
        this.f2284 = z;
        if (z) {
            byte[] bArr = this.f2286;
            Arrays.fill(bArr, i, bArr.length, (byte) -1);
        }
        this.f2288 += i;
        return i;
    }

    /* renamed from: ۛۡۚ  reason: not valid java name and contains not printable characters */
    private void m1265() {
        if (this.f2285) {
            long j = this.f2288;
            long j2 = this.f2289;
            if (j != j2) {
                this.f2283.mo1119(j2);
            }
            this.f2283.mo1117(this.f2286, 0, (int) (this.f2287 - this.f2289));
            this.f2288 = this.f2287;
            this.f2285 = false;
        }
    }

    /* renamed from: ۜۡۘ  reason: not valid java name and contains not printable characters */
    private void m1266() {
        this.f2292 = false;
        this.f2285 = false;
        this.f2291 = 0L;
        this.f2287 = 0L;
        this.f2289 = 0L;
        this.f2286 = new byte[65536];
        this.f2290 = 65536L;
        this.f2284 = false;
        this.f2288 = 0L;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        m1267();
        this.f2292 = true;
        this.f2283.close();
    }

    @Override // p035l.AbstractC3053
    /* renamed from: ۖۧۘ */
    public int mo1219() {
        long j = this.f2287;
        if (j >= this.f2291) {
            if (this.f2284) {
                return -1;
            }
            mo1228(j);
            if (this.f2287 == this.f2291) {
                return -1;
            }
        }
        byte[] bArr = this.f2286;
        long j2 = this.f2287;
        byte b = bArr[(int) (j2 - this.f2289)];
        this.f2287 = j2 + 1;
        return b & 255;
    }

    @Override // p035l.AbstractC3053
    /* renamed from: ۖۨۦ */
    public void mo1220(byte[] bArr) {
        m1268(bArr, 0, bArr.length);
    }

    @Override // p035l.AbstractC3053
    /* renamed from: ۖ۫۟ */
    public void mo1221(byte[] bArr) {
        mo1225(bArr, 0, bArr.length);
    }

    @Override // p035l.AbstractC3053
    /* renamed from: ۖ۫ۨ */
    public void mo1222(int i) {
        long j = this.f2287;
        long j2 = this.f2291;
        if (j >= j2) {
            if (!this.f2284 || j2 >= this.f2290) {
                mo1228(this.f2287);
                long j3 = this.f2287;
                long j4 = this.f2291;
                if (j3 == j4) {
                    this.f2291 = j4 + 1;
                }
            } else {
                this.f2291 = j2 + 1;
            }
        }
        byte[] bArr = this.f2286;
        long j5 = this.f2287;
        bArr[(int) (j5 - this.f2289)] = (byte) i;
        this.f2287 = j5 + 1;
        this.f2285 = true;
    }

    /* renamed from: ۗ۫ۧ  reason: not valid java name and contains not printable characters */
    public void m1267() {
        m1265();
    }

    @Override // p035l.AbstractC3053
    /* renamed from: ۙ۬ۢ */
    public boolean mo1223() {
        return this.f2292;
    }

    @Override // p035l.AbstractC3053
    /* renamed from: ۠ۖۧ */
    public long mo1224() {
        return this.f2287;
    }

    @Override // p035l.AbstractC3053
    /* renamed from: ۠ۚۗ */
    public void mo1225(byte[] bArr, int i, int i2) {
        while (i2 > 0) {
            int i3 = m1263(bArr, i, i2);
            i += i3;
            i2 -= i3;
            this.f2285 = true;
        }
    }

    /* renamed from: ۥۡۧ  reason: contains not printable characters */
    public void m1268(byte[] bArr, int i, int i2) {
        int i3 = 0;
        do {
            int i4 = mo1226(bArr, i + i3, i2 - i3);
            if (i4 >= 0) {
                i3 += i4;
            } else {
                throw new EOFException();
            }
        } while (i3 < i2);
    }

    @Override // p035l.AbstractC3053
    /* renamed from: ۦ۬ۖ */
    public int mo1226(byte[] bArr, int i, int i2) {
        long j = this.f2287;
        if (j >= this.f2291) {
            if (this.f2284) {
                return -1;
            }
            mo1228(j);
            if (this.f2287 == this.f2291) {
                return -1;
            }
        }
        int min = Math.min(i2, (int) (this.f2291 - this.f2287));
        System.arraycopy(this.f2286, (int) (this.f2287 - this.f2289), bArr, i, min);
        this.f2287 += min;
        return min;
    }

    @Override // p035l.AbstractC3053
    /* renamed from: ۧۙ۬ */
    public long mo1227() {
        return Math.max(this.f2287, this.f2283.mo1118());
    }

    @Override // p035l.AbstractC3053
    /* renamed from: ۫ۡۙ */
    public void mo1228(long j) {
        if (j >= this.f2291 || j < this.f2289) {
            m1265();
            this.f2289 = (-65536) & j;
            long j2 = this.f2289;
            this.f2290 = this.f2286.length + j2;
            if (this.f2288 != j2) {
                this.f2283.mo1119(j2);
                this.f2288 = this.f2289;
            }
            this.f2291 = this.f2289 + m1264();
        } else if (j < this.f2287) {
            m1265();
        }
        this.f2287 = j;
    }
}
