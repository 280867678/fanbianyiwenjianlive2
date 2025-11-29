package com.xiaomi.push;

import com.amazonaws.services.p092s3.internal.Constants;
import com.umeng.commonsdk.proguard.C16075n;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.xiaomi.push.hi */
/* loaded from: classes3.dex */
public class C17025hi implements AbstractC17060iq<C17025hi, Object>, Serializable, Cloneable {

    /* renamed from: b */
    private static final C17019hc f53617b = new C17019hc("ClientUploadData");

    /* renamed from: c */
    private static final C17008gv f53618c = new C17008gv("", C16075n.f50006m, 1);

    /* renamed from: a */
    public List<C17026hj> f53619a;

    /* renamed from: a */
    public int m20304a() {
        List<C17026hj> list = this.f53619a;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    /* renamed from: a */
    public int compareTo(C17025hi hiVar) {
        int a;
        if (!getClass().equals(hiVar.getClass())) {
            return getClass().getName().compareTo(hiVar.getClass().getName());
        }
        int compareTo = Boolean.valueOf(m20302a()).compareTo(Boolean.valueOf(hiVar.m20302a()));
        if (compareTo != 0) {
            return compareTo;
        }
        if (!m20302a() || (a = C17002gq.m20330a(this.f53619a, hiVar.f53619a)) == 0) {
            return 0;
        }
        return a;
    }

    /* renamed from: a */
    public void m20303a() {
        if (this.f53619a == null) {
            throw new C17074jc("Required field 'uploadDataItems' was not present! Struct: " + toString());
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
                m20303a();
                return;
            }
            if (h.f53528c == 1 && h.f53527b == 15) {
                C17009gw l = gzVar.mo19633l();
                this.f53619a = new ArrayList(l.f53530b);
                for (int i = 0; i < l.f53530b; i++) {
                    C17026hj hjVar = new C17026hj();
                    hjVar.mo19720a(gzVar);
                    this.f53619a.add(hjVar);
                }
                gzVar.mo19667m();
            } else {
                C17017ha.m20312a(gzVar, h.f53527b);
            }
            gzVar.mo19669i();
        }
    }

    /* renamed from: a */
    public void m20299a(C17026hj hjVar) {
        if (this.f53619a == null) {
            this.f53619a = new ArrayList();
        }
        this.f53619a.add(hjVar);
    }

    /* renamed from: a */
    public boolean m20302a() {
        return this.f53619a != null;
    }

    /* renamed from: a */
    public boolean m20300a(C17025hi hiVar) {
        if (hiVar == null) {
            return false;
        }
        boolean a = m20302a();
        boolean a2 = hiVar.m20302a();
        if (a || a2) {
            return a && a2 && this.f53619a.equals(hiVar.f53619a);
        }
        return true;
    }

    @Override // com.xiaomi.push.AbstractC17060iq
    /* renamed from: b */
    public void mo19719b(AbstractC17015gz gzVar) {
        m20303a();
        gzVar.mo19685a(f53617b);
        if (this.f53619a != null) {
            gzVar.mo19688a(f53618c);
            gzVar.mo19687a(new C17009gw((byte) 12, this.f53619a.size()));
            for (C17026hj hjVar : this.f53619a) {
                hjVar.mo19719b(gzVar);
            }
            gzVar.mo19673e();
            gzVar.mo19679b();
        }
        gzVar.mo19677c();
        gzVar.mo19692a();
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof C17025hi)) {
            return m20300a((C17025hi) obj);
        }
        return false;
    }

    public int hashCode() {
        return 0;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("ClientUploadData(");
        sb.append("uploadDataItems:");
        List<C17026hj> list = this.f53619a;
        if (list == null) {
            sb.append(Constants.f8361n);
        } else {
            sb.append(list);
        }
        sb.append(")");
        return sb.toString();
    }
}
