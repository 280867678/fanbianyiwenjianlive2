package p513l;

import java.io.EOFException;
import java.util.Arrays;

/* renamed from: l.ۧۖۢ  reason: contains not printable characters */
/* loaded from: mthook/hook.dex */
public final class C23069 implements AbstractC23063 {

    /* renamed from: ۗۦۚ  reason: not valid java name and contains not printable characters */
    private static final long f69902 = -65536;

    /* renamed from: ۟ۗ۠  reason: not valid java name and contains not printable characters */
    private static final int f69903 = 65536;

    /* renamed from: ۟ۜۛ  reason: not valid java name and contains not printable characters */
    private static final int f69904 = 16;

    /* renamed from: ۗۡۢ  reason: not valid java name and contains not printable characters */
    private AbstractC23055 f69905;

    /* renamed from: ۘ۠ۗ  reason: not valid java name and contains not printable characters */
    private boolean f69906;

    /* renamed from: ۙ۬۫  reason: not valid java name and contains not printable characters */
    private boolean f69907;

    /* renamed from: ۚۘۤ  reason: not valid java name and contains not printable characters */
    private byte[] f69908;

    /* renamed from: ۛۢۚ  reason: not valid java name and contains not printable characters */
    private long f69909;

    /* renamed from: ۠ۧۛ  reason: not valid java name and contains not printable characters */
    private long f69910;

    /* renamed from: ۢ۬ۛ  reason: not valid java name and contains not printable characters */
    private long f69911;

    /* renamed from: ۤ۟۠  reason: not valid java name and contains not printable characters */
    private long f69912;

    /* renamed from: ۥۖۨ  reason: contains not printable characters */
    private long f69913;

    /* renamed from: ۬ۛۡ  reason: not valid java name and contains not printable characters */
    private boolean f69914;

    public C23069(AbstractC23055 r1) {
        this.f69905 = r1;
        m73766();
    }

    /* renamed from: ۖ۠ۙ  reason: not valid java name and contains not printable characters */
    private int m73763(byte[] bArr, int i, int i2) {
        long j = this.f69909;
        long j2 = this.f69913;
        if (j >= j2) {
            if (this.f69906) {
                long j3 = this.f69912;
                if (j2 < j3) {
                    this.f69913 = j3;
                }
            }
            mo73728(this.f69909);
            if (this.f69909 == this.f69913) {
                this.f69913 = this.f69912;
            }
        }
        int min = Math.min(i2, (int) (this.f69913 - this.f69909));
        System.arraycopy(bArr, i, this.f69908, (int) (this.f69909 - this.f69911), min);
        this.f69909 += min;
        return min;
    }

    /* renamed from: ۛۜۤ  reason: not valid java name and contains not printable characters */
    private int m73764() {
        int length = this.f69908.length;
        boolean z = false;
        int i = 0;
        while (length > 0) {
            int i2 = this.f69905.mo73616(this.f69908, i, length);
            if (i2 < 0) {
                break;
            }
            i += i2;
            length -= i2;
        }
        if (i < this.f69908.length) {
            z = true;
        }
        this.f69906 = z;
        if (z) {
            byte[] bArr = this.f69908;
            Arrays.fill(bArr, i, bArr.length, (byte) -1);
        }
        this.f69910 += i;
        return i;
    }

    /* renamed from: ۛۡۚ  reason: not valid java name and contains not printable characters */
    private void m73765() {
        if (this.f69907) {
            long j = this.f69910;
            long j2 = this.f69911;
            if (j != j2) {
                this.f69905.mo73619(j2);
            }
            this.f69905.mo73617(this.f69908, 0, (int) (this.f69909 - this.f69911));
            this.f69910 = this.f69909;
            this.f69907 = false;
        }
    }

    /* renamed from: ۜۡۘ  reason: not valid java name and contains not printable characters */
    private void m73766() {
        this.f69914 = false;
        this.f69907 = false;
        this.f69913 = 0L;
        this.f69909 = 0L;
        this.f69911 = 0L;
        this.f69908 = new byte[65536];
        this.f69912 = 65536L;
        this.f69906 = false;
        this.f69910 = 0L;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        m73767();
        this.f69914 = true;
        this.f69905.close();
    }

