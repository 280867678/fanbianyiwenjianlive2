package d.l.c;

import java.io.Serializable;
import java.util.BitSet;

/* loaded from: classes.dex */
public class y7 implements a8<y7, Object>, Serializable, Cloneable {

    /* renamed from: k  reason: collision with root package name */
    private static final r8 f11072k = new r8("XmPushActionUnSubscriptionResult");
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
    public String f11073a;

    /* renamed from: b  reason: collision with root package name */
    public d7 f11074b;

    /* renamed from: c  reason: collision with root package name */
    public String f11075c;

    /* renamed from: d  reason: collision with root package name */
    public String f11076d;

    /* renamed from: e  reason: collision with root package name */
    public long f11077e;

    /* renamed from: f  reason: collision with root package name */
    public String f11078f;

    /* renamed from: g  reason: collision with root package name */
    public String f11079g;

    /* renamed from: h  reason: collision with root package name */
    public String f11080h;

    /* renamed from: i  reason: collision with root package name */
    public String f11081i;

    /* renamed from: j  reason: collision with root package name */
    private BitSet f11082j = new BitSet(1);

    /* renamed from: a */
    public int compareTo(y7 y7Var) {
        int a2;
        int a3;
        int a4;
        int a5;
        int a6;
        int a7;
        int a8;
        int a9;
        int a10;
        if (!y7.class.equals(y7Var.getClass())) {
            return y7.class.getName().compareTo(y7Var.getClass().getName());
        }
        int compareTo = Boolean.valueOf(m5996a()).compareTo(Boolean.valueOf(y7Var.m5996a()));
        if (compareTo != 0) {
            return compareTo;
        }
        if (m5996a() && (a10 = b8.a(this.f11073a, y7Var.f11073a)) != 0) {
            return a10;
        }
        int compareTo2 = Boolean.valueOf(m5998b()).compareTo(Boolean.valueOf(y7Var.m5998b()));
        if (compareTo2 != 0) {
            return compareTo2;
        }
        if (m5998b() && (a9 = b8.a(this.f11074b, y7Var.f11074b)) != 0) {
            return a9;
        }
        int compareTo3 = Boolean.valueOf(c()).compareTo(Boolean.valueOf(y7Var.c()));
        if (compareTo3 != 0) {
            return compareTo3;
        }
        if (c() && (a8 = b8.a(this.f11075c, y7Var.f11075c)) != 0) {
            return a8;
        }
        int compareTo4 = Boolean.valueOf(d()).compareTo(Boolean.valueOf(y7Var.d()));
        if (compareTo4 != 0) {
            return compareTo4;
        }
        if (d() && (a7 = b8.a(this.f11076d, y7Var.f11076d)) != 0) {
            return a7;
        }
        int compareTo5 = Boolean.valueOf(e()).compareTo(Boolean.valueOf(y7Var.e()));
        if (compareTo5 != 0) {
            return compareTo5;
        }
        if (e() && (a6 = b8.a(this.f11077e, y7Var.f11077e)) != 0) {
            return a6;
        }
        int compareTo6 = Boolean.valueOf(f()).compareTo(Boolean.valueOf(y7Var.f()));
        if (compareTo6 != 0) {
            return compareTo6;
        }
        if (f() && (a5 = b8.a(this.f11078f, y7Var.f11078f)) != 0) {
            return a5;
        }
        int compareTo7 = Boolean.valueOf(g()).compareTo(Boolean.valueOf(y7Var.g()));
        if (compareTo7 != 0) {
            return compareTo7;
        }
        if (g() && (a4 = b8.a(this.f11079g, y7Var.f11079g)) != 0) {
            return a4;
        }
        int compareTo8 = Boolean.valueOf(h()).compareTo(Boolean.valueOf(y7Var.h()));
        if (compareTo8 != 0) {
            return compareTo8;
        }
        if (h() && (a3 = b8.a(this.f11080h, y7Var.f11080h)) != 0) {
            return a3;
        }
        int compareTo9 = Boolean.valueOf(i()).compareTo(Boolean.valueOf(y7Var.i()));
        if (compareTo9 != 0) {
            return compareTo9;
        }
        if (!i() || (a2 = b8.a(this.f11081i, y7Var.f11081i)) == 0) {
            return 0;
        }
        return a2;
    }

