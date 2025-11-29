package com.xiaomi.push;

import java.io.Serializable;
import java.util.BitSet;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.xiaomi.push.hs */
/* loaded from: classes2.dex */
public class C6557hs implements AbstractC6582iq<C6557hs, Object>, Serializable, Cloneable {

    /* renamed from: a */
    public int f25204a;

    /* renamed from: a */
    public long f25205a;

    /* renamed from: a */
    public String f25206a;

    /* renamed from: a */
    private BitSet f25207a;

    /* renamed from: a */
    public Map<String, String> f25208a;

    /* renamed from: a */
    public boolean f25209a;

    /* renamed from: b */
    public int f25210b;

    /* renamed from: b */
    public String f25211b;

    /* renamed from: b */
    public Map<String, String> f25212b;

    /* renamed from: c */
    public int f25213c;

    /* renamed from: c */
    public String f25214c;

    /* renamed from: c */
    public Map<String, String> f25215c;

    /* renamed from: d */
    public String f25216d;

    /* renamed from: e */
    public String f25217e;

    /* renamed from: a */
    private static final C6604jg f25191a = new C6604jg("PushMetaInfo");

    /* renamed from: a */
    private static final C6592iy f25190a = new C6592iy("", (byte) 11, 1);

    /* renamed from: b */
    private static final C6592iy f25192b = new C6592iy("", (byte) 10, 2);

    /* renamed from: c */
    private static final C6592iy f25193c = new C6592iy("", (byte) 11, 3);

    /* renamed from: d */
    private static final C6592iy f25194d = new C6592iy("", (byte) 11, 4);

    /* renamed from: e */
    private static final C6592iy f25195e = new C6592iy("", (byte) 11, 5);

    /* renamed from: f */
    private static final C6592iy f25196f = new C6592iy("", (byte) 8, 6);

    /* renamed from: g */
    private static final C6592iy f25197g = new C6592iy("", (byte) 11, 7);

    /* renamed from: h */
    private static final C6592iy f25198h = new C6592iy("", (byte) 8, 8);

    /* renamed from: i */
    private static final C6592iy f25199i = new C6592iy("", (byte) 8, 9);

    /* renamed from: j */
    private static final C6592iy f25200j = new C6592iy("", (byte) 13, 10);

    /* renamed from: k */
    private static final C6592iy f25201k = new C6592iy("", (byte) 13, 11);

    /* renamed from: l */
    private static final C6592iy f25202l = new C6592iy("", (byte) 2, 12);

    /* renamed from: m */
    private static final C6592iy f25203m = new C6592iy("", (byte) 13, 13);

    public C6557hs() {
        this.f25207a = new BitSet(5);
        this.f25209a = false;
    }

    public C6557hs(C6557hs hsVar) {
        this.f25207a = new BitSet(5);
        this.f25207a.clear();
        this.f25207a.or(hsVar.f25207a);
        if (hsVar.m1515a()) {
            this.f25206a = hsVar.f25206a;
        }
        this.f25205a = hsVar.f25205a;
        if (hsVar.m1497c()) {
            this.f25211b = hsVar.f25211b;
        }
        if (hsVar.m1492d()) {
            this.f25214c = hsVar.f25214c;
        }
        if (hsVar.m1489e()) {
            this.f25216d = hsVar.f25216d;
        }
        this.f25204a = hsVar.f25204a;
        if (hsVar.m1486g()) {
            this.f25217e = hsVar.f25217e;
        }
        this.f25210b = hsVar.f25210b;
        this.f25213c = hsVar.f25213c;
        if (hsVar.m1483j()) {
            HashMap hashMap = new HashMap();
            for (Map.Entry<String, String> entry : hsVar.f25208a.entrySet()) {
                hashMap.put(entry.getKey(), entry.getValue());
            }
            this.f25208a = hashMap;
        }
        if (hsVar.m1482k()) {
            HashMap hashMap2 = new HashMap();
            for (Map.Entry<String, String> entry2 : hsVar.f25212b.entrySet()) {
                hashMap2.put(entry2.getKey(), entry2.getValue());
            }
            this.f25212b = hashMap2;
        }
        this.f25209a = hsVar.f25209a;
        if (hsVar.m1479n()) {
            HashMap hashMap3 = new HashMap();
            for (Map.Entry<String, String> entry3 : hsVar.f25215c.entrySet()) {
                hashMap3.put(entry3.getKey(), entry3.getValue());
            }
            this.f25215c = hashMap3;
        }
    }

