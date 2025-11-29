package com;

import java.io.OutputStream;

/* compiled from: ۖۢۢۖۖۢۢۖۢۢۢۖۢۖۢۢۖۖۢۖۢۢۢۢۢۖۢۢۖۖ */
/* renamed from: com.nP */
/* loaded from: classes6.dex */
public final class C8529nP extends OutputStream {

    /* renamed from: a */
    public final OutputStream f27530a;

    /* renamed from: b */
    public byte[] f27531b;

    /* renamed from: c */
    public AbstractC7969js f27532c;

    /* renamed from: d */
    public int f27533d;

    public C8529nP(OutputStream outputStream, AbstractC7969js jsVar) {
        this.f27530a = outputStream;
        this.f27532c = jsVar;
        this.f27531b = (byte[]) jsVar.mo42131a(65536, byte[].class);
    }

    /* JADX WARN: Finally extract failed */
    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        try {
            flush();
            this.f27530a.close();
            byte[] bArr = this.f27531b;
            if (bArr != null) {
                this.f27532c.mo42128a((AbstractC7969js) bArr);
                this.f27531b = null;
            }
        } catch (Throwable th) {
            this.f27530a.close();
            throw th;
        }
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public void flush() {
        int i = this.f27533d;
        if (i > 0) {
            this.f27530a.write(this.f27531b, 0, i);
            this.f27533d = 0;
        }
        this.f27530a.flush();
    }

    @Override // java.io.OutputStream
    public void write(int i) {
        byte[] bArr = this.f27531b;
        int i2 = this.f27533d;
        int i3 = i2 + 1;
        this.f27533d = i3;
        bArr[i2] = (byte) i;
        if (i3 == bArr.length && i3 > 0) {
            this.f27530a.write(bArr, 0, i3);
            this.f27533d = 0;
        }
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr) {
        write(bArr, 0, bArr.length);
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i, int i2) {
        int i3 = 0;
        do {
            int i4 = i2 - i3;
            int i5 = i + i3;
            if (this.f27533d != 0 || i4 < this.f27531b.length) {
                int min = Math.min(i4, this.f27531b.length - this.f27533d);
                System.arraycopy(bArr, i5, this.f27531b, this.f27533d, min);
                int i6 = this.f27533d + min;
                this.f27533d = i6;
                i3 += min;
                byte[] bArr2 = this.f27531b;
                if (i6 == bArr2.length && i6 > 0) {
                    this.f27530a.write(bArr2, 0, i6);
                    this.f27533d = 0;
                    continue;
                }
            } else {
                this.f27530a.write(bArr, i5, i4);
                return;
            }
        } while (i3 < i2);
    }
}
