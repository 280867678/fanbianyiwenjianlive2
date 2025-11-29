package com.p117c.p118a.p119a.p122c;

import com.googlecode.mp4parser.AbstractC7434c;
import com.p117c.p118a.C3928g;
import com.p117c.p118a.C3929h;
import com.p117c.p118a.C3930i;
import com.p117c.p118a.C3931j;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* renamed from: com.c.a.a.c.m */
/* loaded from: classes2.dex */
public class C3875m extends AbstractC7434c {

    /* renamed from: a */
    public static final String f11388a = "tfra";

    /* renamed from: b */
    private long f11389b;

    /* renamed from: c */
    private int f11390c;

    /* renamed from: d */
    private int f11391d = 2;

    /* renamed from: e */
    private int f11392e = 2;

    /* renamed from: f */
    private int f11393f = 2;

    /* renamed from: o */
    private List<C3876a> f11394o = Collections.emptyList();

    public C3875m() {
        super(f11388a);
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: d */
    protected long mo45215d() {
        int i;
        if (mo45085n_() == 1) {
            i = this.f11394o.size() * 16;
        } else {
            i = this.f11394o.size() * 8;
        }
        return 16 + i + (this.f11391d * this.f11394o.size()) + (this.f11392e * this.f11394o.size()) + (this.f11393f * this.f11394o.size());
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: a */
    public void mo45217a(ByteBuffer byteBuffer) {
        m45238f(byteBuffer);
        this.f11389b = C3928g.m57280b(byteBuffer);
        long b = C3928g.m57280b(byteBuffer);
        this.f11390c = (int) (b >> 6);
        this.f11391d = (((int) (63 & b)) >> 4) + 1;
        this.f11392e = (((int) (12 & b)) >> 2) + 1;
        this.f11393f = ((int) (b & 3)) + 1;
        long b2 = C3928g.m57280b(byteBuffer);
        this.f11394o = new ArrayList();
        for (int i = 0; i < b2; i++) {
            C3876a aVar = new C3876a();
            if (mo45085n_() == 1) {
                aVar.f11395a = C3928g.m57274h(byteBuffer);
                aVar.f11396b = C3928g.m57274h(byteBuffer);
            } else {
                aVar.f11395a = C3928g.m57280b(byteBuffer);
                aVar.f11396b = C3928g.m57280b(byteBuffer);
            }
            aVar.f11397c = C3929h.m57267a(byteBuffer, this.f11391d);
            aVar.f11398d = C3929h.m57267a(byteBuffer, this.f11392e);
            aVar.f11399e = C3929h.m57267a(byteBuffer, this.f11393f);
            this.f11394o.add(aVar);
        }
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: b */
    protected void mo45216b(ByteBuffer byteBuffer) {
        m45237g(byteBuffer);
        C3930i.m57260b(byteBuffer, this.f11389b);
        C3930i.m57260b(byteBuffer, (this.f11390c << 6) | (((this.f11391d - 1) & 3) << 4) | (((this.f11392e - 1) & 3) << 2) | ((this.f11393f - 1) & 3));
        C3930i.m57260b(byteBuffer, this.f11394o.size());
        for (C3876a aVar : this.f11394o) {
            if (mo45085n_() == 1) {
                C3930i.m57264a(byteBuffer, aVar.f11395a);
                C3930i.m57264a(byteBuffer, aVar.f11396b);
            } else {
                C3930i.m57260b(byteBuffer, aVar.f11395a);
                C3930i.m57260b(byteBuffer, aVar.f11396b);
            }
            C3931j.m57251a(aVar.f11397c, byteBuffer, this.f11391d);
            C3931j.m57251a(aVar.f11398d, byteBuffer, this.f11392e);
            C3931j.m57251a(aVar.f11399e, byteBuffer, this.f11393f);
        }
    }

    /* renamed from: a */
    public void m57540a(long j) {
        this.f11389b = j;
    }

    /* renamed from: c */
    public void m57537c(int i) {
        this.f11391d = i;
    }

    /* renamed from: d */
    public void m57536d(int i) {
        this.f11392e = i;
    }

    /* renamed from: e */
    public void m57535e(int i) {
        this.f11393f = i;
    }

    /* renamed from: c */
    public long m57538c() {
        return this.f11389b;
    }

    /* renamed from: i */
    public int m57534i() {
        return this.f11390c;
    }

    /* renamed from: j */
    public int m57533j() {
        return this.f11391d;
    }

    /* renamed from: k */
    public int m57532k() {
        return this.f11392e;
    }

    /* renamed from: l */
    public int m57531l() {
        return this.f11393f;
    }

    /* renamed from: m */
    public long m57530m() {
        return this.f11394o.size();
    }

    /* renamed from: n */
    public List<C3876a> m57529n() {
        return Collections.unmodifiableList(this.f11394o);
    }

    /* renamed from: a */
    public void m57539a(List<C3876a> list) {
        this.f11394o = list;
    }

    /* renamed from: com.c.a.a.c.m$a */
    /* loaded from: classes2.dex */
    public static class C3876a {

        /* renamed from: a */
        private long f11395a;

        /* renamed from: b */
        private long f11396b;

        /* renamed from: c */
        private long f11397c;

        /* renamed from: d */
        private long f11398d;

        /* renamed from: e */
        private long f11399e;

        public C3876a() {
        }

        public C3876a(long j, long j2, long j3, long j4, long j5) {
            this.f11396b = j2;
            this.f11399e = j5;
            this.f11395a = j;
            this.f11397c = j3;
            this.f11398d = j4;
        }

        /* renamed from: a */
        public long m57528a() {
            return this.f11395a;
        }

        /* renamed from: b */
        public long m57524b() {
            return this.f11396b;
        }

        /* renamed from: c */
        public long m57520c() {
            return this.f11397c;
        }

        /* renamed from: d */
        public long m57516d() {
            return this.f11398d;
        }

        /* renamed from: e */
        public long m57512e() {
            return this.f11399e;
        }

        /* renamed from: a */
        public void m57527a(long j) {
            this.f11395a = j;
        }

        /* renamed from: b */
        public void m57523b(long j) {
            this.f11396b = j;
        }

        /* renamed from: c */
        public void m57519c(long j) {
            this.f11397c = j;
        }

        /* renamed from: d */
        public void m57515d(long j) {
            this.f11398d = j;
        }

        /* renamed from: e */
        public void m57511e(long j) {
            this.f11399e = j;
        }

        public String toString() {
            return "Entry{time=" + this.f11395a + ", moofOffset=" + this.f11396b + ", trafNumber=" + this.f11397c + ", trunNumber=" + this.f11398d + ", sampleNumber=" + this.f11399e + '}';
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            C3876a aVar = (C3876a) obj;
            return this.f11396b == aVar.f11396b && this.f11399e == aVar.f11399e && this.f11395a == aVar.f11395a && this.f11397c == aVar.f11397c && this.f11398d == aVar.f11398d;
        }

        public int hashCode() {
            long j = this.f11395a;
            long j2 = this.f11396b;
            long j3 = this.f11397c;
            long j4 = this.f11398d;
            long j5 = this.f11399e;
            return (((((((((int) (j ^ (j >>> 32))) * 31) + ((int) (j2 ^ (j2 >>> 32)))) * 31) + ((int) (j3 ^ (j3 >>> 32)))) * 31) + ((int) (j4 ^ (j4 >>> 32)))) * 31) + ((int) (j5 ^ (j5 >>> 32)));
        }
    }

    public String toString() {
        return "TrackFragmentRandomAccessBox{trackId=" + this.f11389b + ", entries=" + this.f11394o + '}';
    }
}
