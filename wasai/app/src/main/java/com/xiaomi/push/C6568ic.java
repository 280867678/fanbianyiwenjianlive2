package com.xiaomi.push;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.xiaomi.push.ic */
/* loaded from: classes2.dex */
public class C6568ic implements AbstractC6582iq<C6568ic, Object>, Serializable, Cloneable {

    /* renamed from: a */
    public List<C6555hq> f25383a;

    /* renamed from: a */
    private static final C6604jg f25382a = new C6604jg("XmPushActionCustomConfig");

    /* renamed from: a */
    private static final C6592iy f25381a = new C6592iy("", (byte) 15, 1);

    /* renamed from: a */
    public int compareTo(C6568ic icVar) {
        int a;
        if (!getClass().equals(icVar.getClass())) {
            return getClass().getName().compareTo(icVar.getClass().getName());
        }
        int compareTo = Boolean.valueOf(m1283a()).compareTo(Boolean.valueOf(icVar.m1283a()));
        if (compareTo != 0) {
            return compareTo;
        }
        if (!m1283a() || (a = C6583ir.m1002a(this.f25383a, icVar.f25383a)) == 0) {
            return 0;
        }
        return a;
    }

    /* renamed from: a */
    public List<C6555hq> m1285a() {
        return this.f25383a;
    }

    /* renamed from: a */
    public void m1284a() {
        if (this.f25383a == null) {
            throw new C6600jc("Required field 'customConfigs' was not present! Struct: " + toString());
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
                m1284a();
                return;
            }
            if (a.f25703a == 1 && a.f25701a == 15) {
                C6593iz a2 = jbVar.m981a();
                this.f25383a = new ArrayList(a2.f25705a);
                for (int i = 0; i < a2.f25705a; i++) {
                    C6555hq hqVar = new C6555hq();
                    hqVar.mo1015a(jbVar);
                    this.f25383a.add(hqVar);
                }
                jbVar.mo954i();
            } else {
                C6602je.m951a(jbVar, a.f25701a);
            }
            jbVar.mo956g();
        }
    }

    /* renamed from: a */
    public boolean m1283a() {
        return this.f25383a != null;
    }

    /* renamed from: a */
    public boolean m1281a(C6568ic icVar) {
        if (icVar == null) {
            return false;
        }
        boolean a = m1283a();
        boolean a2 = icVar.m1283a();
        if (a || a2) {
            return a && a2 && this.f25383a.equals(icVar.f25383a);
        }
        return true;
    }

    @Override // com.xiaomi.push.AbstractC6582iq
    /* renamed from: b */
    public void mo1014b(AbstractC6599jb jbVar) {
        m1284a();
        jbVar.mo966a(f25382a);
        if (this.f25383a != null) {
            jbVar.mo969a(f25381a);
            jbVar.mo968a(new C6593iz((byte) 12, this.f25383a.size()));
            for (C6555hq hqVar : this.f25383a) {
                hqVar.mo1014b(jbVar);
            }
            jbVar.mo958e();
            jbVar.mo961b();
        }
        jbVar.mo960c();
        jbVar.m974a();
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof C6568ic)) {
            return m1281a((C6568ic) obj);
        }
        return false;
    }

    public int hashCode() {
        return 0;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("XmPushActionCustomConfig(");
        sb.append("customConfigs:");
        List<C6555hq> list = this.f25383a;
        if (list == null) {
            sb.append("null");
        } else {
            sb.append(list);
        }
        sb.append(")");
        return sb.toString();
    }
}
