package d.l.c;

import java.io.Serializable;
import java.util.BitSet;

/* loaded from: classes.dex */
public class r7 implements a8<r7, Object>, Serializable, Cloneable {

    /* renamed from: i  reason: collision with root package name */
    private static final r8 f10796i = new r8("XmPushActionSendFeedbackResult");

    /* renamed from: j  reason: collision with root package name */
    private static final i8 f10797j = new i8("", (byte) 11, 1);

    /* renamed from: k  reason: collision with root package name */
    private static final i8 f10798k = new i8("", (byte) 12, 2);
    private static final i8 l = new i8("", (byte) 11, 3);
    private static final i8 m = new i8("", (byte) 11, 4);
    private static final i8 n = new i8("", (byte) 10, 6);
    private static final i8 o = new i8("", (byte) 11, 7);
    private static final i8 p = new i8("", (byte) 11, 8);

    /* renamed from: a  reason: collision with root package name */
    public String f10799a;

    /* renamed from: b  reason: collision with root package name */
    public d7 f10800b;

    /* renamed from: c  reason: collision with root package name */
    public String f10801c;

    /* renamed from: d  reason: collision with root package name */
    public String f10802d;

    /* renamed from: e  reason: collision with root package name */
    public long f10803e;

    /* renamed from: f  reason: collision with root package name */
    public String f10804f;

    /* renamed from: g  reason: collision with root package name */
    public String f10805g;

    /* renamed from: h  reason: collision with root package name */
    private BitSet f10806h = new BitSet(1);

    /* renamed from: a */
    public int compareTo(r7 r7Var) {
        int a2;
        int a3;
        int a4;
        int a5;
        int a6;
        int a7;
        int a8;
        if (!r7.class.equals(r7Var.getClass())) {
            return r7.class.getName().compareTo(r7Var.getClass().getName());
        }
        int compareTo = Boolean.valueOf(m5894a()).compareTo(Boolean.valueOf(r7Var.m5894a()));
        if (compareTo != 0) {
            return compareTo;
        }
        if (m5894a() && (a8 = b8.a(this.f10799a, r7Var.f10799a)) != 0) {
            return a8;
        }
        int compareTo2 = Boolean.valueOf(b()).compareTo(Boolean.valueOf(r7Var.b()));
        if (compareTo2 != 0) {
            return compareTo2;
        }
        if (b() && (a7 = b8.a(this.f10800b, r7Var.f10800b)) != 0) {
            return a7;
        }
        int compareTo3 = Boolean.valueOf(c()).compareTo(Boolean.valueOf(r7Var.c()));
        if (compareTo3 != 0) {
            return compareTo3;
        }
        if (c() && (a6 = b8.a(this.f10801c, r7Var.f10801c)) != 0) {
            return a6;
        }
        int compareTo4 = Boolean.valueOf(d()).compareTo(Boolean.valueOf(r7Var.d()));
        if (compareTo4 != 0) {
            return compareTo4;
        }
        if (d() && (a5 = b8.a(this.f10802d, r7Var.f10802d)) != 0) {
            return a5;
        }
        int compareTo5 = Boolean.valueOf(e()).compareTo(Boolean.valueOf(r7Var.e()));
        if (compareTo5 != 0) {
            return compareTo5;
        }
        if (e() && (a4 = b8.a(this.f10803e, r7Var.f10803e)) != 0) {
            return a4;
        }
        int compareTo6 = Boolean.valueOf(f()).compareTo(Boolean.valueOf(r7Var.f()));
        if (compareTo6 != 0) {
            return compareTo6;
        }
        if (f() && (a3 = b8.a(this.f10804f, r7Var.f10804f)) != 0) {
            return a3;
        }
        int compareTo7 = Boolean.valueOf(g()).compareTo(Boolean.valueOf(r7Var.g()));
        if (compareTo7 != 0) {
            return compareTo7;
        }
        if (!g() || (a2 = b8.a(this.f10805g, r7Var.f10805g)) == 0) {
            return 0;
        }
        return a2;
    }

    public void a() {
        if (this.f10801c == null) {
            throw new n8("Required field 'id' was not present! Struct: " + toString());
        } else if (this.f10802d == null) {
            throw new n8("Required field 'appId' was not present! Struct: " + toString());
        }
    }

    @Override // d.l.c.a8
    public void a(m8 m8Var) {
        a();
        m8Var.a(f10796i);
        if (this.f10799a != null && m5894a()) {
            m8Var.a(f10797j);
            m8Var.a(this.f10799a);
            m8Var.b();
        }
        if (this.f10800b != null && b()) {
            m8Var.a(f10798k);
            this.f10800b.a(m8Var);
            m8Var.b();
        }
        if (this.f10801c != null) {
            m8Var.a(l);
            m8Var.a(this.f10801c);
            m8Var.b();
        }
        if (this.f10802d != null) {
            m8Var.a(m);
            m8Var.a(this.f10802d);
            m8Var.b();
        }
        m8Var.a(n);
        m8Var.a(this.f10803e);
        m8Var.b();
        if (this.f10804f != null && f()) {
            m8Var.a(o);
            m8Var.a(this.f10804f);
            m8Var.b();
        }
        if (this.f10805g != null && g()) {
            m8Var.a(p);
            m8Var.a(this.f10805g);
            m8Var.b();
        }
        m8Var.c();
        m8Var.m5854a();
    }

