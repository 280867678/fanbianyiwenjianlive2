package com.xiaomi.push;

import java.io.Serializable;
import java.util.BitSet;

/* renamed from: com.xiaomi.push.hr */
/* loaded from: classes2.dex */
public class C6556hr implements AbstractC6582iq<C6556hr, Object>, Serializable, Cloneable {

    /* renamed from: a */
    public long f25171a;

    /* renamed from: a */
    public C6557hs f25172a;

    /* renamed from: a */
    public C6559hu f25173a;

    /* renamed from: a */
    public String f25174a;

    /* renamed from: a */
    private BitSet f25175a = new BitSet(4);

    /* renamed from: a */
    public boolean f25176a = false;

    /* renamed from: b */
    public long f25177b;

    /* renamed from: b */
    public String f25178b;

    /* renamed from: c */
    public long f25179c;

    /* renamed from: c */
    public String f25180c;

    /* renamed from: d */
    public String f25181d;

    /* renamed from: e */
    public String f25182e;

    /* renamed from: f */
    public String f25183f;

    /* renamed from: g */
    public String f25184g;

    /* renamed from: h */
    public String f25185h;

    /* renamed from: i */
    public String f25186i;

    /* renamed from: j */
    public String f25187j;

    /* renamed from: k */
    public String f25188k;

    /* renamed from: l */
    public String f25189l;

    /* renamed from: a */
    private static final C6604jg f25153a = new C6604jg("PushMessage");

    /* renamed from: a */
    private static final C6592iy f25152a = new C6592iy("", (byte) 12, 1);

    /* renamed from: b */
    private static final C6592iy f25154b = new C6592iy("", (byte) 11, 2);

    /* renamed from: c */
    private static final C6592iy f25155c = new C6592iy("", (byte) 11, 3);

    /* renamed from: d */
    private static final C6592iy f25156d = new C6592iy("", (byte) 11, 4);

    /* renamed from: e */
    private static final C6592iy f25157e = new C6592iy("", (byte) 10, 5);

    /* renamed from: f */
    private static final C6592iy f25158f = new C6592iy("", (byte) 10, 6);

    /* renamed from: g */
    private static final C6592iy f25159g = new C6592iy("", (byte) 11, 7);

    /* renamed from: h */
    private static final C6592iy f25160h = new C6592iy("", (byte) 11, 8);

    /* renamed from: i */
    private static final C6592iy f25161i = new C6592iy("", (byte) 11, 9);

    /* renamed from: j */
    private static final C6592iy f25162j = new C6592iy("", (byte) 11, 10);

    /* renamed from: k */
    private static final C6592iy f25163k = new C6592iy("", (byte) 11, 11);

    /* renamed from: l */
    private static final C6592iy f25164l = new C6592iy("", (byte) 12, 12);

    /* renamed from: m */
    private static final C6592iy f25165m = new C6592iy("", (byte) 11, 13);

    /* renamed from: n */
    private static final C6592iy f25166n = new C6592iy("", (byte) 2, 14);

    /* renamed from: o */
    private static final C6592iy f25167o = new C6592iy("", (byte) 11, 15);

    /* renamed from: p */
    private static final C6592iy f25168p = new C6592iy("", (byte) 10, 16);

    /* renamed from: q */
    private static final C6592iy f25169q = new C6592iy("", (byte) 11, 20);

    /* renamed from: r */
    private static final C6592iy f25170r = new C6592iy("", (byte) 11, 21);

