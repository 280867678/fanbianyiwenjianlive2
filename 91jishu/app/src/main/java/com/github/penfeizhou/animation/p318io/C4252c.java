package com.github.penfeizhou.animation.p318io;

import java.io.InputStream;

/* renamed from: com.github.penfeizhou.animation.io.c */
/* loaded from: classes.dex */
public class C4252c implements Reader {

    /* renamed from: a */
    protected Reader f15904a;

    public C4252c(Reader reader) {
        this.f15904a = reader;
    }

    @Override // com.github.penfeizhou.animation.p318io.Reader
    public int available() {
        return this.f15904a.available();
    }

    @Override // com.github.penfeizhou.animation.p318io.Reader
    public void close() {
        this.f15904a.close();
    }

    @Override // com.github.penfeizhou.animation.p318io.Reader
    public byte peek() {
        return this.f15904a.peek();
    }

    @Override // com.github.penfeizhou.animation.p318io.Reader
    public int position() {
        return this.f15904a.position();
    }

    @Override // com.github.penfeizhou.animation.p318io.Reader
    public int read(byte[] bArr, int i, int i2) {
        return this.f15904a.read(bArr, i, i2);
    }

    @Override // com.github.penfeizhou.animation.p318io.Reader
    public void reset() {
        this.f15904a.reset();
    }

    @Override // com.github.penfeizhou.animation.p318io.Reader
    public long skip(long j) {
        return this.f15904a.skip(j);
    }

    @Override // com.github.penfeizhou.animation.p318io.Reader
    public InputStream toInputStream() {
        reset();
        return this.f15904a.toInputStream();
    }
}
