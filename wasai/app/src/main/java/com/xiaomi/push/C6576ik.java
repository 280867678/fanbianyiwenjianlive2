package com.xiaomi.push;

import java.io.Serializable;
import java.util.BitSet;

/* renamed from: com.xiaomi.push.ik */
/* loaded from: classes2.dex */
public class C6576ik implements AbstractC6582iq<C6576ik, Object>, Serializable, Cloneable {

    /* renamed from: a */
    public long f25586a;

    /* renamed from: a */
    public C6559hu f25587a;

    /* renamed from: a */
    public String f25588a;

    /* renamed from: a */
    private BitSet f25589a = new BitSet(1);

    /* renamed from: b */
    public String f25590b;

    /* renamed from: c */
    public String f25591c;

    /* renamed from: d */
    public String f25592d;

    /* renamed from: e */
    public String f25593e;

    /* renamed from: f */
    public String f25594f;

    /* renamed from: g */
    public String f25595g;

    /* renamed from: a */
    private static final C6604jg f25577a = new C6604jg("XmPushActionSubscriptionResult");

    /* renamed from: a */
    private static final C6592iy f25576a = new C6592iy("", (byte) 11, 1);

    /* renamed from: b */
    private static final C6592iy f25578b = new C6592iy("", (byte) 12, 2);

    /* renamed from: c */
    private static final C6592iy f25579c = new C6592iy("", (byte) 11, 3);

    /* renamed from: d */
    private static final C6592iy f25580d = new C6592iy("", (byte) 11, 4);

    /* renamed from: e */
    private static final C6592iy f25581e = new C6592iy("", (byte) 10, 6);

    /* renamed from: f */
    private static final C6592iy f25582f = new C6592iy("", (byte) 11, 7);

    /* renamed from: g */
    private static final C6592iy f25583g = new C6592iy("", (byte) 11, 8);

    /* renamed from: h */
    private static final C6592iy f25584h = new C6592iy("", (byte) 11, 9);

    /* renamed from: i */
    private static final C6592iy f25585i = new C6592iy("", (byte) 11, 10);

    /* renamed from: a */
    public int compareTo(C6576ik ikVar) {
        int a;
        int a2;
        int a3;
        int a4;
        int a5;
        int a6;
        int a7;
        int a8;
        int a9;
        if (!getClass().equals(ikVar.getClass())) {
            return getClass().getName().compareTo(ikVar.getClass().getName());
        }
        int compareTo = Boolean.valueOf(m1102a()).compareTo(Boolean.valueOf(ikVar.m1102a()));
        if (compareTo != 0) {
            return compareTo;
        }
        if (m1102a() && (a9 = C6583ir.m1008a(this.f25588a, ikVar.f25588a)) != 0) {
            return a9;
        }
        int compareTo2 = Boolean.valueOf(m1097b()).compareTo(Boolean.valueOf(ikVar.m1097b()));
        if (compareTo2 != 0) {
            return compareTo2;
        }
        if (m1097b() && (a8 = C6583ir.m1009a(this.f25587a, ikVar.f25587a)) != 0) {
            return a8;
        }
        int compareTo3 = Boolean.valueOf(m1095c()).compareTo(Boolean.valueOf(ikVar.m1095c()));
        if (compareTo3 != 0) {
            return compareTo3;
        }
        if (m1095c() && (a7 = C6583ir.m1008a(this.f25590b, ikVar.f25590b)) != 0) {
            return a7;
        }
        int compareTo4 = Boolean.valueOf(m1094d()).compareTo(Boolean.valueOf(ikVar.m1094d()));
        if (compareTo4 != 0) {
            return compareTo4;
        }
        if (m1094d() && (a6 = C6583ir.m1008a(this.f25591c, ikVar.f25591c)) != 0) {
            return a6;
        }
        int compareTo5 = Boolean.valueOf(m1093e()).compareTo(Boolean.valueOf(ikVar.m1093e()));
        if (compareTo5 != 0) {
            return compareTo5;
        }
        if (m1093e() && (a5 = C6583ir.m1010a(this.f25586a, ikVar.f25586a)) != 0) {
            return a5;
        }
        int compareTo6 = Boolean.valueOf(m1092f()).compareTo(Boolean.valueOf(ikVar.m1092f()));
        if (compareTo6 != 0) {
            return compareTo6;
        }
        if (m1092f() && (a4 = C6583ir.m1008a(this.f25592d, ikVar.f25592d)) != 0) {
            return a4;
        }
        int compareTo7 = Boolean.valueOf(m1091g()).compareTo(Boolean.valueOf(ikVar.m1091g()));
        if (compareTo7 != 0) {
            return compareTo7;
        }
        if (m1091g() && (a3 = C6583ir.m1008a(this.f25593e, ikVar.f25593e)) != 0) {
            return a3;
        }
        int compareTo8 = Boolean.valueOf(m1090h()).compareTo(Boolean.valueOf(ikVar.m1090h()));
        if (compareTo8 != 0) {
            return compareTo8;
        }
        if (m1090h() && (a2 = C6583ir.m1008a(this.f25594f, ikVar.f25594f)) != 0) {
            return a2;
        }
        int compareTo9 = Boolean.valueOf(m1089i()).compareTo(Boolean.valueOf(ikVar.m1089i()));
        if (compareTo9 != 0) {
            return compareTo9;
        }
        if (!m1089i() || (a = C6583ir.m1008a(this.f25595g, ikVar.f25595g)) == 0) {
            return 0;
        }
        return a;
    }

