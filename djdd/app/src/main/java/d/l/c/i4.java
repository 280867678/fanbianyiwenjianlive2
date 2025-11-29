package d.l.c;

import java.io.Serializable;
import java.util.BitSet;

/* loaded from: classes.dex */
public class i4 implements a8<i4, Object>, Serializable, Cloneable {
    private static final r8 l = new r8("StatsEvent");
    private static final i8 m = new i8("", (byte) 3, 1);
    private static final i8 n = new i8("", (byte) 8, 2);
    private static final i8 o = new i8("", (byte) 8, 3);
    private static final i8 p = new i8("", (byte) 11, 4);
    private static final i8 q = new i8("", (byte) 11, 5);
    private static final i8 r = new i8("", (byte) 8, 6);
    private static final i8 s = new i8("", (byte) 11, 7);
    private static final i8 t = new i8("", (byte) 11, 8);
    private static final i8 u = new i8("", (byte) 8, 9);
    private static final i8 v = new i8("", (byte) 8, 10);

    /* renamed from: a  reason: collision with root package name */
    public byte f10343a;

    /* renamed from: b  reason: collision with root package name */
    public int f10344b;

    /* renamed from: c  reason: collision with root package name */
    public int f10345c;

    /* renamed from: d  reason: collision with root package name */
    public String f10346d;

    /* renamed from: e  reason: collision with root package name */
    public String f10347e;

    /* renamed from: f  reason: collision with root package name */
    public int f10348f;

    /* renamed from: g  reason: collision with root package name */
    public String f10349g;

    /* renamed from: h  reason: collision with root package name */
    public String f10350h;

    /* renamed from: i  reason: collision with root package name */
    public int f10351i;

    /* renamed from: j  reason: collision with root package name */
    public int f10352j;

    /* renamed from: k  reason: collision with root package name */
    private BitSet f10353k = new BitSet(6);

    /* renamed from: a */
    public int compareTo(i4 i4Var) {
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
        if (!i4.class.equals(i4Var.getClass())) {
            return i4.class.getName().compareTo(i4Var.getClass().getName());
        }
        int compareTo = Boolean.valueOf(m5740a()).compareTo(Boolean.valueOf(i4Var.m5740a()));
        if (compareTo != 0) {
            return compareTo;
        }
        if (m5740a() && (a11 = b8.a(this.f10343a, i4Var.f10343a)) != 0) {
            return a11;
        }
        int compareTo2 = Boolean.valueOf(b()).compareTo(Boolean.valueOf(i4Var.b()));
        if (compareTo2 != 0) {
            return compareTo2;
        }
        if (b() && (a10 = b8.a(this.f10344b, i4Var.f10344b)) != 0) {
            return a10;
        }
        int compareTo3 = Boolean.valueOf(c()).compareTo(Boolean.valueOf(i4Var.c()));
        if (compareTo3 != 0) {
            return compareTo3;
        }
        if (c() && (a9 = b8.a(this.f10345c, i4Var.f10345c)) != 0) {
            return a9;
        }
        int compareTo4 = Boolean.valueOf(d()).compareTo(Boolean.valueOf(i4Var.d()));
        if (compareTo4 != 0) {
            return compareTo4;
        }
        if (d() && (a8 = b8.a(this.f10346d, i4Var.f10346d)) != 0) {
            return a8;
        }
        int compareTo5 = Boolean.valueOf(e()).compareTo(Boolean.valueOf(i4Var.e()));
        if (compareTo5 != 0) {
            return compareTo5;
        }
        if (e() && (a7 = b8.a(this.f10347e, i4Var.f10347e)) != 0) {
            return a7;
        }
        int compareTo6 = Boolean.valueOf(f()).compareTo(Boolean.valueOf(i4Var.f()));
        if (compareTo6 != 0) {
            return compareTo6;
        }
        if (f() && (a6 = b8.a(this.f10348f, i4Var.f10348f)) != 0) {
            return a6;
        }
        int compareTo7 = Boolean.valueOf(g()).compareTo(Boolean.valueOf(i4Var.g()));
        if (compareTo7 != 0) {
            return compareTo7;
        }
        if (g() && (a5 = b8.a(this.f10349g, i4Var.f10349g)) != 0) {
            return a5;
        }
        int compareTo8 = Boolean.valueOf(h()).compareTo(Boolean.valueOf(i4Var.h()));
        if (compareTo8 != 0) {
            return compareTo8;
        }
        if (h() && (a4 = b8.a(this.f10350h, i4Var.f10350h)) != 0) {
            return a4;
        }
        int compareTo9 = Boolean.valueOf(i()).compareTo(Boolean.valueOf(i4Var.i()));
        if (compareTo9 != 0) {
            return compareTo9;
        }
        if (i() && (a3 = b8.a(this.f10351i, i4Var.f10351i)) != 0) {
            return a3;
        }
        int compareTo10 = Boolean.valueOf(j()).compareTo(Boolean.valueOf(i4Var.j()));
        if (compareTo10 != 0) {
            return compareTo10;
        }
        if (!j() || (a2 = b8.a(this.f10352j, i4Var.f10352j)) == 0) {
            return 0;
        }
        return a2;
    }

