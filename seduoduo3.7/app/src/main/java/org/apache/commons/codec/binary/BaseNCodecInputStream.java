package org.apache.commons.codec.binary;

import java.io.FilterInputStream;
import java.io.IOException;
import org.apache.commons.codec.binary.BaseNCodec;

/* loaded from: classes3.dex */
public class BaseNCodecInputStream extends FilterInputStream {

    /* renamed from: a */
    public final BaseNCodec f42299a;

    /* renamed from: b */
    public final boolean f42300b;

    /* renamed from: c */
    public final byte[] f42301c;

    /* renamed from: d */
    public final BaseNCodec.Context f42302d;

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int available() throws IOException {
        return !this.f42302d.f42296f ? 1 : 0;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized void mark(int i) {
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public boolean markSupported() {
        return false;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read() throws IOException {
        int read = read(this.f42301c, 0, 1);
        while (read == 0) {
            read = read(this.f42301c, 0, 1);
        }
        if (read <= 0) {
            return -1;
        }
        byte b = this.f42301c[0];
        return b < 0 ? b + 256 : b;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized void reset() throws IOException {
        throw new IOException("mark/reset not supported");
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public long skip(long j) throws IOException {
        int read;
        if (j >= 0) {
            byte[] bArr = new byte[512];
            long j2 = j;
            while (j2 > 0 && (read = read(bArr, 0, (int) Math.min(bArr.length, j2))) != -1) {
                j2 -= read;
            }
            return j - j2;
        }
        throw new IllegalArgumentException("Negative skip length: " + j);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr, int i, int i2) throws IOException {
        if (bArr == null) {
            throw new NullPointerException();
        } else if (i < 0 || i2 < 0) {
            throw new IndexOutOfBoundsException();
        } else if (i > bArr.length || i + i2 > bArr.length) {
            throw new IndexOutOfBoundsException();
        } else if (i2 == 0) {
            return 0;
        } else {
            int i3 = 0;
            while (i3 == 0) {
                if (!this.f42299a.m2398b(this.f42302d)) {
                    byte[] bArr2 = new byte[this.f42300b ? 4096 : 8192];
                    int read = ((FilterInputStream) this).in.read(bArr2);
                    if (this.f42300b) {
                        this.f42299a.mo2396b(bArr2, 0, read, this.f42302d);
                    } else {
                        this.f42299a.mo2400a(bArr2, 0, read, this.f42302d);
                    }
                }
                i3 = this.f42299a.m2393c(bArr, i, i2, this.f42302d);
            }
            return i3;
        }
    }
}
