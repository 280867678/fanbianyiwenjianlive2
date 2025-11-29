package com.bumptech.glide.manager;

import com.bumptech.glide.p292r.p293j.AbstractC3908i;
import com.bumptech.glide.p296t.C3939k;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.WeakHashMap;

/* renamed from: com.bumptech.glide.manager.s */
/* loaded from: classes.dex */
public final class C3859s implements AbstractC3850m {

    /* renamed from: a */
    private final Set<AbstractC3908i<?>> f14734a = Collections.newSetFromMap(new WeakHashMap());

    @Override // com.bumptech.glide.manager.AbstractC3850m
    /* renamed from: a */
    public void mo12913a() {
        for (AbstractC3908i abstractC3908i : C3939k.m17450j(this.f14734a)) {
            abstractC3908i.mo12913a();
        }
    }

    @Override // com.bumptech.glide.manager.AbstractC3850m
    /* renamed from: b */
    public void mo12914b() {
        for (AbstractC3908i abstractC3908i : C3939k.m17450j(this.f14734a)) {
            abstractC3908i.mo12914b();
        }
    }

    /* renamed from: f */
    public void mo13545f() {
        this.f14734a.clear();
    }

    /* renamed from: h */
    public List<AbstractC3908i<?>> mo13546h() {
        return C3939k.m17450j(this.f14734a);
    }

    /* renamed from: m */
    public void mo13547m(AbstractC3908i<?> abstractC3908i) {
        this.f14734a.add(abstractC3908i);
    }

    /* renamed from: n */
    public void mo13548n(AbstractC3908i<?> abstractC3908i) {
        this.f14734a.remove(abstractC3908i);
    }

    @Override // com.bumptech.glide.manager.AbstractC3850m
    public void onDestroy() {
        for (AbstractC3908i abstractC3908i : C3939k.m17450j(this.f14734a)) {
            abstractC3908i.onDestroy();
        }
    }
}
