package com.googlecode.mp4parser.p235b.p242g.p244b;

import java.nio.ByteBuffer;
import kotlin.jvm.internal.C19592n;

/* renamed from: com.googlecode.mp4parser.b.g.b.i */
/* loaded from: classes4.dex */
public class C7421i extends AbstractC7412b {

    /* renamed from: a */
    public static final String f24739a = "rap ";

    /* renamed from: b */
    private boolean f24740b;

    /* renamed from: c */
    private short f24741c;

    @Override // com.googlecode.mp4parser.p235b.p242g.p244b.AbstractC7412b
    /* renamed from: a */
    public String mo45296a() {
        return f24739a;
    }

    /* renamed from: c */
    public boolean m45291c() {
        return this.f24740b;
    }

    /* renamed from: a */
    public void m45293a(boolean z) {
        this.f24740b = z;
    }

    /* renamed from: d */
    public short m45290d() {
        return this.f24741c;
    }

    /* renamed from: a */
    public void m45294a(short s) {
        this.f24741c = s;
    }

    @Override // com.googlecode.mp4parser.p235b.p242g.p244b.AbstractC7412b
    /* renamed from: a */
    public void mo45295a(ByteBuffer byteBuffer) {
        byte b = byteBuffer.get();
        this.f24740b = (b & C19592n.f60139a) == 128;
        this.f24741c = (short) (b & C19592n.f60140b);
    }

    @Override // com.googlecode.mp4parser.p235b.p242g.p244b.AbstractC7412b
    /* renamed from: b */
    public ByteBuffer mo45292b() {
        ByteBuffer allocate = ByteBuffer.allocate(1);
        allocate.put((byte) ((this.f24740b ? 128 : 0) | (this.f24741c & 127)));
        allocate.rewind();
        return allocate;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        C7421i iVar = (C7421i) obj;
        return this.f24741c == iVar.f24741c && this.f24740b == iVar.f24740b;
    }

    public int hashCode() {
        return ((this.f24740b ? 1 : 0) * 31) + this.f24741c;
    }

    public String toString() {
        return "VisualRandomAccessEntry{numLeadingSamplesKnown=" + this.f24740b + ", numLeadingSamples=" + ((int) this.f24741c) + '}';
    }
}
