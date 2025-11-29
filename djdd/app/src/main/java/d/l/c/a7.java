package d.l.c;

import java.io.Serializable;
import java.util.BitSet;

/* loaded from: classes.dex */
public class a7 implements a8<a7, Object>, Serializable, Cloneable {

    /* renamed from: a  reason: collision with root package name */
    public d7 f10056a;

    /* renamed from: b  reason: collision with root package name */
    public String f10057b;

    /* renamed from: c  reason: collision with root package name */
    public String f10058c;

    /* renamed from: d  reason: collision with root package name */
    public String f10059d;

    /* renamed from: e  reason: collision with root package name */
    public long f10060e;

    /* renamed from: f  reason: collision with root package name */
    public long f10061f;

    /* renamed from: g  reason: collision with root package name */
    public String f10062g;

    /* renamed from: h  reason: collision with root package name */
    public String f10063h;

    /* renamed from: i  reason: collision with root package name */
    public String f10064i;

    /* renamed from: j  reason: collision with root package name */
    public String f10065j;

    /* renamed from: k  reason: collision with root package name */
    public String f10066k;
    public b7 l;
    public String m;
    public String o;
    public long p;
    public String q;
    public String r;
    private static final r8 t = new r8("PushMessage");
    private static final i8 u = new i8("", (byte) 12, 1);
    private static final i8 v = new i8("", (byte) 11, 2);
    private static final i8 w = new i8("", (byte) 11, 3);
    private static final i8 x = new i8("", (byte) 11, 4);
    private static final i8 y = new i8("", (byte) 10, 5);
    private static final i8 z = new i8("", (byte) 10, 6);
    private static final i8 A = new i8("", (byte) 11, 7);
    private static final i8 B = new i8("", (byte) 11, 8);
    private static final i8 C = new i8("", (byte) 11, 9);
    private static final i8 D = new i8("", (byte) 11, 10);
    private static final i8 E = new i8("", (byte) 11, 11);
    private static final i8 F = new i8("", (byte) 12, 12);
    private static final i8 G = new i8("", (byte) 11, 13);
    private static final i8 H = new i8("", (byte) 2, 14);
    private static final i8 I = new i8("", (byte) 11, 15);
    private static final i8 J = new i8("", (byte) 10, 16);
    private static final i8 K = new i8("", (byte) 11, 20);
    private static final i8 L = new i8("", (byte) 11, 21);
    private BitSet s = new BitSet(4);
    public boolean n = false;

