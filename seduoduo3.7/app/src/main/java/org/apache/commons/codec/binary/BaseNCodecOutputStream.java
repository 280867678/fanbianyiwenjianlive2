package org.apache.commons.codec.binary;

import java.io.FilterOutputStream;
import java.io.IOException;
import org.apache.commons.codec.binary.BaseNCodec;

/* loaded from: classes3.dex */
public class BaseNCodecOutputStream extends FilterOutputStream {

    /* renamed from: a */
    public final boolean f42303a;

    /* renamed from: b */
    public final BaseNCodec f42304b;

    /* renamed from: c */
    public final byte[] f42305c;

    /* renamed from: d */
    public final BaseNCodec.Context f42306d;

    /* renamed from: a */
    public final void m2390a(boolean z) throws IOException {
        byte[] bArr;
        int c;
        int a = this.f42304b.m2403a(this.f42306d);
        if (a > 0 && (c = this.f42304b.m2393c((bArr = new byte[a]), 0, a, this.f42306d)) > 0) {
            ((FilterOutputStream) this).out.write(bArr, 0, c);
        }
        if (z) {
            ((FilterOutputStream) this).out.flush();
        }
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        m2391a();
        flush();
        ((FilterOutputStream) this).out.close();
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Flushable
    public void flush() throws IOException {
        m2390a(true);
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(int i) throws IOException {
        byte[] bArr = this.f42305c;
        bArr[0] = (byte) i;
        write(bArr, 0, 1);
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(byte[] bArr, int i, int i2) throws IOException {
        if (bArr == null) {
            throw new NullPointerException();
        } else if (i < 0 || i2 < 0) {
            throw new IndexOutOfBoundsException();
        } else if (i > bArr.length || i + i2 > bArr.length) {
            throw new IndexOutOfBoundsException();
        } else if (i2 > 0) {
            if (this.f42303a) {
                this.f42304b.mo2396b(bArr, i, i2, this.f42306d);
            } else {
                this.f42304b.mo2400a(bArr, i, i2, this.f42306d);
            }
            m2390a(false);
        }
    }

    /* renamed from: a */
    public void m2391a() throws IOException {
        if (this.f42303a) {
            this.f42304b.mo2396b(this.f42305c, 0, -1, this.f42306d);
        } else {
            this.f42304b.mo2400a(this.f42305c, 0, -1, this.f42306d);
        }
    }
}
