package d.l.c;

import java.io.Serializable;
import java.util.BitSet;

/* loaded from: classes.dex */
public class v7 implements a8<v7, Object>, Serializable, Cloneable {
    private static final r8 n = new r8("XmPushActionUnRegistration");
    private static final i8 o = new i8("", (byte) 11, 1);
    private static final i8 p = new i8("", (byte) 12, 2);
    private static final i8 q = new i8("", (byte) 11, 3);
    private static final i8 r = new i8("", (byte) 11, 4);
    private static final i8 s = new i8("", (byte) 11, 5);
    private static final i8 t = new i8("", (byte) 11, 6);
    private static final i8 u = new i8("", (byte) 11, 7);
    private static final i8 v = new i8("", (byte) 11, 8);
    private static final i8 w = new i8("", (byte) 11, 9);
    private static final i8 x = new i8("", (byte) 11, 10);
    private static final i8 y = new i8("", (byte) 2, 11);
    private static final i8 z = new i8("", (byte) 10, 12);

    /* renamed from: a  reason: collision with root package name */
    public String f10949a;

    /* renamed from: b  reason: collision with root package name */
    public d7 f10950b;

    /* renamed from: c  reason: collision with root package name */
    public String f10951c;

    /* renamed from: d  reason: collision with root package name */
    public String f10952d;

    /* renamed from: e  reason: collision with root package name */
    public String f10953e;

    /* renamed from: f  reason: collision with root package name */
    public String f10954f;

    /* renamed from: g  reason: collision with root package name */
    public String f10955g;

    /* renamed from: h  reason: collision with root package name */
    public String f10956h;

    /* renamed from: i  reason: collision with root package name */
    public String f10957i;

    /* renamed from: j  reason: collision with root package name */
    public String f10958j;
    public long l;
    private BitSet m = new BitSet(2);

    /* renamed from: k  reason: collision with root package name */
    public boolean f10959k = true;

    /* renamed from: a */
    public int compareTo(v7 v7Var) {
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
        if (!v7.class.equals(v7Var.getClass())) {
            return v7.class.getName().compareTo(v7Var.getClass().getName());
        }
        int compareTo = Boolean.valueOf(m5957a()).compareTo(Boolean.valueOf(v7Var.m5957a()));
        if (compareTo != 0) {
            return compareTo;
        }
        if (m5957a() && (a13 = b8.a(this.f10949a, v7Var.f10949a)) != 0) {
            return a13;
        }
        int compareTo2 = Boolean.valueOf(b()).compareTo(Boolean.valueOf(v7Var.b()));
        if (compareTo2 != 0) {
            return compareTo2;
        }
        if (b() && (a12 = b8.a(this.f10950b, v7Var.f10950b)) != 0) {
            return a12;
        }
        int compareTo3 = Boolean.valueOf(c()).compareTo(Boolean.valueOf(v7Var.c()));
        if (compareTo3 != 0) {
            return compareTo3;
        }
        if (c() && (a11 = b8.a(this.f10951c, v7Var.f10951c)) != 0) {
            return a11;
        }
        int compareTo4 = Boolean.valueOf(d()).compareTo(Boolean.valueOf(v7Var.d()));
        if (compareTo4 != 0) {
            return compareTo4;
        }
        if (d() && (a10 = b8.a(this.f10952d, v7Var.f10952d)) != 0) {
            return a10;
        }
        int compareTo5 = Boolean.valueOf(e()).compareTo(Boolean.valueOf(v7Var.e()));
        if (compareTo5 != 0) {
            return compareTo5;
        }
        if (e() && (a9 = b8.a(this.f10953e, v7Var.f10953e)) != 0) {
            return a9;
        }
        int compareTo6 = Boolean.valueOf(f()).compareTo(Boolean.valueOf(v7Var.f()));
        if (compareTo6 != 0) {
            return compareTo6;
        }
        if (f() && (a8 = b8.a(this.f10954f, v7Var.f10954f)) != 0) {
            return a8;
        }
        int compareTo7 = Boolean.valueOf(g()).compareTo(Boolean.valueOf(v7Var.g()));
        if (compareTo7 != 0) {
            return compareTo7;
        }
        if (g() && (a7 = b8.a(this.f10955g, v7Var.f10955g)) != 0) {
            return a7;
        }
        int compareTo8 = Boolean.valueOf(h()).compareTo(Boolean.valueOf(v7Var.h()));
        if (compareTo8 != 0) {
            return compareTo8;
        }
        if (h() && (a6 = b8.a(this.f10956h, v7Var.f10956h)) != 0) {
            return a6;
        }
        int compareTo9 = Boolean.valueOf(i()).compareTo(Boolean.valueOf(v7Var.i()));
        if (compareTo9 != 0) {
            return compareTo9;
        }
        if (i() && (a5 = b8.a(this.f10957i, v7Var.f10957i)) != 0) {
            return a5;
        }
        int compareTo10 = Boolean.valueOf(j()).compareTo(Boolean.valueOf(v7Var.j()));
        if (compareTo10 != 0) {
            return compareTo10;
        }
        if (j() && (a4 = b8.a(this.f10958j, v7Var.f10958j)) != 0) {
            return a4;
        }
        int compareTo11 = Boolean.valueOf(k()).compareTo(Boolean.valueOf(v7Var.k()));
        if (compareTo11 != 0) {
            return compareTo11;
        }
        if (k() && (a3 = b8.a(this.f10959k, v7Var.f10959k)) != 0) {
            return a3;
        }
        int compareTo12 = Boolean.valueOf(l()).compareTo(Boolean.valueOf(v7Var.l()));
        if (compareTo12 != 0) {
            return compareTo12;
        }
        if (!l() || (a2 = b8.a(this.l, v7Var.l)) == 0) {
            return 0;
        }
        return a2;
    }

