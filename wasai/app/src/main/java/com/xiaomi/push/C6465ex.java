package com.xiaomi.push;

import java.io.Serializable;
import java.util.BitSet;

/* renamed from: com.xiaomi.push.ex */
/* loaded from: classes2.dex */
public class C6465ex implements AbstractC6582iq<C6465ex, Object>, Serializable, Cloneable {

    /* renamed from: a */
    public byte f24549a;

    /* renamed from: a */
    public int f24550a;

    /* renamed from: a */
    public String f24551a;

    /* renamed from: a */
    private BitSet f24552a = new BitSet(6);

    /* renamed from: b */
    public int f24553b;

    /* renamed from: b */
    public String f24554b;

    /* renamed from: c */
    public int f24555c;

    /* renamed from: c */
    public String f24556c;

    /* renamed from: d */
    public int f24557d;

    /* renamed from: d */
    public String f24558d;

    /* renamed from: e */
    public int f24559e;

    /* renamed from: a */
    private static final C6604jg f24539a = new C6604jg("StatsEvent");

    /* renamed from: a */
    private static final C6592iy f24538a = new C6592iy("", (byte) 3, 1);

    /* renamed from: b */
    private static final C6592iy f24540b = new C6592iy("", (byte) 8, 2);

    /* renamed from: c */
    private static final C6592iy f24541c = new C6592iy("", (byte) 8, 3);

    /* renamed from: d */
    private static final C6592iy f24542d = new C6592iy("", (byte) 11, 4);

    /* renamed from: e */
    private static final C6592iy f24543e = new C6592iy("", (byte) 11, 5);

    /* renamed from: f */
    private static final C6592iy f24544f = new C6592iy("", (byte) 8, 6);

    /* renamed from: g */
    private static final C6592iy f24545g = new C6592iy("", (byte) 11, 7);

    /* renamed from: h */
    private static final C6592iy f24546h = new C6592iy("", (byte) 11, 8);

    /* renamed from: i */
    private static final C6592iy f24547i = new C6592iy("", (byte) 8, 9);

    /* renamed from: j */
    private static final C6592iy f24548j = new C6592iy("", (byte) 8, 10);

    /* renamed from: a */
    public int compareTo(C6465ex exVar) {
        int a;
        int a2;
        int a3;
        int a4;
        int a5;
        int a6;
        int a7;
        int a8;
        int a9;
        int a10;
        if (!getClass().equals(exVar.getClass())) {
            return getClass().getName().compareTo(exVar.getClass().getName());
        }
        int compareTo = Boolean.valueOf(m1978a()).compareTo(Boolean.valueOf(exVar.m1978a()));
        if (compareTo != 0) {
            return compareTo;
        }
        if (m1978a() && (a10 = C6583ir.m1012a(this.f24549a, exVar.f24549a)) != 0) {
            return a10;
        }
        int compareTo2 = Boolean.valueOf(m1971b()).compareTo(Boolean.valueOf(exVar.m1971b()));
        if (compareTo2 != 0) {
            return compareTo2;
        }
        if (m1971b() && (a9 = C6583ir.m1011a(this.f24550a, exVar.f24550a)) != 0) {
            return a9;
        }
        int compareTo3 = Boolean.valueOf(m1967c()).compareTo(Boolean.valueOf(exVar.m1967c()));
        if (compareTo3 != 0) {
            return compareTo3;
        }
        if (m1967c() && (a8 = C6583ir.m1011a(this.f24553b, exVar.f24553b)) != 0) {
            return a8;
        }
        int compareTo4 = Boolean.valueOf(m1963d()).compareTo(Boolean.valueOf(exVar.m1963d()));
        if (compareTo4 != 0) {
            return compareTo4;
        }
        if (m1963d() && (a7 = C6583ir.m1008a(this.f24551a, exVar.f24551a)) != 0) {
            return a7;
        }
        int compareTo5 = Boolean.valueOf(m1959e()).compareTo(Boolean.valueOf(exVar.m1959e()));
        if (compareTo5 != 0) {
            return compareTo5;
        }
        if (m1959e() && (a6 = C6583ir.m1008a(this.f24554b, exVar.f24554b)) != 0) {
            return a6;
        }
        int compareTo6 = Boolean.valueOf(m1957f()).compareTo(Boolean.valueOf(exVar.m1957f()));
        if (compareTo6 != 0) {
            return compareTo6;
        }
        if (m1957f() && (a5 = C6583ir.m1011a(this.f24555c, exVar.f24555c)) != 0) {
            return a5;
        }
        int compareTo7 = Boolean.valueOf(m1955g()).compareTo(Boolean.valueOf(exVar.m1955g()));
        if (compareTo7 != 0) {
            return compareTo7;
        }
        if (m1955g() && (a4 = C6583ir.m1008a(this.f24556c, exVar.f24556c)) != 0) {
            return a4;
        }
        int compareTo8 = Boolean.valueOf(m1954h()).compareTo(Boolean.valueOf(exVar.m1954h()));
        if (compareTo8 != 0) {
            return compareTo8;
        }
        if (m1954h() && (a3 = C6583ir.m1008a(this.f24558d, exVar.f24558d)) != 0) {
            return a3;
        }
        int compareTo9 = Boolean.valueOf(m1953i()).compareTo(Boolean.valueOf(exVar.m1953i()));
        if (compareTo9 != 0) {
            return compareTo9;
        }
        if (m1953i() && (a2 = C6583ir.m1011a(this.f24557d, exVar.f24557d)) != 0) {
            return a2;
        }
        int compareTo10 = Boolean.valueOf(m1952j()).compareTo(Boolean.valueOf(exVar.m1952j()));
        if (compareTo10 != 0) {
            return compareTo10;
        }
        if (!m1952j() || (a = C6583ir.m1011a(this.f24559e, exVar.f24559e)) == 0) {
            return 0;
        }
        return a;
    }

