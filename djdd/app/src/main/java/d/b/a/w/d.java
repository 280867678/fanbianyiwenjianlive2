package d.b.a.w;

import a.b.a.g0;
import a.b.a.h0;
import java.io.IOException;
import java.io.InputStream;
import java.util.Queue;

/* compiled from: ExceptionCatchingInputStream.java */
/* loaded from: classes.dex */
public class d extends InputStream {

    /* renamed from: c  reason: collision with root package name */
    private static final Queue<d> f7268c = l.a(0);

    /* renamed from: a  reason: collision with root package name */
    private InputStream f7269a;

    /* renamed from: b  reason: collision with root package name */
    private IOException f7270b;

    d() {
    }

    static void B() {
        while (!f7268c.isEmpty()) {
            f7268c.remove();
        }
    }

    @g0
    public static d b(@g0 InputStream inputStream) {
        d poll;
        synchronized (f7268c) {
            poll = f7268c.poll();
        }
        if (poll == null) {
            poll = new d();
        }
        poll.a(inputStream);
        return poll;
    }

    public void A() {
        this.f7270b = null;
        this.f7269a = null;
        synchronized (f7268c) {
            f7268c.offer(this);
        }
    }

    void a(@g0 InputStream inputStream) {
        this.f7269a = inputStream;
    }

    @Override // java.io.InputStream
    public int available() throws IOException {
        return this.f7269a.available();
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f7269a.close();
    }

    @Override // java.io.InputStream
    public void mark(int i2) {
        this.f7269a.mark(i2);
    }

    @Override // java.io.InputStream
    public boolean markSupported() {
        return this.f7269a.markSupported();
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) {
        try {
            return this.f7269a.read(bArr);
        } catch (IOException e2) {
            this.f7270b = e2;
            return -1;
        }
    }

    @Override // java.io.InputStream
    public synchronized void reset() throws IOException {
        this.f7269a.reset();
    }

    @Override // java.io.InputStream
    public long skip(long j2) {
        try {
            return this.f7269a.skip(j2);
        } catch (IOException e2) {
            this.f7270b = e2;
            return 0L;
        }
    }

    @h0
    public IOException z() {
        return this.f7270b;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i2, int i3) {
        try {
            return this.f7269a.read(bArr, i2, i3);
        } catch (IOException e2) {
            this.f7270b = e2;
            return -1;
        }
    }

    @Override // java.io.InputStream
    public int read() {
        try {
            return this.f7269a.read();
        } catch (IOException e2) {
            this.f7270b = e2;
            return -1;
        }
    }
}
