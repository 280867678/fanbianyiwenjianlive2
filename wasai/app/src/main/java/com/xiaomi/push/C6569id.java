package com.xiaomi.push;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.xiaomi.push.id */
/* loaded from: classes2.dex */
public class C6569id implements AbstractC6582iq<C6569id, Object>, Serializable, Cloneable {

    /* renamed from: a */
    public List<C6553ho> f25386a;

    /* renamed from: a */
    private static final C6604jg f25385a = new C6604jg("XmPushActionNormalConfig");

    /* renamed from: a */
    private static final C6592iy f25384a = new C6592iy("", (byte) 15, 1);

    /* renamed from: a */
    public int compareTo(C6569id idVar) {
        int a;
        if (!getClass().equals(idVar.getClass())) {
            return getClass().getName().compareTo(idVar.getClass().getName());
        }
        int compareTo = Boolean.valueOf(m1278a()).compareTo(Boolean.valueOf(idVar.m1278a()));
        if (compareTo != 0) {
            return compareTo;
        }
        if (!m1278a() || (a = C6583ir.m1002a(this.f25386a, idVar.f25386a)) == 0) {
            return 0;
        }
        return a;
    }

    /* renamed from: a */
    public List<C6553ho> m1280a() {
        return this.f25386a;
    }

    /* renamed from: a */
    public void m1279a() {
        if (this.f25386a == null) {
            throw new C6600jc("Required field 'normalConfigs' was not present! Struct: " + toString());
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
                m1279a();
                return;
            }
            if (a.f25703a == 1 && a.f25701a == 15) {
                C6593iz a2 = jbVar.m981a();
                this.f25386a = new ArrayList(a2.f25705a);
                for (int i = 0; i < a2.f25705a; i++) {
                    C6553ho hoVar = new C6553ho();
                    hoVar.mo1015a(jbVar);
                    this.f25386a.add(hoVar);
                }
                jbVar.mo954i();
            } else {
                C6602je.m951a(jbVar, a.f25701a);
            }
            jbVar.mo956g();
        }
    }

    /* renamed from: a */
    public boolean m1278a() {
        return this.f25386a != null;
    }

    /* renamed from: a */
    public boolean m1276a(C6569id idVar) {
        if (idVar == null) {
            return false;
        }
        boolean a = m1278a();
        boolean a2 = idVar.m1278a();
        if (a || a2) {
            return a && a2 && this.f25386a.equals(idVar.f25386a);
        }
        return true;
    }

    @Override // com.xiaomi.push.AbstractC6582iq
    /* renamed from: b */
    public void mo1014b(AbstractC6599jb jbVar) {
        m1279a();
        jbVar.mo966a(f25385a);
        if (this.f25386a != null) {
            jbVar.mo969a(f25384a);
            jbVar.mo968a(new C6593iz((byte) 12, this.f25386a.size()));
            for (C6553ho hoVar : this.f25386a) {
                hoVar.mo1014b(jbVar);
            }
            jbVar.mo958e();
            jbVar.mo961b();
        }
        jbVar.mo960c();
        jbVar.m974a();
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof C6569id)) {
            return m1276a((C6569id) obj);
        }
        return false;
    }

    public int hashCode() {
        return 0;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("XmPushActionNormalConfig(");
        sb.append("normalConfigs:");
        List<C6553ho> list = this.f25386a;
        if (list == null) {
            sb.append("null");
        } else {
            sb.append(list);
        }
        sb.append(")");
        return sb.toString();
    }
}
