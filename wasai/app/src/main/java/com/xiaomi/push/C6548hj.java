package com.xiaomi.push;

import java.io.Serializable;
import java.util.BitSet;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.xiaomi.push.hj */
/* loaded from: classes2.dex */
public class C6548hj implements AbstractC6582iq<C6548hj, Object>, Serializable, Cloneable {

    /* renamed from: a */
    public long f24925a;

    /* renamed from: a */
    public String f24926a;

    /* renamed from: a */
    private BitSet f24927a = new BitSet(3);

    /* renamed from: a */
    public Map<String, String> f24928a;

    /* renamed from: a */
    public boolean f24929a;

    /* renamed from: b */
    public long f24930b;

    /* renamed from: b */
    public String f24931b;

    /* renamed from: c */
    public String f24932c;

    /* renamed from: d */
    public String f24933d;

    /* renamed from: e */
    public String f24934e;

    /* renamed from: f */
    public String f24935f;

    /* renamed from: g */
    public String f24936g;

    /* renamed from: a */
    private static final C6604jg f24914a = new C6604jg("ClientUploadDataItem");

    /* renamed from: a */
    private static final C6592iy f24913a = new C6592iy("", (byte) 11, 1);

    /* renamed from: b */
    private static final C6592iy f24915b = new C6592iy("", (byte) 11, 2);

    /* renamed from: c */
    private static final C6592iy f24916c = new C6592iy("", (byte) 11, 3);

    /* renamed from: d */
    private static final C6592iy f24917d = new C6592iy("", (byte) 10, 4);

    /* renamed from: e */
    private static final C6592iy f24918e = new C6592iy("", (byte) 10, 5);

    /* renamed from: f */
    private static final C6592iy f24919f = new C6592iy("", (byte) 2, 6);

    /* renamed from: g */
    private static final C6592iy f24920g = new C6592iy("", (byte) 11, 7);

    /* renamed from: h */
    private static final C6592iy f24921h = new C6592iy("", (byte) 11, 8);

    /* renamed from: i */
    private static final C6592iy f24922i = new C6592iy("", (byte) 11, 9);

    /* renamed from: j */
    private static final C6592iy f24923j = new C6592iy("", (byte) 13, 10);

    /* renamed from: k */
    private static final C6592iy f24924k = new C6592iy("", (byte) 11, 11);

