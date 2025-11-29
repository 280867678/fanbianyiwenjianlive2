package tencent.p118d3;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import tencent.p583s1.outline;

/* renamed from: tencent.d3.c */
/* loaded from: classes.dex */
public final class ContentLengthInputStream extends FilterInputStream {

    /* renamed from: a */
    public final long f7194a;

    /* renamed from: b */
    public int f7195b;

    public ContentLengthInputStream(InputStream inputStream, long j) {
        super(inputStream);
        this.f7194a = j;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int available() {
        return (int) Math.max(this.f7194a - this.f7195b, ((FilterInputStream) this).in.available());
    }

    /* renamed from: b */
    public final int m9264b(int i) {
        if (i >= 0) {
            this.f7195b += i;
        } else if (this.f7194a - this.f7195b > 0) {
            StringBuilder T = outline.m3646T("Failed to read all expected data, expected: ");
            T.append(this.f7194a);
            T.append(", but read: ");
            T.append(this.f7195b);
            throw new IOException(T.toString());
        }
        return i;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int read() {
        int read;
        read = super.read();
        m9264b(read >= 0 ? 1 : -1);
        return read;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr) {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int read(byte[] bArr, int i, int i2) {
        int read;
        read = super.read(bArr, i, i2);
        m9264b(read);
        return read;
    }
}