    public String a() {
        return this.f11079g;
    }

    /* renamed from: a  reason: collision with other method in class */
    public void m5995a() {
        if (this.f11075c == null) {
            throw new n8("Required field 'id' was not present! Struct: " + toString());
        }
    }

    @Override // d.l.c.a8
    public void a(m8 m8Var) {
        m5995a();
        m8Var.a(f11072k);
        if (this.f11073a != null && m5996a()) {
            m8Var.a(l);
            m8Var.a(this.f11073a);
            m8Var.b();
        }
        if (this.f11074b != null && m5998b()) {
            m8Var.a(m);
            this.f11074b.a(m8Var);
            m8Var.b();
        }
        if (this.f11075c != null) {
            m8Var.a(n);
            m8Var.a(this.f11075c);
            m8Var.b();
        }
        if (this.f11076d != null && d()) {
            m8Var.a(o);
            m8Var.a(this.f11076d);
            m8Var.b();
        }
        if (e()) {
            m8Var.a(p);
            m8Var.a(this.f11077e);
            m8Var.b();
        }
        if (this.f11078f != null && f()) {
            m8Var.a(q);
            m8Var.a(this.f11078f);
            m8Var.b();
        }
        if (this.f11079g != null && g()) {
            m8Var.a(r);
            m8Var.a(this.f11079g);
            m8Var.b();
        }
        if (this.f11080h != null && h()) {
            m8Var.a(s);
            m8Var.a(this.f11080h);
            m8Var.b();
        }
        if (this.f11081i != null && i()) {
            m8Var.a(t);
            m8Var.a(this.f11081i);
            m8Var.b();
        }
        m8Var.c();
        m8Var.m5854a();
    }

    public void a(boolean z) {
        this.f11082j.set(0, z);
    }

    /* renamed from: a  reason: collision with other method in class */
    public boolean m5996a() {
        return this.f11073a != null;
    }

    /* renamed from: a  reason: collision with other method in class */
    public boolean m5997a(y7 y7Var) {
        if (y7Var == null) {
            return false;
        }
        boolean a2 = m5996a();
        boolean a3 = y7Var.m5996a();
        if ((a2 || a3) && (!a2 || !a3 || !this.f11073a.equals(y7Var.f11073a))) {
            return false;
        }
        boolean b2 = m5998b();
        boolean b3 = y7Var.m5998b();
        if ((b2 || b3) && (!b2 || !b3 || !this.f11074b.m5682a(y7Var.f11074b))) {
            return false;
        }
        boolean c2 = c();
        boolean c3 = y7Var.c();
        if ((c2 || c3) && (!c2 || !c3 || !this.f11075c.equals(y7Var.f11075c))) {
            return false;
        }
        boolean d2 = d();
        boolean d3 = y7Var.d();
        if ((d2 || d3) && (!d2 || !d3 || !this.f11076d.equals(y7Var.f11076d))) {
            return false;
        }
        boolean e2 = e();
        boolean e3 = y7Var.e();
        if ((e2 || e3) && (!e2 || !e3 || this.f11077e != y7Var.f11077e)) {
            return false;
        }
        boolean f2 = f();
        boolean f3 = y7Var.f();
        if ((f2 || f3) && (!f2 || !f3 || !this.f11078f.equals(y7Var.f11078f))) {
            return false;
        }
        boolean g2 = g();
        boolean g3 = y7Var.g();
        if ((g2 || g3) && (!g2 || !g3 || !this.f11079g.equals(y7Var.f11079g))) {
            return false;
        }
        boolean h2 = h();
        boolean h3 = y7Var.h();
        if ((h2 || h3) && (!h2 || !h3 || !this.f11080h.equals(y7Var.f11080h))) {
            return false;
        }
        boolean i2 = i();
        boolean i3 = y7Var.i();
        if (i2 || i3) {
            return i2 && i3 && this.f11081i.equals(y7Var.f11081i);
        }
        return true;
    }

