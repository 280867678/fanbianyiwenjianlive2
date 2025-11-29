package p387l;

import java.io.EOFException;
import java.util.Arrays;

/* renamed from: l.ۧۖۢ  reason: contains not printable characters */
/* loaded from: mthook/hook.dex */
public final class C5480 implements AbstractC5474 {

    /* renamed from: ۗۦۚ  reason: not valid java name and contains not printable characters */
    private static final long f44802 = -65536;

    /* renamed from: ۟ۗ۠  reason: not valid java name and contains not printable characters */
    private static final int f44803 = 65536;

    /* renamed from: ۟ۜۛ  reason: not valid java name and contains not printable characters */
    private static final int f44804 = 16;

    /* renamed from: ۗۡۢ  reason: not valid java name and contains not printable characters */
    private AbstractC5466 f44805;

    /* renamed from: ۘ۠ۗ  reason: not valid java name and contains not printable characters */
    private boolean f44806;

    /* renamed from: ۙ۬۫  reason: not valid java name and contains not printable characters */
    private boolean f44807;

    /* renamed from: ۚۘۤ  reason: not valid java name and contains not printable characters */
    private byte[] f44808;

    /* renamed from: ۛۢۚ  reason: not valid java name and contains not printable characters */
    private long f44809;

    /* renamed from: ۠ۧۛ  reason: not valid java name and contains not printable characters */
    private long f44810;

    /* renamed from: ۢ۬ۛ  reason: not valid java name and contains not printable characters */
    private long f44811;

    /* renamed from: ۤ۟۠  reason: not valid java name and contains not printable characters */
    private long f44812;

    /* renamed from: ۥۖۨ  reason: contains not printable characters */
    private long f44813;

    /* renamed from: ۬ۛۡ  reason: not valid java name and contains not printable characters */
    private boolean f44814;

    public C5480(AbstractC5466 r1) {
        this.f44805 = r1;
        m42961();
    }

    /* renamed from: ۖ۠ۙ  reason: not valid java name and contains not printable characters */
    private int m42958(byte[] bArr, int i, int i2) {
        long j = this.f44809;
        long j2 = this.f44813;
        if (j >= j2) {
            if (this.f44806) {
                long j3 = this.f44812;
                if (j2 < j3) {
                    this.f44813 = j3;
                }
            }
            mo42923(this.f44809);
            if (this.f44809 == this.f44813) {
                this.f44813 = this.f44812;
            }
        }
        int min = Math.min(i2, (int) (this.f44813 - this.f44809));
        System.arraycopy(bArr, i, this.f44808, (int) (this.f44809 - this.f44811), min);
        this.f44809 += min;
        return min;
    }

    /* renamed from: ۛۜۤ  reason: not valid java name and contains not printable characters */
    private int m42959() {
        int length = this.f44808.length;
        boolean z = false;
        int i = 0;
        while (length > 0) {
            int i2 = this.f44805.mo42811(this.f44808, i, length);
            if (i2 < 0) {
                break;
            }
            i += i2;
            length -= i2;
        }
        if (i < this.f44808.length) {
            z = true;
        }
        this.f44806 = z;
        if (z) {
            byte[] bArr = this.f44808;
            Arrays.fill(bArr, i, bArr.length, (byte) -1);
        }
        this.f44810 += i;
        return i;
    }

    /* renamed from: ۛۡۚ  reason: not valid java name and contains not printable characters */
    private void m42960() {
        if (this.f44807) {
            long j = this.f44810;
            long j2 = this.f44811;
            if (j != j2) {
                this.f44805.mo42814(j2);
            }
            this.f44805.mo42812(this.f44808, 0, (int) (this.f44809 - this.f44811));
            this.f44810 = this.f44809;
            this.f44807 = false;
        }
    }

    /* renamed from: ۜۡۘ  reason: not valid java name and contains not printable characters */
    private void m42961() {
        this.f44814 = false;
        this.f44807 = false;
        this.f44813 = 0L;
        this.f44809 = 0L;
        this.f44811 = 0L;
        this.f44808 = new byte[65536];
        this.f44812 = 65536L;
        this.f44806 = false;
        this.f44810 = 0L;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        m42962();
        this.f44814 = true;
        this.f44805.close();
    }

