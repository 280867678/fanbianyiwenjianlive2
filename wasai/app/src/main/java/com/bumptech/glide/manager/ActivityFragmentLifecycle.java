package com.bumptech.glide.manager;

import com.bumptech.glide.p241g.C2726k;
import java.util.Collections;
import java.util.Set;
import java.util.WeakHashMap;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.bumptech.glide.manager.a */
/* loaded from: classes.dex */
public class ActivityFragmentLifecycle implements AbstractC2906h {

    /* renamed from: a */
    private final Set<LifecycleListener> f14363a = Collections.newSetFromMap(new WeakHashMap());

    /* renamed from: b */
    private boolean f14364b;

    /* renamed from: c */
    private boolean f14365c;

    @Override // com.bumptech.glide.manager.AbstractC2906h
    /* renamed from: a */
    public void mo10444a(LifecycleListener iVar) {
        this.f14363a.add(iVar);
        if (this.f14365c) {
            iVar.mo10407e();
        } else if (this.f14364b) {
            iVar.mo10409c();
        } else {
            iVar.mo10408d();
        }
    }

    @Override // com.bumptech.glide.manager.AbstractC2906h
    /* renamed from: b */
    public void mo10443b(LifecycleListener iVar) {
        this.f14363a.remove(iVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m10452a() {
        this.f14364b = true;
        for (LifecycleListener iVar : C2726k.m11199a(this.f14363a)) {
            iVar.mo10409c();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void m10451b() {
        this.f14364b = false;
        for (LifecycleListener iVar : C2726k.m11199a(this.f14363a)) {
            iVar.mo10408d();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public void m10450c() {
        this.f14365c = true;
        for (LifecycleListener iVar : C2726k.m11199a(this.f14363a)) {
            iVar.mo10407e();
        }
    }
}
