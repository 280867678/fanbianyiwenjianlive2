package tencent.p118d3;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayDeque;
import java.util.Queue;

/* renamed from: tencent.d3.d */
/* loaded from: classes.dex */
public final class ExceptionPassthroughInputStream extends InputStream {

    /* renamed from: c */
    public static final Queue<ExceptionPassthroughInputStream> f7196c = new ArrayDeque(0);

    /* renamed from: a */
    public InputStream f7197a;

    /* renamed from: b */
    public IOException f7198b;

    static {
        char[] cArr = C1479j.f7212a;
    }

    @Override // java.io.InputStream
    public int available() {
        return this.f7197a.available();
    }

    /* renamed from: b */
    public void m9263b() {
        this.f7198b = null;
        this.f7197a = null;
        Queue<ExceptionPassthroughInputStream> queue = f7196c;
        synchronized (queue) {
            queue.offer(this);
        }
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f7197a.close();
    }

    @Override // java.io.InputStream
    public void mark(int i) {
        this.f7197a.mark(i);
    }

    @Override // java.io.InputStream
    public boolean markSupported() {
        return this.f7197a.markSupported();
    }

    @Override // java.io.InputStream
    public int read() {
        try {
            return this.f7197a.read();
        } catch (IOException e) {
            this.f7198b = e;
            throw e;
        }
    }

    @Override // java.io.InputStream
    public synchronized void reset() {
        this.f7197a.reset();
    }

    @Override // java.io.InputStream
    public long skip(long j) {
        try {
            return this.f7197a.skip(j);
        } catch (IOException e) {
            this.f7198b = e;
            throw e;
        }
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) {
        try {
            return this.f7197a.read(bArr);
        } catch (IOException e) {
            this.f7198b = e;
            throw e;
        }
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i, int i2) {
        try {
            return this.f7197a.read(bArr, i, i2);
        } catch (IOException e) {
            this.f7198b = e;
            throw e;
        }
    }
}
