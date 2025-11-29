package d.l.c;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public class h7 implements a8<h7, Object>, Serializable, Cloneable {

    /* renamed from: b  reason: collision with root package name */
    private static final r8 f10307b = new r8("XmPushActionCollectData");

    /* renamed from: c  reason: collision with root package name */
    private static final i8 f10308c = new i8("", (byte) 15, 1);

    /* renamed from: a  reason: collision with root package name */
    public List<w6> f10309a;

    /* renamed from: a */
    public int compareTo(h7 h7Var) {
        int a2;
        if (!h7.class.equals(h7Var.getClass())) {
            return h7.class.getName().compareTo(h7Var.getClass().getName());
        }
        int compareTo = Boolean.valueOf(m5720a()).compareTo(Boolean.valueOf(h7Var.m5720a()));
        if (compareTo != 0) {
            return compareTo;
        }
        if (!m5720a() || (a2 = b8.a(this.f10309a, h7Var.f10309a)) == 0) {
            return 0;
        }
        return a2;
    }

    public h7 a(List<w6> list) {
        this.f10309a = list;
        return this;
    }

    public void a() {
        if (this.f10309a == null) {
            throw new n8("Required field 'dataCollectionItems' was not present! Struct: " + toString());
        }
    }

    @Override // d.l.c.a8
    public void a(m8 m8Var) {
        a();
        m8Var.a(f10307b);
        if (this.f10309a != null) {
            m8Var.a(f10308c);
            m8Var.a(new k8((byte) 12, this.f10309a.size()));
            for (w6 w6Var : this.f10309a) {
                w6Var.a(m8Var);
            }
            m8Var.e();
            m8Var.b();
        }
        m8Var.c();
        m8Var.m5854a();
    }

    /* renamed from: a  reason: collision with other method in class */
    public boolean m5720a() {
        return this.f10309a != null;
    }

    /* renamed from: a  reason: collision with other method in class */
    public boolean m5721a(h7 h7Var) {
        if (h7Var == null) {
            return false;
        }
        boolean a2 = m5720a();
        boolean a3 = h7Var.m5720a();
        if (a2 || a3) {
            return a2 && a3 && this.f10309a.equals(h7Var.f10309a);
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
            if (a2.f10370c == 1 && b2 == 15) {
                k8 a3 = m8Var.m5847a();
                this.f10309a = new ArrayList(a3.f10550b);
                for (int i2 = 0; i2 < a3.f10550b; i2++) {
                    w6 w6Var = new w6();
                    w6Var.b(m8Var);
                    this.f10309a.add(w6Var);
                }
                m8Var.i();
            } else {
                p8.a(m8Var, b2);
            }
            m8Var.g();
        }
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof h7)) {
            return m5721a((h7) obj);
        }
        return false;
    }

    public int hashCode() {
        return 0;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("XmPushActionCollectData(");
        sb.append("dataCollectionItems:");
        List<w6> list = this.f10309a;
        if (list == null) {
            sb.append("null");
        } else {
            sb.append(list);
        }
        sb.append(")");
        return sb.toString();
    }
}
