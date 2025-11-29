package com.github.penfeizhou.animation.p319io;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* renamed from: com.github.penfeizhou.animation.io.d */
/* loaded from: classes.dex */
public class C4231d extends FilterInputStream implements Reader {

    /* renamed from: a */
    private int f15892a;

    public C4231d(InputStream inputStream) {
        super(inputStream);
        try {
            inputStream.reset();
        } catch (IOException unused) {
        }
    }

    @Override // com.github.penfeizhou.animation.p319io.Reader
    public byte peek() {
        byte read = (byte) read();
        this.f15892a++;
        return read;
    }

    @Override // com.github.penfeizhou.animation.p319io.Reader
    public int position() {
        return this.f15892a;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream, com.github.penfeizhou.animation.p319io.Reader
    public int read(byte[] bArr, int i, int i2) {
        int read = super.read(bArr, i, i2);
        this.f15892a += Math.max(0, read);
        return read;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream, com.github.penfeizhou.animation.p319io.Reader
    public synchronized void reset() {
        super.reset();
        this.f15892a = 0;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream, com.github.penfeizhou.animation.p319io.Reader
    public long skip(long j) {
        long skip = super.skip(j);
        this.f15892a = (int) (this.f15892a + skip);
        return skip;
    }

    @Override // com.github.penfeizhou.animation.p319io.Reader
    public InputStream toInputStream() {
        return this;
    }
}
