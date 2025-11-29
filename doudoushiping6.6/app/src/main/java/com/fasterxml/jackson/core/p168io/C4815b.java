package com.fasterxml.jackson.core.p168io;

import java.io.DataOutput;
import java.io.IOException;
import java.io.OutputStream;

/* renamed from: com.fasterxml.jackson.core.io.b */
/* loaded from: classes3.dex */
public class C4815b extends OutputStream {

    /* renamed from: a */
    protected final DataOutput f14369a;

    public C4815b(DataOutput dataOutput) {
        this.f14369a = dataOutput;
    }

    @Override // java.io.OutputStream
    public void write(int i) throws IOException {
        this.f14369a.write(i);
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr) throws IOException {
        this.f14369a.write(bArr, 0, bArr.length);
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i, int i2) throws IOException {
        this.f14369a.write(bArr, i, i2);
    }
}
