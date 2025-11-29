package com.google.android.exoplayer2.upstream;

import androidx.annotation.NonNull;
import com.google.android.exoplayer2.util.a;
import java.io.IOException;
import java.io.InputStream;

/* compiled from: DataSourceInputStream.java */
/* loaded from: classes.dex */
public final class i extends InputStream {
    private final h o0;
    private final DataSpec p0;
    private long t0;
    private boolean r0 = false;
    private boolean s0 = false;
    private final byte[] q0 = new byte[1];

    public i(h hVar, DataSpec dataSpec) {
        this.o0 = hVar;
        this.p0 = dataSpec;
    }

    private void S() throws IOException {
        if (!this.r0) {
            this.o0.a(this.p0);
            this.r0 = true;
        }
    }

    public long Q() {
        return this.t0;
    }

    public void R() throws IOException {
        S();
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (!this.s0) {
            this.o0.close();
            this.s0 = true;
        }
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        if (read(this.q0) == -1) {
            return -1;
        }
        return this.q0[0] & 255;
    }

    @Override // java.io.InputStream
    public int read(@NonNull byte[] bArr) throws IOException {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.InputStream
    public int read(@NonNull byte[] bArr, int i, int i2) throws IOException {
        a.b(!this.s0);
        S();
        int read = this.o0.read(bArr, i, i2);
        if (read == -1) {
            return -1;
        }
        this.t0 += read;
        return read;
    }
}
