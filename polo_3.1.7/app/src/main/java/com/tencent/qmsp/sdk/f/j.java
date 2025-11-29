package com.tencent.qmsp.sdk.f;

import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.OutputStream;

/* loaded from: classes2.dex */
public class j extends FilterOutputStream {

    /* renamed from: e  reason: collision with root package name */
    public static j f6614e;

    /* renamed from: f  reason: collision with root package name */
    public static int f6615f;

    /* renamed from: g  reason: collision with root package name */
    public static final Object f6616g = new Object();

    /* renamed from: a  reason: collision with root package name */
    public boolean f6617a;

    /* renamed from: b  reason: collision with root package name */
    public j f6618b;

    /* renamed from: c  reason: collision with root package name */
    public byte[] f6619c;

    /* renamed from: d  reason: collision with root package name */
    public int f6620d;

    public j(OutputStream outputStream) {
        this(outputStream, 8192);
    }

    public j(OutputStream outputStream, int i2) {
        super(outputStream);
        this.f6619c = a.a().a(i2);
        this.f6617a = true;
    }

    public static j a(OutputStream outputStream) {
        j jVar;
        synchronized (f6616g) {
            if (f6614e != null) {
                jVar = f6614e;
                f6614e = jVar.f6618b;
                jVar.f6618b = null;
                f6615f--;
            } else {
                jVar = null;
            }
        }
        if (jVar == null) {
            return new j(outputStream);
        }
        ((FilterOutputStream) jVar).out = outputStream;
        jVar.f6617a = true;
        return jVar;
    }

    private void a() {
        if (!this.f6617a) {
            throw new IOException("BufferedOutputStream is closed");
        }
    }

    public static void a(int i2, int i3, int i4) {
        if ((i3 | i4) < 0 || i3 > i2 || i2 - i3 < i4) {
            throw new IndexOutOfBoundsException("length=" + i2 + "; regionStart=" + i3 + "; regionLength=" + i4);
        }
    }

    private void b() {
        this.f6620d = 0;
        ((FilterOutputStream) this).out = null;
        this.f6617a = false;
    }

    private void c() {
        int i2 = this.f6620d;
        if (i2 > 0) {
            ((FilterOutputStream) this).out.write(this.f6619c, 0, i2);
            this.f6620d = 0;
        }
    }

    private void d() {
        b();
        synchronized (f6616g) {
            if (f6615f < 4) {
                this.f6618b = f6614e;
                f6614e = this;
                f6615f++;
            }
        }
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        if (this.f6617a) {
            super.close();
            d();
        }
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Flushable
    public synchronized void flush() {
        a();
        c();
        ((FilterOutputStream) this).out.flush();
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public synchronized void write(int i2) {
        a();
        int i3 = this.f6620d;
        byte[] bArr = this.f6619c;
        if (i3 == bArr.length) {
            ((FilterOutputStream) this).out.write(bArr, 0, i3);
            this.f6620d = 0;
        }
        byte[] bArr2 = this.f6619c;
        int i4 = this.f6620d;
        this.f6620d = i4 + 1;
        bArr2[i4] = (byte) i2;
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public synchronized void write(byte[] bArr, int i2, int i3) {
        a();
        if (bArr != null) {
            byte[] bArr2 = this.f6619c;
            if (i3 >= bArr2.length) {
                c();
                ((FilterOutputStream) this).out.write(bArr, i2, i3);
                return;
            }
            a(bArr.length, i2, i3);
            if (i3 > bArr2.length - this.f6620d) {
                c();
            }
            System.arraycopy(bArr, i2, bArr2, this.f6620d, i3);
            this.f6620d += i3;
            return;
        }
        throw new NullPointerException("buffer == null");
    }
}