    /* renamed from: a */
    public int m1521a() {
        return this.f25204a;
    }

    /* renamed from: a */
    public int compareTo(C6557hs hsVar) {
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
        int a12;
        int a13;
        if (!getClass().equals(hsVar.getClass())) {
            return getClass().getName().compareTo(hsVar.getClass().getName());
        }
        int compareTo = Boolean.valueOf(m1515a()).compareTo(Boolean.valueOf(hsVar.m1515a()));
        if (compareTo != 0) {
            return compareTo;
        }
        if (m1515a() && (a13 = C6583ir.m1008a(this.f25206a, hsVar.f25206a)) != 0) {
            return a13;
        }
        int compareTo2 = Boolean.valueOf(m1504b()).compareTo(Boolean.valueOf(hsVar.m1504b()));
        if (compareTo2 != 0) {
            return compareTo2;
        }
        if (m1504b() && (a12 = C6583ir.m1010a(this.f25205a, hsVar.f25205a)) != 0) {
            return a12;
        }
        int compareTo3 = Boolean.valueOf(m1497c()).compareTo(Boolean.valueOf(hsVar.m1497c()));
        if (compareTo3 != 0) {
            return compareTo3;
        }
        if (m1497c() && (a11 = C6583ir.m1008a(this.f25211b, hsVar.f25211b)) != 0) {
            return a11;
        }
        int compareTo4 = Boolean.valueOf(m1492d()).compareTo(Boolean.valueOf(hsVar.m1492d()));
        if (compareTo4 != 0) {
            return compareTo4;
        }
        if (m1492d() && (a10 = C6583ir.m1008a(this.f25214c, hsVar.f25214c)) != 0) {
            return a10;
        }
        int compareTo5 = Boolean.valueOf(m1489e()).compareTo(Boolean.valueOf(hsVar.m1489e()));
        if (compareTo5 != 0) {
            return compareTo5;
        }
        if (m1489e() && (a9 = C6583ir.m1008a(this.f25216d, hsVar.f25216d)) != 0) {
            return a9;
        }
        int compareTo6 = Boolean.valueOf(m1487f()).compareTo(Boolean.valueOf(hsVar.m1487f()));
        if (compareTo6 != 0) {
            return compareTo6;
        }
        if (m1487f() && (a8 = C6583ir.m1011a(this.f25204a, hsVar.f25204a)) != 0) {
            return a8;
        }
        int compareTo7 = Boolean.valueOf(m1486g()).compareTo(Boolean.valueOf(hsVar.m1486g()));
        if (compareTo7 != 0) {
            return compareTo7;
        }
        if (m1486g() && (a7 = C6583ir.m1008a(this.f25217e, hsVar.f25217e)) != 0) {
            return a7;
        }
        int compareTo8 = Boolean.valueOf(m1485h()).compareTo(Boolean.valueOf(hsVar.m1485h()));
        if (compareTo8 != 0) {
            return compareTo8;
        }
        if (m1485h() && (a6 = C6583ir.m1011a(this.f25210b, hsVar.f25210b)) != 0) {
            return a6;
        }
        int compareTo9 = Boolean.valueOf(m1484i()).compareTo(Boolean.valueOf(hsVar.m1484i()));
        if (compareTo9 != 0) {
            return compareTo9;
        }
        if (m1484i() && (a5 = C6583ir.m1011a(this.f25213c, hsVar.f25213c)) != 0) {
            return a5;
        }
        int compareTo10 = Boolean.valueOf(m1483j()).compareTo(Boolean.valueOf(hsVar.m1483j()));
        if (compareTo10 != 0) {
            return compareTo10;
        }
        if (m1483j() && (a4 = C6583ir.m1001a(this.f25208a, hsVar.f25208a)) != 0) {
            return a4;
        }
        int compareTo11 = Boolean.valueOf(m1482k()).compareTo(Boolean.valueOf(hsVar.m1482k()));
        if (compareTo11 != 0) {
            return compareTo11;
        }
        if (m1482k() && (a3 = C6583ir.m1001a(this.f25212b, hsVar.f25212b)) != 0) {
            return a3;
        }
        int compareTo12 = Boolean.valueOf(m1480m()).compareTo(Boolean.valueOf(hsVar.m1480m()));
        if (compareTo12 != 0) {
            return compareTo12;
        }
        if (m1480m() && (a2 = C6583ir.m998a(this.f25209a, hsVar.f25209a)) != 0) {
            return a2;
        }
        int compareTo13 = Boolean.valueOf(m1479n()).compareTo(Boolean.valueOf(hsVar.m1479n()));
        if (compareTo13 != 0) {
            return compareTo13;
        }
        if (!m1479n() || (a = C6583ir.m1001a(this.f25215c, hsVar.f25215c)) == 0) {
            return 0;
        }
        return a;
    }