    @Override // p513l.AbstractC23063
    /* renamed from: ۖۧۘ */
    public int mo73719() {
        long j = this.f69909;
        if (j >= this.f69913) {
            if (this.f69906) {
                return -1;
            }
            mo73728(j);
            if (this.f69909 == this.f69913) {
                return -1;
            }
        }
        byte[] bArr = this.f69908;
        long j2 = this.f69909;
        byte b = bArr[(int) (j2 - this.f69911)];
        this.f69909 = j2 + 1;
        return b & 255;
    }

    @Override // p513l.AbstractC23063
    /* renamed from: ۖۨۦ */
    public void mo73720(byte[] bArr) {
        m73768(bArr, 0, bArr.length);
    }

    @Override // p513l.AbstractC23063
    /* renamed from: ۖ۫۟ */
    public void mo73721(byte[] bArr) {
        mo73725(bArr, 0, bArr.length);
    }

    @Override // p513l.AbstractC23063
    /* renamed from: ۖ۫ۨ */
    public void mo73722(int i) {
        long j = this.f69909;
        long j2 = this.f69913;
        if (j >= j2) {
            if (!this.f69906 || j2 >= this.f69912) {
                mo73728(this.f69909);
                long j3 = this.f69909;
                long j4 = this.f69913;
                if (j3 == j4) {
                    this.f69913 = j4 + 1;
                }
            } else {
                this.f69913 = j2 + 1;
            }
        }
        byte[] bArr = this.f69908;
        long j5 = this.f69909;
        bArr[(int) (j5 - this.f69911)] = (byte) i;
        this.f69909 = j5 + 1;
        this.f69907 = true;
    }

    /* renamed from: ۗ۫ۧ  reason: not valid java name and contains not printable characters */
    public void m73767() {
        m73765();
    }

    @Override // p513l.AbstractC23063
    /* renamed from: ۙ۬ۢ */
    public boolean mo73723() {
        return this.f69914;
    }

    @Override // p513l.AbstractC23063
    /* renamed from: ۠ۖۧ */
    public long mo73724() {
        return this.f69909;
    }

    @Override // p513l.AbstractC23063
    /* renamed from: ۠ۚۗ */
    public void mo73725(byte[] bArr, int i, int i2) {
        while (i2 > 0) {
            int i3 = m73763(bArr, i, i2);
            i += i3;
            i2 -= i3;
            this.f69907 = true;
        }
    }

    /* renamed from: ۥۡۧ  reason: contains not printable characters */
    public void m73768(byte[] bArr, int i, int i2) {
        int i3 = 0;
        do {
            int i4 = mo73726(bArr, i + i3, i2 - i3);
            if (i4 >= 0) {
                i3 += i4;
            } else {
                throw new EOFException();
            }
        } while (i3 < i2);
    }

    @Override // p513l.AbstractC23063
    /* renamed from: ۦ۬ۖ */
    public int mo73726(byte[] bArr, int i, int i2) {
        long j = this.f69909;
        if (j >= this.f69913) {
            if (this.f69906) {
                return -1;
            }
            mo73728(j);
            if (this.f69909 == this.f69913) {
                return -1;
            }
        }
        int min = Math.min(i2, (int) (this.f69913 - this.f69909));
        System.arraycopy(this.f69908, (int) (this.f69909 - this.f69911), bArr, i, min);
        this.f69909 += min;
        return min;
    }

    @Override // p513l.AbstractC23063
    /* renamed from: ۧۙ۬ */
    public long mo73727() {
        return Math.max(this.f69909, this.f69905.mo73618());
    }

    @Override // p513l.AbstractC23063
    /* renamed from: ۫ۡۙ */
    public void mo73728(long j) {
        if (j >= this.f69913 || j < this.f69911) {
            m73765();
            this.f69911 = f69902 & j;
            long j2 = this.f69911;
            this.f69912 = this.f69908.length + j2;
            if (this.f69910 != j2) {
                this.f69905.mo73619(j2);
                this.f69910 = this.f69911;
            }
            this.f69913 = this.f69911 + m73764();
        } else if (j < this.f69909) {
            m73765();
        }
        this.f69909 = j;
    }
}
