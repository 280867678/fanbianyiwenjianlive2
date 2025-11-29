package com.p232b;

import com.zhihu.matisse.filter.Filter;

/* compiled from: UpdateStrategy.java */
/* renamed from: com.b.bp */
/* loaded from: classes.dex */
public abstract class AbstractC2576bp {

    /* renamed from: a */
    AbstractC2576bp f12577a;

    public AbstractC2576bp() {
    }

    public AbstractC2576bp(AbstractC2576bp bpVar) {
        this.f12577a = bpVar;
    }

    /* renamed from: a */
    public void mo12404a(int i) {
        AbstractC2576bp bpVar = this.f12577a;
        if (bpVar != null) {
            bpVar.mo12404a(i);
        }
    }

    /* renamed from: a */
    public void mo12403a(boolean z) {
        AbstractC2576bp bpVar = this.f12577a;
        if (bpVar != null) {
            bpVar.mo12403a(z);
        }
    }

    /* renamed from: a */
    protected abstract boolean mo12400a();

    /* renamed from: b */
    public int mo12402b() {
        AbstractC2576bp bpVar = this.f12577a;
        return Math.min((int) Filter.MAX, bpVar != null ? bpVar.mo12402b() : Filter.MAX);
    }

    /* renamed from: c */
    public final boolean m12401c() {
        AbstractC2576bp bpVar = this.f12577a;
        if (!(bpVar != null ? bpVar.m12401c() : true)) {
            return false;
        }
        return mo12400a();
    }
}