    /* renamed from: a */
    public int compareTo(a7 a7Var) {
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
        if (!a7.class.equals(a7Var.getClass())) {
            return a7.class.getName().compareTo(a7Var.getClass().getName());
        }
        int compareTo = Boolean.valueOf(m5614a()).compareTo(Boolean.valueOf(a7Var.m5614a()));
        if (compareTo != 0) {
            return compareTo;
        }
        if (m5614a() && (a19 = b8.a(this.f10056a, a7Var.f10056a)) != 0) {
            return a19;
        }
        int compareTo2 = Boolean.valueOf(m5616b()).compareTo(Boolean.valueOf(a7Var.m5616b()));
        if (compareTo2 != 0) {
            return compareTo2;
        }
        if (m5616b() && (a18 = b8.a(this.f10057b, a7Var.f10057b)) != 0) {
            return a18;
        }
        int compareTo3 = Boolean.valueOf(m5617c()).compareTo(Boolean.valueOf(a7Var.m5617c()));
        if (compareTo3 != 0) {
            return compareTo3;
        }
        if (m5617c() && (a17 = b8.a(this.f10058c, a7Var.f10058c)) != 0) {
            return a17;
        }
        int compareTo4 = Boolean.valueOf(d()).compareTo(Boolean.valueOf(a7Var.d()));
        if (compareTo4 != 0) {
            return compareTo4;
        }
        if (d() && (a16 = b8.a(this.f10059d, a7Var.f10059d)) != 0) {
            return a16;
        }
        int compareTo5 = Boolean.valueOf(e()).compareTo(Boolean.valueOf(a7Var.e()));
        if (compareTo5 != 0) {
            return compareTo5;
        }
        if (e() && (a15 = b8.a(this.f10060e, a7Var.f10060e)) != 0) {
            return a15;
        }
        int compareTo6 = Boolean.valueOf(f()).compareTo(Boolean.valueOf(a7Var.f()));
        if (compareTo6 != 0) {
            return compareTo6;
        }
        if (f() && (a14 = b8.a(this.f10061f, a7Var.f10061f)) != 0) {
            return a14;
        }
        int compareTo7 = Boolean.valueOf(g()).compareTo(Boolean.valueOf(a7Var.g()));
        if (compareTo7 != 0) {
            return compareTo7;
        }
        if (g() && (a13 = b8.a(this.f10062g, a7Var.f10062g)) != 0) {
            return a13;
        }
        int compareTo8 = Boolean.valueOf(h()).compareTo(Boolean.valueOf(a7Var.h()));
        if (compareTo8 != 0) {
            return compareTo8;
        }
        if (h() && (a12 = b8.a(this.f10063h, a7Var.f10063h)) != 0) {
            return a12;
        }
        int compareTo9 = Boolean.valueOf(i()).compareTo(Boolean.valueOf(a7Var.i()));
        if (compareTo9 != 0) {
            return compareTo9;
        }
        if (i() && (a11 = b8.a(this.f10064i, a7Var.f10064i)) != 0) {
            return a11;
        }
        int compareTo10 = Boolean.valueOf(j()).compareTo(Boolean.valueOf(a7Var.j()));
        if (compareTo10 != 0) {
            return compareTo10;
        }
        if (j() && (a10 = b8.a(this.f10065j, a7Var.f10065j)) != 0) {
            return a10;
        }
        int compareTo11 = Boolean.valueOf(k()).compareTo(Boolean.valueOf(a7Var.k()));
        if (compareTo11 != 0) {
            return compareTo11;
        }
        if (k() && (a9 = b8.a(this.f10066k, a7Var.f10066k)) != 0) {
            return a9;
        }
        int compareTo12 = Boolean.valueOf(l()).compareTo(Boolean.valueOf(a7Var.l()));
        if (compareTo12 != 0) {
            return compareTo12;
        }
        if (l() && (a8 = b8.a(this.l, a7Var.l)) != 0) {
            return a8;
        }
        int compareTo13 = Boolean.valueOf(m()).compareTo(Boolean.valueOf(a7Var.m()));
        if (compareTo13 != 0) {
            return compareTo13;
        }
        if (m() && (a7 = b8.a(this.m, a7Var.m)) != 0) {
            return a7;
        }
        int compareTo14 = Boolean.valueOf(n()).compareTo(Boolean.valueOf(a7Var.n()));
        if (compareTo14 != 0) {
            return compareTo14;
        }
        if (n() && (a6 = b8.a(this.n, a7Var.n)) != 0) {
            return a6;
        }
        int compareTo15 = Boolean.valueOf(o()).compareTo(Boolean.valueOf(a7Var.o()));
        if (compareTo15 != 0) {
            return compareTo15;
        }
        if (o() && (a5 = b8.a(this.o, a7Var.o)) != 0) {
            return a5;
        }
        int compareTo16 = Boolean.valueOf(p()).compareTo(Boolean.valueOf(a7Var.p()));
        if (compareTo16 != 0) {
            return compareTo16;
        }
        if (p() && (a4 = b8.a(this.p, a7Var.p)) != 0) {
            return a4;
        }
        int compareTo17 = Boolean.valueOf(q()).compareTo(Boolean.valueOf(a7Var.q()));
        if (compareTo17 != 0) {
            return compareTo17;
        }
        if (q() && (a3 = b8.a(this.q, a7Var.q)) != 0) {
            return a3;
        }
        int compareTo18 = Boolean.valueOf(r()).compareTo(Boolean.valueOf(a7Var.r()));
        if (compareTo18 != 0) {
            return compareTo18;
        }
        if (!r() || (a2 = b8.a(this.r, a7Var.r)) == 0) {
            return 0;
        }
        return a2;
    }

