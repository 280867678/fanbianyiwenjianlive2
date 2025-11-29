package com.amap.api.p213a.p214a;

import com.zhihu.matisse.filter.Filter;

/* renamed from: com.amap.api.a.a.ka */
/* loaded from: classes.dex */
public abstract class UpdateStrategy {

    /* renamed from: a */
    UpdateStrategy f10390a;

    /* renamed from: a */
    protected abstract boolean mo14320a();

    public UpdateStrategy() {
    }

    public UpdateStrategy(UpdateStrategy kaVar) {
        this.f10390a = kaVar;
    }

    /* renamed from: c */
    public boolean m14322c() {
        if (!m14321d()) {
            return false;
        }
        return mo14320a();
    }

    /* renamed from: d */
    private boolean m14321d() {
        UpdateStrategy kaVar = this.f10390a;
        if (kaVar != null) {
            return kaVar.m14322c();
        }
        return true;
    }

    /* renamed from: a */
    public void mo14324a(boolean z) {
        UpdateStrategy kaVar = this.f10390a;
        if (kaVar != null) {
            kaVar.mo14324a(z);
        }
    }

    /* renamed from: b */
    public int mo14323b() {
        UpdateStrategy kaVar = this.f10390a;
        return Math.min((int) Filter.MAX, kaVar != null ? kaVar.mo14323b() : Filter.MAX);
    }

    /* renamed from: a */
    public void mo14325a(int i) {
        UpdateStrategy kaVar = this.f10390a;
        if (kaVar != null) {
            kaVar.mo14325a(i);
        }
    }
}
