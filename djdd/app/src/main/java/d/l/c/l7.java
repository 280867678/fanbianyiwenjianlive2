package d.l.c;

import java.io.Serializable;
import java.nio.ByteBuffer;
import java.util.BitSet;

/* loaded from: classes.dex */
public class l7 implements a8<l7, Object>, Serializable, Cloneable {

    /* renamed from: j  reason: collision with root package name */
    private static final r8 f10570j = new r8("XmPushActionContainer");

    /* renamed from: k  reason: collision with root package name */
    private static final i8 f10571k = new i8("", (byte) 8, 1);
    private static final i8 l = new i8("", (byte) 2, 2);
    private static final i8 m = new i8("", (byte) 2, 3);
    private static final i8 n = new i8("", (byte) 11, 4);
    private static final i8 o = new i8("", (byte) 11, 5);
    private static final i8 p = new i8("", (byte) 11, 6);
    private static final i8 q = new i8("", (byte) 12, 7);
    private static final i8 r = new i8("", (byte) 12, 8);

    /* renamed from: a  reason: collision with root package name */
    public o6 f10572a;

    /* renamed from: d  reason: collision with root package name */
    public ByteBuffer f10575d;

    /* renamed from: e  reason: collision with root package name */
    public String f10576e;

    /* renamed from: f  reason: collision with root package name */
    public String f10577f;

    /* renamed from: g  reason: collision with root package name */
    public d7 f10578g;

    /* renamed from: h  reason: collision with root package name */
    public b7 f10579h;

    /* renamed from: i  reason: collision with root package name */
    private BitSet f10580i = new BitSet(2);

    /* renamed from: b  reason: collision with root package name */
    public boolean f10573b = true;

    /* renamed from: c  reason: collision with root package name */
    public boolean f10574c = true;

    /* renamed from: a */
    public int compareTo(l7 l7Var) {
        int a2;
        int a3;
        int a4;
        int a5;
        int a6;
        int a7;
        int a8;
        int a9;
        if (!l7.class.equals(l7Var.getClass())) {
            return l7.class.getName().compareTo(l7Var.getClass().getName());
        }
        int compareTo = Boolean.valueOf(m5831a()).compareTo(Boolean.valueOf(l7Var.m5831a()));
        if (compareTo != 0) {
            return compareTo;
        }
        if (m5831a() && (a9 = b8.a(this.f10572a, l7Var.f10572a)) != 0) {
            return a9;
        }
        int compareTo2 = Boolean.valueOf(c()).compareTo(Boolean.valueOf(l7Var.c()));
        if (compareTo2 != 0) {
            return compareTo2;
        }
        if (c() && (a8 = b8.a(this.f10573b, l7Var.f10573b)) != 0) {
            return a8;
        }
        int compareTo3 = Boolean.valueOf(d()).compareTo(Boolean.valueOf(l7Var.d()));
        if (compareTo3 != 0) {
            return compareTo3;
        }
        if (d() && (a7 = b8.a(this.f10574c, l7Var.f10574c)) != 0) {
            return a7;
        }
        int compareTo4 = Boolean.valueOf(e()).compareTo(Boolean.valueOf(l7Var.e()));
        if (compareTo4 != 0) {
            return compareTo4;
        }
        if (e() && (a6 = b8.a(this.f10575d, l7Var.f10575d)) != 0) {
            return a6;
        }
        int compareTo5 = Boolean.valueOf(f()).compareTo(Boolean.valueOf(l7Var.f()));
        if (compareTo5 != 0) {
            return compareTo5;
        }
        if (f() && (a5 = b8.a(this.f10576e, l7Var.f10576e)) != 0) {
            return a5;
        }
        int compareTo6 = Boolean.valueOf(g()).compareTo(Boolean.valueOf(l7Var.g()));
        if (compareTo6 != 0) {
            return compareTo6;
        }
        if (g() && (a4 = b8.a(this.f10577f, l7Var.f10577f)) != 0) {
            return a4;
        }
        int compareTo7 = Boolean.valueOf(h()).compareTo(Boolean.valueOf(l7Var.h()));
        if (compareTo7 != 0) {
            return compareTo7;
        }
        if (h() && (a3 = b8.a(this.f10578g, l7Var.f10578g)) != 0) {
            return a3;
        }
        int compareTo8 = Boolean.valueOf(i()).compareTo(Boolean.valueOf(l7Var.i()));
        if (compareTo8 != 0) {
            return compareTo8;
        }
        if (!i() || (a2 = b8.a(this.f10579h, l7Var.f10579h)) == 0) {
            return 0;
        }
        return a2;
    }

