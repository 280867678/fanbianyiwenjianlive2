package p035l;

import java.io.OutputStream;
import java.util.zip.CRC32;

/* JADX WARN: Classes with same name are omitted:
  classes.dex
 */
/* renamed from: l.ۨۨۤ  reason: contains not printable characters */
/* loaded from: mthook/hook.dex */
public class C3060 extends OutputStream {

    /* renamed from: ۢۨۧ  reason: not valid java name and contains not printable characters */
    private OutputStream f2295;

    /* renamed from: ۡۢۤ  reason: not valid java name and contains not printable characters */
    private CRC32 f2294 = new CRC32();

    /* renamed from: ۗۘۢ  reason: not valid java name and contains not printable characters */
    private int f2293 = 0;

    public C3060(OutputStream outputStream) {
        this.f2295 = outputStream;
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f2295.close();
    }

    @Override // java.io.OutputStream
    public void write(int i) {
        this.f2295.write(i);
        this.f2294.update(i);
        this.f2293++;
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i, int i2) {
        this.f2295.write(bArr, i, i2);
        this.f2294.update(bArr, i, i2);
        this.f2293 += i2;
    }

    /* renamed from: ۗۤۛ  reason: not valid java name and contains not printable characters */
    public int m1269() {
        return (int) this.f2294.getValue();
    }

    /* renamed from: ۜۛۘ  reason: not valid java name and contains not printable characters */
    public int m1270() {
        return this.f2293;
    }
}
