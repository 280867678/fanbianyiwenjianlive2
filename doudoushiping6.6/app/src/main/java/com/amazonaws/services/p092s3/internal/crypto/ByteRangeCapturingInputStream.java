package com.amazonaws.services.p092s3.internal.crypto;

import com.amazonaws.internal.SdkFilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* renamed from: com.amazonaws.services.s3.internal.crypto.ByteRangeCapturingInputStream */
/* loaded from: classes2.dex */
public class ByteRangeCapturingInputStream extends SdkFilterInputStream {

    /* renamed from: a */
    private final long f8458a;

    /* renamed from: b */
    private final long f8459b;

    /* renamed from: c */
    private long f8460c;

    /* renamed from: d */
    private int f8461d = 0;

    /* renamed from: e */
    private final byte[] f8462e;

    /* renamed from: f */
    private long f8463f;

    /* renamed from: g */
    private int f8464g;

    public ByteRangeCapturingInputStream(InputStream inputStream, long j, long j2) {
        super(inputStream);
        if (j < j2) {
            this.f8458a = j;
            this.f8459b = j2;
            this.f8462e = new byte[(int) (j2 - j)];
            return;
        }
        throw new IllegalArgumentException("Invalid byte range specified: the starting position must be less than the ending position");
    }

    /* renamed from: a */
    public byte[] m63224a() {
        return this.f8462e;
    }

    @Override // com.amazonaws.internal.SdkFilterInputStream, java.io.FilterInputStream, java.io.InputStream
    public int read() throws IOException {
        int read = super.read();
        if (read == -1) {
            return -1;
        }
        long j = this.f8460c;
        if (j >= this.f8458a && j <= this.f8459b) {
            byte[] bArr = this.f8462e;
            int i = this.f8461d;
            this.f8461d = i + 1;
            bArr[i] = (byte) read;
        }
        this.f8460c++;
        return read;
    }

    @Override // com.amazonaws.internal.SdkFilterInputStream, java.io.FilterInputStream, java.io.InputStream
    public synchronized void mark(int i) {
        super.mark(i);
        if (markSupported()) {
            this.f8463f = this.f8460c;
            this.f8464g = this.f8461d;
        }
    }

    @Override // com.amazonaws.internal.SdkFilterInputStream, java.io.FilterInputStream, java.io.InputStream
    public synchronized void reset() throws IOException {
        super.reset();
        if (markSupported()) {
            this.f8460c = this.f8463f;
            this.f8461d = this.f8464g;
        }
    }

    @Override // com.amazonaws.internal.SdkFilterInputStream, java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr, int i, int i2) throws IOException {
        int read = super.read(bArr, i, i2);
        if (read == -1) {
            return -1;
        }
        long j = this.f8460c;
        long j2 = read;
        if (j + j2 >= this.f8458a && j <= this.f8459b) {
            for (int i3 = 0; i3 < read; i3++) {
                long j3 = this.f8460c;
                long j4 = i3;
                if (j3 + j4 >= this.f8458a && j3 + j4 < this.f8459b) {
                    byte[] bArr2 = this.f8462e;
                    int i4 = this.f8461d;
                    this.f8461d = i4 + 1;
                    bArr2[i4] = bArr[i + i3];
                }
            }
        }
        this.f8460c += j2;
        return read;
    }
}
