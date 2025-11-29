package d.l.c;

import java.io.Serializable;
import java.util.BitSet;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public class s7 implements a8<s7, Object>, Serializable, Cloneable {
    private static final r8 n = new r8("XmPushActionSendMessage");
    private static final i8 o = new i8("", (byte) 11, 1);
    private static final i8 p = new i8("", (byte) 12, 2);
    private static final i8 q = new i8("", (byte) 11, 3);
    private static final i8 r = new i8("", (byte) 11, 4);
    private static final i8 s = new i8("", (byte) 11, 5);
    private static final i8 t = new i8("", (byte) 11, 6);
    private static final i8 u = new i8("", (byte) 11, 7);
    private static final i8 v = new i8("", (byte) 12, 8);
    private static final i8 w = new i8("", (byte) 2, 9);
    private static final i8 x = new i8("", (byte) 13, 10);
    private static final i8 y = new i8("", (byte) 11, 11);
    private static final i8 z = new i8("", (byte) 11, 12);

    /* renamed from: a  reason: collision with root package name */
    public String f10841a;

    /* renamed from: b  reason: collision with root package name */
    public d7 f10842b;

    /* renamed from: c  reason: collision with root package name */
    public String f10843c;

    /* renamed from: d  reason: collision with root package name */
    public String f10844d;

    /* renamed from: e  reason: collision with root package name */
    public String f10845e;

    /* renamed from: f  reason: collision with root package name */
    public String f10846f;

    /* renamed from: g  reason: collision with root package name */
    public String f10847g;

    /* renamed from: h  reason: collision with root package name */
    public a7 f10848h;

    /* renamed from: j  reason: collision with root package name */
    public Map<String, String> f10850j;

    /* renamed from: k  reason: collision with root package name */
    public String f10851k;
    public String l;
    private BitSet m = new BitSet(1);

    /* renamed from: i  reason: collision with root package name */
    public boolean f10849i = true;

    /* renamed from: a */
    public int compareTo(s7 s7Var) {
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
        if (!s7.class.equals(s7Var.getClass())) {
            return s7.class.getName().compareTo(s7Var.getClass().getName());
        }
        int compareTo = Boolean.valueOf(m5920a()).compareTo(Boolean.valueOf(s7Var.m5920a()));
        if (compareTo != 0) {
            return compareTo;
        }
        if (m5920a() && (a13 = b8.a(this.f10841a, s7Var.f10841a)) != 0) {
            return a13;
        }
        int compareTo2 = Boolean.valueOf(m5922b()).compareTo(Boolean.valueOf(s7Var.m5922b()));
        if (compareTo2 != 0) {
            return compareTo2;
        }
        if (m5922b() && (a12 = b8.a(this.f10842b, s7Var.f10842b)) != 0) {
            return a12;
        }
        int compareTo3 = Boolean.valueOf(m5923c()).compareTo(Boolean.valueOf(s7Var.m5923c()));
        if (compareTo3 != 0) {
            return compareTo3;
        }
        if (m5923c() && (a11 = b8.a(this.f10843c, s7Var.f10843c)) != 0) {
            return a11;
        }
        int compareTo4 = Boolean.valueOf(m5924d()).compareTo(Boolean.valueOf(s7Var.m5924d()));
        if (compareTo4 != 0) {
            return compareTo4;
        }
        if (m5924d() && (a10 = b8.a(this.f10844d, s7Var.f10844d)) != 0) {
            return a10;
        }
        int compareTo5 = Boolean.valueOf(m5925e()).compareTo(Boolean.valueOf(s7Var.m5925e()));
        if (compareTo5 != 0) {
            return compareTo5;
        }
        if (m5925e() && (a9 = b8.a(this.f10845e, s7Var.f10845e)) != 0) {
            return a9;
        }
        int compareTo6 = Boolean.valueOf(m5926f()).compareTo(Boolean.valueOf(s7Var.m5926f()));
        if (compareTo6 != 0) {
            return compareTo6;
        }
        if (m5926f() && (a8 = b8.a(this.f10846f, s7Var.f10846f)) != 0) {
            return a8;
        }
        int compareTo7 = Boolean.valueOf(g()).compareTo(Boolean.valueOf(s7Var.g()));
        if (compareTo7 != 0) {
            return compareTo7;
        }
        if (g() && (a7 = b8.a(this.f10847g, s7Var.f10847g)) != 0) {
            return a7;
        }
        int compareTo8 = Boolean.valueOf(h()).compareTo(Boolean.valueOf(s7Var.h()));
        if (compareTo8 != 0) {
            return compareTo8;
        }
        if (h() && (a6 = b8.a(this.f10848h, s7Var.f10848h)) != 0) {
            return a6;
        }
        int compareTo9 = Boolean.valueOf(i()).compareTo(Boolean.valueOf(s7Var.i()));
        if (compareTo9 != 0) {
            return compareTo9;
        }
        if (i() && (a5 = b8.a(this.f10849i, s7Var.f10849i)) != 0) {
            return a5;
        }
        int compareTo10 = Boolean.valueOf(j()).compareTo(Boolean.valueOf(s7Var.j()));
        if (compareTo10 != 0) {
            return compareTo10;
        }
        if (j() && (a4 = b8.a(this.f10850j, s7Var.f10850j)) != 0) {
            return a4;
        }
        int compareTo11 = Boolean.valueOf(k()).compareTo(Boolean.valueOf(s7Var.k()));
        if (compareTo11 != 0) {
            return compareTo11;
        }
        if (k() && (a3 = b8.a(this.f10851k, s7Var.f10851k)) != 0) {
            return a3;
        }
        int compareTo12 = Boolean.valueOf(l()).compareTo(Boolean.valueOf(s7Var.l()));
        if (compareTo12 != 0) {
            return compareTo12;
        }
        if (!l() || (a2 = b8.a(this.l, s7Var.l)) == 0) {
            return 0;
        }
        return a2;
    }

    public a7 a() {
        return this.f10848h;
    }

    /* renamed from: a  reason: collision with other method in class */
    public String m5918a() {
        return this.f10843c;
    }

    /* renamed from: a  reason: collision with other method in class */
    public void m5919a() {
        if (this.f10843c == null) {
            throw new n8("Required field 'id' was not present! Struct: " + toString());
        } else if (this.f10844d == null) {
            throw new n8("Required field 'appId' was not present! Struct: " + toString());
        }
    }

    @Override // d.l.c.a8
    public void a(m8 m8Var) {
        m5919a();
        m8Var.a(n);
        if (this.f10841a != null && m5920a()) {
            m8Var.a(o);
            m8Var.a(this.f10841a);
            m8Var.b();
        }
        if (this.f10842b != null && m5922b()) {
            m8Var.a(p);
            this.f10842b.a(m8Var);
            m8Var.b();
        }
        if (this.f10843c != null) {
            m8Var.a(q);
            m8Var.a(this.f10843c);
            m8Var.b();
        }
        if (this.f10844d != null) {
            m8Var.a(r);
            m8Var.a(this.f10844d);
            m8Var.b();
        }
        if (this.f10845e != null && m5925e()) {
            m8Var.a(s);
            m8Var.a(this.f10845e);
            m8Var.b();
        }
        if (this.f10846f != null && m5926f()) {
            m8Var.a(t);
            m8Var.a(this.f10846f);
            m8Var.b();
        }
        if (this.f10847g != null && g()) {
            m8Var.a(u);
            m8Var.a(this.f10847g);
            m8Var.b();
        }
        if (this.f10848h != null && h()) {
            m8Var.a(v);
            this.f10848h.a(m8Var);
            m8Var.b();
        }
        if (i()) {
            m8Var.a(w);
            m8Var.a(this.f10849i);
            m8Var.b();
        }
        if (this.f10850j != null && j()) {
            m8Var.a(x);
            m8Var.a(new l8((byte) 11, (byte) 11, this.f10850j.size()));
            for (Map.Entry<String, String> entry : this.f10850j.entrySet()) {
                m8Var.a(entry.getKey());
                m8Var.a(entry.getValue());
            }
            m8Var.d();
            m8Var.b();
        }
        if (this.f10851k != null && k()) {
            m8Var.a(y);
            m8Var.a(this.f10851k);
            m8Var.b();
        }
        if (this.l != null && l()) {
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
    public boolean m5920a() {
        return this.f10841a != null;
    }

    /* renamed from: a  reason: collision with other method in class */
    public boolean m5921a(s7 s7Var) {
        if (s7Var == null) {
            return false;
        }
        boolean a2 = m5920a();
        boolean a3 = s7Var.m5920a();
        if ((a2 || a3) && (!a2 || !a3 || !this.f10841a.equals(s7Var.f10841a))) {
            return false;
        }
        boolean b2 = m5922b();
        boolean b3 = s7Var.m5922b();
        if ((b2 || b3) && (!b2 || !b3 || !this.f10842b.m5682a(s7Var.f10842b))) {
            return false;
        }
        boolean c2 = m5923c();
        boolean c3 = s7Var.m5923c();
        if ((c2 || c3) && (!c2 || !c3 || !this.f10843c.equals(s7Var.f10843c))) {
            return false;
        }
        boolean d2 = m5924d();
        boolean d3 = s7Var.m5924d();
        if ((d2 || d3) && (!d2 || !d3 || !this.f10844d.equals(s7Var.f10844d))) {
            return false;
        }
        boolean e2 = m5925e();
        boolean e3 = s7Var.m5925e();
        if ((e2 || e3) && (!e2 || !e3 || !this.f10845e.equals(s7Var.f10845e))) {
            return false;
        }
        boolean f2 = m5926f();
        boolean f3 = s7Var.m5926f();
        if ((f2 || f3) && (!f2 || !f3 || !this.f10846f.equals(s7Var.f10846f))) {
            return false;
        }
        boolean g2 = g();
        boolean g3 = s7Var.g();
        if ((g2 || g3) && (!g2 || !g3 || !this.f10847g.equals(s7Var.f10847g))) {
            return false;
        }
        boolean h2 = h();
        boolean h3 = s7Var.h();
        if ((h2 || h3) && (!h2 || !h3 || !this.f10848h.m5615a(s7Var.f10848h))) {
            return false;
        }
        boolean i2 = i();
        boolean i3 = s7Var.i();
        if ((i2 || i3) && (!i2 || !i3 || this.f10849i != s7Var.f10849i)) {
            return false;
        }
        boolean j2 = j();
        boolean j3 = s7Var.j();
        if ((j2 || j3) && (!j2 || !j3 || !this.f10850j.equals(s7Var.f10850j))) {
            return false;
        }
        boolean k2 = k();
        boolean k3 = s7Var.k();
        if ((k2 || k3) && (!k2 || !k3 || !this.f10851k.equals(s7Var.f10851k))) {
            return false;
        }
        boolean l = l();
        boolean l2 = s7Var.l();
        if (l || l2) {
            return l && l2 && this.l.equals(s7Var.l);
        }
        return true;
    }

    public String b() {
        return this.f10844d;
    }

    @Override // d.l.c.a8
    public void b(m8 m8Var) {
        m8Var.m5850a();
        while (true) {
            i8 a2 = m8Var.m5846a();
            byte b2 = a2.f10369b;
            if (b2 == 0) {
                m8Var.f();
                m5919a();
                return;
            }
            switch (a2.f10370c) {
                case 1:
                    if (b2 == 11) {
                        this.f10841a = m8Var.m5851a();
                        continue;
                        m8Var.g();
                    }
                    break;
                case 2:
                    if (b2 == 12) {
                        this.f10842b = new d7();
                        this.f10842b.b(m8Var);
                        continue;
                        m8Var.g();
                    }
                    break;
                case 3:
                    if (b2 == 11) {
                        this.f10843c = m8Var.m5851a();
                        continue;
                        m8Var.g();
                    }
                    break;
                case 4:
                    if (b2 == 11) {
                        this.f10844d = m8Var.m5851a();
                        continue;
                        m8Var.g();
                    }
                    break;
                case 5:
                    if (b2 == 11) {
                        this.f10845e = m8Var.m5851a();
                        continue;
                        m8Var.g();
                    }
                    break;
                case 6:
                    if (b2 == 11) {
                        this.f10846f = m8Var.m5851a();
                        continue;
                        m8Var.g();
                    }
                    break;
                case 7:
                    if (b2 == 11) {
                        this.f10847g = m8Var.m5851a();
                        continue;
                        m8Var.g();
                    }
                    break;
                case 8:
                    if (b2 == 12) {
                        this.f10848h = new a7();
                        this.f10848h.b(m8Var);
                        continue;
                        m8Var.g();
                    }
                    break;
                case 9:
                    if (b2 == 2) {
                        this.f10849i = m8Var.m5855a();
                        a(true);
                        continue;
                        m8Var.g();
                    }
                    break;
                case 10:
                    if (b2 == 13) {
                        l8 a3 = m8Var.m5848a();
                        this.f10850j = new HashMap(a3.f10583c * 2);
                        for (int i2 = 0; i2 < a3.f10583c; i2++) {
                            this.f10850j.put(m8Var.m5851a(), m8Var.m5851a());
                        }
                        m8Var.h();
                        continue;
                        m8Var.g();
                    }
                    break;
                case 11:
                    if (b2 == 11) {
                        this.f10851k = m8Var.m5851a();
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
            }
            p8.a(m8Var, b2);
            m8Var.g();
        }
    }

    /* renamed from: b  reason: collision with other method in class */
    public boolean m5922b() {
        return this.f10842b != null;
    }

    public String c() {
        return this.f10846f;
    }

    /* renamed from: c  reason: collision with other method in class */
    public boolean m5923c() {
        return this.f10843c != null;
    }

    public String d() {
        return this.f10847g;
    }

    /* renamed from: d  reason: collision with other method in class */
    public boolean m5924d() {
        return this.f10844d != null;
    }

    public String e() {
        return this.f10851k;
    }

    /* renamed from: e  reason: collision with other method in class */
    public boolean m5925e() {
        return this.f10845e != null;
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof s7)) {
            return m5921a((s7) obj);
        }
        return false;
    }

    public String f() {
        return this.l;
    }

    /* renamed from: f  reason: collision with other method in class */
    public boolean m5926f() {
        return this.f10846f != null;
    }

    public boolean g() {
        return this.f10847g != null;
    }

    public boolean h() {
        return this.f10848h != null;
    }

    public int hashCode() {
        return 0;
    }

    public boolean i() {
        return this.m.get(0);
    }

    public boolean j() {
        return this.f10850j != null;
    }

    public boolean k() {
        return this.f10851k != null;
    }

    public boolean l() {
        return this.l != null;
    }

    public String toString() {
        boolean z2;
        StringBuilder sb = new StringBuilder("XmPushActionSendMessage(");
        if (m5920a()) {
            sb.append("debug:");
            String str = this.f10841a;
            if (str == null) {
                sb.append("null");
            } else {
                sb.append(str);
            }
            z2 = false;
        } else {
            z2 = true;
        }
        if (m5922b()) {
            if (!z2) {
                sb.append(", ");
            }
            sb.append("target:");
            d7 d7Var = this.f10842b;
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
        String str2 = this.f10843c;
        if (str2 == null) {
            sb.append("null");
        } else {
            sb.append(str2);
        }
        sb.append(", ");
        sb.append("appId:");
        String str3 = this.f10844d;
        if (str3 == null) {
            sb.append("null");
        } else {
            sb.append(str3);
        }
        if (m5925e()) {
            sb.append(", ");
            sb.append("packageName:");
            String str4 = this.f10845e;
            if (str4 == null) {
                sb.append("null");
            } else {
                sb.append(str4);
            }
        }
        if (m5926f()) {
            sb.append(", ");
            sb.append("topic:");
            String str5 = this.f10846f;
            if (str5 == null) {
                sb.append("null");
            } else {
                sb.append(str5);
            }
        }
        if (g()) {
            sb.append(", ");
            sb.append("aliasName:");
            String str6 = this.f10847g;
            if (str6 == null) {
                sb.append("null");
            } else {
                sb.append(str6);
            }
        }
        if (h()) {
            sb.append(", ");
            sb.append("message:");
            a7 a7Var = this.f10848h;
            if (a7Var == null) {
                sb.append("null");
            } else {
                sb.append(a7Var);
            }
        }
        if (i()) {
            sb.append(", ");
            sb.append("needAck:");
            sb.append(this.f10849i);
        }
        if (j()) {
            sb.append(", ");
            sb.append("params:");
            Map<String, String> map = this.f10850j;
            if (map == null) {
                sb.append("null");
            } else {
                sb.append(map);
            }
        }
        if (k()) {
            sb.append(", ");
            sb.append("category:");
            String str7 = this.f10851k;
            if (str7 == null) {
                sb.append("null");
            } else {
                sb.append(str7);
            }
        }
        if (l()) {
            sb.append(", ");
            sb.append("userAccount:");
            String str8 = this.l;
            if (str8 == null) {
                sb.append("null");
            } else {
                sb.append(str8);
            }
        }
        sb.append(")");
        return sb.toString();
    }
}
