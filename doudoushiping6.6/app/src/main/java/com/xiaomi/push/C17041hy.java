package com.xiaomi.push;

import com.amazonaws.services.p092s3.internal.Constants;
import com.umeng.commonsdk.proguard.C16075n;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.xiaomi.push.hy */
/* loaded from: classes3.dex */
public class C17041hy implements AbstractC17060iq<C17041hy, Object>, Serializable, Cloneable {

    /* renamed from: b */
    private static final C17019hc f54014b = new C17019hc("XmPushActionCollectData");

    /* renamed from: c */
    private static final C17008gv f54015c = new C17008gv("", C16075n.f50006m, 1);

    /* renamed from: a */
    public List<C17030hn> f54016a;

    /* renamed from: a */
    public int compareTo(C17041hy hyVar) {
        int a;
        if (!getClass().equals(hyVar.getClass())) {
            return getClass().getName().compareTo(hyVar.getClass().getName());
        }
        int compareTo = Boolean.valueOf(m20063a()).compareTo(Boolean.valueOf(hyVar.m20063a()));
        if (compareTo != 0) {
            return compareTo;
        }
        if (!m20063a() || (a = C17002gq.m20330a(this.f54016a, hyVar.f54016a)) == 0) {
            return 0;
        }
        return a;
    }

    /* renamed from: a */
    public C17041hy m20060a(List<C17030hn> list) {
        this.f54016a = list;
        return this;
    }

    /* renamed from: a */
    public void m20064a() {
        if (this.f54016a == null) {
            throw new C17074jc("Required field 'dataCollectionItems' was not present! Struct: " + toString());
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
                m20064a();
                return;
            }
            if (h.f53528c == 1 && h.f53527b == 15) {
                C17009gw l = gzVar.mo19633l();
                this.f54016a = new ArrayList(l.f53530b);
                for (int i = 0; i < l.f53530b; i++) {
                    C17030hn hnVar = new C17030hn();
                    hnVar.mo19720a(gzVar);
                    this.f54016a.add(hnVar);
                }
                gzVar.mo19667m();
            } else {
                C17017ha.m20312a(gzVar, h.f53527b);
            }
            gzVar.mo19669i();
        }
    }

    /* renamed from: a */
    public boolean m20063a() {
        return this.f54016a != null;
    }

    /* renamed from: a */
    public boolean m20061a(C17041hy hyVar) {
        if (hyVar == null) {
            return false;
        }
        boolean a = m20063a();
        boolean a2 = hyVar.m20063a();
        if (a || a2) {
            return a && a2 && this.f54016a.equals(hyVar.f54016a);
        }
        return true;
    }

    @Override // com.xiaomi.push.AbstractC17060iq
    /* renamed from: b */
    public void mo19719b(AbstractC17015gz gzVar) {
        m20064a();
        gzVar.mo19685a(f54014b);
        if (this.f54016a != null) {
            gzVar.mo19688a(f54015c);
            gzVar.mo19687a(new C17009gw((byte) 12, this.f54016a.size()));
            for (C17030hn hnVar : this.f54016a) {
                hnVar.mo19719b(gzVar);
            }
            gzVar.mo19673e();
            gzVar.mo19679b();
        }
        gzVar.mo19677c();
        gzVar.mo19692a();
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof C17041hy)) {
            return m20061a((C17041hy) obj);
        }
        return false;
    }

    public int hashCode() {
        return 0;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("XmPushActionCollectData(");
        sb.append("dataCollectionItems:");
        List<C17030hn> list = this.f54016a;
        if (list == null) {
            sb.append(Constants.f8361n);
        } else {
            sb.append(list);
        }
        sb.append(")");
        return sb.toString();
    }
}
