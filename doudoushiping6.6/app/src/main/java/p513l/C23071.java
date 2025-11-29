package p513l;

import java.io.OutputStream;

/* renamed from: l.۫ۧۗ  reason: contains not printable characters */
/* loaded from: mthook/hook.dex */
public class C23071 extends OutputStream {

    /* renamed from: ۦ۟ۨ  reason: contains not printable characters */
    private int f69918 = 0;

    /* renamed from: ۨۙۢ  reason: not valid java name and contains not printable characters */
    private final AbstractC23063 f69919;

    public C23071(AbstractC23063 r2) {
        this.f69919 = r2;
    }

    @Override // java.io.OutputStream
    public void write(int i) {
        this.f69919.mo73722(i);
        this.f69918++;
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i, int i2) {
        if (i2 > 0) {
            this.f69919.mo73725(bArr, i, i2);
            this.f69918 += i2;
        }
    }

    /* renamed from: ۡ۟ۛ  reason: not valid java name and contains not printable characters */
    public int m73771() {
        return this.f69918;
    }
}
