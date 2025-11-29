package d.l.c;

import java.io.Serializable;
import java.util.BitSet;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public class p7 implements a8<p7, Object>, Serializable, Cloneable {
    private static final r8 D = new r8("XmPushActionRegistration");
    private static final i8 E = new i8("", (byte) 11, 1);
    private static final i8 F = new i8("", (byte) 12, 2);
    private static final i8 G = new i8("", (byte) 11, 3);
    private static final i8 H = new i8("", (byte) 11, 4);
    private static final i8 I = new i8("", (byte) 11, 5);
    private static final i8 J = new i8("", (byte) 11, 6);
    private static final i8 K = new i8("", (byte) 11, 7);
    private static final i8 L = new i8("", (byte) 11, 8);
    private static final i8 M = new i8("", (byte) 11, 9);
    private static final i8 N = new i8("", (byte) 11, 10);
    private static final i8 O = new i8("", (byte) 11, 11);
    private static final i8 P = new i8("", (byte) 11, 12);
    private static final i8 Q = new i8("", (byte) 8, 13);
    private static final i8 R = new i8("", (byte) 8, 14);
    private static final i8 S = new i8("", (byte) 11, 15);
    private static final i8 T = new i8("", (byte) 11, 16);
    private static final i8 U = new i8("", (byte) 11, 17);
    private static final i8 V = new i8("", (byte) 11, 18);
    private static final i8 W = new i8("", (byte) 8, 19);
    private static final i8 X = new i8("", (byte) 8, 20);
    private static final i8 Y = new i8("", (byte) 2, 21);
    private static final i8 Z = new i8("", (byte) 10, 22);
    private static final i8 a0 = new i8("", (byte) 10, 23);
    private static final i8 b0 = new i8("", (byte) 11, 24);
    private static final i8 c0 = new i8("", (byte) 11, 25);
    private static final i8 d0 = new i8("", (byte) 13, 100);
    private static final i8 e0 = new i8("", (byte) 2, 101);
    private static final i8 f0 = new i8("", (byte) 11, 102);
    public String B;

    /* renamed from: a  reason: collision with root package name */
    public String f10734a;

    /* renamed from: b  reason: collision with root package name */
    public d7 f10735b;

    /* renamed from: c  reason: collision with root package name */
    public String f10736c;

    /* renamed from: d  reason: collision with root package name */
    public String f10737d;

    /* renamed from: e  reason: collision with root package name */
    public String f10738e;

    /* renamed from: f  reason: collision with root package name */
    public String f10739f;

    /* renamed from: g  reason: collision with root package name */
    public String f10740g;

    /* renamed from: h  reason: collision with root package name */
    public String f10741h;

    /* renamed from: i  reason: collision with root package name */
    public String f10742i;

    /* renamed from: j  reason: collision with root package name */
    public String f10743j;

    /* renamed from: k  reason: collision with root package name */
    public String f10744k;
    public String l;
    public int m;
    public int n;
    public String o;
    public String p;
    public String q;
    public String r;
    public int s;
    public c7 t;
    public long v;
    public long w;
    public String x;
    public String y;
    public Map<String, String> z;
    private BitSet C = new BitSet(7);
    public boolean u = true;
    public boolean A = false;

    public boolean A() {
        return this.y != null;
    }

    public boolean B() {
        return this.z != null;
    }

    /* renamed from: a */
    public int compareTo(p7 p7Var) {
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
        int a22;
        int a23;
        int a24;
        int a25;
        int a26;
        int a27;
        int a28;
        int a29;
        if (!p7.class.equals(p7Var.getClass())) {
            return p7.class.getName().compareTo(p7Var.getClass().getName());
        }
        int compareTo = Boolean.valueOf(m5878c()).compareTo(Boolean.valueOf(p7Var.m5878c()));
        if (compareTo != 0) {
            return compareTo;
        }
        if (m5878c() && (a29 = b8.a(this.f10734a, p7Var.f10734a)) != 0) {
            return a29;
        }
        int compareTo2 = Boolean.valueOf(m5879d()).compareTo(Boolean.valueOf(p7Var.m5879d()));
        if (compareTo2 != 0) {
            return compareTo2;
        }
        if (m5879d() && (a28 = b8.a(this.f10735b, p7Var.f10735b)) != 0) {
            return a28;
        }
        int compareTo3 = Boolean.valueOf(m5880e()).compareTo(Boolean.valueOf(p7Var.m5880e()));
        if (compareTo3 != 0) {
            return compareTo3;
        }
        if (m5880e() && (a27 = b8.a(this.f10736c, p7Var.f10736c)) != 0) {
            return a27;
        }
        int compareTo4 = Boolean.valueOf(f()).compareTo(Boolean.valueOf(p7Var.f()));
        if (compareTo4 != 0) {
            return compareTo4;
        }
        if (f() && (a26 = b8.a(this.f10737d, p7Var.f10737d)) != 0) {
            return a26;
        }
        int compareTo5 = Boolean.valueOf(g()).compareTo(Boolean.valueOf(p7Var.g()));
        if (compareTo5 != 0) {
            return compareTo5;
        }
        if (g() && (a25 = b8.a(this.f10738e, p7Var.f10738e)) != 0) {
            return a25;
        }
        int compareTo6 = Boolean.valueOf(h()).compareTo(Boolean.valueOf(p7Var.h()));
        if (compareTo6 != 0) {
            return compareTo6;
        }
        if (h() && (a24 = b8.a(this.f10739f, p7Var.f10739f)) != 0) {
            return a24;
        }
        int compareTo7 = Boolean.valueOf(i()).compareTo(Boolean.valueOf(p7Var.i()));
        if (compareTo7 != 0) {
            return compareTo7;
        }
        if (i() && (a23 = b8.a(this.f10740g, p7Var.f10740g)) != 0) {
            return a23;
        }
        int compareTo8 = Boolean.valueOf(j()).compareTo(Boolean.valueOf(p7Var.j()));
        if (compareTo8 != 0) {
            return compareTo8;
        }
        if (j() && (a22 = b8.a(this.f10741h, p7Var.f10741h)) != 0) {
            return a22;
        }
        int compareTo9 = Boolean.valueOf(k()).compareTo(Boolean.valueOf(p7Var.k()));
        if (compareTo9 != 0) {
            return compareTo9;
        }
        if (k() && (a21 = b8.a(this.f10742i, p7Var.f10742i)) != 0) {
            return a21;
        }
        int compareTo10 = Boolean.valueOf(l()).compareTo(Boolean.valueOf(p7Var.l()));
        if (compareTo10 != 0) {
            return compareTo10;
        }
        if (l() && (a20 = b8.a(this.f10743j, p7Var.f10743j)) != 0) {
            return a20;
        }
        int compareTo11 = Boolean.valueOf(m()).compareTo(Boolean.valueOf(p7Var.m()));
        if (compareTo11 != 0) {
            return compareTo11;
        }
        if (m() && (a19 = b8.a(this.f10744k, p7Var.f10744k)) != 0) {
            return a19;
        }
        int compareTo12 = Boolean.valueOf(n()).compareTo(Boolean.valueOf(p7Var.n()));
        if (compareTo12 != 0) {
            return compareTo12;
        }
        if (n() && (a18 = b8.a(this.l, p7Var.l)) != 0) {
            return a18;
        }
        int compareTo13 = Boolean.valueOf(o()).compareTo(Boolean.valueOf(p7Var.o()));
        if (compareTo13 != 0) {
            return compareTo13;
        }
        if (o() && (a17 = b8.a(this.m, p7Var.m)) != 0) {
            return a17;
        }
        int compareTo14 = Boolean.valueOf(p()).compareTo(Boolean.valueOf(p7Var.p()));
        if (compareTo14 != 0) {
            return compareTo14;
        }
        if (p() && (a16 = b8.a(this.n, p7Var.n)) != 0) {
            return a16;
        }
        int compareTo15 = Boolean.valueOf(q()).compareTo(Boolean.valueOf(p7Var.q()));
        if (compareTo15 != 0) {
            return compareTo15;
        }
        if (q() && (a15 = b8.a(this.o, p7Var.o)) != 0) {
            return a15;
        }
        int compareTo16 = Boolean.valueOf(r()).compareTo(Boolean.valueOf(p7Var.r()));
        if (compareTo16 != 0) {
            return compareTo16;
        }
        if (r() && (a14 = b8.a(this.p, p7Var.p)) != 0) {
            return a14;
        }
        int compareTo17 = Boolean.valueOf(s()).compareTo(Boolean.valueOf(p7Var.s()));
        if (compareTo17 != 0) {
            return compareTo17;
        }
        if (s() && (a13 = b8.a(this.q, p7Var.q)) != 0) {
            return a13;
        }
        int compareTo18 = Boolean.valueOf(t()).compareTo(Boolean.valueOf(p7Var.t()));
        if (compareTo18 != 0) {
            return compareTo18;
        }
        if (t() && (a12 = b8.a(this.r, p7Var.r)) != 0) {
            return a12;
        }
        int compareTo19 = Boolean.valueOf(u()).compareTo(Boolean.valueOf(p7Var.u()));
        if (compareTo19 != 0) {
            return compareTo19;
        }
        if (u() && (a11 = b8.a(this.s, p7Var.s)) != 0) {
            return a11;
        }
        int compareTo20 = Boolean.valueOf(v()).compareTo(Boolean.valueOf(p7Var.v()));
        if (compareTo20 != 0) {
            return compareTo20;
        }
        if (v() && (a10 = b8.a(this.t, p7Var.t)) != 0) {
            return a10;
        }
        int compareTo21 = Boolean.valueOf(w()).compareTo(Boolean.valueOf(p7Var.w()));
        if (compareTo21 != 0) {
            return compareTo21;
        }
        if (w() && (a9 = b8.a(this.u, p7Var.u)) != 0) {
            return a9;
        }
        int compareTo22 = Boolean.valueOf(x()).compareTo(Boolean.valueOf(p7Var.x()));
        if (compareTo22 != 0) {
            return compareTo22;
        }
        if (x() && (a8 = b8.a(this.v, p7Var.v)) != 0) {
            return a8;
        }
        int compareTo23 = Boolean.valueOf(y()).compareTo(Boolean.valueOf(p7Var.y()));
        if (compareTo23 != 0) {
            return compareTo23;
        }
        if (y() && (a7 = b8.a(this.w, p7Var.w)) != 0) {
            return a7;
        }
        int compareTo24 = Boolean.valueOf(z()).compareTo(Boolean.valueOf(p7Var.z()));
        if (compareTo24 != 0) {
            return compareTo24;
        }
        if (z() && (a6 = b8.a(this.x, p7Var.x)) != 0) {
            return a6;
        }
        int compareTo25 = Boolean.valueOf(A()).compareTo(Boolean.valueOf(p7Var.A()));
        if (compareTo25 != 0) {
            return compareTo25;
        }
        if (A() && (a5 = b8.a(this.y, p7Var.y)) != 0) {
            return a5;
        }
        int compareTo26 = Boolean.valueOf(B()).compareTo(Boolean.valueOf(p7Var.B()));
        if (compareTo26 != 0) {
            return compareTo26;
        }
        if (B() && (a4 = b8.a(this.z, p7Var.z)) != 0) {
            return a4;
        }
        int compareTo27 = Boolean.valueOf(a()).compareTo(Boolean.valueOf(p7Var.a()));
        if (compareTo27 != 0) {
            return compareTo27;
        }
        if (a() && (a3 = b8.a(this.A, p7Var.A)) != 0) {
            return a3;
        }
        int compareTo28 = Boolean.valueOf(b()).compareTo(Boolean.valueOf(p7Var.b()));
        if (compareTo28 != 0) {
            return compareTo28;
        }
        if (!b() || (a2 = b8.a(this.B, p7Var.B)) == 0) {
            return 0;
        }
        return a2;
    }

    public p7 a(int i2) {
        this.m = i2;
        a(true);
        return this;
    }

    public p7 a(c7 c7Var) {
        this.t = c7Var;
        return this;
    }

    public p7 a(String str) {
        this.f10736c = str;
        return this;
    }

    @Override // d.l.c.a8
    public void a(m8 m8Var) {
        m5877c();
        m8Var.a(D);
        if (this.f10734a != null && m5878c()) {
            m8Var.a(E);
            m8Var.a(this.f10734a);
            m8Var.b();
        }
        if (this.f10735b != null && m5879d()) {
            m8Var.a(F);
            this.f10735b.a(m8Var);
            m8Var.b();
        }
        if (this.f10736c != null) {
            m8Var.a(G);
            m8Var.a(this.f10736c);
            m8Var.b();
        }
        if (this.f10737d != null) {
            m8Var.a(H);
            m8Var.a(this.f10737d);
            m8Var.b();
        }
        if (this.f10738e != null && g()) {
            m8Var.a(I);
            m8Var.a(this.f10738e);
            m8Var.b();
        }
        if (this.f10739f != null && h()) {
            m8Var.a(J);
            m8Var.a(this.f10739f);
            m8Var.b();
        }
        if (this.f10740g != null) {
            m8Var.a(K);
            m8Var.a(this.f10740g);
            m8Var.b();
        }
        if (this.f10741h != null && j()) {
            m8Var.a(L);
            m8Var.a(this.f10741h);
            m8Var.b();
        }
        if (this.f10742i != null && k()) {
            m8Var.a(M);
            m8Var.a(this.f10742i);
            m8Var.b();
        }
        if (this.f10743j != null && l()) {
            m8Var.a(N);
            m8Var.a(this.f10743j);
            m8Var.b();
        }
        if (this.f10744k != null && m()) {
            m8Var.a(O);
            m8Var.a(this.f10744k);
            m8Var.b();
        }
        if (this.l != null && n()) {
            m8Var.a(P);
            m8Var.a(this.l);
            m8Var.b();
        }
        if (o()) {
            m8Var.a(Q);
            m8Var.mo5728a(this.m);
            m8Var.b();
        }
        if (p()) {
            m8Var.a(R);
            m8Var.mo5728a(this.n);
            m8Var.b();
        }
        if (this.o != null && q()) {
            m8Var.a(S);
            m8Var.a(this.o);
            m8Var.b();
        }
        if (this.p != null && r()) {
            m8Var.a(T);
            m8Var.a(this.p);
            m8Var.b();
        }
        if (this.q != null && s()) {
            m8Var.a(U);
            m8Var.a(this.q);
            m8Var.b();
        }
        if (this.r != null && t()) {
            m8Var.a(V);
            m8Var.a(this.r);
            m8Var.b();
        }
        if (u()) {
            m8Var.a(W);
            m8Var.mo5728a(this.s);
            m8Var.b();
        }
        if (this.t != null && v()) {
            m8Var.a(X);
            m8Var.mo5728a(this.t.a());
            m8Var.b();
        }
        if (w()) {
            m8Var.a(Y);
            m8Var.a(this.u);
            m8Var.b();
        }
        if (x()) {
            m8Var.a(Z);
            m8Var.a(this.v);
            m8Var.b();
        }
        if (y()) {
            m8Var.a(a0);
            m8Var.a(this.w);
            m8Var.b();
        }
        if (this.x != null && z()) {
            m8Var.a(b0);
            m8Var.a(this.x);
            m8Var.b();
        }
        if (this.y != null && A()) {
            m8Var.a(c0);
            m8Var.a(this.y);
            m8Var.b();
        }
        if (this.z != null && B()) {
            m8Var.a(d0);
            m8Var.a(new l8((byte) 11, (byte) 11, this.z.size()));
            for (Map.Entry<String, String> entry : this.z.entrySet()) {
                m8Var.a(entry.getKey());
                m8Var.a(entry.getValue());
            }
            m8Var.d();
            m8Var.b();
        }
        if (a()) {
            m8Var.a(e0);
            m8Var.a(this.A);
            m8Var.b();
        }
        if (this.B != null && b()) {
            m8Var.a(f0);
            m8Var.a(this.B);
            m8Var.b();
        }
        m8Var.c();
        m8Var.m5854a();
    }

    public void a(boolean z) {
        this.C.set(0, z);
    }

    public boolean a() {
        return this.C.get(6);
    }

    /* renamed from: a  reason: collision with other method in class */
    public boolean m5876a(p7 p7Var) {
        if (p7Var == null) {
            return false;
        }
        boolean c2 = m5878c();
        boolean c3 = p7Var.m5878c();
        if ((c2 || c3) && (!c2 || !c3 || !this.f10734a.equals(p7Var.f10734a))) {
            return false;
        }
        boolean d2 = m5879d();
        boolean d3 = p7Var.m5879d();
        if ((d2 || d3) && (!d2 || !d3 || !this.f10735b.m5682a(p7Var.f10735b))) {
            return false;
        }
        boolean e2 = m5880e();
        boolean e3 = p7Var.m5880e();
        if ((e2 || e3) && (!e2 || !e3 || !this.f10736c.equals(p7Var.f10736c))) {
            return false;
        }
        boolean f2 = f();
        boolean f3 = p7Var.f();
        if ((f2 || f3) && (!f2 || !f3 || !this.f10737d.equals(p7Var.f10737d))) {
            return false;
        }
        boolean g2 = g();
        boolean g3 = p7Var.g();
        if ((g2 || g3) && (!g2 || !g3 || !this.f10738e.equals(p7Var.f10738e))) {
            return false;
        }
        boolean h2 = h();
        boolean h3 = p7Var.h();
        if ((h2 || h3) && (!h2 || !h3 || !this.f10739f.equals(p7Var.f10739f))) {
            return false;
        }
        boolean i2 = i();
        boolean i3 = p7Var.i();
        if ((i2 || i3) && (!i2 || !i3 || !this.f10740g.equals(p7Var.f10740g))) {
            return false;
        }
        boolean j2 = j();
        boolean j3 = p7Var.j();
        if ((j2 || j3) && (!j2 || !j3 || !this.f10741h.equals(p7Var.f10741h))) {
            return false;
        }
        boolean k2 = k();
        boolean k3 = p7Var.k();
        if ((k2 || k3) && (!k2 || !k3 || !this.f10742i.equals(p7Var.f10742i))) {
            return false;
        }
        boolean l = l();
        boolean l2 = p7Var.l();
        if ((l || l2) && (!l || !l2 || !this.f10743j.equals(p7Var.f10743j))) {
            return false;
        }
        boolean m = m();
        boolean m2 = p7Var.m();
        if ((m || m2) && (!m || !m2 || !this.f10744k.equals(p7Var.f10744k))) {
            return false;
        }
        boolean n = n();
        boolean n2 = p7Var.n();
        if ((n || n2) && (!n || !n2 || !this.l.equals(p7Var.l))) {
            return false;
        }
        boolean o = o();
        boolean o2 = p7Var.o();
        if ((o || o2) && (!o || !o2 || this.m != p7Var.m)) {
            return false;
        }
        boolean p = p();
        boolean p2 = p7Var.p();
        if ((p || p2) && (!p || !p2 || this.n != p7Var.n)) {
            return false;
        }
        boolean q = q();
        boolean q2 = p7Var.q();
        if ((q || q2) && (!q || !q2 || !this.o.equals(p7Var.o))) {
            return false;
        }
        boolean r = r();
        boolean r2 = p7Var.r();
        if ((r || r2) && (!r || !r2 || !this.p.equals(p7Var.p))) {
            return false;
        }
        boolean s = s();
        boolean s2 = p7Var.s();
        if ((s || s2) && (!s || !s2 || !this.q.equals(p7Var.q))) {
            return false;
        }
        boolean t = t();
        boolean t2 = p7Var.t();
        if ((t || t2) && (!t || !t2 || !this.r.equals(p7Var.r))) {
            return false;
        }
        boolean u = u();
        boolean u2 = p7Var.u();
        if ((u || u2) && (!u || !u2 || this.s != p7Var.s)) {
            return false;
        }
        boolean v = v();
        boolean v2 = p7Var.v();
        if ((v || v2) && (!v || !v2 || !this.t.equals(p7Var.t))) {
            return false;
        }
        boolean w = w();
        boolean w2 = p7Var.w();
        if ((w || w2) && (!w || !w2 || this.u != p7Var.u)) {
            return false;
        }
        boolean x = x();
        boolean x2 = p7Var.x();
        if ((x || x2) && (!x || !x2 || this.v != p7Var.v)) {
            return false;
        }
        boolean y = y();
        boolean y2 = p7Var.y();
        if ((y || y2) && (!y || !y2 || this.w != p7Var.w)) {
            return false;
        }
        boolean z = z();
        boolean z2 = p7Var.z();
        if ((z || z2) && (!z || !z2 || !this.x.equals(p7Var.x))) {
            return false;
        }
        boolean A = A();
        boolean A2 = p7Var.A();
        if ((A || A2) && (!A || !A2 || !this.y.equals(p7Var.y))) {
            return false;
        }
        boolean B = B();
        boolean B2 = p7Var.B();
        if ((B || B2) && (!B || !B2 || !this.z.equals(p7Var.z))) {
            return false;
        }
        boolean a2 = a();
        boolean a3 = p7Var.a();
        if ((a2 || a3) && (!a2 || !a3 || this.A != p7Var.A)) {
            return false;
        }
        boolean b2 = b();
        boolean b3 = p7Var.b();
        if (b2 || b3) {
            return b2 && b3 && this.B.equals(p7Var.B);
        }
        return true;
    }

    public p7 b(int i2) {
        this.n = i2;
        b(true);
        return this;
    }

    public p7 b(String str) {
        this.f10737d = str;
        return this;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // d.l.c.a8
    public void b(m8 m8Var) {
        m8Var.m5850a();
        while (true) {
            i8 a2 = m8Var.m5846a();
            byte b2 = a2.f10369b;
            if (b2 == 0) {
                m8Var.f();
                m5877c();
                return;
            }
            short s = a2.f10370c;
            switch (s) {
                case 1:
                    if (b2 == 11) {
                        this.f10734a = m8Var.m5851a();
                        continue;
                        m8Var.g();
                    }
                    break;
                case 2:
                    if (b2 == 12) {
                        this.f10735b = new d7();
                        this.f10735b.b(m8Var);
                        continue;
                        m8Var.g();
                    }
                    break;
                case 3:
                    if (b2 == 11) {
                        this.f10736c = m8Var.m5851a();
                        continue;
                        m8Var.g();
                    }
                    break;
                case 4:
                    if (b2 == 11) {
                        this.f10737d = m8Var.m5851a();
                        continue;
                        m8Var.g();
                    }
                    break;
                case 5:
                    if (b2 == 11) {
                        this.f10738e = m8Var.m5851a();
                        continue;
                        m8Var.g();
                    }
                    break;
                case 6:
                    if (b2 == 11) {
                        this.f10739f = m8Var.m5851a();
                        continue;
                        m8Var.g();
                    }
                    break;
                case 7:
                    if (b2 == 11) {
                        this.f10740g = m8Var.m5851a();
                        continue;
                        m8Var.g();
                    }
                    break;
                case 8:
                    if (b2 == 11) {
                        this.f10741h = m8Var.m5851a();
                        continue;
                        m8Var.g();
                    }
                    break;
                case 9:
                    if (b2 == 11) {
                        this.f10742i = m8Var.m5851a();
                        continue;
                        m8Var.g();
                    }
                    break;
                case 10:
                    if (b2 == 11) {
                        this.f10743j = m8Var.m5851a();
                        continue;
                        m8Var.g();
                    }
                    break;
                case 11:
                    if (b2 == 11) {
                        this.f10744k = m8Var.m5851a();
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
                    if (b2 == 8) {
                        this.m = m8Var.m5844a();
                        a(true);
                        continue;
                        m8Var.g();
                    }
                    break;
                case 14:
                    if (b2 == 8) {
                        this.n = m8Var.m5844a();
                        b(true);
                        continue;
                        m8Var.g();
                    }
                    break;
                case 15:
                    if (b2 == 11) {
                        this.o = m8Var.m5851a();
                        continue;
                        m8Var.g();
                    }
                    break;
                case 16:
                    if (b2 == 11) {
                        this.p = m8Var.m5851a();
                        continue;
                        m8Var.g();
                    }
                    break;
                case 17:
                    if (b2 == 11) {
                        this.q = m8Var.m5851a();
                        continue;
                        m8Var.g();
                    }
                    break;
                case 18:
                    if (b2 == 11) {
                        this.r = m8Var.m5851a();
                        continue;
                        m8Var.g();
                    }
                    break;
                case 19:
                    if (b2 == 8) {
                        this.s = m8Var.m5844a();
                        c(true);
                        continue;
                        m8Var.g();
                    }
                    break;
                case 20:
                    if (b2 == 8) {
                        this.t = c7.a(m8Var.m5844a());
                        continue;
                        m8Var.g();
                    }
                    break;
                case 21:
                    if (b2 == 2) {
                        this.u = m8Var.m5855a();
                        d(true);
                        continue;
                        m8Var.g();
                    }
                    break;
                case 22:
                    if (b2 == 10) {
                        this.v = m8Var.m5845a();
                        e(true);
                        continue;
                        m8Var.g();
                    }
                    break;
                case 23:
                    if (b2 == 10) {
                        this.w = m8Var.m5845a();
                        f(true);
                        continue;
                        m8Var.g();
                    }
                    break;
                case 24:
                    if (b2 == 11) {
                        this.x = m8Var.m5851a();
                        continue;
                        m8Var.g();
                    }
                    break;
                case 25:
                    if (b2 == 11) {
                        this.y = m8Var.m5851a();
                        continue;
                        m8Var.g();
                    }
                    break;
                default:
                    switch (s) {
                        case 100:
                            if (b2 == 13) {
                                l8 a3 = m8Var.m5848a();
                                this.z = new HashMap(a3.f10583c * 2);
                                for (int i2 = 0; i2 < a3.f10583c; i2++) {
                                    this.z.put(m8Var.m5851a(), m8Var.m5851a());
                                }
                                m8Var.h();
                                break;
                            }
                            break;
                        case 101:
                            if (b2 == 2) {
                                this.A = m8Var.m5855a();
                                g(true);
                                break;
                            }
                            break;
                        case 102:
                            if (b2 == 11) {
                                this.B = m8Var.m5851a();
                                continue;
                            }
                            break;
                    }
                    m8Var.g();
                    break;
            }
            p8.a(m8Var, b2);
            m8Var.g();
        }
    }

    public void b(boolean z) {
        this.C.set(1, z);
    }

    public boolean b() {
        return this.B != null;
    }

    public p7 c(int i2) {
        this.s = i2;
        c(true);
        return this;
    }

    public p7 c(String str) {
        this.f10738e = str;
        return this;
    }

    public String c() {
        return this.f10736c;
    }

    /* renamed from: c  reason: collision with other method in class */
    public void m5877c() {
        if (this.f10736c == null) {
            throw new n8("Required field 'id' was not present! Struct: " + toString());
        } else if (this.f10737d == null) {
            throw new n8("Required field 'appId' was not present! Struct: " + toString());
        } else if (this.f10740g == null) {
            throw new n8("Required field 'token' was not present! Struct: " + toString());
        }
    }

    public void c(boolean z) {
        this.C.set(2, z);
    }

    /* renamed from: c  reason: collision with other method in class */
    public boolean m5878c() {
        return this.f10734a != null;
    }

    public p7 d(String str) {
        this.f10739f = str;
        return this;
    }

    public String d() {
        return this.f10737d;
    }

    public void d(boolean z) {
        this.C.set(3, z);
    }

    /* renamed from: d  reason: collision with other method in class */
    public boolean m5879d() {
        return this.f10735b != null;
    }

    public p7 e(String str) {
        this.f10740g = str;
        return this;
    }

    public String e() {
        return this.f10740g;
    }

    public void e(boolean z) {
        this.C.set(4, z);
    }

    /* renamed from: e  reason: collision with other method in class */
    public boolean m5880e() {
        return this.f10736c != null;
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof p7)) {
            return m5876a((p7) obj);
        }
        return false;
    }

    public p7 f(String str) {
        this.f10741h = str;
        return this;
    }

    public void f(boolean z) {
        this.C.set(5, z);
    }

    public boolean f() {
        return this.f10737d != null;
    }

    public p7 g(String str) {
        this.l = str;
        return this;
    }

    public void g(boolean z) {
        this.C.set(6, z);
    }

    public boolean g() {
        return this.f10738e != null;
    }

    public p7 h(String str) {
        this.o = str;
        return this;
    }

    public boolean h() {
        return this.f10739f != null;
    }

    public int hashCode() {
        return 0;
    }

    public p7 i(String str) {
        this.p = str;
        return this;
    }

    public boolean i() {
        return this.f10740g != null;
    }

    public p7 j(String str) {
        this.q = str;
        return this;
    }

    public boolean j() {
        return this.f10741h != null;
    }

    public p7 k(String str) {
        this.r = str;
        return this;
    }

    public boolean k() {
        return this.f10742i != null;
    }

    public boolean l() {
        return this.f10743j != null;
    }

    public boolean m() {
        return this.f10744k != null;
    }

    public boolean n() {
        return this.l != null;
    }

    public boolean o() {
        return this.C.get(0);
    }

    public boolean p() {
        return this.C.get(1);
    }

    public boolean q() {
        return this.o != null;
    }

    public boolean r() {
        return this.p != null;
    }

    public boolean s() {
        return this.q != null;
    }

    public boolean t() {
        return this.r != null;
    }

    public String toString() {
        boolean z;
        StringBuilder sb = new StringBuilder("XmPushActionRegistration(");
        if (m5878c()) {
            sb.append("debug:");
            String str = this.f10734a;
            if (str == null) {
                sb.append("null");
            } else {
                sb.append(str);
            }
            z = false;
        } else {
            z = true;
        }
        if (m5879d()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append("target:");
            d7 d7Var = this.f10735b;
            if (d7Var == null) {
                sb.append("null");
            } else {
                sb.append(d7Var);
            }
            z = false;
        }
        if (!z) {
            sb.append(", ");
        }
        sb.append("id:");
        String str2 = this.f10736c;
        if (str2 == null) {
            sb.append("null");
        } else {
            sb.append(str2);
        }
        sb.append(", ");
        sb.append("appId:");
        String str3 = this.f10737d;
        if (str3 == null) {
            sb.append("null");
        } else {
            sb.append(str3);
        }
        if (g()) {
            sb.append(", ");
            sb.append("appVersion:");
            String str4 = this.f10738e;
            if (str4 == null) {
                sb.append("null");
            } else {
                sb.append(str4);
            }
        }
        if (h()) {
            sb.append(", ");
            sb.append("packageName:");
            String str5 = this.f10739f;
            if (str5 == null) {
                sb.append("null");
            } else {
                sb.append(str5);
            }
        }
        sb.append(", ");
        sb.append("token:");
        String str6 = this.f10740g;
        if (str6 == null) {
            sb.append("null");
        } else {
            sb.append(str6);
        }
        if (j()) {
            sb.append(", ");
            sb.append("deviceId:");
            String str7 = this.f10741h;
            if (str7 == null) {
                sb.append("null");
            } else {
                sb.append(str7);
            }
        }
        if (k()) {
            sb.append(", ");
            sb.append("aliasName:");
            String str8 = this.f10742i;
            if (str8 == null) {
                sb.append("null");
            } else {
                sb.append(str8);
            }
        }
        if (l()) {
            sb.append(", ");
            sb.append("sdkVersion:");
            String str9 = this.f10743j;
            if (str9 == null) {
                sb.append("null");
            } else {
                sb.append(str9);
            }
        }
        if (m()) {
            sb.append(", ");
            sb.append("regId:");
            String str10 = this.f10744k;
            if (str10 == null) {
                sb.append("null");
            } else {
                sb.append(str10);
            }
        }
        if (n()) {
            sb.append(", ");
            sb.append("pushSdkVersionName:");
            String str11 = this.l;
            if (str11 == null) {
                sb.append("null");
            } else {
                sb.append(str11);
            }
        }
        if (o()) {
            sb.append(", ");
            sb.append("pushSdkVersionCode:");
            sb.append(this.m);
        }
        if (p()) {
            sb.append(", ");
            sb.append("appVersionCode:");
            sb.append(this.n);
        }
        if (q()) {
            sb.append(", ");
            sb.append("androidId:");
            String str12 = this.o;
            if (str12 == null) {
                sb.append("null");
            } else {
                sb.append(str12);
            }
        }
        if (r()) {
            sb.append(", ");
            sb.append("imei:");
            String str13 = this.p;
            if (str13 == null) {
                sb.append("null");
            } else {
                sb.append(str13);
            }
        }
        if (s()) {
            sb.append(", ");
            sb.append("serial:");
            String str14 = this.q;
            if (str14 == null) {
                sb.append("null");
            } else {
                sb.append(str14);
            }
        }
        if (t()) {
            sb.append(", ");
            sb.append("imeiMd5:");
            String str15 = this.r;
            if (str15 == null) {
                sb.append("null");
            } else {
                sb.append(str15);
            }
        }
        if (u()) {
            sb.append(", ");
            sb.append("spaceId:");
            sb.append(this.s);
        }
        if (v()) {
            sb.append(", ");
            sb.append("reason:");
            c7 c7Var = this.t;
            if (c7Var == null) {
                sb.append("null");
            } else {
                sb.append(c7Var);
            }
        }
        if (w()) {
            sb.append(", ");
            sb.append("validateToken:");
            sb.append(this.u);
        }
        if (x()) {
            sb.append(", ");
            sb.append("miid:");
            sb.append(this.v);
        }
        if (y()) {
            sb.append(", ");
            sb.append("createdTs:");
            sb.append(this.w);
        }
        if (z()) {
            sb.append(", ");
            sb.append("subImei:");
            String str16 = this.x;
            if (str16 == null) {
                sb.append("null");
            } else {
                sb.append(str16);
            }
        }
        if (A()) {
            sb.append(", ");
            sb.append("subImeiMd5:");
            String str17 = this.y;
            if (str17 == null) {
                sb.append("null");
            } else {
                sb.append(str17);
            }
        }
        if (B()) {
            sb.append(", ");
            sb.append("connectionAttrs:");
            Map<String, String> map = this.z;
            if (map == null) {
                sb.append("null");
            } else {
                sb.append(map);
            }
        }
        if (a()) {
            sb.append(", ");
            sb.append("cleanOldRegInfo:");
            sb.append(this.A);
        }
        if (b()) {
            sb.append(", ");
            sb.append("oldRegId:");
            String str18 = this.B;
            if (str18 == null) {
                sb.append("null");
            } else {
                sb.append(str18);
            }
        }
        sb.append(")");
        return sb.toString();
    }

    public boolean u() {
        return this.C.get(2);
    }

    public boolean v() {
        return this.t != null;
    }

    public boolean w() {
        return this.C.get(3);
    }

    public boolean x() {
        return this.C.get(4);
    }

    public boolean y() {
        return this.C.get(5);
    }

    public boolean z() {
        return this.x != null;
    }
}
