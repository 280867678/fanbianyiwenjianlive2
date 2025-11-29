package com.bumptech.glide.load.p243a;

import com.bumptech.glide.load.p245b.p246a.ArrayPool;
import java.io.IOException;
import java.io.OutputStream;

/* renamed from: com.bumptech.glide.load.a.c */
/* loaded from: classes.dex */
public final class BufferedOutputStream extends OutputStream {

    /* renamed from: a */
    private final OutputStream f13732a;

    /* renamed from: b */
    private byte[] f13733b;

    /* renamed from: c */
    private ArrayPool f13734c;

    /* renamed from: d */
    private int f13735d;

    public BufferedOutputStream(OutputStream outputStream, ArrayPool bVar) {
        this(outputStream, bVar, 65536);
    }

    BufferedOutputStream(OutputStream outputStream, ArrayPool bVar, int i) {
        this.f13732a = outputStream;
        this.f13734c = bVar;
        this.f13733b = (byte[]) bVar.mo11038a(i, byte[].class);
    }

    @Override // java.io.OutputStream
    public void write(int i) throws IOException {
        byte[] bArr = this.f13733b;
        int i2 = this.f13735d;
        this.f13735d = i2 + 1;
        bArr[i2] = (byte) i;
        m11097b();
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr) throws IOException {
        write(bArr, 0, bArr.length);
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i, int i2) throws IOException {
        int i3 = 0;
        do {
            int i4 = i2 - i3;
            int i5 = i + i3;
            if (this.f13735d != 0 || i4 < this.f13733b.length) {
                int min = Math.min(i4, this.f13733b.length - this.f13735d);
                System.arraycopy(bArr, i5, this.f13733b, this.f13735d, min);
                this.f13735d += min;
                i3 += min;
                m11097b();
            } else {
                this.f13732a.write(bArr, i5, i4);
                return;
            }
        } while (i3 < i2);
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public void flush() throws IOException {
        m11098a();
        this.f13732a.flush();
    }

    /* renamed from: a */
    private void m11098a() throws IOException {
        int i = this.f13735d;
        if (i > 0) {
            this.f13732a.write(this.f13733b, 0, i);
            this.f13735d = 0;
        }
    }

    /* renamed from: b */
    private void m11097b() throws IOException {
        if (this.f13735d == this.f13733b.length) {
            m11098a();
        }
    }

    /* JADX WARN: Finally extract failed */
    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        try {
            flush();
            this.f13732a.close();
            m11096c();
        } catch (Throwable th) {
            this.f13732a.close();
            throw th;
        }
    }

    /* renamed from: c */
    private void m11096c() {
        byte[] bArr = this.f13733b;
        if (bArr != null) {
            this.f13734c.mo11033a((ArrayPool) bArr);
            this.f13733b = null;
        }
    }
}
