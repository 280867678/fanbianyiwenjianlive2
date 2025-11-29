package com.googlecode.mp4parser.p235b.p242g.p244b;

import com.googlecode.mp4parser.p254f.C7466c;
import com.p117c.p118a.C3928g;
import com.p117c.p118a.C3930i;
import java.nio.ByteBuffer;
import java.util.LinkedList;
import java.util.List;

/* renamed from: com.googlecode.mp4parser.b.g.b.c */
/* loaded from: classes4.dex */
public class C7413c extends AbstractC7412b {

    /* renamed from: a */
    public static final String f24714a = "rash";

    /* renamed from: b */
    private short f24715b;

    /* renamed from: c */
    private short f24716c;

    /* renamed from: d */
    private List<C7414a> f24717d = new LinkedList();

    /* renamed from: e */
    private int f24718e;

    /* renamed from: f */
    private int f24719f;

    /* renamed from: g */
    private short f24720g;

    @Override // com.googlecode.mp4parser.p235b.p242g.p244b.AbstractC7412b
    /* renamed from: a */
    public String mo45296a() {
        return f24714a;
    }

    @Override // com.googlecode.mp4parser.p235b.p242g.p244b.AbstractC7412b
    /* renamed from: a */
    public void mo45295a(ByteBuffer byteBuffer) {
        this.f24715b = byteBuffer.getShort();
        int i = this.f24715b;
        if (i != 1) {
            while (true) {
                i--;
                if (i <= 0) {
                    break;
                }
                this.f24717d.add(new C7414a(C7466c.m45137a(C3928g.m57280b(byteBuffer)), byteBuffer.getShort()));
            }
        } else {
            this.f24716c = byteBuffer.getShort();
        }
        this.f24718e = C7466c.m45137a(C3928g.m57280b(byteBuffer));
        this.f24719f = C7466c.m45137a(C3928g.m57280b(byteBuffer));
        this.f24720g = (short) C3928g.m57276f(byteBuffer);
    }

    @Override // com.googlecode.mp4parser.p235b.p242g.p244b.AbstractC7412b
    /* renamed from: b */
    public ByteBuffer mo45292b() {
        short s = this.f24715b;
        ByteBuffer allocate = ByteBuffer.allocate(s == 1 ? 13 : (s * 6) + 11);
        allocate.putShort(this.f24715b);
        if (this.f24715b == 1) {
            allocate.putShort(this.f24716c);
        } else {
            for (C7414a aVar : this.f24717d) {
                allocate.putInt(aVar.m45321a());
                allocate.putShort(aVar.m45318b());
            }
        }
        allocate.putInt(this.f24718e);
        allocate.putInt(this.f24719f);
        C3930i.m57254d(allocate, (int) this.f24720g);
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
        C7413c cVar = (C7413c) obj;
        if (this.f24720g != cVar.f24720g || this.f24718e != cVar.f24718e || this.f24719f != cVar.f24719f || this.f24715b != cVar.f24715b || this.f24716c != cVar.f24716c) {
            return false;
        }
        List<C7414a> list = this.f24717d;
        return list == null ? cVar.f24717d == null : list.equals(cVar.f24717d);
    }

    public int hashCode() {
        int i = ((this.f24715b * 31) + this.f24716c) * 31;
        List<C7414a> list = this.f24717d;
        return ((((((i + (list != null ? list.hashCode() : 0)) * 31) + this.f24718e) * 31) + this.f24719f) * 31) + this.f24720g;
    }

    /* renamed from: c */
    public short m45328c() {
        return this.f24715b;
    }

    /* renamed from: a */
    public void m45331a(short s) {
        this.f24715b = s;
    }

    /* renamed from: d */
    public short m45326d() {
        return this.f24716c;
    }

    /* renamed from: b */
    public void m45329b(short s) {
        this.f24716c = s;
    }

    /* renamed from: e */
    public List<C7414a> m45325e() {
        return this.f24717d;
    }

    /* renamed from: a */
    public void m45332a(List<C7414a> list) {
        this.f24717d = list;
    }

    /* renamed from: g */
    public int m45324g() {
        return this.f24718e;
    }

    /* renamed from: a */
    public void m45333a(int i) {
        this.f24718e = i;
    }

    /* renamed from: h */
    public int m45323h() {
        return this.f24719f;
    }

    /* renamed from: b */
    public void m45330b(int i) {
        this.f24719f = i;
    }

    /* renamed from: i */
    public short m45322i() {
        return this.f24720g;
    }

    /* renamed from: c */
    public void m45327c(short s) {
        this.f24720g = s;
    }

    /* renamed from: com.googlecode.mp4parser.b.g.b.c$a */
    /* loaded from: classes4.dex */
    public static class C7414a {

        /* renamed from: a */
        int f24721a;

        /* renamed from: b */
        short f24722b;

        public C7414a(int i, short s) {
            this.f24721a = i;
            this.f24722b = s;
        }

        public String toString() {
            return "{availableBitrate=" + this.f24721a + ", targetRateShare=" + ((int) this.f24722b) + '}';
        }

        /* renamed from: a */
        public int m45321a() {
            return this.f24721a;
        }

        /* renamed from: a */
        public void m45320a(int i) {
            this.f24721a = i;
        }

        /* renamed from: b */
        public short m45318b() {
            return this.f24722b;
        }

        /* renamed from: a */
        public void m45319a(short s) {
            this.f24722b = s;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            C7414a aVar = (C7414a) obj;
            return this.f24721a == aVar.f24721a && this.f24722b == aVar.f24722b;
        }

        public int hashCode() {
            return (this.f24721a * 31) + this.f24722b;
        }
    }
}
