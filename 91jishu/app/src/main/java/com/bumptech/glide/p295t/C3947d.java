package com.bumptech.glide.p295t;

import java.io.IOException;
import java.io.InputStream;
import java.util.Queue;

/* renamed from: com.bumptech.glide.t.d */
/* loaded from: classes.dex */
public final class C3947d extends InputStream {

    /* renamed from: a */
    private static final Queue<C3947d> f14959a = C3957k.m12954f(0);

    /* renamed from: b */
    private InputStream f14960b;

    /* renamed from: c */
    private IOException f14961c;

    C3947d() {
    }

    /* renamed from: d */
    public static C3947d m12982d(InputStream inputStream) {
        C3947d poll;
        Queue<C3947d> queue = f14959a;
        synchronized (queue) {
            poll = queue.poll();
        }
        if (poll == null) {
            poll = new C3947d();
        }
        poll.m12984B(inputStream);
        return poll;
    }

    /* renamed from: B */
    void m12984B(InputStream inputStream) {
        this.f14960b = inputStream;
    }

    @Override // java.io.InputStream
    public int available() {
        return this.f14960b.available();
    }

    /* renamed from: b */
    public IOException m12983b() {
        return this.f14961c;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f14960b.close();
    }

    /* renamed from: l */
    public void m12981l() {
        this.f14961c = null;
        this.f14960b = null;
        Queue<C3947d> queue = f14959a;
        synchronized (queue) {
            queue.offer(this);
        }
    }

    @Override // java.io.InputStream
    public void mark(int i) {
        this.f14960b.mark(i);
    }

    @Override // java.io.InputStream
    public boolean markSupported() {
        return this.f14960b.markSupported();
    }

    @Override // java.io.InputStream
    public int read() {
        try {
            return this.f14960b.read();
        } catch (IOException e) {
            this.f14961c = e;
            throw e;
        }
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) {
        try {
            return this.f14960b.read(bArr);
        } catch (IOException e) {
            this.f14961c = e;
            throw e;
        }
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i, int i2) {
        try {
            return this.f14960b.read(bArr, i, i2);
        } catch (IOException e) {
            this.f14961c = e;
            throw e;
        }
    }

    @Override // java.io.InputStream
    public synchronized void reset() {
        this.f14960b.reset();
    }

    @Override // java.io.InputStream
    public long skip(long j) {
        try {
            return this.f14960b.skip(j);
        } catch (IOException e) {
            this.f14961c = e;
            throw e;
        }
    }
}
