package com.xiaomi.push;

import java.io.Serializable;
import java.util.BitSet;

/* renamed from: com.xiaomi.push.ih */
/* loaded from: classes2.dex */
public class C6573ih implements AbstractC6582iq<C6573ih, Object>, Serializable, Cloneable {

    /* renamed from: a */
    public long f25525a;

    /* renamed from: a */
    public C6559hu f25526a;

    /* renamed from: a */
    public String f25527a;

    /* renamed from: a */
    private BitSet f25528a = new BitSet(1);

    /* renamed from: b */
    public String f25529b;

    /* renamed from: c */
    public String f25530c;

    /* renamed from: d */
    public String f25531d;

    /* renamed from: e */
    public String f25532e;

    /* renamed from: a */
    private static final C6604jg f25518a = new C6604jg("XmPushActionSendFeedbackResult");

    /* renamed from: a */
    private static final C6592iy f25517a = new C6592iy("", (byte) 11, 1);

    /* renamed from: b */
    private static final C6592iy f25519b = new C6592iy("", (byte) 12, 2);

    /* renamed from: c */
    private static final C6592iy f25520c = new C6592iy("", (byte) 11, 3);

    /* renamed from: d */
    private static final C6592iy f25521d = new C6592iy("", (byte) 11, 4);

    /* renamed from: e */
    private static final C6592iy f25522e = new C6592iy("", (byte) 10, 6);

    /* renamed from: f */
    private static final C6592iy f25523f = new C6592iy("", (byte) 11, 7);

    /* renamed from: g */
    private static final C6592iy f25524g = new C6592iy("", (byte) 11, 8);

    /* renamed from: a */
    public int compareTo(C6573ih ihVar) {
        int a;
        int a2;
        int a3;
        int a4;
        int a5;
        int a6;
        int a7;
        if (!getClass().equals(ihVar.getClass())) {
            return getClass().getName().compareTo(ihVar.getClass().getName());
        }
        int compareTo = Boolean.valueOf(m1153a()).compareTo(Boolean.valueOf(ihVar.m1153a()));
        if (compareTo != 0) {
            return compareTo;
        }
        if (m1153a() && (a7 = C6583ir.m1008a(this.f25527a, ihVar.f25527a)) != 0) {
            return a7;
        }
        int compareTo2 = Boolean.valueOf(m1149b()).compareTo(Boolean.valueOf(ihVar.m1149b()));
        if (compareTo2 != 0) {
            return compareTo2;
        }
        if (m1149b() && (a6 = C6583ir.m1009a(this.f25526a, ihVar.f25526a)) != 0) {
            return a6;
        }
        int compareTo3 = Boolean.valueOf(m1148c()).compareTo(Boolean.valueOf(ihVar.m1148c()));
        if (compareTo3 != 0) {
            return compareTo3;
        }
        if (m1148c() && (a5 = C6583ir.m1008a(this.f25529b, ihVar.f25529b)) != 0) {
            return a5;
        }
        int compareTo4 = Boolean.valueOf(m1147d()).compareTo(Boolean.valueOf(ihVar.m1147d()));
        if (compareTo4 != 0) {
            return compareTo4;
        }
        if (m1147d() && (a4 = C6583ir.m1008a(this.f25530c, ihVar.f25530c)) != 0) {
            return a4;
        }
        int compareTo5 = Boolean.valueOf(m1146e()).compareTo(Boolean.valueOf(ihVar.m1146e()));
        if (compareTo5 != 0) {
            return compareTo5;
        }
        if (m1146e() && (a3 = C6583ir.m1010a(this.f25525a, ihVar.f25525a)) != 0) {
            return a3;
        }
        int compareTo6 = Boolean.valueOf(m1145f()).compareTo(Boolean.valueOf(ihVar.m1145f()));
        if (compareTo6 != 0) {
            return compareTo6;
        }
        if (m1145f() && (a2 = C6583ir.m1008a(this.f25531d, ihVar.f25531d)) != 0) {
            return a2;
        }
        int compareTo7 = Boolean.valueOf(m1144g()).compareTo(Boolean.valueOf(ihVar.m1144g()));
        if (compareTo7 != 0) {
            return compareTo7;
        }
        if (!m1144g() || (a = C6583ir.m1008a(this.f25532e, ihVar.f25532e)) == 0) {
            return 0;
        }
        return a;
    }

