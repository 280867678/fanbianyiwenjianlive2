package com.googlecode.mp4parser.p235b.p237b;

import java.nio.ByteBuffer;

/* renamed from: com.googlecode.mp4parser.b.b.l */
/* loaded from: classes4.dex */
public class C7356l extends AbstractC7354j {

    /* renamed from: d */
    int f24474d;

    /* renamed from: e */
    short f24475e;

    @Override // com.googlecode.mp4parser.p235b.p237b.AbstractC7354j
    /* renamed from: c */
    protected int mo45570c() {
        return 6;
    }

    public C7356l() {
        super("disk", 0);
    }

    /* renamed from: a */
    public int m45581a() {
        return this.f24474d;
    }

    /* renamed from: c */
    public void m45579c(int i) {
        this.f24474d = i;
    }

    /* renamed from: m */
    public short m45578m() {
        return this.f24475e;
    }

    /* renamed from: a */
    public void m45580a(short s) {
        this.f24475e = s;
    }

    @Override // com.googlecode.mp4parser.p235b.p237b.AbstractC7354j
    /* renamed from: b */
    protected byte[] mo45572b() {
        ByteBuffer allocate = ByteBuffer.allocate(6);
        allocate.putInt(this.f24474d);
        allocate.putShort(this.f24475e);
        return allocate.array();
    }

    @Override // com.googlecode.mp4parser.p235b.p237b.AbstractC7354j
    /* renamed from: c */
    protected void mo45569c(ByteBuffer byteBuffer) {
        this.f24474d = byteBuffer.getInt();
        this.f24475e = byteBuffer.getShort();
    }
}
