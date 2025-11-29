package com.bumptech.glide.load.data;

import com.arialyy.aria.util.BufferedRandomAccessFile;
import com.bumptech.glide.load.p275o.p276a0.AbstractC3536b;
import java.io.OutputStream;

/* renamed from: com.bumptech.glide.load.data.c */
/* loaded from: classes.dex */
public final class C3484c extends OutputStream {

    /* renamed from: a */
    private final OutputStream f14034a;

    /* renamed from: b */
    private byte[] f14035b;

    /* renamed from: c */
    private AbstractC3536b f14036c;

    /* renamed from: d */
    private int f14037d;

    public C3484c(OutputStream outputStream, AbstractC3536b abstractC3536b) {
        this(outputStream, abstractC3536b, BufferedRandomAccessFile.BuffSz_);
    }

    C3484c(OutputStream outputStream, AbstractC3536b abstractC3536b, int i) {
        this.f14034a = outputStream;
        this.f14036c = abstractC3536b;
        this.f14035b = (byte[]) abstractC3536b.mo13025e(i, byte[].class);
    }

    /* renamed from: b */
    private void m15923b() {
        int i = this.f14037d;
        if (i > 0) {
            this.f14034a.write(this.f14035b, 0, i);
            this.f14037d = 0;
        }
    }

    /* renamed from: d */
    private void m15924d() {
        if (this.f14037d == this.f14035b.length) {
            m15923b();
        }
    }

    /* renamed from: l */
    private void m15925l() {
        byte[] bArr = this.f14035b;
        if (bArr != null) {
            this.f14036c.put(bArr);
            this.f14035b = null;
        }
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        try {
            flush();
            this.f14034a.close();
            m15925l();
        } catch (Throwable th) {
            this.f14034a.close();
            throw th;
        }
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public void flush() {
        m15923b();
        this.f14034a.flush();
    }

    @Override // java.io.OutputStream
    public void write(int i) {
        byte[] bArr = this.f14035b;
        int i2 = this.f14037d;
        this.f14037d = i2 + 1;
        bArr[i2] = (byte) i;
        m15924d();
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
            int i6 = this.f14037d;
            if (i6 == 0 && i4 >= this.f14035b.length) {
                this.f14034a.write(bArr, i5, i4);
                return;
            }
            int min = Math.min(i4, this.f14035b.length - i6);
            System.arraycopy(bArr, i5, this.f14035b, this.f14037d, min);
            this.f14037d += min;
            i3 += min;
            m15924d();
        } while (i3 < i2);
    }
}
