package org.dom4j.p553b;

import java.util.ArrayList;
import java.util.Collections;
import org.dom4j.AbstractC20441m;

/* renamed from: org.dom4j.b.g */
/* loaded from: classes.dex */
public class C20378g {

    /* renamed from: a */
    private ArrayList<C20375e> f62728a = new ArrayList<>();

    /* renamed from: b */
    private C20375e[] f62729b;

    public String toString() {
        return super.toString() + " [RuleSet: " + this.f62728a + " ]";
    }

    /* renamed from: a */
    public C20375e m6823a(AbstractC20441m mVar) {
        C20375e[] a = m6826a();
        for (int length = a.length - 1; length >= 0; length--) {
            C20375e eVar = a[length];
            if (eVar.m6848a(mVar)) {
                return eVar;
            }
        }
        return null;
    }

    /* renamed from: a */
    public void m6825a(C20375e eVar) {
        this.f62728a.add(eVar);
        this.f62729b = null;
    }

    /* renamed from: b */
    public void m6822b(C20375e eVar) {
        this.f62728a.remove(eVar);
        this.f62729b = null;
    }

    /* renamed from: a */
    public void m6824a(C20378g gVar) {
        this.f62728a.addAll(gVar.f62728a);
        this.f62729b = null;
    }

    /* renamed from: a */
    protected C20375e[] m6826a() {
        if (this.f62729b == null) {
            Collections.sort(this.f62728a);
            this.f62729b = new C20375e[this.f62728a.size()];
            this.f62728a.toArray(this.f62729b);
        }
        return this.f62729b;
    }
}
