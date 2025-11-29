package com.github.penfeizhou.animation.p323io;

import java.io.InputStream;

/* renamed from: com.github.penfeizhou.animation.io.c */
/* loaded from: classes.dex */
public class C4325c implements Reader {

    /* renamed from: a */
    protected Reader f16077a;

    public C4325c(Reader reader) {
        this.f16077a = reader;
    }

    @Override // com.github.penfeizhou.animation.p323io.Reader
    public int available() {
        return this.f16077a.available();
    }

    @Override // com.github.penfeizhou.animation.p323io.Reader
    public void close() {
        this.f16077a.close();
    }

    @Override // com.github.penfeizhou.animation.p323io.Reader
    public byte peek() {
        return this.f16077a.peek();
    }

    @Override // com.github.penfeizhou.animation.p323io.Reader
    public int position() {
        return this.f16077a.position();
    }

    @Override // com.github.penfeizhou.animation.p323io.Reader
    public int read(byte[] bArr, int i, int i2) {
        return this.f16077a.read(bArr, i, i2);
    }

    @Override // com.github.penfeizhou.animation.p323io.Reader
    public void reset() {
        this.f16077a.reset();
    }

    @Override // com.github.penfeizhou.animation.p323io.Reader
    public long skip(long j) {
        return this.f16077a.skip(j);
    }

    @Override // com.github.penfeizhou.animation.p323io.Reader
    public InputStream toInputStream() {
        reset();
        return this.f16077a.toInputStream();
    }
}