    public long a() {
        return this.f10060e;
    }

    /* renamed from: a  reason: collision with other method in class */
    public String m5612a() {
        return this.f10057b;
    }

    /* renamed from: a  reason: collision with other method in class */
    public void m5613a() {
        if (this.f10057b == null) {
            throw new n8("Required field 'id' was not present! Struct: " + toString());
        } else if (this.f10058c == null) {
            throw new n8("Required field 'appId' was not present! Struct: " + toString());
        } else if (this.f10059d == null) {
            throw new n8("Required field 'payload' was not present! Struct: " + toString());
        }
    }

    @Override // d.l.c.a8
    public void a(m8 m8Var) {
        m5613a();
        m8Var.a(t);
        if (this.f10056a != null && m5614a()) {
            m8Var.a(u);
            this.f10056a.a(m8Var);
            m8Var.b();
        }
        if (this.f10057b != null) {
            m8Var.a(v);
            m8Var.a(this.f10057b);
            m8Var.b();
        }
        if (this.f10058c != null) {
            m8Var.a(w);
            m8Var.a(this.f10058c);
            m8Var.b();
        }
        if (this.f10059d != null) {
            m8Var.a(x);
            m8Var.a(this.f10059d);
            m8Var.b();
        }
        if (e()) {
            m8Var.a(y);
            m8Var.a(this.f10060e);
            m8Var.b();
        }
        if (f()) {
            m8Var.a(z);
            m8Var.a(this.f10061f);
            m8Var.b();
        }
        if (this.f10062g != null && g()) {
            m8Var.a(A);
            m8Var.a(this.f10062g);
            m8Var.b();
        }
        if (this.f10063h != null && h()) {
            m8Var.a(B);
            m8Var.a(this.f10063h);
            m8Var.b();
        }
        if (this.f10064i != null && i()) {
            m8Var.a(C);
            m8Var.a(this.f10064i);
            m8Var.b();
        }
        if (this.f10065j != null && j()) {
            m8Var.a(D);
            m8Var.a(this.f10065j);
            m8Var.b();
        }
        if (this.f10066k != null && k()) {
            m8Var.a(E);
            m8Var.a(this.f10066k);
            m8Var.b();
        }
        if (this.l != null && l()) {
            m8Var.a(F);
            this.l.a(m8Var);
            m8Var.b();
        }
        if (this.m != null && m()) {
            m8Var.a(G);
            m8Var.a(this.m);
            m8Var.b();
        }
        if (n()) {
            m8Var.a(H);
            m8Var.a(this.n);
            m8Var.b();
        }
        if (this.o != null && o()) {
            m8Var.a(I);
            m8Var.a(this.o);
            m8Var.b();
        }
        if (p()) {
            m8Var.a(J);
            m8Var.a(this.p);
            m8Var.b();
        }
        if (this.q != null && q()) {
            m8Var.a(K);
            m8Var.a(this.q);
            m8Var.b();
        }
        if (this.r != null && r()) {
            m8Var.a(L);
            m8Var.a(this.r);
            m8Var.b();
        }
        m8Var.c();
        m8Var.m5854a();
    }

    public void a(boolean z2) {
        this.s.set(0, z2);
    }

    /* renamed from: a  reason: collision with other method in class */
    public boolean m5614a() {
        return this.f10056a != null;
    }