    /* renamed from: a */
    public C6465ex m1977a(byte b) {
        this.f24549a = b;
        m1972a(true);
        return this;
    }

    /* renamed from: a */
    public C6465ex m1976a(int i) {
        this.f24550a = i;
        m1968b(true);
        return this;
    }

    /* renamed from: a */
    public C6465ex m1973a(String str) {
        this.f24551a = str;
        return this;
    }

    /* renamed from: a */
    public void m1979a() {
        if (this.f24551a == null) {
            throw new C6600jc("Required field 'connpt' was not present! Struct: " + toString());
        }
    }

    @Override // com.xiaomi.push.AbstractC6582iq
    /* renamed from: a */
    public void mo1015a(AbstractC6599jb jbVar) {
        jbVar.m978a();
        while (true) {
            C6592iy a = jbVar.m982a();
            if (a.f25701a == 0) {
                jbVar.mo957f();
                if (!m1978a()) {
                    throw new C6600jc("Required field 'chid' was not found in serialized data! Struct: " + toString());
                } else if (!m1971b()) {
                    throw new C6600jc("Required field 'type' was not found in serialized data! Struct: " + toString());
                } else if (m1967c()) {
                    m1979a();
                    return;
                } else {
                    throw new C6600jc("Required field 'value' was not found in serialized data! Struct: " + toString());
                }
            } else {
                switch (a.f25703a) {
                    case 1:
                        if (a.f25701a == 3) {
                            this.f24549a = jbVar.mo26354a();
                            m1972a(true);
                            continue;
                            jbVar.mo956g();
                        }
                        break;
                    case 2:
                        if (a.f25701a == 8) {
                            this.f24550a = jbVar.m984a();
                            m1968b(true);
                            continue;
                            jbVar.mo956g();
                        }
                        break;
                    case 3:
                        if (a.f25701a == 8) {
                            this.f24553b = jbVar.m984a();
                            m1964c(true);
                            continue;
                            jbVar.mo956g();
                        }
                        break;
                    case 4:
                        if (a.f25701a == 11) {
                            this.f24551a = jbVar.m977a();
                            continue;
                            jbVar.mo956g();
                        }
                        break;
                    case 5:
                        if (a.f25701a == 11) {
                            this.f24554b = jbVar.m977a();
                            continue;
                            jbVar.mo956g();
                        }
                        break;
                    case 6:
                        if (a.f25701a == 8) {
                            this.f24555c = jbVar.m984a();
                            m1960d(true);
                            continue;
                            jbVar.mo956g();
                        }
                        break;
                    case 7:
                        if (a.f25701a == 11) {
                            this.f24556c = jbVar.m977a();
                            continue;
                            jbVar.mo956g();
                        }
                        break;
                    case 8:
                        if (a.f25701a == 11) {
                            this.f24558d = jbVar.m977a();
                            continue;
                            jbVar.mo956g();
                        }
                        break;
                    case 9:
                        if (a.f25701a == 8) {
                            this.f24557d = jbVar.m984a();
                            m1958e(true);
                            continue;
                            jbVar.mo956g();
                        }
                        break;
                    case 10:
                        if (a.f25701a == 8) {
                            this.f24559e = jbVar.m984a();
                            m1956f(true);
                            continue;
                            jbVar.mo956g();
                        }
                        break;
                }
                C6602je.m951a(jbVar, a.f25701a);
                jbVar.mo956g();
            }
        }
    }

