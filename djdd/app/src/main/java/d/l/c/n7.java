package d.l.c;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public class n7 implements a8<n7, Object>, Serializable, Cloneable {

    /* renamed from: b  reason: collision with root package name */
    private static final r8 f10669b = new r8("XmPushActionNormalConfig");

    /* renamed from: c  reason: collision with root package name */
    private static final i8 f10670c = new i8("", (byte) 15, 1);

    /* renamed from: a  reason: collision with root package name */
    public List<x6> f10671a;

    /* renamed from: a */
    public int compareTo(n7 n7Var) {
        int a2;
        if (!n7.class.equals(n7Var.getClass())) {
            return n7.class.getName().compareTo(n7Var.getClass().getName());
        }
        int compareTo = Boolean.valueOf(m5859a()).compareTo(Boolean.valueOf(n7Var.m5859a()));
        if (compareTo != 0) {
            return compareTo;
        }
        if (!m5859a() || (a2 = b8.a(this.f10671a, n7Var.f10671a)) == 0) {
            return 0;
        }
        return a2;
    }

    public List<x6> a() {
        return this.f10671a;
    }

    /* renamed from: a  reason: collision with other method in class */
    public void m5858a() {
        if (this.f10671a == null) {
            throw new n8("Required field 'normalConfigs' was not present! Struct: " + toString());
        }
    }

    @Override // d.l.c.a8
    public void a(m8 m8Var) {
        m5858a();
        m8Var.a(f10669b);
        if (this.f10671a != null) {
            m8Var.a(f10670c);
            m8Var.a(new k8((byte) 12, this.f10671a.size()));
            for (x6 x6Var : this.f10671a) {
                x6Var.a(m8Var);
            }
            m8Var.e();
            m8Var.b();
        }
        m8Var.c();
        m8Var.m5854a();
    }

    /* renamed from: a  reason: collision with other method in class */
    public boolean m5859a() {
        return this.f10671a != null;
    }

    /* renamed from: a  reason: collision with other method in class */
    public boolean m5860a(n7 n7Var) {
        if (n7Var == null) {
            return false;
        }
        boolean a2 = m5859a();
        boolean a3 = n7Var.m5859a();
        if (a2 || a3) {
            return a2 && a3 && this.f10671a.equals(n7Var.f10671a);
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
                m5858a();
                return;
            }
            if (a2.f10370c == 1 && b2 == 15) {
                k8 a3 = m8Var.m5847a();
                this.f10671a = new ArrayList(a3.f10550b);
                for (int i2 = 0; i2 < a3.f10550b; i2++) {
                    x6 x6Var = new x6();
                    x6Var.b(m8Var);
                    this.f10671a.add(x6Var);
                }
                m8Var.i();
            } else {
                p8.a(m8Var, b2);
            }
            m8Var.g();
        }
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof n7)) {
            return m5860a((n7) obj);
        }
        return false;
    }

    public int hashCode() {
        return 0;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("XmPushActionNormalConfig(");
        sb.append("normalConfigs:");
        List<x6> list = this.f10671a;
        if (list == null) {
            sb.append("null");
        } else {
            sb.append(list);
        }
        sb.append(")");
        return sb.toString();
    }
}