    /* renamed from: a */
    public int compareTo(C6556hr hrVar) {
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
        int a14;
        int a15;
        int a16;
        int a17;
        int a18;
        if (!getClass().equals(hrVar.getClass())) {
            return getClass().getName().compareTo(hrVar.getClass().getName());
        }
        int compareTo = Boolean.valueOf(m1547a()).compareTo(Boolean.valueOf(hrVar.m1547a()));
        if (compareTo != 0) {
            return compareTo;
        }
        if (m1547a() && (a18 = C6583ir.m1009a(this.f25173a, hrVar.f25173a)) != 0) {
            return a18;
        }
        int compareTo2 = Boolean.valueOf(m1542b()).compareTo(Boolean.valueOf(hrVar.m1542b()));
        if (compareTo2 != 0) {
            return compareTo2;
        }
        if (m1542b() && (a17 = C6583ir.m1008a(this.f25174a, hrVar.f25174a)) != 0) {
            return a17;
        }
        int compareTo3 = Boolean.valueOf(m1539c()).compareTo(Boolean.valueOf(hrVar.m1539c()));
        if (compareTo3 != 0) {
            return compareTo3;
        }
        if (m1539c() && (a16 = C6583ir.m1008a(this.f25178b, hrVar.f25178b)) != 0) {
            return a16;
        }
        int compareTo4 = Boolean.valueOf(m1537d()).compareTo(Boolean.valueOf(hrVar.m1537d()));
        if (compareTo4 != 0) {
            return compareTo4;
        }
        if (m1537d() && (a15 = C6583ir.m1008a(this.f25180c, hrVar.f25180c)) != 0) {
            return a15;
        }
        int compareTo5 = Boolean.valueOf(m1535e()).compareTo(Boolean.valueOf(hrVar.m1535e()));
        if (compareTo5 != 0) {
            return compareTo5;
        }
        if (m1535e() && (a14 = C6583ir.m1010a(this.f25171a, hrVar.f25171a)) != 0) {
            return a14;
        }
        int compareTo6 = Boolean.valueOf(m1534f()).compareTo(Boolean.valueOf(hrVar.m1534f()));
        if (compareTo6 != 0) {
            return compareTo6;
        }
        if (m1534f() && (a13 = C6583ir.m1010a(this.f25177b, hrVar.f25177b)) != 0) {
            return a13;
        }
        int compareTo7 = Boolean.valueOf(m1533g()).compareTo(Boolean.valueOf(hrVar.m1533g()));
        if (compareTo7 != 0) {
            return compareTo7;
        }
        if (m1533g() && (a12 = C6583ir.m1008a(this.f25181d, hrVar.f25181d)) != 0) {
            return a12;
        }
        int compareTo8 = Boolean.valueOf(m1532h()).compareTo(Boolean.valueOf(hrVar.m1532h()));
        if (compareTo8 != 0) {
            return compareTo8;
        }
        if (m1532h() && (a11 = C6583ir.m1008a(this.f25182e, hrVar.f25182e)) != 0) {
            return a11;
        }
        int compareTo9 = Boolean.valueOf(m1531i()).compareTo(Boolean.valueOf(hrVar.m1531i()));
        if (compareTo9 != 0) {
            return compareTo9;
        }
        if (m1531i() && (a10 = C6583ir.m1008a(this.f25183f, hrVar.f25183f)) != 0) {
            return a10;
        }
        int compareTo10 = Boolean.valueOf(m1530j()).compareTo(Boolean.valueOf(hrVar.m1530j()));
        if (compareTo10 != 0) {
            return compareTo10;
        }
        if (m1530j() && (a9 = C6583ir.m1008a(this.f25184g, hrVar.f25184g)) != 0) {
            return a9;
        }
        int compareTo11 = Boolean.valueOf(m1529k()).compareTo(Boolean.valueOf(hrVar.m1529k()));
        if (compareTo11 != 0) {
            return compareTo11;
        }
        if (m1529k() && (a8 = C6583ir.m1008a(this.f25185h, hrVar.f25185h)) != 0) {
            return a8;
        }
        int compareTo12 = Boolean.valueOf(m1528l()).compareTo(Boolean.valueOf(hrVar.m1528l()));
        if (compareTo12 != 0) {
            return compareTo12;
        }
        if (m1528l() && (a7 = C6583ir.m1009a(this.f25172a, hrVar.f25172a)) != 0) {
            return a7;
        }
        int compareTo13 = Boolean.valueOf(m1527m()).compareTo(Boolean.valueOf(hrVar.m1527m()));
        if (compareTo13 != 0) {
            return compareTo13;
        }
        if (m1527m() && (a6 = C6583ir.m1008a(this.f25186i, hrVar.f25186i)) != 0) {
            return a6;
        }
        int compareTo14 = Boolean.valueOf(m1526n()).compareTo(Boolean.valueOf(hrVar.m1526n()));
        if (compareTo14 != 0) {
            return compareTo14;
        }
        if (m1526n() && (a5 = C6583ir.m998a(this.f25176a, hrVar.f25176a)) != 0) {
            return a5;
        }
        int compareTo15 = Boolean.valueOf(m1525o()).compareTo(Boolean.valueOf(hrVar.m1525o()));
        if (compareTo15 != 0) {
            return compareTo15;
        }
        if (m1525o() && (a4 = C6583ir.m1008a(this.f25187j, hrVar.f25187j)) != 0) {
            return a4;
        }
        int compareTo16 = Boolean.valueOf(m1524p()).compareTo(Boolean.valueOf(hrVar.m1524p()));
        if (compareTo16 != 0) {
            return compareTo16;
        }
        if (m1524p() && (a3 = C6583ir.m1010a(this.f25179c, hrVar.f25179c)) != 0) {
            return a3;
        }
        int compareTo17 = Boolean.valueOf(m1523q()).compareTo(Boolean.valueOf(hrVar.m1523q()));
        if (compareTo17 != 0) {
            return compareTo17;
        }
        if (m1523q() && (a2 = C6583ir.m1008a(this.f25188k, hrVar.f25188k)) != 0) {
            return a2;
        }
        int compareTo18 = Boolean.valueOf(m1522r()).compareTo(Boolean.valueOf(hrVar.m1522r()));
        if (compareTo18 != 0) {
            return compareTo18;
        }
        if (!m1522r() || (a = C6583ir.m1008a(this.f25189l, hrVar.f25189l)) == 0) {
            return 0;
        }
        return a;
    }

