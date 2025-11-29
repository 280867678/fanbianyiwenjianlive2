package com.xiaomi.push;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.List;

/* renamed from: com.xiaomi.push.hz */
/* loaded from: classes2.dex */
public class C6564hz implements AbstractC6582iq<C6564hz, Object>, Serializable, Cloneable {

    /* renamed from: a */
    public long f25321a;

    /* renamed from: a */
    public C6559hu f25322a;

    /* renamed from: a */
    public String f25323a;

    /* renamed from: a */
    public List<String> f25325a;

    /* renamed from: b */
    public String f25327b;

    /* renamed from: c */
    public String f25329c;

    /* renamed from: d */
    public String f25330d;

    /* renamed from: e */
    public String f25331e;

    /* renamed from: a */
    private static final C6604jg f25311a = new C6604jg("XmPushActionCommand");

    /* renamed from: a */
    private static final C6592iy f25310a = new C6592iy("", (byte) 12, 2);

    /* renamed from: b */
    private static final C6592iy f25312b = new C6592iy("", (byte) 11, 3);

    /* renamed from: c */
    private static final C6592iy f25313c = new C6592iy("", (byte) 11, 4);

    /* renamed from: d */
    private static final C6592iy f25314d = new C6592iy("", (byte) 11, 5);

    /* renamed from: e */
    private static final C6592iy f25315e = new C6592iy("", (byte) 15, 6);

    /* renamed from: f */
    private static final C6592iy f25316f = new C6592iy("", (byte) 11, 7);

    /* renamed from: g */
    private static final C6592iy f25317g = new C6592iy("", (byte) 11, 9);

    /* renamed from: h */
    private static final C6592iy f25318h = new C6592iy("", (byte) 2, 10);

    /* renamed from: i */
    private static final C6592iy f25319i = new C6592iy("", (byte) 2, 11);

    /* renamed from: j */
    private static final C6592iy f25320j = new C6592iy("", (byte) 10, 12);

    /* renamed from: a */
    private BitSet f25324a = new BitSet(3);

    /* renamed from: a */
    public boolean f25326a = false;

    /* renamed from: b */
    public boolean f25328b = true;

    /* renamed from: a */
    public int compareTo(C6564hz hzVar) {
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
        if (!getClass().equals(hzVar.getClass())) {
            return getClass().getName().compareTo(hzVar.getClass().getName());
        }
        int compareTo = Boolean.valueOf(m1391a()).compareTo(Boolean.valueOf(hzVar.m1391a()));
        if (compareTo != 0) {
            return compareTo;
        }
        if (m1391a() && (a10 = C6583ir.m1009a(this.f25322a, hzVar.f25322a)) != 0) {
            return a10;
        }
        int compareTo2 = Boolean.valueOf(m1384b()).compareTo(Boolean.valueOf(hzVar.m1384b()));
        if (compareTo2 != 0) {
            return compareTo2;
        }
        if (m1384b() && (a9 = C6583ir.m1008a(this.f25323a, hzVar.f25323a)) != 0) {
            return a9;
        }
        int compareTo3 = Boolean.valueOf(m1381c()).compareTo(Boolean.valueOf(hzVar.m1381c()));
        if (compareTo3 != 0) {
            return compareTo3;
        }
        if (m1381c() && (a8 = C6583ir.m1008a(this.f25327b, hzVar.f25327b)) != 0) {
            return a8;
        }
        int compareTo4 = Boolean.valueOf(m1378d()).compareTo(Boolean.valueOf(hzVar.m1378d()));
        if (compareTo4 != 0) {
            return compareTo4;
        }
        if (m1378d() && (a7 = C6583ir.m1008a(this.f25329c, hzVar.f25329c)) != 0) {
            return a7;
        }
        int compareTo5 = Boolean.valueOf(m1376e()).compareTo(Boolean.valueOf(hzVar.m1376e()));
        if (compareTo5 != 0) {
            return compareTo5;
        }
        if (m1376e() && (a6 = C6583ir.m1002a(this.f25325a, hzVar.f25325a)) != 0) {
            return a6;
        }
        int compareTo6 = Boolean.valueOf(m1374f()).compareTo(Boolean.valueOf(hzVar.m1374f()));
        if (compareTo6 != 0) {
            return compareTo6;
        }
        if (m1374f() && (a5 = C6583ir.m1008a(this.f25330d, hzVar.f25330d)) != 0) {
            return a5;
        }
        int compareTo7 = Boolean.valueOf(m1373g()).compareTo(Boolean.valueOf(hzVar.m1373g()));
        if (compareTo7 != 0) {
            return compareTo7;
        }
        if (m1373g() && (a4 = C6583ir.m1008a(this.f25331e, hzVar.f25331e)) != 0) {
            return a4;
        }
        int compareTo8 = Boolean.valueOf(m1372h()).compareTo(Boolean.valueOf(hzVar.m1372h()));
        if (compareTo8 != 0) {
            return compareTo8;
        }
        if (m1372h() && (a3 = C6583ir.m998a(this.f25326a, hzVar.f25326a)) != 0) {
            return a3;
        }
        int compareTo9 = Boolean.valueOf(m1371i()).compareTo(Boolean.valueOf(hzVar.m1371i()));
        if (compareTo9 != 0) {
            return compareTo9;
        }
        if (m1371i() && (a2 = C6583ir.m998a(this.f25328b, hzVar.f25328b)) != 0) {
            return a2;
        }
        int compareTo10 = Boolean.valueOf(m1370j()).compareTo(Boolean.valueOf(hzVar.m1370j()));
        if (compareTo10 != 0) {
            return compareTo10;
        }
        if (!m1370j() || (a = C6583ir.m1010a(this.f25321a, hzVar.f25321a)) == 0) {
            return 0;
        }
        return a;
    }

