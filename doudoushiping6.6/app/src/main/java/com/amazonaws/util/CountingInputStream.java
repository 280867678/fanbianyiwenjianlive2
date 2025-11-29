package com.amazonaws.util;

import com.amazonaws.internal.SdkFilterInputStream;
import java.io.IOException;
import java.io.InputStream;

@Deprecated
/* loaded from: classes2.dex */
public class CountingInputStream extends SdkFilterInputStream {

    /* renamed from: a */
    private long f9161a = 0;

    public CountingInputStream(InputStream inputStream) {
        super(inputStream);
    }

    /* renamed from: a */
    public long m61959a() {
        return this.f9161a;
    }

    @Override // com.amazonaws.internal.SdkFilterInputStream, java.io.FilterInputStream, java.io.InputStream
    public int read() throws IOException {
        int read = super.read();
        this.f9161a += read >= 0 ? 1L : 0L;
        return read;
    }

    @Override // com.amazonaws.internal.SdkFilterInputStream, java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr, int i, int i2) throws IOException {
        int read = super.read(bArr, i, i2);
        this.f9161a += read >= 0 ? read : 0L;
        return read;
    }
}
