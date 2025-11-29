package com.googlecode.mp4parser.p235b.p237b;

import java.nio.ByteBuffer;

/* renamed from: com.googlecode.mp4parser.b.b.ai */
/* loaded from: classes4.dex */
public class C7328ai extends AbstractC7354j {

    /* renamed from: d */
    int f24400d;

    /* renamed from: e */
    int f24401e;

    @Override // com.googlecode.mp4parser.p235b.p237b.AbstractC7354j
    /* renamed from: c */
    protected int mo45570c() {
        return 8;
    }

    public C7328ai() {
        super("trkn", 0);
    }

    /* renamed from: a */
    public int m45703a() {
        return this.f24400d;
    }

    /* renamed from: c */
    public void m45702c(int i) {
        this.f24400d = i;
    }

    /* renamed from: m */
    public int m45700m() {
        return this.f24401e;
    }

    /* renamed from: d */
    public void m45701d(int i) {
        this.f24401e = i;
    }

    @Override // com.googlecode.mp4parser.p235b.p237b.AbstractC7354j
    /* renamed from: b */
    protected byte[] mo45572b() {
        ByteBuffer allocate = ByteBuffer.allocate(8);
        allocate.putInt(this.f24400d);
        allocate.putInt(this.f24401e);
        return allocate.array();
    }

    @Override // com.googlecode.mp4parser.p235b.p237b.AbstractC7354j
    /* renamed from: c */
    protected void mo45569c(ByteBuffer byteBuffer) {
        this.f24400d = byteBuffer.getInt();
        this.f24401e = byteBuffer.getInt();
    }
}
