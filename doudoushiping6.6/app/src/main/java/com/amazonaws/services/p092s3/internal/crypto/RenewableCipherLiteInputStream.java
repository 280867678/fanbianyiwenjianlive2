package com.amazonaws.services.p092s3.internal.crypto;

import java.io.IOException;
import java.io.InputStream;

@Deprecated
/* renamed from: com.amazonaws.services.s3.internal.crypto.RenewableCipherLiteInputStream */
/* loaded from: classes2.dex */
public final class RenewableCipherLiteInputStream extends CipherLiteInputStream {

    /* renamed from: a */
    private boolean f8542a;

    public RenewableCipherLiteInputStream(InputStream inputStream, CipherLite cipherLite) {
        super(inputStream, cipherLite);
    }

    public RenewableCipherLiteInputStream(InputStream inputStream, CipherLite cipherLite, int i) {
        super(inputStream, cipherLite, i);
    }

    public RenewableCipherLiteInputStream(InputStream inputStream, CipherLite cipherLite, int i, boolean z, boolean z2) {
        super(inputStream, cipherLite, i, z, z2);
    }

    protected RenewableCipherLiteInputStream(InputStream inputStream) {
        super(inputStream);
    }

    @Override // com.amazonaws.services.p092s3.internal.crypto.CipherLiteInputStream, com.amazonaws.internal.SdkFilterInputStream, java.io.FilterInputStream, java.io.InputStream
    public boolean markSupported() {
        m65899f();
        return this.in.markSupported();
    }

    @Override // com.amazonaws.services.p092s3.internal.crypto.CipherLiteInputStream, com.amazonaws.internal.SdkFilterInputStream, java.io.FilterInputStream, java.io.InputStream
    public void mark(int i) {
        m65899f();
        if (!this.f8542a) {
            this.in.mark(i);
            return;
        }
        throw new UnsupportedOperationException("Marking is only supported before your first call to read or skip.");
    }

    @Override // com.amazonaws.services.p092s3.internal.crypto.CipherLiteInputStream, com.amazonaws.internal.SdkFilterInputStream, java.io.FilterInputStream, java.io.InputStream
    public void reset() throws IOException {
        m65899f();
        this.in.reset();
        m63205b();
        m63206a();
        this.f8542a = false;
    }

    @Override // com.amazonaws.services.p092s3.internal.crypto.CipherLiteInputStream, com.amazonaws.internal.SdkFilterInputStream, java.io.FilterInputStream, java.io.InputStream
    public int read() throws IOException {
        this.f8542a = true;
        return super.read();
    }

    @Override // com.amazonaws.services.p092s3.internal.crypto.CipherLiteInputStream, java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr) throws IOException {
        this.f8542a = true;
        return super.read(bArr);
    }

    @Override // com.amazonaws.services.p092s3.internal.crypto.CipherLiteInputStream, com.amazonaws.internal.SdkFilterInputStream, java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr, int i, int i2) throws IOException {
        this.f8542a = true;
        return super.read(bArr, i, i2);
    }

    @Override // com.amazonaws.services.p092s3.internal.crypto.CipherLiteInputStream, com.amazonaws.internal.SdkFilterInputStream, java.io.FilterInputStream, java.io.InputStream
    public long skip(long j) throws IOException {
        this.f8542a = true;
        return super.skip(j);
    }
}
