package d.l.c;

import java.io.Serializable;
import java.util.BitSet;

/* loaded from: classes.dex */
public class u7 implements a8<u7, Object>, Serializable, Cloneable {

    /* renamed from: k  reason: collision with root package name */
    private static final r8 f10915k = new r8("XmPushActionSubscriptionResult");
    private static final i8 l = new i8("", (byte) 11, 1);
    private static final i8 m = new i8("", (byte) 12, 2);
    private static final i8 n = new i8("", (byte) 11, 3);
    private static final i8 o = new i8("", (byte) 11, 4);
    private static final i8 p = new i8("", (byte) 10, 6);
    private static final i8 q = new i8("", (byte) 11, 7);
    private static final i8 r = new i8("", (byte) 11, 8);
    private static final i8 s = new i8("", (byte) 11, 9);
    private static final i8 t = new i8("", (byte) 11, 10);

    /* renamed from: a  reason: collision with root package name */
    public String f10916a;

    /* renamed from: b  reason: collision with root package name */
    public d7 f10917b;

    /* renamed from: c  reason: collision with root package name */
    public String f10918c;

    /* renamed from: d  reason: collision with root package name */
    public String f10919d;

    /* renamed from: e  reason: collision with root package name */
    public long f10920e;

    /* renamed from: f  reason: collision with root package name */
    public String f10921f;

    /* renamed from: g  reason: collision with root package name */
    public String f10922g;

    /* renamed from: h  reason: collision with root package name */
    public String f10923h;

    /* renamed from: i  reason: collision with root package name */
    public String f10924i;

    /* renamed from: j  reason: collision with root package name */
    private BitSet f10925j = new BitSet(1);

    /* renamed from: a */
    public int compareTo(u7 u7Var) {
        int a2;
        int a3;
        int a4;
        int a5;
        int a6;
        int a7;
        int a8;
        int a9;
        int a10;
        if (!u7.class.equals(u7Var.getClass())) {
            return u7.class.getName().compareTo(u7Var.getClass().getName());
        }
        int compareTo = Boolean.valueOf(m5948a()).compareTo(Boolean.valueOf(u7Var.m5948a()));
        if (compareTo != 0) {
            return compareTo;
        }
        if (m5948a() && (a10 = b8.a(this.f10916a, u7Var.f10916a)) != 0) {
            return a10;
        }
        int compareTo2 = Boolean.valueOf(m5950b()).compareTo(Boolean.valueOf(u7Var.m5950b()));
        if (compareTo2 != 0) {
            return compareTo2;
        }
        if (m5950b() && (a9 = b8.a(this.f10917b, u7Var.f10917b)) != 0) {
            return a9;
        }
        int compareTo3 = Boolean.valueOf(c()).compareTo(Boolean.valueOf(u7Var.c()));
        if (compareTo3 != 0) {
            return compareTo3;
        }
        if (c() && (a8 = b8.a(this.f10918c, u7Var.f10918c)) != 0) {
            return a8;
        }
        int compareTo4 = Boolean.valueOf(d()).compareTo(Boolean.valueOf(u7Var.d()));
        if (compareTo4 != 0) {
            return compareTo4;
        }
        if (d() && (a7 = b8.a(this.f10919d, u7Var.f10919d)) != 0) {
            return a7;
        }
        int compareTo5 = Boolean.valueOf(e()).compareTo(Boolean.valueOf(u7Var.e()));
        if (compareTo5 != 0) {
            return compareTo5;
        }
        if (e() && (a6 = b8.a(this.f10920e, u7Var.f10920e)) != 0) {
            return a6;
        }
        int compareTo6 = Boolean.valueOf(f()).compareTo(Boolean.valueOf(u7Var.f()));
        if (compareTo6 != 0) {
            return compareTo6;
        }
        if (f() && (a5 = b8.a(this.f10921f, u7Var.f10921f)) != 0) {
            return a5;
        }
        int compareTo7 = Boolean.valueOf(g()).compareTo(Boolean.valueOf(u7Var.g()));
        if (compareTo7 != 0) {
            return compareTo7;
        }
        if (g() && (a4 = b8.a(this.f10922g, u7Var.f10922g)) != 0) {
            return a4;
        }
        int compareTo8 = Boolean.valueOf(h()).compareTo(Boolean.valueOf(u7Var.h()));
        if (compareTo8 != 0) {
            return compareTo8;
        }
        if (h() && (a3 = b8.a(this.f10923h, u7Var.f10923h)) != 0) {
            return a3;
        }
        int compareTo9 = Boolean.valueOf(i()).compareTo(Boolean.valueOf(u7Var.i()));
        if (compareTo9 != 0) {
            return compareTo9;
        }
        if (!i() || (a2 = b8.a(this.f10924i, u7Var.f10924i)) == 0) {
            return 0;
        }
        return a2;
    }

