package com.bumptech.glide.manager;

import com.bumptech.glide.p296r.p297j.AbstractC3999i;
import com.bumptech.glide.p300t.C4030k;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.WeakHashMap;

/* renamed from: com.bumptech.glide.manager.s */
/* loaded from: classes.dex */
public final class C3950s implements AbstractC3941m {

    /* renamed from: a */
    private final Set<AbstractC3999i<?>> f14913a = Collections.newSetFromMap(new WeakHashMap());

    @Override // com.bumptech.glide.manager.AbstractC3941m
    /* renamed from: a */
    public void mo13953a() {
        for (AbstractC3999i abstractC3999i : C4030k.m13861j(this.f14913a)) {
            abstractC3999i.mo13953a();
        }
    }

    @Override // com.bumptech.glide.manager.AbstractC3941m
    /* renamed from: b */
    public void mo13952b() {
        for (AbstractC3999i abstractC3999i : C4030k.m13861j(this.f14913a)) {
            abstractC3999i.mo13952b();
        }
    }

    /* renamed from: f */
    public void m14170f() {
        this.f14913a.clear();
    }

    /* renamed from: h */
    public List<AbstractC3999i<?>> m14169h() {
        return C4030k.m13861j(this.f14913a);
    }

    /* renamed from: m */
    public void m14168m(AbstractC3999i<?> abstractC3999i) {
        this.f14913a.add(abstractC3999i);
    }

    /* renamed from: n */
    public void m14167n(AbstractC3999i<?> abstractC3999i) {
        this.f14913a.remove(abstractC3999i);
    }

    @Override // com.bumptech.glide.manager.AbstractC3941m
    public void onDestroy() {
        for (AbstractC3999i abstractC3999i : C4030k.m13861j(this.f14913a)) {
            abstractC3999i.onDestroy();
        }
    }
}
