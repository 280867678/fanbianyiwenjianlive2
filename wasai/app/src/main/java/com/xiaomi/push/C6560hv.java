package com.xiaomi.push;

import java.io.Serializable;
import java.util.BitSet;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.xiaomi.push.hv */
/* loaded from: classes2.dex */
public class C6560hv implements AbstractC6582iq<C6560hv, Object>, Serializable, Cloneable {

    /* renamed from: a */
    public int f25258a;

    /* renamed from: a */
    public long f25259a;

    /* renamed from: a */
    public C6559hu f25260a;

    /* renamed from: a */
    public C6574ii f25261a;

    /* renamed from: a */
    public String f25262a;

    /* renamed from: a */
    public Map<String, String> f25264a;

    /* renamed from: a */
    public short f25265a;

    /* renamed from: b */
    public String f25267b;

    /* renamed from: b */
    public short f25268b;

    /* renamed from: c */
    public String f25269c;

    /* renamed from: d */
    public String f25270d;

    /* renamed from: e */
    public String f25271e;

    /* renamed from: f */
    public String f25272f;

    /* renamed from: g */
    public String f25273g;

    /* renamed from: h */
    public String f25274h;

    /* renamed from: i */
    public String f25275i;

    /* renamed from: j */
    public String f25276j;

    /* renamed from: k */
    public String f25277k;

    /* renamed from: l */
    public String f25278l;

    /* renamed from: a */
    private static final C6604jg f25238a = new C6604jg("XmPushActionAckMessage");

    /* renamed from: a */
    private static final C6592iy f25237a = new C6592iy("", (byte) 11, 1);

    /* renamed from: b */
    private static final C6592iy f25239b = new C6592iy("", (byte) 12, 2);

    /* renamed from: c */
    private static final C6592iy f25240c = new C6592iy("", (byte) 11, 3);

    /* renamed from: d */
    private static final C6592iy f25241d = new C6592iy("", (byte) 11, 4);

    /* renamed from: e */
    private static final C6592iy f25242e = new C6592iy("", (byte) 10, 5);

    /* renamed from: f */
    private static final C6592iy f25243f = new C6592iy("", (byte) 11, 6);

    /* renamed from: g */
    private static final C6592iy f25244g = new C6592iy("", (byte) 11, 7);

    /* renamed from: h */
    private static final C6592iy f25245h = new C6592iy("", (byte) 12, 8);

    /* renamed from: i */
    private static final C6592iy f25246i = new C6592iy("", (byte) 11, 9);

    /* renamed from: j */
    private static final C6592iy f25247j = new C6592iy("", (byte) 11, 10);

    /* renamed from: k */
    private static final C6592iy f25248k = new C6592iy("", (byte) 2, 11);

    /* renamed from: l */
    private static final C6592iy f25249l = new C6592iy("", (byte) 11, 12);

    /* renamed from: m */
    private static final C6592iy f25250m = new C6592iy("", (byte) 11, 13);

    /* renamed from: n */
    private static final C6592iy f25251n = new C6592iy("", (byte) 11, 14);

    /* renamed from: o */
    private static final C6592iy f25252o = new C6592iy("", (byte) 6, 15);

    /* renamed from: p */
    private static final C6592iy f25253p = new C6592iy("", (byte) 6, 16);

    /* renamed from: q */
    private static final C6592iy f25254q = new C6592iy("", (byte) 11, 20);

    /* renamed from: r */
    private static final C6592iy f25255r = new C6592iy("", (byte) 11, 21);

    /* renamed from: s */
    private static final C6592iy f25256s = new C6592iy("", (byte) 8, 22);

    /* renamed from: t */
    private static final C6592iy f25257t = new C6592iy("", (byte) 13, 23);

    /* renamed from: a */
    private BitSet f25263a = new BitSet(5);

    /* renamed from: a */
    public boolean f25266a = false;

