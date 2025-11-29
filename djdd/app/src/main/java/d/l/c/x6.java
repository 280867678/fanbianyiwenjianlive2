package d.l.c;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.List;

/* loaded from: classes.dex */
public class x6 implements a8<x6, Object>, Serializable, Cloneable {

    /* renamed from: e  reason: collision with root package name */
    private static final r8 f11001e = new r8("NormalConfig");

    /* renamed from: f  reason: collision with root package name */
    private static final i8 f11002f = new i8("", (byte) 8, 1);

    /* renamed from: g  reason: collision with root package name */
    private static final i8 f11003g = new i8("", (byte) 15, 2);

    /* renamed from: h  reason: collision with root package name */
    private static final i8 f11004h = new i8("", (byte) 8, 3);

    /* renamed from: a  reason: collision with root package name */
    public int f11005a;

    /* renamed from: b  reason: collision with root package name */
    public List<z6> f11006b;

    /* renamed from: c  reason: collision with root package name */
    public u6 f11007c;

    /* renamed from: d  reason: collision with root package name */
    private BitSet f11008d = new BitSet(1);

    public int a() {
        return this.f11005a;
    }

    /* renamed from: a */
    public int compareTo(x6 x6Var) {
        int a2;
        int a3;
        int a4;
        if (!x6.class.equals(x6Var.getClass())) {
            return x6.class.getName().compareTo(x6Var.getClass().getName());
        }
        int compareTo = Boolean.valueOf(m5980a()).compareTo(Boolean.valueOf(x6Var.m5980a()));
        if (compareTo != 0) {
            return compareTo;
        }
        if (m5980a() && (a4 = b8.a(this.f11005a, x6Var.f11005a)) != 0) {
            return a4;
        }
        int compareTo2 = Boolean.valueOf(b()).compareTo(Boolean.valueOf(x6Var.b()));
        if (compareTo2 != 0) {
            return compareTo2;
        }
        if (b() && (a3 = b8.a(this.f11006b, x6Var.f11006b)) != 0) {
            return a3;
        }
        int compareTo3 = Boolean.valueOf(c()).compareTo(Boolean.valueOf(x6Var.c()));
        if (compareTo3 != 0) {
            return compareTo3;
        }
        if (!c() || (a2 = b8.a(this.f11007c, x6Var.f11007c)) == 0) {
            return 0;
        }
        return a2;
    }

    /* renamed from: a  reason: collision with other method in class */
    public u6 m5978a() {
        return this.f11007c;
    }

    /* renamed from: a  reason: collision with other method in class */
    public void m5979a() {
        if (this.f11006b == null) {
            throw new n8("Required field 'configItems' was not present! Struct: " + toString());
        }
    }

    @Override // d.l.c.a8
    public void a(m8 m8Var) {
        m5979a();
        m8Var.a(f11001e);
        m8Var.a(f11002f);
        m8Var.mo5728a(this.f11005a);
        m8Var.b();
        if (this.f11006b != null) {
            m8Var.a(f11003g);
            m8Var.a(new k8((byte) 12, this.f11006b.size()));
            for (z6 z6Var : this.f11006b) {
                z6Var.a(m8Var);
            }
            m8Var.e();
            m8Var.b();
        }
        if (this.f11007c != null && c()) {
            m8Var.a(f11004h);
            m8Var.mo5728a(this.f11007c.a());
            m8Var.b();
        }
        m8Var.c();
        m8Var.m5854a();
    }

    public void a(boolean z) {
        this.f11008d.set(0, z);
    }

    /* renamed from: a  reason: collision with other method in class */
    public boolean m5980a() {
        return this.f11008d.get(0);
    }

    /* renamed from: a  reason: collision with other method in class */
    public boolean m5981a(x6 x6Var) {
        if (x6Var == null || this.f11005a != x6Var.f11005a) {
            return false;
        }
        boolean b2 = b();
        boolean b3 = x6Var.b();
        if ((b2 || b3) && (!b2 || !b3 || !this.f11006b.equals(x6Var.f11006b))) {
            return false;
        }
        boolean c2 = c();
        boolean c3 = x6Var.c();
        if (c2 || c3) {
            return c2 && c3 && this.f11007c.equals(x6Var.f11007c);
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
                if (b2 == 8) {
                    this.f11005a = m8Var.m5844a();
                    a(true);
                    m8Var.g();
                }
                p8.a(m8Var, b2);
                m8Var.g();
            } else if (s != 2) {
                if (s == 3 && b2 == 8) {
                    this.f11007c = u6.a(m8Var.m5844a());
                    m8Var.g();
                }
                p8.a(m8Var, b2);
                m8Var.g();
            } else {
                if (b2 == 15) {
                    k8 a3 = m8Var.m5847a();
                    this.f11006b = new ArrayList(a3.f10550b);
                    for (int i2 = 0; i2 < a3.f10550b; i2++) {
                        z6 z6Var = new z6();
                        z6Var.b(m8Var);
                        this.f11006b.add(z6Var);
                    }
                    m8Var.i();
                    m8Var.g();
                }
                p8.a(m8Var, b2);
                m8Var.g();
            }
        }
        m8Var.f();
        if (m5980a()) {
            m5979a();
            return;
        }
        throw new n8("Required field 'version' was not found in serialized data! Struct: " + toString());
    }

    public boolean b() {
        return this.f11006b != null;
    }

    public boolean c() {
        return this.f11007c != null;
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof x6)) {
            return m5981a((x6) obj);
        }
        return false;
    }

    public int hashCode() {
        return 0;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("NormalConfig(");
        sb.append("version:");
        sb.append(this.f11005a);
        sb.append(", ");
        sb.append("configItems:");
        List<z6> list = this.f11006b;
        if (list == null) {
            sb.append("null");
        } else {
            sb.append(list);
        }
        if (c()) {
            sb.append(", ");
            sb.append("type:");
            u6 u6Var = this.f11007c;
            if (u6Var == null) {
                sb.append("null");
            } else {
                sb.append(u6Var);
            }
        }
        sb.append(")");
        return sb.toString();
    }
}
