package com.bumptech.glide.util;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.io.IOException;
import java.io.InputStream;
import java.util.Queue;

/* compiled from: ExceptionCatchingInputStream.java */
/* loaded from: classes.dex */
public class d extends InputStream {
    private static final Queue<d> q0 = l.a(0);
    private InputStream o0;
    private IOException p0;

    d() {
    }

    static void S() {
        while (!q0.isEmpty()) {
            q0.remove();
        }
    }

    @NonNull
    public static d b(@NonNull InputStream inputStream) {
        d poll;
        synchronized (q0) {
            poll = q0.poll();
        }
        if (poll == null) {
            poll = new d();
        }
        poll.a(inputStream);
        return poll;
    }

    @Nullable
    public IOException Q() {
        return this.p0;
    }

    public void R() {
        this.p0 = null;
        this.o0 = null;
        synchronized (q0) {
            q0.offer(this);
        }
    }

    void a(@NonNull InputStream inputStream) {
        this.o0 = inputStream;
    }

    @Override // java.io.InputStream
    public int available() throws IOException {
        return this.o0.available();
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.o0.close();
    }

    @Override // java.io.InputStream
    public void mark(int i) {
        this.o0.mark(i);
    }

    @Override // java.io.InputStream
    public boolean markSupported() {
        return this.o0.markSupported();
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) {
        try {
            return this.o0.read(bArr);
        } catch (IOException e) {
            this.p0 = e;
            return -1;
        }
    }

    @Override // java.io.InputStream
    public synchronized void reset() throws IOException {
        this.o0.reset();
    }

    @Override // java.io.InputStream
    public long skip(long j) {
        try {
            return this.o0.skip(j);
        } catch (IOException e) {
            this.p0 = e;
            return 0L;
        }
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i, int i2) {
        try {
            return this.o0.read(bArr, i, i2);
        } catch (IOException e) {
            this.p0 = e;
            return -1;
        }
    }

    @Override // java.io.InputStream
    public int read() {
        try {
            return this.o0.read();
        } catch (IOException e) {
            this.p0 = e;
            return -1;
        }
    }
}