    public v7 a(String str) {
        this.f10951c = str;
        return this;
    }

    public void a() {
        if (this.f10951c == null) {
            throw new n8("Required field 'id' was not present! Struct: " + toString());
        } else if (this.f10952d == null) {
            throw new n8("Required field 'appId' was not present! Struct: " + toString());
        }
    }

    @Override // d.l.c.a8
    public void a(m8 m8Var) {
        a();
        m8Var.a(n);
        if (this.f10949a != null && m5957a()) {
            m8Var.a(o);
            m8Var.a(this.f10949a);
            m8Var.b();
        }
        if (this.f10950b != null && b()) {
            m8Var.a(p);
            this.f10950b.a(m8Var);
            m8Var.b();
        }
        if (this.f10951c != null) {
            m8Var.a(q);
            m8Var.a(this.f10951c);
            m8Var.b();
        }
        if (this.f10952d != null) {
            m8Var.a(r);
            m8Var.a(this.f10952d);
            m8Var.b();
        }
        if (this.f10953e != null && e()) {
            m8Var.a(s);
            m8Var.a(this.f10953e);
            m8Var.b();
        }
        if (this.f10954f != null && f()) {
            m8Var.a(t);
            m8Var.a(this.f10954f);
            m8Var.b();
        }
        if (this.f10955g != null && g()) {
            m8Var.a(u);
            m8Var.a(this.f10955g);
            m8Var.b();
        }
        if (this.f10956h != null && h()) {
            m8Var.a(v);
            m8Var.a(this.f10956h);
            m8Var.b();
        }
        if (this.f10957i != null && i()) {
            m8Var.a(w);
            m8Var.a(this.f10957i);
            m8Var.b();
        }
        if (this.f10958j != null && j()) {
            m8Var.a(x);
            m8Var.a(this.f10958j);
            m8Var.b();
        }
        if (k()) {
            m8Var.a(y);
            m8Var.a(this.f10959k);
            m8Var.b();
        }
        if (l()) {
            m8Var.a(z);
            m8Var.a(this.l);
            m8Var.b();
        }
        m8Var.c();
        m8Var.m5854a();
    }

    public void a(boolean z2) {
        this.m.set(0, z2);
    }

