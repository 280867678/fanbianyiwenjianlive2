package com.googlecode.mp4parser.p235b.p242g.p244b;

import java.nio.ByteBuffer;
import kotlin.jvm.internal.C19592n;

/* renamed from: com.googlecode.mp4parser.b.g.b.g */
/* loaded from: classes4.dex */
public class C7419g extends AbstractC7412b {

    /* renamed from: a */
    public static final String f24734a = "tele";

    /* renamed from: b */
    private boolean f24735b;

    /* renamed from: c */
    private short f24736c;

    @Override // com.googlecode.mp4parser.p235b.p242g.p244b.AbstractC7412b
    /* renamed from: a */
    public String mo45296a() {
        return f24734a;
    }

    /* renamed from: c */
    public boolean m45299c() {
        return this.f24735b;
    }

    /* renamed from: a */
    public void m45300a(boolean z) {
        this.f24735b = z;
    }

    @Override // com.googlecode.mp4parser.p235b.p242g.p244b.AbstractC7412b
    /* renamed from: a */
    public void mo45295a(ByteBuffer byteBuffer) {
        this.f24735b = (byteBuffer.get() & C19592n.f60139a) == 128;
    }

    @Override // com.googlecode.mp4parser.p235b.p242g.p244b.AbstractC7412b
    /* renamed from: b */
    public ByteBuffer mo45292b() {
        ByteBuffer allocate = ByteBuffer.allocate(1);
        allocate.put((byte) (this.f24735b ? 128 : 0));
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
        C7419g gVar = (C7419g) obj;
        return this.f24735b == gVar.f24735b && this.f24736c == gVar.f24736c;
    }

    public int hashCode() {
        return ((this.f24735b ? 1 : 0) * 31) + this.f24736c;
    }

    public String toString() {
        return "TemporalLevelEntry{levelIndependentlyDecodable=" + this.f24735b + '}';
    }
}