    /* renamed from: a */
    public String m1104a() {
        return this.f25590b;
    }

    /* renamed from: a */
    public void m1103a() {
        if (this.f25590b == null) {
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
                m1103a();
                return;
            }
            switch (a.f25703a) {
                case 1:
                    if (a.f25701a == 11) {
                        this.f25588a = jbVar.m977a();
                        continue;
                        jbVar.mo956g();
                    }
                    break;
                case 2:
                    if (a.f25701a == 12) {
                        this.f25587a = new C6559hu();
                        this.f25587a.mo1015a(jbVar);
                        continue;
                        jbVar.mo956g();
                    }
                    break;
                case 3:
                    if (a.f25701a == 11) {
                        this.f25590b = jbVar.m977a();
                        continue;
                        jbVar.mo956g();
                    }
                    break;
                case 4:
                    if (a.f25701a == 11) {
                        this.f25591c = jbVar.m977a();
                        continue;
                        jbVar.mo956g();
                    }
                    break;
                case 6:
                    if (a.f25701a == 10) {
                        this.f25586a = jbVar.m983a();
                        m1099a(true);
                        continue;
                        jbVar.mo956g();
                    }
                    break;
                case 7:
                    if (a.f25701a == 11) {
                        this.f25592d = jbVar.m977a();
                        continue;
                        jbVar.mo956g();
                    }
                    break;
                case 8:
                    if (a.f25701a == 11) {
                        this.f25593e = jbVar.m977a();
                        continue;
                        jbVar.mo956g();
                    }
                    break;
                case 9:
                    if (a.f25701a == 11) {
                        this.f25594f = jbVar.m977a();
                        continue;
                        jbVar.mo956g();
                    }
                    break;
                case 10:
                    if (a.f25701a == 11) {
                        this.f25595g = jbVar.m977a();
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
    public void m1099a(boolean z) {
        this.f25589a.set(0, z);
    }

    /* renamed from: a */
    public boolean m1102a() {
        return this.f25588a != null;
    }

    /* renamed from: a */
    public boolean m1100a(C6576ik ikVar) {
        if (ikVar == null) {
            return false;
        }
        boolean a = m1102a();
        boolean a2 = ikVar.m1102a();
        if ((a || a2) && (!a || !a2 || !this.f25588a.equals(ikVar.f25588a))) {
            return false;
        }
        boolean b = m1097b();
        boolean b2 = ikVar.m1097b();
        if ((b || b2) && (!b || !b2 || !this.f25587a.m1473a(ikVar.f25587a))) {
            return false;
        }
        boolean c = m1095c();
        boolean c2 = ikVar.m1095c();
        if ((c || c2) && (!c || !c2 || !this.f25590b.equals(ikVar.f25590b))) {
            return false;
        }
        boolean d = m1094d();
        boolean d2 = ikVar.m1094d();
        if ((d || d2) && (!d || !d2 || !this.f25591c.equals(ikVar.f25591c))) {
            return false;
        }
        boolean e = m1093e();
        boolean e2 = ikVar.m1093e();
        if ((e || e2) && (!e || !e2 || this.f25586a != ikVar.f25586a)) {
            return false;
        }
        boolean f = m1092f();
        boolean f2 = ikVar.m1092f();
        if ((f || f2) && (!f || !f2 || !this.f25592d.equals(ikVar.f25592d))) {
            return false;
        }
        boolean g = m1091g();
        boolean g2 = ikVar.m1091g();
        if ((g || g2) && (!g || !g2 || !this.f25593e.equals(ikVar.f25593e))) {
            return false;
        }
        boolean h = m1090h();
        boolean h2 = ikVar.m1090h();
        if ((h || h2) && (!h || !h2 || !this.f25594f.equals(ikVar.f25594f))) {
            return false;
        }
        boolean i = m1089i();
        boolean i2 = ikVar.m1089i();
        if (i || i2) {
            return i && i2 && this.f25595g.equals(ikVar.f25595g);
        }
        return true;
    }

    /* renamed from: b */
    public String m1098b() {
        return this.f25593e;
    }

    @Override // com.xiaomi.push.AbstractC6582iq
    /* renamed from: b */
    public void mo1014b(AbstractC6599jb jbVar) {
        m1103a();
        jbVar.mo966a(f25577a);
        if (this.f25588a != null && m1102a()) {
            jbVar.mo969a(f25576a);
            jbVar.mo965a(this.f25588a);
            jbVar.mo961b();
        }
        if (this.f25587a != null && m1097b()) {
            jbVar.mo969a(f25578b);
            this.f25587a.mo1014b(jbVar);
            jbVar.mo961b();
        }
        if (this.f25590b != null) {
            jbVar.mo969a(f25579c);
            jbVar.mo965a(this.f25590b);
            jbVar.mo961b();
        }
        if (this.f25591c != null && m1094d()) {
            jbVar.mo969a(f25580d);
            jbVar.mo965a(this.f25591c);
            jbVar.mo961b();
        }
        if (m1093e()) {
            jbVar.mo969a(f25581e);
            jbVar.mo970a(this.f25586a);
            jbVar.mo961b();
        }
        if (this.f25592d != null && m1092f()) {
            jbVar.mo969a(f25582f);
            jbVar.mo965a(this.f25592d);
            jbVar.mo961b();
        }
        if (this.f25593e != null && m1091g()) {
            jbVar.mo969a(f25583g);
            jbVar.mo965a(this.f25593e);
            jbVar.mo961b();
        }
        if (this.f25594f != null && m1090h()) {
            jbVar.mo969a(f25584h);
            jbVar.mo965a(this.f25594f);
            jbVar.mo961b();
        }
        if (this.f25595g != null && m1089i()) {
            jbVar.mo969a(f25585i);
            jbVar.mo965a(this.f25595g);
            jbVar.mo961b();
        }
        jbVar.mo960c();
        jbVar.m974a();
    }

    /* renamed from: b */
    public boolean m1097b() {
        return this.f25587a != null;
    }

    /* renamed from: c */
    public String m1096c() {
        return this.f25595g;
    }

    /* renamed from: c */
    public boolean m1095c() {
        return this.f25590b != null;
    }

    /* renamed from: d */
    public boolean m1094d() {
        return this.f25591c != null;
    }

    /* renamed from: e */
    public boolean m1093e() {
        return this.f25589a.get(0);
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof C6576ik)) {
            return m1100a((C6576ik) obj);
        }
        return false;
    }

    /* renamed from: f */
    public boolean m1092f() {
        return this.f25592d != null;
    }

    /* renamed from: g */
    public boolean m1091g() {
        return this.f25593e != null;
    }

    /* renamed from: h */
    public boolean m1090h() {
        return this.f25594f != null;
    }

    public int hashCode() {
        return 0;
    }

    /* renamed from: i */
    public boolean m1089i() {
        return this.f25595g != null;
    }

    public String toString() {
        boolean z;
        StringBuilder sb = new StringBuilder("XmPushActionSubscriptionResult(");
        if (m1102a()) {
            sb.append("debug:");
            String str = this.f25588a;
            if (str == null) {
                str = "null";
            }
            sb.append(str);
            z = false;
        } else {
            z = true;
        }
        if (m1097b()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append("target:");
            C6559hu huVar = this.f25587a;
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
        String str2 = this.f25590b;
        if (str2 == null) {
            str2 = "null";
        }
        sb.append(str2);
        if (m1094d()) {
            sb.append(", ");
            sb.append("appId:");
            String str3 = this.f25591c;
            if (str3 == null) {
                str3 = "null";
            }
            sb.append(str3);
        }
        if (m1093e()) {
            sb.append(", ");
            sb.append("errorCode:");
            sb.append(this.f25586a);
        }
        if (m1092f()) {
            sb.append(", ");
            sb.append("reason:");
            String str4 = this.f25592d;
            if (str4 == null) {
                str4 = "null";
            }
            sb.append(str4);
        }
        if (m1091g()) {
            sb.append(", ");
            sb.append("topic:");
            String str5 = this.f25593e;
            if (str5 == null) {
                str5 = "null";
            }
            sb.append(str5);
        }
        if (m1090h()) {
            sb.append(", ");
            sb.append("packageName:");
            String str6 = this.f25594f;
            if (str6 == null) {
                str6 = "null";
            }
            sb.append(str6);
        }
        if (m1089i()) {
            sb.append(", ");
            sb.append("category:");
            String str7 = this.f25595g;
            if (str7 == null) {
                str7 = "null";
            }
            sb.append(str7);
        }
        sb.append(")");
        return sb.toString();
    }
}
