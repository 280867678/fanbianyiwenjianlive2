package d.l.c;

import java.io.Serializable;
import java.util.BitSet;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public class e7 implements a8<e7, Object>, Serializable, Cloneable {

    /* renamed from: a  reason: collision with root package name */
    public String f10182a;

    /* renamed from: b  reason: collision with root package name */
    public d7 f10183b;

    /* renamed from: c  reason: collision with root package name */
    public String f10184c;

    /* renamed from: d  reason: collision with root package name */
    public String f10185d;

    /* renamed from: e  reason: collision with root package name */
    public long f10186e;

    /* renamed from: f  reason: collision with root package name */
    public String f10187f;

    /* renamed from: g  reason: collision with root package name */
    public String f10188g;

    /* renamed from: h  reason: collision with root package name */
    public s7 f10189h;

    /* renamed from: i  reason: collision with root package name */
    public String f10190i;

    /* renamed from: j  reason: collision with root package name */
    public String f10191j;
    public String l;
    public String m;
    public String n;
    public short o;
    public short p;
    public String q;
    public String r;
    public int s;
    public Map<String, String> t;
    private static final r8 v = new r8("XmPushActionAckMessage");
    private static final i8 w = new i8("", (byte) 11, 1);
    private static final i8 x = new i8("", (byte) 12, 2);
    private static final i8 y = new i8("", (byte) 11, 3);
    private static final i8 z = new i8("", (byte) 11, 4);
    private static final i8 A = new i8("", (byte) 10, 5);
    private static final i8 B = new i8("", (byte) 11, 6);
    private static final i8 C = new i8("", (byte) 11, 7);
    private static final i8 D = new i8("", (byte) 12, 8);
    private static final i8 E = new i8("", (byte) 11, 9);
    private static final i8 F = new i8("", (byte) 11, 10);
    private static final i8 G = new i8("", (byte) 2, 11);
    private static final i8 H = new i8("", (byte) 11, 12);
    private static final i8 I = new i8("", (byte) 11, 13);
    private static final i8 J = new i8("", (byte) 11, 14);
    private static final i8 K = new i8("", (byte) 6, 15);
    private static final i8 L = new i8("", (byte) 6, 16);
    private static final i8 M = new i8("", (byte) 11, 20);
    private static final i8 N = new i8("", (byte) 11, 21);
    private static final i8 O = new i8("", (byte) 8, 22);
    private static final i8 P = new i8("", (byte) 13, 23);
    private BitSet u = new BitSet(5);

    /* renamed from: k  reason: collision with root package name */
    public boolean f10192k = false;

    /* renamed from: a */
    public int compareTo(e7 e7Var) {
        int a2;
        int a3;
        int a4;
        int a5;
        int a6;
        int a7;
        int a8;
        int a9;
        int a10;
        int a11;
        int a12;
        int a13;
        int a14;
        int a15;
        int a16;
        int a17;
        int a18;
        int a19;
        int a20;
        int a21;
        if (!e7.class.equals(e7Var.getClass())) {
            return e7.class.getName().compareTo(e7Var.getClass().getName());
        }
        int compareTo = Boolean.valueOf(m5688a()).compareTo(Boolean.valueOf(e7Var.m5688a()));
        if (compareTo != 0) {
            return compareTo;
        }
        if (m5688a() && (a21 = b8.a(this.f10182a, e7Var.f10182a)) != 0) {
            return a21;
        }
        int compareTo2 = Boolean.valueOf(b()).compareTo(Boolean.valueOf(e7Var.b()));
        if (compareTo2 != 0) {
            return compareTo2;
        }
        if (b() && (a20 = b8.a(this.f10183b, e7Var.f10183b)) != 0) {
            return a20;
        }
        int compareTo3 = Boolean.valueOf(c()).compareTo(Boolean.valueOf(e7Var.c()));
        if (compareTo3 != 0) {
            return compareTo3;
        }
        if (c() && (a19 = b8.a(this.f10184c, e7Var.f10184c)) != 0) {
            return a19;
        }
        int compareTo4 = Boolean.valueOf(d()).compareTo(Boolean.valueOf(e7Var.d()));
        if (compareTo4 != 0) {
            return compareTo4;
        }
        if (d() && (a18 = b8.a(this.f10185d, e7Var.f10185d)) != 0) {
            return a18;
        }
        int compareTo5 = Boolean.valueOf(e()).compareTo(Boolean.valueOf(e7Var.e()));
        if (compareTo5 != 0) {
            return compareTo5;
        }
        if (e() && (a17 = b8.a(this.f10186e, e7Var.f10186e)) != 0) {
            return a17;
        }
        int compareTo6 = Boolean.valueOf(f()).compareTo(Boolean.valueOf(e7Var.f()));
        if (compareTo6 != 0) {
            return compareTo6;
        }
        if (f() && (a16 = b8.a(this.f10187f, e7Var.f10187f)) != 0) {
            return a16;
        }
        int compareTo7 = Boolean.valueOf(g()).compareTo(Boolean.valueOf(e7Var.g()));
        if (compareTo7 != 0) {
            return compareTo7;
        }
        if (g() && (a15 = b8.a(this.f10188g, e7Var.f10188g)) != 0) {
            return a15;
        }
        int compareTo8 = Boolean.valueOf(h()).compareTo(Boolean.valueOf(e7Var.h()));
        if (compareTo8 != 0) {
            return compareTo8;
        }
        if (h() && (a14 = b8.a(this.f10189h, e7Var.f10189h)) != 0) {
            return a14;
        }
        int compareTo9 = Boolean.valueOf(i()).compareTo(Boolean.valueOf(e7Var.i()));
        if (compareTo9 != 0) {
            return compareTo9;
        }
        if (i() && (a13 = b8.a(this.f10190i, e7Var.f10190i)) != 0) {
            return a13;
        }
        int compareTo10 = Boolean.valueOf(j()).compareTo(Boolean.valueOf(e7Var.j()));
        if (compareTo10 != 0) {
            return compareTo10;
        }
        if (j() && (a12 = b8.a(this.f10191j, e7Var.f10191j)) != 0) {
            return a12;
        }
        int compareTo11 = Boolean.valueOf(k()).compareTo(Boolean.valueOf(e7Var.k()));
        if (compareTo11 != 0) {
            return compareTo11;
        }
        if (k() && (a11 = b8.a(this.f10192k, e7Var.f10192k)) != 0) {
            return a11;
        }
        int compareTo12 = Boolean.valueOf(l()).compareTo(Boolean.valueOf(e7Var.l()));
        if (compareTo12 != 0) {
            return compareTo12;
        }
        if (l() && (a10 = b8.a(this.l, e7Var.l)) != 0) {
            return a10;
        }
        int compareTo13 = Boolean.valueOf(m()).compareTo(Boolean.valueOf(e7Var.m()));
        if (compareTo13 != 0) {
            return compareTo13;
        }
        if (m() && (a9 = b8.a(this.m, e7Var.m)) != 0) {
            return a9;
        }
        int compareTo14 = Boolean.valueOf(n()).compareTo(Boolean.valueOf(e7Var.n()));
        if (compareTo14 != 0) {
            return compareTo14;
        }
        if (n() && (a8 = b8.a(this.n, e7Var.n)) != 0) {
            return a8;
        }
        int compareTo15 = Boolean.valueOf(o()).compareTo(Boolean.valueOf(e7Var.o()));
        if (compareTo15 != 0) {
            return compareTo15;
        }
        if (o() && (a7 = b8.a(this.o, e7Var.o)) != 0) {
            return a7;
        }
        int compareTo16 = Boolean.valueOf(p()).compareTo(Boolean.valueOf(e7Var.p()));
        if (compareTo16 != 0) {
            return compareTo16;
        }
        if (p() && (a6 = b8.a(this.p, e7Var.p)) != 0) {
            return a6;
        }
        int compareTo17 = Boolean.valueOf(q()).compareTo(Boolean.valueOf(e7Var.q()));
        if (compareTo17 != 0) {
            return compareTo17;
        }
        if (q() && (a5 = b8.a(this.q, e7Var.q)) != 0) {
            return a5;
        }
        int compareTo18 = Boolean.valueOf(r()).compareTo(Boolean.valueOf(e7Var.r()));
        if (compareTo18 != 0) {
            return compareTo18;
        }
        if (r() && (a4 = b8.a(this.r, e7Var.r)) != 0) {
            return a4;
        }
        int compareTo19 = Boolean.valueOf(s()).compareTo(Boolean.valueOf(e7Var.s()));
        if (compareTo19 != 0) {
            return compareTo19;
        }
        if (s() && (a3 = b8.a(this.s, e7Var.s)) != 0) {
            return a3;
        }
        int compareTo20 = Boolean.valueOf(t()).compareTo(Boolean.valueOf(e7Var.t()));
        if (compareTo20 != 0) {
            return compareTo20;
        }
        if (!t() || (a2 = b8.a(this.t, e7Var.t)) == 0) {
            return 0;
        }
        return a2;
    }

    public e7 a(long j2) {
        this.f10186e = j2;
        a(true);
        return this;
    }

    public e7 a(String str) {
        this.f10184c = str;
        return this;
    }

    public e7 a(short s) {
        this.o = s;
        c(true);
        return this;
    }

    public void a() {
        if (this.f10184c == null) {
            throw new n8("Required field 'id' was not present! Struct: " + toString());
        } else if (this.f10185d == null) {
            throw new n8("Required field 'appId' was not present! Struct: " + toString());
        }
    }

    @Override // d.l.c.a8
    public void a(m8 m8Var) {
        a();
        m8Var.a(v);
        if (this.f10182a != null && m5688a()) {
            m8Var.a(w);
            m8Var.a(this.f10182a);
            m8Var.b();
        }
        if (this.f10183b != null && b()) {
            m8Var.a(x);
            this.f10183b.a(m8Var);
            m8Var.b();
        }
        if (this.f10184c != null) {
            m8Var.a(y);
            m8Var.a(this.f10184c);
            m8Var.b();
        }
        if (this.f10185d != null) {
            m8Var.a(z);
            m8Var.a(this.f10185d);
            m8Var.b();
        }
        m8Var.a(A);
        m8Var.a(this.f10186e);
        m8Var.b();
        if (this.f10187f != null && f()) {
            m8Var.a(B);
            m8Var.a(this.f10187f);
            m8Var.b();
        }
        if (this.f10188g != null && g()) {
            m8Var.a(C);
            m8Var.a(this.f10188g);
            m8Var.b();
        }
        if (this.f10189h != null && h()) {
            m8Var.a(D);
            this.f10189h.a(m8Var);
            m8Var.b();
        }
        if (this.f10190i != null && i()) {
            m8Var.a(E);
            m8Var.a(this.f10190i);
            m8Var.b();
        }
        if (this.f10191j != null && j()) {
            m8Var.a(F);
            m8Var.a(this.f10191j);
            m8Var.b();
        }
        if (k()) {
            m8Var.a(G);
            m8Var.a(this.f10192k);
            m8Var.b();
        }
        if (this.l != null && l()) {
            m8Var.a(H);
            m8Var.a(this.l);
            m8Var.b();
        }
        if (this.m != null && m()) {
            m8Var.a(I);
            m8Var.a(this.m);
            m8Var.b();
        }
        if (this.n != null && n()) {
            m8Var.a(J);
            m8Var.a(this.n);
            m8Var.b();
        }
        if (o()) {
            m8Var.a(K);
            m8Var.a(this.o);
            m8Var.b();
        }
        if (p()) {
            m8Var.a(L);
            m8Var.a(this.p);
            m8Var.b();
        }
        if (this.q != null && q()) {
            m8Var.a(M);
            m8Var.a(this.q);
            m8Var.b();
        }
        if (this.r != null && r()) {
            m8Var.a(N);
            m8Var.a(this.r);
            m8Var.b();
        }
        if (s()) {
            m8Var.a(O);
            m8Var.mo5728a(this.s);
            m8Var.b();
        }
        if (this.t != null && t()) {
            m8Var.a(P);
            m8Var.a(new l8((byte) 11, (byte) 11, this.t.size()));
            for (Map.Entry<String, String> entry : this.t.entrySet()) {
                m8Var.a(entry.getKey());
                m8Var.a(entry.getValue());
            }
            m8Var.d();
            m8Var.b();
        }
        m8Var.c();
        m8Var.m5854a();
    }

    public void a(boolean z2) {
        this.u.set(0, z2);
    }

    /* renamed from: a  reason: collision with other method in class */
    public boolean m5688a() {
        return this.f10182a != null;
    }

    /* renamed from: a  reason: collision with other method in class */
    public boolean m5689a(e7 e7Var) {
        if (e7Var == null) {
            return false;
        }
        boolean a2 = m5688a();
        boolean a3 = e7Var.m5688a();
        if ((a2 || a3) && (!a2 || !a3 || !this.f10182a.equals(e7Var.f10182a))) {
            return false;
        }
        boolean b2 = b();
        boolean b3 = e7Var.b();
        if ((b2 || b3) && (!b2 || !b3 || !this.f10183b.m5682a(e7Var.f10183b))) {
            return false;
        }
        boolean c2 = c();
        boolean c3 = e7Var.c();
        if ((c2 || c3) && (!c2 || !c3 || !this.f10184c.equals(e7Var.f10184c))) {
            return false;
        }
        boolean d2 = d();
        boolean d3 = e7Var.d();
        if (((d2 || d3) && (!d2 || !d3 || !this.f10185d.equals(e7Var.f10185d))) || this.f10186e != e7Var.f10186e) {
            return false;
        }
        boolean f2 = f();
        boolean f3 = e7Var.f();
        if ((f2 || f3) && (!f2 || !f3 || !this.f10187f.equals(e7Var.f10187f))) {
            return false;
        }
        boolean g2 = g();
        boolean g3 = e7Var.g();
        if ((g2 || g3) && (!g2 || !g3 || !this.f10188g.equals(e7Var.f10188g))) {
            return false;
        }
        boolean h2 = h();
        boolean h3 = e7Var.h();
        if ((h2 || h3) && (!h2 || !h3 || !this.f10189h.m5921a(e7Var.f10189h))) {
            return false;
        }
        boolean i2 = i();
        boolean i3 = e7Var.i();
        if ((i2 || i3) && (!i2 || !i3 || !this.f10190i.equals(e7Var.f10190i))) {
            return false;
        }
        boolean j2 = j();
        boolean j3 = e7Var.j();
        if ((j2 || j3) && (!j2 || !j3 || !this.f10191j.equals(e7Var.f10191j))) {
            return false;
        }
        boolean k2 = k();
        boolean k3 = e7Var.k();
        if ((k2 || k3) && (!k2 || !k3 || this.f10192k != e7Var.f10192k)) {
            return false;
        }
        boolean l = l();
        boolean l2 = e7Var.l();
        if ((l || l2) && (!l || !l2 || !this.l.equals(e7Var.l))) {
            return false;
        }
        boolean m = m();
        boolean m2 = e7Var.m();
        if ((m || m2) && (!m || !m2 || !this.m.equals(e7Var.m))) {
            return false;
        }
        boolean n = n();
        boolean n2 = e7Var.n();
        if ((n || n2) && (!n || !n2 || !this.n.equals(e7Var.n))) {
            return false;
        }
        boolean o = o();
        boolean o2 = e7Var.o();
        if ((o || o2) && (!o || !o2 || this.o != e7Var.o)) {
            return false;
        }
        boolean p = p();
        boolean p2 = e7Var.p();
        if ((p || p2) && (!p || !p2 || this.p != e7Var.p)) {
            return false;
        }
        boolean q = q();
        boolean q2 = e7Var.q();
        if ((q || q2) && (!q || !q2 || !this.q.equals(e7Var.q))) {
            return false;
        }
        boolean r = r();
        boolean r2 = e7Var.r();
        if ((r || r2) && (!r || !r2 || !this.r.equals(e7Var.r))) {
            return false;
        }
        boolean s = s();
        boolean s2 = e7Var.s();
        if ((s || s2) && (!s || !s2 || this.s != e7Var.s)) {
            return false;
        }
        boolean t = t();
        boolean t2 = e7Var.t();
        if (t || t2) {
            return t && t2 && this.t.equals(e7Var.t);
        }
        return true;
    }

    public e7 b(String str) {
        this.f10185d = str;
        return this;
    }

    @Override // d.l.c.a8
    public void b(m8 m8Var) {
        m8Var.m5850a();
        while (true) {
            i8 a2 = m8Var.m5846a();
            byte b2 = a2.f10369b;
            if (b2 == 0) {
                m8Var.f();
                if (e()) {
                    a();
                    return;
                }
                throw new n8("Required field 'messageTs' was not found in serialized data! Struct: " + toString());
            }
            switch (a2.f10370c) {
                case 1:
                    if (b2 == 11) {
                        this.f10182a = m8Var.m5851a();
                        continue;
                        m8Var.g();
                    }
                    break;
                case 2:
                    if (b2 == 12) {
                        this.f10183b = new d7();
                        this.f10183b.b(m8Var);
                        continue;
                        m8Var.g();
                    }
                    break;
                case 3:
                    if (b2 == 11) {
                        this.f10184c = m8Var.m5851a();
                        continue;
                        m8Var.g();
                    }
                    break;
                case 4:
                    if (b2 == 11) {
                        this.f10185d = m8Var.m5851a();
                        continue;
                        m8Var.g();
                    }
                    break;
                case 5:
                    if (b2 == 10) {
                        this.f10186e = m8Var.m5845a();
                        a(true);
                        continue;
                        m8Var.g();
                    }
                    break;
                case 6:
                    if (b2 == 11) {
                        this.f10187f = m8Var.m5851a();
                        continue;
                        m8Var.g();
                    }
                    break;
                case 7:
                    if (b2 == 11) {
                        this.f10188g = m8Var.m5851a();
                        continue;
                        m8Var.g();
                    }
                    break;
                case 8:
                    if (b2 == 12) {
                        this.f10189h = new s7();
                        this.f10189h.b(m8Var);
                        continue;
                        m8Var.g();
                    }
                    break;
                case 9:
                    if (b2 == 11) {
                        this.f10190i = m8Var.m5851a();
                        continue;
                        m8Var.g();
                    }
                    break;
                case 10:
                    if (b2 == 11) {
                        this.f10191j = m8Var.m5851a();
                        continue;
                        m8Var.g();
                    }
                    break;
                case 11:
                    if (b2 == 2) {
                        this.f10192k = m8Var.m5855a();
                        b(true);
                        continue;
                        m8Var.g();
                    }
                    break;
                case 12:
                    if (b2 == 11) {
                        this.l = m8Var.m5851a();
                        continue;
                        m8Var.g();
                    }
                    break;
                case 13:
                    if (b2 == 11) {
                        this.m = m8Var.m5851a();
                        continue;
                        m8Var.g();
                    }
                    break;
                case 14:
                    if (b2 == 11) {
                        this.n = m8Var.m5851a();
                        continue;
                        m8Var.g();
                    }
                    break;
                case 15:
                    if (b2 == 6) {
                        this.o = m8Var.m5853a();
                        c(true);
                        continue;
                        m8Var.g();
                    }
                    break;
                case 16:
                    if (b2 == 6) {
                        this.p = m8Var.m5853a();
                        d(true);
                        continue;
                        m8Var.g();
                    }
                    break;
                case 20:
                    if (b2 == 11) {
                        this.q = m8Var.m5851a();
                        continue;
                        m8Var.g();
                    }
                    break;
                case 21:
                    if (b2 == 11) {
                        this.r = m8Var.m5851a();
                        continue;
                        m8Var.g();
                    }
                    break;
                case 22:
                    if (b2 == 8) {
                        this.s = m8Var.m5844a();
                        e(true);
                        continue;
                        m8Var.g();
                    }
                    break;
                case 23:
                    if (b2 == 13) {
                        l8 a3 = m8Var.m5848a();
                        this.t = new HashMap(a3.f10583c * 2);
                        for (int i2 = 0; i2 < a3.f10583c; i2++) {
                            this.t.put(m8Var.m5851a(), m8Var.m5851a());
                        }
                        m8Var.h();
                        continue;
                        m8Var.g();
                    }
                    break;
            }
            p8.a(m8Var, b2);
            m8Var.g();
        }
    }

    public void b(boolean z2) {
        this.u.set(1, z2);
    }

    public boolean b() {
        return this.f10183b != null;
    }

    public e7 c(String str) {
        this.f10187f = str;
        return this;
    }

    public void c(boolean z2) {
        this.u.set(2, z2);
    }

    public boolean c() {
        return this.f10184c != null;
    }

    public e7 d(String str) {
        this.f10188g = str;
        return this;
    }

    public void d(boolean z2) {
        this.u.set(3, z2);
    }

    public boolean d() {
        return this.f10185d != null;
    }

    public void e(boolean z2) {
        this.u.set(4, z2);
    }

    public boolean e() {
        return this.u.get(0);
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof e7)) {
            return m5689a((e7) obj);
        }
        return false;
    }

    public boolean f() {
        return this.f10187f != null;
    }

    public boolean g() {
        return this.f10188g != null;
    }

    public boolean h() {
        return this.f10189h != null;
    }

    public int hashCode() {
        return 0;
    }

    public boolean i() {
        return this.f10190i != null;
    }

    public boolean j() {
        return this.f10191j != null;
    }

    public boolean k() {
        return this.u.get(1);
    }

    public boolean l() {
        return this.l != null;
    }

    public boolean m() {
        return this.m != null;
    }

    public boolean n() {
        return this.n != null;
    }

    public boolean o() {
        return this.u.get(2);
    }

    public boolean p() {
        return this.u.get(3);
    }

    public boolean q() {
        return this.q != null;
    }

    public boolean r() {
        return this.r != null;
    }

    public boolean s() {
        return this.u.get(4);
    }

    public boolean t() {
        return this.t != null;
    }

    public String toString() {
        boolean z2;
        StringBuilder sb = new StringBuilder("XmPushActionAckMessage(");
        if (m5688a()) {
            sb.append("debug:");
            String str = this.f10182a;
            if (str == null) {
                sb.append("null");
            } else {
                sb.append(str);
            }
            z2 = false;
        } else {
            z2 = true;
        }
        if (b()) {
            if (!z2) {
                sb.append(", ");
            }
            sb.append("target:");
            d7 d7Var = this.f10183b;
            if (d7Var == null) {
                sb.append("null");
            } else {
                sb.append(d7Var);
            }
            z2 = false;
        }
        if (!z2) {
            sb.append(", ");
        }
        sb.append("id:");
        String str2 = this.f10184c;
        if (str2 == null) {
            sb.append("null");
        } else {
            sb.append(str2);
        }
        sb.append(", ");
        sb.append("appId:");
        String str3 = this.f10185d;
        if (str3 == null) {
            sb.append("null");
        } else {
            sb.append(str3);
        }
        sb.append(", ");
        sb.append("messageTs:");
        sb.append(this.f10186e);
        if (f()) {
            sb.append(", ");
            sb.append("topic:");
            String str4 = this.f10187f;
            if (str4 == null) {
                sb.append("null");
            } else {
                sb.append(str4);
            }
        }
        if (g()) {
            sb.append(", ");
            sb.append("aliasName:");
            String str5 = this.f10188g;
            if (str5 == null) {
                sb.append("null");
            } else {
                sb.append(str5);
            }
        }
        if (h()) {
            sb.append(", ");
            sb.append("request:");
            s7 s7Var = this.f10189h;
            if (s7Var == null) {
                sb.append("null");
            } else {
                sb.append(s7Var);
            }
        }
        if (i()) {
            sb.append(", ");
            sb.append("packageName:");
            String str6 = this.f10190i;
            if (str6 == null) {
                sb.append("null");
            } else {
                sb.append(str6);
            }
        }
        if (j()) {
            sb.append(", ");
            sb.append("category:");
            String str7 = this.f10191j;
            if (str7 == null) {
                sb.append("null");
            } else {
                sb.append(str7);
            }
        }
        if (k()) {
            sb.append(", ");
            sb.append("isOnline:");
            sb.append(this.f10192k);
        }
        if (l()) {
            sb.append(", ");
            sb.append("regId:");
            String str8 = this.l;
            if (str8 == null) {
                sb.append("null");
            } else {
                sb.append(str8);
            }
        }
        if (m()) {
            sb.append(", ");
            sb.append("callbackUrl:");
            String str9 = this.m;
            if (str9 == null) {
                sb.append("null");
            } else {
                sb.append(str9);
            }
        }
        if (n()) {
            sb.append(", ");
            sb.append("userAccount:");
            String str10 = this.n;
            if (str10 == null) {
                sb.append("null");
            } else {
                sb.append(str10);
            }
        }
        if (o()) {
            sb.append(", ");
            sb.append("deviceStatus:");
            sb.append((int) this.o);
        }
        if (p()) {
            sb.append(", ");
            sb.append("geoMsgStatus:");
            sb.append((int) this.p);
        }
        if (q()) {
            sb.append(", ");
            sb.append("imeiMd5:");
            String str11 = this.q;
            if (str11 == null) {
                sb.append("null");
            } else {
                sb.append(str11);
            }
        }
        if (r()) {
            sb.append(", ");
            sb.append("deviceId:");
            String str12 = this.r;
            if (str12 == null) {
                sb.append("null");
            } else {
                sb.append(str12);
            }
        }
        if (s()) {
            sb.append(", ");
            sb.append("passThrough:");
            sb.append(this.s);
        }
        if (t()) {
            sb.append(", ");
            sb.append("extra:");
            Map<String, String> map = this.t;
            if (map == null) {
                sb.append("null");
            } else {
                sb.append(map);
            }
        }
        sb.append(")");
        return sb.toString();
    }
}
