package tencent.p118d3;

import java.io.FilterInputStream;
import java.io.InputStream;

/* renamed from: tencent.d3.h */
/* loaded from: classes.dex */
public class MarkEnforcingInputStream extends FilterInputStream {

    /* renamed from: a */
    public int f7208a = Integer.MIN_VALUE;

    public MarkEnforcingInputStream(InputStream inputStream) {
        super(inputStream);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int available() {
        int i = this.f7208a;
        if (i == Integer.MIN_VALUE) {
            return super.available();
        }
        return Math.min(i, super.available());
    }

    /* renamed from: b */
    public final long m9258b(long j) {
        int i = this.f7208a;
        if (i == 0) {
            return -1L;
        }
        return (i == Integer.MIN_VALUE || j <= ((long) i)) ? j : i;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized void mark(int i) {
        super.mark(i);
        this.f7208a = i;
    }

    /* renamed from: q */
    public final void m9257q(long j) {
        int i = this.f7208a;
        if (i != Integer.MIN_VALUE && j != -1) {
            this.f7208a = (int) (i - j);
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read() {
        if (m9258b(1L) == -1) {
            return -1;
        }
        int read = super.read();
        m9257q(1L);
        return read;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized void reset() {
        super.reset();
        this.f7208a = Integer.MIN_VALUE;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public long skip(long j) {
        long b = m9258b(j);
        if (b == -1) {
            return 0L;
        }
        long skip = super.skip(b);
        m9257q(skip);
        return skip;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr, int i, int i2) {
        int b = (int) m9258b(i2);
        if (b == -1) {
            return -1;
        }
        int read = super.read(bArr, i, b);
        m9257q(read);
        return read;
    }
}
