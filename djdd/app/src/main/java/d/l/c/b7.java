package d.l.c;

import java.io.Serializable;
import java.util.BitSet;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public class b7 implements a8<b7, Object>, Serializable, Cloneable {

    /* renamed from: a  reason: collision with root package name */
    public String f10087a;

    /* renamed from: b  reason: collision with root package name */
    public long f10088b;

    /* renamed from: c  reason: collision with root package name */
    public String f10089c;

    /* renamed from: d  reason: collision with root package name */
    public String f10090d;

    /* renamed from: e  reason: collision with root package name */
    public String f10091e;

    /* renamed from: f  reason: collision with root package name */
    public int f10092f;

    /* renamed from: g  reason: collision with root package name */
    public String f10093g;

    /* renamed from: h  reason: collision with root package name */
    public int f10094h;

    /* renamed from: i  reason: collision with root package name */
    public int f10095i;

    /* renamed from: j  reason: collision with root package name */
    public Map<String, String> f10096j;

    /* renamed from: k  reason: collision with root package name */
    public Map<String, String> f10097k;
    public boolean l;
    public Map<String, String> m;
    private BitSet n;
    private static final r8 o = new r8("PushMetaInfo");
    private static final i8 p = new i8("", (byte) 11, 1);
    private static final i8 q = new i8("", (byte) 10, 2);
    private static final i8 r = new i8("", (byte) 11, 3);
    private static final i8 s = new i8("", (byte) 11, 4);
    private static final i8 t = new i8("", (byte) 11, 5);
    private static final i8 u = new i8("", (byte) 8, 6);
    private static final i8 v = new i8("", (byte) 11, 7);
    private static final i8 w = new i8("", (byte) 8, 8);
    private static final i8 x = new i8("", (byte) 8, 9);
    private static final i8 y = new i8("", (byte) 13, 10);
    private static final i8 z = new i8("", (byte) 13, 11);
    private static final i8 A = new i8("", (byte) 2, 12);
    private static final i8 B = new i8("", (byte) 13, 13);

    public b7() {
        this.n = new BitSet(5);
        this.l = false;
    }

    public b7(b7 b7Var) {
        this.n = new BitSet(5);
        this.n.clear();
        this.n.or(b7Var.n);
        if (b7Var.m5643a()) {
            this.f10087a = b7Var.f10087a;
        }
        this.f10088b = b7Var.f10088b;
        if (b7Var.m5649c()) {
            this.f10089c = b7Var.f10089c;
        }
        if (b7Var.m5650d()) {
            this.f10090d = b7Var.f10090d;
        }
        if (b7Var.e()) {
            this.f10091e = b7Var.f10091e;
        }
        this.f10092f = b7Var.f10092f;
        if (b7Var.g()) {
            this.f10093g = b7Var.f10093g;
        }
        this.f10094h = b7Var.f10094h;
        this.f10095i = b7Var.f10095i;
        if (b7Var.j()) {
            HashMap hashMap = new HashMap();
            for (Map.Entry<String, String> entry : b7Var.f10096j.entrySet()) {
                hashMap.put(entry.getKey(), entry.getValue());
            }
            this.f10096j = hashMap;
        }
        if (b7Var.k()) {
            HashMap hashMap2 = new HashMap();
            for (Map.Entry<String, String> entry2 : b7Var.f10097k.entrySet()) {
                hashMap2.put(entry2.getKey(), entry2.getValue());
            }
            this.f10097k = hashMap2;
        }
        this.l = b7Var.l;
        if (b7Var.n()) {
            HashMap hashMap3 = new HashMap();
            for (Map.Entry<String, String> entry3 : b7Var.m.entrySet()) {
                hashMap3.put(entry3.getKey(), entry3.getValue());
            }
            this.m = hashMap3;
        }
    }

    public int a() {
        return this.f10092f;
    }

    /* renamed from: a */
    public int compareTo(b7 b7Var) {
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
        if (!b7.class.equals(b7Var.getClass())) {
            return b7.class.getName().compareTo(b7Var.getClass().getName());
        }
        int compareTo = Boolean.valueOf(m5643a()).compareTo(Boolean.valueOf(b7Var.m5643a()));
        if (compareTo != 0) {
            return compareTo;
        }
        if (m5643a() && (a14 = b8.a(this.f10087a, b7Var.f10087a)) != 0) {
            return a14;
        }
        int compareTo2 = Boolean.valueOf(m5647b()).compareTo(Boolean.valueOf(b7Var.m5647b()));
        if (compareTo2 != 0) {
            return compareTo2;
        }
        if (m5647b() && (a13 = b8.a(this.f10088b, b7Var.f10088b)) != 0) {
            return a13;
        }
        int compareTo3 = Boolean.valueOf(m5649c()).compareTo(Boolean.valueOf(b7Var.m5649c()));
        if (compareTo3 != 0) {
            return compareTo3;
        }
        if (m5649c() && (a12 = b8.a(this.f10089c, b7Var.f10089c)) != 0) {
            return a12;
        }
        int compareTo4 = Boolean.valueOf(m5650d()).compareTo(Boolean.valueOf(b7Var.m5650d()));
        if (compareTo4 != 0) {
            return compareTo4;
        }
        if (m5650d() && (a11 = b8.a(this.f10090d, b7Var.f10090d)) != 0) {
            return a11;
        }
        int compareTo5 = Boolean.valueOf(e()).compareTo(Boolean.valueOf(b7Var.e()));
        if (compareTo5 != 0) {
            return compareTo5;
        }
        if (e() && (a10 = b8.a(this.f10091e, b7Var.f10091e)) != 0) {
            return a10;
        }
        int compareTo6 = Boolean.valueOf(f()).compareTo(Boolean.valueOf(b7Var.f()));
        if (compareTo6 != 0) {
            return compareTo6;
        }
        if (f() && (a9 = b8.a(this.f10092f, b7Var.f10092f)) != 0) {
            return a9;
        }
        int compareTo7 = Boolean.valueOf(g()).compareTo(Boolean.valueOf(b7Var.g()));
        if (compareTo7 != 0) {
            return compareTo7;
        }
        if (g() && (a8 = b8.a(this.f10093g, b7Var.f10093g)) != 0) {
            return a8;
        }
        int compareTo8 = Boolean.valueOf(h()).compareTo(Boolean.valueOf(b7Var.h()));
        if (compareTo8 != 0) {
            return compareTo8;
        }
        if (h() && (a7 = b8.a(this.f10094h, b7Var.f10094h)) != 0) {
            return a7;
        }
        int compareTo9 = Boolean.valueOf(i()).compareTo(Boolean.valueOf(b7Var.i()));
        if (compareTo9 != 0) {
            return compareTo9;
        }
        if (i() && (a6 = b8.a(this.f10095i, b7Var.f10095i)) != 0) {
            return a6;
        }
        int compareTo10 = Boolean.valueOf(j()).compareTo(Boolean.valueOf(b7Var.j()));
        if (compareTo10 != 0) {
            return compareTo10;
        }
        if (j() && (a5 = b8.a(this.f10096j, b7Var.f10096j)) != 0) {
            return a5;
        }
        int compareTo11 = Boolean.valueOf(k()).compareTo(Boolean.valueOf(b7Var.k()));
        if (compareTo11 != 0) {
            return compareTo11;
        }
        if (k() && (a4 = b8.a(this.f10097k, b7Var.f10097k)) != 0) {
            return a4;
        }
        int compareTo12 = Boolean.valueOf(m()).compareTo(Boolean.valueOf(b7Var.m()));
        if (compareTo12 != 0) {
            return compareTo12;
        }
        if (m() && (a3 = b8.a(this.l, b7Var.l)) != 0) {
            return a3;
        }
        int compareTo13 = Boolean.valueOf(n()).compareTo(Boolean.valueOf(b7Var.n()));
        if (compareTo13 != 0) {
            return compareTo13;
        }
        if (!n() || (a2 = b8.a(this.m, b7Var.m)) == 0) {
            return 0;
        }
        return a2;
    }

    /* renamed from: a  reason: collision with other method in class */
    public long m5638a() {
        return this.f10088b;
    }

    /* renamed from: a  reason: collision with other method in class */
    public b7 m5639a() {
        return new b7(this);
    }

    public b7 a(int i2) {
        this.f10092f = i2;
        b(true);
        return this;
    }

    public b7 a(String str) {
        this.f10087a = str;
        return this;
    }

    public b7 a(Map<String, String> map) {
        this.f10096j = map;
        return this;
    }

    /* renamed from: a  reason: collision with other method in class */
    public String m5640a() {
        return this.f10087a;
    }

    /* renamed from: a  reason: collision with other method in class */
    public Map<String, String> m5641a() {
        return this.f10096j;
    }

    /* renamed from: a  reason: collision with other method in class */
    public void m5642a() {
        if (this.f10087a == null) {
            throw new n8("Required field 'id' was not present! Struct: " + toString());
        }
    }

    @Override // d.l.c.a8
    public void a(m8 m8Var) {
        m5642a();
        m8Var.a(o);
        if (this.f10087a != null) {
            m8Var.a(p);
            m8Var.a(this.f10087a);
            m8Var.b();
        }
        m8Var.a(q);
        m8Var.a(this.f10088b);
        m8Var.b();
        if (this.f10089c != null && m5649c()) {
            m8Var.a(r);
            m8Var.a(this.f10089c);
            m8Var.b();
        }
        if (this.f10090d != null && m5650d()) {
            m8Var.a(s);
            m8Var.a(this.f10090d);
            m8Var.b();
        }
        if (this.f10091e != null && e()) {
            m8Var.a(t);
            m8Var.a(this.f10091e);
            m8Var.b();
        }
        if (f()) {
            m8Var.a(u);
            m8Var.mo5728a(this.f10092f);
            m8Var.b();
        }
        if (this.f10093g != null && g()) {
            m8Var.a(v);
            m8Var.a(this.f10093g);
            m8Var.b();
        }
        if (h()) {
            m8Var.a(w);
            m8Var.mo5728a(this.f10094h);
            m8Var.b();
        }
        if (i()) {
            m8Var.a(x);
            m8Var.mo5728a(this.f10095i);
            m8Var.b();
        }
        if (this.f10096j != null && j()) {
            m8Var.a(y);
            m8Var.a(new l8((byte) 11, (byte) 11, this.f10096j.size()));
            for (Map.Entry<String, String> entry : this.f10096j.entrySet()) {
                m8Var.a(entry.getKey());
                m8Var.a(entry.getValue());
            }
            m8Var.d();
            m8Var.b();
        }
        if (this.f10097k != null && k()) {
            m8Var.a(z);
            m8Var.a(new l8((byte) 11, (byte) 11, this.f10097k.size()));
            for (Map.Entry<String, String> entry2 : this.f10097k.entrySet()) {
                m8Var.a(entry2.getKey());
                m8Var.a(entry2.getValue());
            }
            m8Var.d();
            m8Var.b();
        }
        if (m()) {
            m8Var.a(A);
            m8Var.a(this.l);
            m8Var.b();
        }
        if (this.m != null && n()) {
            m8Var.a(B);
            m8Var.a(new l8((byte) 11, (byte) 11, this.m.size()));
            for (Map.Entry<String, String> entry3 : this.m.entrySet()) {
                m8Var.a(entry3.getKey());
                m8Var.a(entry3.getValue());
            }
            m8Var.d();
            m8Var.b();
        }
        m8Var.c();
        m8Var.m5854a();
    }

    public void a(String str, String str2) {
        if (this.f10096j == null) {
            this.f10096j = new HashMap();
        }
        this.f10096j.put(str, str2);
    }

    public void a(boolean z2) {
        this.n.set(0, z2);
    }

    /* renamed from: a  reason: collision with other method in class */
    public boolean m5643a() {
        return this.f10087a != null;
    }

    /* renamed from: a  reason: collision with other method in class */
    public boolean m5644a(b7 b7Var) {
        if (b7Var == null) {
            return false;
        }
        boolean a2 = m5643a();
        boolean a3 = b7Var.m5643a();
        if (((a2 || a3) && (!a2 || !a3 || !this.f10087a.equals(b7Var.f10087a))) || this.f10088b != b7Var.f10088b) {
            return false;
        }
        boolean c2 = m5649c();
        boolean c3 = b7Var.m5649c();
        if ((c2 || c3) && (!c2 || !c3 || !this.f10089c.equals(b7Var.f10089c))) {
            return false;
        }
        boolean d2 = m5650d();
        boolean d3 = b7Var.m5650d();
        if ((d2 || d3) && (!d2 || !d3 || !this.f10090d.equals(b7Var.f10090d))) {
            return false;
        }
        boolean e2 = e();
        boolean e3 = b7Var.e();
        if ((e2 || e3) && (!e2 || !e3 || !this.f10091e.equals(b7Var.f10091e))) {
            return false;
        }
        boolean f2 = f();
        boolean f3 = b7Var.f();
        if ((f2 || f3) && (!f2 || !f3 || this.f10092f != b7Var.f10092f)) {
            return false;
        }
        boolean g2 = g();
        boolean g3 = b7Var.g();
        if ((g2 || g3) && (!g2 || !g3 || !this.f10093g.equals(b7Var.f10093g))) {
            return false;
        }
        boolean h2 = h();
        boolean h3 = b7Var.h();
        if ((h2 || h3) && (!h2 || !h3 || this.f10094h != b7Var.f10094h)) {
            return false;
        }
        boolean i2 = i();
        boolean i3 = b7Var.i();
        if ((i2 || i3) && (!i2 || !i3 || this.f10095i != b7Var.f10095i)) {
            return false;
        }
        boolean j2 = j();
        boolean j3 = b7Var.j();
        if ((j2 || j3) && (!j2 || !j3 || !this.f10096j.equals(b7Var.f10096j))) {
            return false;
        }
        boolean k2 = k();
        boolean k3 = b7Var.k();
        if ((k2 || k3) && (!k2 || !k3 || !this.f10097k.equals(b7Var.f10097k))) {
            return false;
        }
        boolean m = m();
        boolean m2 = b7Var.m();
        if ((m || m2) && (!m || !m2 || this.l != b7Var.l)) {
            return false;
        }
        boolean n = n();
        boolean n2 = b7Var.n();
        if (n || n2) {
            return n && n2 && this.m.equals(b7Var.m);
        }
        return true;
    }

    public int b() {
        return this.f10094h;
    }

    public b7 b(int i2) {
        this.f10094h = i2;
        c(true);
        return this;
    }

    public b7 b(String str) {
        this.f10089c = str;
        return this;
    }

    /* renamed from: b  reason: collision with other method in class */
    public String m5645b() {
        return this.f10089c;
    }

    /* renamed from: b  reason: collision with other method in class */
    public Map<String, String> m5646b() {
        return this.f10097k;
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
                if (m5647b()) {
                    m5642a();
                    return;
                }
                throw new n8("Required field 'messageTs' was not found in serialized data! Struct: " + toString());
            }
            int i2 = 0;
            switch (a2.f10370c) {
                case 1:
                    if (b2 == 11) {
                        this.f10087a = m8Var.m5851a();
                        break;
                    }
                    p8.a(m8Var, b2);
                    break;
                case 2:
                    if (b2 == 10) {
                        this.f10088b = m8Var.m5845a();
                        a(true);
                        break;
                    }
                    p8.a(m8Var, b2);
                    break;
                case 3:
                    if (b2 == 11) {
                        this.f10089c = m8Var.m5851a();
                        break;
                    }
                    p8.a(m8Var, b2);
                    break;
                case 4:
                    if (b2 == 11) {
                        this.f10090d = m8Var.m5851a();
                        break;
                    }
                    p8.a(m8Var, b2);
                    break;
                case 5:
                    if (b2 == 11) {
                        this.f10091e = m8Var.m5851a();
                        break;
                    }
                    p8.a(m8Var, b2);
                    break;
                case 6:
                    if (b2 == 8) {
                        this.f10092f = m8Var.m5844a();
                        b(true);
                        break;
                    }
                    p8.a(m8Var, b2);
                    break;
                case 7:
                    if (b2 == 11) {
                        this.f10093g = m8Var.m5851a();
                        break;
                    }
                    p8.a(m8Var, b2);
                    break;
                case 8:
                    if (b2 == 8) {
                        this.f10094h = m8Var.m5844a();
                        c(true);
                        break;
                    }
                    p8.a(m8Var, b2);
                    break;
                case 9:
                    if (b2 == 8) {
                        this.f10095i = m8Var.m5844a();
                        d(true);
                        break;
                    }
                    p8.a(m8Var, b2);
                    break;
                case 10:
                    if (b2 == 13) {
                        l8 a3 = m8Var.m5848a();
                        this.f10096j = new HashMap(a3.f10583c * 2);
                        while (i2 < a3.f10583c) {
                            this.f10096j.put(m8Var.m5851a(), m8Var.m5851a());
                            i2++;
                        }
                        m8Var.h();
                        break;
                    }
                    p8.a(m8Var, b2);
                    break;
                case 11:
                    if (b2 == 13) {
                        l8 a4 = m8Var.m5848a();
                        this.f10097k = new HashMap(a4.f10583c * 2);
                        while (i2 < a4.f10583c) {
                            this.f10097k.put(m8Var.m5851a(), m8Var.m5851a());
                            i2++;
                        }
                        m8Var.h();
                        break;
                    }
                    p8.a(m8Var, b2);
                    break;
                case 12:
                    if (b2 == 2) {
                        this.l = m8Var.m5855a();
                        e(true);
                        break;
                    }
                    p8.a(m8Var, b2);
                    break;
                case 13:
                    if (b2 == 13) {
                        l8 a5 = m8Var.m5848a();
                        this.m = new HashMap(a5.f10583c * 2);
                        while (i2 < a5.f10583c) {
                            this.m.put(m8Var.m5851a(), m8Var.m5851a());
                            i2++;
                        }
                        m8Var.h();
                        break;
                    }
                    p8.a(m8Var, b2);
                    break;
                default:
                    p8.a(m8Var, b2);
                    break;
            }
            m8Var.g();
        }
    }

    public void b(String str, String str2) {
        if (this.f10097k == null) {
            this.f10097k = new HashMap();
        }
        this.f10097k.put(str, str2);
    }

    public void b(boolean z2) {
        this.n.set(1, z2);
    }

    /* renamed from: b  reason: collision with other method in class */
    public boolean m5647b() {
        return this.n.get(0);
    }

    public int c() {
        return this.f10095i;
    }

    public b7 c(int i2) {
        this.f10095i = i2;
        d(true);
        return this;
    }

    public b7 c(String str) {
        this.f10090d = str;
        return this;
    }

    /* renamed from: c  reason: collision with other method in class */
    public String m5648c() {
        return this.f10090d;
    }

    public void c(boolean z2) {
        this.n.set(2, z2);
    }

    /* renamed from: c  reason: collision with other method in class */
    public boolean m5649c() {
        return this.f10089c != null;
    }

    public b7 d(String str) {
        this.f10091e = str;
        return this;
    }

    public String d() {
        return this.f10091e;
    }

    public void d(boolean z2) {
        this.n.set(3, z2);
    }

    /* renamed from: d  reason: collision with other method in class */
    public boolean m5650d() {
        return this.f10090d != null;
    }

    public void e(boolean z2) {
        this.n.set(4, z2);
    }

    public boolean e() {
        return this.f10091e != null;
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof b7)) {
            return m5644a((b7) obj);
        }
        return false;
    }

    public boolean f() {
        return this.n.get(1);
    }

    public boolean g() {
        return this.f10093g != null;
    }

    public boolean h() {
        return this.n.get(2);
    }

    public int hashCode() {
        return 0;
    }

    public boolean i() {
        return this.n.get(3);
    }

    public boolean j() {
        return this.f10096j != null;
    }

    public boolean k() {
        return this.f10097k != null;
    }

    public boolean l() {
        return this.l;
    }

    public boolean m() {
        return this.n.get(4);
    }

    public boolean n() {
        return this.m != null;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("PushMetaInfo(");
        sb.append("id:");
        String str = this.f10087a;
        if (str == null) {
            sb.append("null");
        } else {
            sb.append(str);
        }
        sb.append(", ");
        sb.append("messageTs:");
        sb.append(this.f10088b);
        if (m5649c()) {
            sb.append(", ");
            sb.append("topic:");
            String str2 = this.f10089c;
            if (str2 == null) {
                sb.append("null");
            } else {
                sb.append(str2);
            }
        }
        if (m5650d()) {
            sb.append(", ");
            sb.append("title:");
            String str3 = this.f10090d;
            if (str3 == null) {
                sb.append("null");
            } else {
                sb.append(str3);
            }
        }
        if (e()) {
            sb.append(", ");
            sb.append("description:");
            String str4 = this.f10091e;
            if (str4 == null) {
                sb.append("null");
            } else {
                sb.append(str4);
            }
        }
        if (f()) {
            sb.append(", ");
            sb.append("notifyType:");
            sb.append(this.f10092f);
        }
        if (g()) {
            sb.append(", ");
            sb.append("url:");
            String str5 = this.f10093g;
            if (str5 == null) {
                sb.append("null");
            } else {
                sb.append(str5);
            }
        }
        if (h()) {
            sb.append(", ");
            sb.append("passThrough:");
            sb.append(this.f10094h);
        }
        if (i()) {
            sb.append(", ");
            sb.append("notifyId:");
            sb.append(this.f10095i);
        }
        if (j()) {
            sb.append(", ");
            sb.append("extra:");
            Map<String, String> map = this.f10096j;
            if (map == null) {
                sb.append("null");
            } else {
                sb.append(map);
            }
        }
        if (k()) {
            sb.append(", ");
            sb.append("internal:");
            Map<String, String> map2 = this.f10097k;
            if (map2 == null) {
                sb.append("null");
            } else {
                sb.append(map2);
            }
        }
        if (m()) {
            sb.append(", ");
            sb.append("ignoreRegInfo:");
            sb.append(this.l);
        }
        if (n()) {
            sb.append(", ");
            sb.append("apsProperFields:");
            Map<String, String> map3 = this.m;
            if (map3 == null) {
                sb.append("null");
            } else {
                sb.append(map3);
            }
        }
        sb.append(")");
        return sb.toString();
    }
}
