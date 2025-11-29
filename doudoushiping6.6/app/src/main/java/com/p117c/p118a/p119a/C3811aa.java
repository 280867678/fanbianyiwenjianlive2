package com.p117c.p118a.p119a;

import com.googlecode.mp4parser.AbstractC7434c;
import com.p117c.p118a.C3928g;
import com.p117c.p118a.C3929h;
import com.p117c.p118a.C3930i;
import com.p117c.p118a.C3931j;
import java.nio.ByteBuffer;
import java.util.LinkedList;
import java.util.List;

/* renamed from: com.c.a.a.aa */
/* loaded from: classes2.dex */
public class C3811aa extends AbstractC7434c {

    /* renamed from: f */
    public static final String f11193f = "iloc";

    /* renamed from: a */
    public int f11194a = 8;

    /* renamed from: b */
    public int f11195b = 8;

    /* renamed from: c */
    public int f11196c = 8;

    /* renamed from: d */
    public int f11197d = 0;

    /* renamed from: e */
    public List<C3813b> f11198e = new LinkedList();

    public C3811aa() {
        super(f11193f);
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: d */
    protected long mo45215d() {
        long j = 8;
        for (C3813b bVar : this.f11198e) {
            j += bVar.m57824a();
        }
        return j;
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: b */
    protected void mo45216b(ByteBuffer byteBuffer) {
        m45237g(byteBuffer);
        C3930i.m57254d(byteBuffer, (this.f11194a << 4) | this.f11195b);
        if (mo45085n_() == 1) {
            C3930i.m57254d(byteBuffer, (this.f11196c << 4) | this.f11197d);
        } else {
            C3930i.m57254d(byteBuffer, this.f11196c << 4);
        }
        C3930i.m57261b(byteBuffer, this.f11198e.size());
        for (C3813b bVar : this.f11198e) {
            bVar.m57822a(byteBuffer);
        }
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: a */
    public void mo45217a(ByteBuffer byteBuffer) {
        m45238f(byteBuffer);
        int f = C3928g.m57276f(byteBuffer);
        this.f11194a = f >>> 4;
        this.f11195b = f & 15;
        int f2 = C3928g.m57276f(byteBuffer);
        this.f11196c = f2 >>> 4;
        if (mo45085n_() == 1) {
            this.f11197d = f2 & 15;
        }
        int d = C3928g.m57278d(byteBuffer);
        for (int i = 0; i < d; i++) {
            this.f11198e.add(new C3813b(byteBuffer));
        }
    }

    /* renamed from: c */
    public int m57837c() {
        return this.f11194a;
    }

    /* renamed from: c */
    public void m57836c(int i) {
        this.f11194a = i;
    }

    /* renamed from: i */
    public int m57830i() {
        return this.f11195b;
    }

    /* renamed from: d */
    public void m57834d(int i) {
        this.f11195b = i;
    }

    /* renamed from: j */
    public int m57829j() {
        return this.f11196c;
    }

    /* renamed from: e */
    public void m57832e(int i) {
        this.f11196c = i;
    }

    /* renamed from: k */
    public int m57828k() {
        return this.f11197d;
    }

    /* renamed from: f */
    public void m57831f(int i) {
        this.f11197d = i;
    }

    /* renamed from: l */
    public List<C3813b> m57827l() {
        return this.f11198e;
    }

    /* renamed from: a */
    public void m57838a(List<C3813b> list) {
        this.f11198e = list;
    }

    /* renamed from: a */
    public C3813b m57840a(int i, int i2, int i3, long j, List<C3812a> list) {
        return new C3813b(i, i2, i3, j, list);
    }

    /* renamed from: c */
    C3813b m57835c(ByteBuffer byteBuffer) {
        return new C3813b(byteBuffer);
    }

    /* renamed from: com.c.a.a.aa$b */
    /* loaded from: classes2.dex */
    public class C3813b {

        /* renamed from: a */
        public int f11203a;

        /* renamed from: b */
        public int f11204b;

        /* renamed from: c */
        public int f11205c;

        /* renamed from: d */
        public long f11206d;

        /* renamed from: e */
        public List<C3812a> f11207e;

        public C3813b(ByteBuffer byteBuffer) {
            this.f11207e = new LinkedList();
            this.f11203a = C3928g.m57278d(byteBuffer);
            if (C3811aa.this.mo45085n_() == 1) {
                this.f11204b = C3928g.m57278d(byteBuffer) & 15;
            }
            this.f11205c = C3928g.m57278d(byteBuffer);
            if (C3811aa.this.f11196c > 0) {
                this.f11206d = C3929h.m57267a(byteBuffer, C3811aa.this.f11196c);
            } else {
                this.f11206d = 0L;
            }
            int d = C3928g.m57278d(byteBuffer);
            for (int i = 0; i < d; i++) {
                this.f11207e.add(new C3812a(byteBuffer));
            }
        }

        public C3813b(int i, int i2, int i3, long j, List<C3812a> list) {
            this.f11207e = new LinkedList();
            this.f11203a = i;
            this.f11204b = i2;
            this.f11205c = i3;
            this.f11206d = j;
            this.f11207e = list;
        }

        /* renamed from: a */
        public int m57824a() {
            int i = (C3811aa.this.mo45085n_() == 1 ? 4 : 2) + 2 + C3811aa.this.f11196c + 2;
            for (C3812a aVar : this.f11207e) {
                i += aVar.m57826a();
            }
            return i;
        }

        /* renamed from: a */
        public void m57823a(long j) {
            this.f11206d = j;
        }

        /* renamed from: a */
        public void m57822a(ByteBuffer byteBuffer) {
            C3930i.m57261b(byteBuffer, this.f11203a);
            if (C3811aa.this.mo45085n_() == 1) {
                C3930i.m57261b(byteBuffer, this.f11204b);
            }
            C3930i.m57261b(byteBuffer, this.f11205c);
            if (C3811aa.this.f11196c > 0) {
                C3931j.m57251a(this.f11206d, byteBuffer, C3811aa.this.f11196c);
            }
            C3930i.m57261b(byteBuffer, this.f11207e.size());
            for (C3812a aVar : this.f11207e) {
                aVar.m57825a(byteBuffer);
            }
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            C3813b bVar = (C3813b) obj;
            if (this.f11206d != bVar.f11206d || this.f11204b != bVar.f11204b || this.f11205c != bVar.f11205c || this.f11203a != bVar.f11203a) {
                return false;
            }
            List<C3812a> list = this.f11207e;
            return list == null ? bVar.f11207e == null : list.equals(bVar.f11207e);
        }

        public int hashCode() {
            long j = this.f11206d;
            int i = ((((((this.f11203a * 31) + this.f11204b) * 31) + this.f11205c) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
            List<C3812a> list = this.f11207e;
            return i + (list != null ? list.hashCode() : 0);
        }

        public String toString() {
            return "Item{baseOffset=" + this.f11206d + ", itemId=" + this.f11203a + ", constructionMethod=" + this.f11204b + ", dataReferenceIndex=" + this.f11205c + ", extents=" + this.f11207e + '}';
        }
    }

    /* renamed from: a */
    public C3812a m57839a(long j, long j2, long j3) {
        return new C3812a(j, j2, j3);
    }

    /* renamed from: d */
    C3812a m57833d(ByteBuffer byteBuffer) {
        return new C3812a(byteBuffer);
    }

    /* renamed from: com.c.a.a.aa$a */
    /* loaded from: classes2.dex */
    public class C3812a {

        /* renamed from: a */
        public long f11199a;

        /* renamed from: b */
        public long f11200b;

        /* renamed from: c */
        public long f11201c;

        public C3812a(long j, long j2, long j3) {
            this.f11199a = j;
            this.f11200b = j2;
            this.f11201c = j3;
        }

        public C3812a(ByteBuffer byteBuffer) {
            if (C3811aa.this.mo45085n_() == 1 && C3811aa.this.f11197d > 0) {
                this.f11201c = C3929h.m57267a(byteBuffer, C3811aa.this.f11197d);
            }
            this.f11199a = C3929h.m57267a(byteBuffer, C3811aa.this.f11194a);
            this.f11200b = C3929h.m57267a(byteBuffer, C3811aa.this.f11195b);
        }

        /* renamed from: a */
        public void m57825a(ByteBuffer byteBuffer) {
            if (C3811aa.this.mo45085n_() == 1 && C3811aa.this.f11197d > 0) {
                C3931j.m57251a(this.f11201c, byteBuffer, C3811aa.this.f11197d);
            }
            C3931j.m57251a(this.f11199a, byteBuffer, C3811aa.this.f11194a);
            C3931j.m57251a(this.f11200b, byteBuffer, C3811aa.this.f11195b);
        }

        /* renamed from: a */
        public int m57826a() {
            return (C3811aa.this.f11197d > 0 ? C3811aa.this.f11197d : 0) + C3811aa.this.f11194a + C3811aa.this.f11195b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            C3812a aVar = (C3812a) obj;
            return this.f11201c == aVar.f11201c && this.f11200b == aVar.f11200b && this.f11199a == aVar.f11199a;
        }

        public int hashCode() {
            long j = this.f11199a;
            long j2 = this.f11200b;
            long j3 = this.f11201c;
            return (((((int) (j ^ (j >>> 32))) * 31) + ((int) (j2 ^ (j2 >>> 32)))) * 31) + ((int) (j3 ^ (j3 >>> 32)));
        }

        public String toString() {
            return "Extent{extentOffset=" + this.f11199a + ", extentLength=" + this.f11200b + ", extentIndex=" + this.f11201c + '}';
        }
    }
}
