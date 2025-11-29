package com.bumptech.glide.util;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.io.IOException;
import java.io.InputStream;
import java.util.Queue;

/* loaded from: classes.dex */
public final class ExceptionPassthroughInputStream extends InputStream {

    /* renamed from: a */
    public static final Queue<ExceptionPassthroughInputStream> f12357a = Util.m32073a(0);

    /* renamed from: b */
    public InputStream f12358b;

    /* renamed from: c */
    public IOException f12359c;

    @NonNull
    /* renamed from: a */
    public static ExceptionPassthroughInputStream m32101a(@NonNull InputStream inputStream) {
        ExceptionPassthroughInputStream poll;
        synchronized (f12357a) {
            poll = f12357a.poll();
        }
        if (poll == null) {
            poll = new ExceptionPassthroughInputStream();
        }
        poll.m32099b(inputStream);
        return poll;
    }

    @Override // java.io.InputStream
    public int available() throws IOException {
        return this.f12358b.available();
    }

    /* renamed from: b */
    public void m32099b(@NonNull InputStream inputStream) {
        this.f12358b = inputStream;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f12358b.close();
    }

    @Override // java.io.InputStream
    public void mark(int i) {
        this.f12358b.mark(i);
    }

    @Override // java.io.InputStream
    public boolean markSupported() {
        return this.f12358b.markSupported();
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        try {
            return this.f12358b.read();
        } catch (IOException e) {
            this.f12359c = e;
            throw e;
        }
    }

    @Override // java.io.InputStream
    public synchronized void reset() throws IOException {
        this.f12358b.reset();
    }

    @Override // java.io.InputStream
    public long skip(long j) throws IOException {
        try {
            return this.f12358b.skip(j);
        } catch (IOException e) {
            this.f12359c = e;
            throw e;
        }
    }

    /* renamed from: b */
    public void m32100b() {
        this.f12359c = null;
        this.f12358b = null;
        synchronized (f12357a) {
            f12357a.offer(this);
        }
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) throws IOException {
        try {
            return this.f12358b.read(bArr);
        } catch (IOException e) {
            this.f12359c = e;
            throw e;
        }
    }

    @Nullable
    /* renamed from: a */
    public IOException m32102a() {
        return this.f12359c;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i, int i2) throws IOException {
        try {
            return this.f12358b.read(bArr, i, i2);
        } catch (IOException e) {
            this.f12359c = e;
            throw e;
        }
    }
}
