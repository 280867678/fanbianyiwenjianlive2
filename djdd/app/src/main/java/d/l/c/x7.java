package d.l.c;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public class x7 implements a8<x7, Object>, Serializable, Cloneable {

    /* renamed from: i  reason: collision with root package name */
    private static final r8 f11009i = new r8("XmPushActionUnSubscription");

    /* renamed from: j  reason: collision with root package name */
    private static final i8 f11010j = new i8("", (byte) 11, 1);

    /* renamed from: k  reason: collision with root package name */
    private static final i8 f11011k = new i8("", (byte) 12, 2);
    private static final i8 l = new i8("", (byte) 11, 3);
    private static final i8 m = new i8("", (byte) 11, 4);
    private static final i8 n = new i8("", (byte) 11, 5);
    private static final i8 o = new i8("", (byte) 11, 6);
    private static final i8 p = new i8("", (byte) 11, 7);
    private static final i8 q = new i8("", (byte) 15, 8);

    /* renamed from: a  reason: collision with root package name */
    public String f11012a;

    /* renamed from: b  reason: collision with root package name */
    public d7 f11013b;

    /* renamed from: c  reason: collision with root package name */
    public String f11014c;

    /* renamed from: d  reason: collision with root package name */
    public String f11015d;

    /* renamed from: e  reason: collision with root package name */
    public String f11016e;

    /* renamed from: f  reason: collision with root package name */
    public String f11017f;

    /* renamed from: g  reason: collision with root package name */
    public String f11018g;

    /* renamed from: h  reason: collision with root package name */
    public List<String> f11019h;

    /* renamed from: a */
    public int compareTo(x7 x7Var) {
        int a2;
        int a3;
        int a4;
        int a5;
        int a6;
        int a7;
        int a8;
        int a9;
        if (!x7.class.equals(x7Var.getClass())) {
            return x7.class.getName().compareTo(x7Var.getClass().getName());
        }
        int compareTo = Boolean.valueOf(m5982a()).compareTo(Boolean.valueOf(x7Var.m5982a()));
        if (compareTo != 0) {
            return compareTo;
        }
        if (m5982a() && (a9 = b8.a(this.f11012a, x7Var.f11012a)) != 0) {
            return a9;
        }
        int compareTo2 = Boolean.valueOf(b()).compareTo(Boolean.valueOf(x7Var.b()));
        if (compareTo2 != 0) {
            return compareTo2;
        }
        if (b() && (a8 = b8.a(this.f11013b, x7Var.f11013b)) != 0) {
            return a8;
        }
        int compareTo3 = Boolean.valueOf(c()).compareTo(Boolean.valueOf(x7Var.c()));
        if (compareTo3 != 0) {
            return compareTo3;
        }
        if (c() && (a7 = b8.a(this.f11014c, x7Var.f11014c)) != 0) {
            return a7;
        }
        int compareTo4 = Boolean.valueOf(d()).compareTo(Boolean.valueOf(x7Var.d()));
        if (compareTo4 != 0) {
            return compareTo4;
        }
        if (d() && (a6 = b8.a(this.f11015d, x7Var.f11015d)) != 0) {
            return a6;
        }
        int compareTo5 = Boolean.valueOf(e()).compareTo(Boolean.valueOf(x7Var.e()));
        if (compareTo5 != 0) {
            return compareTo5;
        }
        if (e() && (a5 = b8.a(this.f11016e, x7Var.f11016e)) != 0) {
            return a5;
        }
        int compareTo6 = Boolean.valueOf(f()).compareTo(Boolean.valueOf(x7Var.f()));
        if (compareTo6 != 0) {
            return compareTo6;
        }
        if (f() && (a4 = b8.a(this.f11017f, x7Var.f11017f)) != 0) {
            return a4;
        }
        int compareTo7 = Boolean.valueOf(g()).compareTo(Boolean.valueOf(x7Var.g()));
        if (compareTo7 != 0) {
            return compareTo7;
        }
        if (g() && (a3 = b8.a(this.f11018g, x7Var.f11018g)) != 0) {
            return a3;
        }
        int compareTo8 = Boolean.valueOf(h()).compareTo(Boolean.valueOf(x7Var.h()));
        if (compareTo8 != 0) {
            return compareTo8;
        }
        if (!h() || (a2 = b8.a(this.f11019h, x7Var.f11019h)) == 0) {
            return 0;
        }
        return a2;
    }

    public x7 a(String str) {
        this.f11014c = str;
        return this;
    }

    public void a() {
        if (this.f11014c == null) {
            throw new n8("Required field 'id' was not present! Struct: " + toString());
        } else if (this.f11015d == null) {
            throw new n8("Required field 'appId' was not present! Struct: " + toString());
        } else if (this.f11016e == null) {
            throw new n8("Required field 'topic' was not present! Struct: " + toString());
        }
    }

    @Override // d.l.c.a8
    public void a(m8 m8Var) {
        a();
        m8Var.a(f11009i);
        if (this.f11012a != null && m5982a()) {
            m8Var.a(f11010j);
            m8Var.a(this.f11012a);
            m8Var.b();
        }
        if (this.f11013b != null && b()) {
            m8Var.a(f11011k);
            this.f11013b.a(m8Var);
            m8Var.b();
        }
        if (this.f11014c != null) {
            m8Var.a(l);
            m8Var.a(this.f11014c);
            m8Var.b();
        }
        if (this.f11015d != null) {
            m8Var.a(m);
            m8Var.a(this.f11015d);
            m8Var.b();
        }
        if (this.f11016e != null) {
            m8Var.a(n);
            m8Var.a(this.f11016e);
            m8Var.b();
        }
        if (this.f11017f != null && f()) {
            m8Var.a(o);
            m8Var.a(this.f11017f);
            m8Var.b();
        }
        if (this.f11018g != null && g()) {
            m8Var.a(p);
            m8Var.a(this.f11018g);
            m8Var.b();
        }
        if (this.f11019h != null && h()) {
            m8Var.a(q);
            m8Var.a(new k8((byte) 11, this.f11019h.size()));
            for (String str : this.f11019h) {
                m8Var.a(str);
            }
            m8Var.e();
            m8Var.b();
        }
        m8Var.c();
        m8Var.m5854a();
    }

    /* renamed from: a  reason: collision with other method in class */
    public boolean m5982a() {
        return this.f11012a != null;
    }

    /* renamed from: a  reason: collision with other method in class */
    public boolean m5983a(x7 x7Var) {
        if (x7Var == null) {
            return false;
        }
        boolean a2 = m5982a();
        boolean a3 = x7Var.m5982a();
        if ((a2 || a3) && (!a2 || !a3 || !this.f11012a.equals(x7Var.f11012a))) {
            return false;
        }
        boolean b2 = b();
        boolean b3 = x7Var.b();
        if ((b2 || b3) && (!b2 || !b3 || !this.f11013b.m5682a(x7Var.f11013b))) {
            return false;
        }
        boolean c2 = c();
        boolean c3 = x7Var.c();
        if ((c2 || c3) && (!c2 || !c3 || !this.f11014c.equals(x7Var.f11014c))) {
            return false;
        }
        boolean d2 = d();
        boolean d3 = x7Var.d();
        if ((d2 || d3) && (!d2 || !d3 || !this.f11015d.equals(x7Var.f11015d))) {
            return false;
        }
        boolean e2 = e();
        boolean e3 = x7Var.e();
        if ((e2 || e3) && (!e2 || !e3 || !this.f11016e.equals(x7Var.f11016e))) {
            return false;
        }
        boolean f2 = f();
        boolean f3 = x7Var.f();
        if ((f2 || f3) && (!f2 || !f3 || !this.f11017f.equals(x7Var.f11017f))) {
            return false;
        }
        boolean g2 = g();
        boolean g3 = x7Var.g();
        if ((g2 || g3) && (!g2 || !g3 || !this.f11018g.equals(x7Var.f11018g))) {
            return false;
        }
        boolean h2 = h();
        boolean h3 = x7Var.h();
        if (h2 || h3) {
            return h2 && h3 && this.f11019h.equals(x7Var.f11019h);
        }
        return true;
    }

    public x7 b(String str) {
        this.f11015d = str;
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
                        this.f11012a = m8Var.m5851a();
                        continue;
                        m8Var.g();
                    }
                    break;
                case 2:
                    if (b2 == 12) {
                        this.f11013b = new d7();
                        this.f11013b.b(m8Var);
                        continue;
                        m8Var.g();
                    }
                    break;
                case 3:
                    if (b2 == 11) {
                        this.f11014c = m8Var.m5851a();
                        continue;
                        m8Var.g();
                    }
                    break;
                case 4:
                    if (b2 == 11) {
                        this.f11015d = m8Var.m5851a();
                        continue;
                        m8Var.g();
                    }
                    break;
                case 5:
                    if (b2 == 11) {
                        this.f11016e = m8Var.m5851a();
                        continue;
                        m8Var.g();
                    }
                    break;
                case 6:
                    if (b2 == 11) {
                        this.f11017f = m8Var.m5851a();
                        continue;
                        m8Var.g();
                    }
                    break;
                case 7:
                    if (b2 == 11) {
                        this.f11018g = m8Var.m5851a();
                        continue;
                        m8Var.g();
                    }
                    break;
                case 8:
                    if (b2 == 15) {
                        k8 a3 = m8Var.m5847a();
                        this.f11019h = new ArrayList(a3.f10550b);
                        for (int i2 = 0; i2 < a3.f10550b; i2++) {
                            this.f11019h.add(m8Var.m5851a());
                        }
                        m8Var.i();
                        continue;
                        m8Var.g();
                    }
                    break;
            }
            p8.a(m8Var, b2);
            m8Var.g();
        }
    }

    public boolean b() {
        return this.f11013b != null;
    }

    public x7 c(String str) {
        this.f11016e = str;
        return this;
    }

    public boolean c() {
        return this.f11014c != null;
    }

    public x7 d(String str) {
        this.f11017f = str;
        return this;
    }

    public boolean d() {
        return this.f11015d != null;
    }

    public x7 e(String str) {
        this.f11018g = str;
        return this;
    }

    public boolean e() {
        return this.f11016e != null;
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof x7)) {
            return m5983a((x7) obj);
        }
        return false;
    }

    public boolean f() {
        return this.f11017f != null;
    }

    public boolean g() {
        return this.f11018g != null;
    }

    public boolean h() {
        return this.f11019h != null;
    }

    public int hashCode() {
        return 0;
    }

    public String toString() {
        boolean z;
        StringBuilder sb = new StringBuilder("XmPushActionUnSubscription(");
        if (m5982a()) {
            sb.append("debug:");
            String str = this.f11012a;
            if (str == null) {
                sb.append("null");
            } else {
                sb.append(str);
            }
            z = false;
        } else {
            z = true;
        }
        if (b()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append("target:");
            d7 d7Var = this.f11013b;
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
        String str2 = this.f11014c;
        if (str2 == null) {
            sb.append("null");
        } else {
            sb.append(str2);
        }
        sb.append(", ");
        sb.append("appId:");
        String str3 = this.f11015d;
        if (str3 == null) {
            sb.append("null");
        } else {
            sb.append(str3);
        }
        sb.append(", ");
        sb.append("topic:");
        String str4 = this.f11016e;
        if (str4 == null) {
            sb.append("null");
        } else {
            sb.append(str4);
        }
        if (f()) {
            sb.append(", ");
            sb.append("packageName:");
            String str5 = this.f11017f;
            if (str5 == null) {
                sb.append("null");
            } else {
                sb.append(str5);
            }
        }
        if (g()) {
            sb.append(", ");
            sb.append("category:");
            String str6 = this.f11018g;
            if (str6 == null) {
                sb.append("null");
            } else {
                sb.append(str6);
            }
        }
        if (h()) {
            sb.append(", ");
            sb.append("aliases:");
            List<String> list = this.f11019h;
            if (list == null) {
                sb.append("null");
            } else {
                sb.append(list);
            }
        }
        sb.append(")");
        return sb.toString();
    }
}
