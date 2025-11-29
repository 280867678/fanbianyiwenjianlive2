package d.l.c;

import java.io.Serializable;
import java.util.BitSet;

/* loaded from: classes.dex */
public class g7 implements a8<g7, Object>, Serializable, Cloneable {

    /* renamed from: d  reason: collision with root package name */
    private static final r8 f10252d = new r8("XmPushActionCheckClientInfo");

    /* renamed from: e  reason: collision with root package name */
    private static final i8 f10253e = new i8("", (byte) 8, 1);

    /* renamed from: f  reason: collision with root package name */
    private static final i8 f10254f = new i8("", (byte) 8, 2);

    /* renamed from: a  reason: collision with root package name */
    public int f10255a;

    /* renamed from: b  reason: collision with root package name */
    public int f10256b;

    /* renamed from: c  reason: collision with root package name */
    private BitSet f10257c = new BitSet(2);

    /* renamed from: a */
    public int compareTo(g7 g7Var) {
        int a2;
        int a3;
        if (!g7.class.equals(g7Var.getClass())) {
            return g7.class.getName().compareTo(g7Var.getClass().getName());
        }
        int compareTo = Boolean.valueOf(m5711a()).compareTo(Boolean.valueOf(g7Var.m5711a()));
        if (compareTo != 0) {
            return compareTo;
        }
        if (m5711a() && (a3 = b8.a(this.f10255a, g7Var.f10255a)) != 0) {
            return a3;
        }
        int compareTo2 = Boolean.valueOf(b()).compareTo(Boolean.valueOf(g7Var.b()));
        if (compareTo2 != 0) {
            return compareTo2;
        }
        if (!b() || (a2 = b8.a(this.f10256b, g7Var.f10256b)) == 0) {
            return 0;
        }
        return a2;
    }

    public g7 a(int i2) {
        this.f10255a = i2;
        a(true);
        return this;
    }

    public void a() {
    }

    @Override // d.l.c.a8
    public void a(m8 m8Var) {
        a();
        m8Var.a(f10252d);
        m8Var.a(f10253e);
        m8Var.mo5728a(this.f10255a);
        m8Var.b();
        m8Var.a(f10254f);
        m8Var.mo5728a(this.f10256b);
        m8Var.b();
        m8Var.c();
        m8Var.m5854a();
    }

    public void a(boolean z) {
        this.f10257c.set(0, z);
    }

    /* renamed from: a  reason: collision with other method in class */
    public boolean m5711a() {
        return this.f10257c.get(0);
    }

    /* renamed from: a  reason: collision with other method in class */
    public boolean m5712a(g7 g7Var) {
        return g7Var != null && this.f10255a == g7Var.f10255a && this.f10256b == g7Var.f10256b;
    }

    public g7 b(int i2) {
        this.f10256b = i2;
        b(true);
        return this;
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
            if (s != 1) {
                if (s == 2 && b2 == 8) {
                    this.f10256b = m8Var.m5844a();
                    b(true);
                    m8Var.g();
                }
                p8.a(m8Var, b2);
                m8Var.g();
            } else {
                if (b2 == 8) {
                    this.f10255a = m8Var.m5844a();
                    a(true);
                    m8Var.g();
                }
                p8.a(m8Var, b2);
                m8Var.g();
            }
        }
        m8Var.f();
        if (!m5711a()) {
            throw new n8("Required field 'miscConfigVersion' was not found in serialized data! Struct: " + toString());
        } else if (b()) {
            a();
        } else {
            throw new n8("Required field 'pluginConfigVersion' was not found in serialized data! Struct: " + toString());
        }
    }

    public void b(boolean z) {
        this.f10257c.set(1, z);
    }

    public boolean b() {
        return this.f10257c.get(1);
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof g7)) {
            return m5712a((g7) obj);
        }
        return false;
    }

    public int hashCode() {
        return 0;
    }

    public String toString() {
        return "XmPushActionCheckClientInfo(miscConfigVersion:" + this.f10255a + ", pluginConfigVersion:" + this.f10256b + ")";
    }
}
