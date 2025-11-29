package p035l;

import java.io.File;
import java.io.RandomAccessFile;

/* JADX WARN: Classes with same name are omitted:
  classes.dex
 */
/* renamed from: l.ۦ۬ۧ  reason: contains not printable characters */
/* loaded from: mthook/hook.dex */
public class C3058 implements AbstractC3045 {

    /* renamed from: ۦۤۚ  reason: contains not printable characters */
    private final RandomAccessFile f2279;

    public C3058(File file, String str) {
        this.f2279 = new RandomAccessFile(file, str);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f2279.close();
    }

    @Override // p035l.AbstractC3045
    /* renamed from: ۗۡۨ */
    public int mo1116(byte[] bArr, int i, int i2) {
        return this.f2279.read(bArr, i, i2);
    }

    @Override // p035l.AbstractC3045
    /* renamed from: ۜۖ۠ */
    public void mo1117(byte[] bArr, int i, int i2) {
        this.f2279.write(bArr, i, i2);
    }

    @Override // p035l.AbstractC3045
    /* renamed from: ۟۫ۗ */
    public long mo1118() {
        return this.f2279.length();
    }

    @Override // p035l.AbstractC3045
    /* renamed from: ۢۚ۟ */
    public void mo1119(long j) {
        this.f2279.seek(j);
    }
}
