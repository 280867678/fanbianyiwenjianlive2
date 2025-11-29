package com.xiaomi.push;

import java.io.Serializable;
import java.util.BitSet;

/* renamed from: com.xiaomi.push.io */
/* loaded from: classes2.dex */
public class C6580io implements AbstractC6582iq<C6580io, Object>, Serializable, Cloneable {

    /* renamed from: a */
    public long f25669a;

    /* renamed from: a */
    public C6559hu f25670a;

    /* renamed from: a */
    public String f25671a;

    /* renamed from: a */
    private BitSet f25672a = new BitSet(1);

    /* renamed from: b */
    public String f25673b;

    /* renamed from: c */
    public String f25674c;

    /* renamed from: d */
    public String f25675d;

    /* renamed from: e */
    public String f25676e;

    /* renamed from: f */
    public String f25677f;

    /* renamed from: g */
    public String f25678g;

    /* renamed from: a */
    private static final C6604jg f25660a = new C6604jg("XmPushActionUnSubscriptionResult");

    /* renamed from: a */
    private static final C6592iy f25659a = new C6592iy("", (byte) 11, 1);

    /* renamed from: b */
    private static final C6592iy f25661b = new C6592iy("", (byte) 12, 2);

    /* renamed from: c */
    private static final C6592iy f25662c = new C6592iy("", (byte) 11, 3);

    /* renamed from: d */
    private static final C6592iy f25663d = new C6592iy("", (byte) 11, 4);

    /* renamed from: e */
    private static final C6592iy f25664e = new C6592iy("", (byte) 10, 6);

    /* renamed from: f */
    private static final C6592iy f25665f = new C6592iy("", (byte) 11, 7);

    /* renamed from: g */
    private static final C6592iy f25666g = new C6592iy("", (byte) 11, 8);

    /* renamed from: h */
    private static final C6592iy f25667h = new C6592iy("", (byte) 11, 9);

    /* renamed from: i */
    private static final C6592iy f25668i = new C6592iy("", (byte) 11, 10);

    /* renamed from: a */
    public int compareTo(C6580io ioVar) {
        int a;
        int a2;
        int a3;
        int a4;
        int a5;
        int a6;
        int a7;
        int a8;
        int a9;
        if (!getClass().equals(ioVar.getClass())) {
            return getClass().getName().compareTo(ioVar.getClass().getName());
        }
        int compareTo = Boolean.valueOf(m1032a()).compareTo(Boolean.valueOf(ioVar.m1032a()));
        if (compareTo != 0) {
            return compareTo;
        }
        if (m1032a() && (a9 = C6583ir.m1008a(this.f25671a, ioVar.f25671a)) != 0) {
            return a9;
        }
        int compareTo2 = Boolean.valueOf(m1027b()).compareTo(Boolean.valueOf(ioVar.m1027b()));
        if (compareTo2 != 0) {
            return compareTo2;
        }
        if (m1027b() && (a8 = C6583ir.m1009a(this.f25670a, ioVar.f25670a)) != 0) {
            return a8;
        }
        int compareTo3 = Boolean.valueOf(m1025c()).compareTo(Boolean.valueOf(ioVar.m1025c()));
        if (compareTo3 != 0) {
            return compareTo3;
        }
        if (m1025c() && (a7 = C6583ir.m1008a(this.f25673b, ioVar.f25673b)) != 0) {
            return a7;
        }
        int compareTo4 = Boolean.valueOf(m1024d()).compareTo(Boolean.valueOf(ioVar.m1024d()));
        if (compareTo4 != 0) {
            return compareTo4;
        }
        if (m1024d() && (a6 = C6583ir.m1008a(this.f25674c, ioVar.f25674c)) != 0) {
            return a6;
        }
        int compareTo5 = Boolean.valueOf(m1023e()).compareTo(Boolean.valueOf(ioVar.m1023e()));
        if (compareTo5 != 0) {
            return compareTo5;
        }
        if (m1023e() && (a5 = C6583ir.m1010a(this.f25669a, ioVar.f25669a)) != 0) {
            return a5;
        }
        int compareTo6 = Boolean.valueOf(m1022f()).compareTo(Boolean.valueOf(ioVar.m1022f()));
        if (compareTo6 != 0) {
            return compareTo6;
        }
        if (m1022f() && (a4 = C6583ir.m1008a(this.f25675d, ioVar.f25675d)) != 0) {
            return a4;
        }
        int compareTo7 = Boolean.valueOf(m1021g()).compareTo(Boolean.valueOf(ioVar.m1021g()));
        if (compareTo7 != 0) {
            return compareTo7;
        }
        if (m1021g() && (a3 = C6583ir.m1008a(this.f25676e, ioVar.f25676e)) != 0) {
            return a3;
        }
        int compareTo8 = Boolean.valueOf(m1020h()).compareTo(Boolean.valueOf(ioVar.m1020h()));
        if (compareTo8 != 0) {
            return compareTo8;
        }
        if (m1020h() && (a2 = C6583ir.m1008a(this.f25677f, ioVar.f25677f)) != 0) {
            return a2;
        }
        int compareTo9 = Boolean.valueOf(m1019i()).compareTo(Boolean.valueOf(ioVar.m1019i()));
        if (compareTo9 != 0) {
            return compareTo9;
        }
        if (!m1019i() || (a = C6583ir.m1008a(this.f25678g, ioVar.f25678g)) == 0) {
            return 0;
        }
        return a;
    }

