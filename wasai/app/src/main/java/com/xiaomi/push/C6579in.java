package com.xiaomi.push;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.xiaomi.push.in */
/* loaded from: classes2.dex */
public class C6579in implements AbstractC6582iq<C6579in, Object>, Serializable, Cloneable {

    /* renamed from: a */
    public C6559hu f25651a;

    /* renamed from: a */
    public String f25652a;

    /* renamed from: a */
    public List<String> f25653a;

    /* renamed from: b */
    public String f25654b;

    /* renamed from: c */
    public String f25655c;

    /* renamed from: d */
    public String f25656d;

    /* renamed from: e */
    public String f25657e;

    /* renamed from: f */
    public String f25658f;

    /* renamed from: a */
    private static final C6604jg f25643a = new C6604jg("XmPushActionUnSubscription");

    /* renamed from: a */
    private static final C6592iy f25642a = new C6592iy("", (byte) 11, 1);

    /* renamed from: b */
    private static final C6592iy f25644b = new C6592iy("", (byte) 12, 2);

    /* renamed from: c */
    private static final C6592iy f25645c = new C6592iy("", (byte) 11, 3);

    /* renamed from: d */
    private static final C6592iy f25646d = new C6592iy("", (byte) 11, 4);

    /* renamed from: e */
    private static final C6592iy f25647e = new C6592iy("", (byte) 11, 5);

    /* renamed from: f */
    private static final C6592iy f25648f = new C6592iy("", (byte) 11, 6);

    /* renamed from: g */
    private static final C6592iy f25649g = new C6592iy("", (byte) 11, 7);

    /* renamed from: h */
    private static final C6592iy f25650h = new C6592iy("", (byte) 15, 8);

    /* renamed from: a */
    public int compareTo(C6579in inVar) {
        int a;
        int a2;
        int a3;
        int a4;
        int a5;
        int a6;
        int a7;
        int a8;
        if (!getClass().equals(inVar.getClass())) {
            return getClass().getName().compareTo(inVar.getClass().getName());
        }
        int compareTo = Boolean.valueOf(m1049a()).compareTo(Boolean.valueOf(inVar.m1049a()));
        if (compareTo != 0) {
            return compareTo;
        }
        if (m1049a() && (a8 = C6583ir.m1008a(this.f25652a, inVar.f25652a)) != 0) {
            return a8;
        }
        int compareTo2 = Boolean.valueOf(m1045b()).compareTo(Boolean.valueOf(inVar.m1045b()));
        if (compareTo2 != 0) {
            return compareTo2;
        }
        if (m1045b() && (a7 = C6583ir.m1009a(this.f25651a, inVar.f25651a)) != 0) {
            return a7;
        }
        int compareTo3 = Boolean.valueOf(m1043c()).compareTo(Boolean.valueOf(inVar.m1043c()));
        if (compareTo3 != 0) {
            return compareTo3;
        }
        if (m1043c() && (a6 = C6583ir.m1008a(this.f25654b, inVar.f25654b)) != 0) {
            return a6;
        }
        int compareTo4 = Boolean.valueOf(m1041d()).compareTo(Boolean.valueOf(inVar.m1041d()));
        if (compareTo4 != 0) {
            return compareTo4;
        }
        if (m1041d() && (a5 = C6583ir.m1008a(this.f25655c, inVar.f25655c)) != 0) {
            return a5;
        }
        int compareTo5 = Boolean.valueOf(m1039e()).compareTo(Boolean.valueOf(inVar.m1039e()));
        if (compareTo5 != 0) {
            return compareTo5;
        }
        if (m1039e() && (a4 = C6583ir.m1008a(this.f25656d, inVar.f25656d)) != 0) {
            return a4;
        }
        int compareTo6 = Boolean.valueOf(m1037f()).compareTo(Boolean.valueOf(inVar.m1037f()));
        if (compareTo6 != 0) {
            return compareTo6;
        }
        if (m1037f() && (a3 = C6583ir.m1008a(this.f25657e, inVar.f25657e)) != 0) {
            return a3;
        }
        int compareTo7 = Boolean.valueOf(m1036g()).compareTo(Boolean.valueOf(inVar.m1036g()));
        if (compareTo7 != 0) {
            return compareTo7;
        }
        if (m1036g() && (a2 = C6583ir.m1008a(this.f25658f, inVar.f25658f)) != 0) {
            return a2;
        }
        int compareTo8 = Boolean.valueOf(m1035h()).compareTo(Boolean.valueOf(inVar.m1035h()));
        if (compareTo8 != 0) {
            return compareTo8;
        }
        if (!m1035h() || (a = C6583ir.m1002a(this.f25653a, inVar.f25653a)) == 0) {
            return 0;
        }
        return a;
    }