    public i4 a(byte b2) {
        this.f10343a = b2;
        a(true);
        return this;
    }

    public i4 a(int i2) {
        this.f10344b = i2;
        b(true);
        return this;
    }

    public i4 a(String str) {
        this.f10346d = str;
        return this;
    }

    public void a() {
        if (this.f10346d == null) {
            throw new n8("Required field 'connpt' was not present! Struct: " + toString());
        }
    }

    @Override // d.l.c.a8
    public void a(m8 m8Var) {
        a();
        m8Var.a(l);
        m8Var.a(m);
        m8Var.a(this.f10343a);
        m8Var.b();
        m8Var.a(n);
        m8Var.mo5728a(this.f10344b);
        m8Var.b();
        m8Var.a(o);
        m8Var.mo5728a(this.f10345c);
        m8Var.b();
        if (this.f10346d != null) {
            m8Var.a(p);
            m8Var.a(this.f10346d);
            m8Var.b();
        }
        if (this.f10347e != null && e()) {
            m8Var.a(q);
            m8Var.a(this.f10347e);
            m8Var.b();
        }
        if (f()) {
            m8Var.a(r);
            m8Var.mo5728a(this.f10348f);
            m8Var.b();
        }
        if (this.f10349g != null && g()) {
            m8Var.a(s);
            m8Var.a(this.f10349g);
            m8Var.b();
        }
        if (this.f10350h != null && h()) {
            m8Var.a(t);
            m8Var.a(this.f10350h);
            m8Var.b();
        }
        if (i()) {
            m8Var.a(u);
            m8Var.mo5728a(this.f10351i);
            m8Var.b();
        }
        if (j()) {
            m8Var.a(v);
            m8Var.mo5728a(this.f10352j);
            m8Var.b();
        }
        m8Var.c();
        m8Var.m5854a();
    }

    public void a(boolean z) {
        this.f10353k.set(0, z);
    }

    /* renamed from: a  reason: collision with other method in class */
    public boolean m5740a() {
        return this.f10353k.get(0);
    }

    /* renamed from: a  reason: collision with other method in class */
    public boolean m5741a(i4 i4Var) {
        if (i4Var == null || this.f10343a != i4Var.f10343a || this.f10344b != i4Var.f10344b || this.f10345c != i4Var.f10345c) {
            return false;
        }
        boolean d2 = d();
        boolean d3 = i4Var.d();
        if ((d2 || d3) && (!d2 || !d3 || !this.f10346d.equals(i4Var.f10346d))) {
            return false;
        }
        boolean e2 = e();
        boolean e3 = i4Var.e();
        if ((e2 || e3) && (!e2 || !e3 || !this.f10347e.equals(i4Var.f10347e))) {
            return false;
        }
        boolean f2 = f();
        boolean f3 = i4Var.f();
        if ((f2 || f3) && (!f2 || !f3 || this.f10348f != i4Var.f10348f)) {
            return false;
        }
        boolean g2 = g();
        boolean g3 = i4Var.g();
        if ((g2 || g3) && (!g2 || !g3 || !this.f10349g.equals(i4Var.f10349g))) {
            return false;
        }
        boolean h2 = h();
        boolean h3 = i4Var.h();
        if ((h2 || h3) && (!h2 || !h3 || !this.f10350h.equals(i4Var.f10350h))) {
            return false;
        }
        boolean i2 = i();
        boolean i3 = i4Var.i();
        if ((i2 || i3) && (!i2 || !i3 || this.f10351i != i4Var.f10351i)) {
            return false;
        }
        boolean j2 = j();
        boolean j3 = i4Var.j();
        if (j2 || j3) {
            return j2 && j3 && this.f10352j == i4Var.f10352j;
        }
        return true;
    }

    public i4 b(int i2) {
        this.f10345c = i2;
        c(true);
        return this;
    }

