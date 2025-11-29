package com.xiaomi.push;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.xiaomi.push.hi */
/* loaded from: classes2.dex */
public class C6547hi implements AbstractC6582iq<C6547hi, Object>, Serializable, Cloneable {

    /* renamed from: a */
    public List<C6548hj> f24912a;

    /* renamed from: a */
    private static final C6604jg f24911a = new C6604jg("ClientUploadData");

    /* renamed from: a */
    private static final C6592iy f24910a = new C6592iy("", (byte) 15, 1);

    /* renamed from: a */
    public int m1638a() {
        List<C6548hj> list = this.f24912a;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    /* renamed from: a */
    public int compareTo(C6547hi hiVar) {
        int a;
        if (!getClass().equals(hiVar.getClass())) {
            return getClass().getName().compareTo(hiVar.getClass().getName());
        }
        int compareTo = Boolean.valueOf(m1636a()).compareTo(Boolean.valueOf(hiVar.m1636a()));
        if (compareTo != 0) {
            return compareTo;
        }
        if (!m1636a() || (a = C6583ir.m1002a(this.f24912a, hiVar.f24912a)) == 0) {
            return 0;
        }
        return a;
    }

    /* renamed from: a */
    public void m1637a() {
        if (this.f24912a == null) {
            throw new C6600jc("Required field 'uploadDataItems' was not present! Struct: " + toString());
        }
    }

    /* renamed from: a */
    public void m1633a(C6548hj hjVar) {
        if (this.f24912a == null) {
            this.f24912a = new ArrayList();
        }
        this.f24912a.add(hjVar);
    }

    @Override // com.xiaomi.push.AbstractC6582iq
    /* renamed from: a */
    public void mo1015a(AbstractC6599jb jbVar) {
        jbVar.m978a();
        while (true) {
            C6592iy a = jbVar.m982a();
            if (a.f25701a == 0) {
                jbVar.mo957f();
                m1637a();
                return;
            }
            if (a.f25703a == 1 && a.f25701a == 15) {
                C6593iz a2 = jbVar.m981a();
                this.f24912a = new ArrayList(a2.f25705a);
                for (int i = 0; i < a2.f25705a; i++) {
                    C6548hj hjVar = new C6548hj();
                    hjVar.mo1015a(jbVar);
                    this.f24912a.add(hjVar);
                }
                jbVar.mo954i();
            } else {
                C6602je.m951a(jbVar, a.f25701a);
            }
            jbVar.mo956g();
        }
    }

    /* renamed from: a */
    public boolean m1636a() {
        return this.f24912a != null;
    }

    /* renamed from: a */
    public boolean m1634a(C6547hi hiVar) {
        if (hiVar == null) {
            return false;
        }
        boolean a = m1636a();
        boolean a2 = hiVar.m1636a();
        if (a || a2) {
            return a && a2 && this.f24912a.equals(hiVar.f24912a);
        }
        return true;
    }

    @Override // com.xiaomi.push.AbstractC6582iq
    /* renamed from: b */
    public void mo1014b(AbstractC6599jb jbVar) {
        m1637a();
        jbVar.mo966a(f24911a);
        if (this.f24912a != null) {
            jbVar.mo969a(f24910a);
            jbVar.mo968a(new C6593iz((byte) 12, this.f24912a.size()));
            for (C6548hj hjVar : this.f24912a) {
                hjVar.mo1014b(jbVar);
            }
            jbVar.mo958e();
            jbVar.mo961b();
        }
        jbVar.mo960c();
        jbVar.m974a();
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof C6547hi)) {
            return m1634a((C6547hi) obj);
        }
        return false;
    }

    public int hashCode() {
        return 0;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("ClientUploadData(");
        sb.append("uploadDataItems:");
        List<C6548hj> list = this.f24912a;
        if (list == null) {
            sb.append("null");
        } else {
            sb.append(list);
        }
        sb.append(")");
        return sb.toString();
    }
}
