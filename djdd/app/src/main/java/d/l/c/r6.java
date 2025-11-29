package d.l.c;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public class r6 implements a8<r6, Object>, Serializable, Cloneable {

    /* renamed from: b  reason: collision with root package name */
    private static final r8 f10793b = new r8("ClientUploadData");

    /* renamed from: c  reason: collision with root package name */
    private static final i8 f10794c = new i8("", (byte) 15, 1);

    /* renamed from: a  reason: collision with root package name */
    public List<s6> f10795a;

    public int a() {
        List<s6> list = this.f10795a;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    /* renamed from: a */
    public int compareTo(r6 r6Var) {
        int a2;
        if (!r6.class.equals(r6Var.getClass())) {
            return r6.class.getName().compareTo(r6Var.getClass().getName());
        }
        int compareTo = Boolean.valueOf(m5892a()).compareTo(Boolean.valueOf(r6Var.m5892a()));
        if (compareTo != 0) {
            return compareTo;
        }
        if (!m5892a() || (a2 = b8.a(this.f10795a, r6Var.f10795a)) == 0) {
            return 0;
        }
        return a2;
    }

    /* renamed from: a  reason: collision with other method in class */
    public void m5891a() {
        if (this.f10795a == null) {
            throw new n8("Required field 'uploadDataItems' was not present! Struct: " + toString());
        }
    }

    @Override // d.l.c.a8
    public void a(m8 m8Var) {
        m5891a();
        m8Var.a(f10793b);
        if (this.f10795a != null) {
            m8Var.a(f10794c);
            m8Var.a(new k8((byte) 12, this.f10795a.size()));
            for (s6 s6Var : this.f10795a) {
                s6Var.a(m8Var);
            }
            m8Var.e();
            m8Var.b();
        }
        m8Var.c();
        m8Var.m5854a();
    }

    public void a(s6 s6Var) {
        if (this.f10795a == null) {
            this.f10795a = new ArrayList();
        }
        this.f10795a.add(s6Var);
    }

    /* renamed from: a  reason: collision with other method in class */
    public boolean m5892a() {
        return this.f10795a != null;
    }

    /* renamed from: a  reason: collision with other method in class */
    public boolean m5893a(r6 r6Var) {
        if (r6Var == null) {
            return false;
        }
        boolean a2 = m5892a();
        boolean a3 = r6Var.m5892a();
        if (a2 || a3) {
            return a2 && a3 && this.f10795a.equals(r6Var.f10795a);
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
                m5891a();
                return;
            }
            if (a2.f10370c == 1 && b2 == 15) {
                k8 a3 = m8Var.m5847a();
                this.f10795a = new ArrayList(a3.f10550b);
                for (int i2 = 0; i2 < a3.f10550b; i2++) {
                    s6 s6Var = new s6();
                    s6Var.b(m8Var);
                    this.f10795a.add(s6Var);
                }
                m8Var.i();
            } else {
                p8.a(m8Var, b2);
            }
            m8Var.g();
        }
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof r6)) {
            return m5893a((r6) obj);
        }
        return false;
    }

    public int hashCode() {
        return 0;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("ClientUploadData(");
        sb.append("uploadDataItems:");
        List<s6> list = this.f10795a;
        if (list == null) {
            sb.append("null");
        } else {
            sb.append(list);
        }
        sb.append(")");
        return sb.toString();
    }
}
