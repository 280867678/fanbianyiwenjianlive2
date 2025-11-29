package com.p137d.p138a.p140b;

import com.googlecode.mp4parser.p235b.p242g.p244b.AbstractC7412b;
import com.p117c.p118a.C3928g;
import com.p117c.p118a.C3930i;
import java.nio.ByteBuffer;

/* renamed from: com.d.a.b.g */
/* loaded from: classes2.dex */
public class C4332g extends AbstractC7412b {

    /* renamed from: a */
    public static final String f12696a = "sync";

    /* renamed from: b */
    int f12697b;

    /* renamed from: c */
    int f12698c;

    @Override // com.googlecode.mp4parser.p235b.p242g.p244b.AbstractC7412b
    /* renamed from: a */
    public String mo45296a() {
        return f12696a;
    }

    @Override // com.googlecode.mp4parser.p235b.p242g.p244b.AbstractC7412b
    /* renamed from: a */
    public void mo45295a(ByteBuffer byteBuffer) {
        int f = C3928g.m57276f(byteBuffer);
        this.f12697b = (f & 192) >> 6;
        this.f12698c = f & 63;
    }

    @Override // com.googlecode.mp4parser.p235b.p242g.p244b.AbstractC7412b
    /* renamed from: b */
    public ByteBuffer mo45292b() {
        ByteBuffer allocate = ByteBuffer.allocate(1);
        C3930i.m57254d(allocate, this.f12698c + (this.f12697b << 6));
        return (ByteBuffer) allocate.rewind();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        C4332g gVar = (C4332g) obj;
        return this.f12698c == gVar.f12698c && this.f12697b == gVar.f12697b;
    }

    public int hashCode() {
        return (this.f12697b * 31) + this.f12698c;
    }

    /* renamed from: c */
    public int m56103c() {
        return this.f12697b;
    }

    /* renamed from: a */
    public void m56105a(int i) {
        this.f12697b = i;
    }

    /* renamed from: d */
    public int m56102d() {
        return this.f12698c;
    }

    /* renamed from: b */
    public void m56104b(int i) {
        this.f12698c = i;
    }

    public String toString() {
        return "SyncSampleEntry{reserved=" + this.f12697b + ", nalUnitType=" + this.f12698c + '}';
    }
}
