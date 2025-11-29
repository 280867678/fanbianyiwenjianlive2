package org.apache.http.impl.p395io;

import java.io.IOException;
import java.io.OutputStream;
import org.apache.http.p396io.SessionOutputBuffer;

/* renamed from: org.apache.http.impl.io.ChunkedOutputStream */
/* loaded from: classes3.dex */
public class ChunkedOutputStream extends OutputStream {

    /* renamed from: a */
    public final SessionOutputBuffer f43998a;

    /* renamed from: b */
    public final byte[] f43999b;

    /* renamed from: c */
    public int f44000c;

    /* renamed from: d */
    public boolean f44001d;

    /* renamed from: e */
    public boolean f44002e;

    @Deprecated
    public ChunkedOutputStream(SessionOutputBuffer sessionOutputBuffer) throws IOException {
        this(2048, sessionOutputBuffer);
    }

    /* renamed from: a */
    public void m784a(byte[] bArr, int i, int i2) throws IOException {
        this.f43998a.mo742a(Integer.toHexString(this.f44000c + i2));
        this.f43998a.write(this.f43999b, 0, this.f44000c);
        this.f43998a.write(bArr, i, i2);
        this.f43998a.mo742a("");
        this.f44000c = 0;
    }

    /* renamed from: b */
    public void m783b() throws IOException {
        int i = this.f44000c;
        if (i > 0) {
            this.f43998a.mo742a(Integer.toHexString(i));
            this.f43998a.write(this.f43999b, 0, this.f44000c);
            this.f43998a.mo742a("");
            this.f44000c = 0;
        }
    }

    /* renamed from: c */
    public void m782c() throws IOException {
        this.f43998a.mo742a("0");
        this.f43998a.mo742a("");
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (!this.f44002e) {
            this.f44002e = true;
            m785a();
            this.f43998a.flush();
        }
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public void flush() throws IOException {
        m783b();
        this.f43998a.flush();
    }

    @Override // java.io.OutputStream
    public void write(int i) throws IOException {
        if (!this.f44002e) {
            byte[] bArr = this.f43999b;
            int i2 = this.f44000c;
            bArr[i2] = (byte) i;
            this.f44000c = i2 + 1;
            if (this.f44000c == bArr.length) {
                m783b();
                return;
            }
            return;
        }
        throw new IOException("Attempted write to closed stream.");
    }

    public ChunkedOutputStream(int i, SessionOutputBuffer sessionOutputBuffer) {
        this.f44000c = 0;
        this.f44001d = false;
        this.f44002e = false;
        this.f43999b = new byte[i];
        this.f43998a = sessionOutputBuffer;
    }

    /* renamed from: a */
    public void m785a() throws IOException {
        if (!this.f44001d) {
            m783b();
            m782c();
            this.f44001d = true;
        }
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr) throws IOException {
        write(bArr, 0, bArr.length);
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i, int i2) throws IOException {
        if (!this.f44002e) {
            byte[] bArr2 = this.f43999b;
            int length = bArr2.length;
            int i3 = this.f44000c;
            if (i2 >= length - i3) {
                m784a(bArr, i, i2);
                return;
            }
            System.arraycopy(bArr, i, bArr2, i3, i2);
            this.f44000c += i2;
            return;
        }
        throw new IOException("Attempted write to closed stream.");
    }
}
