package com.xiaomi.push;

import java.io.Serializable;
import java.util.BitSet;

/* renamed from: com.xiaomi.push.hq */
/* loaded from: classes2.dex */
public class C6555hq implements AbstractC6582iq<C6555hq, Object>, Serializable, Cloneable {

    /* renamed from: a */
    public int f25144a;

    /* renamed from: a */
    public long f25145a;

    /* renamed from: a */
    public String f25146a;

    /* renamed from: a */
    private BitSet f25147a = new BitSet(6);

    /* renamed from: a */
    public boolean f25148a;

    /* renamed from: b */
    public int f25149b;

    /* renamed from: b */
    public boolean f25150b;

    /* renamed from: c */
    public int f25151c;

    /* renamed from: a */
    private static final C6604jg f25137a = new C6604jg("OnlineConfigItem");

    /* renamed from: a */
    private static final C6592iy f25136a = new C6592iy("", (byte) 8, 1);

    /* renamed from: b */
    private static final C6592iy f25138b = new C6592iy("", (byte) 8, 2);

    /* renamed from: c */
    private static final C6592iy f25139c = new C6592iy("", (byte) 2, 3);

    /* renamed from: d */
    private static final C6592iy f25140d = new C6592iy("", (byte) 8, 4);

    /* renamed from: e */
    private static final C6592iy f25141e = new C6592iy("", (byte) 10, 5);

    /* renamed from: f */
    private static final C6592iy f25142f = new C6592iy("", (byte) 11, 6);

    /* renamed from: g */
    private static final C6592iy f25143g = new C6592iy("", (byte) 2, 7);

    /* renamed from: a */
    public int m1572a() {
        return this.f25144a;
    }

    /* renamed from: a */
    public int compareTo(C6555hq hqVar) {
        int a;
        int a2;
        int a3;
        int a4;
        int a5;
        int a6;
        int a7;
        if (!getClass().equals(hqVar.getClass())) {
            return getClass().getName().compareTo(hqVar.getClass().getName());
        }
        int compareTo = Boolean.valueOf(m1568a()).compareTo(Boolean.valueOf(hqVar.m1568a()));
        if (compareTo != 0) {
            return compareTo;
        }
        if (m1568a() && (a7 = C6583ir.m1011a(this.f25144a, hqVar.f25144a)) != 0) {
            return a7;
        }
        int compareTo2 = Boolean.valueOf(m1563b()).compareTo(Boolean.valueOf(hqVar.m1563b()));
        if (compareTo2 != 0) {
            return compareTo2;
        }
        if (m1563b() && (a6 = C6583ir.m1011a(this.f25149b, hqVar.f25149b)) != 0) {
            return a6;
        }
        int compareTo3 = Boolean.valueOf(m1560c()).compareTo(Boolean.valueOf(hqVar.m1560c()));
        if (compareTo3 != 0) {
            return compareTo3;
        }
        if (m1560c() && (a5 = C6583ir.m998a(this.f25148a, hqVar.f25148a)) != 0) {
            return a5;
        }
        int compareTo4 = Boolean.valueOf(m1558d()).compareTo(Boolean.valueOf(hqVar.m1558d()));
        if (compareTo4 != 0) {
            return compareTo4;
        }
        if (m1558d() && (a4 = C6583ir.m1011a(this.f25151c, hqVar.f25151c)) != 0) {
            return a4;
        }
        int compareTo5 = Boolean.valueOf(m1556e()).compareTo(Boolean.valueOf(hqVar.m1556e()));
        if (compareTo5 != 0) {
            return compareTo5;
        }
        if (m1556e() && (a3 = C6583ir.m1010a(this.f25145a, hqVar.f25145a)) != 0) {
            return a3;
        }
        int compareTo6 = Boolean.valueOf(m1554f()).compareTo(Boolean.valueOf(hqVar.m1554f()));
        if (compareTo6 != 0) {
            return compareTo6;
        }
        if (m1554f() && (a2 = C6583ir.m1008a(this.f25146a, hqVar.f25146a)) != 0) {
            return a2;
        }
        int compareTo7 = Boolean.valueOf(m1551h()).compareTo(Boolean.valueOf(hqVar.m1551h()));
        if (compareTo7 != 0) {
            return compareTo7;
        }
        if (!m1551h() || (a = C6583ir.m998a(this.f25150b, hqVar.f25150b)) == 0) {
            return 0;
        }
        return a;
    }

