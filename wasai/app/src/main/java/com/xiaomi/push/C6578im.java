package com.xiaomi.push;

import java.io.Serializable;
import java.util.BitSet;

/* renamed from: com.xiaomi.push.im */
/* loaded from: classes2.dex */
public class C6578im implements AbstractC6582iq<C6578im, Object>, Serializable, Cloneable {

    /* renamed from: a */
    public long f25632a;

    /* renamed from: a */
    public C6559hu f25633a;

    /* renamed from: a */
    public String f25634a;

    /* renamed from: a */
    private BitSet f25635a = new BitSet(3);

    /* renamed from: b */
    public long f25636b;

    /* renamed from: b */
    public String f25637b;

    /* renamed from: c */
    public long f25638c;

    /* renamed from: c */
    public String f25639c;

    /* renamed from: d */
    public String f25640d;

    /* renamed from: e */
    public String f25641e;

    /* renamed from: a */
    private static final C6604jg f25623a = new C6604jg("XmPushActionUnRegistrationResult");

    /* renamed from: a */
    private static final C6592iy f25622a = new C6592iy("", (byte) 11, 1);

    /* renamed from: b */
    private static final C6592iy f25624b = new C6592iy("", (byte) 12, 2);

    /* renamed from: c */
    private static final C6592iy f25625c = new C6592iy("", (byte) 11, 3);

    /* renamed from: d */
    private static final C6592iy f25626d = new C6592iy("", (byte) 11, 4);

    /* renamed from: e */
    private static final C6592iy f25627e = new C6592iy("", (byte) 10, 6);

    /* renamed from: f */
    private static final C6592iy f25628f = new C6592iy("", (byte) 11, 7);

    /* renamed from: g */
    private static final C6592iy f25629g = new C6592iy("", (byte) 11, 8);

    /* renamed from: h */
    private static final C6592iy f25630h = new C6592iy("", (byte) 10, 9);

    /* renamed from: i */
    private static final C6592iy f25631i = new C6592iy("", (byte) 10, 10);

    /* renamed from: a */
    public int compareTo(C6578im imVar) {
        int a;
        int a2;
        int a3;
        int a4;
        int a5;
        int a6;
        int a7;
        int a8;
        int a9;
        if (!getClass().equals(imVar.getClass())) {
            return getClass().getName().compareTo(imVar.getClass().getName());
        }
        int compareTo = Boolean.valueOf(m1064a()).compareTo(Boolean.valueOf(imVar.m1064a()));
        if (compareTo != 0) {
            return compareTo;
        }
        if (m1064a() && (a9 = C6583ir.m1008a(this.f25634a, imVar.f25634a)) != 0) {
            return a9;
        }
        int compareTo2 = Boolean.valueOf(m1060b()).compareTo(Boolean.valueOf(imVar.m1060b()));
        if (compareTo2 != 0) {
            return compareTo2;
        }
        if (m1060b() && (a8 = C6583ir.m1009a(this.f25633a, imVar.f25633a)) != 0) {
            return a8;
        }
        int compareTo3 = Boolean.valueOf(m1058c()).compareTo(Boolean.valueOf(imVar.m1058c()));
        if (compareTo3 != 0) {
            return compareTo3;
        }
        if (m1058c() && (a7 = C6583ir.m1008a(this.f25637b, imVar.f25637b)) != 0) {
            return a7;
        }
        int compareTo4 = Boolean.valueOf(m1056d()).compareTo(Boolean.valueOf(imVar.m1056d()));
        if (compareTo4 != 0) {
            return compareTo4;
        }
        if (m1056d() && (a6 = C6583ir.m1008a(this.f25639c, imVar.f25639c)) != 0) {
            return a6;
        }
        int compareTo5 = Boolean.valueOf(m1055e()).compareTo(Boolean.valueOf(imVar.m1055e()));
        if (compareTo5 != 0) {
            return compareTo5;
        }
        if (m1055e() && (a5 = C6583ir.m1010a(this.f25632a, imVar.f25632a)) != 0) {
            return a5;
        }
        int compareTo6 = Boolean.valueOf(m1054f()).compareTo(Boolean.valueOf(imVar.m1054f()));
        if (compareTo6 != 0) {
            return compareTo6;
        }
        if (m1054f() && (a4 = C6583ir.m1008a(this.f25640d, imVar.f25640d)) != 0) {
            return a4;
        }
        int compareTo7 = Boolean.valueOf(m1053g()).compareTo(Boolean.valueOf(imVar.m1053g()));
        if (compareTo7 != 0) {
            return compareTo7;
        }
        if (m1053g() && (a3 = C6583ir.m1008a(this.f25641e, imVar.f25641e)) != 0) {
            return a3;
        }
        int compareTo8 = Boolean.valueOf(m1052h()).compareTo(Boolean.valueOf(imVar.m1052h()));
        if (compareTo8 != 0) {
            return compareTo8;
        }
        if (m1052h() && (a2 = C6583ir.m1010a(this.f25636b, imVar.f25636b)) != 0) {
            return a2;
        }
        int compareTo9 = Boolean.valueOf(m1051i()).compareTo(Boolean.valueOf(imVar.m1051i()));
        if (compareTo9 != 0) {
            return compareTo9;
        }
        if (!m1051i() || (a = C6583ir.m1010a(this.f25638c, imVar.f25638c)) == 0) {
            return 0;
        }
        return a;
    }

