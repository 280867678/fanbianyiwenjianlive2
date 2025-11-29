package com.bumptech.glide.util;

import androidx.annotation.NonNull;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes.dex */
public final class ContentLengthInputStream extends FilterInputStream {

    /* renamed from: a */
    public final long f12352a;

    /* renamed from: b */
    public int f12353b;

    public ContentLengthInputStream(@NonNull InputStream inputStream, long j) {
        super(inputStream);
        this.f12352a = j;
    }

    @NonNull
    /* renamed from: a */
    public static InputStream m32103a(@NonNull InputStream inputStream, long j) {
        return new ContentLengthInputStream(inputStream, j);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int available() throws IOException {
        return (int) Math.max(this.f12352a - this.f12353b, ((FilterInputStream) this).in.available());
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int read() throws IOException {
        int read;
        read = super.read();
        m32104a(read >= 0 ? 1 : -1);
        return read;
    }

    /* renamed from: a */
    public final int m32104a(int i) throws IOException {
        if (i >= 0) {
            this.f12353b += i;
        } else if (this.f12352a - this.f12353b > 0) {
            throw new IOException("Failed to read all expected data, expected: " + this.f12352a + ", but read: " + this.f12353b);
        }
        return i;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr) throws IOException {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int read(byte[] bArr, int i, int i2) throws IOException {
        int read;
        read = super.read(bArr, i, i2);
        m32104a(read);
        return read;
    }
}
