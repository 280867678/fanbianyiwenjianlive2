package com.amazonaws.services.p092s3.internal;

import com.amazonaws.internal.SdkFilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* renamed from: com.amazonaws.services.s3.internal.InputSubstream */
/* loaded from: classes2.dex */
public final class InputSubstream extends SdkFilterInputStream {

    /* renamed from: b */
    private final long f8380b;

    /* renamed from: c */
    private final long f8381c;

    /* renamed from: d */
    private final boolean f8382d;

    /* renamed from: e */
    private long f8383e = 0;

    /* renamed from: a */
    private long f8379a = 0;

    public InputSubstream(InputStream inputStream, long j, long j2, boolean z) {
        super(inputStream);
        this.f8381c = j2;
        this.f8380b = j;
        this.f8382d = z;
    }

    @Override // com.amazonaws.internal.SdkFilterInputStream, java.io.FilterInputStream, java.io.InputStream
    public int read() throws IOException {
        byte[] bArr = new byte[1];
        int read = read(bArr, 0, 1);
        return read == -1 ? read : bArr[0];
    }

    @Override // com.amazonaws.internal.SdkFilterInputStream, java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr, int i, int i2) throws IOException {
        long j;
        long j2;
        while (true) {
            j = this.f8379a;
            j2 = this.f8380b;
            if (j >= j2) {
                break;
            }
            this.f8379a += super.skip(j2 - j);
        }
        long j3 = (this.f8381c + j2) - j;
        if (j3 <= 0) {
            return -1;
        }
        int read = super.read(bArr, i, (int) Math.min(i2, j3));
        this.f8379a += read;
        return read;
    }

    @Override // com.amazonaws.internal.SdkFilterInputStream, java.io.FilterInputStream, java.io.InputStream
    public synchronized void mark(int i) {
        this.f8383e = this.f8379a;
        super.mark(i);
    }

    @Override // com.amazonaws.internal.SdkFilterInputStream, java.io.FilterInputStream, java.io.InputStream
    public synchronized void reset() throws IOException {
        this.f8379a = this.f8383e;
        super.reset();
    }

    @Override // com.amazonaws.internal.SdkFilterInputStream, java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.f8382d) {
            super.close();
        }
    }

    @Override // com.amazonaws.internal.SdkFilterInputStream, java.io.FilterInputStream, java.io.InputStream
    public int available() throws IOException {
        long j;
        long j2 = this.f8379a;
        long j3 = this.f8380b;
        if (j2 < j3) {
            j = this.f8381c;
        } else {
            j = (this.f8381c + j3) - j2;
        }
        return (int) Math.min(j, super.available());
    }
}
