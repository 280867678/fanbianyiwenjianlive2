package com.fasterxml.jackson.databind.util;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;

/* renamed from: com.fasterxml.jackson.databind.util.f */
/* loaded from: classes4.dex */
public class C5104f extends OutputStream {

    /* renamed from: a */
    protected final ByteBuffer f15056a;

    public C5104f(ByteBuffer byteBuffer) {
        this.f15056a = byteBuffer;
    }

    @Override // java.io.OutputStream
    public void write(int i) throws IOException {
        this.f15056a.put((byte) i);
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i, int i2) throws IOException {
        this.f15056a.put(bArr, i, i2);
    }
}