    @Override // p387l.AbstractC5474
    /* renamed from: ۖۧۘ */
    public int mo42914() {
        long j = this.f44809;
        if (j >= this.f44813) {
            if (this.f44806) {
                return -1;
            }
            mo42923(j);
            if (this.f44809 == this.f44813) {
                return -1;
            }
        }
        byte[] bArr = this.f44808;
        long j2 = this.f44809;
        byte b = bArr[(int) (j2 - this.f44811)];
        this.f44809 = j2 + 1;
        return b & 255;
    }

    @Override // p387l.AbstractC5474
    /* renamed from: ۖۨۦ */
    public void mo42915(byte[] bArr) {
        m42963(bArr, 0, bArr.length);
    }

    @Override // p387l.AbstractC5474
    /* renamed from: ۖ۫۟ */
    public void mo42916(byte[] bArr) {
        mo42920(bArr, 0, bArr.length);
    }

    @Override // p387l.AbstractC5474
    /* renamed from: ۖ۫ۨ */
    public void mo42917(int i) {
        long j = this.f44809;
        long j2 = this.f44813;
        if (j >= j2) {
            if (!this.f44806 || j2 >= this.f44812) {
                mo42923(this.f44809);
                long j3 = this.f44809;
                long j4 = this.f44813;
                if (j3 == j4) {
                    this.f44813 = j4 + 1;
                }
            } else {
                this.f44813 = j2 + 1;
            }
        }
        byte[] bArr = this.f44808;
        long j5 = this.f44809;
        bArr[(int) (j5 - this.f44811)] = (byte) i;
        this.f44809 = j5 + 1;
        this.f44807 = true;
    }

    /* renamed from: ۗ۫ۧ  reason: not valid java name and contains not printable characters */
    public void m42962() {
        m42960();
    }

    @Override // p387l.AbstractC5474
    /* renamed from: ۙ۬ۢ */
    public boolean mo42918() {
        return this.f44814;
    }

    @Override // p387l.AbstractC5474
    /* renamed from: ۠ۖۧ */
    public long mo42919() {
        return this.f44809;
    }

    @Override // p387l.AbstractC5474
    /* renamed from: ۠ۚۗ */
    public void mo42920(byte[] bArr, int i, int i2) {
        while (i2 > 0) {
            int i3 = m42958(bArr, i, i2);
            i += i3;
            i2 -= i3;
            this.f44807 = true;
        }
    }

    /* renamed from: ۥۡۧ  reason: contains not printable characters */
    public void m42963(byte[] bArr, int i, int i2) {
        int i3 = 0;
        do {
            int i4 = mo42921(bArr, i + i3, i2 - i3);
            if (i4 >= 0) {
                i3 += i4;
            } else {
                throw new EOFException();
            }
        } while (i3 < i2);
    }

    @Override // p387l.AbstractC5474
    /* renamed from: ۦ۬ۖ */
    public int mo42921(byte[] bArr, int i, int i2) {
        long j = this.f44809;
        if (j >= this.f44813) {
            if (this.f44806) {
                return -1;
            }
            mo42923(j);
            if (this.f44809 == this.f44813) {
                return -1;
            }
        }
        int min = Math.min(i2, (int) (this.f44813 - this.f44809));
        System.arraycopy(this.f44808, (int) (this.f44809 - this.f44811), bArr, i, min);
        this.f44809 += min;
        return min;
    }

    @Override // p387l.AbstractC5474
    /* renamed from: ۧۙ۬ */
    public long mo42922() {
        return Math.max(this.f44809, this.f44805.mo42813());
    }

    @Override // p387l.AbstractC5474
    /* renamed from: ۫ۡۙ */
    public void mo42923(long j) {
        if (j >= this.f44813 || j < this.f44811) {
            m42960();
            this.f44811 = f44802 & j;
            long j2 = this.f44811;
            this.f44812 = this.f44808.length + j2;
            if (this.f44810 != j2) {
                this.f44805.mo42814(j2);
                this.f44810 = this.f44811;
            }
            this.f44813 = this.f44811 + m42959();
        } else if (j < this.f44809) {
            m42960();
        }
        this.f44809 = j;
    }
}