    /* renamed from: a  reason: collision with other method in class */
    public boolean m5957a() {
        return this.f10949a != null;
    }

    /* renamed from: a  reason: collision with other method in class */
    public boolean m5958a(v7 v7Var) {
        if (v7Var == null) {
            return false;
        }
        boolean a2 = m5957a();
        boolean a3 = v7Var.m5957a();
        if ((a2 || a3) && (!a2 || !a3 || !this.f10949a.equals(v7Var.f10949a))) {
            return false;
        }
        boolean b2 = b();
        boolean b3 = v7Var.b();
        if ((b2 || b3) && (!b2 || !b3 || !this.f10950b.m5682a(v7Var.f10950b))) {
            return false;
        }
        boolean c2 = c();
        boolean c3 = v7Var.c();
        if ((c2 || c3) && (!c2 || !c3 || !this.f10951c.equals(v7Var.f10951c))) {
            return false;
        }
        boolean d2 = d();
        boolean d3 = v7Var.d();
        if ((d2 || d3) && (!d2 || !d3 || !this.f10952d.equals(v7Var.f10952d))) {
            return false;
        }
        boolean e2 = e();
        boolean e3 = v7Var.e();
        if ((e2 || e3) && (!e2 || !e3 || !this.f10953e.equals(v7Var.f10953e))) {
            return false;
        }
        boolean f2 = f();
        boolean f3 = v7Var.f();
        if ((f2 || f3) && (!f2 || !f3 || !this.f10954f.equals(v7Var.f10954f))) {
            return false;
        }
        boolean g2 = g();
        boolean g3 = v7Var.g();
        if ((g2 || g3) && (!g2 || !g3 || !this.f10955g.equals(v7Var.f10955g))) {
            return false;
        }
        boolean h2 = h();
        boolean h3 = v7Var.h();
        if ((h2 || h3) && (!h2 || !h3 || !this.f10956h.equals(v7Var.f10956h))) {
            return false;
        }
        boolean i2 = i();
        boolean i3 = v7Var.i();
        if ((i2 || i3) && (!i2 || !i3 || !this.f10957i.equals(v7Var.f10957i))) {
            return false;
        }
        boolean j2 = j();
        boolean j3 = v7Var.j();
        if ((j2 || j3) && (!j2 || !j3 || !this.f10958j.equals(v7Var.f10958j))) {
            return false;
        }
        boolean k2 = k();
        boolean k3 = v7Var.k();
        if ((k2 || k3) && (!k2 || !k3 || this.f10959k != v7Var.f10959k)) {
            return false;
        }
        boolean l = l();
        boolean l2 = v7Var.l();
        if (l || l2) {
            return l && l2 && this.l == v7Var.l;
        }
        return true;
    }