    public b7 a() {
        return this.f10579h;
    }

    public l7 a(b7 b7Var) {
        this.f10579h = b7Var;
        return this;
    }

    public l7 a(d7 d7Var) {
        this.f10578g = d7Var;
        return this;
    }

    public l7 a(o6 o6Var) {
        this.f10572a = o6Var;
        return this;
    }

    public l7 a(String str) {
        this.f10576e = str;
        return this;
    }

    public l7 a(ByteBuffer byteBuffer) {
        this.f10575d = byteBuffer;
        return this;
    }

    public l7 a(boolean z) {
        this.f10573b = z;
        m5830a(true);
        return this;
    }

    /* renamed from: a  reason: collision with other method in class */
    public o6 m5827a() {
        return this.f10572a;
    }

    /* renamed from: a  reason: collision with other method in class */
    public String m5828a() {
        return this.f10576e;
    }

    /* renamed from: a  reason: collision with other method in class */
    public void m5829a() {
        if (this.f10572a == null) {
            throw new n8("Required field 'action' was not present! Struct: " + toString());
        } else if (this.f10575d == null) {
            throw new n8("Required field 'pushAction' was not present! Struct: " + toString());
        } else if (this.f10578g == null) {
            throw new n8("Required field 'target' was not present! Struct: " + toString());
        }
    }

    @Override // d.l.c.a8
    public void a(m8 m8Var) {
        m5829a();
        m8Var.a(f10570j);
        if (this.f10572a != null) {
            m8Var.a(f10571k);
            m8Var.mo5728a(this.f10572a.a());
            m8Var.b();
        }
        m8Var.a(l);
        m8Var.a(this.f10573b);
        m8Var.b();
        m8Var.a(m);
        m8Var.a(this.f10574c);
        m8Var.b();
        if (this.f10575d != null) {
            m8Var.a(n);
            m8Var.a(this.f10575d);
            m8Var.b();
        }
        if (this.f10576e != null && f()) {
            m8Var.a(o);
            m8Var.a(this.f10576e);
            m8Var.b();
        }
        if (this.f10577f != null && g()) {
            m8Var.a(p);
            m8Var.a(this.f10577f);
            m8Var.b();
        }
        if (this.f10578g != null) {
            m8Var.a(q);
            this.f10578g.a(m8Var);
            m8Var.b();
        }
        if (this.f10579h != null && i()) {
            m8Var.a(r);
            this.f10579h.a(m8Var);
            m8Var.b();
        }
        m8Var.c();
        m8Var.m5854a();
    }

    /* renamed from: a  reason: collision with other method in class */
    public void m5830a(boolean z) {
        this.f10580i.set(0, z);
    }

    /* renamed from: a  reason: collision with other method in class */
    public boolean m5831a() {
        return this.f10572a != null;
    }

    /* renamed from: a  reason: collision with other method in class */
    public boolean m5832a(l7 l7Var) {
        if (l7Var == null) {
            return false;
        }
        boolean a2 = m5831a();
        boolean a3 = l7Var.m5831a();
        if (((a2 || a3) && (!a2 || !a3 || !this.f10572a.equals(l7Var.f10572a))) || this.f10573b != l7Var.f10573b || this.f10574c != l7Var.f10574c) {
            return false;
        }
        boolean e2 = e();
        boolean e3 = l7Var.e();
        if ((e2 || e3) && (!e2 || !e3 || !this.f10575d.equals(l7Var.f10575d))) {
            return false;
        }
        boolean f2 = f();
        boolean f3 = l7Var.f();
        if ((f2 || f3) && (!f2 || !f3 || !this.f10576e.equals(l7Var.f10576e))) {
            return false;
        }
        boolean g2 = g();
        boolean g3 = l7Var.g();
        if ((g2 || g3) && (!g2 || !g3 || !this.f10577f.equals(l7Var.f10577f))) {
            return false;
        }
        boolean h2 = h();
        boolean h3 = l7Var.h();
        if ((h2 || h3) && (!h2 || !h3 || !this.f10578g.m5682a(l7Var.f10578g))) {
            return false;
        }
        boolean i2 = i();
        boolean i3 = l7Var.i();
        if (i2 || i3) {
            return i2 && i3 && this.f10579h.m5644a(l7Var.f10579h);
        }
        return true;
    }

    /* renamed from: a  reason: collision with other method in class */
    public byte[] m5833a() {
        a(b8.a(this.f10575d));
        return this.f10575d.array();
    }

    public l7 b(String str) {
        this.f10577f = str;
        return this;
    }

