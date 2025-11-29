package com.bumptech.glide.load.data;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.bumptech.glide.load.engine.bitmap_recycle.ArrayPool;
import java.io.IOException;
import java.io.OutputStream;

/* loaded from: classes.dex */
public final class BufferedOutputStream extends OutputStream {
    @NonNull

    /* renamed from: a */
    public final OutputStream f11418a;

    /* renamed from: b */
    public byte[] f11419b;

    /* renamed from: c */
    public ArrayPool f11420c;

    /* renamed from: d */
    public int f11421d;

    public BufferedOutputStream(@NonNull OutputStream outputStream, @NonNull ArrayPool arrayPool) {
        this(outputStream, arrayPool, 65536);
    }

    /* renamed from: a */
    public final void m33014a() throws IOException {
        int i = this.f11421d;
        if (i > 0) {
            this.f11418a.write(this.f11419b, 0, i);
            this.f11421d = 0;
        }
    }

    /* renamed from: b */
    public final void m33013b() throws IOException {
        if (this.f11421d == this.f11419b.length) {
            m33014a();
        }
    }

    /* renamed from: c */
    public final void m33012c() {
        byte[] bArr = this.f11419b;
        if (bArr != null) {
            this.f11420c.put(bArr);
            this.f11419b = null;
        }
    }

    /* JADX WARN: Finally extract failed */
    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        try {
            flush();
            this.f11418a.close();
            m33012c();
        } catch (Throwable th) {
            this.f11418a.close();
            throw th;
        }
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public void flush() throws IOException {
        m33014a();
        this.f11418a.flush();
    }

    @Override // java.io.OutputStream
    public void write(int i) throws IOException {
        byte[] bArr = this.f11419b;
        int i2 = this.f11421d;
        this.f11421d = i2 + 1;
        bArr[i2] = (byte) i;
        m33013b();
    }

    @VisibleForTesting
    public BufferedOutputStream(@NonNull OutputStream outputStream, ArrayPool arrayPool, int i) {
        this.f11418a = outputStream;
        this.f11420c = arrayPool;
        this.f11419b = (byte[]) arrayPool.mo32795a(i, byte[].class);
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
            if (this.f11421d != 0 || i4 < this.f11419b.length) {
                int min = Math.min(i4, this.f11419b.length - this.f11421d);
                System.arraycopy(bArr, i5, this.f11419b, this.f11421d, min);
                this.f11421d += min;
                i3 += min;
                m33013b();
            } else {
                this.f11418a.write(bArr, i5, i4);
                return;
            }
        } while (i3 < i2);
    }
}