    public String b() {
        return this.f11081i;
    }

    @Override // d.l.c.a8
    public void b(m8 m8Var) {
        m8Var.m5850a();
        while (true) {
            i8 a2 = m8Var.m5846a();
            byte b2 = a2.f10369b;
            if (b2 == 0) {
                m8Var.f();
                m5995a();
                return;
            }
            switch (a2.f10370c) {
                case 1:
                    if (b2 == 11) {
                        this.f11073a = m8Var.m5851a();
                        continue;
                        m8Var.g();
                    }
                    break;
                case 2:
                    if (b2 == 12) {
                        this.f11074b = new d7();
                        this.f11074b.b(m8Var);
                        continue;
                        m8Var.g();
                    }
                    break;
                case 3:
                    if (b2 == 11) {
                        this.f11075c = m8Var.m5851a();
                        continue;
                        m8Var.g();
                    }
                    break;
                case 4:
                    if (b2 == 11) {
                        this.f11076d = m8Var.m5851a();
                        continue;
                        m8Var.g();
                    }
                    break;
                case 6:
                    if (b2 == 10) {
                        this.f11077e = m8Var.m5845a();
                        a(true);
                        continue;
                        m8Var.g();
                    }
                    break;
                case 7:
                    if (b2 == 11) {
                        this.f11078f = m8Var.m5851a();
                        continue;
                        m8Var.g();
                    }
                    break;
                case 8:
                    if (b2 == 11) {
                        this.f11079g = m8Var.m5851a();
                        continue;
                        m8Var.g();
                    }
                    break;
                case 9:
                    if (b2 == 11) {
                        this.f11080h = m8Var.m5851a();
                        continue;
                        m8Var.g();
                    }
                    break;
                case 10:
                    if (b2 == 11) {
                        this.f11081i = m8Var.m5851a();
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
    public boolean m5998b() {
        return this.f11074b != null;
    }

    public boolean c() {
        return this.f11075c != null;
    }

    public boolean d() {
        return this.f11076d != null;
    }

    public boolean e() {
        return this.f11082j.get(0);
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof y7)) {
            return m5997a((y7) obj);
        }
        return false;
    }

    public boolean f() {
        return this.f11078f != null;
    }

    public boolean g() {
        return this.f11079g != null;
    }

    public boolean h() {
        return this.f11080h != null;
    }

    public int hashCode() {
        return 0;
    }

    public boolean i() {
        return this.f11081i != null;
    }

    public String toString() {
        boolean z;
        StringBuilder sb = new StringBuilder("XmPushActionUnSubscriptionResult(");
        if (m5996a()) {
            sb.append("debug:");
            String str = this.f11073a;
            if (str == null) {
                sb.append("null");
            } else {
                sb.append(str);
            }
            z = false;
        } else {
            z = true;
        }
        if (m5998b()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append("target:");
            d7 d7Var = this.f11074b;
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
        String str2 = this.f11075c;
        if (str2 == null) {
            sb.append("null");
        } else {
            sb.append(str2);
        }
        if (d()) {
            sb.append(", ");
            sb.append("appId:");
            String str3 = this.f11076d;
            if (str3 == null) {
                sb.append("null");
            } else {
                sb.append(str3);
            }
        }
        if (e()) {
            sb.append(", ");
            sb.append("errorCode:");
            sb.append(this.f11077e);
        }
        if (f()) {
            sb.append(", ");
            sb.append("reason:");
            String str4 = this.f11078f;
            if (str4 == null) {
                sb.append("null");
            } else {
                sb.append(str4);
            }
        }
        if (g()) {
            sb.append(", ");
            sb.append("topic:");
            String str5 = this.f11079g;
            if (str5 == null) {
                sb.append("null");
            } else {
                sb.append(str5);
            }
        }
        if (h()) {
            sb.append(", ");
            sb.append("packageName:");
            String str6 = this.f11080h;
            if (str6 == null) {
                sb.append("null");
            } else {
                sb.append(str6);
            }
        }
        if (i()) {
            sb.append(", ");
            sb.append("category:");
            String str7 = this.f11081i;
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
