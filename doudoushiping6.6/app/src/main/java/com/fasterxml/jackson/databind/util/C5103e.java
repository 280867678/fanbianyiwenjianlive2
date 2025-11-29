package com.fasterxml.jackson.databind.util;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* renamed from: com.fasterxml.jackson.databind.util.e */
/* loaded from: classes4.dex */
public class C5103e extends InputStream {

    /* renamed from: a */
    protected final ByteBuffer f15055a;

    public C5103e(ByteBuffer byteBuffer) {
        this.f15055a = byteBuffer;
    }

    @Override // java.io.InputStream
    public int available() {
        return this.f15055a.remaining();
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        if (this.f15055a.hasRemaining()) {
            return this.f15055a.get() & 255;
        }
        return -1;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i, int i2) throws IOException {
        if (!this.f15055a.hasRemaining()) {
            return -1;
        }
        int min = Math.min(i2, this.f15055a.remaining());
        this.f15055a.get(bArr, i, min);
        return min;
    }
}
