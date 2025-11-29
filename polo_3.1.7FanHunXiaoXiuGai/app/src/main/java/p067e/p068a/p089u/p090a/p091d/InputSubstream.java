package p067e.p068a.p089u.p090a.p091d;

import java.io.IOException;
import java.io.InputStream;
import p067e.p068a.p073n.SdkFilterInputStream;

/* renamed from: e.a.u.a.d.f */
/* loaded from: classes.dex */
public final class InputSubstream extends SdkFilterInputStream {

    /* renamed from: c */
    public final long f12016c;

    /* renamed from: d */
    public final long f12017d;

    /* renamed from: e */
    public final boolean f12018e;

    /* renamed from: f */
    public long f12019f = 0;

    /* renamed from: b */
    public long f12015b = 0;

    public InputSubstream(InputStream inputStream, long j, long j2, boolean z) {
        super(inputStream);
        this.f12017d = j2;
        this.f12016c = j;
        this.f12018e = z;
    }

    @Override // p067e.p068a.p073n.SdkFilterInputStream, java.io.FilterInputStream, java.io.InputStream
    public int available() throws IOException {
        long j;
        long j2 = this.f12015b;
        long j3 = this.f12016c;
        if (j2 < j3) {
            j = this.f12017d;
        } else {
            j = (this.f12017d + j3) - j2;
        }
        return (int) Math.min(j, super.available());
    }

    @Override // p067e.p068a.p073n.SdkFilterInputStream, java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.f12018e) {
            super.close();
        }
    }

    @Override // p067e.p068a.p073n.SdkFilterInputStream, java.io.FilterInputStream, java.io.InputStream
    public synchronized void mark(int i) {
        this.f12019f = this.f12015b;
        super.mark(i);
    }

    @Override // p067e.p068a.p073n.SdkFilterInputStream, java.io.FilterInputStream, java.io.InputStream
    public int read() throws IOException {
        byte[] bArr = new byte[1];
        int read = read(bArr, 0, 1);
        return read == -1 ? read : bArr[0];
    }

    @Override // p067e.p068a.p073n.SdkFilterInputStream, java.io.FilterInputStream, java.io.InputStream
    public synchronized void reset() throws IOException {
        this.f12015b = this.f12019f;
        super.reset();
    }

    @Override // p067e.p068a.p073n.SdkFilterInputStream, java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr, int i, int i2) throws IOException {
        long j;
        long j2;
        while (true) {
            j = this.f12015b;
            j2 = this.f12016c;
            if (j >= j2) {
                break;
            }
            this.f12015b += super.skip(j2 - j);
        }
        long j3 = (this.f12017d + j2) - j;
        if (j3 <= 0) {
            return -1;
        }
        int read = super.read(bArr, i, (int) Math.min(i2, j3));
        this.f12015b += read;
        return read;
    }
}
