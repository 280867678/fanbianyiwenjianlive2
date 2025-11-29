package p513l;

import java.io.OutputStream;
import java.util.zip.CRC32;

/* renamed from: l.ۨۨۤ  reason: contains not printable characters */
/* loaded from: mthook/hook.dex */
public class C23070 extends OutputStream {

    /* renamed from: ۢۨۧ  reason: not valid java name and contains not printable characters */
    private OutputStream f69917;

    /* renamed from: ۡۢۤ  reason: not valid java name and contains not printable characters */
    private CRC32 f69916 = new CRC32();

    /* renamed from: ۗۘۢ  reason: not valid java name and contains not printable characters */
    private int f69915 = 0;

    public C23070(OutputStream outputStream) {
        this.f69917 = outputStream;
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f69917.close();
    }

    @Override // java.io.OutputStream
    public void write(int i) {
        this.f69917.write(i);
        this.f69916.update(i);
        this.f69915++;
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i, int i2) {
        this.f69917.write(bArr, i, i2);
        this.f69916.update(bArr, i, i2);
        this.f69915 += i2;
    }

    /* renamed from: ۗۤۛ  reason: not valid java name and contains not printable characters */
    public int m73769() {
        return (int) this.f69916.getValue();
    }

    /* renamed from: ۜۛۘ  reason: not valid java name and contains not printable characters */
    public int m73770() {
        return this.f69915;
    }
}