    /* renamed from: a */
    public C6564hz m1388a(String str) {
        this.f25323a = str;
        return this;
    }

    /* renamed from: a */
    public C6564hz m1386a(List<String> list) {
        this.f25325a = list;
        return this;
    }

    /* renamed from: a */
    public String m1393a() {
        return this.f25329c;
    }

    /* renamed from: a */
    public void m1392a() {
        if (this.f25323a == null) {
            throw new C6600jc("Required field 'id' was not present! Struct: " + toString());
        } else if (this.f25327b == null) {
            throw new C6600jc("Required field 'appId' was not present! Struct: " + toString());
        } else if (this.f25329c == null) {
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
                m1392a();
                return;
            }
            switch (a.f25703a) {
                case 2:
                    if (a.f25701a == 12) {
                        this.f25322a = new C6559hu();
                        this.f25322a.mo1015a(jbVar);
                        continue;
                        jbVar.mo956g();
                    }
                    break;
                case 3:
                    if (a.f25701a == 11) {
                        this.f25323a = jbVar.m977a();
                        continue;
                        jbVar.mo956g();
                    }
                    break;
                case 4:
                    if (a.f25701a == 11) {
                        this.f25327b = jbVar.m977a();
                        continue;
                        jbVar.mo956g();
                    }
                    break;
                case 5:
                    if (a.f25701a == 11) {
                        this.f25329c = jbVar.m977a();
                        continue;
                        jbVar.mo956g();
                    }
                    break;
                case 6:
                    if (a.f25701a == 15) {
                        C6593iz a2 = jbVar.m981a();
                        this.f25325a = new ArrayList(a2.f25705a);
                        for (int i = 0; i < a2.f25705a; i++) {
                            this.f25325a.add(jbVar.m977a());
                        }
                        jbVar.mo954i();
                        continue;
                        jbVar.mo956g();
                    }
                    break;
                case 7:
                    if (a.f25701a == 11) {
                        this.f25330d = jbVar.m977a();
                        continue;
                        jbVar.mo956g();
                    }
                    break;
                case 9:
                    if (a.f25701a == 11) {
                        this.f25331e = jbVar.m977a();
                        continue;
                        jbVar.mo956g();
                    }
                    break;
                case 10:
                    if (a.f25701a == 2) {
                        this.f25326a = jbVar.m973a();
                        m1385a(true);
                        continue;
                        jbVar.mo956g();
                    }
                    break;
                case 11:
                    if (a.f25701a == 2) {
                        this.f25328b = jbVar.m973a();
                        m1382b(true);
                        continue;
                        jbVar.mo956g();
                    }
                    break;
                case 12:
                    if (a.f25701a == 10) {
                        this.f25321a = jbVar.m983a();
                        m1379c(true);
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
    public void m1387a(String str) {
        if (this.f25325a == null) {
            this.f25325a = new ArrayList();
        }
        this.f25325a.add(str);
    }

    /* renamed from: a */
    public void m1385a(boolean z) {
        this.f25324a.set(0, z);
    }

    /* renamed from: a */
    public boolean m1391a() {
        return this.f25322a != null;
    }

    /* renamed from: a */
    public boolean m1389a(C6564hz hzVar) {
        if (hzVar == null) {
            return false;
        }
        boolean a = m1391a();
        boolean a2 = hzVar.m1391a();
        if ((a || a2) && (!a || !a2 || !this.f25322a.m1473a(hzVar.f25322a))) {
            return false;
        }
        boolean b = m1384b();
        boolean b2 = hzVar.m1384b();
        if ((b || b2) && (!b || !b2 || !this.f25323a.equals(hzVar.f25323a))) {
            return false;
        }
        boolean c = m1381c();
        boolean c2 = hzVar.m1381c();
        if ((c || c2) && (!c || !c2 || !this.f25327b.equals(hzVar.f25327b))) {
            return false;
        }
        boolean d = m1378d();
        boolean d2 = hzVar.m1378d();
        if ((d || d2) && (!d || !d2 || !this.f25329c.equals(hzVar.f25329c))) {
            return false;
        }
        boolean e = m1376e();
        boolean e2 = hzVar.m1376e();
        if ((e || e2) && (!e || !e2 || !this.f25325a.equals(hzVar.f25325a))) {
            return false;
        }
        boolean f = m1374f();
        boolean f2 = hzVar.m1374f();
        if ((f || f2) && (!f || !f2 || !this.f25330d.equals(hzVar.f25330d))) {
            return false;
        }
        boolean g = m1373g();
        boolean g2 = hzVar.m1373g();
        if ((g || g2) && (!g || !g2 || !this.f25331e.equals(hzVar.f25331e))) {
            return false;
        }
        boolean h = m1372h();
        boolean h2 = hzVar.m1372h();
        if ((h || h2) && (!h || !h2 || this.f25326a != hzVar.f25326a)) {
            return false;
        }
        boolean i = m1371i();
        boolean i2 = hzVar.m1371i();
        if ((i || i2) && (!i || !i2 || this.f25328b != hzVar.f25328b)) {
            return false;
        }
        boolean j = m1370j();
        boolean j2 = hzVar.m1370j();
        if (j || j2) {
            return j && j2 && this.f25321a == hzVar.f25321a;
        }
        return true;
    }

    /* renamed from: b */
    public C6564hz m1383b(String str) {
        this.f25327b = str;
        return this;
    }

    @Override // com.xiaomi.push.AbstractC6582iq
    /* renamed from: b */
    public void mo1014b(AbstractC6599jb jbVar) {
        m1392a();
        jbVar.mo966a(f25311a);
        if (this.f25322a != null && m1391a()) {
            jbVar.mo969a(f25310a);
            this.f25322a.mo1014b(jbVar);
            jbVar.mo961b();
        }
        if (this.f25323a != null) {
            jbVar.mo969a(f25312b);
            jbVar.mo965a(this.f25323a);
            jbVar.mo961b();
        }
        if (this.f25327b != null) {
            jbVar.mo969a(f25313c);
            jbVar.mo965a(this.f25327b);
            jbVar.mo961b();
        }
        if (this.f25329c != null) {
            jbVar.mo969a(f25314d);
            jbVar.mo965a(this.f25329c);
            jbVar.mo961b();
        }
        if (this.f25325a != null && m1376e()) {
            jbVar.mo969a(f25315e);
            jbVar.mo968a(new C6593iz((byte) 11, this.f25325a.size()));
            for (String str : this.f25325a) {
                jbVar.mo965a(str);
            }
            jbVar.mo958e();
            jbVar.mo961b();
        }
        if (this.f25330d != null && m1374f()) {
            jbVar.mo969a(f25316f);
            jbVar.mo965a(this.f25330d);
            jbVar.mo961b();
        }
        if (this.f25331e != null && m1373g()) {
            jbVar.mo969a(f25317g);
            jbVar.mo965a(this.f25331e);
            jbVar.mo961b();
        }
        if (m1372h()) {
            jbVar.mo969a(f25318h);
            jbVar.mo962a(this.f25326a);
            jbVar.mo961b();
        }
        if (m1371i()) {
            jbVar.mo969a(f25319i);
            jbVar.mo962a(this.f25328b);
            jbVar.mo961b();
        }
        if (m1370j()) {
            jbVar.mo969a(f25320j);
            jbVar.mo970a(this.f25321a);
            jbVar.mo961b();
        }
        jbVar.mo960c();
        jbVar.m974a();
    }

    /* renamed from: b */
    public void m1382b(boolean z) {
        this.f25324a.set(1, z);
    }

    /* renamed from: b */
    public boolean m1384b() {
        return this.f25323a != null;
    }

    /* renamed from: c */
    public C6564hz m1380c(String str) {
        this.f25329c = str;
        return this;
    }

    /* renamed from: c */
    public void m1379c(boolean z) {
        this.f25324a.set(2, z);
    }

    /* renamed from: c */
    public boolean m1381c() {
        return this.f25327b != null;
    }

    /* renamed from: d */
    public C6564hz m1377d(String str) {
        this.f25330d = str;
        return this;
    }

    /* renamed from: d */
    public boolean m1378d() {
        return this.f25329c != null;
    }

    /* renamed from: e */
    public C6564hz m1375e(String str) {
        this.f25331e = str;
        return this;
    }

    /* renamed from: e */
    public boolean m1376e() {
        return this.f25325a != null;
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof C6564hz)) {
            return m1389a((C6564hz) obj);
        }
        return false;
    }

    /* renamed from: f */
    public boolean m1374f() {
        return this.f25330d != null;
    }

    /* renamed from: g */
    public boolean m1373g() {
        return this.f25331e != null;
    }

    /* renamed from: h */
    public boolean m1372h() {
        return this.f25324a.get(0);
    }

    public int hashCode() {
        return 0;
    }

    /* renamed from: i */
    public boolean m1371i() {
        return this.f25324a.get(1);
    }

    /* renamed from: j */
    public boolean m1370j() {
        return this.f25324a.get(2);
    }

    public String toString() {
        boolean z;
        StringBuilder sb = new StringBuilder("XmPushActionCommand(");
        if (m1391a()) {
            sb.append("target:");
            C6559hu huVar = this.f25322a;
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
        String str = this.f25323a;
        if (str == null) {
            str = "null";
        }
        sb.append(str);
        sb.append(", ");
        sb.append("appId:");
        String str2 = this.f25327b;
        if (str2 == null) {
            str2 = "null";
        }
        sb.append(str2);
        sb.append(", ");
        sb.append("cmdName:");
        String str3 = this.f25329c;
        if (str3 == null) {
            str3 = "null";
        }
        sb.append(str3);
        if (m1376e()) {
            sb.append(", ");
            sb.append("cmdArgs:");
            List<String> list = this.f25325a;
            if (list == null) {
                sb.append("null");
            } else {
                sb.append(list);
            }
        }
        if (m1374f()) {
            sb.append(", ");
            sb.append("packageName:");
            String str4 = this.f25330d;
            if (str4 == null) {
                str4 = "null";
            }
            sb.append(str4);
        }
        if (m1373g()) {
            sb.append(", ");
            sb.append("category:");
            String str5 = this.f25331e;
            if (str5 == null) {
                str5 = "null";
            }
            sb.append(str5);
        }
        if (m1372h()) {
            sb.append(", ");
            sb.append("updateCache:");
            sb.append(this.f25326a);
        }
        if (m1371i()) {
            sb.append(", ");
            sb.append("response2Client:");
            sb.append(this.f25328b);
        }
        if (m1370j()) {
            sb.append(", ");
            sb.append("createdTs:");
            sb.append(this.f25321a);
        }
        sb.append(")");
        return sb.toString();
    }
}
