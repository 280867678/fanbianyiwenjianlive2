package com.bumptech.glide.p241g;

import java.io.IOException;
import java.io.InputStream;
import java.util.Queue;

/* renamed from: com.bumptech.glide.g.d */
/* loaded from: classes.dex */
public class ExceptionCatchingInputStream extends InputStream {

    /* renamed from: a */
    private static final Queue<ExceptionCatchingInputStream> f13646a = C2726k.m11206a(0);

    /* renamed from: b */
    private InputStream f13647b;

    /* renamed from: c */
    private IOException f13648c;

    /* renamed from: a */
    public static ExceptionCatchingInputStream m11231a(InputStream inputStream) {
        ExceptionCatchingInputStream poll;
        synchronized (f13646a) {
            poll = f13646a.poll();
        }
        if (poll == null) {
            poll = new ExceptionCatchingInputStream();
        }
        poll.m11229b(inputStream);
        return poll;
    }

    ExceptionCatchingInputStream() {
    }

    /* renamed from: b */
    void m11229b(InputStream inputStream) {
        this.f13647b = inputStream;
    }

    @Override // java.io.InputStream
    public int available() throws IOException {
        return this.f13647b.available();
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f13647b.close();
    }

    @Override // java.io.InputStream
    public void mark(int i) {
        this.f13647b.mark(i);
    }

    @Override // java.io.InputStream
    public boolean markSupported() {
        return this.f13647b.markSupported();
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) {
        try {
            return this.f13647b.read(bArr);
        } catch (IOException e) {
            this.f13648c = e;
            return -1;
        }
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i, int i2) {
        try {
            return this.f13647b.read(bArr, i, i2);
        } catch (IOException e) {
            this.f13648c = e;
            return -1;
        }
    }

    @Override // java.io.InputStream
    public synchronized void reset() throws IOException {
        this.f13647b.reset();
    }

    @Override // java.io.InputStream
    public long skip(long j) {
        try {
            return this.f13647b.skip(j);
        } catch (IOException e) {
            this.f13648c = e;
            return 0L;
        }
    }

    @Override // java.io.InputStream
    public int read() {
        try {
            return this.f13647b.read();
        } catch (IOException e) {
            this.f13648c = e;
            return -1;
        }
    }

    /* renamed from: a */
    public IOException m11232a() {
        return this.f13648c;
    }

    /* renamed from: b */
    public void m11230b() {
        this.f13648c = null;
        this.f13647b = null;
        synchronized (f13646a) {
            f13646a.offer(this);
        }
    }
}
