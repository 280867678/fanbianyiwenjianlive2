package e.a.u.a.d;

import e.a.n.c;
import java.io.IOException;
import java.io.InputStream;

/* compiled from: InputSubstream.java */
/* loaded from: classes.dex */
public final class f extends c {

    /* renamed from: c  reason: collision with root package name */
    public final long f7774c;

    /* renamed from: d  reason: collision with root package name */
    public final long f7775d;

    /* renamed from: e  reason: collision with root package name */
    public final boolean f7776e;

    /* renamed from: f  reason: collision with root package name */
    public long f7777f = 0;

    /* renamed from: b  reason: collision with root package name */
    public long f7773b = 0;

    public f(InputStream inputStream, long j, long j2, boolean z) {
        super(inputStream);
        this.f7775d = j2;
        this.f7774c = j;
        this.f7776e = z;
    }

    @Override // e.a.n.c, java.io.FilterInputStream, java.io.InputStream
    public int available() throws IOException {
        long j;
        long j2 = this.f7773b;
        long j3 = this.f7774c;
        if (j2 < j3) {
            j = this.f7775d;
        } else {
            j = (this.f7775d + j3) - j2;
        }
        return (int) Math.min(j, super.available());
    }

    @Override // e.a.n.c, java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.f7776e) {
            super.close();
        }
    }

    @Override // e.a.n.c, java.io.FilterInputStream, java.io.InputStream
    public synchronized void mark(int i2) {
        this.f7777f = this.f7773b;
        super.mark(i2);
    }

    @Override // e.a.n.c, java.io.FilterInputStream, java.io.InputStream
    public int read() throws IOException {
        byte[] bArr = new byte[1];
        int read = read(bArr, 0, 1);
        return read == -1 ? read : bArr[0];
    }

    @Override // e.a.n.c, java.io.FilterInputStream, java.io.InputStream
    public synchronized void reset() throws IOException {
        this.f7773b = this.f7777f;
        super.reset();
    }

    @Override // e.a.n.c, java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr, int i2, int i3) throws IOException {
        long j;
        long j2;
        while (true) {
            j = this.f7773b;
            j2 = this.f7774c;
            if (j >= j2) {
                break;
            }
            this.f7773b += super.skip(j2 - j);
        }
        long j3 = (this.f7775d + j2) - j;
        if (j3 <= 0) {
            return -1;
        }
        int read = super.read(bArr, i2, (int) Math.min(i3, j3));
        this.f7773b += read;
        return read;
    }
}
