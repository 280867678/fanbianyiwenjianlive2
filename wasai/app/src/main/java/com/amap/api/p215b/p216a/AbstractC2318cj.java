package com.amap.api.p215b.p216a;

import com.zhihu.matisse.filter.Filter;

/* compiled from: UpdateStrategy.java */
/* renamed from: com.amap.api.b.a.cj */
/* loaded from: classes.dex */
public abstract class AbstractC2318cj {

    /* renamed from: a */
    AbstractC2318cj f11226a;

    /* renamed from: a */
    protected abstract boolean mo13330a();

    public AbstractC2318cj() {
    }

    public AbstractC2318cj(AbstractC2318cj cjVar) {
        this.f11226a = cjVar;
    }

    /* renamed from: c */
    public boolean m13332c() {
        if (!m13331d()) {
            return false;
        }
        return mo13330a();
    }

    /* renamed from: d */
    private boolean m13331d() {
        AbstractC2318cj cjVar = this.f11226a;
        if (cjVar != null) {
            return cjVar.m13332c();
        }
        return true;
    }

    /* renamed from: a */
    public void mo13334a(boolean z) {
        AbstractC2318cj cjVar = this.f11226a;
        if (cjVar != null) {
            cjVar.mo13334a(z);
        }
    }

    /* renamed from: b */
    public int mo13333b() {
        AbstractC2318cj cjVar = this.f11226a;
        return Math.min((int) Filter.MAX, cjVar != null ? cjVar.mo13333b() : Filter.MAX);
    }

    /* renamed from: a */
    public void mo13335a(int i) {
        AbstractC2318cj cjVar = this.f11226a;
        if (cjVar != null) {
            cjVar.mo13335a(i);
        }
    }
}