    /* renamed from: a */
    public int compareTo(C6560hv hvVar) {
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
        int a19;
        int a20;
        if (!getClass().equals(hvVar.getClass())) {
            return getClass().getName().compareTo(hvVar.getClass().getName());
        }
        int compareTo = Boolean.valueOf(m1464a()).compareTo(Boolean.valueOf(hvVar.m1464a()));
        if (compareTo != 0) {
            return compareTo;
        }
        if (m1464a() && (a20 = C6583ir.m1008a(this.f25262a, hvVar.f25262a)) != 0) {
            return a20;
        }
        int compareTo2 = Boolean.valueOf(m1457b()).compareTo(Boolean.valueOf(hvVar.m1457b()));
        if (compareTo2 != 0) {
            return compareTo2;
        }
        if (m1457b() && (a19 = C6583ir.m1009a(this.f25260a, hvVar.f25260a)) != 0) {
            return a19;
        }
        int compareTo3 = Boolean.valueOf(m1454c()).compareTo(Boolean.valueOf(hvVar.m1454c()));
        if (compareTo3 != 0) {
            return compareTo3;
        }
        if (m1454c() && (a18 = C6583ir.m1008a(this.f25267b, hvVar.f25267b)) != 0) {
            return a18;
        }
        int compareTo4 = Boolean.valueOf(m1451d()).compareTo(Boolean.valueOf(hvVar.m1451d()));
        if (compareTo4 != 0) {
            return compareTo4;
        }
        if (m1451d() && (a17 = C6583ir.m1008a(this.f25269c, hvVar.f25269c)) != 0) {
            return a17;
        }
        int compareTo5 = Boolean.valueOf(m1448e()).compareTo(Boolean.valueOf(hvVar.m1448e()));
        if (compareTo5 != 0) {
            return compareTo5;
        }
        if (m1448e() && (a16 = C6583ir.m1010a(this.f25259a, hvVar.f25259a)) != 0) {
            return a16;
        }
        int compareTo6 = Boolean.valueOf(m1446f()).compareTo(Boolean.valueOf(hvVar.m1446f()));
        if (compareTo6 != 0) {
            return compareTo6;
        }
        if (m1446f() && (a15 = C6583ir.m1008a(this.f25270d, hvVar.f25270d)) != 0) {
            return a15;
        }
        int compareTo7 = Boolean.valueOf(m1445g()).compareTo(Boolean.valueOf(hvVar.m1445g()));
        if (compareTo7 != 0) {
            return compareTo7;
        }
        if (m1445g() && (a14 = C6583ir.m1008a(this.f25271e, hvVar.f25271e)) != 0) {
            return a14;
        }
        int compareTo8 = Boolean.valueOf(m1444h()).compareTo(Boolean.valueOf(hvVar.m1444h()));
        if (compareTo8 != 0) {
            return compareTo8;
        }
        if (m1444h() && (a13 = C6583ir.m1009a(this.f25261a, hvVar.f25261a)) != 0) {
            return a13;
        }
        int compareTo9 = Boolean.valueOf(m1443i()).compareTo(Boolean.valueOf(hvVar.m1443i()));
        if (compareTo9 != 0) {
            return compareTo9;
        }
        if (m1443i() && (a12 = C6583ir.m1008a(this.f25272f, hvVar.f25272f)) != 0) {
            return a12;
        }
        int compareTo10 = Boolean.valueOf(m1442j()).compareTo(Boolean.valueOf(hvVar.m1442j()));
        if (compareTo10 != 0) {
            return compareTo10;
        }
        if (m1442j() && (a11 = C6583ir.m1008a(this.f25273g, hvVar.f25273g)) != 0) {
            return a11;
        }
        int compareTo11 = Boolean.valueOf(m1441k()).compareTo(Boolean.valueOf(hvVar.m1441k()));
        if (compareTo11 != 0) {
            return compareTo11;
        }
        if (m1441k() && (a10 = C6583ir.m998a(this.f25266a, hvVar.f25266a)) != 0) {
            return a10;
        }
        int compareTo12 = Boolean.valueOf(m1440l()).compareTo(Boolean.valueOf(hvVar.m1440l()));
        if (compareTo12 != 0) {
            return compareTo12;
        }
        if (m1440l() && (a9 = C6583ir.m1008a(this.f25274h, hvVar.f25274h)) != 0) {
            return a9;
        }
        int compareTo13 = Boolean.valueOf(m1439m()).compareTo(Boolean.valueOf(hvVar.m1439m()));
        if (compareTo13 != 0) {
            return compareTo13;
        }
        if (m1439m() && (a8 = C6583ir.m1008a(this.f25275i, hvVar.f25275i)) != 0) {
            return a8;
        }
        int compareTo14 = Boolean.valueOf(m1438n()).compareTo(Boolean.valueOf(hvVar.m1438n()));
        if (compareTo14 != 0) {
            return compareTo14;
        }
        if (m1438n() && (a7 = C6583ir.m1008a(this.f25276j, hvVar.f25276j)) != 0) {
            return a7;
        }
        int compareTo15 = Boolean.valueOf(m1437o()).compareTo(Boolean.valueOf(hvVar.m1437o()));
        if (compareTo15 != 0) {
            return compareTo15;
        }
        if (m1437o() && (a6 = C6583ir.m999a(this.f25265a, hvVar.f25265a)) != 0) {
            return a6;
        }
        int compareTo16 = Boolean.valueOf(m1436p()).compareTo(Boolean.valueOf(hvVar.m1436p()));
        if (compareTo16 != 0) {
            return compareTo16;
        }
        if (m1436p() && (a5 = C6583ir.m999a(this.f25268b, hvVar.f25268b)) != 0) {
            return a5;
        }
        int compareTo17 = Boolean.valueOf(m1435q()).compareTo(Boolean.valueOf(hvVar.m1435q()));
        if (compareTo17 != 0) {
            return compareTo17;
        }
        if (m1435q() && (a4 = C6583ir.m1008a(this.f25277k, hvVar.f25277k)) != 0) {
            return a4;
        }
        int compareTo18 = Boolean.valueOf(m1434r()).compareTo(Boolean.valueOf(hvVar.m1434r()));
        if (compareTo18 != 0) {
            return compareTo18;
        }
        if (m1434r() && (a3 = C6583ir.m1008a(this.f25278l, hvVar.f25278l)) != 0) {
            return a3;
        }
        int compareTo19 = Boolean.valueOf(m1433s()).compareTo(Boolean.valueOf(hvVar.m1433s()));
        if (compareTo19 != 0) {
            return compareTo19;
        }
        if (m1433s() && (a2 = C6583ir.m1011a(this.f25258a, hvVar.f25258a)) != 0) {
            return a2;
        }
        int compareTo20 = Boolean.valueOf(m1432t()).compareTo(Boolean.valueOf(hvVar.m1432t()));
        if (compareTo20 != 0) {
            return compareTo20;
        }
        if (!m1432t() || (a = C6583ir.m1001a(this.f25264a, hvVar.f25264a)) == 0) {
            return 0;
        }
        return a;
    }

