package d.l.c;

import java.io.Serializable;
import java.util.BitSet;

/* loaded from: classes.dex */
public class d7 implements a8<d7, Object>, Serializable, Cloneable {

    /* renamed from: h  reason: collision with root package name */
    private static final r8 f10151h = new r8("Target");

    /* renamed from: i  reason: collision with root package name */
    private static final i8 f10152i = new i8("", (byte) 10, 1);

    /* renamed from: j  reason: collision with root package name */
    private static final i8 f10153j = new i8("", (byte) 11, 2);

    /* renamed from: k  reason: collision with root package name */
    private static final i8 f10154k = new i8("", (byte) 11, 3);
    private static final i8 l = new i8("", (byte) 11, 4);
    private static final i8 m = new i8("", (byte) 2, 5);
    private static final i8 n = new i8("", (byte) 11, 7);

    /* renamed from: b  reason: collision with root package name */
    public String f10156b;

    /* renamed from: f  reason: collision with root package name */
    public String f10160f;

    /* renamed from: g  reason: collision with root package name */
    private BitSet f10161g = new BitSet(2);

    /* renamed from: a  reason: collision with root package name */
    public long f10155a = 5;

    /* renamed from: c  reason: collision with root package name */
    public String f10157c = "xiaomi.com";

    /* renamed from: d  reason: collision with root package name */
    public String f10158d = "";

    /* renamed from: e  reason: collision with root package name */
    public boolean f10159e = false;

    /* renamed from: a */
    public int compareTo(d7 d7Var) {
        int a2;
        int a3;
        int a4;
        int a5;
        int a6;
        int a7;
        if (!d7.class.equals(d7Var.getClass())) {
            return d7.class.getName().compareTo(d7Var.getClass().getName());
        }
        int compareTo = Boolean.valueOf(m5681a()).compareTo(Boolean.valueOf(d7Var.m5681a()));
        if (compareTo != 0) {
            return compareTo;
        }
        if (m5681a() && (a7 = b8.a(this.f10155a, d7Var.f10155a)) != 0) {
            return a7;
        }
        int compareTo2 = Boolean.valueOf(b()).compareTo(Boolean.valueOf(d7Var.b()));
        if (compareTo2 != 0) {
            return compareTo2;
        }
        if (b() && (a6 = b8.a(this.f10156b, d7Var.f10156b)) != 0) {
            return a6;
        }
        int compareTo3 = Boolean.valueOf(c()).compareTo(Boolean.valueOf(d7Var.c()));
        if (compareTo3 != 0) {
            return compareTo3;
        }
        if (c() && (a5 = b8.a(this.f10157c, d7Var.f10157c)) != 0) {
            return a5;
        }
        int compareTo4 = Boolean.valueOf(d()).compareTo(Boolean.valueOf(d7Var.d()));
        if (compareTo4 != 0) {
            return compareTo4;
        }
        if (d() && (a4 = b8.a(this.f10158d, d7Var.f10158d)) != 0) {
            return a4;
        }
        int compareTo5 = Boolean.valueOf(e()).compareTo(Boolean.valueOf(d7Var.e()));
        if (compareTo5 != 0) {
            return compareTo5;
        }
        if (e() && (a3 = b8.a(this.f10159e, d7Var.f10159e)) != 0) {
            return a3;
        }
        int compareTo6 = Boolean.valueOf(f()).compareTo(Boolean.valueOf(d7Var.f()));
        if (compareTo6 != 0) {
            return compareTo6;
        }
        if (!f() || (a2 = b8.a(this.f10160f, d7Var.f10160f)) == 0) {
            return 0;
        }
        return a2;
    }

    public void a() {
        if (this.f10156b == null) {
            throw new n8("Required field 'userId' was not present! Struct: " + toString());
        }
    }

    @Override // d.l.c.a8
    public void a(m8 m8Var) {
        a();
        m8Var.a(f10151h);
        m8Var.a(f10152i);
        m8Var.a(this.f10155a);
        m8Var.b();
        if (this.f10156b != null) {
            m8Var.a(f10153j);
            m8Var.a(this.f10156b);
            m8Var.b();
        }
        if (this.f10157c != null && c()) {
            m8Var.a(f10154k);
            m8Var.a(this.f10157c);
            m8Var.b();
        }
        if (this.f10158d != null && d()) {
            m8Var.a(l);
            m8Var.a(this.f10158d);
            m8Var.b();
        }
        if (e()) {
            m8Var.a(m);
            m8Var.a(this.f10159e);
            m8Var.b();
        }
        if (this.f10160f != null && f()) {
            m8Var.a(n);
            m8Var.a(this.f10160f);
            m8Var.b();
        }
        m8Var.c();
        m8Var.m5854a();
    }

