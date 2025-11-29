package com.p117c.p118a.p119a;

import com.googlecode.mp4parser.AbstractC7231a;
import java.nio.ByteBuffer;

/* renamed from: com.c.a.a.bj */
/* loaded from: classes2.dex */
public class C3857bj extends AbstractC7231a {

    /* renamed from: a */
    ByteBuffer f11337a;

    public C3857bj(String str) {
        super(str);
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: d */
    protected long mo45215d() {
        return this.f11337a.limit();
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: a */
    public void mo45217a(ByteBuffer byteBuffer) {
        this.f11337a = byteBuffer;
        byteBuffer.position(byteBuffer.position() + byteBuffer.remaining());
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: b */
    protected void mo45216b(ByteBuffer byteBuffer) {
        this.f11337a.rewind();
        byteBuffer.put(this.f11337a);
    }

    /* renamed from: a */
    public ByteBuffer m57622a() {
        return this.f11337a;
    }

    /* renamed from: c */
    public void m57621c(ByteBuffer byteBuffer) {
        this.f11337a = byteBuffer;
    }
}
