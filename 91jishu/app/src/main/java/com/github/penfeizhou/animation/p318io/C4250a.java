package com.github.penfeizhou.animation.p318io;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* renamed from: com.github.penfeizhou.animation.io.a */
/* loaded from: classes.dex */
public class C4250a implements Reader {

    /* renamed from: a */
    private final ByteBuffer f15902a;

    public C4250a(ByteBuffer byteBuffer) {
        this.f15902a = byteBuffer;
        byteBuffer.position(0);
    }

    @Override // com.github.penfeizhou.animation.p318io.Reader
    public int available() {
        return this.f15902a.limit() - this.f15902a.position();
    }

    @Override // com.github.penfeizhou.animation.p318io.Reader
    public void close() {
    }

    @Override // com.github.penfeizhou.animation.p318io.Reader
    public byte peek() {
        return this.f15902a.get();
    }

    @Override // com.github.penfeizhou.animation.p318io.Reader
    public int position() {
        return this.f15902a.position();
    }

    @Override // com.github.penfeizhou.animation.p318io.Reader
    public int read(byte[] bArr, int i, int i2) {
        this.f15902a.get(bArr, i, i2);
        return i2;
    }

    @Override // com.github.penfeizhou.animation.p318io.Reader
    public void reset() {
        this.f15902a.position(0);
    }

    @Override // com.github.penfeizhou.animation.p318io.Reader
    public long skip(long j) {
        ByteBuffer byteBuffer = this.f15902a;
        byteBuffer.position((int) (byteBuffer.position() + j));
        return j;
    }

    @Override // com.github.penfeizhou.animation.p318io.Reader
    public InputStream toInputStream() {
        return new ByteArrayInputStream(this.f15902a.array());
    }
}
