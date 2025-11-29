package com.googlecode.mp4parser.p235b.p242g.p244b;

import com.p117c.p118a.C3926e;
import java.nio.ByteBuffer;

/* renamed from: com.googlecode.mp4parser.b.g.b.h */
/* loaded from: classes4.dex */
public class C7420h extends AbstractC7412b {

    /* renamed from: a */
    private ByteBuffer f24737a;

    /* renamed from: b */
    private String f24738b;

    public C7420h(String str) {
        this.f24738b = str;
    }

    @Override // com.googlecode.mp4parser.p235b.p242g.p244b.AbstractC7412b
    /* renamed from: a */
    public String mo45296a() {
        return this.f24738b;
    }

    /* renamed from: c */
    public ByteBuffer m45297c() {
        return this.f24737a;
    }

    /* renamed from: b */
    public void m45298b(ByteBuffer byteBuffer) {
        this.f24737a = (ByteBuffer) byteBuffer.duplicate().rewind();
    }

    @Override // com.googlecode.mp4parser.p235b.p242g.p244b.AbstractC7412b
    /* renamed from: a */
    public void mo45295a(ByteBuffer byteBuffer) {
        this.f24737a = (ByteBuffer) byteBuffer.duplicate().rewind();
    }

    @Override // com.googlecode.mp4parser.p235b.p242g.p244b.AbstractC7412b
    /* renamed from: b */
    public ByteBuffer mo45292b() {
        return this.f24737a.duplicate();
    }

    public String toString() {
        ByteBuffer duplicate = this.f24737a.duplicate();
        duplicate.rewind();
        byte[] bArr = new byte[duplicate.limit()];
        duplicate.get(bArr);
        return "UnknownEntry{content=" + C3926e.m57290a(bArr) + '}';
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        C7420h hVar = (C7420h) obj;
        ByteBuffer byteBuffer = this.f24737a;
        return byteBuffer == null ? hVar.f24737a == null : byteBuffer.equals(hVar.f24737a);
    }

    public int hashCode() {
        ByteBuffer byteBuffer = this.f24737a;
        if (byteBuffer != null) {
            return byteBuffer.hashCode();
        }
        return 0;
    }
}