    /* renamed from: a */
    public long m1520a() {
        return this.f25205a;
    }

    /* renamed from: a */
    public C6557hs m1519a() {
        return new C6557hs(this);
    }

    /* renamed from: a */
    public C6557hs m1514a(int i) {
        this.f25204a = i;
        m1500b(true);
        return this;
    }

    /* renamed from: a */
    public C6557hs m1511a(String str) {
        this.f25206a = str;
        return this;
    }

    /* renamed from: a */
    public C6557hs m1509a(Map<String, String> map) {
        this.f25208a = map;
        return this;
    }

    /* renamed from: a */
    public String m1518a() {
        return this.f25206a;
    }

    /* renamed from: a */
    public Map<String, String> m1517a() {
        return this.f25208a;
    }

    /* renamed from: a */
    public void m1516a() {
        if (this.f25206a == null) {
            throw new C6600jc("Required field 'id' was not present! Struct: " + toString());
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // com.xiaomi.push.AbstractC6582iq
    /* renamed from: a */
    public void mo1015a(AbstractC6599jb jbVar) {
        jbVar.m978a();
        while (true) {
            C6592iy a = jbVar.m982a();
            if (a.f25701a == 0) {
                jbVar.mo957f();
                if (m1504b()) {
                    m1516a();
                    return;
                }
                throw new C6600jc("Required field 'messageTs' was not found in serialized data! Struct: " + toString());
            }
            int i = 0;
            switch (a.f25703a) {
                case 1:
                    if (a.f25701a == 11) {
                        this.f25206a = jbVar.m977a();
                        break;
                    }
                    C6602je.m951a(jbVar, a.f25701a);
                    break;
                case 2:
                    if (a.f25701a == 10) {
                        this.f25205a = jbVar.m983a();
                        m1508a(true);
                        break;
                    }
                    C6602je.m951a(jbVar, a.f25701a);
                    break;
                case 3:
                    if (a.f25701a == 11) {
                        this.f25211b = jbVar.m977a();
                        break;
                    }
                    C6602je.m951a(jbVar, a.f25701a);
                    break;
                case 4:
                    if (a.f25701a == 11) {
                        this.f25214c = jbVar.m977a();
                        break;
                    }
                    C6602je.m951a(jbVar, a.f25701a);
                    break;
                case 5:
                    if (a.f25701a == 11) {
                        this.f25216d = jbVar.m977a();
                        break;
                    }
                    C6602je.m951a(jbVar, a.f25701a);
                    break;
                case 6:
                    if (a.f25701a == 8) {
                        this.f25204a = jbVar.m984a();
                        m1500b(true);
                        break;
                    }
                    C6602je.m951a(jbVar, a.f25701a);
                    break;
                case 7:
                    if (a.f25701a == 11) {
                        this.f25217e = jbVar.m977a();
                        break;
                    }
                    C6602je.m951a(jbVar, a.f25701a);
                    break;
                case 8:
                    if (a.f25701a == 8) {
                        this.f25210b = jbVar.m984a();
                        m1494c(true);
                        break;
                    }
                    C6602je.m951a(jbVar, a.f25701a);
                    break;
                case 9:
                    if (a.f25701a == 8) {
                        this.f25213c = jbVar.m984a();
                        m1490d(true);
                        break;
                    }
                    C6602je.m951a(jbVar, a.f25701a);
                    break;
                case 10:
                    if (a.f25701a == 13) {
                        C6598ja a2 = jbVar.m980a();
                        this.f25208a = new HashMap(a2.f25712a * 2);
                        while (i < a2.f25712a) {
                            this.f25208a.put(jbVar.m977a(), jbVar.m977a());
                            i++;
                        }
                        jbVar.mo955h();
                        break;
                    }
                    C6602je.m951a(jbVar, a.f25701a);
                    break;
                case 11:
                    if (a.f25701a == 13) {
                        C6598ja a3 = jbVar.m980a();
                        this.f25212b = new HashMap(a3.f25712a * 2);
                        while (i < a3.f25712a) {
                            this.f25212b.put(jbVar.m977a(), jbVar.m977a());
                            i++;
                        }
                        jbVar.mo955h();
                        break;
                    }
                    C6602je.m951a(jbVar, a.f25701a);
                    break;
                case 12:
                    if (a.f25701a == 2) {
                        this.f25209a = jbVar.m973a();
                        m1488e(true);
                        break;
                    }
                    C6602je.m951a(jbVar, a.f25701a);
                    break;
                case 13:
                    if (a.f25701a == 13) {
                        C6598ja a4 = jbVar.m980a();
                        this.f25215c = new HashMap(a4.f25712a * 2);
                        while (i < a4.f25712a) {
                            this.f25215c.put(jbVar.m977a(), jbVar.m977a());
                            i++;
                        }
                        jbVar.mo955h();
                        break;
                    }
                    C6602je.m951a(jbVar, a.f25701a);
                    break;
                default:
                    C6602je.m951a(jbVar, a.f25701a);
                    break;
            }
            jbVar.mo956g();
        }
    }

    /* renamed from: a */
    public void m1510a(String str, String str2) {
        if (this.f25208a == null) {
            this.f25208a = new HashMap();
        }
        this.f25208a.put(str, str2);
    }

    /* renamed from: a */
    public void m1508a(boolean z) {
        this.f25207a.set(0, z);
    }

    /* renamed from: a */
    public boolean m1515a() {
        return this.f25206a != null;
    }

    /* renamed from: a */
    public boolean m1512a(C6557hs hsVar) {
        if (hsVar == null) {
            return false;
        }
        boolean a = m1515a();
        boolean a2 = hsVar.m1515a();
        if (((a || a2) && (!a || !a2 || !this.f25206a.equals(hsVar.f25206a))) || this.f25205a != hsVar.f25205a) {
            return false;
        }
        boolean c = m1497c();
        boolean c2 = hsVar.m1497c();
        if ((c || c2) && (!c || !c2 || !this.f25211b.equals(hsVar.f25211b))) {
            return false;
        }
        boolean d = m1492d();
        boolean d2 = hsVar.m1492d();
        if ((d || d2) && (!d || !d2 || !this.f25214c.equals(hsVar.f25214c))) {
            return false;
        }
        boolean e = m1489e();
        boolean e2 = hsVar.m1489e();
        if ((e || e2) && (!e || !e2 || !this.f25216d.equals(hsVar.f25216d))) {
            return false;
        }
        boolean f = m1487f();
        boolean f2 = hsVar.m1487f();
        if ((f || f2) && (!f || !f2 || this.f25204a != hsVar.f25204a)) {
            return false;
        }
        boolean g = m1486g();
        boolean g2 = hsVar.m1486g();
        if ((g || g2) && (!g || !g2 || !this.f25217e.equals(hsVar.f25217e))) {
            return false;
        }
        boolean h = m1485h();
        boolean h2 = hsVar.m1485h();
        if ((h || h2) && (!h || !h2 || this.f25210b != hsVar.f25210b)) {
            return false;
        }
        boolean i = m1484i();
        boolean i2 = hsVar.m1484i();
        if ((i || i2) && (!i || !i2 || this.f25213c != hsVar.f25213c)) {
            return false;
        }
        boolean j = m1483j();
        boolean j2 = hsVar.m1483j();
        if ((j || j2) && (!j || !j2 || !this.f25208a.equals(hsVar.f25208a))) {
            return false;
        }
        boolean k = m1482k();
        boolean k2 = hsVar.m1482k();
        if ((k || k2) && (!k || !k2 || !this.f25212b.equals(hsVar.f25212b))) {
            return false;
        }
        boolean m = m1480m();
        boolean m2 = hsVar.m1480m();
        if ((m || m2) && (!m || !m2 || this.f25209a != hsVar.f25209a)) {
            return false;
        }
        boolean n = m1479n();
        boolean n2 = hsVar.m1479n();
        if (n || n2) {
            return n && n2 && this.f25215c.equals(hsVar.f25215c);
        }
        return true;
    }

    /* renamed from: b */
    public int m1507b() {
        return this.f25210b;
    }

    /* renamed from: b */
    public C6557hs m1503b(int i) {
        this.f25210b = i;
        m1494c(true);
        return this;
    }

    /* renamed from: b */
    public C6557hs m1502b(String str) {
        this.f25211b = str;
        return this;
    }

    /* renamed from: b */
    public String m1506b() {
        return this.f25211b;
    }

    /* renamed from: b */
    public Map<String, String> m1505b() {
        return this.f25212b;
    }

    @Override // com.xiaomi.push.AbstractC6582iq
    /* renamed from: b */
    public void mo1014b(AbstractC6599jb jbVar) {
        m1516a();
        jbVar.mo966a(f25191a);
        if (this.f25206a != null) {
            jbVar.mo969a(f25190a);
            jbVar.mo965a(this.f25206a);
            jbVar.mo961b();
        }
        jbVar.mo969a(f25192b);
        jbVar.mo970a(this.f25205a);
        jbVar.mo961b();
        if (this.f25211b != null && m1497c()) {
            jbVar.mo969a(f25193c);
            jbVar.mo965a(this.f25211b);
            jbVar.mo961b();
        }
        if (this.f25214c != null && m1492d()) {
            jbVar.mo969a(f25194d);
            jbVar.mo965a(this.f25214c);
            jbVar.mo961b();
        }
        if (this.f25216d != null && m1489e()) {
            jbVar.mo969a(f25195e);
            jbVar.mo965a(this.f25216d);
            jbVar.mo961b();
        }
        if (m1487f()) {
            jbVar.mo969a(f25196f);
            jbVar.mo26351a(this.f25204a);
            jbVar.mo961b();
        }
        if (this.f25217e != null && m1486g()) {
            jbVar.mo969a(f25197g);
            jbVar.mo965a(this.f25217e);
            jbVar.mo961b();
        }
        if (m1485h()) {
            jbVar.mo969a(f25198h);
            jbVar.mo26351a(this.f25210b);
            jbVar.mo961b();
        }
        if (m1484i()) {
            jbVar.mo969a(f25199i);
            jbVar.mo26351a(this.f25213c);
            jbVar.mo961b();
        }
        if (this.f25208a != null && m1483j()) {
            jbVar.mo969a(f25200j);
            jbVar.mo967a(new C6598ja((byte) 11, (byte) 11, this.f25208a.size()));
            for (Map.Entry<String, String> entry : this.f25208a.entrySet()) {
                jbVar.mo965a(entry.getKey());
                jbVar.mo965a(entry.getValue());
            }
            jbVar.mo959d();
            jbVar.mo961b();
        }
        if (this.f25212b != null && m1482k()) {
            jbVar.mo969a(f25201k);
            jbVar.mo967a(new C6598ja((byte) 11, (byte) 11, this.f25212b.size()));
            for (Map.Entry<String, String> entry2 : this.f25212b.entrySet()) {
                jbVar.mo965a(entry2.getKey());
                jbVar.mo965a(entry2.getValue());
            }
            jbVar.mo959d();
            jbVar.mo961b();
        }
        if (m1480m()) {
            jbVar.mo969a(f25202l);
            jbVar.mo962a(this.f25209a);
            jbVar.mo961b();
        }
        if (this.f25215c != null && m1479n()) {
            jbVar.mo969a(f25203m);
            jbVar.mo967a(new C6598ja((byte) 11, (byte) 11, this.f25215c.size()));
            for (Map.Entry<String, String> entry3 : this.f25215c.entrySet()) {
                jbVar.mo965a(entry3.getKey());
                jbVar.mo965a(entry3.getValue());
            }
            jbVar.mo959d();
            jbVar.mo961b();
        }
        jbVar.mo960c();
        jbVar.m974a();
    }

    /* renamed from: b */
    public void m1501b(String str, String str2) {
        if (this.f25212b == null) {
            this.f25212b = new HashMap();
        }
        this.f25212b.put(str, str2);
    }

    /* renamed from: b */
    public void m1500b(boolean z) {
        this.f25207a.set(1, z);
    }

    /* renamed from: b */
    public boolean m1504b() {
        return this.f25207a.get(0);
    }

    /* renamed from: c */
    public int m1499c() {
        return this.f25213c;
    }

    /* renamed from: c */
    public C6557hs m1496c(int i) {
        this.f25213c = i;
        m1490d(true);
        return this;
    }

    /* renamed from: c */
    public C6557hs m1495c(String str) {
        this.f25214c = str;
        return this;
    }

    /* renamed from: c */
    public String m1498c() {
        return this.f25214c;
    }

    /* renamed from: c */
    public void m1494c(boolean z) {
        this.f25207a.set(2, z);
    }

    /* renamed from: c */
    public boolean m1497c() {
        return this.f25211b != null;
    }

    /* renamed from: d */
    public C6557hs m1491d(String str) {
        this.f25216d = str;
        return this;
    }

    /* renamed from: d */
    public String m1493d() {
        return this.f25216d;
    }

    /* renamed from: d */
    public void m1490d(boolean z) {
        this.f25207a.set(3, z);
    }

    /* renamed from: d */
    public boolean m1492d() {
        return this.f25214c != null;
    }

    /* renamed from: e */
    public void m1488e(boolean z) {
        this.f25207a.set(4, z);
    }

    /* renamed from: e */
    public boolean m1489e() {
        return this.f25216d != null;
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof C6557hs)) {
            return m1512a((C6557hs) obj);
        }
        return false;
    }

