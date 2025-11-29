package com.bumptech.glide.load.j;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.bumptech.glide.load.engine.z.b;
import java.io.IOException;
import java.io.OutputStream;

/* compiled from: BufferedOutputStream.java */
/* loaded from: classes.dex */
public final class c extends OutputStream {
    @NonNull
    private final OutputStream o0;
    private byte[] p0;
    private b q0;
    private int r0;

    public c(@NonNull OutputStream outputStream, @NonNull b bVar) {
        this(outputStream, bVar, 65536);
    }

    private void Q() throws IOException {
        int i = this.r0;
        if (i > 0) {
            this.o0.write(this.p0, 0, i);
            this.r0 = 0;
        }
    }

    private void R() throws IOException {
        if (this.r0 == this.p0.length) {
            Q();
        }
    }

    private void S() {
        byte[] bArr = this.p0;
        if (bArr != null) {
            this.q0.put(bArr);
            this.p0 = null;
        }
    }

    /* JADX WARN: Finally extract failed */
    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        try {
            flush();
            this.o0.close();
            S();
        } catch (Throwable th) {
            this.o0.close();
            throw th;
        }
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public void flush() throws IOException {
        Q();
        this.o0.flush();
    }

    @Override // java.io.OutputStream
    public void write(int i) throws IOException {
        byte[] bArr = this.p0;
        int i2 = this.r0;
        this.r0 = i2 + 1;
        bArr[i2] = (byte) i;
        R();
    }

    @VisibleForTesting
    c(@NonNull OutputStream outputStream, b bVar, int i) {
        this.o0 = outputStream;
        this.q0 = bVar;
        this.p0 = (byte[]) bVar.b(i, byte[].class);
    }

    @Override // java.io.OutputStream
    public void write(@NonNull byte[] bArr) throws IOException {
        write(bArr, 0, bArr.length);
    }

    @Override // java.io.OutputStream
    public void write(@NonNull byte[] bArr, int i, int i2) throws IOException {
        int i3 = 0;
        do {
            int i4 = i2 - i3;
            int i5 = i + i3;
            if (this.r0 != 0 || i4 < this.p0.length) {
                int min = Math.min(i4, this.p0.length - this.r0);
                System.arraycopy(bArr, i5, this.p0, this.r0, min);
                this.r0 += min;
                i3 += min;
                R();
            } else {
                this.o0.write(bArr, i5, i4);
                return;
            }
        } while (i3 < i2);
    }
}