    /* renamed from: a */
    public C6560hv m1463a(long j) {
        this.f25259a = j;
        m1458a(true);
        return this;
    }

    /* renamed from: a */
    public C6560hv m1460a(String str) {
        this.f25267b = str;
        return this;
    }

    /* renamed from: a */
    public C6560hv m1459a(short s) {
        this.f25265a = s;
        m1452c(true);
        return this;
    }

    /* renamed from: a */
    public void m1465a() {
        if (this.f25267b == null) {
            throw new C6600jc("Required field 'id' was not present! Struct: " + toString());
        } else if (this.f25269c == null) {
            throw new C6600jc("Required field 'appId' was not present! Struct: " + toString());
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
                if (m1448e()) {
                    m1465a();
                    return;
                }
                throw new C6600jc("Required field 'messageTs' was not found in serialized data! Struct: " + toString());
            }
            switch (a.f25703a) {
                case 1:
                    if (a.f25701a == 11) {
                        this.f25262a = jbVar.m977a();
                        continue;
                        jbVar.mo956g();
                    }
                    break;
                case 2:
                    if (a.f25701a == 12) {
                        this.f25260a = new C6559hu();
                        this.f25260a.mo1015a(jbVar);
                        continue;
                        jbVar.mo956g();
                    }
                    break;
                case 3:
                    if (a.f25701a == 11) {
                        this.f25267b = jbVar.m977a();
                        continue;
                        jbVar.mo956g();
                    }
                    break;
                case 4:
                    if (a.f25701a == 11) {
                        this.f25269c = jbVar.m977a();
                        continue;
                        jbVar.mo956g();
                    }
                    break;
                case 5:
                    if (a.f25701a == 10) {
                        this.f25259a = jbVar.m983a();
                        m1458a(true);
                        continue;
                        jbVar.mo956g();
                    }
                    break;
                case 6:
                    if (a.f25701a == 11) {
                        this.f25270d = jbVar.m977a();
                        continue;
                        jbVar.mo956g();
                    }
                    break;
                case 7:
                    if (a.f25701a == 11) {
                        this.f25271e = jbVar.m977a();
                        continue;
                        jbVar.mo956g();
                    }
                    break;
                case 8:
                    if (a.f25701a == 12) {
                        this.f25261a = new C6574ii();
                        this.f25261a.mo1015a(jbVar);
                        continue;
                        jbVar.mo956g();
                    }
                    break;
                case 9:
                    if (a.f25701a == 11) {
                        this.f25272f = jbVar.m977a();
                        continue;
                        jbVar.mo956g();
                    }
                    break;
                case 10:
                    if (a.f25701a == 11) {
                        this.f25273g = jbVar.m977a();
                        continue;
                        jbVar.mo956g();
                    }
                    break;
                case 11:
                    if (a.f25701a == 2) {
                        this.f25266a = jbVar.m973a();
                        m1455b(true);
                        continue;
                        jbVar.mo956g();
                    }
                    break;
                case 12:
                    if (a.f25701a == 11) {
                        this.f25274h = jbVar.m977a();
                        continue;
                        jbVar.mo956g();
                    }
                    break;
                case 13:
                    if (a.f25701a == 11) {
                        this.f25275i = jbVar.m977a();
                        continue;
                        jbVar.mo956g();
                    }
                    break;
                case 14:
                    if (a.f25701a == 11) {
                        this.f25276j = jbVar.m977a();
                        continue;
                        jbVar.mo956g();
                    }
                    break;
                case 15:
                    if (a.f25701a == 6) {
                        this.f25265a = jbVar.m975a();
                        m1452c(true);
                        continue;
                        jbVar.mo956g();
                    }
                    break;
                case 16:
                    if (a.f25701a == 6) {
                        this.f25268b = jbVar.m975a();
                        m1449d(true);
                        continue;
                        jbVar.mo956g();
                    }
                    break;
                case 20:
                    if (a.f25701a == 11) {
                        this.f25277k = jbVar.m977a();
                        continue;
                        jbVar.mo956g();
                    }
                    break;
                case 21:
                    if (a.f25701a == 11) {
                        this.f25278l = jbVar.m977a();
                        continue;
                        jbVar.mo956g();
                    }
                    break;
                case 22:
                    if (a.f25701a == 8) {
                        this.f25258a = jbVar.m984a();
                        m1447e(true);
                        continue;
                        jbVar.mo956g();
                    }
                    break;
                case 23:
                    if (a.f25701a == 13) {
                        C6598ja a2 = jbVar.m980a();
                        this.f25264a = new HashMap(a2.f25712a * 2);
                        for (int i = 0; i < a2.f25712a; i++) {
                            this.f25264a.put(jbVar.m977a(), jbVar.m977a());
                        }
                        jbVar.mo955h();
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
    public void m1458a(boolean z) {
        this.f25263a.set(0, z);
    }

    /* renamed from: a */
    public boolean m1464a() {
        return this.f25262a != null;
    }

    /* renamed from: a */
    public boolean m1461a(C6560hv hvVar) {
        if (hvVar == null) {
            return false;
        }
        boolean a = m1464a();
        boolean a2 = hvVar.m1464a();
        if ((a || a2) && (!a || !a2 || !this.f25262a.equals(hvVar.f25262a))) {
            return false;
        }
        boolean b = m1457b();
        boolean b2 = hvVar.m1457b();
        if ((b || b2) && (!b || !b2 || !this.f25260a.m1473a(hvVar.f25260a))) {
            return false;
        }
        boolean c = m1454c();
        boolean c2 = hvVar.m1454c();
        if ((c || c2) && (!c || !c2 || !this.f25267b.equals(hvVar.f25267b))) {
            return false;
        }
        boolean d = m1451d();
        boolean d2 = hvVar.m1451d();
        if (((d || d2) && (!d || !d2 || !this.f25269c.equals(hvVar.f25269c))) || this.f25259a != hvVar.f25259a) {
            return false;
        }
        boolean f = m1446f();
        boolean f2 = hvVar.m1446f();
        if ((f || f2) && (!f || !f2 || !this.f25270d.equals(hvVar.f25270d))) {
            return false;
        }
        boolean g = m1445g();
        boolean g2 = hvVar.m1445g();
        if ((g || g2) && (!g || !g2 || !this.f25271e.equals(hvVar.f25271e))) {
            return false;
        }
        boolean h = m1444h();
        boolean h2 = hvVar.m1444h();
        if ((h || h2) && (!h || !h2 || !this.f25261a.m1138a(hvVar.f25261a))) {
            return false;
        }
        boolean i = m1443i();
        boolean i2 = hvVar.m1443i();
        if ((i || i2) && (!i || !i2 || !this.f25272f.equals(hvVar.f25272f))) {
            return false;
        }
        boolean j = m1442j();
        boolean j2 = hvVar.m1442j();
        if ((j || j2) && (!j || !j2 || !this.f25273g.equals(hvVar.f25273g))) {
            return false;
        }
        boolean k = m1441k();
        boolean k2 = hvVar.m1441k();
        if ((k || k2) && (!k || !k2 || this.f25266a != hvVar.f25266a)) {
            return false;
        }
        boolean l = m1440l();
        boolean l2 = hvVar.m1440l();
        if ((l || l2) && (!l || !l2 || !this.f25274h.equals(hvVar.f25274h))) {
            return false;
        }
        boolean m = m1439m();
        boolean m2 = hvVar.m1439m();
        if ((m || m2) && (!m || !m2 || !this.f25275i.equals(hvVar.f25275i))) {
            return false;
        }
        boolean n = m1438n();
        boolean n2 = hvVar.m1438n();
        if ((n || n2) && (!n || !n2 || !this.f25276j.equals(hvVar.f25276j))) {
            return false;
        }
        boolean o = m1437o();
        boolean o2 = hvVar.m1437o();
        if ((o || o2) && (!o || !o2 || this.f25265a != hvVar.f25265a)) {
            return false;
        }
        boolean p = m1436p();
        boolean p2 = hvVar.m1436p();
        if ((p || p2) && (!p || !p2 || this.f25268b != hvVar.f25268b)) {
            return false;
        }
        boolean q = m1435q();
        boolean q2 = hvVar.m1435q();
        if ((q || q2) && (!q || !q2 || !this.f25277k.equals(hvVar.f25277k))) {
            return false;
        }
        boolean r = m1434r();
        boolean r2 = hvVar.m1434r();
        if ((r || r2) && (!r || !r2 || !this.f25278l.equals(hvVar.f25278l))) {
            return false;
        }
        boolean s = m1433s();
        boolean s2 = hvVar.m1433s();
        if ((s || s2) && (!s || !s2 || this.f25258a != hvVar.f25258a)) {
            return false;
        }
        boolean t = m1432t();
        boolean t2 = hvVar.m1432t();
        if (t || t2) {
            return t && t2 && this.f25264a.equals(hvVar.f25264a);
        }
        return true;
    }

    /* renamed from: b */
    public C6560hv m1456b(String str) {
        this.f25269c = str;
        return this;
    }

    @Override // com.xiaomi.push.AbstractC6582iq
    /* renamed from: b */
    public void mo1014b(AbstractC6599jb jbVar) {
        m1465a();
        jbVar.mo966a(f25238a);
        if (this.f25262a != null && m1464a()) {
            jbVar.mo969a(f25237a);
            jbVar.mo965a(this.f25262a);
            jbVar.mo961b();
        }
        if (this.f25260a != null && m1457b()) {
            jbVar.mo969a(f25239b);
            this.f25260a.mo1014b(jbVar);
            jbVar.mo961b();
        }
        if (this.f25267b != null) {
            jbVar.mo969a(f25240c);
            jbVar.mo965a(this.f25267b);
            jbVar.mo961b();
        }
        if (this.f25269c != null) {
            jbVar.mo969a(f25241d);
            jbVar.mo965a(this.f25269c);
            jbVar.mo961b();
        }
        jbVar.mo969a(f25242e);
        jbVar.mo970a(this.f25259a);
        jbVar.mo961b();
        if (this.f25270d != null && m1446f()) {
            jbVar.mo969a(f25243f);
            jbVar.mo965a(this.f25270d);
            jbVar.mo961b();
        }
        if (this.f25271e != null && m1445g()) {
            jbVar.mo969a(f25244g);
            jbVar.mo965a(this.f25271e);
            jbVar.mo961b();
        }
        if (this.f25261a != null && m1444h()) {
            jbVar.mo969a(f25245h);
            this.f25261a.mo1014b(jbVar);
            jbVar.mo961b();
        }
        if (this.f25272f != null && m1443i()) {
            jbVar.mo969a(f25246i);
            jbVar.mo965a(this.f25272f);
            jbVar.mo961b();
        }
        if (this.f25273g != null && m1442j()) {
            jbVar.mo969a(f25247j);
            jbVar.mo965a(this.f25273g);
            jbVar.mo961b();
        }
        if (m1441k()) {
            jbVar.mo969a(f25248k);
            jbVar.mo962a(this.f25266a);
            jbVar.mo961b();
        }
        if (this.f25274h != null && m1440l()) {
            jbVar.mo969a(f25249l);
            jbVar.mo965a(this.f25274h);
            jbVar.mo961b();
        }
        if (this.f25275i != null && m1439m()) {
            jbVar.mo969a(f25250m);
            jbVar.mo965a(this.f25275i);
            jbVar.mo961b();
        }
        if (this.f25276j != null && m1438n()) {
            jbVar.mo969a(f25251n);
            jbVar.mo965a(this.f25276j);
            jbVar.mo961b();
        }
        if (m1437o()) {
            jbVar.mo969a(f25252o);
            jbVar.mo963a(this.f25265a);
            jbVar.mo961b();
        }
        if (m1436p()) {
            jbVar.mo969a(f25253p);
            jbVar.mo963a(this.f25268b);
            jbVar.mo961b();
        }
        if (this.f25277k != null && m1435q()) {
            jbVar.mo969a(f25254q);
            jbVar.mo965a(this.f25277k);
            jbVar.mo961b();
        }
        if (this.f25278l != null && m1434r()) {
            jbVar.mo969a(f25255r);
            jbVar.mo965a(this.f25278l);
            jbVar.mo961b();
        }
        if (m1433s()) {
            jbVar.mo969a(f25256s);
            jbVar.mo26351a(this.f25258a);
            jbVar.mo961b();
        }
        if (this.f25264a != null && m1432t()) {
            jbVar.mo969a(f25257t);
            jbVar.mo967a(new C6598ja((byte) 11, (byte) 11, this.f25264a.size()));
            for (Map.Entry<String, String> entry : this.f25264a.entrySet()) {
                jbVar.mo965a(entry.getKey());
                jbVar.mo965a(entry.getValue());
            }
            jbVar.mo959d();
            jbVar.mo961b();
        }
        jbVar.mo960c();
        jbVar.m974a();
    }

    /* renamed from: b */
    public void m1455b(boolean z) {
        this.f25263a.set(1, z);
    }

    /* renamed from: b */
    public boolean m1457b() {
        return this.f25260a != null;
    }

    /* renamed from: c */
    public C6560hv m1453c(String str) {
        this.f25270d = str;
        return this;
    }

    /* renamed from: c */
    public void m1452c(boolean z) {
        this.f25263a.set(2, z);
    }

    /* renamed from: c */
    public boolean m1454c() {
        return this.f25267b != null;
    }

    /* renamed from: d */
    public C6560hv m1450d(String str) {
        this.f25271e = str;
        return this;
    }

    /* renamed from: d */
    public void m1449d(boolean z) {
        this.f25263a.set(3, z);
    }

    /* renamed from: d */
    public boolean m1451d() {
        return this.f25269c != null;
    }

    /* renamed from: e */
    public void m1447e(boolean z) {
        this.f25263a.set(4, z);
    }

    /* renamed from: e */
    public boolean m1448e() {
        return this.f25263a.get(0);
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof C6560hv)) {
            return m1461a((C6560hv) obj);
        }
        return false;
    }

    /* renamed from: f */
    public boolean m1446f() {
        return this.f25270d != null;
    }

    /* renamed from: g */
    public boolean m1445g() {
        return this.f25271e != null;
    }

    /* renamed from: h */
    public boolean m1444h() {
        return this.f25261a != null;
    }

    public int hashCode() {
        return 0;
    }

    /* renamed from: i */
    public boolean m1443i() {
        return this.f25272f != null;
    }

    /* renamed from: j */
    public boolean m1442j() {
        return this.f25273g != null;
    }

    /* renamed from: k */
    public boolean m1441k() {
        return this.f25263a.get(1);
    }

    /* renamed from: l */
    public boolean m1440l() {
        return this.f25274h != null;
    }

    /* renamed from: m */
    public boolean m1439m() {
        return this.f25275i != null;
    }

    /* renamed from: n */
    public boolean m1438n() {
        return this.f25276j != null;
    }

    /* renamed from: o */
    public boolean m1437o() {
        return this.f25263a.get(2);
    }

    /* renamed from: p */
    public boolean m1436p() {
        return this.f25263a.get(3);
    }

    /* renamed from: q */
    public boolean m1435q() {
        return this.f25277k != null;
    }

    /* renamed from: r */
    public boolean m1434r() {
        return this.f25278l != null;
    }

    /* renamed from: s */
    public boolean m1433s() {
        return this.f25263a.get(4);
    }

    /* renamed from: t */
    public boolean m1432t() {
        return this.f25264a != null;
    }

    public String toString() {
        boolean z;
        StringBuilder sb = new StringBuilder("XmPushActionAckMessage(");
        if (m1464a()) {
            sb.append("debug:");
            String str = this.f25262a;
            if (str == null) {
                str = "null";
            }
            sb.append(str);
            z = false;
        } else {
            z = true;
        }
        if (m1457b()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append("target:");
            C6559hu huVar = this.f25260a;
            if (huVar == null) {
                sb.append("null");
            } else {
                sb.append(huVar);
            }
            z = false;
        }
        if (!z) {
            sb.append(", ");
        }
        sb.append("id:");
        String str2 = this.f25267b;
        if (str2 == null) {
            str2 = "null";
        }
        sb.append(str2);
        sb.append(", ");
        sb.append("appId:");
        String str3 = this.f25269c;
        if (str3 == null) {
            str3 = "null";
        }
        sb.append(str3);
        sb.append(", ");
        sb.append("messageTs:");
        sb.append(this.f25259a);
        if (m1446f()) {
            sb.append(", ");
            sb.append("topic:");
            String str4 = this.f25270d;
            if (str4 == null) {
                str4 = "null";
            }
            sb.append(str4);
        }
        if (m1445g()) {
            sb.append(", ");
            sb.append("aliasName:");
            String str5 = this.f25271e;
            if (str5 == null) {
                str5 = "null";
            }
            sb.append(str5);
        }
        if (m1444h()) {
            sb.append(", ");
            sb.append("request:");
            C6574ii iiVar = this.f25261a;
            if (iiVar == null) {
                sb.append("null");
            } else {
                sb.append(iiVar);
            }
        }
        if (m1443i()) {
            sb.append(", ");
            sb.append("packageName:");
            String str6 = this.f25272f;
            if (str6 == null) {
                str6 = "null";
            }
            sb.append(str6);
        }
        if (m1442j()) {
            sb.append(", ");
            sb.append("category:");
            String str7 = this.f25273g;
            if (str7 == null) {
                str7 = "null";
            }
            sb.append(str7);
        }
        if (m1441k()) {
            sb.append(", ");
            sb.append("isOnline:");
            sb.append(this.f25266a);
        }
        if (m1440l()) {
            sb.append(", ");
            sb.append("regId:");
            String str8 = this.f25274h;
            if (str8 == null) {
                str8 = "null";
            }
            sb.append(str8);
        }
        if (m1439m()) {
            sb.append(", ");
            sb.append("callbackUrl:");
            String str9 = this.f25275i;
            if (str9 == null) {
                str9 = "null";
            }
            sb.append(str9);
        }
        if (m1438n()) {
            sb.append(", ");
            sb.append("userAccount:");
            String str10 = this.f25276j;
            if (str10 == null) {
                str10 = "null";
            }
            sb.append(str10);
        }
        if (m1437o()) {
            sb.append(", ");
            sb.append("deviceStatus:");
            sb.append((int) this.f25265a);
        }
        if (m1436p()) {
            sb.append(", ");
            sb.append("geoMsgStatus:");
            sb.append((int) this.f25268b);
        }
        if (m1435q()) {
            sb.append(", ");
            sb.append("imeiMd5:");
            String str11 = this.f25277k;
            if (str11 == null) {
                str11 = "null";
            }
            sb.append(str11);
        }
        if (m1434r()) {
            sb.append(", ");
            sb.append("deviceId:");
            String str12 = this.f25278l;
            if (str12 == null) {
                str12 = "null";
            }
            sb.append(str12);
        }
        if (m1433s()) {
            sb.append(", ");
            sb.append("passThrough:");
            sb.append(this.f25258a);
        }
        if (m1432t()) {
            sb.append(", ");
            sb.append("extra:");
            Map<String, String> map = this.f25264a;
            if (map == null) {
                sb.append("null");
            } else {
                sb.append(map);
            }
        }
        sb.append(")");
        return sb.toString();
    }
}
