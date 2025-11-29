package com.github.penfeizhou.animation.p318io;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* renamed from: com.github.penfeizhou.animation.io.d */
/* loaded from: classes.dex */
public class C4253d extends FilterInputStream implements Reader {

    /* renamed from: a */
    private int f15905a;

    public C4253d(InputStream inputStream) {
        super(inputStream);
        try {
            inputStream.reset();
        } catch (IOException unused) {
        }
    }

    @Override // com.github.penfeizhou.animation.p318io.Reader
    public byte peek() {
        byte read = (byte) read();
        this.f15905a++;
        return read;
    }

    @Override // com.github.penfeizhou.animation.p318io.Reader
    public int position() {
        return this.f15905a;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream, com.github.penfeizhou.animation.p318io.Reader
    public int read(byte[] bArr, int i, int i2) {
        int read = super.read(bArr, i, i2);
        this.f15905a += Math.max(0, read);
        return read;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream, com.github.penfeizhou.animation.p318io.Reader
    public synchronized void reset() {
        super.reset();
        this.f15905a = 0;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream, com.github.penfeizhou.animation.p318io.Reader
    public long skip(long j) {
        long skip = super.skip(j);
        this.f15905a = (int) (this.f15905a + skip);
        return skip;
    }

    @Override // com.github.penfeizhou.animation.p318io.Reader
    public InputStream toInputStream() {
        return this;
    }
}
