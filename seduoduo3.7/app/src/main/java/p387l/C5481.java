package p387l;

import java.io.OutputStream;
import java.util.zip.CRC32;

/* renamed from: l.ۨۨۤ  reason: contains not printable characters */
/* loaded from: mthook/hook.dex */
public class C5481 extends OutputStream {

    /* renamed from: ۢۨۧ  reason: not valid java name and contains not printable characters */
    private OutputStream f44817;

    /* renamed from: ۡۢۤ  reason: not valid java name and contains not printable characters */
    private CRC32 f44816 = new CRC32();

    /* renamed from: ۗۘۢ  reason: not valid java name and contains not printable characters */
    private int f44815 = 0;

    public C5481(OutputStream outputStream) {
        this.f44817 = outputStream;
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f44817.close();
    }

    @Override // java.io.OutputStream
    public void write(int i) {
        this.f44817.write(i);
        this.f44816.update(i);
        this.f44815++;
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i, int i2) {
        this.f44817.write(bArr, i, i2);
        this.f44816.update(bArr, i, i2);
        this.f44815 += i2;
    }

    /* renamed from: ۗۤۛ  reason: not valid java name and contains not printable characters */
    public int m42964() {
        return (int) this.f44816.getValue();
    }

    /* renamed from: ۜۛۘ  reason: not valid java name and contains not printable characters */
    public int m42965() {
        return this.f44815;
    }
}
