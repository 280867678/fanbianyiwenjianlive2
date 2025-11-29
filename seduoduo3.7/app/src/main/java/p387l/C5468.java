package p387l;

import java.io.InputStream;

/* renamed from: l.۟ۨ۬  reason: contains not printable characters */
/* loaded from: mthook/hook.dex */
public class C5468 extends InputStream {

    /* renamed from: ۘ۠ۤ  reason: not valid java name and contains not printable characters */
    private long f44729;

    /* renamed from: ۡۤ۠  reason: not valid java name and contains not printable characters */
    private long f44730;

    /* renamed from: ۬۠ۚ  reason: not valid java name and contains not printable characters */
    private final AbstractC5474 f44731;

    public C5468(AbstractC5474 r1, long j, long j2) {
        this.f44731 = r1;
        this.f44729 = j2;
        this.f44730 = j;
    }

    @Override // java.io.InputStream
    public int available() {
        return (int) (this.f44729 & 2147483647L);
    }

    @Override // java.io.InputStream
    public int read() {
        int i;
        long j = this.f44729;
        this.f44729 = j - 1;
        if (j <= 0) {
            return -1;
        }
        synchronized (this.f44731) {
            AbstractC5474 r1 = this.f44731;
            long j2 = this.f44730;
            this.f44730 = 1 + j2;
            r1.mo42923(j2);
            i = this.f44731.mo42914();
        }
        return i;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i, int i2) {
        int i3;
        long j = this.f44729;
        if (j <= 0) {
            return -1;
        }
        if (i2 <= 0) {
            return 0;
        }
        if (i2 > j) {
            i2 = (int) j;
        }
        synchronized (this.f44731) {
            this.f44731.mo42923(this.f44730);
            i3 = this.f44731.mo42921(bArr, i, i2);
        }
        if (i3 > 0) {
            long j2 = i3;
            this.f44730 += j2;
            this.f44729 -= j2;
        }
        return i3;
    }
}
