package d.l.c;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.List;

/* loaded from: classes.dex */
public class k7 implements a8<k7, Object>, Serializable, Cloneable {
    private static final r8 l = new r8("XmPushActionCommandResult");
    private static final i8 m = new i8("", (byte) 12, 2);
    private static final i8 n = new i8("", (byte) 11, 3);
    private static final i8 o = new i8("", (byte) 11, 4);
    private static final i8 p = new i8("", (byte) 11, 5);
    private static final i8 q = new i8("", (byte) 10, 7);
    private static final i8 r = new i8("", (byte) 11, 8);
    private static final i8 s = new i8("", (byte) 11, 9);
    private static final i8 t = new i8("", (byte) 15, 10);
    private static final i8 u = new i8("", (byte) 11, 12);
    private static final i8 v = new i8("", (byte) 2, 13);

    /* renamed from: a  reason: collision with root package name */
    public d7 f10538a;

    /* renamed from: b  reason: collision with root package name */
    public String f10539b;

    /* renamed from: c  reason: collision with root package name */
    public String f10540c;

    /* renamed from: d  reason: collision with root package name */
    public String f10541d;

    /* renamed from: e  reason: collision with root package name */
    public long f10542e;

    /* renamed from: f  reason: collision with root package name */
    public String f10543f;

    /* renamed from: g  reason: collision with root package name */
    public String f10544g;

    /* renamed from: h  reason: collision with root package name */
    public List<String> f10545h;

    /* renamed from: i  reason: collision with root package name */
    public String f10546i;

    /* renamed from: k  reason: collision with root package name */
    private BitSet f10548k = new BitSet(2);

    /* renamed from: j  reason: collision with root package name */
    public boolean f10547j = true;

    /* renamed from: a */
    public int compareTo(k7 k7Var) {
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
        if (!k7.class.equals(k7Var.getClass())) {
            return k7.class.getName().compareTo(k7Var.getClass().getName());
        }
        int compareTo = Boolean.valueOf(m5816a()).compareTo(Boolean.valueOf(k7Var.m5816a()));
        if (compareTo != 0) {
            return compareTo;
        }
        if (m5816a() && (a11 = b8.a(this.f10538a, k7Var.f10538a)) != 0) {
            return a11;
        }
        int compareTo2 = Boolean.valueOf(m5818b()).compareTo(Boolean.valueOf(k7Var.m5818b()));
        if (compareTo2 != 0) {
            return compareTo2;
        }
        if (m5818b() && (a10 = b8.a(this.f10539b, k7Var.f10539b)) != 0) {
            return a10;
        }
        int compareTo3 = Boolean.valueOf(c()).compareTo(Boolean.valueOf(k7Var.c()));
        if (compareTo3 != 0) {
            return compareTo3;
        }
        if (c() && (a9 = b8.a(this.f10540c, k7Var.f10540c)) != 0) {
            return a9;
        }
        int compareTo4 = Boolean.valueOf(d()).compareTo(Boolean.valueOf(k7Var.d()));
        if (compareTo4 != 0) {
            return compareTo4;
        }
        if (d() && (a8 = b8.a(this.f10541d, k7Var.f10541d)) != 0) {
            return a8;
        }
        int compareTo5 = Boolean.valueOf(e()).compareTo(Boolean.valueOf(k7Var.e()));
        if (compareTo5 != 0) {
            return compareTo5;
        }
        if (e() && (a7 = b8.a(this.f10542e, k7Var.f10542e)) != 0) {
            return a7;
        }
        int compareTo6 = Boolean.valueOf(f()).compareTo(Boolean.valueOf(k7Var.f()));
        if (compareTo6 != 0) {
            return compareTo6;
        }
        if (f() && (a6 = b8.a(this.f10543f, k7Var.f10543f)) != 0) {
            return a6;
        }
        int compareTo7 = Boolean.valueOf(g()).compareTo(Boolean.valueOf(k7Var.g()));
        if (compareTo7 != 0) {
            return compareTo7;
        }
        if (g() && (a5 = b8.a(this.f10544g, k7Var.f10544g)) != 0) {
            return a5;
        }
        int compareTo8 = Boolean.valueOf(h()).compareTo(Boolean.valueOf(k7Var.h()));
        if (compareTo8 != 0) {
            return compareTo8;
        }
        if (h() && (a4 = b8.a(this.f10545h, k7Var.f10545h)) != 0) {
            return a4;
        }
        int compareTo9 = Boolean.valueOf(i()).compareTo(Boolean.valueOf(k7Var.i()));
        if (compareTo9 != 0) {
            return compareTo9;
        }
        if (i() && (a3 = b8.a(this.f10546i, k7Var.f10546i)) != 0) {
            return a3;
        }
        int compareTo10 = Boolean.valueOf(j()).compareTo(Boolean.valueOf(k7Var.j()));
        if (compareTo10 != 0) {
            return compareTo10;
        }
        if (!j() || (a2 = b8.a(this.f10547j, k7Var.f10547j)) == 0) {
            return 0;
        }
        return a2;
    }