    /* renamed from: a */
    public String m1034a() {
        return this.f25673b;
    }

    /* renamed from: a */
    public void m1033a() {
        if (this.f25673b == null) {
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
                m1033a();
                return;
            }
            switch (a.f25703a) {
                case 1:
                    if (a.f25701a == 11) {
                        this.f25671a = jbVar.m977a();
                        continue;
                        jbVar.mo956g();
                    }
                    break;
                case 2:
                    if (a.f25701a == 12) {
                        this.f25670a = new C6559hu();
                        this.f25670a.mo1015a(jbVar);
                        continue;
                        jbVar.mo956g();
                    }
                    break;
                case 3:
                    if (a.f25701a == 11) {
                        this.f25673b = jbVar.m977a();
                        continue;
                        jbVar.mo956g();
                    }
                    break;
                case 4:
                    if (a.f25701a == 11) {
                        this.f25674c = jbVar.m977a();
                        continue;
                        jbVar.mo956g();
                    }
                    break;
                case 6:
                    if (a.f25701a == 10) {
                        this.f25669a = jbVar.m983a();
                        m1029a(true);
                        continue;
                        jbVar.mo956g();
                    }
                    break;
                case 7:
                    if (a.f25701a == 11) {
                        this.f25675d = jbVar.m977a();
                        continue;
                        jbVar.mo956g();
                    }
                    break;
                case 8:
                    if (a.f25701a == 11) {
                        this.f25676e = jbVar.m977a();
                        continue;
                        jbVar.mo956g();
                    }
                    break;
                case 9:
                    if (a.f25701a == 11) {
                        this.f25677f = jbVar.m977a();
                        continue;
                        jbVar.mo956g();
                    }
                    break;
                case 10:
                    if (a.f25701a == 11) {
                        this.f25678g = jbVar.m977a();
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
    public void m1029a(boolean z) {
        this.f25672a.set(0, z);
    }

    /* renamed from: a */
    public boolean m1032a() {
        return this.f25671a != null;
    }

    /* renamed from: a */
    public boolean m1030a(C6580io ioVar) {
        if (ioVar == null) {
            return false;
        }
        boolean a = m1032a();
        boolean a2 = ioVar.m1032a();
        if ((a || a2) && (!a || !a2 || !this.f25671a.equals(ioVar.f25671a))) {
            return false;
        }
        boolean b = m1027b();
        boolean b2 = ioVar.m1027b();
        if ((b || b2) && (!b || !b2 || !this.f25670a.m1473a(ioVar.f25670a))) {
            return false;
        }
        boolean c = m1025c();
        boolean c2 = ioVar.m1025c();
        if ((c || c2) && (!c || !c2 || !this.f25673b.equals(ioVar.f25673b))) {
            return false;
        }
        boolean d = m1024d();
        boolean d2 = ioVar.m1024d();
        if ((d || d2) && (!d || !d2 || !this.f25674c.equals(ioVar.f25674c))) {
            return false;
        }
        boolean e = m1023e();
        boolean e2 = ioVar.m1023e();
        if ((e || e2) && (!e || !e2 || this.f25669a != ioVar.f25669a)) {
            return false;
        }
        boolean f = m1022f();
        boolean f2 = ioVar.m1022f();
        if ((f || f2) && (!f || !f2 || !this.f25675d.equals(ioVar.f25675d))) {
            return false;
        }
        boolean g = m1021g();
        boolean g2 = ioVar.m1021g();
        if ((g || g2) && (!g || !g2 || !this.f25676e.equals(ioVar.f25676e))) {
            return false;
        }
        boolean h = m1020h();
        boolean h2 = ioVar.m1020h();
        if ((h || h2) && (!h || !h2 || !this.f25677f.equals(ioVar.f25677f))) {
            return false;
        }
        boolean i = m1019i();
        boolean i2 = ioVar.m1019i();
        if (i || i2) {
            return i && i2 && this.f25678g.equals(ioVar.f25678g);
        }
        return true;
    }

    /* renamed from: b */
    public String m1028b() {
        return this.f25676e;
    }

    @Override // com.xiaomi.push.AbstractC6582iq
    /* renamed from: b */
    public void mo1014b(AbstractC6599jb jbVar) {
        m1033a();
        jbVar.mo966a(f25660a);
        if (this.f25671a != null && m1032a()) {
            jbVar.mo969a(f25659a);
            jbVar.mo965a(this.f25671a);
            jbVar.mo961b();
        }
        if (this.f25670a != null && m1027b()) {
            jbVar.mo969a(f25661b);
            this.f25670a.mo1014b(jbVar);
            jbVar.mo961b();
        }
        if (this.f25673b != null) {
            jbVar.mo969a(f25662c);
            jbVar.mo965a(this.f25673b);
            jbVar.mo961b();
        }
        if (this.f25674c != null && m1024d()) {
            jbVar.mo969a(f25663d);
            jbVar.mo965a(this.f25674c);
            jbVar.mo961b();
        }
        if (m1023e()) {
            jbVar.mo969a(f25664e);
            jbVar.mo970a(this.f25669a);
            jbVar.mo961b();
        }
        if (this.f25675d != null && m1022f()) {
            jbVar.mo969a(f25665f);
            jbVar.mo965a(this.f25675d);
            jbVar.mo961b();
        }
        if (this.f25676e != null && m1021g()) {
            jbVar.mo969a(f25666g);
            jbVar.mo965a(this.f25676e);
            jbVar.mo961b();
        }
        if (this.f25677f != null && m1020h()) {
            jbVar.mo969a(f25667h);
            jbVar.mo965a(this.f25677f);
            jbVar.mo961b();
        }
        if (this.f25678g != null && m1019i()) {
            jbVar.mo969a(f25668i);
            jbVar.mo965a(this.f25678g);
            jbVar.mo961b();
        }
        jbVar.mo960c();
        jbVar.m974a();
    }

    /* renamed from: b */
    public boolean m1027b() {
        return this.f25670a != null;
    }

    /* renamed from: c */
    public String m1026c() {
        return this.f25678g;
    }

    /* renamed from: c */
    public boolean m1025c() {
        return this.f25673b != null;
    }

    /* renamed from: d */
    public boolean m1024d() {
        return this.f25674c != null;
    }

    /* renamed from: e */
    public boolean m1023e() {
        return this.f25672a.get(0);
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof C6580io)) {
            return m1030a((C6580io) obj);
        }
        return false;
    }

    /* renamed from: f */
    public boolean m1022f() {
        return this.f25675d != null;
    }

    /* renamed from: g */
    public boolean m1021g() {
        return this.f25676e != null;
    }

    /* renamed from: h */
    public boolean m1020h() {
        return this.f25677f != null;
    }

    public int hashCode() {
        return 0;
    }

    /* renamed from: i */
    public boolean m1019i() {
        return this.f25678g != null;
    }

    public String toString() {
        boolean z;
        StringBuilder sb = new StringBuilder("XmPushActionUnSubscriptionResult(");
        if (m1032a()) {
            sb.append("debug:");
            String str = this.f25671a;
            if (str == null) {
                str = "null";
            }
            sb.append(str);
            z = false;
        } else {
            z = true;
        }
        if (m1027b()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append("target:");
            C6559hu huVar = this.f25670a;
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
        String str2 = this.f25673b;
        if (str2 == null) {
            str2 = "null";
        }
        sb.append(str2);
        if (m1024d()) {
            sb.append(", ");
            sb.append("appId:");
            String str3 = this.f25674c;
            if (str3 == null) {
                str3 = "null";
            }
            sb.append(str3);
        }
        if (m1023e()) {
            sb.append(", ");
            sb.append("errorCode:");
            sb.append(this.f25669a);
        }
        if (m1022f()) {
            sb.append(", ");
            sb.append("reason:");
            String str4 = this.f25675d;
            if (str4 == null) {
                str4 = "null";
            }
            sb.append(str4);
        }
        if (m1021g()) {
            sb.append(", ");
            sb.append("topic:");
            String str5 = this.f25676e;
            if (str5 == null) {
                str5 = "null";
            }
            sb.append(str5);
        }
        if (m1020h()) {
            sb.append(", ");
            sb.append("packageName:");
            String str6 = this.f25677f;
            if (str6 == null) {
                str6 = "null";
            }
            sb.append(str6);
        }
        if (m1019i()) {
            sb.append(", ");
            sb.append("category:");
            String str7 = this.f25678g;
            if (str7 == null) {
                str7 = "null";
            }
            sb.append(str7);
        }
        sb.append(")");
        return sb.toString();
    }
}
