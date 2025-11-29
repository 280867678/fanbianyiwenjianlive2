package com.googlecode.mp4parser.p235b.p242g.p244b;

import com.googlecode.mp4parser.AbstractC7434c;
import com.googlecode.mp4parser.p254f.C7466c;
import com.p117c.p118a.C3928g;
import com.p117c.p118a.C3930i;
import java.nio.ByteBuffer;
import java.util.LinkedList;
import java.util.List;

/* renamed from: com.googlecode.mp4parser.b.g.b.f */
/* loaded from: classes4.dex */
public class C7417f extends AbstractC7434c {

    /* renamed from: a */
    public static final String f24728a = "sbgp";

    /* renamed from: b */
    List<C7418a> f24729b = new LinkedList();

    /* renamed from: c */
    private String f24730c;

    /* renamed from: d */
    private String f24731d;

    public C7417f() {
        super(f24728a);
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: d */
    protected long mo45215d() {
        return mo45085n_() == 1 ? (this.f24729b.size() * 8) + 16 : (this.f24729b.size() * 8) + 12;
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: b */
    protected void mo45216b(ByteBuffer byteBuffer) {
        m45237g(byteBuffer);
        byteBuffer.put(this.f24730c.getBytes());
        if (mo45085n_() == 1) {
            byteBuffer.put(this.f24731d.getBytes());
        }
        C3930i.m57260b(byteBuffer, this.f24729b.size());
        for (C7418a aVar : this.f24729b) {
            C3930i.m57260b(byteBuffer, aVar.m45304a());
            C3930i.m57260b(byteBuffer, aVar.m45301b());
        }
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: a */
    protected void mo45217a(ByteBuffer byteBuffer) {
        m45238f(byteBuffer);
        this.f24730c = C3928g.m57269m(byteBuffer);
        if (mo45085n_() == 1) {
            this.f24731d = C3928g.m57269m(byteBuffer);
        }
        long b = C3928g.m57280b(byteBuffer);
        while (true) {
            b--;
            if (b > 0) {
                this.f24729b.add(new C7418a(C7466c.m45137a(C3928g.m57280b(byteBuffer)), C7466c.m45137a(C3928g.m57280b(byteBuffer))));
            } else {
                return;
            }
        }
    }

    /* renamed from: com.googlecode.mp4parser.b.g.b.f$a */
    /* loaded from: classes4.dex */
    public static class C7418a {

        /* renamed from: a */
        private long f24732a;

        /* renamed from: b */
        private int f24733b;

        public C7418a(long j, int i) {
            this.f24732a = j;
            this.f24733b = i;
        }

        /* renamed from: a */
        public long m45304a() {
            return this.f24732a;
        }

        /* renamed from: a */
        public void m45302a(long j) {
            this.f24732a = j;
        }

        /* renamed from: b */
        public int m45301b() {
            return this.f24733b;
        }

        /* renamed from: a */
        public void m45303a(int i) {
            this.f24733b = i;
        }

        public String toString() {
            return "Entry{sampleCount=" + this.f24732a + ", groupDescriptionIndex=" + this.f24733b + '}';
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            C7418a aVar = (C7418a) obj;
            return this.f24733b == aVar.f24733b && this.f24732a == aVar.f24732a;
        }

        public int hashCode() {
            long j = this.f24732a;
            return (((int) (j ^ (j >>> 32))) * 31) + this.f24733b;
        }
    }

    /* renamed from: c */
    public String m45307c() {
        return this.f24730c;
    }

    /* renamed from: a */
    public void m45310a(String str) {
        this.f24730c = str;
    }

    /* renamed from: i */
    public String m45306i() {
        return this.f24731d;
    }

    /* renamed from: b */
    public void m45308b(String str) {
        this.f24731d = str;
    }

    /* renamed from: j */
    public List<C7418a> m45305j() {
        return this.f24729b;
    }

    /* renamed from: a */
    public void m45309a(List<C7418a> list) {
        this.f24729b = list;
    }
}