    public String a() {
        return this.f10541d;
    }

    /* renamed from: a  reason: collision with other method in class */
    public List<String> m5814a() {
        return this.f10545h;
    }

    /* renamed from: a  reason: collision with other method in class */
    public void m5815a() {
        if (this.f10539b == null) {
            throw new n8("Required field 'id' was not present! Struct: " + toString());
        } else if (this.f10540c == null) {
            throw new n8("Required field 'appId' was not present! Struct: " + toString());
        } else if (this.f10541d == null) {
            throw new n8("Required field 'cmdName' was not present! Struct: " + toString());
        }
    }

    @Override // d.l.c.a8
    public void a(m8 m8Var) {
        m5815a();
        m8Var.a(l);
        if (this.f10538a != null && m5816a()) {
            m8Var.a(m);
            this.f10538a.a(m8Var);
            m8Var.b();
        }
        if (this.f10539b != null) {
            m8Var.a(n);
            m8Var.a(this.f10539b);
            m8Var.b();
        }
        if (this.f10540c != null) {
            m8Var.a(o);
            m8Var.a(this.f10540c);
            m8Var.b();
        }
        if (this.f10541d != null) {
            m8Var.a(p);
            m8Var.a(this.f10541d);
            m8Var.b();
        }
        m8Var.a(q);
        m8Var.a(this.f10542e);
        m8Var.b();
        if (this.f10543f != null && f()) {
            m8Var.a(r);
            m8Var.a(this.f10543f);
            m8Var.b();
        }
        if (this.f10544g != null && g()) {
            m8Var.a(s);
            m8Var.a(this.f10544g);
            m8Var.b();
        }
        if (this.f10545h != null && h()) {
            m8Var.a(t);
            m8Var.a(new k8((byte) 11, this.f10545h.size()));
            for (String str : this.f10545h) {
                m8Var.a(str);
            }
            m8Var.e();
            m8Var.b();
        }
        if (this.f10546i != null && i()) {
            m8Var.a(u);
            m8Var.a(this.f10546i);
            m8Var.b();
        }
        if (j()) {
            m8Var.a(v);
            m8Var.a(this.f10547j);
            m8Var.b();
        }
        m8Var.c();
        m8Var.m5854a();
    }

    public void a(boolean z) {
        this.f10548k.set(0, z);
    }

    /* renamed from: a  reason: collision with other method in class */
    public boolean m5816a() {
        return this.f10538a != null;
    }

    /* renamed from: a  reason: collision with other method in class */
    public boolean m5817a(k7 k7Var) {
        if (k7Var == null) {
            return false;
        }
        boolean a2 = m5816a();
        boolean a3 = k7Var.m5816a();
        if ((a2 || a3) && (!a2 || !a3 || !this.f10538a.m5682a(k7Var.f10538a))) {
            return false;
        }
        boolean b2 = m5818b();
        boolean b3 = k7Var.m5818b();
        if ((b2 || b3) && (!b2 || !b3 || !this.f10539b.equals(k7Var.f10539b))) {
            return false;
        }
        boolean c2 = c();
        boolean c3 = k7Var.c();
        if ((c2 || c3) && (!c2 || !c3 || !this.f10540c.equals(k7Var.f10540c))) {
            return false;
        }
        boolean d2 = d();
        boolean d3 = k7Var.d();
        if (((d2 || d3) && (!d2 || !d3 || !this.f10541d.equals(k7Var.f10541d))) || this.f10542e != k7Var.f10542e) {
            return false;
        }
        boolean f2 = f();
        boolean f3 = k7Var.f();
        if ((f2 || f3) && (!f2 || !f3 || !this.f10543f.equals(k7Var.f10543f))) {
            return false;
        }
        boolean g2 = g();
        boolean g3 = k7Var.g();
        if ((g2 || g3) && (!g2 || !g3 || !this.f10544g.equals(k7Var.f10544g))) {
            return false;
        }
        boolean h2 = h();
        boolean h3 = k7Var.h();
        if ((h2 || h3) && (!h2 || !h3 || !this.f10545h.equals(k7Var.f10545h))) {
            return false;
        }
        boolean i2 = i();
        boolean i3 = k7Var.i();
        if ((i2 || i3) && (!i2 || !i3 || !this.f10546i.equals(k7Var.f10546i))) {
            return false;
        }
        boolean j2 = j();
        boolean j3 = k7Var.j();
        if (j2 || j3) {
            return j2 && j3 && this.f10547j == k7Var.f10547j;
        }
        return true;
    }

