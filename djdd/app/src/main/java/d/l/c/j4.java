package d.l.c;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public class j4 implements a8<j4, Object>, Serializable, Cloneable {

    /* renamed from: d  reason: collision with root package name */
    private static final r8 f10478d = new r8("StatsEvents");

    /* renamed from: e  reason: collision with root package name */
    private static final i8 f10479e = new i8("", (byte) 11, 1);

    /* renamed from: f  reason: collision with root package name */
    private static final i8 f10480f = new i8("", (byte) 11, 2);

    /* renamed from: g  reason: collision with root package name */
    private static final i8 f10481g = new i8("", (byte) 15, 3);

    /* renamed from: a  reason: collision with root package name */
    public String f10482a;

    /* renamed from: b  reason: collision with root package name */
    public String f10483b;

    /* renamed from: c  reason: collision with root package name */
    public List<i4> f10484c;

    public j4() {
    }

    public j4(String str, List<i4> list) {
        this();
        this.f10482a = str;
        this.f10484c = list;
    }

    /* renamed from: a */
    public int compareTo(j4 j4Var) {
        int a2;
        int a3;
        int a4;
        if (!j4.class.equals(j4Var.getClass())) {
            return j4.class.getName().compareTo(j4Var.getClass().getName());
        }
        int compareTo = Boolean.valueOf(m5802a()).compareTo(Boolean.valueOf(j4Var.m5802a()));
        if (compareTo != 0) {
            return compareTo;
        }
        if (m5802a() && (a4 = b8.a(this.f10482a, j4Var.f10482a)) != 0) {
            return a4;
        }
        int compareTo2 = Boolean.valueOf(b()).compareTo(Boolean.valueOf(j4Var.b()));
        if (compareTo2 != 0) {
            return compareTo2;
        }
        if (b() && (a3 = b8.a(this.f10483b, j4Var.f10483b)) != 0) {
            return a3;
        }
        int compareTo3 = Boolean.valueOf(c()).compareTo(Boolean.valueOf(j4Var.c()));
        if (compareTo3 != 0) {
            return compareTo3;
        }
        if (!c() || (a2 = b8.a(this.f10484c, j4Var.f10484c)) == 0) {
            return 0;
        }
        return a2;
    }

    public j4 a(String str) {
        this.f10483b = str;
        return this;
    }

    public void a() {
        if (this.f10482a == null) {
            throw new n8("Required field 'uuid' was not present! Struct: " + toString());
        } else if (this.f10484c == null) {
            throw new n8("Required field 'events' was not present! Struct: " + toString());
        }
    }

    @Override // d.l.c.a8
    public void a(m8 m8Var) {
        a();
        m8Var.a(f10478d);
        if (this.f10482a != null) {
            m8Var.a(f10479e);
            m8Var.a(this.f10482a);
            m8Var.b();
        }
        if (this.f10483b != null && b()) {
            m8Var.a(f10480f);
            m8Var.a(this.f10483b);
            m8Var.b();
        }
        if (this.f10484c != null) {
            m8Var.a(f10481g);
            m8Var.a(new k8((byte) 12, this.f10484c.size()));
            for (i4 i4Var : this.f10484c) {
                i4Var.a(m8Var);
            }
            m8Var.e();
            m8Var.b();
        }
        m8Var.c();
        m8Var.m5854a();
    }

    /* renamed from: a  reason: collision with other method in class */
    public boolean m5802a() {
        return this.f10482a != null;
    }

    /* renamed from: a  reason: collision with other method in class */
    public boolean m5803a(j4 j4Var) {
        if (j4Var == null) {
            return false;
        }
        boolean a2 = m5802a();
        boolean a3 = j4Var.m5802a();
        if ((a2 || a3) && (!a2 || !a3 || !this.f10482a.equals(j4Var.f10482a))) {
            return false;
        }
        boolean b2 = b();
        boolean b3 = j4Var.b();
        if ((b2 || b3) && (!b2 || !b3 || !this.f10483b.equals(j4Var.f10483b))) {
            return false;
        }
        boolean c2 = c();
        boolean c3 = j4Var.c();
        if (c2 || c3) {
            return c2 && c3 && this.f10484c.equals(j4Var.f10484c);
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
                a();
                return;
            }
            short s = a2.f10370c;
            if (s == 1) {
                if (b2 == 11) {
                    this.f10482a = m8Var.m5851a();
                    m8Var.g();
                }
                p8.a(m8Var, b2);
                m8Var.g();
            } else if (s != 2) {
                if (s == 3 && b2 == 15) {
                    k8 a3 = m8Var.m5847a();
                    this.f10484c = new ArrayList(a3.f10550b);
                    for (int i2 = 0; i2 < a3.f10550b; i2++) {
                        i4 i4Var = new i4();
                        i4Var.b(m8Var);
                        this.f10484c.add(i4Var);
                    }
                    m8Var.i();
                    m8Var.g();
                }
                p8.a(m8Var, b2);
                m8Var.g();
            } else {
                if (b2 == 11) {
                    this.f10483b = m8Var.m5851a();
                    m8Var.g();
                }
                p8.a(m8Var, b2);
                m8Var.g();
            }
        }
    }

    public boolean b() {
        return this.f10483b != null;
    }

    public boolean c() {
        return this.f10484c != null;
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof j4)) {
            return m5803a((j4) obj);
        }
        return false;
    }

    public int hashCode() {
        return 0;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("StatsEvents(");
        sb.append("uuid:");
        String str = this.f10482a;
        if (str == null) {
            sb.append("null");
        } else {
            sb.append(str);
        }
        if (b()) {
            sb.append(", ");
            sb.append("operator:");
            String str2 = this.f10483b;
            if (str2 == null) {
                sb.append("null");
            } else {
                sb.append(str2);
            }
        }
        sb.append(", ");
        sb.append("events:");
        List<i4> list = this.f10484c;
        if (list == null) {
            sb.append("null");
        } else {
            sb.append(list);
        }
        sb.append(")");
        return sb.toString();
    }
}
