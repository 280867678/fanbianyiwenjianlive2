package d.l.c;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public class t7 implements a8<t7, Object>, Serializable, Cloneable {

    /* renamed from: i  reason: collision with root package name */
    private static final r8 f10890i = new r8("XmPushActionSubscription");

    /* renamed from: j  reason: collision with root package name */
    private static final i8 f10891j = new i8("", (byte) 11, 1);

    /* renamed from: k  reason: collision with root package name */
    private static final i8 f10892k = new i8("", (byte) 12, 2);
    private static final i8 l = new i8("", (byte) 11, 3);
    private static final i8 m = new i8("", (byte) 11, 4);
    private static final i8 n = new i8("", (byte) 11, 5);
    private static final i8 o = new i8("", (byte) 11, 6);
    private static final i8 p = new i8("", (byte) 11, 7);
    private static final i8 q = new i8("", (byte) 15, 8);

    /* renamed from: a  reason: collision with root package name */
    public String f10893a;

    /* renamed from: b  reason: collision with root package name */
    public d7 f10894b;

    /* renamed from: c  reason: collision with root package name */
    public String f10895c;

    /* renamed from: d  reason: collision with root package name */
    public String f10896d;

    /* renamed from: e  reason: collision with root package name */
    public String f10897e;

    /* renamed from: f  reason: collision with root package name */
    public String f10898f;

    /* renamed from: g  reason: collision with root package name */
    public String f10899g;

    /* renamed from: h  reason: collision with root package name */
    public List<String> f10900h;

    /* renamed from: a */
    public int compareTo(t7 t7Var) {
        int a2;
        int a3;
        int a4;
        int a5;
        int a6;
        int a7;
        int a8;
        int a9;
        if (!t7.class.equals(t7Var.getClass())) {
            return t7.class.getName().compareTo(t7Var.getClass().getName());
        }
        int compareTo = Boolean.valueOf(m5941a()).compareTo(Boolean.valueOf(t7Var.m5941a()));
        if (compareTo != 0) {
            return compareTo;
        }
        if (m5941a() && (a9 = b8.a(this.f10893a, t7Var.f10893a)) != 0) {
            return a9;
        }
        int compareTo2 = Boolean.valueOf(b()).compareTo(Boolean.valueOf(t7Var.b()));
        if (compareTo2 != 0) {
            return compareTo2;
        }
        if (b() && (a8 = b8.a(this.f10894b, t7Var.f10894b)) != 0) {
            return a8;
        }
        int compareTo3 = Boolean.valueOf(c()).compareTo(Boolean.valueOf(t7Var.c()));
        if (compareTo3 != 0) {
            return compareTo3;
        }
        if (c() && (a7 = b8.a(this.f10895c, t7Var.f10895c)) != 0) {
            return a7;
        }
        int compareTo4 = Boolean.valueOf(d()).compareTo(Boolean.valueOf(t7Var.d()));
        if (compareTo4 != 0) {
            return compareTo4;
        }
        if (d() && (a6 = b8.a(this.f10896d, t7Var.f10896d)) != 0) {
            return a6;
        }
        int compareTo5 = Boolean.valueOf(e()).compareTo(Boolean.valueOf(t7Var.e()));
        if (compareTo5 != 0) {
            return compareTo5;
        }
        if (e() && (a5 = b8.a(this.f10897e, t7Var.f10897e)) != 0) {
            return a5;
        }
        int compareTo6 = Boolean.valueOf(f()).compareTo(Boolean.valueOf(t7Var.f()));
        if (compareTo6 != 0) {
            return compareTo6;
        }
        if (f() && (a4 = b8.a(this.f10898f, t7Var.f10898f)) != 0) {
            return a4;
        }
        int compareTo7 = Boolean.valueOf(g()).compareTo(Boolean.valueOf(t7Var.g()));
        if (compareTo7 != 0) {
            return compareTo7;
        }
        if (g() && (a3 = b8.a(this.f10899g, t7Var.f10899g)) != 0) {
            return a3;
        }
        int compareTo8 = Boolean.valueOf(h()).compareTo(Boolean.valueOf(t7Var.h()));
        if (compareTo8 != 0) {
            return compareTo8;
        }
        if (!h() || (a2 = b8.a(this.f10900h, t7Var.f10900h)) == 0) {
            return 0;
        }
        return a2;
    }

    public t7 a(String str) {
        this.f10895c = str;
        return this;
    }

    public void a() {
        if (this.f10895c == null) {
            throw new n8("Required field 'id' was not present! Struct: " + toString());
        } else if (this.f10896d == null) {
            throw new n8("Required field 'appId' was not present! Struct: " + toString());
        } else if (this.f10897e == null) {
            throw new n8("Required field 'topic' was not present! Struct: " + toString());
        }
    }

    @Override // d.l.c.a8
    public void a(m8 m8Var) {
        a();
        m8Var.a(f10890i);
        if (this.f10893a != null && m5941a()) {
            m8Var.a(f10891j);
            m8Var.a(this.f10893a);
            m8Var.b();
        }
        if (this.f10894b != null && b()) {
            m8Var.a(f10892k);
            this.f10894b.a(m8Var);
            m8Var.b();
        }
        if (this.f10895c != null) {
            m8Var.a(l);
            m8Var.a(this.f10895c);
            m8Var.b();
        }
        if (this.f10896d != null) {
            m8Var.a(m);
            m8Var.a(this.f10896d);
            m8Var.b();
        }
        if (this.f10897e != null) {
            m8Var.a(n);
            m8Var.a(this.f10897e);
            m8Var.b();
        }
        if (this.f10898f != null && f()) {
            m8Var.a(o);
            m8Var.a(this.f10898f);
            m8Var.b();
        }
        if (this.f10899g != null && g()) {
            m8Var.a(p);
            m8Var.a(this.f10899g);
            m8Var.b();
        }
        if (this.f10900h != null && h()) {
            m8Var.a(q);
            m8Var.a(new k8((byte) 11, this.f10900h.size()));
            for (String str : this.f10900h) {
                m8Var.a(str);
            }
            m8Var.e();
            m8Var.b();
        }
        m8Var.c();
        m8Var.m5854a();
    }

    /* renamed from: a  reason: collision with other method in class */
    public boolean m5941a() {
        return this.f10893a != null;
    }

    /* renamed from: a  reason: collision with other method in class */
    public boolean m5942a(t7 t7Var) {
        if (t7Var == null) {
            return false;
        }
        boolean a2 = m5941a();
        boolean a3 = t7Var.m5941a();
        if ((a2 || a3) && (!a2 || !a3 || !this.f10893a.equals(t7Var.f10893a))) {
            return false;
        }
        boolean b2 = b();
        boolean b3 = t7Var.b();
        if ((b2 || b3) && (!b2 || !b3 || !this.f10894b.m5682a(t7Var.f10894b))) {
            return false;
        }
        boolean c2 = c();
        boolean c3 = t7Var.c();
        if ((c2 || c3) && (!c2 || !c3 || !this.f10895c.equals(t7Var.f10895c))) {
            return false;
        }
        boolean d2 = d();
        boolean d3 = t7Var.d();
        if ((d2 || d3) && (!d2 || !d3 || !this.f10896d.equals(t7Var.f10896d))) {
            return false;
        }
        boolean e2 = e();
        boolean e3 = t7Var.e();
        if ((e2 || e3) && (!e2 || !e3 || !this.f10897e.equals(t7Var.f10897e))) {
            return false;
        }
        boolean f2 = f();
        boolean f3 = t7Var.f();
        if ((f2 || f3) && (!f2 || !f3 || !this.f10898f.equals(t7Var.f10898f))) {
            return false;
        }
        boolean g2 = g();
        boolean g3 = t7Var.g();
        if ((g2 || g3) && (!g2 || !g3 || !this.f10899g.equals(t7Var.f10899g))) {
            return false;
        }
        boolean h2 = h();
        boolean h3 = t7Var.h();
        if (h2 || h3) {
            return h2 && h3 && this.f10900h.equals(t7Var.f10900h);
        }
        return true;
    }

    public t7 b(String str) {
        this.f10896d = str;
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
                        this.f10893a = m8Var.m5851a();
                        continue;
                        m8Var.g();
                    }
                    break;
                case 2:
                    if (b2 == 12) {
                        this.f10894b = new d7();
                        this.f10894b.b(m8Var);
                        continue;
                        m8Var.g();
                    }
                    break;
                case 3:
                    if (b2 == 11) {
                        this.f10895c = m8Var.m5851a();
                        continue;
                        m8Var.g();
                    }
                    break;
                case 4:
                    if (b2 == 11) {
                        this.f10896d = m8Var.m5851a();
                        continue;
                        m8Var.g();
                    }
                    break;
                case 5:
                    if (b2 == 11) {
                        this.f10897e = m8Var.m5851a();
                        continue;
                        m8Var.g();
                    }
                    break;
                case 6:
                    if (b2 == 11) {
                        this.f10898f = m8Var.m5851a();
                        continue;
                        m8Var.g();
                    }
                    break;
                case 7:
                    if (b2 == 11) {
                        this.f10899g = m8Var.m5851a();
                        continue;
                        m8Var.g();
                    }
                    break;
                case 8:
                    if (b2 == 15) {
                        k8 a3 = m8Var.m5847a();
                        this.f10900h = new ArrayList(a3.f10550b);
                        for (int i2 = 0; i2 < a3.f10550b; i2++) {
                            this.f10900h.add(m8Var.m5851a());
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
        return this.f10894b != null;
    }

    public t7 c(String str) {
        this.f10897e = str;
        return this;
    }

    public boolean c() {
        return this.f10895c != null;
    }

    public t7 d(String str) {
        this.f10898f = str;
        return this;
    }

    public boolean d() {
        return this.f10896d != null;
    }

    public t7 e(String str) {
        this.f10899g = str;
        return this;
    }

    public boolean e() {
        return this.f10897e != null;
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof t7)) {
            return m5942a((t7) obj);
        }
        return false;
    }

    public boolean f() {
        return this.f10898f != null;
    }

    public boolean g() {
        return this.f10899g != null;
    }

    public boolean h() {
        return this.f10900h != null;
    }

    public int hashCode() {
        return 0;
    }

    public String toString() {
        boolean z;
        StringBuilder sb = new StringBuilder("XmPushActionSubscription(");
        if (m5941a()) {
            sb.append("debug:");
            String str = this.f10893a;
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
            d7 d7Var = this.f10894b;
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
        String str2 = this.f10895c;
        if (str2 == null) {
            sb.append("null");
        } else {
            sb.append(str2);
        }
        sb.append(", ");
        sb.append("appId:");
        String str3 = this.f10896d;
        if (str3 == null) {
            sb.append("null");
        } else {
            sb.append(str3);
        }
        sb.append(", ");
        sb.append("topic:");
        String str4 = this.f10897e;
        if (str4 == null) {
            sb.append("null");
        } else {
            sb.append(str4);
        }
        if (f()) {
            sb.append(", ");
            sb.append("packageName:");
            String str5 = this.f10898f;
            if (str5 == null) {
                sb.append("null");
            } else {
                sb.append(str5);
            }
        }
        if (g()) {
            sb.append(", ");
            sb.append("category:");
            String str6 = this.f10899g;
            if (str6 == null) {
                sb.append("null");
            } else {
                sb.append(str6);
            }
        }
        if (h()) {
            sb.append(", ");
            sb.append("aliases:");
            List<String> list = this.f10900h;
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
