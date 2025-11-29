package com.xiaomi.push;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.List;

/* renamed from: com.xiaomi.push.ho */
/* loaded from: classes2.dex */
public class C6553ho implements AbstractC6582iq<C6553ho, Object>, Serializable, Cloneable {

    /* renamed from: a */
    public int f25080a;

    /* renamed from: a */
    public EnumC6550hl f25081a;

    /* renamed from: a */
    private BitSet f25082a = new BitSet(1);

    /* renamed from: a */
    public List<C6555hq> f25083a;

    /* renamed from: a */
    private static final C6604jg f25077a = new C6604jg("NormalConfig");

    /* renamed from: a */
    private static final C6592iy f25076a = new C6592iy("", (byte) 8, 1);

    /* renamed from: b */
    private static final C6592iy f25078b = new C6592iy("", (byte) 15, 2);

    /* renamed from: c */
    private static final C6592iy f25079c = new C6592iy("", (byte) 8, 3);

    /* renamed from: a */
    public int m1581a() {
        return this.f25080a;
    }

    /* renamed from: a */
    public int compareTo(C6553ho hoVar) {
        int a;
        int a2;
        int a3;
        if (!getClass().equals(hoVar.getClass())) {
            return getClass().getName().compareTo(hoVar.getClass().getName());
        }
        int compareTo = Boolean.valueOf(m1578a()).compareTo(Boolean.valueOf(hoVar.m1578a()));
        if (compareTo != 0) {
            return compareTo;
        }
        if (m1578a() && (a3 = C6583ir.m1011a(this.f25080a, hoVar.f25080a)) != 0) {
            return a3;
        }
        int compareTo2 = Boolean.valueOf(m1574b()).compareTo(Boolean.valueOf(hoVar.m1574b()));
        if (compareTo2 != 0) {
            return compareTo2;
        }
        if (m1574b() && (a2 = C6583ir.m1002a(this.f25083a, hoVar.f25083a)) != 0) {
            return a2;
        }
        int compareTo3 = Boolean.valueOf(m1573c()).compareTo(Boolean.valueOf(hoVar.m1573c()));
        if (compareTo3 != 0) {
            return compareTo3;
        }
        if (!m1573c() || (a = C6583ir.m1009a(this.f25081a, hoVar.f25081a)) == 0) {
            return 0;
        }
        return a;
    }

    /* renamed from: a */
    public EnumC6550hl m1580a() {
        return this.f25081a;
    }

    /* renamed from: a */
    public void m1579a() {
        if (this.f25083a == null) {
            throw new C6600jc("Required field 'configItems' was not present! Struct: " + toString());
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
                if (m1578a()) {
                    m1579a();
                    return;
                }
                throw new C6600jc("Required field 'version' was not found in serialized data! Struct: " + toString());
            }
            switch (a.f25703a) {
                case 1:
                    if (a.f25701a == 8) {
                        this.f25080a = jbVar.m984a();
                        m1575a(true);
                        continue;
                        jbVar.mo956g();
                    }
                    break;
                case 2:
                    if (a.f25701a == 15) {
                        C6593iz a2 = jbVar.m981a();
                        this.f25083a = new ArrayList(a2.f25705a);
                        for (int i = 0; i < a2.f25705a; i++) {
                            C6555hq hqVar = new C6555hq();
                            hqVar.mo1015a(jbVar);
                            this.f25083a.add(hqVar);
                        }
                        jbVar.mo954i();
                        continue;
                        jbVar.mo956g();
                    }
                    break;
                case 3:
                    if (a.f25701a == 8) {
                        this.f25081a = EnumC6550hl.m1594a(jbVar.m984a());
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
    public void m1575a(boolean z) {
        this.f25082a.set(0, z);
    }

    /* renamed from: a */
    public boolean m1578a() {
        return this.f25082a.get(0);
    }

    /* renamed from: a */
    public boolean m1576a(C6553ho hoVar) {
        if (hoVar == null || this.f25080a != hoVar.f25080a) {
            return false;
        }
        boolean b = m1574b();
        boolean b2 = hoVar.m1574b();
        if ((b || b2) && (!b || !b2 || !this.f25083a.equals(hoVar.f25083a))) {
            return false;
        }
        boolean c = m1573c();
        boolean c2 = hoVar.m1573c();
        if (c || c2) {
            return c && c2 && this.f25081a.equals(hoVar.f25081a);
        }
        return true;
    }

    @Override // com.xiaomi.push.AbstractC6582iq
    /* renamed from: b */
    public void mo1014b(AbstractC6599jb jbVar) {
        m1579a();
        jbVar.mo966a(f25077a);
        jbVar.mo969a(f25076a);
        jbVar.mo26351a(this.f25080a);
        jbVar.mo961b();
        if (this.f25083a != null) {
            jbVar.mo969a(f25078b);
            jbVar.mo968a(new C6593iz((byte) 12, this.f25083a.size()));
            for (C6555hq hqVar : this.f25083a) {
                hqVar.mo1014b(jbVar);
            }
            jbVar.mo958e();
            jbVar.mo961b();
        }
        if (this.f25081a != null && m1573c()) {
            jbVar.mo969a(f25079c);
            jbVar.mo26351a(this.f25081a.m1595a());
            jbVar.mo961b();
        }
        jbVar.mo960c();
        jbVar.m974a();
    }

    /* renamed from: b */
    public boolean m1574b() {
        return this.f25083a != null;
    }

    /* renamed from: c */
    public boolean m1573c() {
        return this.f25081a != null;
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof C6553ho)) {
            return m1576a((C6553ho) obj);
        }
        return false;
    }

    public int hashCode() {
        return 0;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("NormalConfig(");
        sb.append("version:");
        sb.append(this.f25080a);
        sb.append(", ");
        sb.append("configItems:");
        List<C6555hq> list = this.f25083a;
        if (list == null) {
            sb.append("null");
        } else {
            sb.append(list);
        }
        if (m1573c()) {
            sb.append(", ");
            sb.append("type:");
            EnumC6550hl hlVar = this.f25081a;
            if (hlVar == null) {
                sb.append("null");
            } else {
                sb.append(hlVar);
            }
        }
        sb.append(")");
        return sb.toString();
    }
}
