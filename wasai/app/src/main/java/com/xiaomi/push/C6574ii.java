package com.xiaomi.push;

import java.io.Serializable;
import java.util.BitSet;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.xiaomi.push.ii */
/* loaded from: classes2.dex */
public class C6574ii implements AbstractC6582iq<C6574ii, Object>, Serializable, Cloneable {

    /* renamed from: a */
    public C6556hr f25546a;

    /* renamed from: a */
    public C6559hu f25547a;

    /* renamed from: a */
    public String f25548a;

    /* renamed from: a */
    public Map<String, String> f25550a;

    /* renamed from: b */
    public String f25552b;

    /* renamed from: c */
    public String f25553c;

    /* renamed from: d */
    public String f25554d;

    /* renamed from: e */
    public String f25555e;

    /* renamed from: f */
    public String f25556f;

    /* renamed from: g */
    public String f25557g;

    /* renamed from: h */
    public String f25558h;

    /* renamed from: a */
    private static final C6604jg f25534a = new C6604jg("XmPushActionSendMessage");

    /* renamed from: a */
    private static final C6592iy f25533a = new C6592iy("", (byte) 11, 1);

    /* renamed from: b */
    private static final C6592iy f25535b = new C6592iy("", (byte) 12, 2);

    /* renamed from: c */
    private static final C6592iy f25536c = new C6592iy("", (byte) 11, 3);

    /* renamed from: d */
    private static final C6592iy f25537d = new C6592iy("", (byte) 11, 4);

    /* renamed from: e */
    private static final C6592iy f25538e = new C6592iy("", (byte) 11, 5);

    /* renamed from: f */
    private static final C6592iy f25539f = new C6592iy("", (byte) 11, 6);

    /* renamed from: g */
    private static final C6592iy f25540g = new C6592iy("", (byte) 11, 7);

    /* renamed from: h */
    private static final C6592iy f25541h = new C6592iy("", (byte) 12, 8);

    /* renamed from: i */
    private static final C6592iy f25542i = new C6592iy("", (byte) 2, 9);

    /* renamed from: j */
    private static final C6592iy f25543j = new C6592iy("", (byte) 13, 10);

    /* renamed from: k */
    private static final C6592iy f25544k = new C6592iy("", (byte) 11, 11);

    /* renamed from: l */
    private static final C6592iy f25545l = new C6592iy("", (byte) 11, 12);

    /* renamed from: a */
    private BitSet f25549a = new BitSet(1);

    /* renamed from: a */
    public boolean f25551a = true;

    /* renamed from: a */
    public int compareTo(C6574ii iiVar) {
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
        if (!getClass().equals(iiVar.getClass())) {
            return getClass().getName().compareTo(iiVar.getClass().getName());
        }
        int compareTo = Boolean.valueOf(m1140a()).compareTo(Boolean.valueOf(iiVar.m1140a()));
        if (compareTo != 0) {
            return compareTo;
        }
        if (m1140a() && (a12 = C6583ir.m1008a(this.f25548a, iiVar.f25548a)) != 0) {
            return a12;
        }
        int compareTo2 = Boolean.valueOf(m1135b()).compareTo(Boolean.valueOf(iiVar.m1135b()));
        if (compareTo2 != 0) {
            return compareTo2;
        }
        if (m1135b() && (a11 = C6583ir.m1009a(this.f25547a, iiVar.f25547a)) != 0) {
            return a11;
        }
        int compareTo3 = Boolean.valueOf(m1133c()).compareTo(Boolean.valueOf(iiVar.m1133c()));
        if (compareTo3 != 0) {
            return compareTo3;
        }
        if (m1133c() && (a10 = C6583ir.m1008a(this.f25552b, iiVar.f25552b)) != 0) {
            return a10;
        }
        int compareTo4 = Boolean.valueOf(m1131d()).compareTo(Boolean.valueOf(iiVar.m1131d()));
        if (compareTo4 != 0) {
            return compareTo4;
        }
        if (m1131d() && (a9 = C6583ir.m1008a(this.f25553c, iiVar.f25553c)) != 0) {
            return a9;
        }
        int compareTo5 = Boolean.valueOf(m1129e()).compareTo(Boolean.valueOf(iiVar.m1129e()));
        if (compareTo5 != 0) {
            return compareTo5;
        }
        if (m1129e() && (a8 = C6583ir.m1008a(this.f25554d, iiVar.f25554d)) != 0) {
            return a8;
        }
        int compareTo6 = Boolean.valueOf(m1127f()).compareTo(Boolean.valueOf(iiVar.m1127f()));
        if (compareTo6 != 0) {
            return compareTo6;
        }
        if (m1127f() && (a7 = C6583ir.m1008a(this.f25555e, iiVar.f25555e)) != 0) {
            return a7;
        }
        int compareTo7 = Boolean.valueOf(m1126g()).compareTo(Boolean.valueOf(iiVar.m1126g()));
        if (compareTo7 != 0) {
            return compareTo7;
        }
        if (m1126g() && (a6 = C6583ir.m1008a(this.f25556f, iiVar.f25556f)) != 0) {
            return a6;
        }
        int compareTo8 = Boolean.valueOf(m1125h()).compareTo(Boolean.valueOf(iiVar.m1125h()));
        if (compareTo8 != 0) {
            return compareTo8;
        }
        if (m1125h() && (a5 = C6583ir.m1009a(this.f25546a, iiVar.f25546a)) != 0) {
            return a5;
        }
        int compareTo9 = Boolean.valueOf(m1124i()).compareTo(Boolean.valueOf(iiVar.m1124i()));
        if (compareTo9 != 0) {
            return compareTo9;
        }
        if (m1124i() && (a4 = C6583ir.m998a(this.f25551a, iiVar.f25551a)) != 0) {
            return a4;
        }
        int compareTo10 = Boolean.valueOf(m1123j()).compareTo(Boolean.valueOf(iiVar.m1123j()));
        if (compareTo10 != 0) {
            return compareTo10;
        }
        if (m1123j() && (a3 = C6583ir.m1001a(this.f25550a, iiVar.f25550a)) != 0) {
            return a3;
        }
        int compareTo11 = Boolean.valueOf(m1122k()).compareTo(Boolean.valueOf(iiVar.m1122k()));
        if (compareTo11 != 0) {
            return compareTo11;
        }
        if (m1122k() && (a2 = C6583ir.m1008a(this.f25557g, iiVar.f25557g)) != 0) {
            return a2;
        }
        int compareTo12 = Boolean.valueOf(m1121l()).compareTo(Boolean.valueOf(iiVar.m1121l()));
        if (compareTo12 != 0) {
            return compareTo12;
        }
        if (!m1121l() || (a = C6583ir.m1008a(this.f25558h, iiVar.f25558h)) == 0) {
            return 0;
        }
        return a;
    }