    public void a(boolean z) {
        this.f10806h.set(0, z);
    }

    /* renamed from: a  reason: collision with other method in class */
    public boolean m5894a() {
        return this.f10799a != null;
    }

    /* renamed from: a  reason: collision with other method in class */
    public boolean m5895a(r7 r7Var) {
        if (r7Var == null) {
            return false;
        }
        boolean a2 = m5894a();
        boolean a3 = r7Var.m5894a();
        if ((a2 || a3) && (!a2 || !a3 || !this.f10799a.equals(r7Var.f10799a))) {
            return false;
        }
        boolean b2 = b();
        boolean b3 = r7Var.b();
        if ((b2 || b3) && (!b2 || !b3 || !this.f10800b.m5682a(r7Var.f10800b))) {
            return false;
        }
        boolean c2 = c();
        boolean c3 = r7Var.c();
        if ((c2 || c3) && (!c2 || !c3 || !this.f10801c.equals(r7Var.f10801c))) {
            return false;
        }
        boolean d2 = d();
        boolean d3 = r7Var.d();
        if (((d2 || d3) && (!d2 || !d3 || !this.f10802d.equals(r7Var.f10802d))) || this.f10803e != r7Var.f10803e) {
            return false;
        }
        boolean f2 = f();
        boolean f3 = r7Var.f();
        if ((f2 || f3) && (!f2 || !f3 || !this.f10804f.equals(r7Var.f10804f))) {
            return false;
        }
        boolean g2 = g();
        boolean g3 = r7Var.g();
        if (g2 || g3) {
            return g2 && g3 && this.f10805g.equals(r7Var.f10805g);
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
                m8Var.f();
                if (e()) {
                    a();
                    return;
                }
                throw new n8("Required field 'errorCode' was not found in serialized data! Struct: " + toString());
            }
            switch (a2.f10370c) {
                case 1:
                    if (b2 == 11) {
                        this.f10799a = m8Var.m5851a();
                        continue;
                        m8Var.g();
                    }
                    break;
                case 2:
                    if (b2 == 12) {
                        this.f10800b = new d7();
                        this.f10800b.b(m8Var);
                        continue;
                        m8Var.g();
                    }
                    break;
                case 3:
                    if (b2 == 11) {
                        this.f10801c = m8Var.m5851a();
                        continue;
                        m8Var.g();
                    }
                    break;
                case 4:
                    if (b2 == 11) {
                        this.f10802d = m8Var.m5851a();
                        continue;
                        m8Var.g();
                    }
                    break;
                case 6:
                    if (b2 == 10) {
                        this.f10803e = m8Var.m5845a();
                        a(true);
                        continue;
                        m8Var.g();
                    }
                    break;
                case 7:
                    if (b2 == 11) {
                        this.f10804f = m8Var.m5851a();
                        continue;
                        m8Var.g();
                    }
                    break;
                case 8:
                    if (b2 == 11) {
                        this.f10805g = m8Var.m5851a();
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
        return this.f10800b != null;
    }

    public boolean c() {
        return this.f10801c != null;
    }

    public boolean d() {
        return this.f10802d != null;
    }

    public boolean e() {
        return this.f10806h.get(0);
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof r7)) {
            return m5895a((r7) obj);
        }
        return false;
    }

    public boolean f() {
        return this.f10804f != null;
    }

    public boolean g() {
        return this.f10805g != null;
    }

    public int hashCode() {
        return 0;
    }

    public String toString() {
        boolean z;
        StringBuilder sb = new StringBuilder("XmPushActionSendFeedbackResult(");
        if (m5894a()) {
            sb.append("debug:");
            String str = this.f10799a;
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
            d7 d7Var = this.f10800b;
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
        String str2 = this.f10801c;
        if (str2 == null) {
            sb.append("null");
        } else {
            sb.append(str2);
        }
        sb.append(", ");
        sb.append("appId:");
        String str3 = this.f10802d;
        if (str3 == null) {
            sb.append("null");
        } else {
            sb.append(str3);
        }
        sb.append(", ");
        sb.append("errorCode:");
        sb.append(this.f10803e);
        if (f()) {
            sb.append(", ");
            sb.append("reason:");
            String str4 = this.f10804f;
            if (str4 == null) {
                sb.append("null");
            } else {
                sb.append(str4);
            }
        }
        if (g()) {
            sb.append(", ");
            sb.append("category:");
            String str5 = this.f10805g;
            if (str5 == null) {
                sb.append("null");
            } else {
                sb.append(str5);
            }
        }
        sb.append(")");
        return sb.toString();
    }
}
