package com.p117c.p118a.p119a;

import com.googlecode.mp4parser.AbstractC7231a;
import java.nio.ByteBuffer;

/* renamed from: com.c.a.a.bk */
/* loaded from: classes2.dex */
public class C3858bk extends AbstractC7231a {

    /* renamed from: b */
    public static final String f11338b = "uuid";

    /* renamed from: a */
    byte[] f11339a;

    public C3858bk(byte[] bArr) {
        super(f11338b, bArr);
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: d */
    protected long mo45215d() {
        return this.f11339a.length;
    }

    public String toString() {
        return "UserBox[type=" + mo44135h() + ";userType=" + new String(mo45268w()) + ";contentLength=" + this.f11339a.length + "]";
    }

    /* renamed from: a */
    public byte[] m57620a() {
        return this.f11339a;
    }

    /* renamed from: a */
    public void m57619a(byte[] bArr) {
        this.f11339a = bArr;
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: a */
    public void mo45217a(ByteBuffer byteBuffer) {
        this.f11339a = new byte[byteBuffer.remaining()];
        byteBuffer.get(this.f11339a);
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: b */
    protected void mo45216b(ByteBuffer byteBuffer) {
        byteBuffer.put(this.f11339a);
    }
}
