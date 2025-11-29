package com.github.penfeizhou.animation.p323io;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* renamed from: com.github.penfeizhou.animation.io.a */
/* loaded from: classes.dex */
public class C4323a implements Reader {

    /* renamed from: a */
    private final ByteBuffer f16075a;

    public C4323a(ByteBuffer byteBuffer) {
        this.f16075a = byteBuffer;
        byteBuffer.position(0);
    }

    @Override // com.github.penfeizhou.animation.p323io.Reader
    public int available() {
        return this.f16075a.limit() - this.f16075a.position();
    }

    @Override // com.github.penfeizhou.animation.p323io.Reader
    public void close() {
    }

    @Override // com.github.penfeizhou.animation.p323io.Reader
    public byte peek() {
        return this.f16075a.get();
    }

    @Override // com.github.penfeizhou.animation.p323io.Reader
    public int position() {
        return this.f16075a.position();
    }

    @Override // com.github.penfeizhou.animation.p323io.Reader
    public int read(byte[] bArr, int i, int i2) {
        this.f16075a.get(bArr, i, i2);
        return i2;
    }

    @Override // com.github.penfeizhou.animation.p323io.Reader
    public void reset() {
        this.f16075a.position(0);
    }

    @Override // com.github.penfeizhou.animation.p323io.Reader
    public long skip(long j) {
        ByteBuffer byteBuffer = this.f16075a;
        byteBuffer.position((int) (byteBuffer.position() + j));
        return j;
    }

    @Override // com.github.penfeizhou.animation.p323io.Reader
    public InputStream toInputStream() {
        return new ByteArrayInputStream(this.f16075a.array());
    }
}
