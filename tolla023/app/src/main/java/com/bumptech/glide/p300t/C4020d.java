package com.bumptech.glide.p300t;

import java.io.IOException;
import java.io.InputStream;
import java.util.Queue;

/* renamed from: com.bumptech.glide.t.d */
/* loaded from: classes.dex */
public final class C4020d extends InputStream {

    /* renamed from: a */
    private static final Queue<C4020d> f15132a = C4030k.m13865f(0);

    /* renamed from: b */
    private InputStream f15133b;

    /* renamed from: c */
    private IOException f15134c;

    C4020d() {
    }

    /* renamed from: d */
    public static C4020d m13893d(InputStream inputStream) {
        C4020d poll;
        Queue<C4020d> queue = f15132a;
        synchronized (queue) {
            poll = queue.poll();
        }
        if (poll == null) {
            poll = new C4020d();
        }
        poll.m13895D(inputStream);
        return poll;
    }

    /* renamed from: D */
    void m13895D(InputStream inputStream) {
        this.f15133b = inputStream;
    }

    @Override // java.io.InputStream
    public int available() {
        return this.f15133b.available();
    }

    /* renamed from: b */
    public IOException m13894b() {
        return this.f15134c;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f15133b.close();
    }

    @Override // java.io.InputStream
    public void mark(int i) {
        this.f15133b.mark(i);
    }

    @Override // java.io.InputStream
    public boolean markSupported() {
        return this.f15133b.markSupported();
    }

    /* renamed from: n */
    public void m13892n() {
        this.f15134c = null;
        this.f15133b = null;
        Queue<C4020d> queue = f15132a;
        synchronized (queue) {
            queue.offer(this);
        }
    }

    @Override // java.io.InputStream
    public int read() {
        try {
            return this.f15133b.read();
        } catch (IOException e) {
            this.f15134c = e;
            throw e;
        }
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) {
        try {
            return this.f15133b.read(bArr);
        } catch (IOException e) {
            this.f15134c = e;
            throw e;
        }
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i, int i2) {
        try {
            return this.f15133b.read(bArr, i, i2);
        } catch (IOException e) {
            this.f15134c = e;
            throw e;
        }
    }

    @Override // java.io.InputStream
    public synchronized void reset() {
        this.f15133b.reset();
    }

    @Override // java.io.InputStream
    public long skip(long j) {
        try {
            return this.f15133b.skip(j);
        } catch (IOException e) {
            this.f15134c = e;
            throw e;
        }
    }
}
