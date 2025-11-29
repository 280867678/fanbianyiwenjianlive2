package com;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* compiled from: ۖۖۢۢۖۢۢۖۖۢۢۢۢۖۖۖۖۖۢۖۢۖۖۖۢۢۢۖۖۖ */
/* renamed from: com.mw */
/* loaded from: classes6.dex */
public class C8509mw extends InputStream {

    /* renamed from: a */
    public final ByteBuffer f27489a;

    /* renamed from: b */
    public int f27490b = -1;

    public C8509mw(ByteBuffer byteBuffer) {
        this.f27489a = byteBuffer;
    }

    @Override // java.io.InputStream
    public int available() {
        return this.f27489a.remaining();
    }

    @Override // java.io.InputStream
    public synchronized void mark(int i) {
        this.f27490b = this.f27489a.position();
    }

    @Override // java.io.InputStream
    public boolean markSupported() {
        return true;
    }

    @Override // java.io.InputStream
    public int read() {
        if (!this.f27489a.hasRemaining()) {
            return -1;
        }
        return this.f27489a.get() & 255;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i, int i2) {
        if (!this.f27489a.hasRemaining()) {
            return -1;
        }
        int min = Math.min(i2, available());
        this.f27489a.get(bArr, i, min);
        return min;
    }

    @Override // java.io.InputStream
    public synchronized void reset() {
        if (this.f27490b != -1) {
            this.f27489a.position(this.f27490b);
        } else {
            throw new IOException("Cannot reset to unset mark position");
        }
    }

    @Override // java.io.InputStream
    public long skip(long j) {
        if (!this.f27489a.hasRemaining()) {
            return -1L;
        }
        long min = Math.min(j, available());
        ByteBuffer byteBuffer = this.f27489a;
        byteBuffer.position((int) (byteBuffer.position() + min));
        return min;
    }
}
