package com.bumptech.glide.util;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.io.IOException;
import java.io.InputStream;
import java.util.Queue;

/* renamed from: com.bumptech.glide.util.d */
/* loaded from: classes.dex */
public class ExceptionCatchingInputStream extends InputStream {

    /* renamed from: a */
    private static final Queue<ExceptionCatchingInputStream> f14347a = C2281l.m27314a(0);

    /* renamed from: b */
    private InputStream f14348b;

    /* renamed from: c */
    private IOException f14349c;

    @NonNull
    /* renamed from: a */
    public static ExceptionCatchingInputStream m27348a(@NonNull InputStream inputStream) {
        ExceptionCatchingInputStream poll;
        synchronized (f14347a) {
            poll = f14347a.poll();
        }
        if (poll == null) {
            poll = new ExceptionCatchingInputStream();
        }
        poll.m27346b(inputStream);
        return poll;
    }

    /* renamed from: a */
    static void m27349a() {
        while (!f14347a.isEmpty()) {
            f14347a.remove();
        }
    }

    ExceptionCatchingInputStream() {
    }

    /* renamed from: b */
    void m27346b(@NonNull InputStream inputStream) {
        this.f14348b = inputStream;
    }

    @Override // java.io.InputStream
    public int available() throws IOException {
        return this.f14348b.available();
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f14348b.close();
    }

    @Override // java.io.InputStream
    public void mark(int i) {
        this.f14348b.mark(i);
    }

    @Override // java.io.InputStream
    public boolean markSupported() {
        return this.f14348b.markSupported();
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) {
        try {
            return this.f14348b.read(bArr);
        } catch (IOException e) {
            this.f14349c = e;
            return -1;
        }
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i, int i2) {
        try {
            return this.f14348b.read(bArr, i, i2);
        } catch (IOException e) {
            this.f14349c = e;
            return -1;
        }
    }

    @Override // java.io.InputStream
    public synchronized void reset() throws IOException {
        this.f14348b.reset();
    }

    @Override // java.io.InputStream
    public long skip(long j) {
        try {
            return this.f14348b.skip(j);
        } catch (IOException e) {
            this.f14349c = e;
            return 0L;
        }
    }

    @Override // java.io.InputStream
    public int read() {
        try {
            return this.f14348b.read();
        } catch (IOException e) {
            this.f14349c = e;
            return -1;
        }
    }

    @Nullable
    /* renamed from: b */
    public IOException m27347b() {
        return this.f14349c;
    }

    /* renamed from: c */
    public void m27345c() {
        this.f14349c = null;
        this.f14348b = null;
        synchronized (f14347a) {
            f14347a.offer(this);
        }
    }
}