    /* renamed from: a */
    public int compareTo(C6548hj hjVar) {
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
        int a11;
        if (!getClass().equals(hjVar.getClass())) {
            return getClass().getName().compareTo(hjVar.getClass().getName());
        }
        int compareTo = Boolean.valueOf(m1628a()).compareTo(Boolean.valueOf(hjVar.m1628a()));
        if (compareTo != 0) {
            return compareTo;
        }
        if (m1628a() && (a11 = C6583ir.m1008a(this.f24926a, hjVar.f24926a)) != 0) {
            return a11;
        }
        int compareTo2 = Boolean.valueOf(m1618b()).compareTo(Boolean.valueOf(hjVar.m1618b()));
        if (compareTo2 != 0) {
            return compareTo2;
        }
        if (m1618b() && (a10 = C6583ir.m1008a(this.f24931b, hjVar.f24931b)) != 0) {
            return a10;
        }
        int compareTo3 = Boolean.valueOf(m1613c()).compareTo(Boolean.valueOf(hjVar.m1613c()));
        if (compareTo3 != 0) {
            return compareTo3;
        }
        if (m1613c() && (a9 = C6583ir.m1008a(this.f24932c, hjVar.f24932c)) != 0) {
            return a9;
        }
        int compareTo4 = Boolean.valueOf(m1609d()).compareTo(Boolean.valueOf(hjVar.m1609d()));
        if (compareTo4 != 0) {
            return compareTo4;
        }
        if (m1609d() && (a8 = C6583ir.m1010a(this.f24925a, hjVar.f24925a)) != 0) {
            return a8;
        }
        int compareTo5 = Boolean.valueOf(m1606e()).compareTo(Boolean.valueOf(hjVar.m1606e()));
        if (compareTo5 != 0) {
            return compareTo5;
        }
        if (m1606e() && (a7 = C6583ir.m1010a(this.f24930b, hjVar.f24930b)) != 0) {
            return a7;
        }
        int compareTo6 = Boolean.valueOf(m1604f()).compareTo(Boolean.valueOf(hjVar.m1604f()));
        if (compareTo6 != 0) {
            return compareTo6;
        }
        if (m1604f() && (a6 = C6583ir.m998a(this.f24929a, hjVar.f24929a)) != 0) {
            return a6;
        }
        int compareTo7 = Boolean.valueOf(m1602g()).compareTo(Boolean.valueOf(hjVar.m1602g()));
        if (compareTo7 != 0) {
            return compareTo7;
        }
        if (m1602g() && (a5 = C6583ir.m1008a(this.f24933d, hjVar.f24933d)) != 0) {
            return a5;
        }
        int compareTo8 = Boolean.valueOf(m1600h()).compareTo(Boolean.valueOf(hjVar.m1600h()));
        if (compareTo8 != 0) {
            return compareTo8;
        }
        if (m1600h() && (a4 = C6583ir.m1008a(this.f24934e, hjVar.f24934e)) != 0) {
            return a4;
        }
        int compareTo9 = Boolean.valueOf(m1599i()).compareTo(Boolean.valueOf(hjVar.m1599i()));
        if (compareTo9 != 0) {
            return compareTo9;
        }
        if (m1599i() && (a3 = C6583ir.m1008a(this.f24935f, hjVar.f24935f)) != 0) {
            return a3;
        }
        int compareTo10 = Boolean.valueOf(m1598j()).compareTo(Boolean.valueOf(hjVar.m1598j()));
        if (compareTo10 != 0) {
            return compareTo10;
        }
        if (m1598j() && (a2 = C6583ir.m1001a(this.f24928a, hjVar.f24928a)) != 0) {
            return a2;
        }
        int compareTo11 = Boolean.valueOf(m1597k()).compareTo(Boolean.valueOf(hjVar.m1597k()));
        if (compareTo11 != 0) {
            return compareTo11;
        }
        if (!m1597k() || (a = C6583ir.m1008a(this.f24936g, hjVar.f24936g)) == 0) {
            return 0;
        }
        return a;
    }

    /* renamed from: a */
    public long m1632a() {
        return this.f24930b;
    }

    /* renamed from: a */
    public C6548hj m1627a(long j) {
        this.f24925a = j;
        m1620a(true);
        return this;
    }

    /* renamed from: a */
    public C6548hj m1624a(String str) {
        this.f24926a = str;
        return this;
    }

    /* renamed from: a */
    public C6548hj m1622a(Map<String, String> map) {
        this.f24928a = map;
        return this;
    }

    /* renamed from: a */
    public C6548hj m1621a(boolean z) {
        this.f24929a = z;
        m1611c(true);
        return this;
    }

    /* renamed from: a */
    public String m1631a() {
        return this.f24926a;
    }

    /* renamed from: a */
    public Map<String, String> m1630a() {
        return this.f24928a;
    }

    /* renamed from: a */
    public void m1629a() {
    }