    /* renamed from: a  reason: collision with other method in class */
    public boolean m5615a(a7 a7Var) {
        if (a7Var == null) {
            return false;
        }
        boolean a2 = m5614a();
        boolean a3 = a7Var.m5614a();
        if ((a2 || a3) && (!a2 || !a3 || !this.f10056a.m5682a(a7Var.f10056a))) {
            return false;
        }
        boolean b2 = m5616b();
        boolean b3 = a7Var.m5616b();
        if ((b2 || b3) && (!b2 || !b3 || !this.f10057b.equals(a7Var.f10057b))) {
            return false;
        }
        boolean c2 = m5617c();
        boolean c3 = a7Var.m5617c();
        if ((c2 || c3) && (!c2 || !c3 || !this.f10058c.equals(a7Var.f10058c))) {
            return false;
        }
        boolean d2 = d();
        boolean d3 = a7Var.d();
        if ((d2 || d3) && (!d2 || !d3 || !this.f10059d.equals(a7Var.f10059d))) {
            return false;
        }
        boolean e2 = e();
        boolean e3 = a7Var.e();
        if ((e2 || e3) && (!e2 || !e3 || this.f10060e != a7Var.f10060e)) {
            return false;
        }
        boolean f2 = f();
        boolean f3 = a7Var.f();
        if ((f2 || f3) && (!f2 || !f3 || this.f10061f != a7Var.f10061f)) {
            return false;
        }
        boolean g2 = g();
        boolean g3 = a7Var.g();
        if ((g2 || g3) && (!g2 || !g3 || !this.f10062g.equals(a7Var.f10062g))) {
            return false;
        }
        boolean h2 = h();
        boolean h3 = a7Var.h();
        if ((h2 || h3) && (!h2 || !h3 || !this.f10063h.equals(a7Var.f10063h))) {
            return false;
        }
        boolean i2 = i();
        boolean i3 = a7Var.i();
        if ((i2 || i3) && (!i2 || !i3 || !this.f10064i.equals(a7Var.f10064i))) {
            return false;
        }
        boolean j2 = j();
        boolean j3 = a7Var.j();
        if ((j2 || j3) && (!j2 || !j3 || !this.f10065j.equals(a7Var.f10065j))) {
            return false;
        }
        boolean k2 = k();
        boolean k3 = a7Var.k();
        if ((k2 || k3) && (!k2 || !k3 || !this.f10066k.equals(a7Var.f10066k))) {
            return false;
        }
        boolean l = l();
        boolean l2 = a7Var.l();
        if ((l || l2) && (!l || !l2 || !this.l.m5644a(a7Var.l))) {
            return false;
        }
        boolean m = m();
        boolean m2 = a7Var.m();
        if ((m || m2) && (!m || !m2 || !this.m.equals(a7Var.m))) {
            return false;
        }
        boolean n = n();
        boolean n2 = a7Var.n();
        if ((n || n2) && (!n || !n2 || this.n != a7Var.n)) {
            return false;
        }
        boolean o = o();
        boolean o2 = a7Var.o();
        if ((o || o2) && (!o || !o2 || !this.o.equals(a7Var.o))) {
            return false;
        }
        boolean p = p();
        boolean p2 = a7Var.p();
        if ((p || p2) && (!p || !p2 || this.p != a7Var.p)) {
            return false;
        }
        boolean q = q();
        boolean q2 = a7Var.q();
        if ((q || q2) && (!q || !q2 || !this.q.equals(a7Var.q))) {
            return false;
        }
        boolean r = r();
        boolean r2 = a7Var.r();
        if (r || r2) {
            return r && r2 && this.r.equals(a7Var.r);
        }
        return true;
    }

