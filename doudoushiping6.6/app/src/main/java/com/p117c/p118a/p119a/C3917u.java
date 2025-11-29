package com.p117c.p118a.p119a;

import com.googlecode.mp4parser.AbstractC7231a;
import java.nio.ByteBuffer;

/* renamed from: com.c.a.a.u */
/* loaded from: classes2.dex */
public class C3917u extends AbstractC7231a {

    /* renamed from: a */
    public static final String f11561a = "skip";

    /* renamed from: b */
    byte[] f11562b;

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: d */
    protected long mo45215d() {
        return this.f11562b.length;
    }

    public C3917u() {
        super(f11561a);
    }

    /* renamed from: a */
    public void m57311a(byte[] bArr) {
        this.f11562b = bArr;
    }

    /* renamed from: a */
    public byte[] m57312a() {
        return this.f11562b;
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: a */
    public void mo45217a(ByteBuffer byteBuffer) {
        this.f11562b = new byte[byteBuffer.remaining()];
        byteBuffer.get(this.f11562b);
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: b */
    protected void mo45216b(ByteBuffer byteBuffer) {
        byteBuffer.put(this.f11562b);
    }

    public String toString() {
        return "FreeSpaceBox[size=" + this.f11562b.length + ";type=" + mo44135h() + "]";
    }
}