    @Override // com.xiaomi.push.AbstractC6582iq
    /* renamed from: a */
    public void mo1015a(AbstractC6599jb jbVar) {
        jbVar.m978a();
        while (true) {
            C6592iy a = jbVar.m982a();
            if (a.f25701a == 0) {
                jbVar.mo957f();
                m1629a();
                return;
            }
            switch (a.f25703a) {
                case 1:
                    if (a.f25701a == 11) {
                        this.f24926a = jbVar.m977a();
                        continue;
                        jbVar.mo956g();
                    }
                    break;
                case 2:
                    if (a.f25701a == 11) {
                        this.f24931b = jbVar.m977a();
                        continue;
                        jbVar.mo956g();
                    }
                    break;
                case 3:
                    if (a.f25701a == 11) {
                        this.f24932c = jbVar.m977a();
                        continue;
                        jbVar.mo956g();
                    }
                    break;
                case 4:
                    if (a.f25701a == 10) {
                        this.f24925a = jbVar.m983a();
                        m1620a(true);
                        continue;
                        jbVar.mo956g();
                    }
                    break;
                case 5:
                    if (a.f25701a == 10) {
                        this.f24930b = jbVar.m983a();
                        m1615b(true);
                        continue;
                        jbVar.mo956g();
                    }
                    break;
                case 6:
                    if (a.f25701a == 2) {
                        this.f24929a = jbVar.m973a();
                        m1611c(true);
                        continue;
                        jbVar.mo956g();
                    }
                    break;
                case 7:
                    if (a.f25701a == 11) {
                        this.f24933d = jbVar.m977a();
                        continue;
                        jbVar.mo956g();
                    }
                    break;
                case 8:
                    if (a.f25701a == 11) {
                        this.f24934e = jbVar.m977a();
                        continue;
                        jbVar.mo956g();
                    }
                    break;
                case 9:
                    if (a.f25701a == 11) {
                        this.f24935f = jbVar.m977a();
                        continue;
                        jbVar.mo956g();
                    }
                    break;
                case 10:
                    if (a.f25701a == 13) {
                        C6598ja a2 = jbVar.m980a();
                        this.f24928a = new HashMap(a2.f25712a * 2);
                        for (int i = 0; i < a2.f25712a; i++) {
                            this.f24928a.put(jbVar.m977a(), jbVar.m977a());
                        }
                        jbVar.mo955h();
                        continue;
                        jbVar.mo956g();
                    }
                    break;
                case 11:
                    if (a.f25701a == 11) {
                        this.f24936g = jbVar.m977a();
                        continue;
                        jbVar.mo956g();
                    }
                    break;
            }
            C6602je.m951a(jbVar, a.f25701a);
            jbVar.mo956g();
        }
    }

    /* renamed from: a */
    public void m1623a(String str, String str2) {
        if (this.f24928a == null) {
            this.f24928a = new HashMap();
        }
        this.f24928a.put(str, str2);
    }

    /* renamed from: a */
    public void m1620a(boolean z) {
        this.f24927a.set(0, z);
    }

    /* renamed from: a */
    public boolean m1628a() {
        return this.f24926a != null;
    }

    /* renamed from: a */
    public boolean m1625a(C6548hj hjVar) {
        if (hjVar == null) {
            return false;
        }
        boolean a = m1628a();
        boolean a2 = hjVar.m1628a();
        if ((a || a2) && (!a || !a2 || !this.f24926a.equals(hjVar.f24926a))) {
            return false;
        }
        boolean b = m1618b();
        boolean b2 = hjVar.m1618b();
        if ((b || b2) && (!b || !b2 || !this.f24931b.equals(hjVar.f24931b))) {
            return false;
        }
        boolean c = m1613c();
        boolean c2 = hjVar.m1613c();
        if ((c || c2) && (!c || !c2 || !this.f24932c.equals(hjVar.f24932c))) {
            return false;
        }
        boolean d = m1609d();
        boolean d2 = hjVar.m1609d();
        if ((d || d2) && (!d || !d2 || this.f24925a != hjVar.f24925a)) {
            return false;
        }
        boolean e = m1606e();
        boolean e2 = hjVar.m1606e();
        if ((e || e2) && (!e || !e2 || this.f24930b != hjVar.f24930b)) {
            return false;
        }
        boolean f = m1604f();
        boolean f2 = hjVar.m1604f();
        if ((f || f2) && (!f || !f2 || this.f24929a != hjVar.f24929a)) {
            return false;
        }
        boolean g = m1602g();
        boolean g2 = hjVar.m1602g();
        if ((g || g2) && (!g || !g2 || !this.f24933d.equals(hjVar.f24933d))) {
            return false;
        }
        boolean h = m1600h();
        boolean h2 = hjVar.m1600h();
        if ((h || h2) && (!h || !h2 || !this.f24934e.equals(hjVar.f24934e))) {
            return false;
        }
        boolean i = m1599i();
        boolean i2 = hjVar.m1599i();
        if ((i || i2) && (!i || !i2 || !this.f24935f.equals(hjVar.f24935f))) {
            return false;
        }
        boolean j = m1598j();
        boolean j2 = hjVar.m1598j();
        if ((j || j2) && (!j || !j2 || !this.f24928a.equals(hjVar.f24928a))) {
            return false;
        }
        boolean k = m1597k();
        boolean k2 = hjVar.m1597k();
        if (k || k2) {
            return k && k2 && this.f24936g.equals(hjVar.f24936g);
        }
        return true;
    }

