package com.xiaomi.push;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.List;

/* renamed from: com.xiaomi.push.ia */
/* loaded from: classes2.dex */
public class C6566ia implements AbstractC6582iq<C6566ia, Object>, Serializable, Cloneable {

    /* renamed from: a */
    public long f25352a;

    /* renamed from: a */
    public C6559hu f25353a;

    /* renamed from: a */
    public String f25354a;

    /* renamed from: a */
    public List<String> f25356a;

    /* renamed from: b */
    public String f25358b;

    /* renamed from: c */
    public String f25359c;

    /* renamed from: d */
    public String f25360d;

    /* renamed from: e */
    public String f25361e;

    /* renamed from: f */
    public String f25362f;

    /* renamed from: a */
    private static final C6604jg f25342a = new C6604jg("XmPushActionCommandResult");

    /* renamed from: a */
    private static final C6592iy f25341a = new C6592iy("", (byte) 12, 2);

    /* renamed from: b */
    private static final C6592iy f25343b = new C6592iy("", (byte) 11, 3);

    /* renamed from: c */
    private static final C6592iy f25344c = new C6592iy("", (byte) 11, 4);

    /* renamed from: d */
    private static final C6592iy f25345d = new C6592iy("", (byte) 11, 5);

    /* renamed from: e */
    private static final C6592iy f25346e = new C6592iy("", (byte) 10, 7);

    /* renamed from: f */
    private static final C6592iy f25347f = new C6592iy("", (byte) 11, 8);

    /* renamed from: g */
    private static final C6592iy f25348g = new C6592iy("", (byte) 11, 9);

    /* renamed from: h */
    private static final C6592iy f25349h = new C6592iy("", (byte) 15, 10);

    /* renamed from: i */
    private static final C6592iy f25350i = new C6592iy("", (byte) 11, 12);

    /* renamed from: j */
    private static final C6592iy f25351j = new C6592iy("", (byte) 2, 13);

    /* renamed from: a */
    private BitSet f25355a = new BitSet(2);

    /* renamed from: a */
    public boolean f25357a = true;

    /* renamed from: a */
    public int compareTo(C6566ia iaVar) {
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
        if (!getClass().equals(iaVar.getClass())) {
            return getClass().getName().compareTo(iaVar.getClass().getName());
        }
        int compareTo = Boolean.valueOf(m1328a()).compareTo(Boolean.valueOf(iaVar.m1328a()));
        if (compareTo != 0) {
            return compareTo;
        }
        if (m1328a() && (a10 = C6583ir.m1009a(this.f25353a, iaVar.f25353a)) != 0) {
            return a10;
        }
        int compareTo2 = Boolean.valueOf(m1323b()).compareTo(Boolean.valueOf(iaVar.m1323b()));
        if (compareTo2 != 0) {
            return compareTo2;
        }
        if (m1323b() && (a9 = C6583ir.m1008a(this.f25354a, iaVar.f25354a)) != 0) {
            return a9;
        }
        int compareTo3 = Boolean.valueOf(m1320c()).compareTo(Boolean.valueOf(iaVar.m1320c()));
        if (compareTo3 != 0) {
            return compareTo3;
        }
        if (m1320c() && (a8 = C6583ir.m1008a(this.f25358b, iaVar.f25358b)) != 0) {
            return a8;
        }
        int compareTo4 = Boolean.valueOf(m1319d()).compareTo(Boolean.valueOf(iaVar.m1319d()));
        if (compareTo4 != 0) {
            return compareTo4;
        }
        if (m1319d() && (a7 = C6583ir.m1008a(this.f25359c, iaVar.f25359c)) != 0) {
            return a7;
        }
        int compareTo5 = Boolean.valueOf(m1318e()).compareTo(Boolean.valueOf(iaVar.m1318e()));
        if (compareTo5 != 0) {
            return compareTo5;
        }
        if (m1318e() && (a6 = C6583ir.m1010a(this.f25352a, iaVar.f25352a)) != 0) {
            return a6;
        }
        int compareTo6 = Boolean.valueOf(m1317f()).compareTo(Boolean.valueOf(iaVar.m1317f()));
        if (compareTo6 != 0) {
            return compareTo6;
        }
        if (m1317f() && (a5 = C6583ir.m1008a(this.f25360d, iaVar.f25360d)) != 0) {
            return a5;
        }
        int compareTo7 = Boolean.valueOf(m1316g()).compareTo(Boolean.valueOf(iaVar.m1316g()));
        if (compareTo7 != 0) {
            return compareTo7;
        }
        if (m1316g() && (a4 = C6583ir.m1008a(this.f25361e, iaVar.f25361e)) != 0) {
            return a4;
        }
        int compareTo8 = Boolean.valueOf(m1315h()).compareTo(Boolean.valueOf(iaVar.m1315h()));
        if (compareTo8 != 0) {
            return compareTo8;
        }
        if (m1315h() && (a3 = C6583ir.m1002a(this.f25356a, iaVar.f25356a)) != 0) {
            return a3;
        }
        int compareTo9 = Boolean.valueOf(m1314i()).compareTo(Boolean.valueOf(iaVar.m1314i()));
        if (compareTo9 != 0) {
            return compareTo9;
        }
        if (m1314i() && (a2 = C6583ir.m1008a(this.f25362f, iaVar.f25362f)) != 0) {
            return a2;
        }
        int compareTo10 = Boolean.valueOf(m1313j()).compareTo(Boolean.valueOf(iaVar.m1313j()));
        if (compareTo10 != 0) {
            return compareTo10;
        }
        if (!m1313j() || (a = C6583ir.m998a(this.f25357a, iaVar.f25357a)) == 0) {
            return 0;
        }
        return a;
    }

