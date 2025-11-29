package com.googlecode.mp4parser.p235b.p242g.p243a;

import com.p117c.p118a.C3928g;
import com.p117c.p118a.C3930i;
import java.io.IOException;
import java.nio.ByteBuffer;

@AbstractC7400g(m45378a = {6})
/* renamed from: com.googlecode.mp4parser.b.g.a.o */
/* loaded from: classes4.dex */
public class C7408o extends AbstractC7395b {

    /* renamed from: a */
    int f24706a;

    /* renamed from: b */
    public int m45345b() {
        return 3;
    }

    /* renamed from: a */
    public int m45347a() {
        return this.f24706a;
    }

    /* renamed from: a */
    public void m45346a(int i) {
        this.f24706a = i;
    }

    @Override // com.googlecode.mp4parser.p235b.p242g.p243a.AbstractC7395b
    /* renamed from: a */
    public void mo45343a(ByteBuffer byteBuffer) throws IOException {
        this.f24706a = C3928g.m57276f(byteBuffer);
    }

    /* renamed from: c */
    public ByteBuffer m45344c() {
        ByteBuffer allocate = ByteBuffer.allocate(3);
        C3930i.m57254d(allocate, 6);
        C3930i.m57254d(allocate, 1);
        C3930i.m57254d(allocate, this.f24706a);
        return allocate;
    }

    @Override // com.googlecode.mp4parser.p235b.p242g.p243a.AbstractC7395b
    public String toString() {
        return "SLConfigDescriptor{predefined=" + this.f24706a + '}';
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && getClass() == obj.getClass() && this.f24706a == ((C7408o) obj).f24706a;
    }

    public int hashCode() {
        return this.f24706a;
    }
}
