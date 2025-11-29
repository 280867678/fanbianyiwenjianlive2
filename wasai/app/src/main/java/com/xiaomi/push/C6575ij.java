package com.xiaomi.push;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.xiaomi.push.ij */
/* loaded from: classes2.dex */
public class C6575ij implements AbstractC6582iq<C6575ij, Object>, Serializable, Cloneable {

    /* renamed from: a */
    public C6559hu f25568a;

    /* renamed from: a */
    public String f25569a;

    /* renamed from: a */
    public List<String> f25570a;

    /* renamed from: b */
    public String f25571b;

    /* renamed from: c */
    public String f25572c;

    /* renamed from: d */
    public String f25573d;

    /* renamed from: e */
    public String f25574e;

    /* renamed from: f */
    public String f25575f;

    /* renamed from: a */
    private static final C6604jg f25560a = new C6604jg("XmPushActionSubscription");

    /* renamed from: a */
    private static final C6592iy f25559a = new C6592iy("", (byte) 11, 1);

    /* renamed from: b */
    private static final C6592iy f25561b = new C6592iy("", (byte) 12, 2);

    /* renamed from: c */
    private static final C6592iy f25562c = new C6592iy("", (byte) 11, 3);

    /* renamed from: d */
    private static final C6592iy f25563d = new C6592iy("", (byte) 11, 4);

    /* renamed from: e */
    private static final C6592iy f25564e = new C6592iy("", (byte) 11, 5);

    /* renamed from: f */
    private static final C6592iy f25565f = new C6592iy("", (byte) 11, 6);

    /* renamed from: g */
    private static final C6592iy f25566g = new C6592iy("", (byte) 11, 7);

    /* renamed from: h */
    private static final C6592iy f25567h = new C6592iy("", (byte) 15, 8);

    /* renamed from: a */
    public int compareTo(C6575ij ijVar) {
        int a;
        int a2;
        int a3;
        int a4;
        int a5;
        int a6;
        int a7;
        int a8;
        if (!getClass().equals(ijVar.getClass())) {
            return getClass().getName().compareTo(ijVar.getClass().getName());
        }
        int compareTo = Boolean.valueOf(m1119a()).compareTo(Boolean.valueOf(ijVar.m1119a()));
        if (compareTo != 0) {
            return compareTo;
        }
        if (m1119a() && (a8 = C6583ir.m1008a(this.f25569a, ijVar.f25569a)) != 0) {
            return a8;
        }
        int compareTo2 = Boolean.valueOf(m1115b()).compareTo(Boolean.valueOf(ijVar.m1115b()));
        if (compareTo2 != 0) {
            return compareTo2;
        }
        if (m1115b() && (a7 = C6583ir.m1009a(this.f25568a, ijVar.f25568a)) != 0) {
            return a7;
        }
        int compareTo3 = Boolean.valueOf(m1113c()).compareTo(Boolean.valueOf(ijVar.m1113c()));
        if (compareTo3 != 0) {
            return compareTo3;
        }
        if (m1113c() && (a6 = C6583ir.m1008a(this.f25571b, ijVar.f25571b)) != 0) {
            return a6;
        }
        int compareTo4 = Boolean.valueOf(m1111d()).compareTo(Boolean.valueOf(ijVar.m1111d()));
        if (compareTo4 != 0) {
            return compareTo4;
        }
        if (m1111d() && (a5 = C6583ir.m1008a(this.f25572c, ijVar.f25572c)) != 0) {
            return a5;
        }
        int compareTo5 = Boolean.valueOf(m1109e()).compareTo(Boolean.valueOf(ijVar.m1109e()));
        if (compareTo5 != 0) {
            return compareTo5;
        }
        if (m1109e() && (a4 = C6583ir.m1008a(this.f25573d, ijVar.f25573d)) != 0) {
            return a4;
        }
        int compareTo6 = Boolean.valueOf(m1107f()).compareTo(Boolean.valueOf(ijVar.m1107f()));
        if (compareTo6 != 0) {
            return compareTo6;
        }
        if (m1107f() && (a3 = C6583ir.m1008a(this.f25574e, ijVar.f25574e)) != 0) {
            return a3;
        }
        int compareTo7 = Boolean.valueOf(m1106g()).compareTo(Boolean.valueOf(ijVar.m1106g()));
        if (compareTo7 != 0) {
            return compareTo7;
        }
        if (m1106g() && (a2 = C6583ir.m1008a(this.f25575f, ijVar.f25575f)) != 0) {
            return a2;
        }
        int compareTo8 = Boolean.valueOf(m1105h()).compareTo(Boolean.valueOf(ijVar.m1105h()));
        if (compareTo8 != 0) {
            return compareTo8;
        }
        if (!m1105h() || (a = C6583ir.m1002a(this.f25570a, ijVar.f25570a)) == 0) {
            return 0;
        }
        return a;
    }