    /* renamed from: a */
    public long m1571a() {
        return this.f25145a;
    }

    /* renamed from: a */
    public String m1570a() {
        return this.f25146a;
    }

    /* renamed from: a */
    public void m1569a() {
    }

    @Override // com.xiaomi.push.AbstractC6582iq
    /* renamed from: a */
    public void mo1015a(AbstractC6599jb jbVar) {
        jbVar.m978a();
        while (true) {
            C6592iy a = jbVar.m982a();
            if (a.f25701a == 0) {
                jbVar.mo957f();
                m1569a();
                return;
            }
            switch (a.f25703a) {
                case 1:
                    if (a.f25701a == 8) {
                        this.f25144a = jbVar.m984a();
                        m1565a(true);
                        continue;
                        jbVar.mo956g();
                    }
                    break;
                case 2:
                    if (a.f25701a == 8) {
                        this.f25149b = jbVar.m984a();
                        m1562b(true);
                        continue;
                        jbVar.mo956g();
                    }
                    break;
                case 3:
                    if (a.f25701a == 2) {
                        this.f25148a = jbVar.m973a();
                        m1559c(true);
                        continue;
                        jbVar.mo956g();
                    }
                    break;
                case 4:
                    if (a.f25701a == 8) {
                        this.f25151c = jbVar.m984a();
                        m1557d(true);
                        continue;
                        jbVar.mo956g();
                    }
                    break;
                case 5:
                    if (a.f25701a == 10) {
                        this.f25145a = jbVar.m983a();
                        m1555e(true);
                        continue;
                        jbVar.mo956g();
                    }
                    break;
                case 6:
                    if (a.f25701a == 11) {
                        this.f25146a = jbVar.m977a();
                        continue;
                        jbVar.mo956g();
                    }
                    break;
                case 7:
                    if (a.f25701a == 2) {
                        this.f25150b = jbVar.m973a();
                        m1553f(true);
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
    public void m1565a(boolean z) {
        this.f25147a.set(0, z);
    }

    /* renamed from: a */
    public boolean m1568a() {
        return this.f25147a.get(0);
    }

    /* renamed from: a */
    public boolean m1566a(C6555hq hqVar) {
        if (hqVar == null) {
            return false;
        }
        boolean a = m1568a();
        boolean a2 = hqVar.m1568a();
        if ((a || a2) && (!a || !a2 || this.f25144a != hqVar.f25144a)) {
            return false;
        }
        boolean b = m1563b();
        boolean b2 = hqVar.m1563b();
        if ((b || b2) && (!b || !b2 || this.f25149b != hqVar.f25149b)) {
            return false;
        }
        boolean c = m1560c();
        boolean c2 = hqVar.m1560c();
        if ((c || c2) && (!c || !c2 || this.f25148a != hqVar.f25148a)) {
            return false;
        }
        boolean d = m1558d();
        boolean d2 = hqVar.m1558d();
        if ((d || d2) && (!d || !d2 || this.f25151c != hqVar.f25151c)) {
            return false;
        }
        boolean e = m1556e();
        boolean e2 = hqVar.m1556e();
        if ((e || e2) && (!e || !e2 || this.f25145a != hqVar.f25145a)) {
            return false;
        }
        boolean f = m1554f();
        boolean f2 = hqVar.m1554f();
        if ((f || f2) && (!f || !f2 || !this.f25146a.equals(hqVar.f25146a))) {
            return false;
        }
        boolean h = m1551h();
        boolean h2 = hqVar.m1551h();
        if (h || h2) {
            return h && h2 && this.f25150b == hqVar.f25150b;
        }
        return true;
    }

    /* renamed from: b */
    public int m1564b() {
        return this.f25149b;
    }

    @Override // com.xiaomi.push.AbstractC6582iq
    /* renamed from: b */
    public void mo1014b(AbstractC6599jb jbVar) {
        m1569a();
        jbVar.mo966a(f25137a);
        if (m1568a()) {
            jbVar.mo969a(f25136a);
            jbVar.mo26351a(this.f25144a);
            jbVar.mo961b();
        }
        if (m1563b()) {
            jbVar.mo969a(f25138b);
            jbVar.mo26351a(this.f25149b);
            jbVar.mo961b();
        }
        if (m1560c()) {
            jbVar.mo969a(f25139c);
            jbVar.mo962a(this.f25148a);
            jbVar.mo961b();
        }
        if (m1558d()) {
            jbVar.mo969a(f25140d);
            jbVar.mo26351a(this.f25151c);
            jbVar.mo961b();
        }
        if (m1556e()) {
            jbVar.mo969a(f25141e);
            jbVar.mo970a(this.f25145a);
            jbVar.mo961b();
        }
        if (this.f25146a != null && m1554f()) {
            jbVar.mo969a(f25142f);
            jbVar.mo965a(this.f25146a);
            jbVar.mo961b();
        }
        if (m1551h()) {
            jbVar.mo969a(f25143g);
            jbVar.mo962a(this.f25150b);
            jbVar.mo961b();
        }
        jbVar.mo960c();
        jbVar.m974a();
    }

    /* renamed from: b */
    public void m1562b(boolean z) {
        this.f25147a.set(1, z);
    }

    /* renamed from: b */
    public boolean m1563b() {
        return this.f25147a.get(1);
    }

    /* renamed from: c */
    public int m1561c() {
        return this.f25151c;
    }

    /* renamed from: c */
    public void m1559c(boolean z) {
        this.f25147a.set(2, z);
    }

    /* renamed from: c */
    public boolean m1560c() {
        return this.f25147a.get(2);
    }

    /* renamed from: d */
    public void m1557d(boolean z) {
        this.f25147a.set(3, z);
    }

    /* renamed from: d */
    public boolean m1558d() {
        return this.f25147a.get(3);
    }

    /* renamed from: e */
    public void m1555e(boolean z) {
        this.f25147a.set(4, z);
    }

    /* renamed from: e */
    public boolean m1556e() {
        return this.f25147a.get(4);
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof C6555hq)) {
            return m1566a((C6555hq) obj);
        }
        return false;
    }

    /* renamed from: f */
    public void m1553f(boolean z) {
        this.f25147a.set(5, z);
    }

    /* renamed from: f */
    public boolean m1554f() {
        return this.f25146a != null;
    }

    /* renamed from: g */
    public boolean m1552g() {
        return this.f25150b;
    }

    /* renamed from: h */
    public boolean m1551h() {
        return this.f25147a.get(5);
    }

    public int hashCode() {
        return 0;
    }

    public String toString() {
        boolean z;
        StringBuilder sb = new StringBuilder("OnlineConfigItem(");
        if (m1568a()) {
            sb.append("key:");
            sb.append(this.f25144a);
            z = false;
        } else {
            z = true;
        }
        if (m1563b()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append("type:");
            sb.append(this.f25149b);
            z = false;
        }
        if (m1560c()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append("clear:");
            sb.append(this.f25148a);
            z = false;
        }
        if (m1558d()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append("intValue:");
            sb.append(this.f25151c);
            z = false;
        }
        if (m1556e()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append("longValue:");
            sb.append(this.f25145a);
            z = false;
        }
        if (m1554f()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append("stringValue:");
            String str = this.f25146a;
            if (str == null) {
                str = "null";
            }
            sb.append(str);
            z = false;
        }
        if (m1551h()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append("boolValue:");
            sb.append(this.f25150b);
        }
        sb.append(")");
        return sb.toString();
    }
}
