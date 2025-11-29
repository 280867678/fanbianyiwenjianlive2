package com.bumptech.glide.load.p142a;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.bumptech.glide.load.engine.p146a.ArrayPool;
import java.io.IOException;
import java.io.OutputStream;

/* renamed from: com.bumptech.glide.load.a.c */
/* loaded from: classes.dex */
public final class BufferedOutputStream extends OutputStream {
    @NonNull

    /* renamed from: a */
    private final OutputStream f13219a;

    /* renamed from: b */
    private byte[] f13220b;

    /* renamed from: c */
    private ArrayPool f13221c;

    /* renamed from: d */
    private int f13222d;

    public BufferedOutputStream(@NonNull OutputStream outputStream, @NonNull ArrayPool bVar) {
        this(outputStream, bVar, 65536);
    }

    @VisibleForTesting
    BufferedOutputStream(@NonNull OutputStream outputStream, ArrayPool bVar, int i) {
        this.f13219a = outputStream;
        this.f13221c = bVar;
        this.f13220b = (byte[]) bVar.mo28226a(i, byte[].class);
    }

    @Override // java.io.OutputStream
    public void write(int i) throws IOException {
        byte[] bArr = this.f13220b;
        int i2 = this.f13222d;
        this.f13222d = i2 + 1;
        bArr[i2] = (byte) i;
        m28437b();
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
            if (this.f13222d != 0 || i4 < this.f13220b.length) {
                int min = Math.min(i4, this.f13220b.length - this.f13222d);
                System.arraycopy(bArr, i5, this.f13220b, this.f13222d, min);
                this.f13222d += min;
                i3 += min;
                m28437b();
            } else {
                this.f13219a.write(bArr, i5, i4);
                return;
            }
        } while (i3 < i2);
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public void flush() throws IOException {
        m28438a();
        this.f13219a.flush();
    }

    /* renamed from: a */
    private void m28438a() throws IOException {
        int i = this.f13222d;
        if (i > 0) {
            this.f13219a.write(this.f13220b, 0, i);
            this.f13222d = 0;
        }
    }

    /* renamed from: b */
    private void m28437b() throws IOException {
        if (this.f13222d == this.f13220b.length) {
            m28438a();
        }
    }

    /* JADX WARN: Finally extract failed */
    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        try {
            flush();
            this.f13219a.close();
            m28436c();
        } catch (Throwable th) {
            this.f13219a.close();
            throw th;
        }
    }

    /* renamed from: c */
    private void m28436c() {
        byte[] bArr = this.f13220b;
        if (bArr != null) {
            this.f13221c.mo28221a((ArrayPool) bArr);
            this.f13220b = null;
        }
    }
}
