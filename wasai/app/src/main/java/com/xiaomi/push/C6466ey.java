package com.xiaomi.push;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.xiaomi.push.ey */
/* loaded from: classes2.dex */
public class C6466ey implements AbstractC6582iq<C6466ey, Object>, Serializable, Cloneable {

    /* renamed from: a */
    public String f24564a;

    /* renamed from: a */
    public List<C6465ex> f24565a;

    /* renamed from: b */
    public String f24566b;

    /* renamed from: a */
    private static final C6604jg f24561a = new C6604jg("StatsEvents");

    /* renamed from: a */
    private static final C6592iy f24560a = new C6592iy("", (byte) 11, 1);

    /* renamed from: b */
    private static final C6592iy f24562b = new C6592iy("", (byte) 11, 2);

    /* renamed from: c */
    private static final C6592iy f24563c = new C6592iy("", (byte) 15, 3);

    public C6466ey() {
    }

    public C6466ey(String str, List<C6465ex> list) {
        this();
        this.f24564a = str;
        this.f24565a = list;
    }

    /* renamed from: a */
    public int compareTo(C6466ey eyVar) {
        int a;
        int a2;
        int a3;
        if (!getClass().equals(eyVar.getClass())) {
            return getClass().getName().compareTo(eyVar.getClass().getName());
        }
        int compareTo = Boolean.valueOf(m1950a()).compareTo(Boolean.valueOf(eyVar.m1950a()));
        if (compareTo != 0) {
            return compareTo;
        }
        if (m1950a() && (a3 = C6583ir.m1008a(this.f24564a, eyVar.f24564a)) != 0) {
            return a3;
        }
        int compareTo2 = Boolean.valueOf(m1946b()).compareTo(Boolean.valueOf(eyVar.m1946b()));
        if (compareTo2 != 0) {
            return compareTo2;
        }
        if (m1946b() && (a2 = C6583ir.m1008a(this.f24566b, eyVar.f24566b)) != 0) {
            return a2;
        }
        int compareTo3 = Boolean.valueOf(m1945c()).compareTo(Boolean.valueOf(eyVar.m1945c()));
        if (compareTo3 != 0) {
            return compareTo3;
        }
        if (!m1945c() || (a = C6583ir.m1002a(this.f24565a, eyVar.f24565a)) == 0) {
            return 0;
        }
        return a;
    }

    /* renamed from: a */
    public C6466ey m1947a(String str) {
        this.f24566b = str;
        return this;
    }

    /* renamed from: a */
    public void m1951a() {
        if (this.f24564a == null) {
            throw new C6600jc("Required field 'uuid' was not present! Struct: " + toString());
        } else if (this.f24565a == null) {
            throw new C6600jc("Required field 'events' was not present! Struct: " + toString());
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
                m1951a();
                return;
            }
            switch (a.f25703a) {
                case 1:
                    if (a.f25701a == 11) {
                        this.f24564a = jbVar.m977a();
                        continue;
                        jbVar.mo956g();
                    }
                    break;
                case 2:
                    if (a.f25701a == 11) {
                        this.f24566b = jbVar.m977a();
                        continue;
                        jbVar.mo956g();
                    }
                    break;
                case 3:
                    if (a.f25701a == 15) {
                        C6593iz a2 = jbVar.m981a();
                        this.f24565a = new ArrayList(a2.f25705a);
                        for (int i = 0; i < a2.f25705a; i++) {
                            C6465ex exVar = new C6465ex();
                            exVar.mo1015a(jbVar);
                            this.f24565a.add(exVar);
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
    public boolean m1950a() {
        return this.f24564a != null;
    }

    /* renamed from: a */
    public boolean m1948a(C6466ey eyVar) {
        if (eyVar == null) {
            return false;
        }
        boolean a = m1950a();
        boolean a2 = eyVar.m1950a();
        if ((a || a2) && (!a || !a2 || !this.f24564a.equals(eyVar.f24564a))) {
            return false;
        }
        boolean b = m1946b();
        boolean b2 = eyVar.m1946b();
        if ((b || b2) && (!b || !b2 || !this.f24566b.equals(eyVar.f24566b))) {
            return false;
        }
        boolean c = m1945c();
        boolean c2 = eyVar.m1945c();
        if (c || c2) {
            return c && c2 && this.f24565a.equals(eyVar.f24565a);
        }
        return true;
    }

    @Override // com.xiaomi.push.AbstractC6582iq
    /* renamed from: b */
    public void mo1014b(AbstractC6599jb jbVar) {
        m1951a();
        jbVar.mo966a(f24561a);
        if (this.f24564a != null) {
            jbVar.mo969a(f24560a);
            jbVar.mo965a(this.f24564a);
            jbVar.mo961b();
        }
        if (this.f24566b != null && m1946b()) {
            jbVar.mo969a(f24562b);
            jbVar.mo965a(this.f24566b);
            jbVar.mo961b();
        }
        if (this.f24565a != null) {
            jbVar.mo969a(f24563c);
            jbVar.mo968a(new C6593iz((byte) 12, this.f24565a.size()));
            for (C6465ex exVar : this.f24565a) {
                exVar.mo1014b(jbVar);
            }
            jbVar.mo958e();
            jbVar.mo961b();
        }
        jbVar.mo960c();
        jbVar.m974a();
    }

    /* renamed from: b */
    public boolean m1946b() {
        return this.f24566b != null;
    }

    /* renamed from: c */
    public boolean m1945c() {
        return this.f24565a != null;
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof C6466ey)) {
            return m1948a((C6466ey) obj);
        }
        return false;
    }

    public int hashCode() {
        return 0;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("StatsEvents(");
        sb.append("uuid:");
        String str = this.f24564a;
        if (str == null) {
            str = "null";
        }
        sb.append(str);
        if (m1946b()) {
            sb.append(", ");
            sb.append("operator:");
            String str2 = this.f24566b;
            if (str2 == null) {
                str2 = "null";
            }
            sb.append(str2);
        }
        sb.append(", ");
        sb.append("events:");
        List<C6465ex> list = this.f24565a;
        if (list == null) {
            sb.append("null");
        } else {
            sb.append(list);
        }
        sb.append(")");
        return sb.toString();
    }
}
