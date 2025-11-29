package d.b.a.w;

import a.b.a.g0;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* compiled from: MarkEnforcingInputStream.java */
/* loaded from: classes.dex */
public class h extends FilterInputStream {

    /* renamed from: b  reason: collision with root package name */
    private static final int f7277b = Integer.MIN_VALUE;

    /* renamed from: c  reason: collision with root package name */
    private static final int f7278c = -1;

    /* renamed from: a  reason: collision with root package name */
    private int f7279a = Integer.MIN_VALUE;

    public h(@g0 InputStream inputStream) {
        super(inputStream);
    }

    private long j(long j2) {
        int i2 = this.f7279a;
        if (i2 == 0) {
            return -1L;
        }
        return (i2 == Integer.MIN_VALUE || j2 <= ((long) i2)) ? j2 : i2;
    }

    private void k(long j2) {
        int i2 = this.f7279a;
        if (i2 != Integer.MIN_VALUE && j2 != -1) {
            this.f7279a = (int) (i2 - j2);
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int available() throws IOException {
        int i2 = this.f7279a;
        return i2 == Integer.MIN_VALUE ? super.available() : Math.min(i2, super.available());
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized void mark(int i2) {
        super.mark(i2);
        this.f7279a = i2;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read() throws IOException {
        if (j(1L) == -1) {
            return -1;
        }
        int read = super.read();
        k(1L);
        return read;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized void reset() throws IOException {
        super.reset();
        this.f7279a = Integer.MIN_VALUE;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public long skip(long j2) throws IOException {
        long j3 = j(j2);
        if (j3 == -1) {
            return 0L;
        }
        long skip = super.skip(j3);
        k(skip);
        return skip;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(@g0 byte[] bArr, int i2, int i3) throws IOException {
        int j2 = (int) j(i3);
        if (j2 == -1) {
            return -1;
        }
        int read = super.read(bArr, i2, j2);
        k(read);
        return read;
    }
}