    public String b() {
        return this.f10546i;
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
                    m5815a();
                    return;
                }
                throw new n8("Required field 'errorCode' was not found in serialized data! Struct: " + toString());
            }
            switch (a2.f10370c) {
                case 2:
                    if (b2 == 12) {
                        this.f10538a = new d7();
                        this.f10538a.b(m8Var);
                        continue;
                        m8Var.g();
                    }
                    break;
                case 3:
                    if (b2 == 11) {
                        this.f10539b = m8Var.m5851a();
                        continue;
                        m8Var.g();
                    }
                    break;
                case 4:
                    if (b2 == 11) {
                        this.f10540c = m8Var.m5851a();
                        continue;
                        m8Var.g();
                    }
                    break;
                case 5:
                    if (b2 == 11) {
                        this.f10541d = m8Var.m5851a();
                        continue;
                        m8Var.g();
                    }
                    break;
                case 7:
                    if (b2 == 10) {
                        this.f10542e = m8Var.m5845a();
                        a(true);
                        continue;
                        m8Var.g();
                    }
                    break;
                case 8:
                    if (b2 == 11) {
                        this.f10543f = m8Var.m5851a();
                        continue;
                        m8Var.g();
                    }
                    break;
                case 9:
                    if (b2 == 11) {
                        this.f10544g = m8Var.m5851a();
                        continue;
                        m8Var.g();
                    }
                    break;
                case 10:
                    if (b2 == 15) {
                        k8 a3 = m8Var.m5847a();
                        this.f10545h = new ArrayList(a3.f10550b);
                        for (int i2 = 0; i2 < a3.f10550b; i2++) {
                            this.f10545h.add(m8Var.m5851a());
                        }
                        m8Var.i();
                        continue;
                        m8Var.g();
                    }
                    break;
                case 12:
                    if (b2 == 11) {
                        this.f10546i = m8Var.m5851a();
                        continue;
                        m8Var.g();
                    }
                    break;
                case 13:
                    if (b2 == 2) {
                        this.f10547j = m8Var.m5855a();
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

    public void b(boolean z) {
        this.f10548k.set(1, z);
    }

    /* renamed from: b  reason: collision with other method in class */
    public boolean m5818b() {
        return this.f10539b != null;
    }

    public boolean c() {
        return this.f10540c != null;
    }

    public boolean d() {
        return this.f10541d != null;
    }

    public boolean e() {
        return this.f10548k.get(0);
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof k7)) {
            return m5817a((k7) obj);
        }
        return false;
    }

    public boolean f() {
        return this.f10543f != null;
    }

    public boolean g() {
        return this.f10544g != null;
    }

    public boolean h() {
        return this.f10545h != null;
    }

    public int hashCode() {
        return 0;
    }

    public boolean i() {
        return this.f10546i != null;
    }

    public boolean j() {
        return this.f10548k.get(1);
    }

    public String toString() {
        boolean z;
        StringBuilder sb = new StringBuilder("XmPushActionCommandResult(");
        if (m5816a()) {
            sb.append("target:");
            d7 d7Var = this.f10538a;
            if (d7Var == null) {
                sb.append("null");
            } else {
                sb.append(d7Var);
            }
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            sb.append(", ");
        }
        sb.append("id:");
        String str = this.f10539b;
        if (str == null) {
            sb.append("null");
        } else {
            sb.append(str);
        }
        sb.append(", ");
        sb.append("appId:");
        String str2 = this.f10540c;
        if (str2 == null) {
            sb.append("null");
        } else {
            sb.append(str2);
        }
        sb.append(", ");
        sb.append("cmdName:");
        String str3 = this.f10541d;
        if (str3 == null) {
            sb.append("null");
        } else {
            sb.append(str3);
        }
        sb.append(", ");
        sb.append("errorCode:");
        sb.append(this.f10542e);
        if (f()) {
            sb.append(", ");
            sb.append("reason:");
            String str4 = this.f10543f;
            if (str4 == null) {
                sb.append("null");
            } else {
                sb.append(str4);
            }
        }
        if (g()) {
            sb.append(", ");
            sb.append("packageName:");
            String str5 = this.f10544g;
            if (str5 == null) {
                sb.append("null");
            } else {
                sb.append(str5);
            }
        }
        if (h()) {
            sb.append(", ");
            sb.append("cmdArgs:");
            List<String> list = this.f10545h;
            if (list == null) {
                sb.append("null");
            } else {
                sb.append(list);
            }
        }
        if (i()) {
            sb.append(", ");
            sb.append("category:");
            String str6 = this.f10546i;
            if (str6 == null) {
                sb.append("null");
            } else {
                sb.append(str6);
            }
        }
        if (j()) {
            sb.append(", ");
            sb.append("response2Client:");
            sb.append(this.f10547j);
        }
        sb.append(")");
        return sb.toString();
    }
}
