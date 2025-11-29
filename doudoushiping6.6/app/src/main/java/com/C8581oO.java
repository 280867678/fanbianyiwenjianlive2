package com;

import arm.tf;
import java.io.IOException;
import java.io.InputStream;
import java.util.Queue;

/* compiled from: ۖۢۖۖۢۢۢۢۖۖۖۢۖۖۢۖۖۖۢۢۖۖۢۢۢۖۖۢۖۖ */
/* renamed from: com.oO */
/* loaded from: classes6.dex */
public class C8581oO extends InputStream {

    /* renamed from: c */
    public static final Queue<tf> f27667c = C12065tH.m31490a(0);

    /* renamed from: a */
    public InputStream f27668a;

    /* renamed from: b */
    public IOException f27669b;

    /* renamed from: a */
    public static C8581oO m42101a(InputStream inputStream) {
        C8581oO poll;
        synchronized (f27667c) {
            poll = f27667c.poll();
        }
        if (poll == null) {
            poll = new C8581oO();
        }
        poll.f27668a = inputStream;
        return poll;
    }

    @Override // java.io.InputStream
    public int available() {
        return this.f27668a.available();
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f27668a.close();
    }

    /* renamed from: j */
    public void m42100j() {
        this.f27669b = null;
        this.f27668a = null;
        synchronized (f27667c) {
            f27667c.offer(this);
        }
    }

    @Override // java.io.InputStream
    public void mark(int i) {
        this.f27668a.mark(i);
    }

    @Override // java.io.InputStream
    public boolean markSupported() {
        return this.f27668a.markSupported();
    }

    @Override // java.io.InputStream
    public int read() {
        try {
            return this.f27668a.read();
        } catch (IOException e) {
            this.f27669b = e;
            return -1;
        }
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) {
        try {
            return this.f27668a.read(bArr);
        } catch (IOException e) {
            this.f27669b = e;
            return -1;
        }
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i, int i2) {
        try {
            return this.f27668a.read(bArr, i, i2);
        } catch (IOException e) {
            this.f27669b = e;
            return -1;
        }
    }

    @Override // java.io.InputStream
    public synchronized void reset() {
        this.f27668a.reset();
    }

    @Override // java.io.InputStream
    public long skip(long j) {
        try {
            return this.f27668a.skip(j);
        } catch (IOException e) {
            this.f27669b = e;
            return 0L;
        }
    }
}
