package p387l;

import java.io.File;
import java.io.RandomAccessFile;

/* renamed from: l.ۦ۬ۧ  reason: contains not printable characters */
/* loaded from: mthook/hook.dex */
public class C5479 implements AbstractC5466 {

    /* renamed from: ۦۤۚ  reason: contains not printable characters */
    private final RandomAccessFile f44801;

    public C5479(File file, String str) {
        this.f44801 = new RandomAccessFile(file, str);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f44801.close();
    }

    @Override // p387l.AbstractC5466
    /* renamed from: ۗۡۨ */
    public int mo42811(byte[] bArr, int i, int i2) {
        return this.f44801.read(bArr, i, i2);
    }

    @Override // p387l.AbstractC5466
    /* renamed from: ۜۖ۠ */
    public void mo42812(byte[] bArr, int i, int i2) {
        this.f44801.write(bArr, i, i2);
    }

    @Override // p387l.AbstractC5466
    /* renamed from: ۟۫ۗ */
    public long mo42813() {
        return this.f44801.length();
    }

    @Override // p387l.AbstractC5466
    /* renamed from: ۢۚ۟ */
    public void mo42814(long j) {
        this.f44801.seek(j);
    }
}