    /* renamed from: a */
    public String m1331a() {
        return this.f25354a;
    }

    /* renamed from: a */
    public List<String> m1330a() {
        return this.f25356a;
    }

    /* renamed from: a */
    public void m1329a() {
        if (this.f25354a == null) {
            throw new C6600jc("Required field 'id' was not present! Struct: " + toString());
        } else if (this.f25358b == null) {
            throw new C6600jc("Required field 'appId' was not present! Struct: " + toString());
        } else if (this.f25359c == null) {
            throw new C6600jc("Required field 'cmdName' was not present! Struct: " + toString());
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
                if (m1318e()) {
                    m1329a();
                    return;
                }
                throw new C6600jc("Required field 'errorCode' was not found in serialized data! Struct: " + toString());
            }
            switch (a.f25703a) {
                case 2:
                    if (a.f25701a == 12) {
                        this.f25353a = new C6559hu();
                        this.f25353a.mo1015a(jbVar);
                        continue;
                        jbVar.mo956g();
                    }
                    break;
                case 3:
                    if (a.f25701a == 11) {
                        this.f25354a = jbVar.m977a();
                        continue;
                        jbVar.mo956g();
                    }
                    break;
                case 4:
                    if (a.f25701a == 11) {
                        this.f25358b = jbVar.m977a();
                        continue;
                        jbVar.mo956g();
                    }
                    break;
                case 5:
                    if (a.f25701a == 11) {
                        this.f25359c = jbVar.m977a();
                        continue;
                        jbVar.mo956g();
                    }
                    break;
                case 7:
                    if (a.f25701a == 10) {
                        this.f25352a = jbVar.m983a();
                        m1325a(true);
                        continue;
                        jbVar.mo956g();
                    }
                    break;
                case 8:
                    if (a.f25701a == 11) {
                        this.f25360d = jbVar.m977a();
                        continue;
                        jbVar.mo956g();
                    }
                    break;
                case 9:
                    if (a.f25701a == 11) {
                        this.f25361e = jbVar.m977a();
                        continue;
                        jbVar.mo956g();
                    }
                    break;
                case 10:
                    if (a.f25701a == 15) {
                        C6593iz a2 = jbVar.m981a();
                        this.f25356a = new ArrayList(a2.f25705a);
                        for (int i = 0; i < a2.f25705a; i++) {
                            this.f25356a.add(jbVar.m977a());
                        }
                        jbVar.mo954i();
                        continue;
                        jbVar.mo956g();
                    }
                    break;
                case 12:
                    if (a.f25701a == 11) {
                        this.f25362f = jbVar.m977a();
                        continue;
                        jbVar.mo956g();
                    }
                    break;
                case 13:
                    if (a.f25701a == 2) {
                        this.f25357a = jbVar.m973a();
                        m1322b(true);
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
    public void m1325a(boolean z) {
        this.f25355a.set(0, z);
    }

    /* renamed from: a */
    public boolean m1328a() {
        return this.f25353a != null;
    }

    /* renamed from: a */
    public boolean m1326a(C6566ia iaVar) {
        if (iaVar == null) {
            return false;
        }
        boolean a = m1328a();
        boolean a2 = iaVar.m1328a();
        if ((a || a2) && (!a || !a2 || !this.f25353a.m1473a(iaVar.f25353a))) {
            return false;
        }
        boolean b = m1323b();
        boolean b2 = iaVar.m1323b();
        if ((b || b2) && (!b || !b2 || !this.f25354a.equals(iaVar.f25354a))) {
            return false;
        }
        boolean c = m1320c();
        boolean c2 = iaVar.m1320c();
        if ((c || c2) && (!c || !c2 || !this.f25358b.equals(iaVar.f25358b))) {
            return false;
        }
        boolean d = m1319d();
        boolean d2 = iaVar.m1319d();
        if (((d || d2) && (!d || !d2 || !this.f25359c.equals(iaVar.f25359c))) || this.f25352a != iaVar.f25352a) {
            return false;
        }
        boolean f = m1317f();
        boolean f2 = iaVar.m1317f();
        if ((f || f2) && (!f || !f2 || !this.f25360d.equals(iaVar.f25360d))) {
            return false;
        }
        boolean g = m1316g();
        boolean g2 = iaVar.m1316g();
        if ((g || g2) && (!g || !g2 || !this.f25361e.equals(iaVar.f25361e))) {
            return false;
        }
        boolean h = m1315h();
        boolean h2 = iaVar.m1315h();
        if ((h || h2) && (!h || !h2 || !this.f25356a.equals(iaVar.f25356a))) {
            return false;
        }
        boolean i = m1314i();
        boolean i2 = iaVar.m1314i();
        if ((i || i2) && (!i || !i2 || !this.f25362f.equals(iaVar.f25362f))) {
            return false;
        }
        boolean j = m1313j();
        boolean j2 = iaVar.m1313j();
        if (j || j2) {
            return j && j2 && this.f25357a == iaVar.f25357a;
        }
        return true;
    }

    /* renamed from: b */
    public String m1324b() {
        return this.f25359c;
    }

    @Override // com.xiaomi.push.AbstractC6582iq
    /* renamed from: b */
    public void mo1014b(AbstractC6599jb jbVar) {
        m1329a();
        jbVar.mo966a(f25342a);
        if (this.f25353a != null && m1328a()) {
            jbVar.mo969a(f25341a);
            this.f25353a.mo1014b(jbVar);
            jbVar.mo961b();
        }
        if (this.f25354a != null) {
            jbVar.mo969a(f25343b);
            jbVar.mo965a(this.f25354a);
            jbVar.mo961b();
        }
        if (this.f25358b != null) {
            jbVar.mo969a(f25344c);
            jbVar.mo965a(this.f25358b);
            jbVar.mo961b();
        }
        if (this.f25359c != null) {
            jbVar.mo969a(f25345d);
            jbVar.mo965a(this.f25359c);
            jbVar.mo961b();
        }
        jbVar.mo969a(f25346e);
        jbVar.mo970a(this.f25352a);
        jbVar.mo961b();
        if (this.f25360d != null && m1317f()) {
            jbVar.mo969a(f25347f);
            jbVar.mo965a(this.f25360d);
            jbVar.mo961b();
        }
        if (this.f25361e != null && m1316g()) {
            jbVar.mo969a(f25348g);
            jbVar.mo965a(this.f25361e);
            jbVar.mo961b();
        }
        if (this.f25356a != null && m1315h()) {
            jbVar.mo969a(f25349h);
            jbVar.mo968a(new C6593iz((byte) 11, this.f25356a.size()));
            for (String str : this.f25356a) {
                jbVar.mo965a(str);
            }
            jbVar.mo958e();
            jbVar.mo961b();
        }
        if (this.f25362f != null && m1314i()) {
            jbVar.mo969a(f25350i);
            jbVar.mo965a(this.f25362f);
            jbVar.mo961b();
        }
        if (m1313j()) {
            jbVar.mo969a(f25351j);
            jbVar.mo962a(this.f25357a);
            jbVar.mo961b();
        }
        jbVar.mo960c();
        jbVar.m974a();
    }

    /* renamed from: b */
    public void m1322b(boolean z) {
        this.f25355a.set(1, z);
    }

    /* renamed from: b */
    public boolean m1323b() {
        return this.f25354a != null;
    }

    /* renamed from: c */
    public String m1321c() {
        return this.f25362f;
    }

    /* renamed from: c */
    public boolean m1320c() {
        return this.f25358b != null;
    }

    /* renamed from: d */
    public boolean m1319d() {
        return this.f25359c != null;
    }

    /* renamed from: e */
    public boolean m1318e() {
        return this.f25355a.get(0);
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof C6566ia)) {
            return m1326a((C6566ia) obj);
        }
        return false;
    }

    /* renamed from: f */
    public boolean m1317f() {
        return this.f25360d != null;
    }

    /* renamed from: g */
    public boolean m1316g() {
        return this.f25361e != null;
    }

    /* renamed from: h */
    public boolean m1315h() {
        return this.f25356a != null;
    }

    public int hashCode() {
        return 0;
    }

    /* renamed from: i */
    public boolean m1314i() {
        return this.f25362f != null;
    }

    /* renamed from: j */
    public boolean m1313j() {
        return this.f25355a.get(1);
    }

    public String toString() {
        boolean z;
        StringBuilder sb = new StringBuilder("XmPushActionCommandResult(");
        if (m1328a()) {
            sb.append("target:");
            C6559hu huVar = this.f25353a;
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
        String str = this.f25354a;
        if (str == null) {
            str = "null";
        }
        sb.append(str);
        sb.append(", ");
        sb.append("appId:");
        String str2 = this.f25358b;
        if (str2 == null) {
            str2 = "null";
        }
        sb.append(str2);
        sb.append(", ");
        sb.append("cmdName:");
        String str3 = this.f25359c;
        if (str3 == null) {
            str3 = "null";
        }
        sb.append(str3);
        sb.append(", ");
        sb.append("errorCode:");
        sb.append(this.f25352a);
        if (m1317f()) {
            sb.append(", ");
            sb.append("reason:");
            String str4 = this.f25360d;
            if (str4 == null) {
                str4 = "null";
            }
            sb.append(str4);
        }
        if (m1316g()) {
            sb.append(", ");
            sb.append("packageName:");
            String str5 = this.f25361e;
            if (str5 == null) {
                str5 = "null";
            }
            sb.append(str5);
        }
        if (m1315h()) {
            sb.append(", ");
            sb.append("cmdArgs:");
            List<String> list = this.f25356a;
            if (list == null) {
                sb.append("null");
            } else {
                sb.append(list);
            }
        }
        if (m1314i()) {
            sb.append(", ");
            sb.append("category:");
            String str6 = this.f25362f;
            if (str6 == null) {
                str6 = "null";
            }
            sb.append(str6);
        }
        if (m1313j()) {
            sb.append(", ");
            sb.append("response2Client:");
            sb.append(this.f25357a);
        }
        sb.append(")");
        return sb.toString();
    }
}
