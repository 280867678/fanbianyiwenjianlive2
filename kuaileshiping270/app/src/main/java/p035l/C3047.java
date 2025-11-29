package p035l;

import java.io.InputStream;

/* JADX WARN: Classes with same name are omitted:
  classes.dex
 */
/* renamed from: l.۟ۨ۬  reason: contains not printable characters */
/* loaded from: mthook/hook.dex */
public class C3047 extends InputStream {

    /* renamed from: ۘ۠ۤ  reason: not valid java name and contains not printable characters */
    private long f2207;

    /* renamed from: ۡۤ۠  reason: not valid java name and contains not printable characters */
    private long f2208;

    /* renamed from: ۬۠ۚ  reason: not valid java name and contains not printable characters */
    private final AbstractC3053 f2209;

    public C3047(AbstractC3053 r1, long j, long j2) {
        this.f2209 = r1;
        this.f2207 = j2;
        this.f2208 = j;
    }

    @Override // java.io.InputStream
    public int available() {
        return (int) (this.f2207 & 2147483647L);
    }

    @Override // java.io.InputStream
    public int read() {
        int i;
        long j = this.f2207;
        this.f2207 = j - 1;
        if (j <= 0) {
            return -1;
        }
        synchronized (this.f2209) {
            AbstractC3053 r1 = this.f2209;
            long j2 = this.f2208;
            this.f2208 = 1 + j2;
            r1.mo1228(j2);
            i = this.f2209.mo1219();
        }
        return i;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i, int i2) {
        int i3;
        long j = this.f2207;
        if (j <= 0) {
            return -1;
        }
        if (i2 <= 0) {
            return 0;
        }
        if (i2 > j) {
            i2 = (int) j;
        }
        synchronized (this.f2209) {
            this.f2209.mo1228(this.f2208);
            i3 = this.f2209.mo1226(bArr, i, i2);
        }
        if (i3 > 0) {
            long j2 = i3;
            this.f2208 += j2;
            this.f2207 -= j2;
        }
        return i3;
    }
}