    /* renamed from: a */
    public void m1972a(boolean z) {
        this.f24552a.set(0, z);
    }

    /* renamed from: a */
    public boolean m1978a() {
        return this.f24552a.get(0);
    }

    /* renamed from: a */
    public boolean m1974a(C6465ex exVar) {
        if (exVar == null || this.f24549a != exVar.f24549a || this.f24550a != exVar.f24550a || this.f24553b != exVar.f24553b) {
            return false;
        }
        boolean d = m1963d();
        boolean d2 = exVar.m1963d();
        if ((d || d2) && (!d || !d2 || !this.f24551a.equals(exVar.f24551a))) {
            return false;
        }
        boolean e = m1959e();
        boolean e2 = exVar.m1959e();
        if ((e || e2) && (!e || !e2 || !this.f24554b.equals(exVar.f24554b))) {
            return false;
        }
        boolean f = m1957f();
        boolean f2 = exVar.m1957f();
        if ((f || f2) && (!f || !f2 || this.f24555c != exVar.f24555c)) {
            return false;
        }
        boolean g = m1955g();
        boolean g2 = exVar.m1955g();
        if ((g || g2) && (!g || !g2 || !this.f24556c.equals(exVar.f24556c))) {
            return false;
        }
        boolean h = m1954h();
        boolean h2 = exVar.m1954h();
        if ((h || h2) && (!h || !h2 || !this.f24558d.equals(exVar.f24558d))) {
            return false;
        }
        boolean i = m1953i();
        boolean i2 = exVar.m1953i();
        if ((i || i2) && (!i || !i2 || this.f24557d != exVar.f24557d)) {
            return false;
        }
        boolean j = m1952j();
        boolean j2 = exVar.m1952j();
        if (j || j2) {
            return j && j2 && this.f24559e == exVar.f24559e;
        }
        return true;
    }

    /* renamed from: b */
    public C6465ex m1970b(int i) {
        this.f24553b = i;
        m1964c(true);
        return this;
    }

    /* renamed from: b */
    public C6465ex m1969b(String str) {
        this.f24554b = str;
        return this;
    }

    @Override // com.xiaomi.push.AbstractC6582iq
    /* renamed from: b */
    public void mo1014b(AbstractC6599jb jbVar) {
        m1979a();
        jbVar.mo966a(f24539a);
        jbVar.mo969a(f24538a);
        jbVar.mo972a(this.f24549a);
        jbVar.mo961b();
        jbVar.mo969a(f24540b);
        jbVar.mo26351a(this.f24550a);
        jbVar.mo961b();
        jbVar.mo969a(f24541c);
        jbVar.mo26351a(this.f24553b);
        jbVar.mo961b();
        if (this.f24551a != null) {
            jbVar.mo969a(f24542d);
            jbVar.mo965a(this.f24551a);
            jbVar.mo961b();
        }
        if (this.f24554b != null && m1959e()) {
            jbVar.mo969a(f24543e);
            jbVar.mo965a(this.f24554b);
            jbVar.mo961b();
        }
        if (m1957f()) {
            jbVar.mo969a(f24544f);
            jbVar.mo26351a(this.f24555c);
            jbVar.mo961b();
        }
        if (this.f24556c != null && m1955g()) {
            jbVar.mo969a(f24545g);
            jbVar.mo965a(this.f24556c);
            jbVar.mo961b();
        }
        if (this.f24558d != null && m1954h()) {
            jbVar.mo969a(f24546h);
            jbVar.mo965a(this.f24558d);
            jbVar.mo961b();
        }
        if (m1953i()) {
            jbVar.mo969a(f24547i);
            jbVar.mo26351a(this.f24557d);
            jbVar.mo961b();
        }
        if (m1952j()) {
            jbVar.mo969a(f24548j);
            jbVar.mo26351a(this.f24559e);
            jbVar.mo961b();
        }
        jbVar.mo960c();
        jbVar.m974a();
    }

