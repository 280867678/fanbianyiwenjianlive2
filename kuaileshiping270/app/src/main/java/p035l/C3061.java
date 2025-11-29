package p035l;

import java.io.OutputStream;

/* JADX WARN: Classes with same name are omitted:
  classes.dex
 */
/* renamed from: l.۫ۧۗ  reason: contains not printable characters */
/* loaded from: mthook/hook.dex */
public class C3061 extends OutputStream {

    /* renamed from: ۦ۟ۨ  reason: contains not printable characters */
    private int f2296 = 0;

    /* renamed from: ۨۙۢ  reason: not valid java name and contains not printable characters */
    private final AbstractC3053 f2297;

    public C3061(AbstractC3053 r2) {
        this.f2297 = r2;
    }

    @Override // java.io.OutputStream
    public void write(int i) {
        this.f2297.mo1222(i);
        this.f2296++;
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i, int i2) {
        if (i2 > 0) {
            this.f2297.mo1225(bArr, i, i2);
            this.f2296 += i2;
        }
    }

    /* renamed from: ۡ۟ۛ  reason: not valid java name and contains not printable characters */
    public int m1271() {
        return this.f2296;
    }
}
