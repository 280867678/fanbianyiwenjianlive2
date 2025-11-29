package d.l.c;

import java.io.Serializable;
import java.util.BitSet;

/* loaded from: classes.dex */
public class w6 implements a8<w6, Object>, Serializable, Cloneable {

    /* renamed from: e  reason: collision with root package name */
    private static final r8 f10969e = new r8("DataCollectionItem");

    /* renamed from: f  reason: collision with root package name */
    private static final i8 f10970f = new i8("", (byte) 10, 1);

    /* renamed from: g  reason: collision with root package name */
    private static final i8 f10971g = new i8("", (byte) 8, 2);

    /* renamed from: h  reason: collision with root package name */
    private static final i8 f10972h = new i8("", (byte) 11, 3);

    /* renamed from: a  reason: collision with root package name */
    public long f10973a;

    /* renamed from: b  reason: collision with root package name */
    public q6 f10974b;

    /* renamed from: c  reason: collision with root package name */
    public String f10975c;

    /* renamed from: d  reason: collision with root package name */
    private BitSet f10976d = new BitSet(1);

    /* renamed from: a */
    public int compareTo(w6 w6Var) {
        int a2;
        int a3;
        int a4;
        if (!w6.class.equals(w6Var.getClass())) {
            return w6.class.getName().compareTo(w6Var.getClass().getName());
        }
        int compareTo = Boolean.valueOf(m5963a()).compareTo(Boolean.valueOf(w6Var.m5963a()));
        if (compareTo != 0) {
            return compareTo;
        }
        if (m5963a() && (a4 = b8.a(this.f10973a, w6Var.f10973a)) != 0) {
            return a4;
        }
        int compareTo2 = Boolean.valueOf(b()).compareTo(Boolean.valueOf(w6Var.b()));
        if (compareTo2 != 0) {
            return compareTo2;
        }
        if (b() && (a3 = b8.a(this.f10974b, w6Var.f10974b)) != 0) {
            return a3;
        }
        int compareTo3 = Boolean.valueOf(c()).compareTo(Boolean.valueOf(w6Var.c()));
        if (compareTo3 != 0) {
            return compareTo3;
        }
        if (!c() || (a2 = b8.a(this.f10975c, w6Var.f10975c)) == 0) {
            return 0;
        }
        return a2;
    }

    public w6 a(long j2) {
        this.f10973a = j2;
        a(true);
        return this;
    }

    public w6 a(q6 q6Var) {
        this.f10974b = q6Var;
        return this;
    }

    public w6 a(String str) {
        this.f10975c = str;
        return this;
    }

    public String a() {
        return this.f10975c;
    }

    /* renamed from: a  reason: collision with other method in class */
    public void m5962a() {
        if (this.f10974b == null) {
            throw new n8("Required field 'collectionType' was not present! Struct: " + toString());
        } else if (this.f10975c == null) {
            throw new n8("Required field 'content' was not present! Struct: " + toString());
        }
    }

    @Override // d.l.c.a8
    public void a(m8 m8Var) {
        m5962a();
        m8Var.a(f10969e);
        m8Var.a(f10970f);
        m8Var.a(this.f10973a);
        m8Var.b();
        if (this.f10974b != null) {
            m8Var.a(f10971g);
            m8Var.mo5728a(this.f10974b.a());
            m8Var.b();
        }
        if (this.f10975c != null) {
            m8Var.a(f10972h);
            m8Var.a(this.f10975c);
            m8Var.b();
        }
        m8Var.c();
        m8Var.m5854a();
    }

    public void a(boolean z) {
        this.f10976d.set(0, z);
    }

    /* renamed from: a  reason: collision with other method in class */
    public boolean m5963a() {
        return this.f10976d.get(0);
    }

    /* renamed from: a  reason: collision with other method in class */
    public boolean m5964a(w6 w6Var) {
        if (w6Var == null || this.f10973a != w6Var.f10973a) {
            return false;
        }
        boolean b2 = b();
        boolean b3 = w6Var.b();
        if ((b2 || b3) && (!b2 || !b3 || !this.f10974b.equals(w6Var.f10974b))) {
            return false;
        }
        boolean c2 = c();
        boolean c3 = w6Var.c();
        if (c2 || c3) {
            return c2 && c3 && this.f10975c.equals(w6Var.f10975c);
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
                    this.f10973a = m8Var.m5845a();
                    a(true);
                    m8Var.g();
                }
                p8.a(m8Var, b2);
                m8Var.g();
            } else if (s != 2) {
                if (s == 3 && b2 == 11) {
                    this.f10975c = m8Var.m5851a();
                    m8Var.g();
                }
                p8.a(m8Var, b2);
                m8Var.g();
            } else {
                if (b2 == 8) {
                    this.f10974b = q6.a(m8Var.m5844a());
                    m8Var.g();
                }
                p8.a(m8Var, b2);
                m8Var.g();
            }
        }
        m8Var.f();
        if (m5963a()) {
            m5962a();
            return;
        }
        throw new n8("Required field 'collectedAt' was not found in serialized data! Struct: " + toString());
    }

    public boolean b() {
        return this.f10974b != null;
    }

    public boolean c() {
        return this.f10975c != null;
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof w6)) {
            return m5964a((w6) obj);
        }
        return false;
    }

    public int hashCode() {
        return 0;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("DataCollectionItem(");
        sb.append("collectedAt:");
        sb.append(this.f10973a);
        sb.append(", ");
        sb.append("collectionType:");
        q6 q6Var = this.f10974b;
        if (q6Var == null) {
            sb.append("null");
        } else {
            sb.append(q6Var);
        }
        sb.append(", ");
        sb.append("content:");
        String str = this.f10975c;
        if (str == null) {
            sb.append("null");
        } else {
            sb.append(str);
        }
        sb.append(")");
        return sb.toString();
    }
}