    /* renamed from: a */
    public void m1154a() {
        if (this.f25529b == null) {
            throw new C6600jc("Required field 'id' was not present! Struct: " + toString());
        } else if (this.f25530c == null) {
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
                if (m1146e()) {
                    m1154a();
                    return;
                }
                throw new C6600jc("Required field 'errorCode' was not found in serialized data! Struct: " + toString());
            }
            switch (a.f25703a) {
                case 1:
                    if (a.f25701a == 11) {
                        this.f25527a = jbVar.m977a();
                        continue;
                        jbVar.mo956g();
                    }
                    break;
                case 2:
                    if (a.f25701a == 12) {
                        this.f25526a = new C6559hu();
                        this.f25526a.mo1015a(jbVar);
                        continue;
                        jbVar.mo956g();
                    }
                    break;
                case 3:
                    if (a.f25701a == 11) {
                        this.f25529b = jbVar.m977a();
                        continue;
                        jbVar.mo956g();
                    }
                    break;
                case 4:
                    if (a.f25701a == 11) {
                        this.f25530c = jbVar.m977a();
                        continue;
                        jbVar.mo956g();
                    }
                    break;
                case 6:
                    if (a.f25701a == 10) {
                        this.f25525a = jbVar.m983a();
                        m1150a(true);
                        continue;
                        jbVar.mo956g();
                    }
                    break;
                case 7:
                    if (a.f25701a == 11) {
                        this.f25531d = jbVar.m977a();
                        continue;
                        jbVar.mo956g();
                    }
                    break;
                case 8:
                    if (a.f25701a == 11) {
                        this.f25532e = jbVar.m977a();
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
    public void m1150a(boolean z) {
        this.f25528a.set(0, z);
    }

    /* renamed from: a */
    public boolean m1153a() {
        return this.f25527a != null;
    }

    /* renamed from: a */
    public boolean m1151a(C6573ih ihVar) {
        if (ihVar == null) {
            return false;
        }
        boolean a = m1153a();
        boolean a2 = ihVar.m1153a();
        if ((a || a2) && (!a || !a2 || !this.f25527a.equals(ihVar.f25527a))) {
            return false;
        }
        boolean b = m1149b();
        boolean b2 = ihVar.m1149b();
        if ((b || b2) && (!b || !b2 || !this.f25526a.m1473a(ihVar.f25526a))) {
            return false;
        }
        boolean c = m1148c();
        boolean c2 = ihVar.m1148c();
        if ((c || c2) && (!c || !c2 || !this.f25529b.equals(ihVar.f25529b))) {
            return false;
        }
        boolean d = m1147d();
        boolean d2 = ihVar.m1147d();
        if (((d || d2) && (!d || !d2 || !this.f25530c.equals(ihVar.f25530c))) || this.f25525a != ihVar.f25525a) {
            return false;
        }
        boolean f = m1145f();
        boolean f2 = ihVar.m1145f();
        if ((f || f2) && (!f || !f2 || !this.f25531d.equals(ihVar.f25531d))) {
            return false;
        }
        boolean g = m1144g();
        boolean g2 = ihVar.m1144g();
        if (g || g2) {
            return g && g2 && this.f25532e.equals(ihVar.f25532e);
        }
        return true;
    }

    @Override // com.xiaomi.push.AbstractC6582iq
    /* renamed from: b */
    public void mo1014b(AbstractC6599jb jbVar) {
        m1154a();
        jbVar.mo966a(f25518a);
        if (this.f25527a != null && m1153a()) {
            jbVar.mo969a(f25517a);
            jbVar.mo965a(this.f25527a);
            jbVar.mo961b();
        }
        if (this.f25526a != null && m1149b()) {
            jbVar.mo969a(f25519b);
            this.f25526a.mo1014b(jbVar);
            jbVar.mo961b();
        }
        if (this.f25529b != null) {
            jbVar.mo969a(f25520c);
            jbVar.mo965a(this.f25529b);
            jbVar.mo961b();
        }
        if (this.f25530c != null) {
            jbVar.mo969a(f25521d);
            jbVar.mo965a(this.f25530c);
            jbVar.mo961b();
        }
        jbVar.mo969a(f25522e);
        jbVar.mo970a(this.f25525a);
        jbVar.mo961b();
        if (this.f25531d != null && m1145f()) {
            jbVar.mo969a(f25523f);
            jbVar.mo965a(this.f25531d);
            jbVar.mo961b();
        }
        if (this.f25532e != null && m1144g()) {
            jbVar.mo969a(f25524g);
            jbVar.mo965a(this.f25532e);
            jbVar.mo961b();
        }
        jbVar.mo960c();
        jbVar.m974a();
    }

    /* renamed from: b */
    public boolean m1149b() {
        return this.f25526a != null;
    }

    /* renamed from: c */
    public boolean m1148c() {
        return this.f25529b != null;
    }

    /* renamed from: d */
    public boolean m1147d() {
        return this.f25530c != null;
    }

    /* renamed from: e */
    public boolean m1146e() {
        return this.f25528a.get(0);
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof C6573ih)) {
            return m1151a((C6573ih) obj);
        }
        return false;
    }

    /* renamed from: f */
    public boolean m1145f() {
        return this.f25531d != null;
    }

    /* renamed from: g */
    public boolean m1144g() {
        return this.f25532e != null;
    }

    public int hashCode() {
        return 0;
    }

    public String toString() {
        boolean z;
        StringBuilder sb = new StringBuilder("XmPushActionSendFeedbackResult(");
        if (m1153a()) {
            sb.append("debug:");
            String str = this.f25527a;
            if (str == null) {
                str = "null";
            }
            sb.append(str);
            z = false;
        } else {
            z = true;
        }
        if (m1149b()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append("target:");
            C6559hu huVar = this.f25526a;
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
        String str2 = this.f25529b;
        if (str2 == null) {
            str2 = "null";
        }
        sb.append(str2);
        sb.append(", ");
        sb.append("appId:");
        String str3 = this.f25530c;
        if (str3 == null) {
            str3 = "null";
        }
        sb.append(str3);
        sb.append(", ");
        sb.append("errorCode:");
        sb.append(this.f25525a);
        if (m1145f()) {
            sb.append(", ");
            sb.append("reason:");
            String str4 = this.f25531d;
            if (str4 == null) {
                str4 = "null";
            }
            sb.append(str4);
        }
        if (m1144g()) {
            sb.append(", ");
            sb.append("category:");
            String str5 = this.f25532e;
            if (str5 == null) {
                str5 = "null";
            }
            sb.append(str5);
        }
        sb.append(")");
        return sb.toString();
    }
}
