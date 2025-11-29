package com.amazonaws.util;

import com.amazonaws.internal.SdkFilterInputStream;
import java.io.IOException;
import java.io.InputStream;

@Deprecated
public class CountingInputStream extends SdkFilterInputStream {
    private long byteCount = 0;

    public CountingInputStream(InputStream inputStream) {
        super(inputStream);
    }

    public long getByteCount() {
        return this.byteCount;
    }

    @Override // java.io.FilterInputStream, com.amazonaws.internal.SdkFilterInputStream, java.io.InputStream
    public int read() throws IOException {
        int read = super.read();
        this.byteCount += read >= 0 ? 1 : 0;
        return read;
    }

    @Override // java.io.FilterInputStream, com.amazonaws.internal.SdkFilterInputStream, java.io.InputStream
    public int read(byte[] bArr, int i, int i2) throws IOException {
        int read = super.read(bArr, i, i2);
        this.byteCount += read >= 0 ? (long) read : 0;
        return read;
    }
}
