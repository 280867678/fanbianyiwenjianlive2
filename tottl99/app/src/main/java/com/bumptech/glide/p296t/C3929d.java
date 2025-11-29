package com.bumptech.glide.p296t;

import java.io.IOException;
import java.io.InputStream;
import java.util.Queue;

/* renamed from: com.bumptech.glide.t.d */
/* loaded from: classes.dex */
public final class C3929d extends InputStream {

    /* renamed from: a */
    private static final Queue<C3929d> f14953a = C3939k.m17446f(0);

    /* renamed from: b */
    private InputStream f14954b;

    /* renamed from: c */
    private IOException f14955c;

    C3929d() {
    }

    /* renamed from: d */
    public static C3929d m17416d(InputStream inputStream) {
        C3929d poll;
        Queue<C3929d> queue = f14953a;
        synchronized (queue) {
            poll = queue.poll();
        }
        if (poll == null) {
            poll = new C3929d();
        }
        poll.mo13712B(inputStream);
        return poll;
    }

    /* renamed from: B */
    void mo13712B(InputStream inputStream) {
        this.f14954b = inputStream;
    }

    @Override // java.io.InputStream
    public int available() {
        return this.f14954b.available();
    }

    /* renamed from: b */
    public IOException mo13714b() {
        return this.f14955c;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f14954b.close();
    }

    /* renamed from: l */
    public void mo13716l() {
        this.f14955c = null;
        this.f14954b = null;
        Queue<C3929d> queue = f14953a;
        synchronized (queue) {
            queue.offer(this);
        }
    }

    @Override // java.io.InputStream
    public void mark(int i) {
        this.f14954b.mark(i);
    }

    @Override // java.io.InputStream
    public boolean markSupported() {
        return this.f14954b.markSupported();
    }

    @Override // java.io.InputStream
    public int read() {
        try {
            return this.f14954b.read();
        } catch (IOException e) {
            this.f14955c = e;
            throw e;
        }
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) {
        try {
            return this.f14954b.read(bArr);
        } catch (IOException e) {
            this.f14955c = e;
            throw e;
        }
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i, int i2) {
        try {
            return this.f14954b.read(bArr, i, i2);
        } catch (IOException e) {
            this.f14955c = e;
            throw e;
        }
    }

    @Override // java.io.InputStream
    public synchronized void reset() {
        this.f14954b.reset();
    }

    @Override // java.io.InputStream
    public long skip(long j) {
        try {
            return this.f14954b.skip(j);
        } catch (IOException e) {
            this.f14955c = e;
            throw e;
        }
    }
}
