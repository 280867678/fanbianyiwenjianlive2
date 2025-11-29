package p513l;

import java.io.InputStream;

/* renamed from: l.۟ۨ۬  reason: contains not printable characters */
/* loaded from: mthook/hook.dex */
public class C23057 extends InputStream {

    /* renamed from: ۘ۠ۤ  reason: not valid java name and contains not printable characters */
    private long f69829;

    /* renamed from: ۡۤ۠  reason: not valid java name and contains not printable characters */
    private long f69830;

    /* renamed from: ۬۠ۚ  reason: not valid java name and contains not printable characters */
    private final AbstractC23063 f69831;

    public C23057(AbstractC23063 r1, long j, long j2) {
        this.f69831 = r1;
        this.f69829 = j2;
        this.f69830 = j;
    }

    @Override // java.io.InputStream
    public int available() {
        return (int) (this.f69829 & 2147483647L);
    }

    @Override // java.io.InputStream
    public int read() {
        int i;
        long j = this.f69829;
        this.f69829 = j - 1;
        if (j <= 0) {
            return -1;
        }
        synchronized (this.f69831) {
            AbstractC23063 r1 = this.f69831;
            long j2 = this.f69830;
            this.f69830 = 1 + j2;
            r1.mo73728(j2);
            i = this.f69831.mo73719();
        }
        return i;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i, int i2) {
        int i3;
        long j = this.f69829;
        if (j <= 0) {
            return -1;
        }
        if (i2 <= 0) {
            return 0;
        }
        if (i2 > j) {
            i2 = (int) j;
        }
        synchronized (this.f69831) {
            this.f69831.mo73728(this.f69830);
            i3 = this.f69831.mo73726(bArr, i, i2);
        }
        if (i3 > 0) {
            long j2 = i3;
            this.f69830 += j2;
            this.f69829 -= j2;
        }
        return i3;
    }
}