    /* renamed from: a */
    public C6575ij m1116a(String str) {
        this.f25571b = str;
        return this;
    }

    /* renamed from: a */
    public void m1120a() {
        if (this.f25571b == null) {
            throw new C6600jc("Required field 'id' was not present! Struct: " + toString());
        } else if (this.f25572c == null) {
            throw new C6600jc("Required field 'appId' was not present! Struct: " + toString());
        } else if (this.f25573d == null) {
            throw new C6600jc("Required field 'topic' was not present! Struct: " + toString());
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
                m1120a();
                return;
            }
            switch (a.f25703a) {
                case 1:
                    if (a.f25701a == 11) {
                        this.f25569a = jbVar.m977a();
                        continue;
                        jbVar.mo956g();
                    }
                    break;
                case 2:
                    if (a.f25701a == 12) {
                        this.f25568a = new C6559hu();
                        this.f25568a.mo1015a(jbVar);
                        continue;
                        jbVar.mo956g();
                    }
                    break;
                case 3:
                    if (a.f25701a == 11) {
                        this.f25571b = jbVar.m977a();
                        continue;
                        jbVar.mo956g();
                    }
                    break;
                case 4:
                    if (a.f25701a == 11) {
                        this.f25572c = jbVar.m977a();
                        continue;
                        jbVar.mo956g();
                    }
                    break;
                case 5:
                    if (a.f25701a == 11) {
                        this.f25573d = jbVar.m977a();
                        continue;
                        jbVar.mo956g();
                    }
                    break;
                case 6:
                    if (a.f25701a == 11) {
                        this.f25574e = jbVar.m977a();
                        continue;
                        jbVar.mo956g();
                    }
                    break;
                case 7:
                    if (a.f25701a == 11) {
                        this.f25575f = jbVar.m977a();
                        continue;
                        jbVar.mo956g();
                    }
                    break;
                case 8:
                    if (a.f25701a == 15) {
                        C6593iz a2 = jbVar.m981a();
                        this.f25570a = new ArrayList(a2.f25705a);
                        for (int i = 0; i < a2.f25705a; i++) {
                            this.f25570a.add(jbVar.m977a());
                        }
                        jbVar.mo954i();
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
    public boolean m1119a() {
        return this.f25569a != null;
    }

    /* renamed from: a */
    public boolean m1117a(C6575ij ijVar) {
        if (ijVar == null) {
            return false;
        }
        boolean a = m1119a();
        boolean a2 = ijVar.m1119a();
        if ((a || a2) && (!a || !a2 || !this.f25569a.equals(ijVar.f25569a))) {
            return false;
        }
        boolean b = m1115b();
        boolean b2 = ijVar.m1115b();
        if ((b || b2) && (!b || !b2 || !this.f25568a.m1473a(ijVar.f25568a))) {
            return false;
        }
        boolean c = m1113c();
        boolean c2 = ijVar.m1113c();
        if ((c || c2) && (!c || !c2 || !this.f25571b.equals(ijVar.f25571b))) {
            return false;
        }
        boolean d = m1111d();
        boolean d2 = ijVar.m1111d();
        if ((d || d2) && (!d || !d2 || !this.f25572c.equals(ijVar.f25572c))) {
            return false;
        }
        boolean e = m1109e();
        boolean e2 = ijVar.m1109e();
        if ((e || e2) && (!e || !e2 || !this.f25573d.equals(ijVar.f25573d))) {
            return false;
        }
        boolean f = m1107f();
        boolean f2 = ijVar.m1107f();
        if ((f || f2) && (!f || !f2 || !this.f25574e.equals(ijVar.f25574e))) {
            return false;
        }
        boolean g = m1106g();
        boolean g2 = ijVar.m1106g();
        if ((g || g2) && (!g || !g2 || !this.f25575f.equals(ijVar.f25575f))) {
            return false;
        }
        boolean h = m1105h();
        boolean h2 = ijVar.m1105h();
        if (h || h2) {
            return h && h2 && this.f25570a.equals(ijVar.f25570a);
        }
        return true;
    }

    /* renamed from: b */
    public C6575ij m1114b(String str) {
        this.f25572c = str;
        return this;
    }

    @Override // com.xiaomi.push.AbstractC6582iq
    /* renamed from: b */
    public void mo1014b(AbstractC6599jb jbVar) {
        m1120a();
        jbVar.mo966a(f25560a);
        if (this.f25569a != null && m1119a()) {
            jbVar.mo969a(f25559a);
            jbVar.mo965a(this.f25569a);
            jbVar.mo961b();
        }
        if (this.f25568a != null && m1115b()) {
            jbVar.mo969a(f25561b);
            this.f25568a.mo1014b(jbVar);
            jbVar.mo961b();
        }
        if (this.f25571b != null) {
            jbVar.mo969a(f25562c);
            jbVar.mo965a(this.f25571b);
            jbVar.mo961b();
        }
        if (this.f25572c != null) {
            jbVar.mo969a(f25563d);
            jbVar.mo965a(this.f25572c);
            jbVar.mo961b();
        }
        if (this.f25573d != null) {
            jbVar.mo969a(f25564e);
            jbVar.mo965a(this.f25573d);
            jbVar.mo961b();
        }
        if (this.f25574e != null && m1107f()) {
            jbVar.mo969a(f25565f);
            jbVar.mo965a(this.f25574e);
            jbVar.mo961b();
        }
        if (this.f25575f != null && m1106g()) {
            jbVar.mo969a(f25566g);
            jbVar.mo965a(this.f25575f);
            jbVar.mo961b();
        }
        if (this.f25570a != null && m1105h()) {
            jbVar.mo969a(f25567h);
            jbVar.mo968a(new C6593iz((byte) 11, this.f25570a.size()));
            for (String str : this.f25570a) {
                jbVar.mo965a(str);
            }
            jbVar.mo958e();
            jbVar.mo961b();
        }
        jbVar.mo960c();
        jbVar.m974a();
    }

    /* renamed from: b */
    public boolean m1115b() {
        return this.f25568a != null;
    }

    /* renamed from: c */
    public C6575ij m1112c(String str) {
        this.f25573d = str;
        return this;
    }

    /* renamed from: c */
    public boolean m1113c() {
        return this.f25571b != null;
    }

    /* renamed from: d */
    public C6575ij m1110d(String str) {
        this.f25574e = str;
        return this;
    }

    /* renamed from: d */
    public boolean m1111d() {
        return this.f25572c != null;
    }

    /* renamed from: e */
    public C6575ij m1108e(String str) {
        this.f25575f = str;
        return this;
    }

    /* renamed from: e */
    public boolean m1109e() {
        return this.f25573d != null;
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof C6575ij)) {
            return m1117a((C6575ij) obj);
        }
        return false;
    }

    /* renamed from: f */
    public boolean m1107f() {
        return this.f25574e != null;
    }

    /* renamed from: g */
    public boolean m1106g() {
        return this.f25575f != null;
    }

    /* renamed from: h */
    public boolean m1105h() {
        return this.f25570a != null;
    }

    public int hashCode() {
        return 0;
    }

    public String toString() {
        boolean z;
        StringBuilder sb = new StringBuilder("XmPushActionSubscription(");
        if (m1119a()) {
            sb.append("debug:");
            String str = this.f25569a;
            if (str == null) {
                str = "null";
            }
            sb.append(str);
            z = false;
        } else {
            z = true;
        }
        if (m1115b()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append("target:");
            C6559hu huVar = this.f25568a;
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
        String str2 = this.f25571b;
        if (str2 == null) {
            str2 = "null";
        }
        sb.append(str2);
        sb.append(", ");
        sb.append("appId:");
        String str3 = this.f25572c;
        if (str3 == null) {
            str3 = "null";
        }
        sb.append(str3);
        sb.append(", ");
        sb.append("topic:");
        String str4 = this.f25573d;
        if (str4 == null) {
            str4 = "null";
        }
        sb.append(str4);
        if (m1107f()) {
            sb.append(", ");
            sb.append("packageName:");
            String str5 = this.f25574e;
            if (str5 == null) {
                str5 = "null";
            }
            sb.append(str5);
        }
        if (m1106g()) {
            sb.append(", ");
            sb.append("category:");
            String str6 = this.f25575f;
            if (str6 == null) {
                str6 = "null";
            }
            sb.append(str6);
        }
        if (m1105h()) {
            sb.append(", ");
            sb.append("aliases:");
            List<String> list = this.f25570a;
            if (list == null) {
                sb.append("null");
            } else {
                sb.append(list);
            }
        }
        sb.append(")");
        return sb.toString();
    }
}
