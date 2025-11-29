package com.bumptech.glide.manager;

import com.bumptech.glide.p295t.C3957k;
import java.util.Collections;
import java.util.Set;
import java.util.WeakHashMap;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.bumptech.glide.manager.a */
/* loaded from: classes.dex */
public class C3854a implements AbstractC3867l {

    /* renamed from: a */
    private final Set<AbstractC3868m> f14711a = Collections.newSetFromMap(new WeakHashMap());

    /* renamed from: b */
    private boolean f14712b;

    /* renamed from: c */
    private boolean f14713c;

    @Override // com.bumptech.glide.manager.AbstractC3867l
    /* renamed from: a */
    public void mo13305a(AbstractC3868m abstractC3868m) {
        this.f14711a.add(abstractC3868m);
        if (this.f14713c) {
            abstractC3868m.onDestroy();
        } else if (this.f14712b) {
            abstractC3868m.mo13042a();
        } else {
            abstractC3868m.mo13041b();
        }
    }

    @Override // com.bumptech.glide.manager.AbstractC3867l
    /* renamed from: b */
    public void mo13304b(AbstractC3868m abstractC3868m) {
        this.f14711a.remove(abstractC3868m);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public void m13314c() {
        this.f14713c = true;
        for (AbstractC3868m abstractC3868m : C3957k.m12950j(this.f14711a)) {
            abstractC3868m.onDestroy();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public void m13313d() {
        this.f14712b = true;
        for (AbstractC3868m abstractC3868m : C3957k.m12950j(this.f14711a)) {
            abstractC3868m.mo13042a();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public void m13312e() {
        this.f14712b = false;
        for (AbstractC3868m abstractC3868m : C3957k.m12950j(this.f14711a)) {
            abstractC3868m.mo13041b();
        }
    }
}
