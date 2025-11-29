package com.bumptech.glide.util;

import java.io.IOException;
import java.io.InputStream;
import java.util.Queue;

@Deprecated
/* loaded from: classes.dex */
public class ExceptionCatchingInputStream extends InputStream {

    /* renamed from: a */
    public static final Queue<ExceptionCatchingInputStream> f12354a = Util.m32073a(0);

    /* renamed from: b */
    public InputStream f12355b;

    /* renamed from: c */
    public IOException f12356c;

    @Override // java.io.InputStream
    public int available() throws IOException {
        return this.f12355b.available();
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f12355b.close();
    }

    @Override // java.io.InputStream
    public void mark(int i) {
        this.f12355b.mark(i);
    }

    @Override // java.io.InputStream
    public boolean markSupported() {
        return this.f12355b.markSupported();
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) {
        try {
            return this.f12355b.read(bArr);
        } catch (IOException e) {
            this.f12356c = e;
            return -1;
        }
    }

    @Override // java.io.InputStream
    public synchronized void reset() throws IOException {
        this.f12355b.reset();
    }

    @Override // java.io.InputStream
    public long skip(long j) {
        try {
            return this.f12355b.skip(j);
        } catch (IOException e) {
            this.f12356c = e;
            return 0L;
        }
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i, int i2) {
        try {
            return this.f12355b.read(bArr, i, i2);
        } catch (IOException e) {
            this.f12356c = e;
            return -1;
        }
    }

    @Override // java.io.InputStream
    public int read() {
        try {
            return this.f12355b.read();
        } catch (IOException e) {
            this.f12356c = e;
            return -1;
        }
    }
}
