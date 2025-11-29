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
    private static final Queue<ExceptionCatchingInputStream> f12603a = C1996l.m24181a(0);

    /* renamed from: b */
    private InputStream f12604b;

    /* renamed from: c */
    private IOException f12605c;

    @NonNull
    /* renamed from: a */
    public static ExceptionCatchingInputStream m24215a(@NonNull InputStream inputStream) {
        ExceptionCatchingInputStream poll;
        synchronized (f12603a) {
            poll = f12603a.poll();
        }
        if (poll == null) {
            poll = new ExceptionCatchingInputStream();
        }
        poll.m24213b(inputStream);
        return poll;
    }

    /* renamed from: a */
    static void m24216a() {
        while (!f12603a.isEmpty()) {
            f12603a.remove();
        }
    }

    ExceptionCatchingInputStream() {
    }

    /* renamed from: b */
    void m24213b(@NonNull InputStream inputStream) {
        this.f12604b = inputStream;
    }

    @Override // java.io.InputStream
    public int available() throws IOException {
        return this.f12604b.available();
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f12604b.close();
    }

    @Override // java.io.InputStream
    public void mark(int i) {
        this.f12604b.mark(i);
    }

    @Override // java.io.InputStream
    public boolean markSupported() {
        return this.f12604b.markSupported();
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) {
        try {
            return this.f12604b.read(bArr);
        } catch (IOException e) {
            this.f12605c = e;
            return -1;
        }
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i, int i2) {
        try {
            return this.f12604b.read(bArr, i, i2);
        } catch (IOException e) {
            this.f12605c = e;
            return -1;
        }
    }

    @Override // java.io.InputStream
    public synchronized void reset() throws IOException {
        this.f12604b.reset();
    }

    @Override // java.io.InputStream
    public long skip(long j) {
        try {
            return this.f12604b.skip(j);
        } catch (IOException e) {
            this.f12605c = e;
            return 0L;
        }
    }

    @Override // java.io.InputStream
    public int read() {
        try {
            return this.f12604b.read();
        } catch (IOException e) {
            this.f12605c = e;
            return -1;
        }
    }

    @Nullable
    /* renamed from: b */
    public IOException m24214b() {
        return this.f12605c;
    }

    /* renamed from: c */
    public void m24212c() {
        this.f12605c = null;
        this.f12604b = null;
        synchronized (f12603a) {
            f12603a.offer(this);
        }
    }
}