    /* renamed from: a */
    public C6579in m1046a(String str) {
        this.f25654b = str;
        return this;
    }

    /* renamed from: a */
    public void m1050a() {
        if (this.f25654b == null) {
            throw new C6600jc("Required field 'id' was not present! Struct: " + toString());
        } else if (this.f25655c == null) {
            throw new C6600jc("Required field 'appId' was not present! Struct: " + toString());
        } else if (this.f25656d == null) {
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
                m1050a();
                return;
            }
            switch (a.f25703a) {
                case 1:
                    if (a.f25701a == 11) {
                        this.f25652a = jbVar.m977a();
                        continue;
                        jbVar.mo956g();
                    }
                    break;
                case 2:
                    if (a.f25701a == 12) {
                        this.f25651a = new C6559hu();
                        this.f25651a.mo1015a(jbVar);
                        continue;
                        jbVar.mo956g();
                    }
                    break;
                case 3:
                    if (a.f25701a == 11) {
                        this.f25654b = jbVar.m977a();
                        continue;
                        jbVar.mo956g();
                    }
                    break;
                case 4:
                    if (a.f25701a == 11) {
                        this.f25655c = jbVar.m977a();
                        continue;
                        jbVar.mo956g();
                    }
                    break;
                case 5:
                    if (a.f25701a == 11) {
                        this.f25656d = jbVar.m977a();
                        continue;
                        jbVar.mo956g();
                    }
                    break;
                case 6:
                    if (a.f25701a == 11) {
                        this.f25657e = jbVar.m977a();
                        continue;
                        jbVar.mo956g();
                    }
                    break;
                case 7:
                    if (a.f25701a == 11) {
                        this.f25658f = jbVar.m977a();
                        continue;
                        jbVar.mo956g();
                    }
                    break;
                case 8:
                    if (a.f25701a == 15) {
                        C6593iz a2 = jbVar.m981a();
                        this.f25653a = new ArrayList(a2.f25705a);
                        for (int i = 0; i < a2.f25705a; i++) {
                            this.f25653a.add(jbVar.m977a());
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
    public boolean m1049a() {
        return this.f25652a != null;
    }

    /* renamed from: a */
    public boolean m1047a(C6579in inVar) {
        if (inVar == null) {
            return false;
        }
        boolean a = m1049a();
        boolean a2 = inVar.m1049a();
        if ((a || a2) && (!a || !a2 || !this.f25652a.equals(inVar.f25652a))) {
            return false;
        }
        boolean b = m1045b();
        boolean b2 = inVar.m1045b();
        if ((b || b2) && (!b || !b2 || !this.f25651a.m1473a(inVar.f25651a))) {
            return false;
        }
        boolean c = m1043c();
        boolean c2 = inVar.m1043c();
        if ((c || c2) && (!c || !c2 || !this.f25654b.equals(inVar.f25654b))) {
            return false;
        }
        boolean d = m1041d();
        boolean d2 = inVar.m1041d();
        if ((d || d2) && (!d || !d2 || !this.f25655c.equals(inVar.f25655c))) {
            return false;
        }
        boolean e = m1039e();
        boolean e2 = inVar.m1039e();
        if ((e || e2) && (!e || !e2 || !this.f25656d.equals(inVar.f25656d))) {
            return false;
        }
        boolean f = m1037f();
        boolean f2 = inVar.m1037f();
        if ((f || f2) && (!f || !f2 || !this.f25657e.equals(inVar.f25657e))) {
            return false;
        }
        boolean g = m1036g();
        boolean g2 = inVar.m1036g();
        if ((g || g2) && (!g || !g2 || !this.f25658f.equals(inVar.f25658f))) {
            return false;
        }
        boolean h = m1035h();
        boolean h2 = inVar.m1035h();
        if (h || h2) {
            return h && h2 && this.f25653a.equals(inVar.f25653a);
        }
        return true;
    }

    /* renamed from: b */
    public C6579in m1044b(String str) {
        this.f25655c = str;
        return this;
    }

    @Override // com.xiaomi.push.AbstractC6582iq
    /* renamed from: b */
    public void mo1014b(AbstractC6599jb jbVar) {
        m1050a();
        jbVar.mo966a(f25643a);
        if (this.f25652a != null && m1049a()) {
            jbVar.mo969a(f25642a);
            jbVar.mo965a(this.f25652a);
            jbVar.mo961b();
        }
        if (this.f25651a != null && m1045b()) {
            jbVar.mo969a(f25644b);
            this.f25651a.mo1014b(jbVar);
            jbVar.mo961b();
        }
        if (this.f25654b != null) {
            jbVar.mo969a(f25645c);
            jbVar.mo965a(this.f25654b);
            jbVar.mo961b();
        }
        if (this.f25655c != null) {
            jbVar.mo969a(f25646d);
            jbVar.mo965a(this.f25655c);
            jbVar.mo961b();
        }
        if (this.f25656d != null) {
            jbVar.mo969a(f25647e);
            jbVar.mo965a(this.f25656d);
            jbVar.mo961b();
        }
        if (this.f25657e != null && m1037f()) {
            jbVar.mo969a(f25648f);
            jbVar.mo965a(this.f25657e);
            jbVar.mo961b();
        }
        if (this.f25658f != null && m1036g()) {
            jbVar.mo969a(f25649g);
            jbVar.mo965a(this.f25658f);
            jbVar.mo961b();
        }
        if (this.f25653a != null && m1035h()) {
            jbVar.mo969a(f25650h);
            jbVar.mo968a(new C6593iz((byte) 11, this.f25653a.size()));
            for (String str : this.f25653a) {
                jbVar.mo965a(str);
            }
            jbVar.mo958e();
            jbVar.mo961b();
        }
        jbVar.mo960c();
        jbVar.m974a();
    }

    /* renamed from: b */
    public boolean m1045b() {
        return this.f25651a != null;
    }

    /* renamed from: c */
    public C6579in m1042c(String str) {
        this.f25656d = str;
        return this;
    }

    /* renamed from: c */
    public boolean m1043c() {
        return this.f25654b != null;
    }

    /* renamed from: d */
    public C6579in m1040d(String str) {
        this.f25657e = str;
        return this;
    }

    /* renamed from: d */
    public boolean m1041d() {
        return this.f25655c != null;
    }

    /* renamed from: e */
    public C6579in m1038e(String str) {
        this.f25658f = str;
        return this;
    }

    /* renamed from: e */
    public boolean m1039e() {
        return this.f25656d != null;
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof C6579in)) {
            return m1047a((C6579in) obj);
        }
        return false;
    }

    /* renamed from: f */
    public boolean m1037f() {
        return this.f25657e != null;
    }

    /* renamed from: g */
    public boolean m1036g() {
        return this.f25658f != null;
    }

    /* renamed from: h */
    public boolean m1035h() {
        return this.f25653a != null;
    }

    public int hashCode() {
        return 0;
    }

    public String toString() {
        boolean z;
        StringBuilder sb = new StringBuilder("XmPushActionUnSubscription(");
        if (m1049a()) {
            sb.append("debug:");
            String str = this.f25652a;
            if (str == null) {
                str = "null";
            }
            sb.append(str);
            z = false;
        } else {
            z = true;
        }
        if (m1045b()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append("target:");
            C6559hu huVar = this.f25651a;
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
        String str2 = this.f25654b;
        if (str2 == null) {
            str2 = "null";
        }
        sb.append(str2);
        sb.append(", ");
        sb.append("appId:");
        String str3 = this.f25655c;
        if (str3 == null) {
            str3 = "null";
        }
        sb.append(str3);
        sb.append(", ");
        sb.append("topic:");
        String str4 = this.f25656d;
        if (str4 == null) {
            str4 = "null";
        }
        sb.append(str4);
        if (m1037f()) {
            sb.append(", ");
            sb.append("packageName:");
            String str5 = this.f25657e;
            if (str5 == null) {
                str5 = "null";
            }
            sb.append(str5);
        }
        if (m1036g()) {
            sb.append(", ");
            sb.append("category:");
            String str6 = this.f25658f;
            if (str6 == null) {
                str6 = "null";
            }
            sb.append(str6);
        }
        if (m1035h()) {
            sb.append(", ");
            sb.append("aliases:");
            List<String> list = this.f25653a;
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