    public String b() {
        return this.f10058c;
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
                m5613a();
                return;
            }
            short s = a2.f10370c;
            if (s == 20) {
                if (b2 == 11) {
                    this.q = m8Var.m5851a();
                    m8Var.g();
                }
                p8.a(m8Var, b2);
                m8Var.g();
            } else if (s != 21) {
                switch (s) {
                    case 1:
                        if (b2 == 12) {
                            this.f10056a = new d7();
                            this.f10056a.b(m8Var);
                            break;
                        }
                        p8.a(m8Var, b2);
                        break;
                    case 2:
                        if (b2 == 11) {
                            this.f10057b = m8Var.m5851a();
                            break;
                        }
                        p8.a(m8Var, b2);
                        break;
                    case 3:
                        if (b2 == 11) {
                            this.f10058c = m8Var.m5851a();
                            break;
                        }
                        p8.a(m8Var, b2);
                        break;
                    case 4:
                        if (b2 == 11) {
                            this.f10059d = m8Var.m5851a();
                            break;
                        }
                        p8.a(m8Var, b2);
                        break;
                    case 5:
                        if (b2 == 10) {
                            this.f10060e = m8Var.m5845a();
                            a(true);
                            break;
                        }
                        p8.a(m8Var, b2);
                        break;
                    case 6:
                        if (b2 == 10) {
                            this.f10061f = m8Var.m5845a();
                            b(true);
                            break;
                        }
                        p8.a(m8Var, b2);
                        break;
                    case 7:
                        if (b2 == 11) {
                            this.f10062g = m8Var.m5851a();
                            break;
                        }
                        p8.a(m8Var, b2);
                        break;
                    case 8:
                        if (b2 == 11) {
                            this.f10063h = m8Var.m5851a();
                            break;
                        }
                        p8.a(m8Var, b2);
                        break;
                    case 9:
                        if (b2 == 11) {
                            this.f10064i = m8Var.m5851a();
                            break;
                        }
                        p8.a(m8Var, b2);
                        break;
                    case 10:
                        if (b2 == 11) {
                            this.f10065j = m8Var.m5851a();
                            break;
                        }
                        p8.a(m8Var, b2);
                        break;
                    case 11:
                        if (b2 == 11) {
                            this.f10066k = m8Var.m5851a();
                            break;
                        }
                        p8.a(m8Var, b2);
                        break;
                    case 12:
                        if (b2 == 12) {
                            this.l = new b7();
                            this.l.b(m8Var);
                            break;
                        }
                        p8.a(m8Var, b2);
                        break;
                    case 13:
                        if (b2 == 11) {
                            this.m = m8Var.m5851a();
                            break;
                        }
                        p8.a(m8Var, b2);
                        break;
                    case 14:
                        if (b2 == 2) {
                            this.n = m8Var.m5855a();
                            c(true);
                            break;
                        }
                        p8.a(m8Var, b2);
                        break;
                    case 15:
                        if (b2 == 11) {
                            this.o = m8Var.m5851a();
                            break;
                        }
                        p8.a(m8Var, b2);
                        break;
                    case 16:
                        if (b2 == 10) {
                            this.p = m8Var.m5845a();
                            d(true);
                            break;
                        }
                        p8.a(m8Var, b2);
                        break;
                    default:
                        p8.a(m8Var, b2);
                        break;
                }
                m8Var.g();
            } else {
                if (b2 == 11) {
                    this.r = m8Var.m5851a();
                    m8Var.g();
                }
                p8.a(m8Var, b2);
                m8Var.g();
            }
        }
    }

    public void b(boolean z2) {
        this.s.set(1, z2);
    }

    /* renamed from: b  reason: collision with other method in class */
    public boolean m5616b() {
        return this.f10057b != null;
    }

    public String c() {
        return this.f10059d;
    }

    public void c(boolean z2) {
        this.s.set(2, z2);
    }

    /* renamed from: c  reason: collision with other method in class */
    public boolean m5617c() {
        return this.f10058c != null;
    }

    public void d(boolean z2) {
        this.s.set(3, z2);
    }

    public boolean d() {
        return this.f10059d != null;
    }

    public boolean e() {
        return this.s.get(0);
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof a7)) {
            return m5615a((a7) obj);
        }
        return false;
    }

    public boolean f() {
        return this.s.get(1);
    }

    public boolean g() {
        return this.f10062g != null;
    }

    public boolean h() {
        return this.f10063h != null;
    }

    public int hashCode() {
        return 0;
    }

    public boolean i() {
        return this.f10064i != null;
    }

    public boolean j() {
        return this.f10065j != null;
    }

    public boolean k() {
        return this.f10066k != null;
    }

    public boolean l() {
        return this.l != null;
    }

    public boolean m() {
        return this.m != null;
    }

    public boolean n() {
        return this.s.get(2);
    }

    public boolean o() {
        return this.o != null;
    }

    public boolean p() {
        return this.s.get(3);
    }

    public boolean q() {
        return this.q != null;
    }

    public boolean r() {
        return this.r != null;
    }

    public String toString() {
        boolean z2;
        StringBuilder sb = new StringBuilder("PushMessage(");
        if (m5614a()) {
            sb.append("to:");
            d7 d7Var = this.f10056a;
            if (d7Var == null) {
                sb.append("null");
            } else {
                sb.append(d7Var);
            }
            z2 = false;
        } else {
            z2 = true;
        }
        if (!z2) {
            sb.append(", ");
        }
        sb.append("id:");
        String str = this.f10057b;
        if (str == null) {
            sb.append("null");
        } else {
            sb.append(str);
        }
        sb.append(", ");
        sb.append("appId:");
        String str2 = this.f10058c;
        if (str2 == null) {
            sb.append("null");
        } else {
            sb.append(str2);
        }
        sb.append(", ");
        sb.append("payload:");
        String str3 = this.f10059d;
        if (str3 == null) {
            sb.append("null");
        } else {
            sb.append(str3);
        }
        if (e()) {
            sb.append(", ");
            sb.append("createAt:");
            sb.append(this.f10060e);
        }
        if (f()) {
            sb.append(", ");
            sb.append("ttl:");
            sb.append(this.f10061f);
        }
        if (g()) {
            sb.append(", ");
            sb.append("collapseKey:");
            String str4 = this.f10062g;
            if (str4 == null) {
                sb.append("null");
            } else {
                sb.append(str4);
            }
        }
        if (h()) {
            sb.append(", ");
            sb.append("packageName:");
            String str5 = this.f10063h;
            if (str5 == null) {
                sb.append("null");
            } else {
                sb.append(str5);
            }
        }
        if (i()) {
            sb.append(", ");
            sb.append("regId:");
            String str6 = this.f10064i;
            if (str6 == null) {
                sb.append("null");
            } else {
                sb.append(str6);
            }
        }
        if (j()) {
            sb.append(", ");
            sb.append("category:");
            String str7 = this.f10065j;
            if (str7 == null) {
                sb.append("null");
            } else {
                sb.append(str7);
            }
        }
        if (k()) {
            sb.append(", ");
            sb.append("topic:");
            String str8 = this.f10066k;
            if (str8 == null) {
                sb.append("null");
            } else {
                sb.append(str8);
            }
        }
        if (l()) {
            sb.append(", ");
            sb.append("metaInfo:");
            b7 b7Var = this.l;
            if (b7Var == null) {
                sb.append("null");
            } else {
                sb.append(b7Var);
            }
        }
        if (m()) {
            sb.append(", ");
            sb.append("aliasName:");
            String str9 = this.m;
            if (str9 == null) {
                sb.append("null");
            } else {
                sb.append(str9);
            }
        }
        if (n()) {
            sb.append(", ");
            sb.append("isOnline:");
            sb.append(this.n);
        }
        if (o()) {
            sb.append(", ");
            sb.append("userAccount:");
            String str10 = this.o;
            if (str10 == null) {
                sb.append("null");
            } else {
                sb.append(str10);
            }
        }
        if (p()) {
            sb.append(", ");
            sb.append("miid:");
            sb.append(this.p);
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
        sb.append(")");
        return sb.toString();
    }
}
