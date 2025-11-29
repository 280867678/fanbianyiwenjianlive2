package com.amazonaws.util;

import com.amazonaws.AmazonClientException;
import com.amazonaws.internal.SdkFilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes2.dex */
public class LengthCheckInputStream extends SdkFilterInputStream {

    /* renamed from: a */
    public static final boolean f9184a = true;

    /* renamed from: b */
    public static final boolean f9185b = false;

    /* renamed from: c */
    private final long f9186c;

    /* renamed from: d */
    private final boolean f9187d;

    /* renamed from: e */
    private long f9188e;

    /* renamed from: f */
    private long f9189f;

    public LengthCheckInputStream(InputStream inputStream, long j, boolean z) {
        super(inputStream);
        if (j >= 0) {
            this.f9186c = j;
            this.f9187d = z;
            return;
        }
        throw new IllegalArgumentException();
    }

    @Override // com.amazonaws.internal.SdkFilterInputStream, java.io.FilterInputStream, java.io.InputStream
    public int read() throws IOException {
        int read = super.read();
        if (read >= 0) {
            this.f9188e++;
        }
        m61925a(read == -1);
        return read;
    }

    @Override // com.amazonaws.internal.SdkFilterInputStream, java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr, int i, int i2) throws IOException {
        int read = super.read(bArr, i, i2);
        this.f9188e += read >= 0 ? read : 0L;
        m61925a(read == -1);
        return read;
    }

    @Override // com.amazonaws.internal.SdkFilterInputStream, java.io.FilterInputStream, java.io.InputStream
    public void mark(int i) {
        super.mark(i);
        this.f9189f = this.f9188e;
    }

    @Override // com.amazonaws.internal.SdkFilterInputStream, java.io.FilterInputStream, java.io.InputStream
    public void reset() throws IOException {
        super.reset();
        if (super.markSupported()) {
            this.f9188e = this.f9189f;
        }
    }

    /* renamed from: a */
    private void m61925a(boolean z) {
        if (z) {
            if (this.f9188e != this.f9186c) {
                throw new AmazonClientException("Data read (" + this.f9188e + ") has a different length than the expected (" + this.f9186c + ")");
            }
        } else if (this.f9188e > this.f9186c) {
            throw new AmazonClientException("More data read (" + this.f9188e + ") than expected (" + this.f9186c + ")");
        }
    }

    @Override // com.amazonaws.internal.SdkFilterInputStream, java.io.FilterInputStream, java.io.InputStream
    public long skip(long j) throws IOException {
        long skip = super.skip(j);
        if (this.f9187d && skip > 0) {
            this.f9188e += skip;
            m61925a(false);
        }
        return skip;
    }
}