    /* renamed from: a */
    public C6556hr m1143a() {
        return this.f25546a;
    }

    /* renamed from: a */
    public String m1142a() {
        return this.f25552b;
    }

    /* renamed from: a */
    public void m1141a() {
        if (this.f25552b == null) {
            throw new C6600jc("Required field 'id' was not present! Struct: " + toString());
        } else if (this.f25553c == null) {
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
                m1141a();
                return;
            }
            switch (a.f25703a) {
                case 1:
                    if (a.f25701a == 11) {
                        this.f25548a = jbVar.m977a();
                        continue;
                        jbVar.mo956g();
                    }
                    break;
                case 2:
                    if (a.f25701a == 12) {
                        this.f25547a = new C6559hu();
                        this.f25547a.mo1015a(jbVar);
                        continue;
                        jbVar.mo956g();
                    }
                    break;
                case 3:
                    if (a.f25701a == 11) {
                        this.f25552b = jbVar.m977a();
                        continue;
                        jbVar.mo956g();
                    }
                    break;
                case 4:
                    if (a.f25701a == 11) {
                        this.f25553c = jbVar.m977a();
                        continue;
                        jbVar.mo956g();
                    }
                    break;
                case 5:
                    if (a.f25701a == 11) {
                        this.f25554d = jbVar.m977a();
                        continue;
                        jbVar.mo956g();
                    }
                    break;
                case 6:
                    if (a.f25701a == 11) {
                        this.f25555e = jbVar.m977a();
                        continue;
                        jbVar.mo956g();
                    }
                    break;
                case 7:
                    if (a.f25701a == 11) {
                        this.f25556f = jbVar.m977a();
                        continue;
                        jbVar.mo956g();
                    }
                    break;
                case 8:
                    if (a.f25701a == 12) {
                        this.f25546a = new C6556hr();
                        this.f25546a.mo1015a(jbVar);
                        continue;
                        jbVar.mo956g();
                    }
                    break;
                case 9:
                    if (a.f25701a == 2) {
                        this.f25551a = jbVar.m973a();
                        m1137a(true);
                        continue;
                        jbVar.mo956g();
                    }
                    break;
                case 10:
                    if (a.f25701a == 13) {
                        C6598ja a2 = jbVar.m980a();
                        this.f25550a = new HashMap(a2.f25712a * 2);
                        for (int i = 0; i < a2.f25712a; i++) {
                            this.f25550a.put(jbVar.m977a(), jbVar.m977a());
                        }
                        jbVar.mo955h();
                        continue;
                        jbVar.mo956g();
                    }
                    break;
                case 11:
                    if (a.f25701a == 11) {
                        this.f25557g = jbVar.m977a();
                        continue;
                        jbVar.mo956g();
                    }
                    break;
                case 12:
                    if (a.f25701a == 11) {
                        this.f25558h = jbVar.m977a();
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
    public void m1137a(boolean z) {
        this.f25549a.set(0, z);
    }

    /* renamed from: a */
    public boolean m1140a() {
        return this.f25548a != null;
    }

    /* renamed from: a */
    public boolean m1138a(C6574ii iiVar) {
        if (iiVar == null) {
            return false;
        }
        boolean a = m1140a();
        boolean a2 = iiVar.m1140a();
        if ((a || a2) && (!a || !a2 || !this.f25548a.equals(iiVar.f25548a))) {
            return false;
        }
        boolean b = m1135b();
        boolean b2 = iiVar.m1135b();
        if ((b || b2) && (!b || !b2 || !this.f25547a.m1473a(iiVar.f25547a))) {
            return false;
        }
        boolean c = m1133c();
        boolean c2 = iiVar.m1133c();
        if ((c || c2) && (!c || !c2 || !this.f25552b.equals(iiVar.f25552b))) {
            return false;
        }
        boolean d = m1131d();
        boolean d2 = iiVar.m1131d();
        if ((d || d2) && (!d || !d2 || !this.f25553c.equals(iiVar.f25553c))) {
            return false;
        }
        boolean e = m1129e();
        boolean e2 = iiVar.m1129e();
        if ((e || e2) && (!e || !e2 || !this.f25554d.equals(iiVar.f25554d))) {
            return false;
        }
        boolean f = m1127f();
        boolean f2 = iiVar.m1127f();
        if ((f || f2) && (!f || !f2 || !this.f25555e.equals(iiVar.f25555e))) {
            return false;
        }
        boolean g = m1126g();
        boolean g2 = iiVar.m1126g();
        if ((g || g2) && (!g || !g2 || !this.f25556f.equals(iiVar.f25556f))) {
            return false;
        }
        boolean h = m1125h();
        boolean h2 = iiVar.m1125h();
        if ((h || h2) && (!h || !h2 || !this.f25546a.m1545a(iiVar.f25546a))) {
            return false;
        }
        boolean i = m1124i();
        boolean i2 = iiVar.m1124i();
        if ((i || i2) && (!i || !i2 || this.f25551a != iiVar.f25551a)) {
            return false;
        }
        boolean j = m1123j();
        boolean j2 = iiVar.m1123j();
        if ((j || j2) && (!j || !j2 || !this.f25550a.equals(iiVar.f25550a))) {
            return false;
        }
        boolean k = m1122k();
        boolean k2 = iiVar.m1122k();
        if ((k || k2) && (!k || !k2 || !this.f25557g.equals(iiVar.f25557g))) {
            return false;
        }
        boolean l = m1121l();
        boolean l2 = iiVar.m1121l();
        if (l || l2) {
            return l && l2 && this.f25558h.equals(iiVar.f25558h);
        }
        return true;
    }

    /* renamed from: b */
    public String m1136b() {
        return this.f25553c;
    }

    @Override // com.xiaomi.push.AbstractC6582iq
    /* renamed from: b */
    public void mo1014b(AbstractC6599jb jbVar) {
        m1141a();
        jbVar.mo966a(f25534a);
        if (this.f25548a != null && m1140a()) {
            jbVar.mo969a(f25533a);
            jbVar.mo965a(this.f25548a);
            jbVar.mo961b();
        }
        if (this.f25547a != null && m1135b()) {
            jbVar.mo969a(f25535b);
            this.f25547a.mo1014b(jbVar);
            jbVar.mo961b();
        }
        if (this.f25552b != null) {
            jbVar.mo969a(f25536c);
            jbVar.mo965a(this.f25552b);
            jbVar.mo961b();
        }
        if (this.f25553c != null) {
            jbVar.mo969a(f25537d);
            jbVar.mo965a(this.f25553c);
            jbVar.mo961b();
        }
        if (this.f25554d != null && m1129e()) {
            jbVar.mo969a(f25538e);
            jbVar.mo965a(this.f25554d);
            jbVar.mo961b();
        }
        if (this.f25555e != null && m1127f()) {
            jbVar.mo969a(f25539f);
            jbVar.mo965a(this.f25555e);
            jbVar.mo961b();
        }
        if (this.f25556f != null && m1126g()) {
            jbVar.mo969a(f25540g);
            jbVar.mo965a(this.f25556f);
            jbVar.mo961b();
        }
        if (this.f25546a != null && m1125h()) {
            jbVar.mo969a(f25541h);
            this.f25546a.mo1014b(jbVar);
            jbVar.mo961b();
        }
        if (m1124i()) {
            jbVar.mo969a(f25542i);
            jbVar.mo962a(this.f25551a);
            jbVar.mo961b();
        }
        if (this.f25550a != null && m1123j()) {
            jbVar.mo969a(f25543j);
            jbVar.mo967a(new C6598ja((byte) 11, (byte) 11, this.f25550a.size()));
            for (Map.Entry<String, String> entry : this.f25550a.entrySet()) {
                jbVar.mo965a(entry.getKey());
                jbVar.mo965a(entry.getValue());
            }
            jbVar.mo959d();
            jbVar.mo961b();
        }
        if (this.f25557g != null && m1122k()) {
            jbVar.mo969a(f25544k);
            jbVar.mo965a(this.f25557g);
            jbVar.mo961b();
        }
        if (this.f25558h != null && m1121l()) {
            jbVar.mo969a(f25545l);
            jbVar.mo965a(this.f25558h);
            jbVar.mo961b();
        }
        jbVar.mo960c();
        jbVar.m974a();
    }

    /* renamed from: b */
    public boolean m1135b() {
        return this.f25547a != null;
    }

    /* renamed from: c */
    public String m1134c() {
        return this.f25555e;
    }

    /* renamed from: c */
    public boolean m1133c() {
        return this.f25552b != null;
    }

    /* renamed from: d */
    public String m1132d() {
        return this.f25556f;
    }

    /* renamed from: d */
    public boolean m1131d() {
        return this.f25553c != null;
    }

    /* renamed from: e */
    public String m1130e() {
        return this.f25557g;
    }

    /* renamed from: e */
    public boolean m1129e() {
        return this.f25554d != null;
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof C6574ii)) {
            return m1138a((C6574ii) obj);
        }
        return false;
    }

    /* renamed from: f */
    public String m1128f() {
        return this.f25558h;
    }

    /* renamed from: f */
    public boolean m1127f() {
        return this.f25555e != null;
    }

    /* renamed from: g */
    public boolean m1126g() {
        return this.f25556f != null;
    }

    /* renamed from: h */
    public boolean m1125h() {
        return this.f25546a != null;
    }

    public int hashCode() {
        return 0;
    }

    /* renamed from: i */
    public boolean m1124i() {
        return this.f25549a.get(0);
    }

    /* renamed from: j */
    public boolean m1123j() {
        return this.f25550a != null;
    }

    /* renamed from: k */
    public boolean m1122k() {
        return this.f25557g != null;
    }

    /* renamed from: l */
    public boolean m1121l() {
        return this.f25558h != null;
    }

    public String toString() {
        boolean z;
        StringBuilder sb = new StringBuilder("XmPushActionSendMessage(");
        if (m1140a()) {
            sb.append("debug:");
            String str = this.f25548a;
            if (str == null) {
                str = "null";
            }
            sb.append(str);
            z = false;
        } else {
            z = true;
        }
        if (m1135b()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append("target:");
            C6559hu huVar = this.f25547a;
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
        String str2 = this.f25552b;
        if (str2 == null) {
            str2 = "null";
        }
        sb.append(str2);
        sb.append(", ");
        sb.append("appId:");
        String str3 = this.f25553c;
        if (str3 == null) {
            str3 = "null";
        }
        sb.append(str3);
        if (m1129e()) {
            sb.append(", ");
            sb.append("packageName:");
            String str4 = this.f25554d;
            if (str4 == null) {
                str4 = "null";
            }
            sb.append(str4);
        }
        if (m1127f()) {
            sb.append(", ");
            sb.append("topic:");
            String str5 = this.f25555e;
            if (str5 == null) {
                str5 = "null";
            }
            sb.append(str5);
        }
        if (m1126g()) {
            sb.append(", ");
            sb.append("aliasName:");
            String str6 = this.f25556f;
            if (str6 == null) {
                str6 = "null";
            }
            sb.append(str6);
        }
        if (m1125h()) {
            sb.append(", ");
            sb.append("message:");
            C6556hr hrVar = this.f25546a;
            if (hrVar == null) {
                sb.append("null");
            } else {
                sb.append(hrVar);
            }
        }
        if (m1124i()) {
            sb.append(", ");
            sb.append("needAck:");
            sb.append(this.f25551a);
        }
        if (m1123j()) {
            sb.append(", ");
            sb.append("params:");
            Map<String, String> map = this.f25550a;
            if (map == null) {
                sb.append("null");
            } else {
                sb.append(map);
            }
        }
        if (m1122k()) {
            sb.append(", ");
            sb.append("category:");
            String str7 = this.f25557g;
            if (str7 == null) {
                str7 = "null";
            }
            sb.append(str7);
        }
        if (m1121l()) {
            sb.append(", ");
            sb.append("userAccount:");
            String str8 = this.f25558h;
            if (str8 == null) {
                str8 = "null";
            }
            sb.append(str8);
        }
        sb.append(")");
        return sb.toString();
    }
}
