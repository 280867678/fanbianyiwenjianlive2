package com.bumptech.glide.manager;

import com.bumptech.glide.p291r.p292j.AbstractC3926i;
import com.bumptech.glide.p295t.C3957k;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.WeakHashMap;

/* renamed from: com.bumptech.glide.manager.s */
/* loaded from: classes.dex */
public final class C3877s implements AbstractC3868m {

    /* renamed from: a */
    private final Set<AbstractC3926i<?>> f14740a = Collections.newSetFromMap(new WeakHashMap());

    @Override // com.bumptech.glide.manager.AbstractC3868m
    /* renamed from: a */
    public void mo13042a() {
        for (AbstractC3926i abstractC3926i : C3957k.m12950j(this.f14740a)) {
            abstractC3926i.mo13042a();
        }
    }

    @Override // com.bumptech.glide.manager.AbstractC3868m
    /* renamed from: b */
    public void mo13041b() {
        for (AbstractC3926i abstractC3926i : C3957k.m12950j(this.f14740a)) {
            abstractC3926i.mo13041b();
        }
    }

    /* renamed from: f */
    public void m13259f() {
        this.f14740a.clear();
    }

    /* renamed from: h */
    public List<AbstractC3926i<?>> m13258h() {
        return C3957k.m12950j(this.f14740a);
    }

    /* renamed from: m */
    public void m13257m(AbstractC3926i<?> abstractC3926i) {
        this.f14740a.add(abstractC3926i);
    }

    /* renamed from: n */
    public void m13256n(AbstractC3926i<?> abstractC3926i) {
        this.f14740a.remove(abstractC3926i);
    }

    @Override // com.bumptech.glide.manager.AbstractC3868m
    public void onDestroy() {
        for (AbstractC3926i abstractC3926i : C3957k.m12950j(this.f14740a)) {
            abstractC3926i.onDestroy();
        }
    }
}
