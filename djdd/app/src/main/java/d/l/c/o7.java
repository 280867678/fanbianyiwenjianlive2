package d.l.c;

import java.io.Serializable;
import java.nio.ByteBuffer;
import java.util.BitSet;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public class o7 implements a8<o7, Object>, Serializable, Cloneable {

    /* renamed from: a  reason: collision with root package name */
    public String f10709a;

    /* renamed from: b  reason: collision with root package name */
    public d7 f10710b;

    /* renamed from: c  reason: collision with root package name */
    public String f10711c;

    /* renamed from: d  reason: collision with root package name */
    public String f10712d;

    /* renamed from: e  reason: collision with root package name */
    public String f10713e;

    /* renamed from: f  reason: collision with root package name */
    public boolean f10714f;

    /* renamed from: g  reason: collision with root package name */
    public String f10715g;

    /* renamed from: h  reason: collision with root package name */
    public Map<String, String> f10716h;

    /* renamed from: i  reason: collision with root package name */
    public String f10717i;

    /* renamed from: j  reason: collision with root package name */
    public String f10718j;

    /* renamed from: k  reason: collision with root package name */
    public String f10719k;
    public String l;
    public ByteBuffer m;
    public long n;
    public boolean o;
    private BitSet p;
    private static final r8 q = new r8("XmPushActionNotification");
    private static final i8 r = new i8("", (byte) 11, 1);
    private static final i8 s = new i8("", (byte) 12, 2);
    private static final i8 t = new i8("", (byte) 11, 3);
    private static final i8 u = new i8("", (byte) 11, 4);
    private static final i8 v = new i8("", (byte) 11, 5);
    private static final i8 w = new i8("", (byte) 2, 6);
    private static final i8 x = new i8("", (byte) 11, 7);
    private static final i8 y = new i8("", (byte) 13, 8);
    private static final i8 z = new i8("", (byte) 11, 9);
    private static final i8 A = new i8("", (byte) 11, 10);
    private static final i8 B = new i8("", (byte) 11, 12);
    private static final i8 C = new i8("", (byte) 11, 13);
    private static final i8 D = new i8("", (byte) 11, 14);
    private static final i8 E = new i8("", (byte) 10, 15);
    private static final i8 F = new i8("", (byte) 2, 20);

    public o7() {
        this.p = new BitSet(3);
        this.f10714f = true;
        this.o = false;
    }

    public o7(String str, boolean z2) {
        this();
        this.f10711c = str;
        this.f10714f = z2;
        m5865a(true);
    }

    /* renamed from: a */
    public int compareTo(o7 o7Var) {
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
        int a15;
        int a16;
        if (!o7.class.equals(o7Var.getClass())) {
            return o7.class.getName().compareTo(o7Var.getClass().getName());
        }
        int compareTo = Boolean.valueOf(m5866a()).compareTo(Boolean.valueOf(o7Var.m5866a()));
        if (compareTo != 0) {
            return compareTo;
        }
        if (m5866a() && (a16 = b8.a(this.f10709a, o7Var.f10709a)) != 0) {
            return a16;
        }
        int compareTo2 = Boolean.valueOf(m5869b()).compareTo(Boolean.valueOf(o7Var.m5869b()));
        if (compareTo2 != 0) {
            return compareTo2;
        }
        if (m5869b() && (a15 = b8.a(this.f10710b, o7Var.f10710b)) != 0) {
            return a15;
        }
        int compareTo3 = Boolean.valueOf(m5870c()).compareTo(Boolean.valueOf(o7Var.m5870c()));
        if (compareTo3 != 0) {
            return compareTo3;
        }
        if (m5870c() && (a14 = b8.a(this.f10711c, o7Var.f10711c)) != 0) {
            return a14;
        }
        int compareTo4 = Boolean.valueOf(d()).compareTo(Boolean.valueOf(o7Var.d()));
        if (compareTo4 != 0) {
            return compareTo4;
        }
        if (d() && (a13 = b8.a(this.f10712d, o7Var.f10712d)) != 0) {
            return a13;
        }
        int compareTo5 = Boolean.valueOf(e()).compareTo(Boolean.valueOf(o7Var.e()));
        if (compareTo5 != 0) {
            return compareTo5;
        }
        if (e() && (a12 = b8.a(this.f10713e, o7Var.f10713e)) != 0) {
            return a12;
        }
        int compareTo6 = Boolean.valueOf(f()).compareTo(Boolean.valueOf(o7Var.f()));
        if (compareTo6 != 0) {
            return compareTo6;
        }
        if (f() && (a11 = b8.a(this.f10714f, o7Var.f10714f)) != 0) {
            return a11;
        }
        int compareTo7 = Boolean.valueOf(g()).compareTo(Boolean.valueOf(o7Var.g()));
        if (compareTo7 != 0) {
            return compareTo7;
        }
        if (g() && (a10 = b8.a(this.f10715g, o7Var.f10715g)) != 0) {
            return a10;
        }
        int compareTo8 = Boolean.valueOf(h()).compareTo(Boolean.valueOf(o7Var.h()));
        if (compareTo8 != 0) {
            return compareTo8;
        }
        if (h() && (a9 = b8.a(this.f10716h, o7Var.f10716h)) != 0) {
            return a9;
        }
        int compareTo9 = Boolean.valueOf(i()).compareTo(Boolean.valueOf(o7Var.i()));
        if (compareTo9 != 0) {
            return compareTo9;
        }
        if (i() && (a8 = b8.a(this.f10717i, o7Var.f10717i)) != 0) {
            return a8;
        }
        int compareTo10 = Boolean.valueOf(j()).compareTo(Boolean.valueOf(o7Var.j()));
        if (compareTo10 != 0) {
            return compareTo10;
        }
        if (j() && (a7 = b8.a(this.f10718j, o7Var.f10718j)) != 0) {
            return a7;
        }
        int compareTo11 = Boolean.valueOf(k()).compareTo(Boolean.valueOf(o7Var.k()));
        if (compareTo11 != 0) {
            return compareTo11;
        }
        if (k() && (a6 = b8.a(this.f10719k, o7Var.f10719k)) != 0) {
            return a6;
        }
        int compareTo12 = Boolean.valueOf(l()).compareTo(Boolean.valueOf(o7Var.l()));
        if (compareTo12 != 0) {
            return compareTo12;
        }
        if (l() && (a5 = b8.a(this.l, o7Var.l)) != 0) {
            return a5;
        }
        int compareTo13 = Boolean.valueOf(m()).compareTo(Boolean.valueOf(o7Var.m()));
        if (compareTo13 != 0) {
            return compareTo13;
        }
        if (m() && (a4 = b8.a(this.m, o7Var.m)) != 0) {
            return a4;
        }
        int compareTo14 = Boolean.valueOf(n()).compareTo(Boolean.valueOf(o7Var.n()));
        if (compareTo14 != 0) {
            return compareTo14;
        }
        if (n() && (a3 = b8.a(this.n, o7Var.n)) != 0) {
            return a3;
        }
        int compareTo15 = Boolean.valueOf(o()).compareTo(Boolean.valueOf(o7Var.o()));
        if (compareTo15 != 0) {
            return compareTo15;
        }
        if (!o() || (a2 = b8.a(this.o, o7Var.o)) == 0) {
            return 0;
        }
        return a2;
    }

    public o7 a(String str) {
        this.f10711c = str;
        return this;
    }

    public o7 a(ByteBuffer byteBuffer) {
        this.m = byteBuffer;
        return this;
    }

    public o7 a(Map<String, String> map) {
        this.f10716h = map;
        return this;
    }

    public o7 a(boolean z2) {
        this.f10714f = z2;
        m5865a(true);
        return this;
    }

    public o7 a(byte[] bArr) {
        a(ByteBuffer.wrap(bArr));
        return this;
    }

    public String a() {
        return this.f10711c;
    }

    /* renamed from: a  reason: collision with other method in class */
    public Map<String, String> m5863a() {
        return this.f10716h;
    }

    /* renamed from: a  reason: collision with other method in class */
    public void m5864a() {
        if (this.f10711c == null) {
            throw new n8("Required field 'id' was not present! Struct: " + toString());
        }
    }

    @Override // d.l.c.a8
    public void a(m8 m8Var) {
        m5864a();
        m8Var.a(q);
        if (this.f10709a != null && m5866a()) {
            m8Var.a(r);
            m8Var.a(this.f10709a);
            m8Var.b();
        }
        if (this.f10710b != null && m5869b()) {
            m8Var.a(s);
            this.f10710b.a(m8Var);
            m8Var.b();
        }
        if (this.f10711c != null) {
            m8Var.a(t);
            m8Var.a(this.f10711c);
            m8Var.b();
        }
        if (this.f10712d != null && d()) {
            m8Var.a(u);
            m8Var.a(this.f10712d);
            m8Var.b();
        }
        if (this.f10713e != null && e()) {
            m8Var.a(v);
            m8Var.a(this.f10713e);
            m8Var.b();
        }
        m8Var.a(w);
        m8Var.a(this.f10714f);
        m8Var.b();
        if (this.f10715g != null && g()) {
            m8Var.a(x);
            m8Var.a(this.f10715g);
            m8Var.b();
        }
        if (this.f10716h != null && h()) {
            m8Var.a(y);
            m8Var.a(new l8((byte) 11, (byte) 11, this.f10716h.size()));
            for (Map.Entry<String, String> entry : this.f10716h.entrySet()) {
                m8Var.a(entry.getKey());
                m8Var.a(entry.getValue());
            }
            m8Var.d();
            m8Var.b();
        }
        if (this.f10717i != null && i()) {
            m8Var.a(z);
            m8Var.a(this.f10717i);
            m8Var.b();
        }
        if (this.f10718j != null && j()) {
            m8Var.a(A);
            m8Var.a(this.f10718j);
            m8Var.b();
        }
        if (this.f10719k != null && k()) {
            m8Var.a(B);
            m8Var.a(this.f10719k);
            m8Var.b();
        }
        if (this.l != null && l()) {
            m8Var.a(C);
            m8Var.a(this.l);
            m8Var.b();
        }
        if (this.m != null && m()) {
            m8Var.a(D);
            m8Var.a(this.m);
            m8Var.b();
        }
        if (n()) {
            m8Var.a(E);
            m8Var.a(this.n);
            m8Var.b();
        }
        if (o()) {
            m8Var.a(F);
            m8Var.a(this.o);
            m8Var.b();
        }
        m8Var.c();
        m8Var.m5854a();
    }

    public void a(String str, String str2) {
        if (this.f10716h == null) {
            this.f10716h = new HashMap();
        }
        this.f10716h.put(str, str2);
    }

    /* renamed from: a  reason: collision with other method in class */
    public void m5865a(boolean z2) {
        this.p.set(0, z2);
    }

    /* renamed from: a  reason: collision with other method in class */
    public boolean m5866a() {
        return this.f10709a != null;
    }

    /* renamed from: a  reason: collision with other method in class */
    public boolean m5867a(o7 o7Var) {
        if (o7Var == null) {
            return false;
        }
        boolean a2 = m5866a();
        boolean a3 = o7Var.m5866a();
        if ((a2 || a3) && (!a2 || !a3 || !this.f10709a.equals(o7Var.f10709a))) {
            return false;
        }
        boolean b2 = m5869b();
        boolean b3 = o7Var.m5869b();
        if ((b2 || b3) && (!b2 || !b3 || !this.f10710b.m5682a(o7Var.f10710b))) {
            return false;
        }
        boolean c2 = m5870c();
        boolean c3 = o7Var.m5870c();
        if ((c2 || c3) && (!c2 || !c3 || !this.f10711c.equals(o7Var.f10711c))) {
            return false;
        }
        boolean d2 = d();
        boolean d3 = o7Var.d();
        if ((d2 || d3) && (!d2 || !d3 || !this.f10712d.equals(o7Var.f10712d))) {
            return false;
        }
        boolean e2 = e();
        boolean e3 = o7Var.e();
        if (((e2 || e3) && (!e2 || !e3 || !this.f10713e.equals(o7Var.f10713e))) || this.f10714f != o7Var.f10714f) {
            return false;
        }
        boolean g2 = g();
        boolean g3 = o7Var.g();
        if ((g2 || g3) && (!g2 || !g3 || !this.f10715g.equals(o7Var.f10715g))) {
            return false;
        }
        boolean h2 = h();
        boolean h3 = o7Var.h();
        if ((h2 || h3) && (!h2 || !h3 || !this.f10716h.equals(o7Var.f10716h))) {
            return false;
        }
        boolean i2 = i();
        boolean i3 = o7Var.i();
        if ((i2 || i3) && (!i2 || !i3 || !this.f10717i.equals(o7Var.f10717i))) {
            return false;
        }
        boolean j2 = j();
        boolean j3 = o7Var.j();
        if ((j2 || j3) && (!j2 || !j3 || !this.f10718j.equals(o7Var.f10718j))) {
            return false;
        }
        boolean k2 = k();
        boolean k3 = o7Var.k();
        if ((k2 || k3) && (!k2 || !k3 || !this.f10719k.equals(o7Var.f10719k))) {
            return false;
        }
        boolean l = l();
        boolean l2 = o7Var.l();
        if ((l || l2) && (!l || !l2 || !this.l.equals(o7Var.l))) {
            return false;
        }
        boolean m = m();
        boolean m2 = o7Var.m();
        if ((m || m2) && (!m || !m2 || !this.m.equals(o7Var.m))) {
            return false;
        }
        boolean n = n();
        boolean n2 = o7Var.n();
        if ((n || n2) && (!n || !n2 || this.n != o7Var.n)) {
            return false;
        }
        boolean o = o();
        boolean o2 = o7Var.o();
        if (o || o2) {
            return o && o2 && this.o == o7Var.o;
        }
        return true;
    }

    /* renamed from: a  reason: collision with other method in class */
    public byte[] m5868a() {
        a(b8.a(this.m));
        return this.m.array();
    }

    public o7 b(String str) {
        this.f10712d = str;
        return this;
    }

    public String b() {
        return this.f10712d;
    }

    @Override // d.l.c.a8
    public void b(m8 m8Var) {
        m8Var.m5850a();
        while (true) {
            i8 a2 = m8Var.m5846a();
            byte b2 = a2.f10369b;
            if (b2 == 0) {
                m8Var.f();
                if (f()) {
                    m5864a();
                    return;
                }
                throw new n8("Required field 'requireAck' was not found in serialized data! Struct: " + toString());
            }
            switch (a2.f10370c) {
                case 1:
                    if (b2 == 11) {
                        this.f10709a = m8Var.m5851a();
                        continue;
                        m8Var.g();
                    }
                    break;
                case 2:
                    if (b2 == 12) {
                        this.f10710b = new d7();
                        this.f10710b.b(m8Var);
                        continue;
                        m8Var.g();
                    }
                    break;
                case 3:
                    if (b2 == 11) {
                        this.f10711c = m8Var.m5851a();
                        continue;
                        m8Var.g();
                    }
                    break;
                case 4:
                    if (b2 == 11) {
                        this.f10712d = m8Var.m5851a();
                        continue;
                        m8Var.g();
                    }
                    break;
                case 5:
                    if (b2 == 11) {
                        this.f10713e = m8Var.m5851a();
                        continue;
                        m8Var.g();
                    }
                    break;
                case 6:
                    if (b2 == 2) {
                        this.f10714f = m8Var.m5855a();
                        m5865a(true);
                        continue;
                        m8Var.g();
                    }
                    break;
                case 7:
                    if (b2 == 11) {
                        this.f10715g = m8Var.m5851a();
                        continue;
                        m8Var.g();
                    }
                    break;
                case 8:
                    if (b2 == 13) {
                        l8 a3 = m8Var.m5848a();
                        this.f10716h = new HashMap(a3.f10583c * 2);
                        for (int i2 = 0; i2 < a3.f10583c; i2++) {
                            this.f10716h.put(m8Var.m5851a(), m8Var.m5851a());
                        }
                        m8Var.h();
                        continue;
                        m8Var.g();
                    }
                    break;
                case 9:
                    if (b2 == 11) {
                        this.f10717i = m8Var.m5851a();
                        continue;
                        m8Var.g();
                    }
                    break;
                case 10:
                    if (b2 == 11) {
                        this.f10718j = m8Var.m5851a();
                        continue;
                        m8Var.g();
                    }
                    break;
                case 12:
                    if (b2 == 11) {
                        this.f10719k = m8Var.m5851a();
                        continue;
                        m8Var.g();
                    }
                    break;
                case 13:
                    if (b2 == 11) {
                        this.l = m8Var.m5851a();
                        continue;
                        m8Var.g();
                    }
                    break;
                case 14:
                    if (b2 == 11) {
                        this.m = m8Var.m5852a();
                        continue;
                        m8Var.g();
                    }
                    break;
                case 15:
                    if (b2 == 10) {
                        this.n = m8Var.m5845a();
                        b(true);
                        continue;
                        m8Var.g();
                    }
                    break;
                case 20:
                    if (b2 == 2) {
                        this.o = m8Var.m5855a();
                        c(true);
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
        this.p.set(1, z2);
    }

    /* renamed from: b  reason: collision with other method in class */
    public boolean m5869b() {
        return this.f10710b != null;
    }

    public o7 c(String str) {
        this.f10713e = str;
        return this;
    }

    public String c() {
        return this.f10717i;
    }

    public void c(boolean z2) {
        this.p.set(2, z2);
    }

    /* renamed from: c  reason: collision with other method in class */
    public boolean m5870c() {
        return this.f10711c != null;
    }

    public o7 d(String str) {
        this.f10717i = str;
        return this;
    }

    public boolean d() {
        return this.f10712d != null;
    }

    public boolean e() {
        return this.f10713e != null;
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof o7)) {
            return m5867a((o7) obj);
        }
        return false;
    }

    public boolean f() {
        return this.p.get(0);
    }

    public boolean g() {
        return this.f10715g != null;
    }

    public boolean h() {
        return this.f10716h != null;
    }

    public int hashCode() {
        return 0;
    }

    public boolean i() {
        return this.f10717i != null;
    }

    public boolean j() {
        return this.f10718j != null;
    }

    public boolean k() {
        return this.f10719k != null;
    }

    public boolean l() {
        return this.l != null;
    }

    public boolean m() {
        return this.m != null;
    }

    public boolean n() {
        return this.p.get(1);
    }

    public boolean o() {
        return this.p.get(2);
    }

    public String toString() {
        boolean z2;
        StringBuilder sb = new StringBuilder("XmPushActionNotification(");
        if (m5866a()) {
            sb.append("debug:");
            String str = this.f10709a;
            if (str == null) {
                sb.append("null");
            } else {
                sb.append(str);
            }
            z2 = false;
        } else {
            z2 = true;
        }
        if (m5869b()) {
            if (!z2) {
                sb.append(", ");
            }
            sb.append("target:");
            d7 d7Var = this.f10710b;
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
        String str2 = this.f10711c;
        if (str2 == null) {
            sb.append("null");
        } else {
            sb.append(str2);
        }
        if (d()) {
            sb.append(", ");
            sb.append("appId:");
            String str3 = this.f10712d;
            if (str3 == null) {
                sb.append("null");
            } else {
                sb.append(str3);
            }
        }
        if (e()) {
            sb.append(", ");
            sb.append("type:");
            String str4 = this.f10713e;
            if (str4 == null) {
                sb.append("null");
            } else {
                sb.append(str4);
            }
        }
        sb.append(", ");
        sb.append("requireAck:");
        sb.append(this.f10714f);
        if (g()) {
            sb.append(", ");
            sb.append("payload:");
            String str5 = this.f10715g;
            if (str5 == null) {
                sb.append("null");
            } else {
                sb.append(str5);
            }
        }
        if (h()) {
            sb.append(", ");
            sb.append("extra:");
            Map<String, String> map = this.f10716h;
            if (map == null) {
                sb.append("null");
            } else {
                sb.append(map);
            }
        }
        if (i()) {
            sb.append(", ");
            sb.append("packageName:");
            String str6 = this.f10717i;
            if (str6 == null) {
                sb.append("null");
            } else {
                sb.append(str6);
            }
        }
        if (j()) {
            sb.append(", ");
            sb.append("category:");
            String str7 = this.f10718j;
            if (str7 == null) {
                sb.append("null");
            } else {
                sb.append(str7);
            }
        }
        if (k()) {
            sb.append(", ");
            sb.append("regId:");
            String str8 = this.f10719k;
            if (str8 == null) {
                sb.append("null");
            } else {
                sb.append(str8);
            }
        }
        if (l()) {
            sb.append(", ");
            sb.append("aliasName:");
            String str9 = this.l;
            if (str9 == null) {
                sb.append("null");
            } else {
                sb.append(str9);
            }
        }
        if (m()) {
            sb.append(", ");
            sb.append("binaryExtra:");
            ByteBuffer byteBuffer = this.m;
            if (byteBuffer == null) {
                sb.append("null");
            } else {
                b8.a(byteBuffer, sb);
            }
        }
        if (n()) {
            sb.append(", ");
            sb.append("createdTs:");
            sb.append(this.n);
        }
        if (o()) {
            sb.append(", ");
            sb.append("alreadyLogClickInXmq:");
            sb.append(this.o);
        }
        sb.append(")");
        return sb.toString();
    }
}