    public v7 b(String str) {
        this.f10952d = str;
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
                a();
                return;
            }
            switch (a2.f10370c) {
                case 1:
                    if (b2 == 11) {
                        this.f10949a = m8Var.m5851a();
                        continue;
                        m8Var.g();
                    }
                    break;
                case 2:
                    if (b2 == 12) {
                        this.f10950b = new d7();
                        this.f10950b.b(m8Var);
                        continue;
                        m8Var.g();
                    }
                    break;
                case 3:
                    if (b2 == 11) {
                        this.f10951c = m8Var.m5851a();
                        continue;
                        m8Var.g();
                    }
                    break;
                case 4:
                    if (b2 == 11) {
                        this.f10952d = m8Var.m5851a();
                        continue;
                        m8Var.g();
                    }
                    break;
                case 5:
                    if (b2 == 11) {
                        this.f10953e = m8Var.m5851a();
                        continue;
                        m8Var.g();
                    }
                    break;
                case 6:
                    if (b2 == 11) {
                        this.f10954f = m8Var.m5851a();
                        continue;
                        m8Var.g();
                    }
                    break;
                case 7:
                    if (b2 == 11) {
                        this.f10955g = m8Var.m5851a();
                        continue;
                        m8Var.g();
                    }
                    break;
                case 8:
                    if (b2 == 11) {
                        this.f10956h = m8Var.m5851a();
                        continue;
                        m8Var.g();
                    }
                    break;
                case 9:
                    if (b2 == 11) {
                        this.f10957i = m8Var.m5851a();
                        continue;
                        m8Var.g();
                    }
                    break;
                case 10:
                    if (b2 == 11) {
                        this.f10958j = m8Var.m5851a();
                        continue;
                        m8Var.g();
                    }
                    break;
                case 11:
                    if (b2 == 2) {
                        this.f10959k = m8Var.m5855a();
                        a(true);
                        continue;
                        m8Var.g();
                    }
                    break;
                case 12:
                    if (b2 == 10) {
                        this.l = m8Var.m5845a();
                        b(true);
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
        this.m.set(1, z2);
    }

    public boolean b() {
        return this.f10950b != null;
    }

    public v7 c(String str) {
        this.f10953e = str;
        return this;
    }

    public boolean c() {
        return this.f10951c != null;
    }

    public v7 d(String str) {
        this.f10955g = str;
        return this;
    }

    public boolean d() {
        return this.f10952d != null;
    }

    public v7 e(String str) {
        this.f10956h = str;
        return this;
    }

    public boolean e() {
        return this.f10953e != null;
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof v7)) {
            return m5958a((v7) obj);
        }
        return false;
    }

    public boolean f() {
        return this.f10954f != null;
    }

    public boolean g() {
        return this.f10955g != null;
    }

    public boolean h() {
        return this.f10956h != null;
    }

    public int hashCode() {
        return 0;
    }

    public boolean i() {
        return this.f10957i != null;
    }

    public boolean j() {
        return this.f10958j != null;
    }

    public boolean k() {
        return this.m.get(0);
    }

    public boolean l() {
        return this.m.get(1);
    }

    public String toString() {
        boolean z2;
        StringBuilder sb = new StringBuilder("XmPushActionUnRegistration(");
        if (m5957a()) {
            sb.append("debug:");
            String str = this.f10949a;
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
            d7 d7Var = this.f10950b;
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
        String str2 = this.f10951c;
        if (str2 == null) {
            sb.append("null");
        } else {
            sb.append(str2);
        }
        sb.append(", ");
        sb.append("appId:");
        String str3 = this.f10952d;
        if (str3 == null) {
            sb.append("null");
        } else {
            sb.append(str3);
        }
        if (e()) {
            sb.append(", ");
            sb.append("regId:");
            String str4 = this.f10953e;
            if (str4 == null) {
                sb.append("null");
            } else {
                sb.append(str4);
            }
        }
        if (f()) {
            sb.append(", ");
            sb.append("appVersion:");
            String str5 = this.f10954f;
            if (str5 == null) {
                sb.append("null");
            } else {
                sb.append(str5);
            }
        }
        if (g()) {
            sb.append(", ");
            sb.append("packageName:");
            String str6 = this.f10955g;
            if (str6 == null) {
                sb.append("null");
            } else {
                sb.append(str6);
            }
        }
        if (h()) {
            sb.append(", ");
            sb.append("token:");
            String str7 = this.f10956h;
            if (str7 == null) {
                sb.append("null");
            } else {
                sb.append(str7);
            }
        }
        if (i()) {
            sb.append(", ");
            sb.append("deviceId:");
            String str8 = this.f10957i;
            if (str8 == null) {
                sb.append("null");
            } else {
                sb.append(str8);
            }
        }
        if (j()) {
            sb.append(", ");
            sb.append("aliasName:");
            String str9 = this.f10958j;
            if (str9 == null) {
                sb.append("null");
            } else {
                sb.append(str9);
            }
        }
        if (k()) {
            sb.append(", ");
            sb.append("needAck:");
            sb.append(this.f10959k);
        }
        if (l()) {
            sb.append(", ");
            sb.append("createdTs:");
            sb.append(this.l);
        }
        sb.append(")");
        return sb.toString();
    }
}
