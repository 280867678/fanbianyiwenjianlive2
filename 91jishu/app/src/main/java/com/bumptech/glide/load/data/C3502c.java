package com.bumptech.glide.load.data;

import com.arialyy.aria.util.BufferedRandomAccessFile;
import com.bumptech.glide.load.p274o.p275a0.AbstractC3554b;
import java.io.OutputStream;

/* renamed from: com.bumptech.glide.load.data.c */
/* loaded from: classes.dex */
public final class C3502c extends OutputStream {

    /* renamed from: a */
    private final OutputStream f14040a;

    /* renamed from: b */
    private byte[] f14041b;

    /* renamed from: c */
    private AbstractC3554b f14042c;

    /* renamed from: d */
    private int f14043d;

    public C3502c(OutputStream outputStream, AbstractC3554b abstractC3554b) {
        this(outputStream, abstractC3554b, BufferedRandomAccessFile.BuffSz_);
    }

    C3502c(OutputStream outputStream, AbstractC3554b abstractC3554b, int i) {
        this.f14040a = outputStream;
        this.f14042c = abstractC3554b;
        this.f14041b = (byte[]) abstractC3554b.mo13886e(i, byte[].class);
    }

    /* renamed from: b */
    private void m13988b() {
        int i = this.f14043d;
        if (i > 0) {
            this.f14040a.write(this.f14041b, 0, i);
            this.f14043d = 0;
        }
    }

    /* renamed from: d */
    private void m13987d() {
        if (this.f14043d == this.f14041b.length) {
            m13988b();
        }
    }

    /* renamed from: l */
    private void m13986l() {
        byte[] bArr = this.f14041b;
        if (bArr != null) {
            this.f14042c.put(bArr);
            this.f14041b = null;
        }
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        try {
            flush();
            this.f14040a.close();
            m13986l();
        } catch (Throwable th) {
            this.f14040a.close();
            throw th;
        }
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public void flush() {
        m13988b();
        this.f14040a.flush();
    }

    @Override // java.io.OutputStream
    public void write(int i) {
        byte[] bArr = this.f14041b;
        int i2 = this.f14043d;
        this.f14043d = i2 + 1;
        bArr[i2] = (byte) i;
        m13987d();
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
            int i6 = this.f14043d;
            if (i6 == 0 && i4 >= this.f14041b.length) {
                this.f14040a.write(bArr, i5, i4);
                return;
            }
            int min = Math.min(i4, this.f14041b.length - i6);
            System.arraycopy(bArr, i5, this.f14041b, this.f14043d, min);
            this.f14043d += min;
            i3 += min;
            m13987d();
        } while (i3 < i2);
    }
}
