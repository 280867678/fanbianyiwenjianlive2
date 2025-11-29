package com.p117c.p118a.p119a.p121b;

import com.googlecode.mp4parser.AbstractC7434c;
import com.p117c.p118a.C3928g;
import com.p117c.p118a.C3930i;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.c.a.a.b.a */
/* loaded from: classes2.dex */
public class C3843a extends AbstractC7434c {

    /* renamed from: a */
    public static final String f11297a = "trik";

    /* renamed from: b */
    private List<C3844a> f11298b = new ArrayList();

    public C3843a() {
        super(f11297a);
    }

    /* renamed from: a */
    public void m57688a(List<C3844a> list) {
        this.f11298b = list;
    }

    /* renamed from: c */
    public List<C3844a> m57687c() {
        return this.f11298b;
    }

    /* renamed from: com.c.a.a.b.a$a */
    /* loaded from: classes2.dex */
    public static class C3844a {

        /* renamed from: a */
        private int f11299a;

        public C3844a() {
        }

        public C3844a(int i) {
            this.f11299a = i;
        }

        /* renamed from: a */
        public int m57686a() {
            return (this.f11299a >> 6) & 3;
        }

        /* renamed from: a */
        public void m57685a(int i) {
            this.f11299a &= 31;
            this.f11299a = ((i & 3) << 6) | this.f11299a;
        }

        /* renamed from: b */
        public int m57683b() {
            return this.f11299a & 63;
        }

        /* renamed from: b */
        public void m57682b(int i) {
            this.f11299a = (i & 63) | this.f11299a;
        }

        public String toString() {
            return "Entry{picType=" + m57686a() + ",dependencyLevel=" + m57683b() + '}';
        }
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: d */
    protected long mo45215d() {
        return this.f11298b.size() + 4;
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: a */
    public void mo45217a(ByteBuffer byteBuffer) {
        m45238f(byteBuffer);
        while (byteBuffer.remaining() > 0) {
            this.f11298b.add(new C3844a(C3928g.m57276f(byteBuffer)));
        }
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: b */
    protected void mo45216b(ByteBuffer byteBuffer) {
        m45237g(byteBuffer);
        for (C3844a aVar : this.f11298b) {
            C3930i.m57254d(byteBuffer, aVar.f11299a);
        }
    }

    public String toString() {
        return "TrickPlayBox{entries=" + this.f11298b + '}';
    }
}
