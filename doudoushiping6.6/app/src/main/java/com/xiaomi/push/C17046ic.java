package com.xiaomi.push;

import com.amazonaws.services.p092s3.internal.Constants;
import com.umeng.commonsdk.proguard.C16075n;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.xiaomi.push.ic */
/* loaded from: classes3.dex */
public class C17046ic implements AbstractC17060iq<C17046ic, Object>, Serializable, Cloneable {

    /* renamed from: b */
    private static final C17019hc f54081b = new C17019hc("XmPushActionCustomConfig");

    /* renamed from: c */
    private static final C17008gv f54082c = new C17008gv("", C16075n.f50006m, 1);

    /* renamed from: a */
    public List<C17033hq> f54083a;

    /* renamed from: a */
    public int compareTo(C17046ic icVar) {
        int a;
        if (!getClass().equals(icVar.getClass())) {
            return getClass().getName().compareTo(icVar.getClass().getName());
        }
        int compareTo = Boolean.valueOf(m19987a()).compareTo(Boolean.valueOf(icVar.m19987a()));
        if (compareTo != 0) {
            return compareTo;
        }
        if (!m19987a() || (a = C17002gq.m20330a(this.f54083a, icVar.f54083a)) == 0) {
            return 0;
        }
        return a;
    }

    /* renamed from: a */
    public List<C17033hq> m19989a() {
        return this.f54083a;
    }

    /* renamed from: a */
    public void m19988a() {
        if (this.f54083a == null) {
            throw new C17074jc("Required field 'customConfigs' was not present! Struct: " + toString());
        }
    }

    @Override // com.xiaomi.push.AbstractC17060iq
    /* renamed from: a */
    public void mo19720a(AbstractC17015gz gzVar) {
        gzVar.mo19672f();
        while (true) {
            C17008gv h = gzVar.mo19670h();
            if (h.f53527b == 0) {
                gzVar.mo19671g();
                m19988a();
                return;
            }
            if (h.f53528c == 1 && h.f53527b == 15) {
                C17009gw l = gzVar.mo19633l();
                this.f54083a = new ArrayList(l.f53530b);
                for (int i = 0; i < l.f53530b; i++) {
                    C17033hq hqVar = new C17033hq();
                    hqVar.mo19720a(gzVar);
                    this.f54083a.add(hqVar);
                }
                gzVar.mo19667m();
            } else {
                C17017ha.m20312a(gzVar, h.f53527b);
            }
            gzVar.mo19669i();
        }
    }

    /* renamed from: a */
    public boolean m19987a() {
        return this.f54083a != null;
    }

    /* renamed from: a */
    public boolean m19985a(C17046ic icVar) {
        if (icVar == null) {
            return false;
        }
        boolean a = m19987a();
        boolean a2 = icVar.m19987a();
        if (a || a2) {
            return a && a2 && this.f54083a.equals(icVar.f54083a);
        }
        return true;
    }

    @Override // com.xiaomi.push.AbstractC17060iq
    /* renamed from: b */
    public void mo19719b(AbstractC17015gz gzVar) {
        m19988a();
        gzVar.mo19685a(f54081b);
        if (this.f54083a != null) {
            gzVar.mo19688a(f54082c);
            gzVar.mo19687a(new C17009gw((byte) 12, this.f54083a.size()));
            for (C17033hq hqVar : this.f54083a) {
                hqVar.mo19719b(gzVar);
            }
            gzVar.mo19673e();
            gzVar.mo19679b();
        }
        gzVar.mo19677c();
        gzVar.mo19692a();
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof C17046ic)) {
            return m19985a((C17046ic) obj);
        }
        return false;
    }

    public int hashCode() {
        return 0;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("XmPushActionCustomConfig(");
        sb.append("customConfigs:");
        List<C17033hq> list = this.f54083a;
        if (list == null) {
            sb.append(Constants.f8361n);
        } else {
            sb.append(list);
        }
        sb.append(")");
        return sb.toString();
    }
}
