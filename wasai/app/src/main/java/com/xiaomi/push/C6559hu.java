package com.xiaomi.push;

import java.io.Serializable;
import java.util.BitSet;

/* renamed from: com.xiaomi.push.hu */
/* loaded from: classes2.dex */
public class C6559hu implements AbstractC6582iq<C6559hu, Object>, Serializable, Cloneable {

    /* renamed from: a */
    public String f25231a;

    /* renamed from: d */
    public String f25236d;

    /* renamed from: a */
    private static final C6604jg f25224a = new C6604jg("Target");

    /* renamed from: a */
    private static final C6592iy f25223a = new C6592iy("", (byte) 10, 1);

    /* renamed from: b */
    private static final C6592iy f25225b = new C6592iy("", (byte) 11, 2);

    /* renamed from: c */
    private static final C6592iy f25226c = new C6592iy("", (byte) 11, 3);

    /* renamed from: d */
    private static final C6592iy f25227d = new C6592iy("", (byte) 11, 4);

    /* renamed from: e */
    private static final C6592iy f25228e = new C6592iy("", (byte) 2, 5);

    /* renamed from: f */
    private static final C6592iy f25229f = new C6592iy("", (byte) 11, 7);

    /* renamed from: a */
    private BitSet f25232a = new BitSet(2);

    /* renamed from: a */
    public long f25230a = 5;

    /* renamed from: b */
    public String f25234b = "xiaomi.com";

    /* renamed from: c */
    public String f25235c = "";

    /* renamed from: a */
    public boolean f25233a = false;

    /* renamed from: a */
    public int compareTo(C6559hu huVar) {
        int a;
        int a2;
        int a3;
        int a4;
        int a5;
        int a6;
        if (!getClass().equals(huVar.getClass())) {
            return getClass().getName().compareTo(huVar.getClass().getName());
        }
        int compareTo = Boolean.valueOf(m1475a()).compareTo(Boolean.valueOf(huVar.m1475a()));
        if (compareTo != 0) {
            return compareTo;
        }
        if (m1475a() && (a6 = C6583ir.m1010a(this.f25230a, huVar.f25230a)) != 0) {
            return a6;
        }
        int compareTo2 = Boolean.valueOf(m1471b()).compareTo(Boolean.valueOf(huVar.m1471b()));
        if (compareTo2 != 0) {
            return compareTo2;
        }
        if (m1471b() && (a5 = C6583ir.m1008a(this.f25231a, huVar.f25231a)) != 0) {
            return a5;
        }
        int compareTo3 = Boolean.valueOf(m1469c()).compareTo(Boolean.valueOf(huVar.m1469c()));
        if (compareTo3 != 0) {
            return compareTo3;
        }
        if (m1469c() && (a4 = C6583ir.m1008a(this.f25234b, huVar.f25234b)) != 0) {
            return a4;
        }
        int compareTo4 = Boolean.valueOf(m1468d()).compareTo(Boolean.valueOf(huVar.m1468d()));
        if (compareTo4 != 0) {
            return compareTo4;
        }
        if (m1468d() && (a3 = C6583ir.m1008a(this.f25235c, huVar.f25235c)) != 0) {
            return a3;
        }
        int compareTo5 = Boolean.valueOf(m1467e()).compareTo(Boolean.valueOf(huVar.m1467e()));
        if (compareTo5 != 0) {
            return compareTo5;
        }
        if (m1467e() && (a2 = C6583ir.m998a(this.f25233a, huVar.f25233a)) != 0) {
            return a2;
        }
        int compareTo6 = Boolean.valueOf(m1466f()).compareTo(Boolean.valueOf(huVar.m1466f()));
        if (compareTo6 != 0) {
            return compareTo6;
        }
        if (!m1466f() || (a = C6583ir.m1008a(this.f25236d, huVar.f25236d)) == 0) {
            return 0;
        }
        return a;
    }