    /* renamed from: a */
    public String m1066a() {
        return this.f25641e;
    }

    /* renamed from: a */
    public void m1065a() {
        if (this.f25637b == null) {
            throw new C6600jc("Required field 'id' was not present! Struct: " + toString());
        } else if (this.f25639c == null) {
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
                if (m1055e()) {
                    m1065a();
                    return;
                }
                throw new C6600jc("Required field 'errorCode' was not found in serialized data! Struct: " + toString());
            }
            switch (a.f25703a) {
                case 1:
                    if (a.f25701a == 11) {
                        this.f25634a = jbVar.m977a();
                        continue;
                        jbVar.mo956g();
                    }
                    break;
                case 2:
                    if (a.f25701a == 12) {
                        this.f25633a = new C6559hu();
                        this.f25633a.mo1015a(jbVar);
                        continue;
                        jbVar.mo956g();
                    }
                    break;
                case 3:
                    if (a.f25701a == 11) {
                        this.f25637b = jbVar.m977a();
                        continue;
                        jbVar.mo956g();
                    }
                    break;
                case 4:
                    if (a.f25701a == 11) {
                        this.f25639c = jbVar.m977a();
                        continue;
                        jbVar.mo956g();
                    }
                    break;
                case 6:
                    if (a.f25701a == 10) {
                        this.f25632a = jbVar.m983a();
                        m1061a(true);
                        continue;
                        jbVar.mo956g();
                    }
                    break;
                case 7:
                    if (a.f25701a == 11) {
                        this.f25640d = jbVar.m977a();
                        continue;
                        jbVar.mo956g();
                    }
                    break;
                case 8:
                    if (a.f25701a == 11) {
                        this.f25641e = jbVar.m977a();
                        continue;
                        jbVar.mo956g();
                    }
                    break;
                case 9:
                    if (a.f25701a == 10) {
                        this.f25636b = jbVar.m983a();
                        m1059b(true);
                        continue;
                        jbVar.mo956g();
                    }
                    break;
                case 10:
                    if (a.f25701a == 10) {
                        this.f25638c = jbVar.m983a();
                        m1057c(true);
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
    public void m1061a(boolean z) {
        this.f25635a.set(0, z);
    }

    /* renamed from: a */
    public boolean m1064a() {
        return this.f25634a != null;
    }

    /* renamed from: a */
    public boolean m1062a(C6578im imVar) {
        if (imVar == null) {
            return false;
        }
        boolean a = m1064a();
        boolean a2 = imVar.m1064a();
        if ((a || a2) && (!a || !a2 || !this.f25634a.equals(imVar.f25634a))) {
            return false;
        }
        boolean b = m1060b();
        boolean b2 = imVar.m1060b();
        if ((b || b2) && (!b || !b2 || !this.f25633a.m1473a(imVar.f25633a))) {
            return false;
        }
        boolean c = m1058c();
        boolean c2 = imVar.m1058c();
        if ((c || c2) && (!c || !c2 || !this.f25637b.equals(imVar.f25637b))) {
            return false;
        }
        boolean d = m1056d();
        boolean d2 = imVar.m1056d();
        if (((d || d2) && (!d || !d2 || !this.f25639c.equals(imVar.f25639c))) || this.f25632a != imVar.f25632a) {
            return false;
        }
        boolean f = m1054f();
        boolean f2 = imVar.m1054f();
        if ((f || f2) && (!f || !f2 || !this.f25640d.equals(imVar.f25640d))) {
            return false;
        }
        boolean g = m1053g();
        boolean g2 = imVar.m1053g();
        if ((g || g2) && (!g || !g2 || !this.f25641e.equals(imVar.f25641e))) {
            return false;
        }
        boolean h = m1052h();
        boolean h2 = imVar.m1052h();
        if ((h || h2) && (!h || !h2 || this.f25636b != imVar.f25636b)) {
            return false;
        }
        boolean i = m1051i();
        boolean i2 = imVar.m1051i();
        if (i || i2) {
            return i && i2 && this.f25638c == imVar.f25638c;
        }
        return true;
    }

    @Override // com.xiaomi.push.AbstractC6582iq
    /* renamed from: b */
    public void mo1014b(AbstractC6599jb jbVar) {
        m1065a();
        jbVar.mo966a(f25623a);
        if (this.f25634a != null && m1064a()) {
            jbVar.mo969a(f25622a);
            jbVar.mo965a(this.f25634a);
            jbVar.mo961b();
        }
        if (this.f25633a != null && m1060b()) {
            jbVar.mo969a(f25624b);
            this.f25633a.mo1014b(jbVar);
            jbVar.mo961b();
        }
        if (this.f25637b != null) {
            jbVar.mo969a(f25625c);
            jbVar.mo965a(this.f25637b);
            jbVar.mo961b();
        }
        if (this.f25639c != null) {
            jbVar.mo969a(f25626d);
            jbVar.mo965a(this.f25639c);
            jbVar.mo961b();
        }
        jbVar.mo969a(f25627e);
        jbVar.mo970a(this.f25632a);
        jbVar.mo961b();
        if (this.f25640d != null && m1054f()) {
            jbVar.mo969a(f25628f);
            jbVar.mo965a(this.f25640d);
            jbVar.mo961b();
        }
        if (this.f25641e != null && m1053g()) {
            jbVar.mo969a(f25629g);
            jbVar.mo965a(this.f25641e);
            jbVar.mo961b();
        }
        if (m1052h()) {
            jbVar.mo969a(f25630h);
            jbVar.mo970a(this.f25636b);
            jbVar.mo961b();
        }
        if (m1051i()) {
            jbVar.mo969a(f25631i);
            jbVar.mo970a(this.f25638c);
            jbVar.mo961b();
        }
        jbVar.mo960c();
        jbVar.m974a();
    }

    /* renamed from: b */
    public void m1059b(boolean z) {
        this.f25635a.set(1, z);
    }

    /* renamed from: b */
    public boolean m1060b() {
        return this.f25633a != null;
    }

    /* renamed from: c */
    public void m1057c(boolean z) {
        this.f25635a.set(2, z);
    }

    /* renamed from: c */
    public boolean m1058c() {
        return this.f25637b != null;
    }

    /* renamed from: d */
    public boolean m1056d() {
        return this.f25639c != null;
    }

    /* renamed from: e */
    public boolean m1055e() {
        return this.f25635a.get(0);
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof C6578im)) {
            return m1062a((C6578im) obj);
        }
        return false;
    }

    /* renamed from: f */
    public boolean m1054f() {
        return this.f25640d != null;
    }

    /* renamed from: g */
    public boolean m1053g() {
        return this.f25641e != null;
    }

    /* renamed from: h */
    public boolean m1052h() {
        return this.f25635a.get(1);
    }

    public int hashCode() {
        return 0;
    }

    /* renamed from: i */
    public boolean m1051i() {
        return this.f25635a.get(2);
    }

    public String toString() {
        boolean z;
        StringBuilder sb = new StringBuilder("XmPushActionUnRegistrationResult(");
        if (m1064a()) {
            sb.append("debug:");
            String str = this.f25634a;
            if (str == null) {
                str = "null";
            }
            sb.append(str);
            z = false;
        } else {
            z = true;
        }
        if (m1060b()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append("target:");
            C6559hu huVar = this.f25633a;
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
        String str2 = this.f25637b;
        if (str2 == null) {
            str2 = "null";
        }
        sb.append(str2);
        sb.append(", ");
        sb.append("appId:");
        String str3 = this.f25639c;
        if (str3 == null) {
            str3 = "null";
        }
        sb.append(str3);
        sb.append(", ");
        sb.append("errorCode:");
        sb.append(this.f25632a);
        if (m1054f()) {
            sb.append(", ");
            sb.append("reason:");
            String str4 = this.f25640d;
            if (str4 == null) {
                str4 = "null";
            }
            sb.append(str4);
        }
        if (m1053g()) {
            sb.append(", ");
            sb.append("packageName:");
            String str5 = this.f25641e;
            if (str5 == null) {
                str5 = "null";
            }
            sb.append(str5);
        }
        if (m1052h()) {
            sb.append(", ");
            sb.append("unRegisteredAt:");
            sb.append(this.f25636b);
        }
        if (m1051i()) {
            sb.append(", ");
            sb.append("costTime:");
            sb.append(this.f25638c);
        }
        sb.append(")");
        return sb.toString();
    }
}