    public l7 b(boolean z) {
        this.f10574c = z;
        m5834b(true);
        return this;
    }

    public String b() {
        return this.f10577f;
    }

    @Override // d.l.c.a8
    public void b(m8 m8Var) {
        m8Var.m5850a();
        while (true) {
            i8 a2 = m8Var.m5846a();
            byte b2 = a2.f10369b;
            if (b2 == 0) {
                m8Var.f();
                if (!c()) {
                    throw new n8("Required field 'encryptAction' was not found in serialized data! Struct: " + toString());
                } else if (d()) {
                    m5829a();
                    return;
                } else {
                    throw new n8("Required field 'isRequest' was not found in serialized data! Struct: " + toString());
                }
            } else {
                switch (a2.f10370c) {
                    case 1:
                        if (b2 == 8) {
                            this.f10572a = o6.a(m8Var.m5844a());
                            continue;
                            m8Var.g();
                        }
                        break;
                    case 2:
                        if (b2 == 2) {
                            this.f10573b = m8Var.m5855a();
                            m5830a(true);
                            continue;
                            m8Var.g();
                        }
                        break;
                    case 3:
                        if (b2 == 2) {
                            this.f10574c = m8Var.m5855a();
                            m5834b(true);
                            continue;
                            m8Var.g();
                        }
                        break;
                    case 4:
                        if (b2 == 11) {
                            this.f10575d = m8Var.m5852a();
                            continue;
                            m8Var.g();
                        }
                        break;
                    case 5:
                        if (b2 == 11) {
                            this.f10576e = m8Var.m5851a();
                            continue;
                            m8Var.g();
                        }
                        break;
                    case 6:
                        if (b2 == 11) {
                            this.f10577f = m8Var.m5851a();
                            continue;
                            m8Var.g();
                        }
                        break;
                    case 7:
                        if (b2 == 12) {
                            this.f10578g = new d7();
                            this.f10578g.b(m8Var);
                            continue;
                            m8Var.g();
                        }
                        break;
                    case 8:
                        if (b2 == 12) {
                            this.f10579h = new b7();
                            this.f10579h.b(m8Var);
                            continue;
                            m8Var.g();
                        }
                        break;
                }
                p8.a(m8Var, b2);
                m8Var.g();
            }
        }
    }

    /* renamed from: b  reason: collision with other method in class */
    public void m5834b(boolean z) {
        this.f10580i.set(1, z);
    }

    /* renamed from: b  reason: collision with other method in class */
    public boolean m5835b() {
        return this.f10573b;
    }

    public boolean c() {
        return this.f10580i.get(0);
    }

    public boolean d() {
        return this.f10580i.get(1);
    }

    public boolean e() {
        return this.f10575d != null;
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof l7)) {
            return m5832a((l7) obj);
        }
        return false;
    }

    public boolean f() {
        return this.f10576e != null;
    }

    public boolean g() {
        return this.f10577f != null;
    }

    public boolean h() {
        return this.f10578g != null;
    }

    public int hashCode() {
        return 0;
    }

    public boolean i() {
        return this.f10579h != null;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("XmPushActionContainer(");
        sb.append("action:");
        o6 o6Var = this.f10572a;
        if (o6Var == null) {
            sb.append("null");
        } else {
            sb.append(o6Var);
        }
        sb.append(", ");
        sb.append("encryptAction:");
        sb.append(this.f10573b);
        sb.append(", ");
        sb.append("isRequest:");
        sb.append(this.f10574c);
        sb.append(", ");
        sb.append("pushAction:");
        ByteBuffer byteBuffer = this.f10575d;
        if (byteBuffer == null) {
            sb.append("null");
        } else {
            b8.a(byteBuffer, sb);
        }
        if (f()) {
            sb.append(", ");
            sb.append("appid:");
            String str = this.f10576e;
            if (str == null) {
                sb.append("null");
            } else {
                sb.append(str);
            }
        }
        if (g()) {
            sb.append(", ");
            sb.append("packageName:");
            String str2 = this.f10577f;
            if (str2 == null) {
                sb.append("null");
            } else {
                sb.append(str2);
            }
        }
        sb.append(", ");
        sb.append("target:");
        d7 d7Var = this.f10578g;
        if (d7Var == null) {
            sb.append("null");
        } else {
            sb.append(d7Var);
        }
        if (i()) {
            sb.append(", ");
            sb.append("metaInfo:");
            b7 b7Var = this.f10579h;
            if (b7Var == null) {
                sb.append("null");
            } else {
                sb.append(b7Var);
            }
        }
        sb.append(")");
        return sb.toString();
    }
}
