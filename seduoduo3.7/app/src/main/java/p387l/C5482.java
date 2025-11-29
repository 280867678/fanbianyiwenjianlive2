package p387l;

import java.io.OutputStream;

/* renamed from: l.۫ۧۗ  reason: contains not printable characters */
/* loaded from: mthook/hook.dex */
public class C5482 extends OutputStream {

    /* renamed from: ۦ۟ۨ  reason: contains not printable characters */
    private int f44818 = 0;

    /* renamed from: ۨۙۢ  reason: not valid java name and contains not printable characters */
    private final AbstractC5474 f44819;

    public C5482(AbstractC5474 r2) {
        this.f44819 = r2;
    }

    @Override // java.io.OutputStream
    public void write(int i) {
        this.f44819.mo42917(i);
        this.f44818++;
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i, int i2) {
        if (i2 > 0) {
            this.f44819.mo42920(bArr, i, i2);
            this.f44818 += i2;
        }
    }

    /* renamed from: ۡ۟ۛ  reason: not valid java name and contains not printable characters */
    public int m42966() {
        return this.f44818;
    }
}