    /* renamed from: a */
    public void m1476a() {
        if (this.f25231a == null) {
            throw new C6600jc("Required field 'userId' was not present! Struct: " + toString());
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // com.xiaomi.push.AbstractC6582iq
    /* renamed from: a */
    public void mo1015a(AbstractC6599jb jbVar) {
        jbVar.m978a();
        while (true) {
            C6592iy a = jbVar.m982a();
            if (a.f25701a == 0) {
                jbVar.mo957f();
                if (m1475a()) {
                    m1476a();
                    return;
                }
                throw new C6600jc("Required field 'channelId' was not found in serialized data! Struct: " + toString());
            }
            short s = a.f25703a;
            if (s != 7) {
                switch (s) {
                    case 1:
                        if (a.f25701a == 10) {
                            this.f25230a = jbVar.m983a();
                            m1472a(true);
                            break;
                        }
                        C6602je.m951a(jbVar, a.f25701a);
                        break;
                    case 2:
                        if (a.f25701a == 11) {
                            this.f25231a = jbVar.m977a();
                            break;
                        }
                        C6602je.m951a(jbVar, a.f25701a);
                        break;
                    case 3:
                        if (a.f25701a == 11) {
                            this.f25234b = jbVar.m977a();
                            break;
                        }
                        C6602je.m951a(jbVar, a.f25701a);
                        break;
                    case 4:
                        if (a.f25701a == 11) {
                            this.f25235c = jbVar.m977a();
                            break;
                        }
                        C6602je.m951a(jbVar, a.f25701a);
                        break;
                    case 5:
                        if (a.f25701a == 2) {
                            this.f25233a = jbVar.m973a();
                            m1470b(true);
                            break;
                        }
                        C6602je.m951a(jbVar, a.f25701a);
                        break;
                    default:
                        C6602je.m951a(jbVar, a.f25701a);
                        break;
                }
                jbVar.mo956g();
            } else {
                if (a.f25701a == 11) {
                    this.f25236d = jbVar.m977a();
                    jbVar.mo956g();
                }
                C6602je.m951a(jbVar, a.f25701a);
                jbVar.mo956g();
            }
        }
    }

    /* renamed from: a */
    public void m1472a(boolean z) {
        this.f25232a.set(0, z);
    }

    /* renamed from: a */
    public boolean m1475a() {
        return this.f25232a.get(0);
    }

    /* renamed from: a */
    public boolean m1473a(C6559hu huVar) {
        if (huVar == null || this.f25230a != huVar.f25230a) {
            return false;
        }
        boolean b = m1471b();
        boolean b2 = huVar.m1471b();
        if ((b || b2) && (!b || !b2 || !this.f25231a.equals(huVar.f25231a))) {
            return false;
        }
        boolean c = m1469c();
        boolean c2 = huVar.m1469c();
        if ((c || c2) && (!c || !c2 || !this.f25234b.equals(huVar.f25234b))) {
            return false;
        }
        boolean d = m1468d();
        boolean d2 = huVar.m1468d();
        if ((d || d2) && (!d || !d2 || !this.f25235c.equals(huVar.f25235c))) {
            return false;
        }
        boolean e = m1467e();
        boolean e2 = huVar.m1467e();
        if ((e || e2) && (!e || !e2 || this.f25233a != huVar.f25233a)) {
            return false;
        }
        boolean f = m1466f();
        boolean f2 = huVar.m1466f();
        if (f || f2) {
            return f && f2 && this.f25236d.equals(huVar.f25236d);
        }
        return true;
    }

    @Override // com.xiaomi.push.AbstractC6582iq
    /* renamed from: b */
    public void mo1014b(AbstractC6599jb jbVar) {
        m1476a();
        jbVar.mo966a(f25224a);
        jbVar.mo969a(f25223a);
        jbVar.mo970a(this.f25230a);
        jbVar.mo961b();
        if (this.f25231a != null) {
            jbVar.mo969a(f25225b);
            jbVar.mo965a(this.f25231a);
            jbVar.mo961b();
        }
        if (this.f25234b != null && m1469c()) {
            jbVar.mo969a(f25226c);
            jbVar.mo965a(this.f25234b);
            jbVar.mo961b();
        }
        if (this.f25235c != null && m1468d()) {
            jbVar.mo969a(f25227d);
            jbVar.mo965a(this.f25235c);
            jbVar.mo961b();
        }
        if (m1467e()) {
            jbVar.mo969a(f25228e);
            jbVar.mo962a(this.f25233a);
            jbVar.mo961b();
        }
        if (this.f25236d != null && m1466f()) {
            jbVar.mo969a(f25229f);
            jbVar.mo965a(this.f25236d);
            jbVar.mo961b();
        }
        jbVar.mo960c();
        jbVar.m974a();
    }

    /* renamed from: b */
    public void m1470b(boolean z) {
        this.f25232a.set(1, z);
    }

    /* renamed from: b */
    public boolean m1471b() {
        return this.f25231a != null;
    }

    /* renamed from: c */
    public boolean m1469c() {
        return this.f25234b != null;
    }

    /* renamed from: d */
    public boolean m1468d() {
        return this.f25235c != null;
    }

    /* renamed from: e */
    public boolean m1467e() {
        return this.f25232a.get(1);
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof C6559hu)) {
            return m1473a((C6559hu) obj);
        }
        return false;
    }

    /* renamed from: f */
    public boolean m1466f() {
        return this.f25236d != null;
    }

    public int hashCode() {
        return 0;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("Target(");
        sb.append("channelId:");
        sb.append(this.f25230a);
        sb.append(", ");
        sb.append("userId:");
        String str = this.f25231a;
        if (str == null) {
            str = "null";
        }
        sb.append(str);
        if (m1469c()) {
            sb.append(", ");
            sb.append("server:");
            String str2 = this.f25234b;
            if (str2 == null) {
                str2 = "null";
            }
            sb.append(str2);
        }
        if (m1468d()) {
            sb.append(", ");
            sb.append("resource:");
            String str3 = this.f25235c;
            if (str3 == null) {
                str3 = "null";
            }
            sb.append(str3);
        }
        if (m1467e()) {
            sb.append(", ");
            sb.append("isPreview:");
            sb.append(this.f25233a);
        }
        if (m1466f()) {
            sb.append(", ");
            sb.append("token:");
            String str4 = this.f25236d;
            if (str4 == null) {
                str4 = "null";
            }
            sb.append(str4);
        }
        sb.append(")");
        return sb.toString();
    }
}