    /* renamed from: a */
    public long m1550a() {
        return this.f25171a;
    }

    /* renamed from: a */
    public String m1549a() {
        return this.f25174a;
    }

    /* renamed from: a */
    public void m1548a() {
        if (this.f25174a == null) {
            throw new C6600jc("Required field 'id' was not present! Struct: " + toString());
        } else if (this.f25178b == null) {
            throw new C6600jc("Required field 'appId' was not present! Struct: " + toString());
        } else if (this.f25180c == null) {
            throw new C6600jc("Required field 'payload' was not present! Struct: " + toString());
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
                m1548a();
                return;
            }
            switch (a.f25703a) {
                case 1:
                    if (a.f25701a == 12) {
                        this.f25173a = new C6559hu();
                        this.f25173a.mo1015a(jbVar);
                        continue;
                        jbVar.mo956g();
                    }
                    break;
                case 2:
                    if (a.f25701a == 11) {
                        this.f25174a = jbVar.m977a();
                        continue;
                        jbVar.mo956g();
                    }
                    break;
                case 3:
                    if (a.f25701a == 11) {
                        this.f25178b = jbVar.m977a();
                        continue;
                        jbVar.mo956g();
                    }
                    break;
                case 4:
                    if (a.f25701a == 11) {
                        this.f25180c = jbVar.m977a();
                        continue;
                        jbVar.mo956g();
                    }
                    break;
                case 5:
                    if (a.f25701a == 10) {
                        this.f25171a = jbVar.m983a();
                        m1544a(true);
                        continue;
                        jbVar.mo956g();
                    }
                    break;
                case 6:
                    if (a.f25701a == 10) {
                        this.f25177b = jbVar.m983a();
                        m1541b(true);
                        continue;
                        jbVar.mo956g();
                    }
                    break;
                case 7:
                    if (a.f25701a == 11) {
                        this.f25181d = jbVar.m977a();
                        continue;
                        jbVar.mo956g();
                    }
                    break;
                case 8:
                    if (a.f25701a == 11) {
                        this.f25182e = jbVar.m977a();
                        continue;
                        jbVar.mo956g();
                    }
                    break;
                case 9:
                    if (a.f25701a == 11) {
                        this.f25183f = jbVar.m977a();
                        continue;
                        jbVar.mo956g();
                    }
                    break;
                case 10:
                    if (a.f25701a == 11) {
                        this.f25184g = jbVar.m977a();
                        continue;
                        jbVar.mo956g();
                    }
                    break;
                case 11:
                    if (a.f25701a == 11) {
                        this.f25185h = jbVar.m977a();
                        continue;
                        jbVar.mo956g();
                    }
                    break;
                case 12:
                    if (a.f25701a == 12) {
                        this.f25172a = new C6557hs();
                        this.f25172a.mo1015a(jbVar);
                        continue;
                        jbVar.mo956g();
                    }
                    break;
                case 13:
                    if (a.f25701a == 11) {
                        this.f25186i = jbVar.m977a();
                        continue;
                        jbVar.mo956g();
                    }
                    break;
                case 14:
                    if (a.f25701a == 2) {
                        this.f25176a = jbVar.m973a();
                        m1538c(true);
                        continue;
                        jbVar.mo956g();
                    }
                    break;
                case 15:
                    if (a.f25701a == 11) {
                        this.f25187j = jbVar.m977a();
                        continue;
                        jbVar.mo956g();
                    }
                    break;
                case 16:
                    if (a.f25701a == 10) {
                        this.f25179c = jbVar.m983a();
                        m1536d(true);
                        continue;
                        jbVar.mo956g();
                    }
                    break;
                case 20:
                    if (a.f25701a == 11) {
                        this.f25188k = jbVar.m977a();
                        continue;
                        jbVar.mo956g();
                    }
                    break;
                case 21:
                    if (a.f25701a == 11) {
                        this.f25189l = jbVar.m977a();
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
    public void m1544a(boolean z) {
        this.f25175a.set(0, z);
    }

    /* renamed from: a */
    public boolean m1547a() {
        return this.f25173a != null;
    }

    /* renamed from: a */
    public boolean m1545a(C6556hr hrVar) {
        if (hrVar == null) {
            return false;
        }
        boolean a = m1547a();
        boolean a2 = hrVar.m1547a();
        if ((a || a2) && (!a || !a2 || !this.f25173a.m1473a(hrVar.f25173a))) {
            return false;
        }
        boolean b = m1542b();
        boolean b2 = hrVar.m1542b();
        if ((b || b2) && (!b || !b2 || !this.f25174a.equals(hrVar.f25174a))) {
            return false;
        }
        boolean c = m1539c();
        boolean c2 = hrVar.m1539c();
        if ((c || c2) && (!c || !c2 || !this.f25178b.equals(hrVar.f25178b))) {
            return false;
        }
        boolean d = m1537d();
        boolean d2 = hrVar.m1537d();
        if ((d || d2) && (!d || !d2 || !this.f25180c.equals(hrVar.f25180c))) {
            return false;
        }
        boolean e = m1535e();
        boolean e2 = hrVar.m1535e();
        if ((e || e2) && (!e || !e2 || this.f25171a != hrVar.f25171a)) {
            return false;
        }
        boolean f = m1534f();
        boolean f2 = hrVar.m1534f();
        if ((f || f2) && (!f || !f2 || this.f25177b != hrVar.f25177b)) {
            return false;
        }
        boolean g = m1533g();
        boolean g2 = hrVar.m1533g();
        if ((g || g2) && (!g || !g2 || !this.f25181d.equals(hrVar.f25181d))) {
            return false;
        }
        boolean h = m1532h();
        boolean h2 = hrVar.m1532h();
        if ((h || h2) && (!h || !h2 || !this.f25182e.equals(hrVar.f25182e))) {
            return false;
        }
        boolean i = m1531i();
        boolean i2 = hrVar.m1531i();
        if ((i || i2) && (!i || !i2 || !this.f25183f.equals(hrVar.f25183f))) {
            return false;
        }
        boolean j = m1530j();
        boolean j2 = hrVar.m1530j();
        if ((j || j2) && (!j || !j2 || !this.f25184g.equals(hrVar.f25184g))) {
            return false;
        }
        boolean k = m1529k();
        boolean k2 = hrVar.m1529k();
        if ((k || k2) && (!k || !k2 || !this.f25185h.equals(hrVar.f25185h))) {
            return false;
        }
        boolean l = m1528l();
        boolean l2 = hrVar.m1528l();
        if ((l || l2) && (!l || !l2 || !this.f25172a.m1512a(hrVar.f25172a))) {
            return false;
        }
        boolean m = m1527m();
        boolean m2 = hrVar.m1527m();
        if ((m || m2) && (!m || !m2 || !this.f25186i.equals(hrVar.f25186i))) {
            return false;
        }
        boolean n = m1526n();
        boolean n2 = hrVar.m1526n();
        if ((n || n2) && (!n || !n2 || this.f25176a != hrVar.f25176a)) {
            return false;
        }
        boolean o = m1525o();
        boolean o2 = hrVar.m1525o();
        if ((o || o2) && (!o || !o2 || !this.f25187j.equals(hrVar.f25187j))) {
            return false;
        }
        boolean p = m1524p();
        boolean p2 = hrVar.m1524p();
        if ((p || p2) && (!p || !p2 || this.f25179c != hrVar.f25179c)) {
            return false;
        }
        boolean q = m1523q();
        boolean q2 = hrVar.m1523q();
        if ((q || q2) && (!q || !q2 || !this.f25188k.equals(hrVar.f25188k))) {
            return false;
        }
        boolean r = m1522r();
        boolean r2 = hrVar.m1522r();
        if (r || r2) {
            return r && r2 && this.f25189l.equals(hrVar.f25189l);
        }
        return true;
    }

    /* renamed from: b */
    public String m1543b() {
        return this.f25178b;
    }

    @Override // com.xiaomi.push.AbstractC6582iq
    /* renamed from: b */
    public void mo1014b(AbstractC6599jb jbVar) {
        m1548a();
        jbVar.mo966a(f25153a);
        if (this.f25173a != null && m1547a()) {
            jbVar.mo969a(f25152a);
            this.f25173a.mo1014b(jbVar);
            jbVar.mo961b();
        }
        if (this.f25174a != null) {
            jbVar.mo969a(f25154b);
            jbVar.mo965a(this.f25174a);
            jbVar.mo961b();
        }
        if (this.f25178b != null) {
            jbVar.mo969a(f25155c);
            jbVar.mo965a(this.f25178b);
            jbVar.mo961b();
        }
        if (this.f25180c != null) {
            jbVar.mo969a(f25156d);
            jbVar.mo965a(this.f25180c);
            jbVar.mo961b();
        }
        if (m1535e()) {
            jbVar.mo969a(f25157e);
            jbVar.mo970a(this.f25171a);
            jbVar.mo961b();
        }
        if (m1534f()) {
            jbVar.mo969a(f25158f);
            jbVar.mo970a(this.f25177b);
            jbVar.mo961b();
        }
        if (this.f25181d != null && m1533g()) {
            jbVar.mo969a(f25159g);
            jbVar.mo965a(this.f25181d);
            jbVar.mo961b();
        }
        if (this.f25182e != null && m1532h()) {
            jbVar.mo969a(f25160h);
            jbVar.mo965a(this.f25182e);
            jbVar.mo961b();
        }
        if (this.f25183f != null && m1531i()) {
            jbVar.mo969a(f25161i);
            jbVar.mo965a(this.f25183f);
            jbVar.mo961b();
        }
        if (this.f25184g != null && m1530j()) {
            jbVar.mo969a(f25162j);
            jbVar.mo965a(this.f25184g);
            jbVar.mo961b();
        }
        if (this.f25185h != null && m1529k()) {
            jbVar.mo969a(f25163k);
            jbVar.mo965a(this.f25185h);
            jbVar.mo961b();
        }
        if (this.f25172a != null && m1528l()) {
            jbVar.mo969a(f25164l);
            this.f25172a.mo1014b(jbVar);
            jbVar.mo961b();
        }
        if (this.f25186i != null && m1527m()) {
            jbVar.mo969a(f25165m);
            jbVar.mo965a(this.f25186i);
            jbVar.mo961b();
        }
        if (m1526n()) {
            jbVar.mo969a(f25166n);
            jbVar.mo962a(this.f25176a);
            jbVar.mo961b();
        }
        if (this.f25187j != null && m1525o()) {
            jbVar.mo969a(f25167o);
            jbVar.mo965a(this.f25187j);
            jbVar.mo961b();
        }
        if (m1524p()) {
            jbVar.mo969a(f25168p);
            jbVar.mo970a(this.f25179c);
            jbVar.mo961b();
        }
        if (this.f25188k != null && m1523q()) {
            jbVar.mo969a(f25169q);
            jbVar.mo965a(this.f25188k);
            jbVar.mo961b();
        }
        if (this.f25189l != null && m1522r()) {
            jbVar.mo969a(f25170r);
            jbVar.mo965a(this.f25189l);
            jbVar.mo961b();
        }
        jbVar.mo960c();
        jbVar.m974a();
    }

    /* renamed from: b */
    public void m1541b(boolean z) {
        this.f25175a.set(1, z);
    }

    /* renamed from: b */
    public boolean m1542b() {
        return this.f25174a != null;
    }

    /* renamed from: c */
    public String m1540c() {
        return this.f25180c;
    }

    /* renamed from: c */
    public void m1538c(boolean z) {
        this.f25175a.set(2, z);
    }

    /* renamed from: c */
    public boolean m1539c() {
        return this.f25178b != null;
    }

    /* renamed from: d */
    public void m1536d(boolean z) {
        this.f25175a.set(3, z);
    }

    /* renamed from: d */
    public boolean m1537d() {
        return this.f25180c != null;
    }

    /* renamed from: e */
    public boolean m1535e() {
        return this.f25175a.get(0);
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof C6556hr)) {
            return m1545a((C6556hr) obj);
        }
        return false;
    }

    /* renamed from: f */
    public boolean m1534f() {
        return this.f25175a.get(1);
    }

    /* renamed from: g */
    public boolean m1533g() {
        return this.f25181d != null;
    }

    /* renamed from: h */
    public boolean m1532h() {
        return this.f25182e != null;
    }

    public int hashCode() {
        return 0;
    }

    /* renamed from: i */
    public boolean m1531i() {
        return this.f25183f != null;
    }

    /* renamed from: j */
    public boolean m1530j() {
        return this.f25184g != null;
    }

    /* renamed from: k */
    public boolean m1529k() {
        return this.f25185h != null;
    }

    /* renamed from: l */
    public boolean m1528l() {
        return this.f25172a != null;
    }

    /* renamed from: m */
    public boolean m1527m() {
        return this.f25186i != null;
    }

    /* renamed from: n */
    public boolean m1526n() {
        return this.f25175a.get(2);
    }

    /* renamed from: o */
    public boolean m1525o() {
        return this.f25187j != null;
    }

    /* renamed from: p */
    public boolean m1524p() {
        return this.f25175a.get(3);
    }

    /* renamed from: q */
    public boolean m1523q() {
        return this.f25188k != null;
    }

    /* renamed from: r */
    public boolean m1522r() {
        return this.f25189l != null;
    }

    public String toString() {
        boolean z;
        StringBuilder sb = new StringBuilder("PushMessage(");
        if (m1547a()) {
            sb.append("to:");
            C6559hu huVar = this.f25173a;
            if (huVar == null) {
                sb.append("null");
            } else {
                sb.append(huVar);
            }
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            sb.append(", ");
        }
        sb.append("id:");
        String str = this.f25174a;
        if (str == null) {
            str = "null";
        }
        sb.append(str);
        sb.append(", ");
        sb.append("appId:");
        String str2 = this.f25178b;
        if (str2 == null) {
            str2 = "null";
        }
        sb.append(str2);
        sb.append(", ");
        sb.append("payload:");
        String str3 = this.f25180c;
        if (str3 == null) {
            str3 = "null";
        }
        sb.append(str3);
        if (m1535e()) {
            sb.append(", ");
            sb.append("createAt:");
            sb.append(this.f25171a);
        }
        if (m1534f()) {
            sb.append(", ");
            sb.append("ttl:");
            sb.append(this.f25177b);
        }
        if (m1533g()) {
            sb.append(", ");
            sb.append("collapseKey:");
            String str4 = this.f25181d;
            if (str4 == null) {
                str4 = "null";
            }
            sb.append(str4);
        }
        if (m1532h()) {
            sb.append(", ");
            sb.append("packageName:");
            String str5 = this.f25182e;
            if (str5 == null) {
                str5 = "null";
            }
            sb.append(str5);
        }
        if (m1531i()) {
            sb.append(", ");
            sb.append("regId:");
            String str6 = this.f25183f;
            if (str6 == null) {
                str6 = "null";
            }
            sb.append(str6);
        }
        if (m1530j()) {
            sb.append(", ");
            sb.append("category:");
            String str7 = this.f25184g;
            if (str7 == null) {
                str7 = "null";
            }
            sb.append(str7);
        }
        if (m1529k()) {
            sb.append(", ");
            sb.append("topic:");
            String str8 = this.f25185h;
            if (str8 == null) {
                str8 = "null";
            }
            sb.append(str8);
        }
        if (m1528l()) {
            sb.append(", ");
            sb.append("metaInfo:");
            C6557hs hsVar = this.f25172a;
            if (hsVar == null) {
                sb.append("null");
            } else {
                sb.append(hsVar);
            }
        }
        if (m1527m()) {
            sb.append(", ");
            sb.append("aliasName:");
            String str9 = this.f25186i;
            if (str9 == null) {
                str9 = "null";
            }
            sb.append(str9);
        }
        if (m1526n()) {
            sb.append(", ");
            sb.append("isOnline:");
            sb.append(this.f25176a);
        }
        if (m1525o()) {
            sb.append(", ");
            sb.append("userAccount:");
            String str10 = this.f25187j;
            if (str10 == null) {
                str10 = "null";
            }
            sb.append(str10);
        }
        if (m1524p()) {
            sb.append(", ");
            sb.append("miid:");
            sb.append(this.f25179c);
        }
        if (m1523q()) {
            sb.append(", ");
            sb.append("imeiMd5:");
            String str11 = this.f25188k;
            if (str11 == null) {
                str11 = "null";
            }
            sb.append(str11);
        }
        if (m1522r()) {
            sb.append(", ");
            sb.append("deviceId:");
            String str12 = this.f25189l;
            if (str12 == null) {
                str12 = "null";
            }
            sb.append(str12);
        }
        sb.append(")");
        return sb.toString();
    }
}