    /* renamed from: b */
    public C6548hj m1617b(long j) {
        this.f24930b = j;
        m1615b(true);
        return this;
    }

    /* renamed from: b */
    public C6548hj m1616b(String str) {
        this.f24931b = str;
        return this;
    }

    /* renamed from: b */
    public String m1619b() {
        return this.f24932c;
    }

    @Override // com.xiaomi.push.AbstractC6582iq
    /* renamed from: b */
    public void mo1014b(AbstractC6599jb jbVar) {
        m1629a();
        jbVar.mo966a(f24914a);
        if (this.f24926a != null && m1628a()) {
            jbVar.mo969a(f24913a);
            jbVar.mo965a(this.f24926a);
            jbVar.mo961b();
        }
        if (this.f24931b != null && m1618b()) {
            jbVar.mo969a(f24915b);
            jbVar.mo965a(this.f24931b);
            jbVar.mo961b();
        }
        if (this.f24932c != null && m1613c()) {
            jbVar.mo969a(f24916c);
            jbVar.mo965a(this.f24932c);
            jbVar.mo961b();
        }
        if (m1609d()) {
            jbVar.mo969a(f24917d);
            jbVar.mo970a(this.f24925a);
            jbVar.mo961b();
        }
        if (m1606e()) {
            jbVar.mo969a(f24918e);
            jbVar.mo970a(this.f24930b);
            jbVar.mo961b();
        }
        if (m1604f()) {
            jbVar.mo969a(f24919f);
            jbVar.mo962a(this.f24929a);
            jbVar.mo961b();
        }
        if (this.f24933d != null && m1602g()) {
            jbVar.mo969a(f24920g);
            jbVar.mo965a(this.f24933d);
            jbVar.mo961b();
        }
        if (this.f24934e != null && m1600h()) {
            jbVar.mo969a(f24921h);
            jbVar.mo965a(this.f24934e);
            jbVar.mo961b();
        }
        if (this.f24935f != null && m1599i()) {
            jbVar.mo969a(f24922i);
            jbVar.mo965a(this.f24935f);
            jbVar.mo961b();
        }
        if (this.f24928a != null && m1598j()) {
            jbVar.mo969a(f24923j);
            jbVar.mo967a(new C6598ja((byte) 11, (byte) 11, this.f24928a.size()));
            for (Map.Entry<String, String> entry : this.f24928a.entrySet()) {
                jbVar.mo965a(entry.getKey());
                jbVar.mo965a(entry.getValue());
            }
            jbVar.mo959d();
            jbVar.mo961b();
        }
        if (this.f24936g != null && m1597k()) {
            jbVar.mo969a(f24924k);
            jbVar.mo965a(this.f24936g);
            jbVar.mo961b();
        }
        jbVar.mo960c();
        jbVar.m974a();
    }

    /* renamed from: b */
    public void m1615b(boolean z) {
        this.f24927a.set(1, z);
    }

    /* renamed from: b */
    public boolean m1618b() {
        return this.f24931b != null;
    }