    public void a(boolean z) {
        this.f10161g.set(0, z);
    }

    /* renamed from: a  reason: collision with other method in class */
    public boolean m5681a() {
        return this.f10161g.get(0);
    }

    /* renamed from: a  reason: collision with other method in class */
    public boolean m5682a(d7 d7Var) {
        if (d7Var == null || this.f10155a != d7Var.f10155a) {
            return false;
        }
        boolean b2 = b();
        boolean b3 = d7Var.b();
        if ((b2 || b3) && (!b2 || !b3 || !this.f10156b.equals(d7Var.f10156b))) {
            return false;
        }
        boolean c2 = c();
        boolean c3 = d7Var.c();
        if ((c2 || c3) && (!c2 || !c3 || !this.f10157c.equals(d7Var.f10157c))) {
            return false;
        }
        boolean d2 = d();
        boolean d3 = d7Var.d();
        if ((d2 || d3) && (!d2 || !d3 || !this.f10158d.equals(d7Var.f10158d))) {
            return false;
        }
        boolean e2 = e();
        boolean e3 = d7Var.e();
        if ((e2 || e3) && (!e2 || !e3 || this.f10159e != d7Var.f10159e)) {
            return false;
        }
        boolean f2 = f();
        boolean f3 = d7Var.f();
        if (f2 || f3) {
            return f2 && f3 && this.f10160f.equals(d7Var.f10160f);
        }
        return true;
    }

    @Override // d.l.c.a8
    public void b(m8 m8Var) {
        m8Var.m5850a();
        while (true) {
            i8 a2 = m8Var.m5846a();
            byte b2 = a2.f10369b;
            if (b2 == 0) {
                break;
            }
            short s = a2.f10370c;
            if (s == 1) {
                if (b2 == 10) {
                    this.f10155a = m8Var.m5845a();
                    a(true);
                    m8Var.g();
                }
                p8.a(m8Var, b2);
                m8Var.g();
            } else if (s == 2) {
                if (b2 == 11) {
                    this.f10156b = m8Var.m5851a();
                    m8Var.g();
                }
                p8.a(m8Var, b2);
                m8Var.g();
            } else if (s == 3) {
                if (b2 == 11) {
                    this.f10157c = m8Var.m5851a();
                    m8Var.g();
                }
                p8.a(m8Var, b2);
                m8Var.g();
            } else if (s == 4) {
                if (b2 == 11) {
                    this.f10158d = m8Var.m5851a();
                    m8Var.g();
                }
                p8.a(m8Var, b2);
                m8Var.g();
            } else if (s != 5) {
                if (s == 7 && b2 == 11) {
                    this.f10160f = m8Var.m5851a();
                    m8Var.g();
                }
                p8.a(m8Var, b2);
                m8Var.g();
            } else {
                if (b2 == 2) {
                    this.f10159e = m8Var.m5855a();
                    b(true);
                    m8Var.g();
                }
                p8.a(m8Var, b2);
                m8Var.g();
            }
        }
        m8Var.f();
        if (m5681a()) {
            a();
            return;
        }
        throw new n8("Required field 'channelId' was not found in serialized data! Struct: " + toString());
    }

    public void b(boolean z) {
        this.f10161g.set(1, z);
    }

    public boolean b() {
        return this.f10156b != null;
    }

    public boolean c() {
        return this.f10157c != null;
    }

    public boolean d() {
        return this.f10158d != null;
    }

    public boolean e() {
        return this.f10161g.get(1);
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof d7)) {
            return m5682a((d7) obj);
        }
        return false;
    }

    public boolean f() {
        return this.f10160f != null;
    }

    public int hashCode() {
        return 0;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("Target(");
        sb.append("channelId:");
        sb.append(this.f10155a);
        sb.append(", ");
        sb.append("userId:");
        String str = this.f10156b;
        if (str == null) {
            sb.append("null");
        } else {
            sb.append(str);
        }
        if (c()) {
            sb.append(", ");
            sb.append("server:");
            String str2 = this.f10157c;
            if (str2 == null) {
                sb.append("null");
            } else {
                sb.append(str2);
            }
        }
        if (d()) {
            sb.append(", ");
            sb.append("resource:");
            String str3 = this.f10158d;
            if (str3 == null) {
                sb.append("null");
            } else {
                sb.append(str3);
            }
        }
        if (e()) {
            sb.append(", ");
            sb.append("isPreview:");
            sb.append(this.f10159e);
        }
        if (f()) {
            sb.append(", ");
            sb.append("token:");
            String str4 = this.f10160f;
            if (str4 == null) {
                sb.append("null");
            } else {
                sb.append(str4);
            }
        }
        sb.append(")");
        return sb.toString();
    }
}
