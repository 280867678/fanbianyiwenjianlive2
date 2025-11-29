package com.xiaomi.push;

import java.io.Serializable;
import java.util.BitSet;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.xiaomi.push.hw */
/* loaded from: classes2.dex */
public class C6561hw implements AbstractC6582iq<C6561hw, Object>, Serializable, Cloneable {

    /* renamed from: a */
    public C6559hu f25291a;

    /* renamed from: a */
    public String f25292a;

    /* renamed from: a */
    public Map<String, String> f25294a;

    /* renamed from: b */
    public String f25295b;

    /* renamed from: c */
    public String f25296c;

    /* renamed from: d */
    public String f25297d;

    /* renamed from: e */
    public String f25298e;

    /* renamed from: f */
    public String f25299f;

    /* renamed from: g */
    public String f25300g;

    /* renamed from: a */
    private static final C6604jg f25280a = new C6604jg("XmPushActionAckNotification");

    /* renamed from: a */
    private static final C6592iy f25279a = new C6592iy("", (byte) 11, 1);

    /* renamed from: b */
    private static final C6592iy f25281b = new C6592iy("", (byte) 12, 2);

    /* renamed from: c */
    private static final C6592iy f25282c = new C6592iy("", (byte) 11, 3);

    /* renamed from: d */
    private static final C6592iy f25283d = new C6592iy("", (byte) 11, 4);

    /* renamed from: e */
    private static final C6592iy f25284e = new C6592iy("", (byte) 11, 5);

    /* renamed from: f */
    private static final C6592iy f25285f = new C6592iy("", (byte) 10, 7);

    /* renamed from: g */
    private static final C6592iy f25286g = new C6592iy("", (byte) 11, 8);

    /* renamed from: h */
    private static final C6592iy f25287h = new C6592iy("", (byte) 13, 9);

    /* renamed from: i */
    private static final C6592iy f25288i = new C6592iy("", (byte) 11, 10);

    /* renamed from: j */
    private static final C6592iy f25289j = new C6592iy("", (byte) 11, 11);

    /* renamed from: a */
    private BitSet f25293a = new BitSet(1);

    /* renamed from: a */
    public long f25290a = 0;

    /* renamed from: a */
    public int compareTo(C6561hw hwVar) {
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
        if (!getClass().equals(hwVar.getClass())) {
            return getClass().getName().compareTo(hwVar.getClass().getName());
        }
        int compareTo = Boolean.valueOf(m1428a()).compareTo(Boolean.valueOf(hwVar.m1428a()));
        if (compareTo != 0) {
            return compareTo;
        }
        if (m1428a() && (a10 = C6583ir.m1008a(this.f25292a, hwVar.f25292a)) != 0) {
            return a10;
        }
        int compareTo2 = Boolean.valueOf(m1420b()).compareTo(Boolean.valueOf(hwVar.m1420b()));
        if (compareTo2 != 0) {
            return compareTo2;
        }
        if (m1420b() && (a9 = C6583ir.m1009a(this.f25291a, hwVar.f25291a)) != 0) {
            return a9;
        }
        int compareTo3 = Boolean.valueOf(m1418c()).compareTo(Boolean.valueOf(hwVar.m1418c()));
        if (compareTo3 != 0) {
            return compareTo3;
        }
        if (m1418c() && (a8 = C6583ir.m1008a(this.f25295b, hwVar.f25295b)) != 0) {
            return a8;
        }
        int compareTo4 = Boolean.valueOf(m1416d()).compareTo(Boolean.valueOf(hwVar.m1416d()));
        if (compareTo4 != 0) {
            return compareTo4;
        }
        if (m1416d() && (a7 = C6583ir.m1008a(this.f25296c, hwVar.f25296c)) != 0) {
            return a7;
        }
        int compareTo5 = Boolean.valueOf(m1414e()).compareTo(Boolean.valueOf(hwVar.m1414e()));
        if (compareTo5 != 0) {
            return compareTo5;
        }
        if (m1414e() && (a6 = C6583ir.m1008a(this.f25297d, hwVar.f25297d)) != 0) {
            return a6;
        }
        int compareTo6 = Boolean.valueOf(m1412f()).compareTo(Boolean.valueOf(hwVar.m1412f()));
        if (compareTo6 != 0) {
            return compareTo6;
        }
        if (m1412f() && (a5 = C6583ir.m1010a(this.f25290a, hwVar.f25290a)) != 0) {
            return a5;
        }
        int compareTo7 = Boolean.valueOf(m1411g()).compareTo(Boolean.valueOf(hwVar.m1411g()));
        if (compareTo7 != 0) {
            return compareTo7;
        }
        if (m1411g() && (a4 = C6583ir.m1008a(this.f25298e, hwVar.f25298e)) != 0) {
            return a4;
        }
        int compareTo8 = Boolean.valueOf(m1410h()).compareTo(Boolean.valueOf(hwVar.m1410h()));
        if (compareTo8 != 0) {
            return compareTo8;
        }
        if (m1410h() && (a3 = C6583ir.m1001a(this.f25294a, hwVar.f25294a)) != 0) {
            return a3;
        }
        int compareTo9 = Boolean.valueOf(m1409i()).compareTo(Boolean.valueOf(hwVar.m1409i()));
        if (compareTo9 != 0) {
            return compareTo9;
        }
        if (m1409i() && (a2 = C6583ir.m1008a(this.f25299f, hwVar.f25299f)) != 0) {
            return a2;
        }
        int compareTo10 = Boolean.valueOf(m1408j()).compareTo(Boolean.valueOf(hwVar.m1408j()));
        if (compareTo10 != 0) {
            return compareTo10;
        }
        if (!m1408j() || (a = C6583ir.m1008a(this.f25300g, hwVar.f25300g)) == 0) {
            return 0;
        }
        return a;
    }

