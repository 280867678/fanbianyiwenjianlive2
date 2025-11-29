package com.p117c.p118a.p119a;

import com.googlecode.mp4parser.AbstractC7231a;
import java.nio.ByteBuffer;

/* renamed from: com.c.a.a.z */
/* loaded from: classes2.dex */
public class C3922z extends AbstractC7231a {

    /* renamed from: b */
    public static final String f11580b = "idat";

    /* renamed from: a */
    ByteBuffer f11581a = ByteBuffer.allocate(0);

    public C3922z() {
        super(f11580b);
    }

    /* renamed from: a */
    public ByteBuffer m57297a() {
        return this.f11581a;
    }

    /* renamed from: c */
    public void m57296c(ByteBuffer byteBuffer) {
        this.f11581a = byteBuffer;
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: d */
    protected long mo45215d() {
        return this.f11581a.limit();
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: a */
    public void mo45217a(ByteBuffer byteBuffer) {
        this.f11581a = byteBuffer.slice();
        byteBuffer.position(byteBuffer.position() + byteBuffer.remaining());
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: b */
    protected void mo45216b(ByteBuffer byteBuffer) {
        byteBuffer.put(this.f11581a);
    }
}
