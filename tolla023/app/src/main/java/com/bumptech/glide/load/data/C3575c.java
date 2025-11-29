package com.bumptech.glide.load.data;

import com.arialyy.aria.util.BufferedRandomAccessFile;
import com.bumptech.glide.load.p279o.p280a0.AbstractC3627b;
import java.io.OutputStream;

/* renamed from: com.bumptech.glide.load.data.c */
/* loaded from: classes.dex */
public final class C3575c extends OutputStream {

    /* renamed from: a */
    private final OutputStream f14213a;

    /* renamed from: b */
    private byte[] f14214b;

    /* renamed from: c */
    private AbstractC3627b f14215c;

    /* renamed from: d */
    private int f14216d;

    public C3575c(OutputStream outputStream, AbstractC3627b abstractC3627b) {
        this(outputStream, abstractC3627b, BufferedRandomAccessFile.BuffSz_);
    }

    C3575c(OutputStream outputStream, AbstractC3627b abstractC3627b, int i) {
        this.f14213a = outputStream;
        this.f14215c = abstractC3627b;
        this.f14214b = (byte[]) abstractC3627b.mo14797e(i, byte[].class);
    }

    /* renamed from: b */
    private void m14899b() {
        int i = this.f14216d;
        if (i > 0) {
            this.f14213a.write(this.f14214b, 0, i);
            this.f14216d = 0;
        }
    }

    /* renamed from: d */
    private void m14898d() {
        if (this.f14216d == this.f14214b.length) {
            m14899b();
        }
    }

    /* renamed from: n */
    private void m14897n() {
        byte[] bArr = this.f14214b;
        if (bArr != null) {
            this.f14215c.put(bArr);
            this.f14214b = null;
        }
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        try {
            flush();
            this.f14213a.close();
            m14897n();
        } catch (Throwable th) {
            this.f14213a.close();
            throw th;
        }
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public void flush() {
        m14899b();
        this.f14213a.flush();
    }

    @Override // java.io.OutputStream
    public void write(int i) {
        byte[] bArr = this.f14214b;
        int i2 = this.f14216d;
        this.f14216d = i2 + 1;
        bArr[i2] = (byte) i;
        m14898d();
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
            int i6 = this.f14216d;
            if (i6 == 0 && i4 >= this.f14214b.length) {
                this.f14213a.write(bArr, i5, i4);
                return;
            }
            int min = Math.min(i4, this.f14214b.length - i6);
            System.arraycopy(bArr, i5, this.f14214b, this.f14216d, min);
            this.f14216d += min;
            i3 += min;
            m14898d();
        } while (i3 < i2);
    }
}
