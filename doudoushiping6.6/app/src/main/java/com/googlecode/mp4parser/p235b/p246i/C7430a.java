package com.googlecode.mp4parser.p235b.p246i;

import com.googlecode.mp4parser.AbstractC7434c;
import com.googlecode.mp4parser.p235b.p242g.p243a.C7396c;
import com.googlecode.mp4parser.p235b.p242g.p243a.C7397d;
import com.p117c.p118a.C3928g;
import com.p117c.p118a.C3930i;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.googlecode.mp4parser.b.i.a */
/* loaded from: classes4.dex */
public class C7430a extends AbstractC7434c {

    /* renamed from: a */
    public static final String f24753a = "sidx";

    /* renamed from: b */
    List<C7431a> f24754b = new ArrayList();

    /* renamed from: c */
    long f24755c;

    /* renamed from: d */
    long f24756d;

    /* renamed from: e */
    long f24757e;

    /* renamed from: f */
    long f24758f;

    /* renamed from: o */
    int f24759o;

    public C7430a() {
        super(f24753a);
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: d */
    protected long mo45215d() {
        return 12 + (mo45085n_() == 0 ? 8L : 16L) + 2 + 2 + (this.f24754b.size() * 12);
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: b */
    protected void mo45216b(ByteBuffer byteBuffer) {
        m45237g(byteBuffer);
        C3930i.m57260b(byteBuffer, this.f24755c);
        C3930i.m57260b(byteBuffer, this.f24756d);
        if (mo45085n_() == 0) {
            C3930i.m57260b(byteBuffer, this.f24757e);
            C3930i.m57260b(byteBuffer, this.f24758f);
        } else {
            C3930i.m57264a(byteBuffer, this.f24757e);
            C3930i.m57264a(byteBuffer, this.f24758f);
        }
        C3930i.m57261b(byteBuffer, this.f24759o);
        C3930i.m57261b(byteBuffer, this.f24754b.size());
        for (C7431a aVar : this.f24754b) {
            C7397d dVar = new C7397d(byteBuffer);
            dVar.m45399a(aVar.m45255a(), 1);
            dVar.m45399a(aVar.m45251b(), 31);
            C3930i.m57260b(byteBuffer, aVar.m45248c());
            C7397d dVar2 = new C7397d(byteBuffer);
            dVar2.m45399a(aVar.m45246d(), 1);
            dVar2.m45399a(aVar.m45245e(), 3);
            dVar2.m45399a(aVar.m45244f(), 28);
        }
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: a */
    protected void mo45217a(ByteBuffer byteBuffer) {
        m45238f(byteBuffer);
        this.f24755c = C3928g.m57280b(byteBuffer);
        this.f24756d = C3928g.m57280b(byteBuffer);
        if (mo45085n_() == 0) {
            this.f24757e = C3928g.m57280b(byteBuffer);
            this.f24758f = C3928g.m57280b(byteBuffer);
        } else {
            this.f24757e = C3928g.m57274h(byteBuffer);
            this.f24758f = C3928g.m57274h(byteBuffer);
        }
        this.f24759o = C3928g.m57278d(byteBuffer);
        int d = C3928g.m57278d(byteBuffer);
        for (int i = 0; i < d; i++) {
            C7396c cVar = new C7396c(byteBuffer);
            C7431a aVar = new C7431a();
            aVar.m45254a((byte) cVar.m45403a(1));
            aVar.m45253a(cVar.m45403a(31));
            aVar.m45252a(C3928g.m57280b(byteBuffer));
            C7396c cVar2 = new C7396c(byteBuffer);
            aVar.m45250b((byte) cVar2.m45403a(1));
            aVar.m45247c((byte) cVar2.m45403a(3));
            aVar.m45249b(cVar2.m45403a(28));
            this.f24754b.add(aVar);
        }
    }

    /* renamed from: c */
    public List<C7431a> m45264c() {
        return this.f24754b;
    }

    /* renamed from: a */
    public void m45266a(List<C7431a> list) {
        this.f24754b = list;
    }

    /* renamed from: i */
    public long m45260i() {
        return this.f24755c;
    }

    /* renamed from: a */
    public void m45267a(long j) {
        this.f24755c = j;
    }

    /* renamed from: j */
    public long m45259j() {
        return this.f24756d;
    }

    /* renamed from: b */
    public void m45265b(long j) {
        this.f24756d = j;
    }

    /* renamed from: k */
    public long m45258k() {
        return this.f24757e;
    }

    /* renamed from: c */
    public void m45262c(long j) {
        this.f24757e = j;
    }

    /* renamed from: l */
    public long m45257l() {
        return this.f24758f;
    }

    /* renamed from: d */
    public void m45261d(long j) {
        this.f24758f = j;
    }

    /* renamed from: m */
    public int m45256m() {
        return this.f24759o;
    }

    /* renamed from: c */
    public void m45263c(int i) {
        this.f24759o = i;
    }

    /* renamed from: com.googlecode.mp4parser.b.i.a$a */
    /* loaded from: classes4.dex */
    public static class C7431a {

        /* renamed from: a */
        byte f24760a;

        /* renamed from: b */
        int f24761b;

        /* renamed from: c */
        long f24762c;

        /* renamed from: d */
        byte f24763d;

        /* renamed from: e */
        byte f24764e;

        /* renamed from: f */
        int f24765f;

        public C7431a() {
        }

        public C7431a(int i, int i2, long j, boolean z, int i3, int i4) {
            this.f24760a = (byte) i;
            this.f24761b = i2;
            this.f24762c = j;
            this.f24763d = z ? (byte) 1 : (byte) 0;
            this.f24764e = (byte) i3;
            this.f24765f = i4;
        }

        /* renamed from: a */
        public byte m45255a() {
            return this.f24760a;
        }

        /* renamed from: a */
        public void m45254a(byte b) {
            this.f24760a = b;
        }

        /* renamed from: b */
        public int m45251b() {
            return this.f24761b;
        }

        /* renamed from: a */
        public void m45253a(int i) {
            this.f24761b = i;
        }

        /* renamed from: c */
        public long m45248c() {
            return this.f24762c;
        }

        /* renamed from: a */
        public void m45252a(long j) {
            this.f24762c = j;
        }

        /* renamed from: d */
        public byte m45246d() {
            return this.f24763d;
        }

        /* renamed from: b */
        public void m45250b(byte b) {
            this.f24763d = b;
        }

        /* renamed from: e */
        public byte m45245e() {
            return this.f24764e;
        }

        /* renamed from: c */
        public void m45247c(byte b) {
            this.f24764e = b;
        }

        /* renamed from: f */
        public int m45244f() {
            return this.f24765f;
        }

        /* renamed from: b */
        public void m45249b(int i) {
            this.f24765f = i;
        }

        public String toString() {
            return "Entry{referenceType=" + ((int) this.f24760a) + ", referencedSize=" + this.f24761b + ", subsegmentDuration=" + this.f24762c + ", startsWithSap=" + ((int) this.f24763d) + ", sapType=" + ((int) this.f24764e) + ", sapDeltaTime=" + this.f24765f + '}';
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            C7431a aVar = (C7431a) obj;
            return this.f24760a == aVar.f24760a && this.f24761b == aVar.f24761b && this.f24765f == aVar.f24765f && this.f24764e == aVar.f24764e && this.f24763d == aVar.f24763d && this.f24762c == aVar.f24762c;
        }

        public int hashCode() {
            long j = this.f24762c;
            return (((((((((this.f24760a * 31) + this.f24761b) * 31) + ((int) (j ^ (j >>> 32)))) * 31) + this.f24763d) * 31) + this.f24764e) * 31) + this.f24765f;
        }
    }

    public String toString() {
        return "SegmentIndexBox{entries=" + this.f24754b + ", referenceId=" + this.f24755c + ", timeScale=" + this.f24756d + ", earliestPresentationTime=" + this.f24757e + ", firstOffset=" + this.f24758f + ", reserved=" + this.f24759o + '}';
    }
}
