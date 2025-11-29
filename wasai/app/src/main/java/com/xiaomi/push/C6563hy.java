package com.xiaomi.push;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.xiaomi.push.hy */
/* loaded from: classes2.dex */
public class C6563hy implements AbstractC6582iq<C6563hy, Object>, Serializable, Cloneable {

    /* renamed from: a */
    public List<C6552hn> f25309a;

    /* renamed from: a */
    private static final C6604jg f25308a = new C6604jg("XmPushActionCollectData");

    /* renamed from: a */
    private static final C6592iy f25307a = new C6592iy("", (byte) 15, 1);

    /* renamed from: a */
    public int compareTo(C6563hy hyVar) {
        int a;
        if (!getClass().equals(hyVar.getClass())) {
            return getClass().getName().compareTo(hyVar.getClass().getName());
        }
        int compareTo = Boolean.valueOf(m1397a()).compareTo(Boolean.valueOf(hyVar.m1397a()));
        if (compareTo != 0) {
            return compareTo;
        }
        if (!m1397a() || (a = C6583ir.m1002a(this.f25309a, hyVar.f25309a)) == 0) {
            return 0;
        }
        return a;
    }

    /* renamed from: a */
    public C6563hy m1394a(List<C6552hn> list) {
        this.f25309a = list;
        return this;
    }

    /* renamed from: a */
    public void m1398a() {
        if (this.f25309a == null) {
            throw new C6600jc("Required field 'dataCollectionItems' was not present! Struct: " + toString());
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
                m1398a();
                return;
            }
            if (a.f25703a == 1 && a.f25701a == 15) {
                C6593iz a2 = jbVar.m981a();
                this.f25309a = new ArrayList(a2.f25705a);
                for (int i = 0; i < a2.f25705a; i++) {
                    C6552hn hnVar = new C6552hn();
                    hnVar.mo1015a(jbVar);
                    this.f25309a.add(hnVar);
                }
                jbVar.mo954i();
            } else {
                C6602je.m951a(jbVar, a.f25701a);
            }
            jbVar.mo956g();
        }
    }

    /* renamed from: a */
    public boolean m1397a() {
        return this.f25309a != null;
    }

    /* renamed from: a */
    public boolean m1395a(C6563hy hyVar) {
        if (hyVar == null) {
            return false;
        }
        boolean a = m1397a();
        boolean a2 = hyVar.m1397a();
        if (a || a2) {
            return a && a2 && this.f25309a.equals(hyVar.f25309a);
        }
        return true;
    }

    @Override // com.xiaomi.push.AbstractC6582iq
    /* renamed from: b */
    public void mo1014b(AbstractC6599jb jbVar) {
        m1398a();
        jbVar.mo966a(f25308a);
        if (this.f25309a != null) {
            jbVar.mo969a(f25307a);
            jbVar.mo968a(new C6593iz((byte) 12, this.f25309a.size()));
            for (C6552hn hnVar : this.f25309a) {
                hnVar.mo1014b(jbVar);
            }
            jbVar.mo958e();
            jbVar.mo961b();
        }
        jbVar.mo960c();
        jbVar.m974a();
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof C6563hy)) {
            return m1395a((C6563hy) obj);
        }
        return false;
    }

    public int hashCode() {
        return 0;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("XmPushActionCollectData(");
        sb.append("dataCollectionItems:");
        List<C6552hn> list = this.f25309a;
        if (list == null) {
            sb.append("null");
        } else {
            sb.append(list);
        }
        sb.append(")");
        return sb.toString();
    }
}