    /* renamed from: a */
    public C6561hw m1427a(long j) {
        this.f25290a = j;
        m1422a(true);
        return this;
    }

    /* renamed from: a */
    public C6561hw m1426a(C6559hu huVar) {
        this.f25291a = huVar;
        return this;
    }

    /* renamed from: a */
    public C6561hw m1423a(String str) {
        this.f25295b = str;
        return this;
    }

    /* renamed from: a */
    public String m1431a() {
        return this.f25295b;
    }

    /* renamed from: a */
    public Map<String, String> m1430a() {
        return this.f25294a;
    }

    /* renamed from: a */
    public void m1429a() {
        if (this.f25295b == null) {
            throw new C6600jc("Required field 'id' was not present! Struct: " + toString());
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
                m1429a();
                return;
            }
            switch (a.f25703a) {
                case 1:
                    if (a.f25701a == 11) {
                        this.f25292a = jbVar.m977a();
                        continue;
                        jbVar.mo956g();
                    }
                    break;
                case 2:
                    if (a.f25701a == 12) {
                        this.f25291a = new C6559hu();
                        this.f25291a.mo1015a(jbVar);
                        continue;
                        jbVar.mo956g();
                    }
                    break;
                case 3:
                    if (a.f25701a == 11) {
                        this.f25295b = jbVar.m977a();
                        continue;
                        jbVar.mo956g();
                    }
                    break;
                case 4:
                    if (a.f25701a == 11) {
                        this.f25296c = jbVar.m977a();
                        continue;
                        jbVar.mo956g();
                    }
                    break;
                case 5:
                    if (a.f25701a == 11) {
                        this.f25297d = jbVar.m977a();
                        continue;
                        jbVar.mo956g();
                    }
                    break;
                case 7:
                    if (a.f25701a == 10) {
                        this.f25290a = jbVar.m983a();
                        m1422a(true);
                        continue;
                        jbVar.mo956g();
                    }
                    break;
                case 8:
                    if (a.f25701a == 11) {
                        this.f25298e = jbVar.m977a();
                        continue;
                        jbVar.mo956g();
                    }
                    break;
                case 9:
                    if (a.f25701a == 13) {
                        C6598ja a2 = jbVar.m980a();
                        this.f25294a = new HashMap(a2.f25712a * 2);
                        for (int i = 0; i < a2.f25712a; i++) {
                            this.f25294a.put(jbVar.m977a(), jbVar.m977a());
                        }
                        jbVar.mo955h();
                        continue;
                        jbVar.mo956g();
                    }
                    break;
                case 10:
                    if (a.f25701a == 11) {
                        this.f25299f = jbVar.m977a();
                        continue;
                        jbVar.mo956g();
                    }
                    break;
                case 11:
                    if (a.f25701a == 11) {
                        this.f25300g = jbVar.m977a();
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
    public void m1422a(boolean z) {
        this.f25293a.set(0, z);
    }

    /* renamed from: a */
    public boolean m1428a() {
        return this.f25292a != null;
    }

    /* renamed from: a */
    public boolean m1424a(C6561hw hwVar) {
        if (hwVar == null) {
            return false;
        }
        boolean a = m1428a();
        boolean a2 = hwVar.m1428a();
        if ((a || a2) && (!a || !a2 || !this.f25292a.equals(hwVar.f25292a))) {
            return false;
        }
        boolean b = m1420b();
        boolean b2 = hwVar.m1420b();
        if ((b || b2) && (!b || !b2 || !this.f25291a.m1473a(hwVar.f25291a))) {
            return false;
        }
        boolean c = m1418c();
        boolean c2 = hwVar.m1418c();
        if ((c || c2) && (!c || !c2 || !this.f25295b.equals(hwVar.f25295b))) {
            return false;
        }
        boolean d = m1416d();
        boolean d2 = hwVar.m1416d();
        if ((d || d2) && (!d || !d2 || !this.f25296c.equals(hwVar.f25296c))) {
            return false;
        }
        boolean e = m1414e();
        boolean e2 = hwVar.m1414e();
        if ((e || e2) && (!e || !e2 || !this.f25297d.equals(hwVar.f25297d))) {
            return false;
        }
        boolean f = m1412f();
        boolean f2 = hwVar.m1412f();
        if ((f || f2) && (!f || !f2 || this.f25290a != hwVar.f25290a)) {
            return false;
        }
        boolean g = m1411g();
        boolean g2 = hwVar.m1411g();
        if ((g || g2) && (!g || !g2 || !this.f25298e.equals(hwVar.f25298e))) {
            return false;
        }
        boolean h = m1410h();
        boolean h2 = hwVar.m1410h();
        if ((h || h2) && (!h || !h2 || !this.f25294a.equals(hwVar.f25294a))) {
            return false;
        }
        boolean i = m1409i();
        boolean i2 = hwVar.m1409i();
        if ((i || i2) && (!i || !i2 || !this.f25299f.equals(hwVar.f25299f))) {
            return false;
        }
        boolean j = m1408j();
        boolean j2 = hwVar.m1408j();
        if (j || j2) {
            return j && j2 && this.f25300g.equals(hwVar.f25300g);
        }
        return true;
    }

    /* renamed from: b */
    public C6561hw m1419b(String str) {
        this.f25296c = str;
        return this;
    }

    /* renamed from: b */
    public String m1421b() {
        return this.f25297d;
    }

    @Override // com.xiaomi.push.AbstractC6582iq
    /* renamed from: b */
    public void mo1014b(AbstractC6599jb jbVar) {
        m1429a();
        jbVar.mo966a(f25280a);
        if (this.f25292a != null && m1428a()) {
            jbVar.mo969a(f25279a);
            jbVar.mo965a(this.f25292a);
            jbVar.mo961b();
        }
        if (this.f25291a != null && m1420b()) {
            jbVar.mo969a(f25281b);
            this.f25291a.mo1014b(jbVar);
            jbVar.mo961b();
        }
        if (this.f25295b != null) {
            jbVar.mo969a(f25282c);
            jbVar.mo965a(this.f25295b);
            jbVar.mo961b();
        }
        if (this.f25296c != null && m1416d()) {
            jbVar.mo969a(f25283d);
            jbVar.mo965a(this.f25296c);
            jbVar.mo961b();
        }
        if (this.f25297d != null && m1414e()) {
            jbVar.mo969a(f25284e);
            jbVar.mo965a(this.f25297d);
            jbVar.mo961b();
        }
        if (m1412f()) {
            jbVar.mo969a(f25285f);
            jbVar.mo970a(this.f25290a);
            jbVar.mo961b();
        }
        if (this.f25298e != null && m1411g()) {
            jbVar.mo969a(f25286g);
            jbVar.mo965a(this.f25298e);
            jbVar.mo961b();
        }
        if (this.f25294a != null && m1410h()) {
            jbVar.mo969a(f25287h);
            jbVar.mo967a(new C6598ja((byte) 11, (byte) 11, this.f25294a.size()));
            for (Map.Entry<String, String> entry : this.f25294a.entrySet()) {
                jbVar.mo965a(entry.getKey());
                jbVar.mo965a(entry.getValue());
            }
            jbVar.mo959d();
            jbVar.mo961b();
        }
        if (this.f25299f != null && m1409i()) {
            jbVar.mo969a(f25288i);
            jbVar.mo965a(this.f25299f);
            jbVar.mo961b();
        }
        if (this.f25300g != null && m1408j()) {
            jbVar.mo969a(f25289j);
            jbVar.mo965a(this.f25300g);
            jbVar.mo961b();
        }
        jbVar.mo960c();
        jbVar.m974a();
    }

    /* renamed from: b */
    public boolean m1420b() {
        return this.f25291a != null;
    }

    /* renamed from: c */
    public C6561hw m1417c(String str) {
        this.f25297d = str;
        return this;
    }

    /* renamed from: c */
    public boolean m1418c() {
        return this.f25295b != null;
    }

    /* renamed from: d */
    public C6561hw m1415d(String str) {
        this.f25298e = str;
        return this;
    }

    /* renamed from: d */
    public boolean m1416d() {
        return this.f25296c != null;
    }

    /* renamed from: e */
    public C6561hw m1413e(String str) {
        this.f25299f = str;
        return this;
    }

    /* renamed from: e */
    public boolean m1414e() {
        return this.f25297d != null;
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof C6561hw)) {
            return m1424a((C6561hw) obj);
        }
        return false;
    }

    /* renamed from: f */
    public boolean m1412f() {
        return this.f25293a.get(0);
    }

    /* renamed from: g */
    public boolean m1411g() {
        return this.f25298e != null;
    }

    /* renamed from: h */
    public boolean m1410h() {
        return this.f25294a != null;
    }

    public int hashCode() {
        return 0;
    }

    /* renamed from: i */
    public boolean m1409i() {
        return this.f25299f != null;
    }

    /* renamed from: j */
    public boolean m1408j() {
        return this.f25300g != null;
    }

    public String toString() {
        boolean z;
        StringBuilder sb = new StringBuilder("XmPushActionAckNotification(");
        if (m1428a()) {
            sb.append("debug:");
            String str = this.f25292a;
            if (str == null) {
                str = "null";
            }
            sb.append(str);
            z = false;
        } else {
            z = true;
        }
        if (m1420b()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append("target:");
            C6559hu huVar = this.f25291a;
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
        String str2 = this.f25295b;
        if (str2 == null) {
            str2 = "null";
        }
        sb.append(str2);
        if (m1416d()) {
            sb.append(", ");
            sb.append("appId:");
            String str3 = this.f25296c;
            if (str3 == null) {
                str3 = "null";
            }
            sb.append(str3);
        }
        if (m1414e()) {
            sb.append(", ");
            sb.append("type:");
            String str4 = this.f25297d;
            if (str4 == null) {
                str4 = "null";
            }
            sb.append(str4);
        }
        if (m1412f()) {
            sb.append(", ");
            sb.append("errorCode:");
            sb.append(this.f25290a);
        }
        if (m1411g()) {
            sb.append(", ");
            sb.append("reason:");
            String str5 = this.f25298e;
            if (str5 == null) {
                str5 = "null";
            }
            sb.append(str5);
        }
        if (m1410h()) {
            sb.append(", ");
            sb.append("extra:");
            Map<String, String> map = this.f25294a;
            if (map == null) {
                sb.append("null");
            } else {
                sb.append(map);
            }
        }
        if (m1409i()) {
            sb.append(", ");
            sb.append("packageName:");
            String str6 = this.f25299f;
            if (str6 == null) {
                str6 = "null";
            }
            sb.append(str6);
        }
        if (m1408j()) {
            sb.append(", ");
            sb.append("category:");
            String str7 = this.f25300g;
            if (str7 == null) {
                str7 = "null";
            }
            sb.append(str7);
        }
        sb.append(")");
        return sb.toString();
    }
}
