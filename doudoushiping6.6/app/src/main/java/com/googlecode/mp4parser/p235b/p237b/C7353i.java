package com.googlecode.mp4parser.p235b.p237b;

import java.nio.ByteBuffer;

/* renamed from: com.googlecode.mp4parser.b.b.i */
/* loaded from: classes4.dex */
public class C7353i extends AbstractC7354j {

    /* renamed from: d */
    private static final int f24467d = 13;

    /* renamed from: e */
    private static final int f24468e = 14;

    /* renamed from: f */
    private byte[] f24469f;

    public C7353i() {
        super("covr", 1);
    }

    /* renamed from: a */
    public byte[] m45593a() {
        return this.f24469f;
    }

    /* renamed from: a */
    public void m45592a(byte[] bArr) {
        m45591a(bArr, 13);
    }

    /* renamed from: b */
    public void m45590b(byte[] bArr) {
        m45591a(bArr, 14);
    }

    @Override // com.googlecode.mp4parser.p235b.p237b.AbstractC7354j
    /* renamed from: b */
    protected byte[] mo45572b() {
        return this.f24469f;
    }

    @Override // com.googlecode.mp4parser.p235b.p237b.AbstractC7354j
    /* renamed from: c */
    protected void mo45569c(ByteBuffer byteBuffer) {
        this.f24469f = new byte[byteBuffer.limit()];
        byteBuffer.get(this.f24469f);
    }

    @Override // com.googlecode.mp4parser.p235b.p237b.AbstractC7354j
    /* renamed from: c */
    protected int mo45570c() {
        return this.f24469f.length;
    }

    /* renamed from: a */
    private void m45591a(byte[] bArr, int i) {
        this.f24469f = bArr;
        this.f24471a = i;
    }
}