    /* renamed from: c */
    public C6548hj m1612c(String str) {
        this.f24932c = str;
        return this;
    }

    /* renamed from: c */
    public String m1614c() {
        return this.f24934e;
    }

    /* renamed from: c */
    public void m1611c(boolean z) {
        this.f24927a.set(2, z);
    }

    /* renamed from: c */
    public boolean m1613c() {
        return this.f24932c != null;
    }

    /* renamed from: d */
    public C6548hj m1608d(String str) {
        this.f24933d = str;
        return this;
    }

    /* renamed from: d */
    public String m1610d() {
        return this.f24935f;
    }

    /* renamed from: d */
    public boolean m1609d() {
        return this.f24927a.get(0);
    }

    /* renamed from: e */
    public C6548hj m1605e(String str) {
        this.f24934e = str;
        return this;
    }

    /* renamed from: e */
    public String m1607e() {
        return this.f24936g;
    }

    /* renamed from: e */
    public boolean m1606e() {
        return this.f24927a.get(1);
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof C6548hj)) {
            return m1625a((C6548hj) obj);
        }
        return false;
    }

    /* renamed from: f */
    public C6548hj m1603f(String str) {
        this.f24935f = str;
        return this;
    }

    /* renamed from: f */
    public boolean m1604f() {
        return this.f24927a.get(2);
    }

    /* renamed from: g */
    public C6548hj m1601g(String str) {
        this.f24936g = str;
        return this;
    }

    /* renamed from: g */
    public boolean m1602g() {
        return this.f24933d != null;
    }

    /* renamed from: h */
    public boolean m1600h() {
        return this.f24934e != null;
    }

    public int hashCode() {
        return 0;
    }

    /* renamed from: i */
    public boolean m1599i() {
        return this.f24935f != null;
    }

    /* renamed from: j */
    public boolean m1598j() {
        return this.f24928a != null;
    }

    /* renamed from: k */
    public boolean m1597k() {
        return this.f24936g != null;
    }

    public String toString() {
        boolean z;
        StringBuilder sb = new StringBuilder("ClientUploadDataItem(");
        if (m1628a()) {
            sb.append("channel:");
            String str = this.f24926a;
            if (str == null) {
                str = "null";
            }
            sb.append(str);
            z = false;
        } else {
            z = true;
        }
        if (m1618b()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append("data:");
            String str2 = this.f24931b;
            if (str2 == null) {
                str2 = "null";
            }
            sb.append(str2);
            z = false;
        }
        if (m1613c()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append("name:");
            String str3 = this.f24932c;
            if (str3 == null) {
                str3 = "null";
            }
            sb.append(str3);
            z = false;
        }
        if (m1609d()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append("counter:");
            sb.append(this.f24925a);
            z = false;
        }
        if (m1606e()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append("timestamp:");
            sb.append(this.f24930b);
            z = false;
        }
        if (m1604f()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append("fromSdk:");
            sb.append(this.f24929a);
            z = false;
        }
        if (m1602g()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append("category:");
            String str4 = this.f24933d;
            if (str4 == null) {
                str4 = "null";
            }
            sb.append(str4);
            z = false;
        }
        if (m1600h()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append("sourcePackage:");
            String str5 = this.f24934e;
            if (str5 == null) {
                str5 = "null";
            }
            sb.append(str5);
            z = false;
        }
        if (m1599i()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append("id:");
            String str6 = this.f24935f;
            if (str6 == null) {
                str6 = "null";
            }
            sb.append(str6);
            z = false;
        }
        if (m1598j()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append("extra:");
            Map<String, String> map = this.f24928a;
            if (map == null) {
                sb.append("null");
            } else {
                sb.append(map);
            }
            z = false;
        }
        if (m1597k()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append("pkgName:");
            String str7 = this.f24936g;
            if (str7 == null) {
                str7 = "null";
            }
            sb.append(str7);
        }
        sb.append(")");
        return sb.toString();
    }
}