    /* renamed from: b */
    public void m1968b(boolean z) {
        this.f24552a.set(1, z);
    }

    /* renamed from: b */
    public boolean m1971b() {
        return this.f24552a.get(1);
    }

    /* renamed from: c */
    public C6465ex m1966c(int i) {
        this.f24555c = i;
        m1960d(true);
        return this;
    }

    /* renamed from: c */
    public C6465ex m1965c(String str) {
        this.f24556c = str;
        return this;
    }

    /* renamed from: c */
    public void m1964c(boolean z) {
        this.f24552a.set(2, z);
    }

    /* renamed from: c */
    public boolean m1967c() {
        return this.f24552a.get(2);
    }

    /* renamed from: d */
    public C6465ex m1962d(int i) {
        this.f24557d = i;
        m1958e(true);
        return this;
    }

    /* renamed from: d */
    public C6465ex m1961d(String str) {
        this.f24558d = str;
        return this;
    }

    /* renamed from: d */
    public void m1960d(boolean z) {
        this.f24552a.set(3, z);
    }

    /* renamed from: d */
    public boolean m1963d() {
        return this.f24551a != null;
    }

    /* renamed from: e */
    public void m1958e(boolean z) {
        this.f24552a.set(4, z);
    }

    /* renamed from: e */
    public boolean m1959e() {
        return this.f24554b != null;
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof C6465ex)) {
            return m1974a((C6465ex) obj);
        }
        return false;
    }

    /* renamed from: f */
    public void m1956f(boolean z) {
        this.f24552a.set(5, z);
    }

    /* renamed from: f */
    public boolean m1957f() {
        return this.f24552a.get(3);
    }

    /* renamed from: g */
    public boolean m1955g() {
        return this.f24556c != null;
    }

    /* renamed from: h */
    public boolean m1954h() {
        return this.f24558d != null;
    }

    public int hashCode() {
        return 0;
    }

    /* renamed from: i */
    public boolean m1953i() {
        return this.f24552a.get(4);
    }

    /* renamed from: j */
    public boolean m1952j() {
        return this.f24552a.get(5);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("StatsEvent(");
        sb.append("chid:");
        sb.append((int) this.f24549a);
        sb.append(", ");
        sb.append("type:");
        sb.append(this.f24550a);
        sb.append(", ");
        sb.append("value:");
        sb.append(this.f24553b);
        sb.append(", ");
        sb.append("connpt:");
        String str = this.f24551a;
        if (str == null) {
            str = "null";
        }
        sb.append(str);
        if (m1959e()) {
            sb.append(", ");
            sb.append("host:");
            String str2 = this.f24554b;
            if (str2 == null) {
                str2 = "null";
            }
            sb.append(str2);
        }
        if (m1957f()) {
            sb.append(", ");
            sb.append("subvalue:");
            sb.append(this.f24555c);
        }
        if (m1955g()) {
            sb.append(", ");
            sb.append("annotation:");
            String str3 = this.f24556c;
            if (str3 == null) {
                str3 = "null";
            }
            sb.append(str3);
        }
        if (m1954h()) {
            sb.append(", ");
            sb.append("user:");
            String str4 = this.f24558d;
            if (str4 == null) {
                str4 = "null";
            }
            sb.append(str4);
        }
        if (m1953i()) {
            sb.append(", ");
            sb.append("time:");
            sb.append(this.f24557d);
        }
        if (m1952j()) {
            sb.append(", ");
            sb.append("clientIp:");
            sb.append(this.f24559e);
        }
        sb.append(")");
        return sb.toString();
    }
}
