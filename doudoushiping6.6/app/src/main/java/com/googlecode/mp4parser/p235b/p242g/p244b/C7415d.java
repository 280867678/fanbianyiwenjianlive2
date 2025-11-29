package com.googlecode.mp4parser.p235b.p242g.p244b;

import java.nio.ByteBuffer;

/* renamed from: com.googlecode.mp4parser.b.g.b.d */
/* loaded from: classes4.dex */
public class C7415d extends AbstractC7412b {

    /* renamed from: a */
    public static final String f24723a = "roll";

    /* renamed from: b */
    private short f24724b;

    @Override // com.googlecode.mp4parser.p235b.p242g.p244b.AbstractC7412b
    /* renamed from: a */
    public String mo45296a() {
        return f24723a;
    }

    /* renamed from: c */
    public short m45316c() {
        return this.f24724b;
    }

    /* renamed from: a */
    public void m45317a(short s) {
        this.f24724b = s;
    }

    @Override // com.googlecode.mp4parser.p235b.p242g.p244b.AbstractC7412b
    /* renamed from: a */
    public void mo45295a(ByteBuffer byteBuffer) {
        this.f24724b = byteBuffer.getShort();
    }

    @Override // com.googlecode.mp4parser.p235b.p242g.p244b.AbstractC7412b
    /* renamed from: b */
    public ByteBuffer mo45292b() {
        ByteBuffer allocate = ByteBuffer.allocate(2);
        allocate.putShort(this.f24724b);
        allocate.rewind();
        return allocate;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && getClass() == obj.getClass() && this.f24724b == ((C7415d) obj).f24724b;
    }

    public int hashCode() {
        return this.f24724b;
    }
}
