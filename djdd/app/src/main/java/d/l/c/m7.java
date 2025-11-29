package d.l.c;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public class m7 implements a8<m7, Object>, Serializable, Cloneable {

    /* renamed from: b  reason: collision with root package name */
    private static final r8 f10646b = new r8("XmPushActionCustomConfig");

    /* renamed from: c  reason: collision with root package name */
    private static final i8 f10647c = new i8("", (byte) 15, 1);

    /* renamed from: a  reason: collision with root package name */
    public List<z6> f10648a;

    /* renamed from: a */
    public int compareTo(m7 m7Var) {
        int a2;
        if (!m7.class.equals(m7Var.getClass())) {
            return m7.class.getName().compareTo(m7Var.getClass().getName());
        }
        int compareTo = Boolean.valueOf(m5842a()).compareTo(Boolean.valueOf(m7Var.m5842a()));
        if (compareTo != 0) {
            return compareTo;
        }
        if (!m5842a() || (a2 = b8.a(this.f10648a, m7Var.f10648a)) == 0) {
            return 0;
        }
        return a2;
    }

    public List<z6> a() {
        return this.f10648a;
    }

    /* renamed from: a  reason: collision with other method in class */
    public void m5841a() {
        if (this.f10648a == null) {
            throw new n8("Required field 'customConfigs' was not present! Struct: " + toString());
        }
    }

    @Override // d.l.c.a8
    public void a(m8 m8Var) {
        m5841a();
        m8Var.a(f10646b);
        if (this.f10648a != null) {
            m8Var.a(f10647c);
            m8Var.a(new k8((byte) 12, this.f10648a.size()));
            for (z6 z6Var : this.f10648a) {
                z6Var.a(m8Var);
            }
            m8Var.e();
            m8Var.b();
        }
        m8Var.c();
        m8Var.m5854a();
    }

    /* renamed from: a  reason: collision with other method in class */
    public boolean m5842a() {
        return this.f10648a != null;
    }

    /* renamed from: a  reason: collision with other method in class */
    public boolean m5843a(m7 m7Var) {
        if (m7Var == null) {
            return false;
        }
        boolean a2 = m5842a();
        boolean a3 = m7Var.m5842a();
        if (a2 || a3) {
            return a2 && a3 && this.f10648a.equals(m7Var.f10648a);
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
                m5841a();
                return;
            }
            if (a2.f10370c == 1 && b2 == 15) {
                k8 a3 = m8Var.m5847a();
                this.f10648a = new ArrayList(a3.f10550b);
                for (int i2 = 0; i2 < a3.f10550b; i2++) {
                    z6 z6Var = new z6();
                    z6Var.b(m8Var);
                    this.f10648a.add(z6Var);
                }
                m8Var.i();
            } else {
                p8.a(m8Var, b2);
            }
            m8Var.g();
        }
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof m7)) {
            return m5843a((m7) obj);
        }
        return false;
    }

    public int hashCode() {
        return 0;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("XmPushActionCustomConfig(");
        sb.append("customConfigs:");
        List<z6> list = this.f10648a;
        if (list == null) {
            sb.append("null");
        } else {
            sb.append(list);
        }
        sb.append(")");
        return sb.toString();
    }
}
