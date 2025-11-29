package com.tencent.qmsp.sdk.p045f;

import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.OutputStream;

/* renamed from: com.tencent.qmsp.sdk.f.j */
/* loaded from: classes2.dex */
public class C3572j extends FilterOutputStream {

    /* renamed from: e */
    public static C3572j f10631e;

    /* renamed from: f */
    public static int f10632f;

    /* renamed from: g */
    public static final Object f10633g = new Object();

    /* renamed from: a */
    public boolean f10634a;

    /* renamed from: b */
    public C3572j f10635b;

    /* renamed from: c */
    public byte[] f10636c;

    /* renamed from: d */
    public int f10637d;

    public C3572j(OutputStream outputStream) {
        this(outputStream, 8192);
    }

    public C3572j(OutputStream outputStream, int i) {
        super(outputStream);
        this.f10636c = C3563a.m12134a().m12133a(i);
        this.f10634a = true;
    }

    /* renamed from: a */
    public static C3572j m12115a(OutputStream outputStream) {
        C3572j jVar;
        synchronized (f10633g) {
            if (f10631e != null) {
                jVar = f10631e;
                f10631e = jVar.f10635b;
                jVar.f10635b = null;
                f10632f--;
            } else {
                jVar = null;
            }
        }
        if (jVar == null) {
            return new C3572j(outputStream);
        }
        ((FilterOutputStream) jVar).out = outputStream;
        jVar.f10634a = true;
        return jVar;
    }

    /* renamed from: a */
    private void m12117a() {
        if (!this.f10634a) {
            throw new IOException("BufferedOutputStream is closed");
        }
    }

    /* renamed from: a */
    public static void m12116a(int i, int i2, int i3) {
        if ((i2 | i3) < 0 || i2 > i || i - i2 < i3) {
            throw new IndexOutOfBoundsException("length=" + i + "; regionStart=" + i2 + "; regionLength=" + i3);
        }
    }

    /* renamed from: b */
    private void m12114b() {
        this.f10637d = 0;
        ((FilterOutputStream) this).out = null;
        this.f10634a = false;
    }

    /* renamed from: c */
    private void m12113c() {
        int i = this.f10637d;
        if (i > 0) {
            ((FilterOutputStream) this).out.write(this.f10636c, 0, i);
            this.f10637d = 0;
        }
    }

    /* renamed from: d */
    private void m12112d() {
        m12114b();
        synchronized (f10633g) {
            if (f10632f < 4) {
                this.f10635b = f10631e;
                f10631e = this;
                f10632f++;
            }
        }
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        if (this.f10634a) {
            super.close();
            m12112d();
        }
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Flushable
    public synchronized void flush() {
        m12117a();
        m12113c();
        ((FilterOutputStream) this).out.flush();
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public synchronized void write(int i) {
        m12117a();
        int i2 = this.f10637d;
        byte[] bArr = this.f10636c;
        if (i2 == bArr.length) {
            ((FilterOutputStream) this).out.write(bArr, 0, i2);
            this.f10637d = 0;
        }
        byte[] bArr2 = this.f10636c;
        int i3 = this.f10637d;
        this.f10637d = i3 + 1;
        bArr2[i3] = (byte) i;
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public synchronized void write(byte[] bArr, int i, int i2) {
        m12117a();
        if (bArr != null) {
            byte[] bArr2 = this.f10636c;
            if (i2 >= bArr2.length) {
                m12113c();
                ((FilterOutputStream) this).out.write(bArr, i, i2);
                return;
            }
            m12116a(bArr.length, i, i2);
            if (i2 > bArr2.length - this.f10637d) {
                m12113c();
            }
            System.arraycopy(bArr, i, bArr2, this.f10637d, i2);
            this.f10637d += i2;
            return;
        }
        throw new NullPointerException("buffer == null");
    }
}
