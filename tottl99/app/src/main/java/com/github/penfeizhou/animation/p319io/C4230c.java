package com.github.penfeizhou.animation.p319io;

import java.io.InputStream;

/* renamed from: com.github.penfeizhou.animation.io.c */
/* loaded from: classes.dex */
public class C4230c implements Reader {

    /* renamed from: a */
    protected Reader f15891a;

    public C4230c(Reader reader) {
        this.f15891a = reader;
    }

    @Override // com.github.penfeizhou.animation.p319io.Reader
    public int available() {
        return this.f15891a.available();
    }

    @Override // com.github.penfeizhou.animation.p319io.Reader
    public void close() {
        this.f15891a.close();
    }

    @Override // com.github.penfeizhou.animation.p319io.Reader
    public byte peek() {
        return this.f15891a.peek();
    }

    @Override // com.github.penfeizhou.animation.p319io.Reader
    public int position() {
        return this.f15891a.position();
    }

    @Override // com.github.penfeizhou.animation.p319io.Reader
    public int read(byte[] bArr, int i, int i2) {
        return this.f15891a.read(bArr, i, i2);
    }

    @Override // com.github.penfeizhou.animation.p319io.Reader
    public void reset() {
        this.f15891a.reset();
    }

    @Override // com.github.penfeizhou.animation.p319io.Reader
    public long skip(long j) {
        return this.f15891a.skip(j);
    }

    @Override // com.github.penfeizhou.animation.p319io.Reader
    public InputStream toInputStream() {
        reset();
        return this.f15891a.toInputStream();
    }
}