    public i4 b(String str) {
        this.f10347e = str;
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
                if (!m5740a()) {
                    throw new n8("Required field 'chid' was not found in serialized data! Struct: " + toString());
                } else if (!b()) {
                    throw new n8("Required field 'type' was not found in serialized data! Struct: " + toString());
                } else if (c()) {
                    a();
                    return;
                } else {
                    throw new n8("Required field 'value' was not found in serialized data! Struct: " + toString());
                }
            } else {
                switch (a2.f10370c) {
                    case 1:
                        if (b2 == 3) {
                            this.f10343a = m8Var.mo5928a();
                            a(true);
                            continue;
                            m8Var.g();
                        }
                        break;
                    case 2:
                        if (b2 == 8) {
                            this.f10344b = m8Var.m5844a();
                            b(true);
                            continue;
                            m8Var.g();
                        }
                        break;
                    case 3:
                        if (b2 == 8) {
                            this.f10345c = m8Var.m5844a();
                            c(true);
                            continue;
                            m8Var.g();
                        }
                        break;
                    case 4:
                        if (b2 == 11) {
                            this.f10346d = m8Var.m5851a();
                            continue;
                            m8Var.g();
                        }
                        break;
                    case 5:
                        if (b2 == 11) {
                            this.f10347e = m8Var.m5851a();
                            continue;
                            m8Var.g();
                        }
                        break;
                    case 6:
                        if (b2 == 8) {
                            this.f10348f = m8Var.m5844a();
                            d(true);
                            continue;
                            m8Var.g();
                        }
                        break;
                    case 7:
                        if (b2 == 11) {
                            this.f10349g = m8Var.m5851a();
                            continue;
                            m8Var.g();
                        }
                        break;
                    case 8:
                        if (b2 == 11) {
                            this.f10350h = m8Var.m5851a();
                            continue;
                            m8Var.g();
                        }
                        break;
                    case 9:
                        if (b2 == 8) {
                            this.f10351i = m8Var.m5844a();
                            e(true);
                            continue;
                            m8Var.g();
                        }
                        break;
                    case 10:
                        if (b2 == 8) {
                            this.f10352j = m8Var.m5844a();
                            f(true);
                            continue;
                            m8Var.g();
                        }
                        break;
                }
                p8.a(m8Var, b2);
                m8Var.g();
            }
        }
    }

    public void b(boolean z) {
        this.f10353k.set(1, z);
    }

    public boolean b() {
        return this.f10353k.get(1);
    }

    public i4 c(int i2) {
        this.f10348f = i2;
        d(true);
        return this;
    }

    public i4 c(String str) {
        this.f10349g = str;
        return this;
    }

    public void c(boolean z) {
        this.f10353k.set(2, z);
    }

    public boolean c() {
        return this.f10353k.get(2);
    }

    public i4 d(int i2) {
        this.f10351i = i2;
        e(true);
        return this;
    }

    public i4 d(String str) {
        this.f10350h = str;
        return this;
    }

    public void d(boolean z) {
        this.f10353k.set(3, z);
    }

    public boolean d() {
        return this.f10346d != null;
    }

    public void e(boolean z) {
        this.f10353k.set(4, z);
    }

    public boolean e() {
        return this.f10347e != null;
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof i4)) {
            return m5741a((i4) obj);
        }
        return false;
    }

    public void f(boolean z) {
        this.f10353k.set(5, z);
    }

    public boolean f() {
        return this.f10353k.get(3);
    }

    public boolean g() {
        return this.f10349g != null;
    }

    public boolean h() {
        return this.f10350h != null;
    }

    public int hashCode() {
        return 0;
    }

    public boolean i() {
        return this.f10353k.get(4);
    }

    public boolean j() {
        return this.f10353k.get(5);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("StatsEvent(");
        sb.append("chid:");
        sb.append((int) this.f10343a);
        sb.append(", ");
        sb.append("type:");
        sb.append(this.f10344b);
        sb.append(", ");
        sb.append("value:");
        sb.append(this.f10345c);
        sb.append(", ");
        sb.append("connpt:");
        String str = this.f10346d;
        if (str == null) {
            sb.append("null");
        } else {
            sb.append(str);
        }
        if (e()) {
            sb.append(", ");
            sb.append("host:");
            String str2 = this.f10347e;
            if (str2 == null) {
                sb.append("null");
            } else {
                sb.append(str2);
            }
        }
        if (f()) {
            sb.append(", ");
            sb.append("subvalue:");
            sb.append(this.f10348f);
        }
        if (g()) {
            sb.append(", ");
            sb.append("annotation:");
            String str3 = this.f10349g;
            if (str3 == null) {
                sb.append("null");
            } else {
                sb.append(str3);
            }
        }
        if (h()) {
            sb.append(", ");
            sb.append("user:");
            String str4 = this.f10350h;
            if (str4 == null) {
                sb.append("null");
            } else {
                sb.append(str4);
            }
        }
        if (i()) {
            sb.append(", ");
            sb.append("time:");
            sb.append(this.f10351i);
        }
        if (j()) {
            sb.append(", ");
            sb.append("clientIp:");
            sb.append(this.f10352j);
        }
        sb.append(")");
        return sb.toString();
    }
}
