package p513l;

import java.io.File;
import java.io.RandomAccessFile;

/* renamed from: l.ۦ۬ۧ  reason: contains not printable characters */
/* loaded from: mthook/hook.dex */
public class C23068 implements AbstractC23055 {

    /* renamed from: ۦۤۚ  reason: contains not printable characters */
    private final RandomAccessFile f69901;

    public C23068(File file, String str) {
        this.f69901 = new RandomAccessFile(file, str);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f69901.close();
    }

    @Override // p513l.AbstractC23055
    /* renamed from: ۗۡۨ */
    public int mo73616(byte[] bArr, int i, int i2) {
        return this.f69901.read(bArr, i, i2);
    }

    @Override // p513l.AbstractC23055
    /* renamed from: ۜۖ۠ */
    public void mo73617(byte[] bArr, int i, int i2) {
        this.f69901.write(bArr, i, i2);
    }

    @Override // p513l.AbstractC23055
    /* renamed from: ۟۫ۗ */
    public long mo73618() {
        return this.f69901.length();
    }

    @Override // p513l.AbstractC23055
    /* renamed from: ۢۚ۟ */
    public void mo73619(long j) {
        this.f69901.seek(j);
    }
}