    public String a() {
        return this.f10922g;
    }

    /* renamed from: a  reason: collision with other method in class */
    public void m5947a() {
        if (this.f10918c == null) {
            throw new n8("Required field 'id' was not present! Struct: " + toString());
        }
    }

    @Override // d.l.c.a8
    public void a(m8 m8Var) {
        m5947a();
        m8Var.a(f10915k);
        if (this.f10916a != null && m5948a()) {
            m8Var.a(l);
            m8Var.a(this.f10916a);
            m8Var.b();
        }
        if (this.f10917b != null && m5950b()) {
            m8Var.a(m);
            this.f10917b.a(m8Var);
            m8Var.b();
        }
        if (this.f10918c != null) {
            m8Var.a(n);
            m8Var.a(this.f10918c);
            m8Var.b();
        }
        if (this.f10919d != null && d()) {
            m8Var.a(o);
            m8Var.a(this.f10919d);
            m8Var.b();
        }
        if (e()) {
            m8Var.a(p);
            m8Var.a(this.f10920e);
            m8Var.b();
        }
        if (this.f10921f != null && f()) {
            m8Var.a(q);
            m8Var.a(this.f10921f);
            m8Var.b();
        }
        if (this.f10922g != null && g()) {
            m8Var.a(r);
            m8Var.a(this.f10922g);
            m8Var.b();
        }
        if (this.f10923h != null && h()) {
            m8Var.a(s);
            m8Var.a(this.f10923h);
            m8Var.b();
        }
        if (this.f10924i != null && i()) {
            m8Var.a(t);
            m8Var.a(this.f10924i);
            m8Var.b();
        }
        m8Var.c();
        m8Var.m5854a();
    }

    public void a(boolean z) {
        this.f10925j.set(0, z);
    }

    /* renamed from: a  reason: collision with other method in class */
    public boolean m5948a() {
        return this.f10916a != null;
    }

    /* renamed from: a  reason: collision with other method in class */
    public boolean m5949a(u7 u7Var) {
        if (u7Var == null) {
            return false;
        }
        boolean a2 = m5948a();
        boolean a3 = u7Var.m5948a();
        if ((a2 || a3) && (!a2 || !a3 || !this.f10916a.equals(u7Var.f10916a))) {
            return false;
        }
        boolean b2 = m5950b();
        boolean b3 = u7Var.m5950b();
        if ((b2 || b3) && (!b2 || !b3 || !this.f10917b.m5682a(u7Var.f10917b))) {
            return false;
        }
        boolean c2 = c();
        boolean c3 = u7Var.c();
        if ((c2 || c3) && (!c2 || !c3 || !this.f10918c.equals(u7Var.f10918c))) {
            return false;
        }
        boolean d2 = d();
        boolean d3 = u7Var.d();
        if ((d2 || d3) && (!d2 || !d3 || !this.f10919d.equals(u7Var.f10919d))) {
            return false;
        }
        boolean e2 = e();
        boolean e3 = u7Var.e();
        if ((e2 || e3) && (!e2 || !e3 || this.f10920e != u7Var.f10920e)) {
            return false;
        }
        boolean f2 = f();
        boolean f3 = u7Var.f();
        if ((f2 || f3) && (!f2 || !f3 || !this.f10921f.equals(u7Var.f10921f))) {
            return false;
        }
        boolean g2 = g();
        boolean g3 = u7Var.g();
        if ((g2 || g3) && (!g2 || !g3 || !this.f10922g.equals(u7Var.f10922g))) {
            return false;
        }
        boolean h2 = h();
        boolean h3 = u7Var.h();
        if ((h2 || h3) && (!h2 || !h3 || !this.f10923h.equals(u7Var.f10923h))) {
            return false;
        }
        boolean i2 = i();
        boolean i3 = u7Var.i();
        if (i2 || i3) {
            return i2 && i3 && this.f10924i.equals(u7Var.f10924i);
        }
        return true;
    }

    public String b() {
        return this.f10924i;
    }

