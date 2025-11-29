package com.bumptech.glide.manager;

import com.bumptech.glide.p237e.p238a.Target;
import com.bumptech.glide.p241g.C2726k;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.WeakHashMap;

/* renamed from: com.bumptech.glide.manager.n */
/* loaded from: classes.dex */
public final class TargetTracker implements LifecycleListener {

    /* renamed from: a */
    private final Set<Target<?>> f14384a = Collections.newSetFromMap(new WeakHashMap());

    /* renamed from: a */
    public void m10412a(Target<?> hVar) {
        this.f14384a.add(hVar);
    }

    /* renamed from: b */
    public void m10410b(Target<?> hVar) {
        this.f14384a.remove(hVar);
    }

    @Override // com.bumptech.glide.manager.LifecycleListener
    /* renamed from: c */
    public void mo10409c() {
        for (Target hVar : C2726k.m11199a(this.f14384a)) {
            hVar.mo10409c();
        }
    }

    @Override // com.bumptech.glide.manager.LifecycleListener
    /* renamed from: d */
    public void mo10408d() {
        for (Target hVar : C2726k.m11199a(this.f14384a)) {
            hVar.mo10408d();
        }
    }

    @Override // com.bumptech.glide.manager.LifecycleListener
    /* renamed from: e */
    public void mo10407e() {
        for (Target hVar : C2726k.m11199a(this.f14384a)) {
            hVar.mo10407e();
        }
    }

    /* renamed from: a */
    public List<Target<?>> m10413a() {
        return C2726k.m11199a(this.f14384a);
    }

    /* renamed from: b */
    public void m10411b() {
        this.f14384a.clear();
    }
}
