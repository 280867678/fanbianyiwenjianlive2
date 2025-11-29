package com.amazonaws.services.p092s3.internal;

import com.amazonaws.AmazonClientException;
import com.amazonaws.internal.SdkDigestInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.security.MessageDigest;
import java.util.Arrays;

/* renamed from: com.amazonaws.services.s3.internal.DigestValidationInputStream */
/* loaded from: classes2.dex */
public class DigestValidationInputStream extends SdkDigestInputStream {

    /* renamed from: b */
    private byte[] f8377b;

    /* renamed from: c */
    private boolean f8378c = false;

    public DigestValidationInputStream(InputStream inputStream, MessageDigest messageDigest, byte[] bArr) {
        super(inputStream, messageDigest);
        this.f8377b = bArr;
    }

    @Override // java.security.DigestInputStream, java.io.FilterInputStream, java.io.InputStream
    public int read() throws IOException {
        int read = super.read();
        if (read == -1) {
            m63321b();
        }
        return read;
    }

    @Override // java.security.DigestInputStream, java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr, int i, int i2) throws IOException {
        int read = super.read(bArr, i, i2);
        if (read == -1) {
            m63321b();
        }
        return read;
    }

    /* renamed from: a */
    public byte[] m63322a() {
        return this.digest.digest();
    }

    /* renamed from: b */
    private void m63321b() {
        if (this.f8377b != null && !this.f8378c) {
            this.f8378c = true;
            if (!Arrays.equals(this.digest.digest(), this.f8377b)) {
                throw new AmazonClientException("Unable to verify integrity of data download.  Client calculated content hash didn't match hash calculated by Amazon S3.  The data may be corrupt.");
            }
        }
    }
}
