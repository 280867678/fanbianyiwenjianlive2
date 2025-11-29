package d.l.c;

import java.io.Serializable;
import java.util.BitSet;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public class s6 implements a8<s6, Object>, Serializable, Cloneable {
    private static final r8 m = new r8("ClientUploadDataItem");
    private static final i8 n = new i8("", (byte) 11, 1);
    private static final i8 o = new i8("", (byte) 11, 2);
    private static final i8 p = new i8("", (byte) 11, 3);
    private static final i8 q = new i8("", (byte) 10, 4);
    private static final i8 r = new i8("", (byte) 10, 5);
    private static final i8 s = new i8("", (byte) 2, 6);
    private static final i8 t = new i8("", (byte) 11, 7);
    private static final i8 u = new i8("", (byte) 11, 8);
    private static final i8 v = new i8("", (byte) 11, 9);
    private static final i8 w = new i8("", (byte) 13, 10);
    private static final i8 x = new i8("", (byte) 11, 11);

    /* renamed from: a  reason: collision with root package name */
    public String f10830a;

    /* renamed from: b  reason: collision with root package name */
    public String f10831b;

    /* renamed from: c  reason: collision with root package name */
    public String f10832c;

    /* renamed from: d  reason: collision with root package name */
    public long f10833d;

    /* renamed from: e  reason: collision with root package name */
    public long f10834e;

    /* renamed from: f  reason: collision with root package name */
    public boolean f10835f;

    /* renamed from: g  reason: collision with root package name */
    public String f10836g;

    /* renamed from: h  reason: collision with root package name */
    public String f10837h;

    /* renamed from: i  reason: collision with root package name */
    public String f10838i;

    /* renamed from: j  reason: collision with root package name */
    public Map<String, String> f10839j;

    /* renamed from: k  reason: collision with root package name */
    public String f10840k;
    private BitSet l = new BitSet(3);

    /* renamed from: a */
    public int compareTo(s6 s6Var) {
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
        if (!s6.class.equals(s6Var.getClass())) {
            return s6.class.getName().compareTo(s6Var.getClass().getName());
        }
        int compareTo = Boolean.valueOf(m5912a()).compareTo(Boolean.valueOf(s6Var.m5912a()));
        if (compareTo != 0) {
            return compareTo;
        }
        if (m5912a() && (a12 = b8.a(this.f10830a, s6Var.f10830a)) != 0) {
            return a12;
        }
        int compareTo2 = Boolean.valueOf(m5914b()).compareTo(Boolean.valueOf(s6Var.m5914b()));
        if (compareTo2 != 0) {
            return compareTo2;
        }
        if (m5914b() && (a11 = b8.a(this.f10831b, s6Var.f10831b)) != 0) {
            return a11;
        }
        int compareTo3 = Boolean.valueOf(m5915c()).compareTo(Boolean.valueOf(s6Var.m5915c()));
        if (compareTo3 != 0) {
            return compareTo3;
        }
        if (m5915c() && (a10 = b8.a(this.f10832c, s6Var.f10832c)) != 0) {
            return a10;
        }
        int compareTo4 = Boolean.valueOf(m5916d()).compareTo(Boolean.valueOf(s6Var.m5916d()));
        if (compareTo4 != 0) {
            return compareTo4;
        }
        if (m5916d() && (a9 = b8.a(this.f10833d, s6Var.f10833d)) != 0) {
            return a9;
        }
        int compareTo5 = Boolean.valueOf(m5917e()).compareTo(Boolean.valueOf(s6Var.m5917e()));
        if (compareTo5 != 0) {
            return compareTo5;
        }
        if (m5917e() && (a8 = b8.a(this.f10834e, s6Var.f10834e)) != 0) {
            return a8;
        }
        int compareTo6 = Boolean.valueOf(f()).compareTo(Boolean.valueOf(s6Var.f()));
        if (compareTo6 != 0) {
            return compareTo6;
        }
        if (f() && (a7 = b8.a(this.f10835f, s6Var.f10835f)) != 0) {
            return a7;
        }
        int compareTo7 = Boolean.valueOf(g()).compareTo(Boolean.valueOf(s6Var.g()));
        if (compareTo7 != 0) {
            return compareTo7;
        }
        if (g() && (a6 = b8.a(this.f10836g, s6Var.f10836g)) != 0) {
            return a6;
        }
        int compareTo8 = Boolean.valueOf(h()).compareTo(Boolean.valueOf(s6Var.h()));
        if (compareTo8 != 0) {
            return compareTo8;
        }
        if (h() && (a5 = b8.a(this.f10837h, s6Var.f10837h)) != 0) {
            return a5;
        }
        int compareTo9 = Boolean.valueOf(i()).compareTo(Boolean.valueOf(s6Var.i()));
        if (compareTo9 != 0) {
            return compareTo9;
        }
        if (i() && (a4 = b8.a(this.f10838i, s6Var.f10838i)) != 0) {
            return a4;
        }
        int compareTo10 = Boolean.valueOf(j()).compareTo(Boolean.valueOf(s6Var.j()));
        if (compareTo10 != 0) {
            return compareTo10;
        }
        if (j() && (a3 = b8.a(this.f10839j, s6Var.f10839j)) != 0) {
            return a3;
        }
        int compareTo11 = Boolean.valueOf(k()).compareTo(Boolean.valueOf(s6Var.k()));
        if (compareTo11 != 0) {
            return compareTo11;
        }
        if (!k() || (a2 = b8.a(this.f10840k, s6Var.f10840k)) == 0) {
            return 0;
        }
        return a2;
    }

    public long a() {
        return this.f10834e;
    }

    public s6 a(long j2) {
        this.f10833d = j2;
        m5911a(true);
        return this;
    }

    public s6 a(String str) {
        this.f10830a = str;
        return this;
    }

    public s6 a(boolean z) {
        this.f10835f = z;
        c(true);
        return this;
    }

    /* renamed from: a  reason: collision with other method in class */
    public String m5909a() {
        return this.f10830a;
    }

    /* renamed from: a  reason: collision with other method in class */
    public void m5910a() {
    }

    @Override // d.l.c.a8
    public void a(m8 m8Var) {
        m5910a();
        m8Var.a(m);
        if (this.f10830a != null && m5912a()) {
            m8Var.a(n);
            m8Var.a(this.f10830a);
            m8Var.b();
        }
        if (this.f10831b != null && m5914b()) {
            m8Var.a(o);
            m8Var.a(this.f10831b);
            m8Var.b();
        }
        if (this.f10832c != null && m5915c()) {
            m8Var.a(p);
            m8Var.a(this.f10832c);
            m8Var.b();
        }
        if (m5916d()) {
            m8Var.a(q);
            m8Var.a(this.f10833d);
            m8Var.b();
        }
        if (m5917e()) {
            m8Var.a(r);
            m8Var.a(this.f10834e);
            m8Var.b();
        }
        if (f()) {
            m8Var.a(s);
            m8Var.a(this.f10835f);
            m8Var.b();
        }
        if (this.f10836g != null && g()) {
            m8Var.a(t);
            m8Var.a(this.f10836g);
            m8Var.b();
        }
        if (this.f10837h != null && h()) {
            m8Var.a(u);
            m8Var.a(this.f10837h);
            m8Var.b();
        }
        if (this.f10838i != null && i()) {
            m8Var.a(v);
            m8Var.a(this.f10838i);
            m8Var.b();
        }
        if (this.f10839j != null && j()) {
            m8Var.a(w);
            m8Var.a(new l8((byte) 11, (byte) 11, this.f10839j.size()));
            for (Map.Entry<String, String> entry : this.f10839j.entrySet()) {
                m8Var.a(entry.getKey());
                m8Var.a(entry.getValue());
            }
            m8Var.d();
            m8Var.b();
        }
        if (this.f10840k != null && k()) {
            m8Var.a(x);
            m8Var.a(this.f10840k);
            m8Var.b();
        }
        m8Var.c();
        m8Var.m5854a();
    }

    /* renamed from: a  reason: collision with other method in class */
    public void m5911a(boolean z) {
        this.l.set(0, z);
    }

    /* renamed from: a  reason: collision with other method in class */
    public boolean m5912a() {
        return this.f10830a != null;
    }

    /* renamed from: a  reason: collision with other method in class */
    public boolean m5913a(s6 s6Var) {
        if (s6Var == null) {
            return false;
        }
        boolean a2 = m5912a();
        boolean a3 = s6Var.m5912a();
        if ((a2 || a3) && (!a2 || !a3 || !this.f10830a.equals(s6Var.f10830a))) {
            return false;
        }
        boolean b2 = m5914b();
        boolean b3 = s6Var.m5914b();
        if ((b2 || b3) && (!b2 || !b3 || !this.f10831b.equals(s6Var.f10831b))) {
            return false;
        }
        boolean c2 = m5915c();
        boolean c3 = s6Var.m5915c();
        if ((c2 || c3) && (!c2 || !c3 || !this.f10832c.equals(s6Var.f10832c))) {
            return false;
        }
        boolean d2 = m5916d();
        boolean d3 = s6Var.m5916d();
        if ((d2 || d3) && (!d2 || !d3 || this.f10833d != s6Var.f10833d)) {
            return false;
        }
        boolean e2 = m5917e();
        boolean e3 = s6Var.m5917e();
        if ((e2 || e3) && (!e2 || !e3 || this.f10834e != s6Var.f10834e)) {
            return false;
        }
        boolean f2 = f();
        boolean f3 = s6Var.f();
        if ((f2 || f3) && (!f2 || !f3 || this.f10835f != s6Var.f10835f)) {
            return false;
        }
        boolean g2 = g();
        boolean g3 = s6Var.g();
        if ((g2 || g3) && (!g2 || !g3 || !this.f10836g.equals(s6Var.f10836g))) {
            return false;
        }
        boolean h2 = h();
        boolean h3 = s6Var.h();
        if ((h2 || h3) && (!h2 || !h3 || !this.f10837h.equals(s6Var.f10837h))) {
            return false;
        }
        boolean i2 = i();
        boolean i3 = s6Var.i();
        if ((i2 || i3) && (!i2 || !i3 || !this.f10838i.equals(s6Var.f10838i))) {
            return false;
        }
        boolean j2 = j();
        boolean j3 = s6Var.j();
        if ((j2 || j3) && (!j2 || !j3 || !this.f10839j.equals(s6Var.f10839j))) {
            return false;
        }
        boolean k2 = k();
        boolean k3 = s6Var.k();
        if (k2 || k3) {
            return k2 && k3 && this.f10840k.equals(s6Var.f10840k);
        }
        return true;
    }

    public s6 b(long j2) {
        this.f10834e = j2;
        b(true);
        return this;
    }

    public s6 b(String str) {
        this.f10831b = str;
        return this;
    }

    public String b() {
        return this.f10832c;
    }

    @Override // d.l.c.a8
    public void b(m8 m8Var) {
        m8Var.m5850a();
        while (true) {
            i8 a2 = m8Var.m5846a();
            byte b2 = a2.f10369b;
            if (b2 == 0) {
                m8Var.f();
                m5910a();
                return;
            }
            switch (a2.f10370c) {
                case 1:
                    if (b2 == 11) {
                        this.f10830a = m8Var.m5851a();
                        continue;
                        m8Var.g();
                    }
                    break;
                case 2:
                    if (b2 == 11) {
                        this.f10831b = m8Var.m5851a();
                        continue;
                        m8Var.g();
                    }
                    break;
                case 3:
                    if (b2 == 11) {
                        this.f10832c = m8Var.m5851a();
                        continue;
                        m8Var.g();
                    }
                    break;
                case 4:
                    if (b2 == 10) {
                        this.f10833d = m8Var.m5845a();
                        m5911a(true);
                        continue;
                        m8Var.g();
                    }
                    break;
                case 5:
                    if (b2 == 10) {
                        this.f10834e = m8Var.m5845a();
                        b(true);
                        continue;
                        m8Var.g();
                    }
                    break;
                case 6:
                    if (b2 == 2) {
                        this.f10835f = m8Var.m5855a();
                        c(true);
                        continue;
                        m8Var.g();
                    }
                    break;
                case 7:
                    if (b2 == 11) {
                        this.f10836g = m8Var.m5851a();
                        continue;
                        m8Var.g();
                    }
                    break;
                case 8:
                    if (b2 == 11) {
                        this.f10837h = m8Var.m5851a();
                        continue;
                        m8Var.g();
                    }
                    break;
                case 9:
                    if (b2 == 11) {
                        this.f10838i = m8Var.m5851a();
                        continue;
                        m8Var.g();
                    }
                    break;
                case 10:
                    if (b2 == 13) {
                        l8 a3 = m8Var.m5848a();
                        this.f10839j = new HashMap(a3.f10583c * 2);
                        for (int i2 = 0; i2 < a3.f10583c; i2++) {
                            this.f10839j.put(m8Var.m5851a(), m8Var.m5851a());
                        }
                        m8Var.h();
                        continue;
                        m8Var.g();
                    }
                    break;
                case 11:
                    if (b2 == 11) {
                        this.f10840k = m8Var.m5851a();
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
        this.l.set(1, z);
    }

    /* renamed from: b  reason: collision with other method in class */
    public boolean m5914b() {
        return this.f10831b != null;
    }

    public s6 c(String str) {
        this.f10832c = str;
        return this;
    }

    public String c() {
        return this.f10837h;
    }

    public void c(boolean z) {
        this.l.set(2, z);
    }

    /* renamed from: c  reason: collision with other method in class */
    public boolean m5915c() {
        return this.f10832c != null;
    }

    public s6 d(String str) {
        this.f10836g = str;
        return this;
    }

    public String d() {
        return this.f10838i;
    }

    /* renamed from: d  reason: collision with other method in class */
    public boolean m5916d() {
        return this.l.get(0);
    }

    public s6 e(String str) {
        this.f10837h = str;
        return this;
    }

    public String e() {
        return this.f10840k;
    }

    /* renamed from: e  reason: collision with other method in class */
    public boolean m5917e() {
        return this.l.get(1);
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof s6)) {
            return m5913a((s6) obj);
        }
        return false;
    }

    public s6 f(String str) {
        this.f10838i = str;
        return this;
    }

    public boolean f() {
        return this.l.get(2);
    }

    public s6 g(String str) {
        this.f10840k = str;
        return this;
    }

    public boolean g() {
        return this.f10836g != null;
    }

    public boolean h() {
        return this.f10837h != null;
    }

    public int hashCode() {
        return 0;
    }

    public boolean i() {
        return this.f10838i != null;
    }

    public boolean j() {
        return this.f10839j != null;
    }

    public boolean k() {
        return this.f10840k != null;
    }

    public String toString() {
        boolean z;
        StringBuilder sb = new StringBuilder("ClientUploadDataItem(");
        if (m5912a()) {
            sb.append("channel:");
            String str = this.f10830a;
            if (str == null) {
                sb.append("null");
            } else {
                sb.append(str);
            }
            z = false;
        } else {
            z = true;
        }
        if (m5914b()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append("data:");
            String str2 = this.f10831b;
            if (str2 == null) {
                sb.append("null");
            } else {
                sb.append(str2);
            }
            z = false;
        }
        if (m5915c()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append("name:");
            String str3 = this.f10832c;
            if (str3 == null) {
                sb.append("null");
            } else {
                sb.append(str3);
            }
            z = false;
        }
        if (m5916d()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append("counter:");
            sb.append(this.f10833d);
            z = false;
        }
        if (m5917e()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append("timestamp:");
            sb.append(this.f10834e);
            z = false;
        }
        if (f()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append("fromSdk:");
            sb.append(this.f10835f);
            z = false;
        }
        if (g()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append("category:");
            String str4 = this.f10836g;
            if (str4 == null) {
                sb.append("null");
            } else {
                sb.append(str4);
            }
            z = false;
        }
        if (h()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append("sourcePackage:");
            String str5 = this.f10837h;
            if (str5 == null) {
                sb.append("null");
            } else {
                sb.append(str5);
            }
            z = false;
        }
        if (i()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append("id:");
            String str6 = this.f10838i;
            if (str6 == null) {
                sb.append("null");
            } else {
                sb.append(str6);
            }
            z = false;
        }
        if (j()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append("extra:");
            Map<String, String> map = this.f10839j;
            if (map == null) {
                sb.append("null");
            } else {
                sb.append(map);
            }
            z = false;
        }
        if (k()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append("pkgName:");
            String str7 = this.f10840k;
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