    /* renamed from: f */
    public boolean m1487f() {
        return this.f25207a.get(1);
    }

    /* renamed from: g */
    public boolean m1486g() {
        return this.f25217e != null;
    }

    /* renamed from: h */
    public boolean m1485h() {
        return this.f25207a.get(2);
    }

    public int hashCode() {
        return 0;
    }

    /* renamed from: i */
    public boolean m1484i() {
        return this.f25207a.get(3);
    }

    /* renamed from: j */
    public boolean m1483j() {
        return this.f25208a != null;
    }

    /* renamed from: k */
    public boolean m1482k() {
        return this.f25212b != null;
    }

    /* renamed from: l */
    public boolean m1481l() {
        return this.f25209a;
    }

    /* renamed from: m */
    public boolean m1480m() {
        return this.f25207a.get(4);
    }

    /* renamed from: n */
    public boolean m1479n() {
        return this.f25215c != null;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("PushMetaInfo(");
        sb.append("id:");
        String str = this.f25206a;
        if (str == null) {
            str = "null";
        }
        sb.append(str);
        sb.append(", ");
        sb.append("messageTs:");
        sb.append(this.f25205a);
        if (m1497c()) {
            sb.append(", ");
            sb.append("topic:");
            String str2 = this.f25211b;
            if (str2 == null) {
                str2 = "null";
            }
            sb.append(str2);
        }
        if (m1492d()) {
            sb.append(", ");
            sb.append("title:");
            String str3 = this.f25214c;
            if (str3 == null) {
                str3 = "null";
            }
            sb.append(str3);
        }
        if (m1489e()) {
            sb.append(", ");
            sb.append("description:");
            String str4 = this.f25216d;
            if (str4 == null) {
                str4 = "null";
            }
            sb.append(str4);
        }
        if (m1487f()) {
            sb.append(", ");
            sb.append("notifyType:");
            sb.append(this.f25204a);
        }
        if (m1486g()) {
            sb.append(", ");
            sb.append("url:");
            String str5 = this.f25217e;
            if (str5 == null) {
                str5 = "null";
            }
            sb.append(str5);
        }
        if (m1485h()) {
            sb.append(", ");
            sb.append("passThrough:");
            sb.append(this.f25210b);
        }
        if (m1484i()) {
            sb.append(", ");
            sb.append("notifyId:");
            sb.append(this.f25213c);
        }
        if (m1483j()) {
            sb.append(", ");
            sb.append("extra:");
            Map<String, String> map = this.f25208a;
            if (map == null) {
                sb.append("null");
            } else {
                sb.append(map);
            }
        }
        if (m1482k()) {
            sb.append(", ");
            sb.append("internal:");
            Map<String, String> map2 = this.f25212b;
            if (map2 == null) {
                sb.append("null");
            } else {
                sb.append(map2);
            }
        }
        if (m1480m()) {
            sb.append(", ");
            sb.append("ignoreRegInfo:");
            sb.append(this.f25209a);
        }
        if (m1479n()) {
            sb.append(", ");
            sb.append("apsProperFields:");
            Map<String, String> map3 = this.f25215c;
            if (map3 == null) {
                sb.append("null");
            } else {
                sb.append(map3);
            }
        }
        sb.append(")");
        return sb.toString();
    }
}
