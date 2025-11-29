package com.github.penfeizhou.animation.p319io;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* renamed from: com.github.penfeizhou.animation.io.a */
/* loaded from: classes.dex */
public class C4228a implements Reader {

    /* renamed from: a */
    private final ByteBuffer f15889a;

    public C4228a(ByteBuffer byteBuffer) {
        this.f15889a = byteBuffer;
        byteBuffer.position(0);
    }

    @Override // com.github.penfeizhou.animation.p319io.Reader
    public int available() {
        return this.f15889a.limit() - this.f15889a.position();
    }

    @Override // com.github.penfeizhou.animation.p319io.Reader
    public void close() {
    }

    @Override // com.github.penfeizhou.animation.p319io.Reader
    public byte peek() {
        return this.f15889a.get();
    }

    @Override // com.github.penfeizhou.animation.p319io.Reader
    public int position() {
        return this.f15889a.position();
    }

    @Override // com.github.penfeizhou.animation.p319io.Reader
    public int read(byte[] bArr, int i, int i2) {
        this.f15889a.get(bArr, i, i2);
        return i2;
    }

    @Override // com.github.penfeizhou.animation.p319io.Reader
    public void reset() {
        this.f15889a.position(0);
    }

    @Override // com.github.penfeizhou.animation.p319io.Reader
    public long skip(long j) {
        ByteBuffer byteBuffer = this.f15889a;
        byteBuffer.position((int) (byteBuffer.position() + j));
        return j;
    }

    @Override // com.github.penfeizhou.animation.p319io.Reader
    public InputStream toInputStream() {
        return new ByteArrayInputStream(this.f15889a.array());
    }
}