    @Override // d.l.c.a8
    public void b(m8 m8Var) {
        m8Var.m5850a();
        while (true) {
            i8 a2 = m8Var.m5846a();
            byte b2 = a2.f10369b;
            if (b2 == 0) {
                m8Var.f();
                m5947a();
                return;
            }
            switch (a2.f10370c) {
                case 1:
                    if (b2 == 11) {
                        this.f10916a = m8Var.m5851a();
                        continue;
                        m8Var.g();
                    }
                    break;
                case 2:
                    if (b2 == 12) {
                        this.f10917b = new d7();
                        this.f10917b.b(m8Var);
                        continue;
                        m8Var.g();
                    }
                    break;
                case 3:
                    if (b2 == 11) {
                        this.f10918c = m8Var.m5851a();
                        continue;
                        m8Var.g();
                    }
                    break;
                case 4:
                    if (b2 == 11) {
                        this.f10919d = m8Var.m5851a();
                        continue;
                        m8Var.g();
                    }
                    break;
                case 6:
                    if (b2 == 10) {
                        this.f10920e = m8Var.m5845a();
                        a(true);
                        continue;
                        m8Var.g();
                    }
                    break;
                case 7:
                    if (b2 == 11) {
                        this.f10921f = m8Var.m5851a();
                        continue;
                        m8Var.g();
                    }
                    break;
                case 8:
                    if (b2 == 11) {
                        this.f10922g = m8Var.m5851a();
                        continue;
                        m8Var.g();
                    }
                    break;
                case 9:
                    if (b2 == 11) {
                        this.f10923h = m8Var.m5851a();
                        continue;
                        m8Var.g();
                    }
                    break;
                case 10:
                    if (b2 == 11) {
                        this.f10924i = m8Var.m5851a();
                        continue;
                        m8Var.g();
                    }
                    break;
            }
            p8.a(m8Var, b2);
            m8Var.g();
        }
    }

    /* renamed from: b  reason: collision with other method in class */
    public boolean m5950b() {
        return this.f10917b != null;
    }

    public boolean c() {
        return this.f10918c != null;
    }

    public boolean d() {
        return this.f10919d != null;
    }

    public boolean e() {
        return this.f10925j.get(0);
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof u7)) {
            return m5949a((u7) obj);
        }
        return false;
    }

    public boolean f() {
        return this.f10921f != null;
    }

    public boolean g() {
        return this.f10922g != null;
    }

    public boolean h() {
        return this.f10923h != null;
    }

    public int hashCode() {
        return 0;
    }

    public boolean i() {
        return this.f10924i != null;
    }

    public String toString() {
        boolean z;
        StringBuilder sb = new StringBuilder("XmPushActionSubscriptionResult(");
        if (m5948a()) {
            sb.append("debug:");
            String str = this.f10916a;
            if (str == null) {
                sb.append("null");
            } else {
                sb.append(str);
            }
            z = false;
        } else {
            z = true;
        }
        if (m5950b()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append("target:");
            d7 d7Var = this.f10917b;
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
        String str2 = this.f10918c;
        if (str2 == null) {
            sb.append("null");
        } else {
            sb.append(str2);
        }
        if (d()) {
            sb.append(", ");
            sb.append("appId:");
            String str3 = this.f10919d;
            if (str3 == null) {
                sb.append("null");
            } else {
                sb.append(str3);
            }
        }
        if (e()) {
            sb.append(", ");
            sb.append("errorCode:");
            sb.append(this.f10920e);
        }
        if (f()) {
            sb.append(", ");
            sb.append("reason:");
            String str4 = this.f10921f;
            if (str4 == null) {
                sb.append("null");
            } else {
                sb.append(str4);
            }
        }
        if (g()) {
            sb.append(", ");
            sb.append("topic:");
            String str5 = this.f10922g;
            if (str5 == null) {
                sb.append("null");
            } else {
                sb.append(str5);
            }
        }
        if (h()) {
            sb.append(", ");
            sb.append("packageName:");
            String str6 = this.f10923h;
            if (str6 == null) {
                sb.append("null");
            } else {
                sb.append(str6);
            }
        }
        if (i()) {
            sb.append(", ");
            sb.append("category:");
            String str7 = this.f10924i;
            if (str7 == null) {
                sb.append("null");
            } else {
                sb.append(str7);
            }
        }
        sb.append(")");
        return sb.toString();
    }
}
