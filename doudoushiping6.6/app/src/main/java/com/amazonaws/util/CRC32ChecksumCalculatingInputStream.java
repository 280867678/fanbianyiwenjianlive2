package com.amazonaws.util;

import com.amazonaws.internal.SdkFilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.zip.CRC32;

/* loaded from: classes2.dex */
public class CRC32ChecksumCalculatingInputStream extends SdkFilterInputStream {

    /* renamed from: a */
    private CRC32 f9157a = new CRC32();

    public CRC32ChecksumCalculatingInputStream(InputStream inputStream) {
        super(inputStream);
    }

    /* renamed from: a */
    public long m61966a() {
        return this.f9157a.getValue();
    }

    @Override // com.amazonaws.internal.SdkFilterInputStream, java.io.FilterInputStream, java.io.InputStream
    public synchronized void reset() throws IOException {
        m65899f();
        this.f9157a.reset();
        this.in.reset();
    }

    @Override // com.amazonaws.internal.SdkFilterInputStream, java.io.FilterInputStream, java.io.InputStream
    public int read() throws IOException {
        m65899f();
        int read = this.in.read();
        if (read != -1) {
            this.f9157a.update(read);
        }
        return read;
    }

    @Override // com.amazonaws.internal.SdkFilterInputStream, java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr, int i, int i2) throws IOException {
        m65899f();
        int read = this.in.read(bArr, i, i2);
        if (read != -1) {
            this.f9157a.update(bArr, i, read);
        }
        return read;
    }
}
